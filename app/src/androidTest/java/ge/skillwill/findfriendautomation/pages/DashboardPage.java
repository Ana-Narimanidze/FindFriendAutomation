package ge.skillwill.findfriendautomation.pages;

import ge.skillwill.findfriendautomation.R;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

public class DashboardPage {

    public void checkDashboardIsLoaded() {

        onView(withText("Dashboard"))
                .check(matches(isDisplayed()));
    }

    public void openBurgerMenu() {

        onView(withId(R.id.burgerMenuButton))
                .perform(click());
    }

    public void openFriendsPage() {

        onView(withId(R.id.friendsButton))
                .perform(click());
    }
}
