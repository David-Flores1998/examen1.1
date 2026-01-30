import java.util.Scanner;
public class Examen_De_David{
    public static void main (String[] arg){
    Scanner sc = new Scanner(System.in);
    int nino=0; 
    int nina=0;
    int joven=0; 
    int jovena=0;
    int adultojoven=0; 
    int adultajoven=0;
    int adulto=0; 
    int adulta=0;
    int adultomayor=0;
    int adultamayor=0;
    char genero ='0';
    int edad;
    char respuesta='0';
    
 System.out.println("introduce tu edad");
    edad = sc.nextInt();   
 System.out.println("Introduzca el sexo que le corresponde \n (H) Hombre\n (M) Mujer");
    genero = sc.next().charAt(0);
while(respuesta!='n'){
    if(genero=='H'){
        if(edad>=1 && edad<=15){
            nino++;
        }
        if(edad>=16 && edad<=21){
            joven++;  
        }
        if(edad>=22 && edad<=30){
            adultojoven++;
        }
        if(edad>=31 && edad<=60){
            adulto++;
        }
        if(edad>=61){
            adultomayor++;
        }
    }
    if(genero=='M'){
        if(edad>=1 && edad<=15){
            nina++;
        }
        if(edad>=16 && edad<=21){
            jovena++;  
        }
        if(edad>=22 && edad<=30){
            adultajoven++;
        }
        if(edad>=31 && edad<=60){
            adulta++;
        }
        if(edad>=61){
            adultamayor++;
        }
    }
    System.out.println("desea registrar a otra persona s/n");
    respuesta = sc.next().charAt(0);
     System.out.println("introduce tu edad");
    edad = sc.nextInt();   
 System.out.println("Introduzca el sexo que le corresponde \n (H) Hombre\n (M) Mujer");
    genero = sc.next().charAt(0);
    }
     System.out.println("el resultado de hombres es niño\n"+nino);
    }
}