package tecsup.edu.pe.gestionacademica.models.daos.impl;

import tecsup.edu.pe.gestionacademica.models.daos.PeriodoAcademicoDao;
import tecsup.edu.pe.gestionacademica.models.entities.PeriodoAcademico;
import tecsup.edu.pe.gestionacademica.utils.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PeriodoAcademicoDaoImpl implements PeriodoAcademicoDao {

    @Override
    public List<PeriodoAcademico> listar() throws Exception {
        List<PeriodoAcademico> lista = new ArrayList<>();
        String sql = "SELECT * FROM PeriodoAcademico ORDER BY idPeriodo DESC";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PeriodoAcademico p = new PeriodoAcademico();
                p.setIdPeriodo(rs.getInt("idPeriodo"));
                p.setNombrePeriodo(rs.getString("nombrePeriodo"));
                p.setFechaInicio(rs.getDate("fechaInicio"));
                p.setFechaFin(rs.getDate("fechaFin"));
                p.setEstado(rs.getString("estado"));
                lista.add(p);
            }
        } catch (SQLException e) {
            throw new Exception("Error al listar periodos académicos", e);
        }
        return lista;
    }

    @Override
    public PeriodoAcademico obtenerPorId(int id) throws Exception {
        PeriodoAcademico p = null;
        String sql = "SELECT * FROM PeriodoAcademico WHERE idPeriodo = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new PeriodoAcademico();
                    p.setIdPeriodo(rs.getInt("idPeriodo"));
                    p.setNombrePeriodo(rs.getString("nombrePeriodo"));
                    p.setFechaInicio(rs.getDate("fechaInicio"));
                    p.setFechaFin(rs.getDate("fechaFin"));
                    p.setEstado(rs.getString("estado"));
                }
            }
        } catch (SQLException e) {
            throw new Exception("Error al obtener periodo académico", e);
        }
        return p;
    }

    @Override
    public void registrar(PeriodoAcademico periodo) throws Exception {
        String sql = "INSERT INTO PeriodoAcademico (nombrePeriodo, fechaInicio, fechaFin, estado) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, periodo.getNombrePeriodo());
            ps.setDate(2, periodo.getFechaInicio());
            ps.setDate(3, periodo.getFechaFin());
            ps.setString(4, periodo.getEstado());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Error al registrar periodo académico", e);
        }
    }

    @Override
    public void actualizar(PeriodoAcademico periodo) throws Exception {
        String sql = "UPDATE PeriodoAcademico SET nombrePeriodo=?, fechaInicio=?, fechaFin=?, estado=? WHERE idPeriodo=?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, periodo.getNombrePeriodo());
            ps.setDate(2, periodo.getFechaInicio());
            ps.setDate(3, periodo.getFechaFin());
            ps.setString(4, periodo.getEstado());
            ps.setInt(5, periodo.getIdPeriodo());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Error al actualizar periodo académico", e);
        }
    }

    @Override
    public void cambiarEstado(int id, String estado) throws Exception {
        String sql = "UPDATE PeriodoAcademico SET estado=? WHERE idPeriodo=?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, estado);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Error al cambiar estado del periodo académico", e);
        }
    }
}
