package ge.skillwill.findfriendautomation.pages;

import ge.skillwill.findfriendautomation.R;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

public class ChatPage {

    public void checkChatOpened(String friendName) {

        onView(withId(R.id.chatTitle))
                .check(matches(withText("Chat with " + friendName)));
    }

    public void sendMessage(String message) {

        onView(withId(R.id.messageInput))
                .perform(typeText(message), closeSoftKeyboard());

        onView(withId(R.id.sendButton))
                .perform(click());
    }

    public void checkMessageSent(String message) {

        onView(withId(R.id.sentMessage))
                .check(matches(withText(message)));
    }
}
