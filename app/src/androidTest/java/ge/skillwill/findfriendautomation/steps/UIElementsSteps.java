package ge.skillwill.findfriendautomation.steps;

import ge.skillwill.findfriendautomation.pages.UIElementsPage;

public class UIElementsSteps {

    UIElementsPage uiElementsPage = new UIElementsPage();

    public void checkUIElementsPageOpened() {
        uiElementsPage.checkUIElementsPageOpened();
    }

    public void disableEnableButtonCheckbox() {
        uiElementsPage.disableEnableButton();
    }

    public void disableClickableButtonCheckbox() {
        uiElementsPage.disableClickableButton();
    }

    public void checkSimpleButtonAttributesAreDisabled() {
        uiElementsPage.checkSimpleButtonDisabled();
    }
}
