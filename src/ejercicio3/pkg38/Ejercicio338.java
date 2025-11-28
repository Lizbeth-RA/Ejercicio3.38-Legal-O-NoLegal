package ejercicio3.pkg38;

/**
 * Comprobar cuales asignaciones son legales y cuales no lo son
 * Lizbeth Rodriguez Avelar
 */
public class Ejercicio338 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        // Inciso b ejemplo 3.38 
       
        Person p1 = new Person();
        Person p2 = new Person();
        PhDStudent phd1 = new PhDStudent();
        Teacher t1 = new Teacher();
        Student s1 = new Student();

        // No legal
        s1 = p1; 
        // No legal
        s1 = p2; 
        // legal
        p1 = s1;
        // No legal
        t1 = s1;
        // No legal
        s1 = phd1;
        // No legal
        phd1 = s1;
    }
    
}
