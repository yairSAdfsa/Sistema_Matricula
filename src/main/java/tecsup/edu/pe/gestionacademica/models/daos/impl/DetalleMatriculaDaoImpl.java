package tecsup.edu.pe.gestionacademica.models.daos.impl;

import tecsup.edu.pe.gestionacademica.models.daos.DetalleMatriculaDao;
import tecsup.edu.pe.gestionacademica.models.entities.DetalleMatricula;
import tecsup.edu.pe.gestionacademica.utils.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleMatriculaDaoImpl implements DetalleMatriculaDao {

    @Override
    public void registrar(DetalleMatricula detalle) throws Exception {
        String sql = "INSERT INTO DetalleMatricula (idMatricula, idCurso, estado) VALUES (?, ?, ?)";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, detalle.getIdMatricula());
            ps.setInt(2, detalle.getIdCurso());
            ps.setString(3, detalle.getEstado());
            ps.executeUpdate();
        }
    }

    @Override
    public void actualizar(DetalleMatricula detalle) throws Exception {
        String sql = "UPDATE DetalleMatricula SET idCurso=?, estado=? WHERE idDetalle=?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, detalle.getIdCurso());
            ps.setString(2, detalle.getEstado());
            ps.setInt(3, detalle.getIdDetalle());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(int idDetalle) throws Exception {
        String sql = "DELETE FROM DetalleMatricula WHERE idDetalle=?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idDetalle);
            ps.executeUpdate();
        }
    }

    @Override
    public DetalleMatricula obtenerPorId(int idDetalle) throws Exception {
        String sql = "SELECT dm.*, m.idAlumno, m.idPeriodo, a.nombres, a.apellidos, c.nombre AS cursoNombre, p.nombrePeriodo " +
                "FROM DetalleMatricula dm " +
                "JOIN Matricula m ON dm.idMatricula = m.idMatricula " +
                "JOIN Alumno a ON m.idAlumno = a.idAlumno " +
                "JOIN Curso c ON dm.idCurso = c.idCurso " +
                "JOIN PeriodoAcademico p ON m.idPeriodo = p.idPeriodo " +
                "WHERE dm.idDetalle=?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idDetalle);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                DetalleMatricula detalle = new DetalleMatricula();
                detalle.setIdDetalle(rs.getInt("idDetalle"));
                detalle.setIdMatricula(rs.getInt("idMatricula"));
                detalle.setIdCurso(rs.getInt("idCurso"));
                detalle.setEstado(rs.getString("estado"));
                detalle.setAlumnoNombre(rs.getString("nombres") + " " + rs.getString("apellidos"));
                detalle.setCursoNombre(rs.getString("cursoNombre"));
                detalle.setPeriodoNombre(rs.getString("nombrePeriodo"));
                return detalle;
            }
            return null;
        }
    }

    @Override
    public List<DetalleMatricula> listar() throws Exception {
        String sql = "SELECT dm.*, m.idAlumno, m.idPeriodo, a.nombres, a.apellidos, c.nombre AS cursoNombre, p.nombrePeriodo " +
                "FROM DetalleMatricula dm " +
                "JOIN Matricula m ON dm.idMatricula = m.idMatricula " +
                "JOIN Alumno a ON m.idAlumno = a.idAlumno " +
                "JOIN Curso c ON dm.idCurso = c.idCurso " +
                "JOIN PeriodoAcademico p ON m.idPeriodo = p.idPeriodo";
        List<DetalleMatricula> lista = new ArrayList<>();
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DetalleMatricula detalle = new DetalleMatricula();
                detalle.setIdDetalle(rs.getInt("idDetalle"));
                detalle.setIdMatricula(rs.getInt("idMatricula"));
                detalle.setIdCurso(rs.getInt("idCurso"));
                detalle.setEstado(rs.getString("estado"));
                detalle.setAlumnoNombre(rs.getString("nombres") + " " + rs.getString("apellidos"));
                detalle.setCursoNombre(rs.getString("cursoNombre"));
                detalle.setPeriodoNombre(rs.getString("nombrePeriodo"));
                lista.add(detalle);
            }
        }
        return lista;
    }

    @Override
    public List<DetalleMatricula> listarPorMatricula(int idMatricula) throws Exception {
        String sql = "SELECT dm.*, c.nombre AS cursoNombre " +
                "FROM DetalleMatricula dm " +
                "JOIN Curso c ON dm.idCurso = c.idCurso " +
                "WHERE dm.idMatricula=?";
        List<DetalleMatricula> lista = new ArrayList<>();
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMatricula);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DetalleMatricula detalle = new DetalleMatricula();
                detalle.setIdDetalle(rs.getInt("idDetalle"));
                detalle.setIdMatricula(rs.getInt("idMatricula"));
                detalle.setIdCurso(rs.getInt("idCurso"));
                detalle.setEstado(rs.getString("estado"));
                detalle.setCursoNombre(rs.getString("cursoNombre"));
                lista.add(detalle);
            }
        }
        return lista;
    }
}
