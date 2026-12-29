package io.github.basecore.findhubcompanion;

import android.app.Activity;
import android.content.Context;

public abstract class BaseActivity extends Activity {
    @Override protected void attachBaseContext(Context base) {
        super.attachBaseContext(Settings.wrap(base));
    }
}
