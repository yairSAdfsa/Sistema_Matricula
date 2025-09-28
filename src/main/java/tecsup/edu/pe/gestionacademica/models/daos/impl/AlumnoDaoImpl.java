package tecsup.edu.pe.gestionacademica.models.daos.impl;

import tecsup.edu.pe.gestionacademica.models.daos.AlumnoDao;
import tecsup.edu.pe.gestionacademica.models.entities.Alumno;
import tecsup.edu.pe.gestionacademica.utils.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDaoImpl implements AlumnoDao {

    @Override
    public void insertar(Alumno alumno) throws Exception {
        String sql = "INSERT INTO Alumno (codigoAlumno, nombres, apellidos, dni, email, telefono, direccion, fechaNacimiento, estado) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, alumno.getCodigoAlumno());
            ps.setString(2, alumno.getNombres());
            ps.setString(3, alumno.getApellidos());
            ps.setString(4, alumno.getDni());
            ps.setString(5, alumno.getEmail());
            ps.setString(6, alumno.getTelefono());
            ps.setString(7, alumno.getDireccion());

            if (alumno.getFechaNacimiento() != null) {
                ps.setDate(8, alumno.getFechaNacimiento());
            } else {
                ps.setNull(8, Types.DATE);
            }

            ps.setString(9, alumno.getEstado() == null ? "activo" : alumno.getEstado());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    alumno.setIdAlumno(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public void actualizar(Alumno alumno) throws Exception {
        String sql = "UPDATE Alumno SET codigoAlumno = ?, nombres = ?, apellidos = ?, dni = ?, email = ?, telefono = ?, direccion = ?, fechaNacimiento = ?, estado = ? " +
                "WHERE idAlumno = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, alumno.getCodigoAlumno());
            ps.setString(2, alumno.getNombres());
            ps.setString(3, alumno.getApellidos());
            ps.setString(4, alumno.getDni());
            ps.setString(5, alumno.getEmail());
            ps.setString(6, alumno.getTelefono());
            ps.setString(7, alumno.getDireccion());

            if (alumno.getFechaNacimiento() != null) {
                ps.setDate(8, alumno.getFechaNacimiento());
            } else {
                ps.setNull(8, Types.DATE);
            }

            ps.setString(9, alumno.getEstado());
            ps.setInt(10, alumno.getIdAlumno());

            ps.executeUpdate();
        }
    }

    @Override
    public Alumno buscarPorId(int idAlumno) throws Exception {
        String sql = "SELECT * FROM Alumno WHERE idAlumno = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idAlumno);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    @Override
    public Alumno buscarPorCodigo(String codigoAlumno) throws Exception {
        String sql = "SELECT * FROM Alumno WHERE codigoAlumno = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigoAlumno);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Alumno> listar() throws Exception {
        List<Alumno> lista = new ArrayList<>();
        String sql = "SELECT * FROM Alumno ORDER BY apellidos, nombres";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }
        return lista;
    }

    @Override
    public void cambiarEstado(int idAlumno, String estado) throws Exception {
        String sql = "UPDATE Alumno SET estado = ? WHERE idAlumno = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, estado);
            ps.setInt(2, idAlumno);
            ps.executeUpdate();
        }
    }

    private Alumno mapRow(ResultSet rs) throws SQLException {
        Alumno a = new Alumno();
        a.setIdAlumno(rs.getInt("idAlumno"));
        a.setCodigoAlumno(rs.getString("codigoAlumno"));
        a.setNombres(rs.getString("nombres"));
        a.setApellidos(rs.getString("apellidos"));
        a.setDni(rs.getString("dni"));
        a.setEmail(rs.getString("email"));
        a.setTelefono(rs.getString("telefono"));
        a.setDireccion(rs.getString("direccion"));
        a.setFechaNacimiento(rs.getDate("fechaNacimiento"));
        a.setEstado(rs.getString("estado"));
        return a;
    }
}
