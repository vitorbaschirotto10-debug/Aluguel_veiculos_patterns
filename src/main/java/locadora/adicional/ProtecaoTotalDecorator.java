package locadora.adicional;

// Decorator concreto: adiciona Proteção Total (+10 sobre o valor do aluguel).
public class ProtecaoTotalDecorator extends AdicionalDecorator {

    private static final double TAXA = 0.10;

    public ProtecaoTotalDecorator(AluguelComponente embrulhado) {
        super(embrulhado);
    }

    @Override
    public double getCusto() {
        return embrulhado.getCusto() + embrulhado.getCusto() * TAXA;
    }

    @Override
    public String getDescricao() {
        return embrulhado.getDescricao() + " + Proteção Total (10%)";
    }
}
