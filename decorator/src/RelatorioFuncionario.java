public class RelatorioFuncionario implements Relatorio {
    @Override
    public String gerarConteudo() {
        return "NOME: João Silva | CPF: 123.456.789-00 | SALÁRIO: R$ 5.000,00";
    }
}