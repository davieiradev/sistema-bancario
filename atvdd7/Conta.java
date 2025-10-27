package atvdd7;

public abstract class Conta {
    private int num;
    private String nome;
    private double taxa;
    private double saldo;

    public Conta(int num, String nome, double taxa, double saldo){
        this.nome = nome;
        this.num = num;
        this.taxa = taxa;
        this.saldo =saldo;
    }

    public int getNum(){
        return this.num;
    }

    public void setNum(int num){
        this.num = num;
    }

    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        this. nome = nome;
    }

    public double getTaxa(){
        return this.taxa;
    }

    public void setTaxa(double taxa){
        this.taxa = taxa;
    }

    public double getSaldo(){
        return this.saldo;
    }

    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

    public void saque(double valor){
        this.saldo -= valor;
    }

    public void deposito (double valor)
        {
            this.saldo +=valor;
        }

        public abstract void atualizar();
    

}
