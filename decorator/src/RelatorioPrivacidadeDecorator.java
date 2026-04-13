public abstract class RelatorioPrivacidadeDecorator implements Relatorio {
    protected Relatorio relatorioBase;

    public RelatorioPrivacidadeDecorator(Relatorio relatorio) {
        this.relatorioBase = relatorio;
    }
}