import java.util.Observable;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ControlerPgRegPaq {


@FXML
private TextField TxtCodigoPaquete;

@FXML
private TextField TxtNombreDestinatario;

@FXML
private TextField TxtPesoPaquete;


@FXML
private ComboBox CbDestino;

@FXML
private Button BtnGuardar;

@FXML
private Button BtnCargarDestino;

@FXML
private Label LblMensaje;

@FXML
private ProgressBar ProgressBar;

@FXML
public void CargarDestinor(ActionEvent evente){
    cargarComboBox();
}
@FXML
public void GuardarPaqueteBtn(){
    Guardar();
}

@FXML
public void Initialize(){
    LblMensaje.setText("Registre un paquete");
}

public void cargarComboBox(){
    ObservableList<Destino> lista = FXCollections.observableArrayList(ArchivoUtils.LeerDestinos());
    CbDestino.setItems(lista);
    LblMensaje.setText("Destinos cargados Correctamente");

}

public void Guardar(){

    try {
          if(TxtCodigoPaquete.getText().isEmpty()){
        LblMensaje.setText("Error. El codigo del paquete no puede estar vacio");
    }
    else if(TxtNombreDestinatario.getText().isEmpty()){
        LblMensaje.setText("Error. El nombre del destinatario no puede estar vacio");
    }
    else if(TxtPesoPaquete.getText().isEmpty()){
        LblMensaje.setText("Error. El peso del paquete no puede estar vacio");
    }
    else if(CbDestino.getValue()==null){
        LblMensaje.setText("Error. No ha seleccionado un destino");
    }
    else{
        LblMensaje.setText("Su paquete ha sido registrado correctamente");
        int Codigo = Integer.parseInt(TxtCodigoPaquete.getText());
        String NombreDestinatario = TxtNombreDestinatario.getText();
        double peso = Double.parseDouble(TxtPesoPaquete.getText());
        Destino destino = new Destino(String.valueOf(CbDestino.getValue()));
        ArchivoUtils.GuardarPaquete(new Paquete(Codigo, NombreDestinatario, peso, destino));
       
    }
        
    } catch (Exception e) {
    } finally {
    }
  
}


    
}
