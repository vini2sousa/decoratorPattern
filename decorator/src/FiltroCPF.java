
public class FiltroCPF extends RelatorioPrivacidadeDecorator {
    public FiltroCPF(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String gerarConteudo() {
        return relatorioBase.gerarConteudo()
                .replaceAll("CPF: \\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}", "CPF: ***.***.***-**");
    }
}



