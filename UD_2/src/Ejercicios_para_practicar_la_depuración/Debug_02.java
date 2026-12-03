package Ejercicios_para_practicar_la_depuración;

import java.util.Scanner;

public class Debug_02 {
public static void main(String[] args) {
	int i, num;
	Scanner sc=new Scanner (System.in);
	
	System.out.println("Introduce un número : ");
	num=sc.nextInt();
	
	System.out.println("Mostrando los 10 números posteriores a "+num);
	i=num;
	
	while(i<num+10) {
		System.out.println("numero posterior -> "+i);
		i++;
	}
	sc.close();
}
}
