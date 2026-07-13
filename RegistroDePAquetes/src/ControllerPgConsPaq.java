import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;


public class ControllerPgConsPaq {

@FXML
private TableView<Paquete> TvTabla;

@FXML
private TableColumn <Paquete, Integer> TvcCodigo;

@FXML
private TableColumn<Paquete, String> TvcDestinatario;

@FXML
private TableColumn<Paquete, Double> TvcPeso;


@FXML
private TableColumn<Paquete, String> TvcDestino;


   
@FXML
private Button BtnCargarDestino;

@FXML
private Label LblMensaje;

@FXML
public void initialize(){

    TvcCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
    TvcDestinatario.setCellValueFactory(new PropertyValueFactory<>("nombreDestino"));
    TvcPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
    TvcDestino.setCellValueFactory(new PropertyValueFactory<>("DestinoNombre"));
}

    
    


public void CargarPaquetes(){
    ObservableList<Paquete> lista = FXCollections.observableArrayList(ArchivoUtils.LeerPaquete()); 
    TvTabla.setItems(lista);
}

@FXML
public void AccionCargarPaquetes(){
    CargarPaquetes();
}
}





      




    

