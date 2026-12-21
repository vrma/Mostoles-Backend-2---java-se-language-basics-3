void main() {
	
	/* 
	 * https://docs.oracle.com/javase/tutorial/java/nutsandbolts/index.html 
	 * 
	 * Los tipos de datos y operadores *
	 */
	
	byte a = 20;
	short b = 20;
	
	// La expresion siguiente causa un error porque los operandos se 
	// se convierten al tipo int y no se puede almacenar un int en un 
	// short, finalmente.
	// ¿Como se soluciona entonces?
	// Pues, haciendo un Type Casting, que en castellano en las empresas
	// se dice simplemente un CASTEO (Forzar a convertir a un tipo 
	// de datos concreto)
	
	// short resultado = a + b;
	
	// La expresion anterior con Type Casting o CASTEO, seria como sigue:
	
	short resultado = (short) (a + b);
	
	/* Las sentencias de asignacion compuestas (compound statements) */
	
	int x = 4;
	
	x = x + 6;
	
	IO.println("El resultado de la operacion: " + x);
	
	/* La sentencia x = x + 6, no lo vas a encontrar en el codigo de Java en 
	 * ningun lugar, pues aunque es perfectamente valido, utilizar 
	 * una sentencia de asignacion compuesta es lo sugerido, no por que sea 
	 * mas compacta solamente, sino por la coversion de tipo implicita que hace
	 * que evita el CASTEO 
	 * 
	 * IMPORTANTE !!! El CASTEO (Type Casting) debe ser evitado en la medida 
	 * de lo posible, porque no redondea, sino que trunca, para que un cifra 
	 * mas grande quepa dentro de un tipo de datos mas pequeño */
	
	x += 6;  // x = x + 6
	
	short xx = 40;
	long yy = 20L;
	
	// xx = (short) (xx + yy);
	
	xx += yy; // xx = xx + yy
	
	/* Operador de auto incremento y auto decremento. 
	 * Para su explicacion, utilizaremos una herramienta que se llama JSHELL,
	 * que antes no existia en Java, que en Python ha existido siempre, y 
	 * que esta disponible desde hace algunas versiones de Java */
	
	/* ¿Para que sirve el JSHELL?
	 * 
	 * Permite evaluar expresiones complejas sin tener que crear metodos main
	 * ni clases */
	
	/* Cuando el operador de auto incremento (++) o auto decremento (--)
	 * esta solo en una expresion, da exactamente igual que vaya delante o detras
	 * NO asi cuando esta en una expresion conjuntamente con otros operadores */
	
	int z = 1;
	
	++z;
	z++;
	
	// En una expresion, si importa donde se ubique el operador de auto incremento 
	// ++ o auto decremento --
	int j = 3 + ++z;
	
	j = 3 + z++;
	
	
	
}


