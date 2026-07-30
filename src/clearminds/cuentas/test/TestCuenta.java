package clearminds.cuentas.test;

import clearminds.cuentas.Cuenta;

public class TestCuenta {

	public static void main(String[] args) {
		
		 // 1. Cuentas iniciales
	    Cuenta cuenta1 = new Cuenta("03476");
	    cuenta1.setSaldo(675);

	    Cuenta cuenta2 = new Cuenta("03476", "C", 98);

	    Cuenta cuenta3 = new Cuenta("03476");
	    cuenta3.setTipo("C");

	    // 2. Valores iniciales
	    System.out.println("-------- Valores Iniciales ---------");

	    cuenta1.imprimir();
	    cuenta2.imprimir();
	    cuenta3.imprimir();

	    // 3. Modificar cuentas
	    System.out.println("-------- Valores Modificados ---------");

	    cuenta1.setTipo("C");
	    cuenta1.setSaldo(1000);

	    cuenta2.setTipo("A");
	    cuenta2.setSaldo(250);

	    cuenta3.setSaldo(500);

	    cuenta1.imprimir();
	    cuenta2.imprimir();
	    cuenta3.imprimir();

	    // 4. Crear las tres cuentas nuevas 

	    Cuenta cuenta4 = new Cuenta("10001");
	    cuenta4.setSaldo(150);

	    Cuenta cuenta5 = new Cuenta("10002", "A", 300);

	    Cuenta cuenta6 = new Cuenta("10003", "C", 850);

	    System.out.println("-------- Nuevas Cuentas ---------");

	    cuenta4.imprimir();
	    cuenta5.imprimir();
	    cuenta6.imprimir();

	    // 5. Impresión personalizada
	    System.out.println("-------- Impresión Personalizada ---------");
	    
	    cuenta4.imprimirConMiEstilo();
	    cuenta5.imprimirConMiEstilo();
	    cuenta6.imprimirConMiEstilo();

	}

}
