import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.*;

public class ControllerPgConsDest {

    @FXML
    private ListView LvConsultaDestino;


    public void CargarDestinos(){
        ObservableList<Destino> lista = FXCollections.observableArrayList(ArchivoUtils.LeerDestinos());
        LvConsultaDestino.setItems(lista);

    }


    @FXML
    private Button BtnCargarDestino;
    
    @FXML
    public void AccionCargarDestinos(ActionEvent event){
        CargarDestinos();
        LblMensaje.setText("Destinos cargados Exitosamente");

    }

    @FXML
    private Label LblMensaje;
    
}
