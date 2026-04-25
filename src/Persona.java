import java.util.Scanner;

public class Persona {

    public String nombre;
    public int edad;
    public String intereses;
    
    private Scanner teclado = new Scanner(System.in); 
    
    public void ingresar(){
        System.out.print("Ing. nombre: ");
        this.nombre = teclado.nextLine();
        System.out.print("Ing. edad: ");
        this.edad = teclado.nextInt();
        teclado.nextLine();
        
        System.out.print("Ing. intereses: ");
        this.intereses = teclado.nextLine();
        
    }
    
    public void imprimir(){
        System.out.println("* Nombre: "+this.nombre);
        System.out.println("* Edad: "+this.edad);
        System.out.println("* Intereses: "+this.intereses);
    }
    
}
