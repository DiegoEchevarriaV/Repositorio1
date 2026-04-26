public class Main {

    public static void main(String[] args) {
        
        Persona p1 = new Persona();
        Persona p2 = new Persona();
        Persona p4 = new Persona();
        
        System.out.println("--- Persona 1 ---");
        p1.ingresar();
        p1.imprimir();
        
        System.out.println("--- Persona 2 ---");
        p2.ingresar();
        p2.imprimir();
        
        System.out.println("--- Persona 4 ---");
        p4.ingresar();
        p4.imprimir();
        
    }
    
}
