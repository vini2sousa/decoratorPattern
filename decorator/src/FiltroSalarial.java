public class FiltroSalarial extends RelatorioPrivacidadeDecorator {
    public FiltroSalarial(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String gerarConteudo() {
        return relatorioBase.gerarConteudo()
                .replaceAll("\\| SALÁRIO: R\\$ [\\d.,]+", "| SALÁRIO: [ACESSO RESTRITO]");
    }
}