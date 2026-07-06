package Pet;
import Endereco.Endereco;
import Enums.*;

public class Pet {
    private String nome;
    private String apelido;
    Sexo sexoPet;
    Tipo tipoPet;
    Endereco endereco;
    double peso;
    double idade;
    String raca;

    public Pet(){
        this.nome = "NÃO INFORMADO";
        this.apelido = "NÃO INFORMADO";
        this.endereco = null;
        this.peso = 0;
        this.idade = 0;
        this.raca = "NÃO INFORMADO";
    }

    public Pet(String nome, String apelido, Sexo sexoPet, Tipo tipoPet, Endereco endereco, double peso, double idade, String raca) {
        this.nome = nome;
        this.apelido = apelido;
        this.sexoPet = sexoPet;
        this.tipoPet = tipoPet;
        this.endereco = endereco;
        this.peso = peso;
        this.idade = idade;
        this.raca = raca;
    }

    @Override
    public String toString() {
        return "Pet {" +
                "nome='" + nome + '\'' +
                ", apelido='" + apelido + '\'' +
                ", sexoPet=" + sexoPet +
                ", tipoPet=" + tipoPet +
                ", endereco=" + ((endereco == null) ? "Não informado." : endereco) +
                ", peso=" + ((peso <= 0) ? "Não informado." : peso) +
                ", idade=" + ((idade <= 0) ? "Não informado." : idade) +
                ", raca='" + ((raca.isEmpty()) ? "Não informado." : raca) + '\'' +
                '}';
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getApelido() {
        return apelido;
    }

    public void setApelido(String apelido) {
        this.apelido = apelido;
    }

    public Sexo getSexoPet() {
        return sexoPet;
    }

    public void setSexoPet(Sexo sexoPet) {
        this.sexoPet = sexoPet;
    }

    public Tipo getTipoPet() {
        return tipoPet;
    }

    public void setTipoPet(Tipo tipoPet) {
        this.tipoPet = tipoPet;
    }

    public Endereco getEndereco() {
        return this.endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getIdade() {
        return idade;
    }

    public void setIdade(double idade) {
        this.idade = idade;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }
}
