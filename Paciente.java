
package CadastroHospital;

public abstract class Paciente { // "abstract" tonra a classe abstrata
    private String nome;
    private float peso, altura, imc;
    private int idade;
    
    public Paciente(){
        
    }

    public Paciente(String nome, float peso, float altura, int idade) {
        this.nome = nome;
        this.peso = peso;
        this.altura = altura;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public float getPeso() {
        return peso;
    }

    public float getAltura() {
        return altura;
    }

    public int getIdade() {
        return idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
    
    @Override // subscrever , serve para não modificar apenas reescrever
    public String toString(){
        return "Nome: " + nome + " Idade: " + idade + " Pese: " + peso + " Altura: " + altura;
    }
    
}
