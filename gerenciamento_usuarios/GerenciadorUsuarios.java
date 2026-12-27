package aula_01.gerenciamento_usuarios;

import java.util.ArrayList;

public class GerenciadorUsuarios {

    private final ArrayList<Usuario> usuarios = new ArrayList<>();

    public void cadastrarUsuario(String nome, String email) {
        usuarios.add(new Usuario(nome, email));
    }

    public void listarUsuarios() {
        System.out.println("\nLista de usuarios cadastrador com sucesso:");

        for (Usuario usuario : usuarios) {
            System.out.println("Nome: " + usuario.getNome() + "\nEmail: " + usuario.getEmail());
            System.out.println();
        }

        System.out.println("Numero de usuarios: " + usuarios.size());
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        if (email == null) {
            return null;
        }
        for (Usuario usuario : usuarios) {
            if (email.equals(usuario.getEmail())) {
                return usuario;
            }
        }
        return null;
    }

    public boolean removerUsuario(String email) {
        return usuarios.remove(buscarUsuarioPorEmail(email));
    }
}
