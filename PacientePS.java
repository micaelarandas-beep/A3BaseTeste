
package CadastroHospital;


public class PacientePS extends Paciente {
    private int prioridade;
    private boolean atendido;

    public PacientePS() {
    }

    public PacientePS(int prioridade, boolean atendido, String nome, float peso, float altura, int idade) {
        super(nome, peso, altura, idade);
        this.prioridade = prioridade;
        this.atendido = atendido;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public boolean isAtendido() {
        return atendido;
    }

    public void setPrioridade(int prioridade) {
        this.prioridade = prioridade;
    }

    public void setAtendido(boolean atendido) {
        this.atendido = atendido;
    }

    @Override
   public String toString(){
       return super.toString()+ "Prioridade: " + prioridade + "Atendido: " + atendido;
   }    
    
    
}
