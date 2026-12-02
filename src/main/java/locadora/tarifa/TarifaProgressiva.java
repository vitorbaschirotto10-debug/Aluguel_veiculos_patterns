package locadora.tarifa;

import locadora.modelo.Veiculo;

public class TarifaProgressiva implements TarifaStrategy {

    private static final int DIAS_LIMITE = 7;
    private static final double DESCONTO = 0.15;

    @Override
    public double calcular(Veiculo veiculo, int dias) {
        int diasCheios = Math.min(dias, DIAS_LIMITE);
        int diasExcedentes = dias - diasCheios;

        double valor = (diasCheios * veiculo.getValorDiaria())
                    + (diasExcedentes * veiculo.getValorDiaria() * (1 - DESCONTO));

        return valor;
    }

    @Override
    public String getNome() {
        return "Progressiva";
    }
}
