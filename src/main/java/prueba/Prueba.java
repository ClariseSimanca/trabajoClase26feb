package prueba;

import banco.Cuenta;

public class Prueba {
    public static void main(String[] args) {
        //creación de cuenta con 0 pesos

        Cuenta cuenta1 = new Cuenta();
        cuenta1.setSaldo(10600.0);
        cuenta1.verSaldo();
        cuenta1.depositar(50000.0);
        cuenta1.retirar(24400.0);
        cuenta1.verSaldo();

        //creación de cuenta con x cantidad

        Cuenta cuenta2 = new Cuenta(89000.0);
        cuenta2.retirar(46800.0);
        cuenta2.verSaldo();
        cuenta2.depositar(2500.50);
        cuenta2.verSaldo();
    }
}
