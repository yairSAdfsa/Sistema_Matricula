package tecsup.edu.pe.gestionacademica.models.daos.impl;

import tecsup.edu.pe.gestionacademica.models.daos.MatriculaDao;
import tecsup.edu.pe.gestionacademica.models.entities.Matricula;
import tecsup.edu.pe.gestionacademica.utils.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDaoImpl implements MatriculaDao {

    @Override
    public void registrar(Matricula matricula) throws Exception {
        String sql = "INSERT INTO Matricula (idAlumno, idPeriodo, fechaMatricula, estado) VALUES (?,?,?,?)";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, matricula.getIdAlumno());
            ps.setInt(2, matricula.getIdPeriodo());
            ps.setDate(3, matricula.getFechaMatricula());
            ps.setString(4, matricula.getEstado());
            ps.executeUpdate();
        }
    }

    @Override
    public void actualizar(Matricula matricula) throws Exception {
        String sql = "UPDATE Matricula SET idAlumno=?, idPeriodo=?, fechaMatricula=?, estado=? WHERE idMatricula=?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, matricula.getIdAlumno());
            ps.setInt(2, matricula.getIdPeriodo());
            ps.setDate(3, matricula.getFechaMatricula());
            ps.setString(4, matricula.getEstado());
            ps.setInt(5, matricula.getIdMatricula());
            ps.executeUpdate();
        }
    }

    @Override
    public void cambiarEstado(int id, String estado) throws Exception {
        String sql = "UPDATE Matricula SET estado=? WHERE idMatricula=?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    @Override
    public Matricula obtenerPorId(int id) throws Exception {
        String sql = "SELECT * FROM Matricula WHERE idMatricula=?";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Matricula m = new Matricula();
                m.setIdMatricula(rs.getInt("idMatricula"));
                m.setIdAlumno(rs.getInt("idAlumno"));
                m.setIdPeriodo(rs.getInt("idPeriodo"));
                m.setFechaMatricula(rs.getDate("fechaMatricula"));
                m.setEstado(rs.getString("estado"));
                return m;
            }
        }
        return null;
    }

    @Override
    public List<Matricula> listar() throws Exception {
        List<Matricula> lista = new ArrayList<>();
        String sql = "SELECT m.idMatricula, m.idAlumno, m.idPeriodo, m.fechaMatricula, m.estado, " +
                "CONCAT(a.nombres,' ',a.apellidos) AS alumnoNombre, " +
                "p.nombrePeriodo AS periodoNombre " +
                "FROM Matricula m " +
                "JOIN Alumno a ON m.idAlumno = a.idAlumno " +
                "JOIN PeriodoAcademico p ON m.idPeriodo = p.idPeriodo";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Matricula m = new Matricula();
                m.setIdMatricula(rs.getInt("idMatricula"));
                m.setIdAlumno(rs.getInt("idAlumno"));
                m.setIdPeriodo(rs.getInt("idPeriodo"));
                m.setFechaMatricula(rs.getDate("fechaMatricula"));
                m.setEstado(rs.getString("estado"));
                m.setAlumnoNombre(rs.getString("alumnoNombre"));
                m.setPeriodoNombre(rs.getString("periodoNombre"));
                lista.add(m);
            }
        }
        return lista;
    }
}
