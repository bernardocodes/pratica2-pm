package pm_prova2_m;

public class AluguelPremiun extends Aluguel{

    public AluguelPremiun(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente, quantidadeDias, valorTotal, status);
        //TODO Auto-generated constructor stub
    }

    @Override
    public void exibirDetalhes() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'exibirDetalhes'");
    }

    @Override
    public boolean possuiSeguroIncluso() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'possuiSeguroIncluso'");
    }

    //km ilimitados
    //possui seguro incluso
    
}
