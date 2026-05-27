package ge.skillwill.findfriendautomation.pages;

import ge.skillwill.findfriendautomation.R;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isClickable;
import static androidx.test.espresso.matcher.ViewMatchers.isEnabled;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import org.hamcrest.Matchers;

public class UIElementsPage {

    public void checkUIElementsPageOpened() {

        onView(withId(R.id.uiElementsTitle))
                .check(matches(isEnabled()));
    }

    public void disableEnableButton() {

        onView(withId(R.id.enableButtonCheckbox))
                .perform(click());
    }

    public void disableClickableButton() {

        onView(withId(R.id.clickableButtonCheckbox))
                .perform(click());
    }

    public void checkSimpleButtonDisabled() {

        onView(withId(R.id.simpleButton))
                .check(matches(Matchers.not(isEnabled())));

        onView(withId(R.id.simpleButton))
                .check(matches(Matchers.not(isClickable())));
    }
}
