package locadora.tarifa;

import locadora.modelo.Veiculo;

public interface TarifaStrategy {

    double calcular(Veiculo veiculo, int dias);

    String getNome();
}
