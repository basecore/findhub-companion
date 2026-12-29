package io.github.basecore.findhubcompanion;

import android.accounts.AccountManager;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

public final class AccountPickerActivity extends BaseActivity {
    private static final int REQUEST = 7;
    private boolean thenGuide;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        thenGuide = getIntent().getBooleanExtra("then_guide", false);
        showMenu();
    }

    private void showMenu() {
        String[] items = {getString(R.string.pick_phone), getString(R.string.pick_email), getString(R.string.pick_number)};
        int[] icons = {R.drawable.ic_step_phone, R.drawable.ic_step_account, R.drawable.ic_step_settings};
        Ui.sheet(this, getString(R.string.account_label), items, icons, index -> {
            if (index == 0) pickFromPhone();
            else if (index == 1) enterEmail();
            else pickNumber();
        }, this::done);
    }

    private void pickFromPhone() {
        try {
            Intent intent = AccountManager.newChooseAccountIntent(null, null, new String[] {"com.google"}, null, null, null, null);
            startActivityForResult(intent, REQUEST);
        } catch (Exception e) {
            Toast.makeText(this, R.string.no_google_accounts, Toast.LENGTH_LONG).show();
            showMenu();
        }
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        String name = data == null ? null : data.getStringExtra(AccountManager.KEY_ACCOUNT_NAME);
        if (requestCode == REQUEST && resultCode == RESULT_OK && name != null && name.contains("@")) {
            save(name);
        } else {
            if (requestCode == REQUEST) Toast.makeText(this, R.string.no_google_accounts, Toast.LENGTH_LONG).show();
            showMenu();
        }
    }

    private void enterEmail() {
        Ui.sheetInput(this, getString(R.string.pick_email), getString(R.string.email_hint), Settings.googleEmail(this), email -> {
            if (email.contains("@") && !email.contains(" ") && email.length() < 120) {
                save(email);
            } else {
                Toast.makeText(this, R.string.email_invalid, Toast.LENGTH_LONG).show();
                showMenu();
            }
        }, this::showMenu, this::done);
    }

    private void pickNumber() {
        String[] labels = new String[Settings.ACCOUNT_COUNT];
        for (int i = 0; i < labels.length; i++) labels[i] = getString(R.string.account_value, i + 1);
        Ui.sheet(this, getString(R.string.pick_number), labels, null, index -> {
            Settings.setGoogleAccount(this, index);
            Toast.makeText(this, getString(R.string.account_saved, index + 1), Toast.LENGTH_LONG).show();
            done();
        }, this::done);
    }

    private void save(String email) {
        Settings.setGoogleEmail(this, email);
        Toast.makeText(this, getString(R.string.account_saved_named, email), Toast.LENGTH_LONG).show();
        done();
    }

    private void done() {
        if (thenGuide) startActivity(new Intent(this, GuideActivity.class).putExtra("service", Settings.GOOGLE));
        finish();
    }
}
