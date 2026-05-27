package ge.skillwill.findfriendautomation.steps;

import ge.skillwill.findfriendautomation.pages.MenuPage;

public class MenuSteps {

    MenuPage menuPage = new MenuPage();

    public void openUIElementsOption() {
        menuPage.openUIElements();
    }
}