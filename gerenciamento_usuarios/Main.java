package aula_01.gerenciamento_usuarios;

class Main {
        public static void main(String[] args) {

                GerenciadorUsuarios gerenciador = new GerenciadorUsuarios();
                
                try {

                        gerenciador.cadastrarUsuario("Ana", "ana@email.com");

                        gerenciador.cadastrarUsuario("Pedro", "pedro@email.com");

                        gerenciador.cadastrarUsuario("Maria", "maria.email.com");

                        gerenciador.listarUsuarios();

                        gerenciador.removerUsuario("maria@email.com");
                }
                catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                }

                gerenciador.listarUsuarios();
        }

}