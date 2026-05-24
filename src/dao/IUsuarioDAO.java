package dao;

import java.util.List;

public interface IUsuarioDAO<T> {
    void inserir(T objeto) throws Exception;
    T buscarPorId(int id) throws Exception;
    List<T> listarTodos() throws Exception;
    void atualizar(T objeto) throws Exception;
    void deletar(int id) throws Exception;
}
