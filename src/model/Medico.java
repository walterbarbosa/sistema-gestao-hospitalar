package model;

public class Medico extends Pessoa {
    private String crm;
    private Especialidade especialidade;

    public Medico(String nome, String cpf, String telefone, String crm, Especialidade especialidade) {
        super(nome, cpf, telefone);
        this.crm = crm;
        this.especialidade = especialidade;
    }

    public String getCrm() {
        return crm;
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public String getTipo() {
        return "Médico";
    }
}
