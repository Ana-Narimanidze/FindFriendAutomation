package ge.skillwill.findfriendautomation.steps;

import ge.skillwill.findfriendautomation.pages.DashboardPage;

public class DashboardSteps {

    DashboardPage dashboardPage = new DashboardPage();

    public void checkDashboardLoaded() {
        dashboardPage.checkDashboardIsLoaded();
    }

    public void openBurgerMenu() {
        dashboardPage.openBurgerMenu();
    }

    public void openFriendsPage() {
        dashboardPage.openFriendsPage();
    }
}
