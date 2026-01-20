abstract class Projeto {
    private String codigo;

    public Projeto(String codigo) {
        this.codigo = codigo;
    }

    // Encapsulamento
    public String getCodigo() {
        return codigo;
    }

    // Abstração + Polimorfismo
    public abstract String getDescricao();
}