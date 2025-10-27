package atvdd7;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        List<Conta> lista = new ArrayList<>();
        

        while(true){
            int op = scan.nextInt();
            String tipo = scan.next();
            String nome = scan.next();
            int num = scan.nextInt();
            double saldo = scan.nextDouble();

            if (op == 1) {
                if (tipo.toLowerCase().equals("corrente")) {
                    Corrente corre = new Corrente(num, nome, num, saldo);
                    lista.add(corre);
                }else if(tipo.toLowerCase().equals("poupanca")){
                    Poupa poupa = new Poupa(num, nome, saldo, saldo);
                    lista.add(poupa);
                }
            }
            if (op == 2) {
                int n = scan.nextInt();
                for (Conta c : lista) {
                    if (n == c.getNum()) {
                        c.saque(saldo);
                    }
                }
            }
            if (op == 3) {
                int n = scan.nextInt();
                for (Conta c : lista) {
                    if (n == c.getNum()) {
                        c.deposito(saldo);
                    }
                }
            }
            if (op == 4) {
                int n1 = scan.nextInt();
                int n2 = scan.nextInt();
                double trans = scan.nextDouble();
                for (Conta c : lista) {
                    if (trans == c.getSaldo()) {
                        if (n1 == c.getNum()) {
                            if (n2 == c.getNum()) {
                                c.saque(trans);
                                c.deposito(trans);
                            }
                            } 
                    }
                   
                }
            }
            if (op == 5) {
               for (Conta c : lista) {
                c.atualizar();
               } 
            }
            if (op == 0) {
                return;
            }
        }
    }
}
