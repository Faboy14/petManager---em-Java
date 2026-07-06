package Endereco;

public class Endereco {
    private String numCasa;
    private String cidade;
    private String rua;
    private String bairro;

    public Endereco(String numCasa, String cidade, String rua, String bairro) {
        this.numCasa = numCasa;
        this.cidade = cidade;
        this.rua = rua;
        this.bairro = bairro;
    }

    Endereco(){
        this.numCasa = "";
        this.cidade = "";
        this.rua = "";
        this.bairro = "";
    }

    Endereco(Endereco e){
        this.numCasa = e.getNumCasa();
        this.cidade = e.getCidade();
        this.rua = e.getRua();
        this.bairro = e.getBairro();
    }

    @Override
    public String toString(){
        return this.rua + ", " + this.numCasa + ", " + this.cidade + ", " + this.bairro;
    }

    public Endereco clone(){
        return new Endereco(this);
    }

    public String getNumCasa() {
        return numCasa;
    }

    public void setNumCasa(String numCasa) {
        this.numCasa = numCasa;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }
}
