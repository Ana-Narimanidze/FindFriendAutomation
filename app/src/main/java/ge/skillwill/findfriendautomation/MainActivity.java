package ge.skillwill.findfriendautomation;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        showDashboard();
    }

    private TextView createTitle(String text) {
        TextView textView = new TextView(this);
        textView.setText(text);
        textView.setTextSize(24);
        textView.setPadding(30, 30, 30, 30);
        return textView;
    }

    private Button createButton(String text) {
        Button button = new Button(this);
        button.setText(text);
        return button;
    }

    private void setupRoot() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 20, 20, 20);

        setContentView(root);
    }

    private void showDashboard() {

        setupRoot();

        TextView dashboardTitle = createTitle("Dashboard");
        root.addView(dashboardTitle);

        Button burgerMenuButton = createButton("☰ Burger Menu");
        burgerMenuButton.setId(R.id.burgerMenuButton);
        root.addView(burgerMenuButton);

        Button friendsButton = createButton("Friends");
        friendsButton.setId(R.id.friendsButton);
        root.addView(friendsButton);

        burgerMenuButton.setOnClickListener(v -> showMenu());

        friendsButton.setOnClickListener(v -> showFriendsPage());
    }

    private void showMenu() {

        setupRoot();

        TextView menuTitle = createTitle("Main Menu");
        root.addView(menuTitle);

        Button uiElementsButton = createButton("UIElements");
        uiElementsButton.setId(R.id.uiElementsOption);
        root.addView(uiElementsButton);

        uiElementsButton.setOnClickListener(v -> showUIElementsPage());
    }

    private void showFriendsPage() {

        setupRoot();

        TextView friendsTitle = createTitle("Friends List");
        root.addView(friendsTitle);

        ScrollView scrollView = new ScrollView(this);

        LinearLayout listLayout = new LinearLayout(this);
        listLayout.setOrientation(LinearLayout.VERTICAL);

        for (int i = 1; i <= 25; i++) {

            Button friendButton = createButton("Friend " + i);

            int friendNumber = i;

            friendButton.setOnClickListener(v ->
                    showChatPage("Friend " + friendNumber));

            listLayout.addView(friendButton);
        }

        scrollView.addView(listLayout);

        root.addView(scrollView);
    }

    private void showChatPage(String friendName) {

        setupRoot();

        TextView chatTitle = createTitle("Chat with " + friendName);
        chatTitle.setId(R.id.chatTitle);
        root.addView(chatTitle);

        EditText messageInput = new EditText(this);
        messageInput.setHint("Type message");
        messageInput.setId(R.id.messageInput);
        root.addView(messageInput);

        Button sendButton = createButton("Send");
        sendButton.setId(R.id.sendButton);
        root.addView(sendButton);

        TextView sentMessage = new TextView(this);
        sentMessage.setId(R.id.sentMessage);
        sentMessage.setTextSize(20);
        root.addView(sentMessage);

        sendButton.setOnClickListener(v -> {

            String message = messageInput.getText().toString();

            sentMessage.setText(message);
        });
    }

    private void showUIElementsPage() {

        setupRoot();

        TextView title = createTitle("UIElements");
        title.setId(R.id.uiElementsTitle);
        root.addView(title);

        CheckBox enableButtonCheckbox = new CheckBox(this);
        enableButtonCheckbox.setText("Enable button");
        enableButtonCheckbox.setChecked(true);
        enableButtonCheckbox.setId(R.id.enableButtonCheckbox);

        root.addView(enableButtonCheckbox);

        CheckBox clickableButtonCheckbox = new CheckBox(this);
        clickableButtonCheckbox.setText("Clickable button");
        clickableButtonCheckbox.setChecked(true);
        clickableButtonCheckbox.setId(R.id.clickableButtonCheckbox);

        root.addView(clickableButtonCheckbox);

        Button simpleButton = createButton("Simple Button");
        simpleButton.setId(R.id.simpleButton);

        root.addView(simpleButton);

        enableButtonCheckbox.setOnCheckedChangeListener((buttonView, isChecked) -> {

            simpleButton.setEnabled(isChecked);
        });

        clickableButtonCheckbox.setOnCheckedChangeListener((buttonView, isChecked) -> {

            simpleButton.setClickable(isChecked);
        });
    }
}