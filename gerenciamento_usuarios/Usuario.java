package aula_01.gerenciamento_usuarios;

public class Usuario {

    private final String nome;
    private final String email;

    public Usuario(String nome, String email) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("-> Nome inválido!");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("-> Email inválido!");
        }

        nome = nome.trim();
        email = email.trim();

        if (!email.contains("@")) {
            throw new IllegalArgumentException("-> Email inválido!");
        }

        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

}