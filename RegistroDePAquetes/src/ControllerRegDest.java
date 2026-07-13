import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.*;

public class ControllerRegDest {

    @FXML
    private ListView<Destino> LvListaDestinos;

    @FXML
    public void initialize(){
        CargarDestinos();
    }

   
    public void CargarDestinos(){
        ObservableList<Destino> lista = FXCollections.observableArrayList(ArchivoUtils.LeerDestinos());
        LvListaDestinos.setItems(lista);

    }
    @FXML
    private Button BtnGuardar;

    @FXML
    private TextField TxtNombreDestino;


    @FXML
    private Button BtnCargarDestino;

    @FXML
    private Label LblMensaje;
    
    @FXML
    public void AccionCargarDestinos(ActionEvent event){
        CargarDestinos();

    }

    @FXML
    public void AccionGuardarDestino(ActionEvent event){
        GuardarDest();
    }

    public void GuardarDest(){
        if(TxtNombreDestino.getText().isEmpty()){
            LblMensaje.setText("Error, no ha ingresado el nombre del destino");
            return;
        }else{
            LblMensaje.setText("Destino Registrado correctamente");
            ArchivoUtils.GuardarDestino(new Destino(TxtNombreDestino.getText()));
            TxtNombreDestino.clear();
        }
    }
    
}
