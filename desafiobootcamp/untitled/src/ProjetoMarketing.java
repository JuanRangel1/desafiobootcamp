// Herança
class ProjetoMarketing extends Projeto {

    public ProjetoMarketing(String codigo) {
        super(codigo);
    }

    @Override
    public String getDescricao() {
        return "Projeto de Marketing - Código: " + getCodigo();
    }
}