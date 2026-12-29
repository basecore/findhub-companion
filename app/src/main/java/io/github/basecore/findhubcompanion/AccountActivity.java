package io.github.basecore.findhubcompanion;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class AccountActivity extends Activity {
    private static final Pattern ACCOUNT = Pattern.compile("/android/find/u/(\\d{1,2})");

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        Uri data = getIntent().getData();
        Matcher matcher = ACCOUNT.matcher(data == null ? "" : data.toString());
        if (matcher.find()) {
            int number = Integer.parseInt(matcher.group(1));
            Settings.setGoogleAccount(this, number);
            Toast.makeText(this, getString(R.string.account_saved, number + 1), Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(this, R.string.account_not_found, Toast.LENGTH_LONG).show();
        }
        finish();
    }
}
