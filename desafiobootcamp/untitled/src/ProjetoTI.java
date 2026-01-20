// Herança
class ProjetoTI extends Projeto {

    public ProjetoTI(String codigo) {
        super(codigo);
    }

    @Override
    public String getDescricao() {
        return "Projeto de Tecnologia da Informação - Código: " + getCodigo();
    }
}