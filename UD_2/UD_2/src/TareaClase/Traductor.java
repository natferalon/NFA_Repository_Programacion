00package TareaClase;

import java.util.Scanner;

public class Traductor {

	public static String traduce (String palabra, String idioma) /*throw  errorSintaxis*/ {
		
		Scanner sc=new Scanner(System.in);
		
		
		
		
		
		switch(palabra){
		case "hola":
			if(idioma.equals("EN")) {
				idioma="Inglés (EN)";
				palabra="Hello";	
			return "Idioma selecionado -> Inglés (EN) | Traducción -> Hello";}
			
			if (idioma.equals("FR")) {
					idioma="Francés (FR)";
					palabra="Bonjour";
			return "Idioma selecionado -> Francés (FR) | Traducción -> Bonjour";}
			
			if (idioma.equals("G")) {
					idioma="Alemán (G)";
					palabra="Hallo";	
			return "Idioma selecionado -> Alemán (G) | Traducción -> Hallo";}
			
			if (idioma.equals("IT")) {
					idioma="Italiano (IT)";
					palabra="Ciao";			
			return "Idioma selecionado -> Italiano (IT) | Traducción -> Ciao";}
			
			default:System.out.println("ERROR. El dato introducido no es valido");
				//throw new errorSintaxis ("ERROR. El dato introducido no es valido");

		case "adiós","adios":
			if(idioma.equals("EN")) {
				idioma="Inglés (EN)";
				palabra="Bye";
				return "Idioma selecionado -> Inglés (EN) | Traducción -> Bye";}
			else if (idioma.equals("FR")) {
					idioma="Francés (FR)";
					palabra="Au revoir";
				return "Idioma selecionado -> Francés (FR) | Traducción -> Au revoir";}
			else if (idioma.equals("G")) {
						
				return "Idioma selecionado -> Alemán (G) | Traducción -> Auf Wiedersehen";}
			else if (idioma.equals("IT")) {
					idioma="Italiano (IT)";
					palabra="Ciao";
					return "Idioma selecionado -> Italiano (IT) | Traducción -> Ciao";}
			else 
				System.out.println("ERROR. El dato introducido no es valido");
				//throw new errorSintaxis ("ERROR. El dato introducido no es valido");
			break;
		case "gracias":
			if(idioma.equals("EN")) {
				idioma="Inglés (EN)";
				palabra="Thank You";	
				return "Idioma selecionado -> Inglés (EN) | Traducción -> Thank You";}
			else if (idioma.equals("FR")) {
					idioma="Francés (FR)";
					palabra="Merci";
					return "Idioma selecionado -> Francés (FR) | Traducción -> Merci";}
			else if (idioma.equals("G")) {
					idioma="Alemán (G)";
					palabra="Danke";	
					return "Idioma selecionado -> Alemán (G) | Traducción -> Danke";}
			else if (idioma.equals("IT")) {
					idioma="Italiano (IT)";
					palabra="Grazie";
					return "Idioma selecionado -> Italiano (IT) | Traducción -> Grazie";}
			else 
				System.out.println("ERROR. El dato introducido no es valido");
				//throw new errorSintaxis ("ERROR. El dato introducido no es valido");
			break;
		case "de nada":
			if(idioma.equals("EN")) {
				idioma="Inglés (EN)";
				palabra="You're welcome";	
				return "Idioma selecionado -> Inglés (EN) | Traducción -> You're welcome";}
			else if (idioma.equals("FR")) {
					idioma="Francés (FR)";
					palabra="De rien";
					return "Idioma selecionado -> Francés (FR) | Traducción -> De rien";}
			else if (idioma.equals("G")) {
					idioma="Alemán (G)";
					palabra="Gern geschehen";	
					return "Idioma selecionado -> Alemán (G) | Traducción -> Gern geschehen";}
			else if (idioma.equals("IT")) {
					idioma="Italiano (IT)";
					palabra="Prego";
					return "Idioma selecionado -> Italiano (IT) | Traducción -> Prego";}
			else 
				System.out.println("ERROR. El dato introducido no es valido");
				//throw new errorSintaxis ("ERROR. El dato introducido no es valido");
			break;
		}
		return "opción no valida";
		
		
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String idioma;
		String palabra;
		String opcion;
		String opIdioma;
		
		System.out.println("¿Que palabra desea traducir?");
		System.out.println("- Hola");
		System.out.println("- Adiós");           //System.out.println("3. Buenos Días");
		System.out.println("- Gracias");		//System.out.println("4. Buenas Tardes");
		System.out.println("- De nada");		//System.out.println("5. Buenas Noches");
		palabra=sc.next().toLowerCase();
		
		System.out.println("¿A cual idioma desea traducirlo? ");
		System.out.println("· Inglés (EN)");
		System.out.println("· Francés (FR)");
		System.out.println("· Alemán (G)");
		System.out.println("· Italiano (IT)");
		System.out.print("A continuación marque el idioma con las siglas correspondientes-> ");
		idioma=sc.next().toUpperCase();
		System.out.println(traduce(palabra,idioma));
	}
}

//class errorSintaxis extends Exception{
//	public errorSintaxis (String mensaje) {
//		super(mensaje);
//	}

