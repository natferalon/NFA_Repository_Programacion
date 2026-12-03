package repaso_examen;

import java.util.Scanner;

public class ejercicio_repaso_examen2 {
	
	
	
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	
	String robot;
	boolean seguir=false;
	
	do {
				
		System.out.println("Introduce el identificador de su robot: ");
		robot=sc.nextLine();
		
		robot=robot.trim();
		
		if(!robot.equalsIgnoreCase("SALIR")) {
			robot=normalizaIdentificador(robot);//Si no introduce Salir, normaliza el texto(pasalo a minusculas y quitale espacios)
			
			if(ValidaIdentificador(robot)) {//Si el texto es valido haz lo siguente:(Crea una etiqueta)
				StringBuilder EtiquetaRobot= new StringBuilder(robot);
                System.out.println("Etiqueta: "+GeneraEtiqueta(EtiquetaRobot));
			
                try {
                	CompruebaClasificacion(robot);
                	System.out.println("El robot no esta clasificado");
        		} catch (RobotClasificadoException e) {
        			System.out.println(e.getMessage());
        		}
			}else {
				System.out.println("Identificación incorrecta");
		}	
		}		
		
	} while (!robot.equalsIgnoreCase("SALIR"));
	
	
	
	
}
public static String normalizaIdentificador(String robot) {
	robot.trim().toLowerCase();//trim() me quita los espacios en blanco
	return robot;
	
}
public static boolean ValidaIdentificador (String robot) {
		
	return robot.matches("^[a-z]{2}[0-9]{2}[a-z]$");
		
	}
public static Integer CalculaPuntuacion (String robot) {
	Integer primerDigito=Integer.parseInt(robot.substring(2,3));
	Integer segundoDigito=Integer.parseInt(robot.substring(3,4));
	int puntuacion=(primerDigito*2)+(segundoDigito*3);
	String numero=String.valueOf(puntuacion);//Como a integer parseInt debo darle un valor en String, paso mi int a string de esta forma
	Integer puntuacionCalculada= Integer.parseInt(numero);
	return puntuacionCalculada;
	}
public static String GeneraEtiqueta(StringBuilder robot ) {
	
	String dosPrimerasLetras=robot.substring(0, 2);
	String letraFinal=robot.substring(4,5);
	Integer puntuación=CalculaPuntuacion(robot.toString());
	
	return dosPrimerasLetras+"-"+puntuación+letraFinal;
}
public static void CompruebaClasificacion (String robot) throws RobotClasificadoException {
	if (CalculaPuntuacion(robot)>=12||robot.endsWith("z")) {
		throw new RobotClasificadoException("Robot Clasificado!");
	}
}
}

class RobotClasificadoException extends Exception{
	public RobotClasificadoException (String mensaje) {
		super(mensaje);
	}
}

