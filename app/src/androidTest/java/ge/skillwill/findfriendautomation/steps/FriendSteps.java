package ge.skillwill.findfriendautomation.steps;

import ge.skillwill.findfriendautomation.pages.ChatPage;
import ge.skillwill.findfriendautomation.pages.FriendsPage;

public class FriendSteps {

    FriendsPage friendsPage = new FriendsPage();
    ChatPage chatPage = new ChatPage();

    public void scrollToFriend(String friendName) {
        friendsPage.scrollToFriend(friendName);
    }

    public void findFriend(String friendName) {
        friendsPage.openFriendChat(friendName);
    }

    public void checkChatWithFriend(String friendName) {
        chatPage.checkChatOpened(friendName);
    }

    public void sendMessage(String message) {
        chatPage.sendMessage(message);
    }

    public void checkMessageSent(String message) {
        chatPage.checkMessageSent(message);
    }
}
