package exerciciosjava.estudando.Exercicio.domain;

public class Professor {
    private String nome;
    private String especialidade;
    private Seminario[] seminarios;

    public Professor(String nome) {
        this.nome = nome;
    }

    public Professor(String nome, String especialidade) {
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public void print() {
        int largura = 45;
        int vazio = 40;
        System.out.println();
        System.out.println("+" + "-".repeat(largura) + "+");
        System.out.println("|                 PROFESSOR                   |");
        System.out.println("+" + "-".repeat(largura) + "+");
        System.out.println(String.format("| Nome: %-38s|", this.nome));
        System.out.println(String.format("| Especialidade: %-29s|", this.especialidade));
        if (this.seminarios == null) {
            return;
        }
        System.out.println("+" + "-".repeat(largura) + "+");
        System.out.println("|                 SEMINÁRIO                   |");
        System.out.println("+" + "-".repeat(largura) + "+");
        for (Seminario seminario : this.seminarios) {
            System.out.println(String.format("| Tema: %-38s|", seminario.getTitulo()));
            System.out.println(String.format("| %-44s|", " "));
            if (seminario.getAlunos() == null || seminario.getAlunos().length == 0) {
                continue;
            }
            System.out.println((String.format("| Alunos: %-36s|", "")));
            for (Aluno aluno : seminario.getAlunos()) {
                System.out.println(String.format("| Nome: %-1s, Idade: %-24d|", aluno.getNome(), aluno.getIdade()));
            }
            if (seminario.getLocal() == null) {
                return;
            }
            String horario = "as 19h";
            System.out.println(String.format("| %-44s|", " "));
            System.out.println(String.format("| %-1s, %-27s|",seminario.getLocal().getEndereço(), horario));
            System.out.println("+" + "-".repeat(largura) + "+");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public Seminario[] getSeminarios() {
        return seminarios;
    }

    public void setSeminarios(Seminario[] seminarios) {
        this.seminarios = seminarios;
    }
}
