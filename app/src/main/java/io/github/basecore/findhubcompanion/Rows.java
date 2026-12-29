package io.github.basecore.findhubcompanion;

import android.content.Context;
import android.view.Gravity;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;

final class Rows {
    private Rows() {}

    static LinearLayout switchHint(Context c, CharSequence label, CharSequence hint, boolean checked, CompoundButton.OnCheckedChangeListener listener) {
        LinearLayout line = new LinearLayout(c);
        line.setGravity(Gravity.CENTER_VERTICAL);
        line.setPadding(Ui.dp(c, 20), Ui.dp(c, 14), Ui.dp(c, 20), Ui.dp(c, 14));
        LinearLayout texts = new LinearLayout(c);
        texts.setOrientation(LinearLayout.VERTICAL);
        texts.addView(Ui.text(c, label, 16, Ui.TEXT, false));
        texts.addView(Ui.text(c, hint, 13, Ui.TEXT_SOFT, false));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, -2, 1f);
        params.rightMargin = Ui.dp(c, 12);
        line.addView(texts, params);
        Switch toggle = new Switch(c);
        toggle.setChecked(checked);
        toggle.setOnCheckedChangeListener(listener);
        line.addView(toggle);
        return line;
    }
}
