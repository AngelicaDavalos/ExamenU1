import java.util.Scanner;
public class  registroPersonas {
    public static void main(String[] args) {

        Scanner scanner= new Scanner(System.in);
        final int Edad_Minima=1;

        //contadores
        int hombres=0;
        int mujeres=0;
        int personasTotal=0;
        int menor=0,joven=0, adultoJoven=0 ,Adulto=0,AdultoMayor=0;

        char respuesta= 'n';
        char genero;
        int edad;

        while (respuesta == 's') {
            System.out.print("Ingresa tu genero H(hombre) M(mujer)  :");
            genero = scanner.next().charAt(0);


            if (genero != 'h' && genero != 'm' ) {
                System.out.println("Sexo incorrecto, intenta de nuevo.       ");
            }  else {
                 System.out.print("Ingresa tu edad:         ");
            edad = scanner.nextInt();

            if (edad < Edad_Minima){
                System.out.print("Ingresa una edad mayor a 1");
            }else{
                    personasTotal++;

        
               if (edad>=1 && edad <=15) {
                    System.out.print("Menor       ");  
                    menor++;

                }else if (edad >=16 && edad <=21){
                    System.out.print("Joven       ");
                    joven++;
                
                }else if (edad >=22 && edad <=30){
                    System.out.print("Adulto Joven         ");
                    adultoJoven++;
                  
                }else if (edad >=31 && edad <=60){
                    System.out.print("Adulto       ");
                    Adulto++;
                  
                }else if (  edad >30){
                    System.out.print("Adulto Mayor    ");
                    AdultoMayor++;
                   
                
                }

                 switch (genero) {
                case h:
                    
                    hombres++;
                    break;
                    case m :
                       
                        mujeres++;
                        break;
            
        }


            }
           
           

            }
            System.out.print("¿Desea continuar? (s/n): ");
            respuesta = sc.next().charAt(0);
            
        }
      
        System.out.println("Total de personas:   " + personasTotal);
        System.out.println("Total de hombres:   " + hombres);
        System.out.println("Total de mujeres:   " + mujeres);
        System.out.println("Total de hombres:   " + joven);
        System.out.println("Total de mujeres:   " + adultoJoven);
         System.out.println("Total de hombres:   " + Adulto);
        System.out.println("Total de mujeres:   " + AdultoMayor);



        
    }
}