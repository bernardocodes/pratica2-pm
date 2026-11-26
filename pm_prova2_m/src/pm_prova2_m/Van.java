package pm_prova2_m;

public class Van extends Veiculo{

    private int qtd_max_passageiros;
    private char avaliacao;

    public Van(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem,
            StatusVeiculo status, int qtd_max_passageiros, char avaliacao) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        //TODO Auto-generated constructor stub
    }

    @Override
    public void exibirDetalhes() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'exibirDetalhes'");
    }

    @Override
    public boolean possuiSeguroEspecial() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'possuiSeguroEspecial'");
    }
    
    public static void inspecao(){//pode ser inspecionada
        System.out.println("van inspecionada");
    }
}
