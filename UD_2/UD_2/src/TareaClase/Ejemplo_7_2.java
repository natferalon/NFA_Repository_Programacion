package TareaClase;


	//Excepciones propias
	
		class SinBlanca extends Exception{
			public SinBlanca (String mensaje) {
				super(mensaje);
			}
		}
		
		public class Ejemplo_7_2 {
			public static void main(String[] args) {
				try {
					throw new SinBlanca("Te has quedado sin blanca");
				} catch (SinBlanca e) {
					System.out.println(e.getMessage());
				}
			}
	}