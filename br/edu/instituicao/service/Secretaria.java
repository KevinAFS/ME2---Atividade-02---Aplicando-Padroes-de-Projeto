import java.util.ArrayList;

/* 
import br.edu.instituicao.factory.PessoaFactory;
import br.edu.instituicao.model.*;
*/

/**
 * [PADRAO] Singleton
 * Garante que exista apenas uma instância da Secretaria
 * em toda a aplicação, centralizando o gerenciamento
 * acadêmico da instituição.
 */

public class Secretaria {

    private static Secretaria instancia;

    private ArrayList<Pessoa> totalmembros;

    private Secretaria(){
        totalmembros = new ArrayList<>();
    }

    public static Secretaria getInstance() {

        if (instancia == null) {
            instancia = new Secretaria();
        }

        return instancia;
    }

    public Aluno cadastrarAluno (String nome, String cpf, String email, String matricula){

        Pessoa pessoa = PessoaFactory.criarPessoa(
        "aluno",
        nome,
        cpf,
        email,
        matricula,
        null
        );

        totalmembros.add(pessoa);

        return (Aluno) pessoa;
    } 

    public void cadastrarProfessor(String nome, String cpf, String email, String siape, String senha){

        Pessoa pessoa = PessoaFactory.criarPessoa(
        "professor",
        nome,
        cpf,
        email,
        siape,
        senha
        );

        totalmembros.add(pessoa);
    }

    public void cadastrarCoordenador(String nome, String cpf, String email, String siape, String senha){

        Pessoa pessoa = PessoaFactory.criarPessoa(
        "coordenador",
        nome,
        cpf,
        email,
        siape,
        senha
        );

        totalmembros.add(pessoa);
    }

    public void listarMembros(){

        for (Pessoa p : totalmembros){

            if (p instanceof Aluno){

                Aluno aluno = (Aluno) p;

                System.out.println ("Aluno:");
                System.out.println ("ID Aluno: " + aluno.getIdAluno());
                System.out.println ("Matricula: " + aluno.getMatricula());
                System.out.println ("Nome: " + aluno.getNome());
                System.out.println ("CPF: " + aluno.getCpf());
                System.out.println ("Email: " + aluno.getEmail());
                System.out.println ();

            } else if (p instanceof Professor){

                Professor professor = (Professor) p;

                System.out.println ("Professor: ");
                System.out.println ("ID: " + professor.getIdProfessor());
                System.out.println ("Nome: " + professor.getNome());
                System.out.println ("CPF: " + professor.getCpf());
                System.out.println ("Email: " + professor.getEmail());
                System.out.println ();
            }
        }
    }

    public Aluno buscarAluno(String identificador) {

        for (Pessoa p : totalmembros) {
            if (p instanceof Aluno a) {
                if (a.getMatricula().equals(identificador) || a.getNome().equalsIgnoreCase(identificador)) {
                    return a;
                }
            }
        }
        return null;
    }

public void lancarNota(String id, String materia, double valor){
        Aluno aluno = buscarAluno(id);
        if (aluno != null){
            aluno.getNotas().add(new Nota(materia, valor));
        }
    }

public boolean autenticarFuncionario(String siape, String senha){
        for (Pessoa p : totalmembros){
            if (p instanceof Professor prof){
                if (prof.getSiape().equals(siape)){
                    return prof.login(senha);
                }
            }
        }
        return false;
    }



}
