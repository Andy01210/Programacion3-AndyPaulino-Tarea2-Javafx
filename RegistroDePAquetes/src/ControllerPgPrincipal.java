import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class ControllerPgPrincipal {
    
@FXML
private Menu MbRegistroPaquetes;

@FXML
private Menu MbRegistroDestino;


@FXML
public void AccionAbrirRegPaq(){
    ControlerPgRegPaq controller = Navegacion.abrirVentana(
                "ViewRegistroPaquetes.fxml",
                "Registro de Materias");
}

@FXML
public void AccionAbrirConsPaq(){
    ControllerPgConsPaq controller = Navegacion.abrirVentana(
                "ViewConsultaPaquete.fxml",
                "Registro de Materias");
}

@FXML
public void AccionAbrirRegDest(){
    ControllerRegDest controller = Navegacion.abrirVentana(
                "ViewRegistroDestino.fxml",
                "Registro de Materias");
}

@FXML
public void AccionAbrirConsDest(){
    ControllerPgConsDest controller = Navegacion.abrirVentana(
                "ViewConsultaDestinos.fxml",
                "Registro de Materias");
}


}


    


