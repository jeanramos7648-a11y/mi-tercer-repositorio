/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package cpacheco.ultima_clase;

import java.util.Scanner;

/**
 *
 * @author B17-1-0207-011
 */
public class Ultima_Clase {

    public static void main(String[] args) {
     
        double Nota;
        
        System.out.println("ingrese la nota del curso");
        
        Scanner capturaNota = new Scanner(System.in);
        
        Nota = capturaNota.nextInt();
        
        System.out.println("la nota de la verdadera bestia tresmil fue: " + Nota);
        
        if (Nota >= 3) { 
            System.out.println("felicidades aprobaste!!");
        }else{
            System.out.println("esfuerzate mas la proxima, has reprobado");
        }    
            int Opcion;
            System.out.println("elegir estado civil");
            System.out.println("1: casado");
            System.out.println("2: separado");
            System.out.println("3: viudo");
            System.out.println("4: divorciado");
            System.out.println("5: otro");
                    
            Scanner capturaestado = new Scanner(System.in);
            Opcion = capturaestado.nextInt();
            
            String estadocivil = ""; 
            
            switch (Opcion)
            {
                case 1:
                estadocivil = "casado";
                break;
                
                case 2:
                    estadocivil = "separado";
                    break;
                    
                case 3:
                    estadocivil = "viudo";
                    break;
                    
                case 4:
                    estadocivil = "divorciado";
                    break;
                    
                case 5:
                    estadocivil = "otro";
                    break;
                    
                default:
                    estadocivil = "elija una opcion que entre 1-5";
                   
                  
            }
             System.out.println("el estado civil de la persona es: " + estadocivil);
          
     
int SUMA = 0;
int i=0;
while(SUMA<=100)
  {
    i++;
    SUMA=SUMA+i;
  }
  System.out.println("la suma de i=1."+i+" es "+SUMA);
    } 
}

