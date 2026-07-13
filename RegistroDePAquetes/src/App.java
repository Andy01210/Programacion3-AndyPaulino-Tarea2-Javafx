import javafx.application.Application;
import javafx.stage.*;
import javafx.scene.*;
import javafx.scene.layout.*;
import javafx.fxml.FXMLLoader;

public class App extends Application{

   

    @Override
    public void start(Stage primaryStage){

        try {
            Parent root = FXMLLoader.load(getClass().getResource("ViewPgPrincipal2.fxml"));
            Scene scene = new Scene(root);

            primaryStage.setTitle("Registo de paquetes y destinos");
            primaryStage.setScene(scene);
            primaryStage.show();

            
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

         




    }
    public static void main(String[] args) throws Exception {
        launch();
    }
}
