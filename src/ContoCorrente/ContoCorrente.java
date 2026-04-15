package ContoCorrente;

public abstract class ContoCorrente {
    protected int deposito;

    public ContoCorrente(int depositoIniziale) {
        if (depositoIniziale < 0)
            throw new IllegalArgumentException("Deposito iniziale negativo non ammesso");
        this.deposito = depositoIniziale;
    }

    public int getDeposito() {
        return deposito;
    }
    //i seguenti metodi saranno concretizzati nelle implementazioni
    public abstract void deposita(int importo);

    public abstract void preleva (int importo);

}
