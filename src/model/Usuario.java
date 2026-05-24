package model;

public class Usuario {

    private int id;
    private String nome;
    private String biografia;
    private String telefone;
    private String senha;

    public Usuario() {}

    public Usuario(int id, String nome, String biografia, String telefone, String senha) {
        this.id = id;
        this.nome = nome;
        this.biografia = biografia;
        this.telefone = telefone;
        this.senha = senha;
    }

    public Usuario(String nome, String biografia, String telefone, String senha) {
        this.nome = nome;
        this.biografia = biografia;
        this.telefone = telefone;
        this.senha = senha;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getBiografia() { return biografia; }
    public void setBiografia(String biografia) { this.biografia = biografia; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    @Override
    public String toString() {
        return "Usuario{id=" + id + ", nome='" + nome + "', biografia='" + biografia
                + "', telefone='" + telefone + "'}";
    }
}
