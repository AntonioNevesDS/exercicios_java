public class pessoa {
    
    private int idade;
    private int peso;
    private String nome;
    private float altura;

   
//metodos get e set
    public void setIdade(int idade){
        this.idade = idade;
    }
    public int getIdade(){
        return this.idade;
    }

    public void setPeso(int peso){
        this.peso = peso;
    }
    public int getPeso(){
        return this.peso;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    public String getNomeI(){
        return this.nome;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }
    public float getAltura(){
        return this.altura;
    }  

    @Override
    public String toString() {
        return "Nome: " + nome + ", Idade: " + idade + ", Peso: " + peso + ", Altura: " + altura;
    } 

}

    

