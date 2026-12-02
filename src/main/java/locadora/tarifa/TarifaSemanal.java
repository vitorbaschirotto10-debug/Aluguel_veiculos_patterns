package locadora.tarifa;

import locadora.modelo.Veiculo;

public class TarifaSemanal implements TarifaStrategy {

    private static final int DIAS_MINIMOS_DESCONTO = 7;
    private static final double DESCONTO = 0.10;

    @Override
    public double calcular(Veiculo veiculo, int dias) {
        double valor = veiculo.getValorDiaria() * dias;
        if (dias >= DIAS_MINIMOS_DESCONTO) {
            valor -= valor * DESCONTO;
        }
        return valor;
    }

    @Override
    public String getNome() {
        return "Semanal";
    }
}
