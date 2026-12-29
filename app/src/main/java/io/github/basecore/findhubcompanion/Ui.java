package io.github.basecore.findhubcompanion;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

final class Ui {
    static final int BACKGROUND = 0xFFF0F4F9;
    static final int CARD = 0xFFFFFFFF;
    static final int PRIMARY = 0xFF0B57D0;
    static final int PRIMARY_SOFT = 0xFFD3E3FD;
    static final int TEXT = 0xFF1F1F1F;
    static final int TEXT_SOFT = 0xFF444746;
    static final int DIVIDER = 0xFFE3E8EF;
    static final int NAVY = 0xFF16243A;

    interface Pick {
        void on(int index);
    }

    interface Text {
        void on(String value);
    }

    private Ui() {}

    static int dp(Context c, int value) {
        return Math.round(value * c.getResources().getDisplayMetrics().density);
    }

    static GradientDrawable round(Context c, int color, int radius) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(dp(c, radius));
        return shape;
    }

    static TextView text(Context c, CharSequence value, int sp, int color, boolean bold) {
        TextView view = new TextView(c);
        view.setText(value);
        view.setTextSize(sp);
        view.setTextColor(color);
        view.setLineSpacing(0, 1.15f);
        if (bold) view.setTypeface(Typeface.DEFAULT_BOLD);
        return view;
    }

    private static LinearLayout box(Context c, int padding) {
        LinearLayout box = new LinearLayout(c);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(c, padding), dp(c, padding), dp(c, padding), dp(c, padding));
        box.setBackground(round(c, CARD, 24));
        box.setClipToOutline(true);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = dp(c, 14);
        box.setLayoutParams(params);
        return box;
    }

    static LinearLayout card(Context c) {
        return box(c, 20);
    }

    static LinearLayout group(Context c) {
        return box(c, 0);
    }

    static LinearLayout note(Context c) {
        LinearLayout note = card(c);
        note.setBackground(round(c, PRIMARY_SOFT, 24));
        note.addView(text(c, c.getString(R.string.note_title), 16, TEXT, true));
        TextView body = text(c, c.getString(R.string.note_body), 14, TEXT_SOFT, false);
        body.setPadding(0, dp(c, 6), 0, 0);
        note.addView(body);
        return note;
    }

    static void ripple(View view) {
        TypedValue value = new TypedValue();
        view.getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, value, true);
        view.setForeground(view.getContext().getDrawable(value.resourceId));
    }

    static LinearLayout row(Context c, CharSequence title, CharSequence subtitle, View.OnClickListener click) {
        LinearLayout row = new LinearLayout(c);
        row.setOrientation(LinearLayout.VERTICAL);
        row.setPadding(dp(c, 20), dp(c, 16), dp(c, 20), dp(c, 16));
        row.addView(text(c, title, 16, TEXT, false));
        if (subtitle != null) row.addView(text(c, subtitle, 13, TEXT_SOFT, false));
        ripple(row);
        row.setOnClickListener(click);
        return row;
    }

    static LinearLayout switchRow(Context c, CharSequence label, boolean checked, CompoundButton.OnCheckedChangeListener listener) {
        LinearLayout line = new LinearLayout(c);
        line.setGravity(Gravity.CENTER_VERTICAL);
        line.setPadding(dp(c, 20), dp(c, 14), dp(c, 20), dp(c, 14));
        line.addView(text(c, label, 16, TEXT, false), new LinearLayout.LayoutParams(0, -2, 1f));
        Switch toggle = new Switch(c);
        toggle.setChecked(checked);
        toggle.setOnCheckedChangeListener(listener);
        line.addView(toggle);
        return line;
    }

    static ImageView icon(Context c, int resource, int background, int sizeDp, int paddingDp) {
        ImageView view = new ImageView(c);
        view.setImageResource(resource);
        view.setBackground(round(c, background, sizeDp / 2));
        view.setPadding(dp(c, paddingDp), dp(c, paddingDp), dp(c, paddingDp), dp(c, paddingDp));
        view.setLayoutParams(new LinearLayout.LayoutParams(dp(c, sizeDp), dp(c, sizeDp)));
        return view;
    }

    static ImageView serviceIcon(Context c, String service, int sizeDp) {
        boolean apple = Settings.APPLE.equals(service);
        Drawable official = null;
        if (!apple) {
            try {
                official = c.getPackageManager().getApplicationIcon("com.google.android.apps.adm");
            } catch (Exception ignored) {
                official = null;
            }
        }
        if (official == null) {
            int id = c.getResources().getIdentifier(apple ? "logo_apple" : "logo_google", "drawable", c.getPackageName());
            if (id != 0) official = c.getDrawable(id);
        }
        if (official == null) {
            return icon(c, apple ? R.drawable.ic_service_apple : R.drawable.ic_service_google, NAVY, sizeDp, 6);
        }
        ImageView view = new ImageView(c);
        view.setImageDrawable(official);
        view.setBackground(round(c, BACKGROUND, sizeDp / 2));
        view.setPadding(dp(c, 8), dp(c, 8), dp(c, 8), dp(c, 8));
        view.setLayoutParams(new LinearLayout.LayoutParams(dp(c, sizeDp), dp(c, sizeDp)));
        return view;
    }

    static View divider(Context c) {
        View line = new View(c);
        line.setBackgroundColor(DIVIDER);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, dp(c, 1));
        params.leftMargin = dp(c, 20);
        line.setLayoutParams(params);
        return line;
    }

    static Button button(Context c, CharSequence label, boolean primary, View.OnClickListener click) {
        Button button = new Button(c);
        button.setAllCaps(false);
        button.setText(label);
        button.setTextSize(16);
        button.setTextColor(primary ? 0xFFFFFFFF : PRIMARY);
        button.setBackground(round(c, primary ? PRIMARY : PRIMARY_SOFT, 28));
        button.setMinHeight(dp(c, 56));
        button.setOnClickListener(click);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = dp(c, 16);
        button.setLayoutParams(params);
        return button;
    }

    private static Dialog frame(Activity a, LinearLayout content) {
        Dialog dialog = new Dialog(a, android.R.style.Theme_DeviceDefault_Light_Dialog_NoActionBar);
        FrameLayout holder = new FrameLayout(a);
        int margin = dp(a, 12);
        holder.setPadding(margin, margin, margin, margin);
        holder.addView(content, new FrameLayout.LayoutParams(-1, -2));
        dialog.setContentView(holder);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(Gravity.BOTTOM);
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        }
        return dialog;
    }

    private static LinearLayout sheetContent(Activity a, CharSequence title) {
        LinearLayout content = new LinearLayout(a);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(a, 12), dp(a, 20), dp(a, 12), dp(a, 12));
        content.setBackground(round(a, CARD, 28));
        TextView heading = text(a, title, 20, TEXT, true);
        heading.setPadding(dp(a, 8), 0, dp(a, 8), dp(a, 8));
        content.addView(heading);
        return content;
    }

    static Dialog sheet(Activity a, CharSequence title, String[] labels, int[] icons, Pick pick, Runnable cancel) {
        LinearLayout content = sheetContent(a, title);
        Dialog dialog = frame(a, content);
        for (int i = 0; i < labels.length; i++) {
            final int index = i;
            LinearLayout row = new LinearLayout(a);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(dp(a, 8), dp(a, 12), dp(a, 8), dp(a, 12));
            if (icons != null) row.addView(icon(a, icons[i], PRIMARY_SOFT, 44, 10));
            TextView label = text(a, labels[i], 16, TEXT, false);
            label.setPadding(icons != null ? dp(a, 16) : 0, 0, 0, 0);
            row.addView(label, new LinearLayout.LayoutParams(0, -2, 1f));
            ripple(row);
            row.setOnClickListener(view -> {
                dialog.dismiss();
                pick.on(index);
            });
            content.addView(row);
        }
        if (cancel != null) dialog.setOnCancelListener(d -> cancel.run());
        dialog.show();
        return dialog;
    }

    static Dialog sheetInput(Activity a, CharSequence title, CharSequence hint, String initial, Text done, Runnable back, Runnable cancel) {
        LinearLayout content = sheetContent(a, title);
        Dialog dialog = frame(a, content);
        EditText input = new EditText(a);
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        input.setSingleLine(true);
        input.setHint(hint);
        input.setText(initial);
        input.setTextSize(16);
        input.setTextColor(TEXT);
        input.setBackground(round(a, BACKGROUND, 16));
        input.setPadding(dp(a, 16), dp(a, 14), dp(a, 16), dp(a, 14));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.topMargin = dp(a, 4);
        content.addView(input, params);
        content.addView(button(a, a.getString(android.R.string.ok), true, view -> {
            dialog.dismiss();
            done.on(input.getText().toString().trim());
        }));
        content.addView(button(a, a.getString(R.string.back), false, view -> {
            dialog.dismiss();
            back.run();
        }));
        if (cancel != null) dialog.setOnCancelListener(d -> cancel.run());
        Window window = dialog.getWindow();
        if (window != null) window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE | WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        dialog.show();
        input.requestFocus();
        input.setSelection(input.getText().length());
        return dialog;
    }
}
