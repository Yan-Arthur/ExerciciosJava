package exerciciosjava.estudando.Exercicio.test;

import exerciciosjava.estudando.Exercicio.domain.Aluno;
import exerciciosjava.estudando.Exercicio.domain.Local;
import exerciciosjava.estudando.Exercicio.domain.Professor;
import exerciciosjava.estudando.Exercicio.domain.Seminario;

public class ExercicoTest01 {
    public static void main(String[] args) {
        Local local = new Local("Rua do Multirão");

        Aluno aluno = new Aluno("Lucas", 19);
        Aluno aluno2 = new Aluno("Pedro", 21);
        Aluno aluno3 = new Aluno("Layla", 19);
        Aluno[] alunosPaticipantes = {aluno, aluno2, aluno3};

        Professor professor = new Professor("Leandro", "Desenvolvedor Back-End");
        Seminario seminario = new Seminario("Desenvolvimento em POO", alunosPaticipantes, local);
        Seminario[] seminariosParaParticipar = {seminario};

        professor.setSeminarios(seminariosParaParticipar);

        professor.print();
    }
}
