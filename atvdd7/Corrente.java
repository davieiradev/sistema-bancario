package atvdd7;

public class Corrente extends Conta {
    

    public Corrente(int num, String nome, double taxa, double saldo){
        super(num, nome, taxa, saldo);

    }

    public void atualizar(){
        super.saque(getTaxa());

    }

}
