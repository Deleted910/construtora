public class Vinculo {

    private String nome;
    private String obra;

    public Vinculo(String nome, String obra) {
        this.nome = nome;
        this.obra = obra;
    }

    public String getObra() {
        return obra;
    }

    public void setObra(String obra) {
        if (obra != null) {
            this.obra = obra;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null) {
            this.nome = nome;
        }
    }
}
