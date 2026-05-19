
package CadastroHospital;


public class PacienteInternado extends Paciente {
    private String quarto;
    private String medico;
    

    public PacienteInternado(){
        super();
    }

 
    public PacienteInternado(String quarto,String medico, String nome, float peso , float altura , int idade){
    super(nome, peso, altura, idade);
    this.quarto = quarto;
    this.medico = medico;
    }

    public String getQuarto() {
        return quarto;
    }

    public String getMedico() {
        return medico;
    }

    public void setQuarto(String quarto) {
        this.quarto = quarto;
    }

    public void setMedico(String medico) {
        this.medico = medico;
    }
    
    @Override
    public String toString(){
        return super.toString()+ " " + "Medico: " + medico + " Quarto: " + quarto;
    }
}
    

