import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.*;

public class NevegacionUtils {

    public static <T> T AbrirVentan(String ruta, String Titulo){
        try {
            FXMLLoader loader = new FXMLLoader(NevegacionUtils.class.getResource(ruta));
            Scene scene = new Scene(loader.load());
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle(Titulo);
            stage.show();

            return loader.getController();
            
        } catch (Exception e) {

            System.out.println("Error"+ e.getMessage());
    
        }

    }
    
}
