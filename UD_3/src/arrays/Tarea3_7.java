package arrays;

import java.util.Arrays;

public class Tarea3_7 {
public static void main(String[] args) {
	int [][] notas = {//5 Notas, 1 por cada alumno (5 alumnos)
			{5,4,6,7,7},//Primer trimestre
			{6,5,7,8,8},//Segundo trimestre
			{7,6,8,9,9}//Tercer Trimestre
	};
	System.out.println("NOTAS: ");
	for(int i=0; i<notas.length; i++) {
		for (int j=0; j<notas[i].length; j++) {
		//System.out.print(notas[i][j]+" ");
//			System.out.print("Primer Trimestre: "+notas[0][j]);
//			System.out.print("\nSegundo Trimestre: "+notas[1][j]);
//			System.out.print("\nTercer Trimestre: "+notas[2][j]);
			
		}
		 
		System.out.println((i+1)+" Trimestre " +Arrays.toString(notas[i]));
	}
	
	System.out.println("----------------------------------------------------------------");
	
//	//System.out.println(Arrays.deepToString(notas));
//	String visual="";
//	for(int i=0; i<notas.length; i++) {
//		visual+="[";
//		for (int j=0; j<notas[i].length; j++) {
//			visual+=notas[i][j]+",";
//		}
//		visual+="]\n";
//	}
//	System.out.println(visual);
//	
//	for (int i = 0; i < notas.length; i++) {
//		
//		System.out.println(i+1+" "+Arrays.toString(notas[i]));
//	}	
//	
//	for (int i = 0; i < notas.length; i++) {
//		
//        System.out.println("Alumno: " + notas[i] + 
//                           " | Nota: " + notas[i][0]);
//    }

	
}
}
