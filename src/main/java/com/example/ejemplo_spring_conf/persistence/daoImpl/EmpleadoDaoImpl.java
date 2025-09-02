package com.example.ejemplo_spring_conf.persistence.daoImpl;

import com.example.ejemplo_spring_conf.domain.repository.EmpleadoRepository;
import com.example.ejemplo_spring_conf.persistence.entity.Empleado;
import com.example.ejemplo_spring_conf.persistence.util.DbUtil;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EmpleadoDaoImpl implements EmpleadoRepository {

    @Override
    public Optional<Empleado> findById(int id) throws Exception {
        Connection c = DbUtil.getConnection();
        String sql = "SELECT id, nombres, apellidos, salario FROM empleado WHERE id = ?";
        try(
                PreparedStatement ps = c.prepareStatement(sql)
        ){
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }
        }
    }

    @Override
    public List<Empleado> findAll() throws Exception {
        Connection c = DbUtil.getConnection();
        String sql = "SELECT id, nombres, apellidos, salario FROM empleado";
        List<Empleado> list = new ArrayList<>();
        try(
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) list.add(mapRow(rs));
            return list;
        }
    }

    @Override
    public Empleado insert(Empleado e) throws Exception {
        String sql = "INSERT INTO empleado (nombres, apellidos, salario) VALUES (?,?,?)";
        Connection c = DbUtil.getConnection();
        try(
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ){
            c.setAutoCommit(false);
            ps.setString(1, e.getNombres());
            ps.setString(2, e.getApellidos());
            ps.setFloat(3, e.getSalario());
            ps.executeUpdate();
            try(ResultSet keys = ps.getGeneratedKeys()){
                if(keys.next()) e.setId(keys.getInt(1));
            }
            c.commit();
            return e;
        } catch (Exception exception) {
            c.rollback();
            System.out.println("Error en la transaccion");
        } finally {
            c.setAutoCommit(true);
        }
        return null;
    }

    @Override
    public int update(Empleado e) throws Exception {
        String sql = "UPDATE empleado SET nombres=?, apellidos=?, salario=? WHERE id=?";
        Connection c = DbUtil.getConnection();
        try(
                PreparedStatement ps = c.prepareStatement(sql)
        ) {
            c.setAutoCommit(false);
            ps.setString(1, e.getNombres());
            ps.setString(2, e.getApellidos());
            ps.setFloat(3, e.getSalario());
            ps.setInt(4, e.getId());
            c.commit();
            return ps.executeUpdate();
        } catch (Exception exception) {
            c.rollback();
            System.out.println("Error en la transaccion");
        } finally {
            c.setAutoCommit(true);
        }
        return 0;
    }

    @Override
    public int delete(int id) throws Exception {
        String sql = "DELETE FROM empleado WHERE id=?";
        Connection c = DbUtil.getConnection();
        try(
                PreparedStatement ps = c.prepareStatement(sql);
        ){
            c.setAutoCommit(false);
            ps.setInt(1, id);
            c.commit();
            return ps.executeUpdate();
        } catch (Exception exception) {
            c.rollback();
            System.out.println("Error en la transaccion");
        } finally {
            c.setAutoCommit(true);
        }
        return 0;
    }

    private Empleado mapRow(ResultSet rs) throws SQLException {
        return new Empleado(
                rs.getInt("id"),
                rs.getString("nombres"),
                rs.getString("apellidos"),
                rs.getFloat("salario")
        );
    }
}
