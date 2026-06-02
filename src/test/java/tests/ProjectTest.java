package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class ProjectTest extends BaseTest {

    @Test(priority = 1)
    @Description("Проверка создания и удаления проекта")
    @Owner("Gayaz Akhunov")
    public void checkCreateProject(){
        open("/");
        $(byText("Login")).click();
        $x("//*[@name='email']").setValue(USERNAME);
        $x("//*[@name='password']").setValue(PASSWORD);
        $(byText("Sign in")).click();
        $(byText("Projects")).shouldBe(visible);
        $x("//*[text()='Create new project']").click();
        $("[id=project-name]").setValue(projectName);
        $("[id=project-code]").setValue(projectCode);
        $("[id=description-area]").setValue("Project for education of automation QA");
        $x("//*[text()='Create project']").click();
        sleep(5000);
        $x("//*[@aria-label='Side menu']//header").shouldHave(text(projectName));
        $(byText("Projects")).click();
        $(byText("Projects")).shouldBe(visible);
        $x("//tbody").shouldHave(text(projectName));
        $x("//button[@aria-label='Open action menu']").click();
        $x("//*[@data-testid='remove']").click();
        $x("//span[text()='Delete project']").click();
        $x("//tr[@class='qa-project-row']//td[contains(text(), '" + projectName + "')]").shouldNot(exist);
    }
}