package dao;

import model.Usuario;
import util.ConexaoBanco;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO implements IUsuarioDAO<Usuario> {

    @Override
    public void inserir(Usuario usuario) throws Exception {
        String sql = "INSERT INTO usuario (nome, biografia, telefone, senha) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getBiografia());
            ps.setString(3, usuario.getTelefone());
            ps.setString(4, usuario.getSenha());
            ps.executeUpdate();

            System.out.println("Usuário inserido com sucesso!");
        }
    }

    @Override
    public Usuario buscarPorId(int id) throws Exception {
        String sql = "SELECT * FROM usuario WHERE id = ?";
        Usuario usuario = null;

        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                usuario = new Usuario(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("biografia"),
                    rs.getString("telefone"),
                    rs.getString("senha")
                );
            }
        }
        return usuario;
    }

    @Override
    public List<Usuario> listarTodos() throws Exception {
        String sql = "SELECT * FROM usuario ORDER BY id";
        List<Usuario> lista = new ArrayList<>();

        try (Connection con = ConexaoBanco.getConexao();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Usuario u = new Usuario(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("biografia"),
                    rs.getString("telefone"),
                    rs.getString("senha")
                );
                lista.add(u);
            }
        }
        return lista;
    }

    @Override
    public void atualizar(Usuario usuario) throws Exception {
        String sql = "UPDATE usuario SET nome = ?, biografia = ?, telefone = ?, senha = ? WHERE id = ?";

        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getBiografia());
            ps.setString(3, usuario.getTelefone());
            ps.setString(4, usuario.getSenha());
            ps.setInt(5, usuario.getId());

            int linhas = ps.executeUpdate();
            if (linhas > 0) {
                System.out.println("Usuário atualizado com sucesso!");
            } else {
                System.out.println("Nenhum usuário encontrado com esse ID.");
            }
        }
    }

    @Override
    public void deletar(int id) throws Exception {
        String sql = "DELETE FROM usuario WHERE id = ?";

        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int linhas = ps.executeUpdate();
            if (linhas > 0) {
                System.out.println("Usuário removido com sucesso!");
            } else {
                System.out.println("Nenhum usuário encontrado com esse ID.");
            }
        }
    }
}
