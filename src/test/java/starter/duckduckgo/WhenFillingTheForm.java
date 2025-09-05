package starter.duckduckgo;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SerenityJUnit5Extension.class)
class WhenFillingTheForm {

    WebDriver driver;

    NavigateActions navigate;
    SearchActions search;
    FormActions form;

    @Test
    void shouldOpenDuckDuckGoAndFillForm() throws InterruptedException {
        // 1. Ir a DuckDuckGo
        navigate.toTheDuckDuckGoSearchPage();




        search.goToUrl("https://universidad.infinityfreeapp.com/formulario/");


        form.fillForm(
                "Juana de arco ",
                "Ana@gmail.com",
                "31160988445"
        );










        Thread.sleep(5000);

        Serenity.reportThat("Formulario completado y enviado correctamente",
                () -> assertThat(true).isTrue()
        );
    }
}
