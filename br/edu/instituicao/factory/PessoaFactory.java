/**
 * [PADRAO] Factory Method
 * Centraliza a criação de objetos do tipo Pessoa,
 * desacoplando a lógica de instanciação da classe Main.
 */

public class PessoaFactory {

    public static Pessoa criarPessoa(String tipo, String nome, String cpf, String email, String codigo, String senha) {

        if (tipo.equalsIgnoreCase("aluno")) {

            return new Aluno(nome, cpf, email, codigo);

        } else if (tipo.equalsIgnoreCase("professor")) {

            return new Professor(nome, cpf, email, senha, codigo);

        } else if (tipo.equalsIgnoreCase("coordenador")) {

            return new Coordenador(nome, cpf, email, senha, codigo);
        }

        return null;
    }
}
