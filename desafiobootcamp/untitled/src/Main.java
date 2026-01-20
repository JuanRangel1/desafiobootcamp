public class Main {
    public static void main(String[] args) {

        // Polimorfismo
        Projeto projeto1 = new ProjetoTI("TI-CloudSync");
        Projeto projeto2 = new ProjetoMarketing("MKT-Campanha2026");

        System.out.println(projeto1.getDescricao());
        System.out.println(projeto2.getDescricao());
    }
}