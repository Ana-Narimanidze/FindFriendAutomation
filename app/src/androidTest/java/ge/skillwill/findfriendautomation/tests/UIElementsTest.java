package ge.skillwill.findfriendautomation.tests;

import androidx.test.ext.junit.rules.ActivityScenarioRule;

import ge.skillwill.findfriendautomation.MainActivity;
import ge.skillwill.findfriendautomation.steps.DashboardSteps;
import ge.skillwill.findfriendautomation.steps.MenuSteps;
import ge.skillwill.findfriendautomation.steps.UIElementsSteps;

import org.junit.Rule;
import org.junit.Test;

public class UIElementsTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    DashboardSteps dashboardSteps = new DashboardSteps();
    MenuSteps menuSteps = new MenuSteps();
    UIElementsSteps uiElementsSteps = new UIElementsSteps();

    @Test
    public void checkUIElementsButtonAttributesTest() {
        dashboardSteps.checkDashboardLoaded();
        dashboardSteps.openBurgerMenu();

        menuSteps.openUIElementsOption();

        uiElementsSteps.checkUIElementsPageOpened();
        uiElementsSteps.disableEnableButtonCheckbox();
        uiElementsSteps.disableClickableButtonCheckbox();
        uiElementsSteps.checkSimpleButtonAttributesAreDisabled();
    }
}