package atvdd7;

public class Poupa extends Conta{
    
    public Poupa(int num, String nome, double saldo, double taxa){
        super(num, nome, taxa, saldo);
    }

    public void atualizar(){
        super.deposito(getTaxa());
    } 
}
