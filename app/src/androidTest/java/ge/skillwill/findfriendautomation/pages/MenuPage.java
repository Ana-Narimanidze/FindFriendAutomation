package ge.skillwill.findfriendautomation.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

public class MenuPage {

    public void openUIElements() {

        onView(withText("UIElements"))
                .perform(click());
    }
}
