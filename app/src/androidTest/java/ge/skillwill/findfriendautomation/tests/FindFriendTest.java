package ge.skillwill.findfriendautomation.tests;

import androidx.test.ext.junit.rules.ActivityScenarioRule;

import ge.skillwill.findfriendautomation.MainActivity;
import ge.skillwill.findfriendautomation.steps.DashboardSteps;
import ge.skillwill.findfriendautomation.steps.FriendSteps;

import org.junit.Rule;
import org.junit.Test;

public class FindFriendTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    DashboardSteps dashboardSteps = new DashboardSteps();
    FriendSteps friendSteps = new FriendSteps();

    @Test
    public void findFriendAndSendMessageTest() {
        String friendName = "Friend 17";
        String message = "Hello Friend 17";

        dashboardSteps.checkDashboardLoaded();
        dashboardSteps.openFriendsPage();

        friendSteps.scrollToFriend(friendName);
        friendSteps.findFriend(friendName);

        friendSteps.checkChatWithFriend(friendName);
        friendSteps.sendMessage(message);
        friendSteps.checkMessageSent(message);
    }
}