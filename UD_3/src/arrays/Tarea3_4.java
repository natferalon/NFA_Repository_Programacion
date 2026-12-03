package arrays;

import java.util.Random;
import java.util.Scanner;

public class Tarea3_4 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Juego: La cámara secreta");
	
	System.out.print("Introduzca la longitud de la clave secreta: ");
	int longitudNum=sc.nextInt();
	
	
	
}

public static int[] GenerarClaveSecreta(int longitudNum) {
	
	int[] claveSecreta=new int[longitudNum];
	
	Random claveRandom=new Random();
	
	for(int i=0; i<claveSecreta.length;i++) {
		claveSecreta[i]=claveRandom.nextInt(5)+1;
	}
	
	
	
	return claveSecreta;
	
}

}
