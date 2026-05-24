package controller;

import dao.UsuarioDAO;
import model.Usuario;

import java.util.List;

public class UsuarioController {

    private final UsuarioDAO dao;

    public UsuarioController() {
        this.dao = new UsuarioDAO();
    }

    public void cadastrarUsuario(String nome, String biografia, String telefone, String senha) {
        try {
            Usuario u = new Usuario(nome, biografia, telefone, senha);
            dao.inserir(u);
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar usuário: " + e.getMessage());
        }
    }

    public Usuario buscarUsuario(int id) {
        try {
            Usuario u = dao.buscarPorId(id);
            if (u == null) {
                System.out.println("Usuário não encontrado.");
            }
            return u;
        } catch (Exception e) {
            System.out.println("Erro ao buscar usuário: " + e.getMessage());
            return null;
        }
    }

    public List<Usuario> listarUsuarios() {
        try {
            return dao.listarTodos();
        } catch (Exception e) {
            System.out.println("Erro ao listar usuários: " + e.getMessage());
            return null;
        }
    }

    public void atualizarUsuario(int id, String nome, String biografia, String telefone, String senha) {
        try {
            Usuario u = new Usuario(id, nome, biografia, telefone, senha);
            dao.atualizar(u);
        } catch (Exception e) {
            System.out.println("Erro ao atualizar usuário: " + e.getMessage());
        }
    }

    public void deletarUsuario(int id) {
        try {
            dao.deletar(id);
        } catch (Exception e) {
            System.out.println("Erro ao deletar usuário: " + e.getMessage());
        }
    }
}
