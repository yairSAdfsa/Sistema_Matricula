package tecsup.edu.pe.gestionacademica.models.daos.impl;
import tecsup.edu.pe.gestionacademica.models.daos.CursoDao;
import tecsup.edu.pe.gestionacademica.models.entities.Curso;
import tecsup.edu.pe.gestionacademica.utils.ConexionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDaoImpl implements CursoDao {

    @Override
    public void registrar(Curso curso) throws Exception {
        String sql = "INSERT INTO Curso (codigo, nombre, creditos, estado) VALUES (?,?,?,?)";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, curso.getCodigo());
            ps.setString(2, curso.getNombre());
            ps.setInt(3, curso.getCreditos());
            ps.setString(4, curso.getEstado() == null ? "activo" : curso.getEstado());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    curso.setIdCurso(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public void actualizar(Curso curso) throws Exception {
        String sql = "UPDATE Curso SET codigo = ?, nombre = ?, creditos = ?, estado = ? WHERE idCurso = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, curso.getCodigo());
            ps.setString(2, curso.getNombre());
            ps.setInt(3, curso.getCreditos());
            ps.setString(4, curso.getEstado());
            ps.setInt(5, curso.getIdCurso());
            ps.executeUpdate();
        }
    }

    @Override
    public Curso obtenerPorId(int idCurso) throws Exception {
        String sql = "SELECT * FROM Curso WHERE idCurso = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCurso);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    @Override
    public Curso obtenerPorCodigo(String codigo) throws Exception {
        String sql = "SELECT * FROM Curso WHERE codigo = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Curso> listar() throws Exception {
        List<Curso> lista = new ArrayList<>();
        String sql = "SELECT * FROM Curso ORDER BY nombre";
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
    public void cambiarEstado(int idCurso, String estado) throws Exception {
        String sql = "UPDATE Curso SET estado = ? WHERE idCurso = ?";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, estado);
            ps.setInt(2, idCurso);
            ps.executeUpdate();
        }
    }

    private Curso mapRow(ResultSet rs) throws SQLException {
        Curso c = new Curso();
        c.setIdCurso(rs.getInt("idCurso"));
        c.setCodigo(rs.getString("codigo"));
        c.setNombre(rs.getString("nombre"));
        c.setCreditos(rs.getInt("creditos"));
        c.setEstado(rs.getString("estado"));
        return c;
    }
}
