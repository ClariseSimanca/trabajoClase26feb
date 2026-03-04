package banco;

public class Cuenta {
    private double saldo;

    public Cuenta(){this.saldo = 0;}

    public Cuenta(double saldo){
        setSaldo(saldo);
    }

    public void setSaldo(double saldo) {
        if (saldo > 0){
            this.saldo = saldo;
            System.out.println("Cuenta creada con éxito");
        }
        else{
            System.out.println("La cuenta no pudo ser creada, cantidad no válida");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public double depositar(double monto){
        if (monto > 0){
            saldo += monto;
            System.out.println("Depósito realizado con éxito");
            return saldo;
        }
        System.out.println("Hubo un error en el depósito");
        return 0;
    }

    public double retirar(double monto){
        if (monto <= saldo && monto > 0){
            saldo -= monto;
            System.out.println("Retiro realizado con éxito");
            return saldo;
        }
        System.out.println("Hubo un error en el retiro");
        return 0;
    }

    public void verSaldo(){
        System.out.println("El saldo disponible en su cuenta es:" + saldo);
    }
}
