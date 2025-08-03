package exerciciosjava.estudando.Exercicio.domain;

public class Local {
    private String endereço;
    private Seminario seminario;


    public Local(String endereço) {
        this.endereço = endereço;
    }

    public Seminario getSeminario() {
        return seminario;
    }

    public void setSeminario(Seminario seminario) {
        this.seminario = seminario;
    }

    public String getEndereço() {
        return endereço;
    }

    public void setEndereço(String endereço) {
        this.endereço = endereço;
    }
}
