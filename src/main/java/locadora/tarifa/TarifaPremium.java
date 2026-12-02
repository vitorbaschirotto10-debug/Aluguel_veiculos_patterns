package locadora.tarifa;

import locadora.modelo.Veiculo;

public class TarifaPremium implements TarifaStrategy {

    private static final double VALOR_DIARIA_MINIMO = 140.0;
    private static final double ACRESCIMO = 0.15;

    @Override
    public double calcular(Veiculo veiculo, int dias) {
        double valor = veiculo.getValorDiaria() * dias;
        if (veiculo.getValorDiaria() >= VALOR_DIARIA_MINIMO) {
            valor += valor * ACRESCIMO;
        }
        return valor;
    }

    @Override
    public String getNome() {
        return "Premium";
    }
}
