public class SistemaRH {
    public static void main(String[] args) {
        Relatorio relatorioBase = new RelatorioFuncionario();

        System.out.println("VISÃO DIRETOR:");
        System.out.println(relatorioBase.gerarConteudo());


        System.out.println("\nVISÃO COLEGAS (Com Filtro CPF):");
        Relatorio visaoColega = new FiltroCPF(relatorioBase);
        System.out.println(visaoColega.gerarConteudo());

        System.out.println("\nVISÃO PÚBLICA (Com Filtro CPF e Salarial):");
        Relatorio visaoPublica = new FiltroSalarial(new FiltroCPF(relatorioBase));
        System.out.println(visaoPublica.gerarConteudo());
    }
}