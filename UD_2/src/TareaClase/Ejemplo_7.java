package TareaClase;


	
//Excepciones propias
	
	class MiExcepcion extends Exception{
		public MiExcepcion (String mensaje) {
			super(mensaje);
		}
	}
	
	public class Ejemplo_7 {
		public static void main(String[] args) {
			try {
				throw new MiExcepcion("Ha ocurrido un error personalizado");
			} catch (MiExcepcion e) {
				System.out.println(e.getMessage());
			}
		}
}
