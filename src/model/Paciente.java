package model;

public class Paciente extends Pessoa  {
    private String convenio;
    private int idade;
    
    
    public Paciente(String nome, String cpf, String telefone, String convenio, int idade) {
        super(nome, cpf, telefone);
        this.convenio = convenio;
        setIdade(idade);
    }

    public String getConvenio() {
        return convenio;
    }

    public int getIdade() {
        return idade;
    }

    public void setConvenio(String convenio) {
        this.convenio = convenio;
    }

    public void setIdade(int idade) {
        if (idade >= 0) {
           this.idade = idade; 
        }
        
    }

    @Override
    public String getTipo() {
        return "Paciente";
    }
}
