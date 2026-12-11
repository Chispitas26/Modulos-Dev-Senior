import java.util.Scanner;

public class App {
    public static void main(String[] args)  {
     
        
        Scanner entrada = new Scanner(System.in);

        int edad;
        String nombre;
        Float estatura;
        char letra;
        
        //entrada de datos por consola   // = operador de ASIGNACION
        
        System.out.print("digite la edad: ");
        edad=entrada.nextInt();
        entrada.nextLine();  //limpiar Buffer
        System.out.print("digite su nombre: ");
        nombre=entrada.nextLine();
        System.out.print("digite su estatura: ");
        estatura=entrada.nextFloat();
        System.out.print("digite una letra: ");
        letra=entrada.next().charAt(0);

        //imprimir datos por connsola

        System.out.println("la edad del estudiante es: " + edad + " años");
        System.out.println("el nombre del estudiante es: " + nombre);
        System.out.println("la estatura del estudiante es: " + estatura + " m");
        System.out.println("la letra del estudiante es: " + letra);

    }
}