package archivoescribiryleer;
import java.util.*;
import java.io.*;
public class ArchivoEscribiryLeer {
    public static void main(String[] args) {
       try {
           BufferedReader br = new BufferedReader (new FileReader("lopez.txt"));
           String linea = "";
           while ((linea = br.readLine()) != null) {
        System.out.println(linea);
           }
           br.close();
       }
           catch (Exception ex) {
           System.out.println("Excepcion: " + ex.getMessage());
       }
        
        
        /* Scanner sc = new Scanner(System.in);
        System.out.println("Dame el nombre del archivo a crear o modificar");
        String nombreArchivo = sc.next();
        try {
        //FileWriter fw = new FileWriter("lopez.txt", true);
        BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo, true));
        sc.nextLine();
        String linea = sc.nextLine();
       // bw.write("Tirado");
        //bw.newLine();
        //bw.write("El que nadie");
        
        bw.flush();
        
        bw.close();
        }catch(Exception ex) {
            System.out.println("Excepcion: " + ex.getMessage());
        }
        */
 } 
    
}
