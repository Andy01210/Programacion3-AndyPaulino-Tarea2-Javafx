import java.io.*;
import java.util.ArrayList;

public class ArchivoUtils {

    public static void GuardarPaquete(Paquete paquete){
        try {
            FileWriter archivo = new FileWriter("Paquetes.txt", true);
            archivo.write(paquete.getCodigo() + "_" + paquete.getNombreDestino() + "_" + paquete.getPeso() +"_" +paquete.getDestino()+ "\n");
            archivo.close();
            System.out.println("Paquete Agregado Exitosmanete");
            
        } catch (Exception e) {
            System.out.println("Error al guardar el paquete" + e.getMessage());
        }
    }

    public static void GuardarDestino(Destino destino){
        try {
            FileWriter archivo = new FileWriter("Destinos.txt", true);
            archivo.write(destino.getDestino()+ "\n");
            archivo.close();
            System.out.println("Destino Agregado Exitosmanete");
            
        } catch (Exception e) {
            System.out.println("Error al guardar el destino" + e.getMessage());
        }
    }

    public static ArrayList<Paquete> LeerPaquete(){
        ArrayList<Paquete> paquetes = new ArrayList<>();
        try {
            
        FileReader Archivo = new FileReader("Paquetes.txt");
        BufferedReader reader = new BufferedReader(Archivo);
        String linea;
        while((linea = reader.readLine())!= null){
            String partes[] = linea.split("_");
            if (partes.length == 4){

                int Codigo = Integer.parseInt(partes[0]);
                String Destinatario = partes[1];
                double Peso = Double.parseDouble(partes[3]);
                Destino destino = new Destino(partes[4]);

                Paquete paquete = new Paquete(Codigo,Destinatario,Peso, destino);
                paquetes.add(paquete);
            }
        }
        Archivo.close();
        reader.close();
            
        } catch (Exception e) {
            System.out.println("Error"+ e.getMessage());
        }
        return paquetes;

    }

    public static ArrayList<Destino> LeerDestinos(){
        ArrayList<Destino> Destinos = new ArrayList<>();

        try {
            FileReader Archivo = new FileReader("Destinos.txt");
            BufferedReader reader = new BufferedReader(Archivo);

            String linea;

            while((linea = reader.readLine())!= null){
                Destinos.add(new Destino(linea));
            }
            Archivo.close();
            reader.close();
            
        } catch (Exception e) {
            System.out.println("Error"+ e.getMessage());
        }
        return Destinos;

    }
    
}
