package starter.duckduckgo;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.steps.UIInteractions;
//import net.thucydides.core.annotations.Step;
import org.openqa.selenium.By;

public class FormActions extends UIInteractions {

    @Step("Llenar formulario con datos")
    public void fillForm(String nombre,  String telefono, String email
                         ) {


        $(By.id("inputNombre")).sendKeys(nombre);
        $(By.id("inputCorreo")).sendKeys(telefono);
        $(By.id("inputTelefono")).sendKeys(email);



        $(By.id("btnEnviar")).click();
    }
}
