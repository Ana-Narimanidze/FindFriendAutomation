package ge.skillwill.findfriendautomation.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

public class FriendsPage {

    public void scrollToFriend(String friendName) {

        onView(withText(friendName))
                .perform(scrollTo());
    }

    public void openFriendChat(String friendName) {

        onView(withText(friendName))
                .perform(click());
    }
}
