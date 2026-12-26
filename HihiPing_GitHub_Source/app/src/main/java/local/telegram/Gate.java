package local.telegram;

// Decompiled from: Llocal/telegram/Gate;
public final class Gate {


    public void Gate() {
        super();
        return;
    }

    private static int dp(android.app.Activity p0, int p1) {
        // virtual: android.app.Activity.getResources -> android.content.res.Resources
        result = android.app.Activity.getResources(p0);
        p0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(p0);
        p0 = result;
        p0 = p0.density; // float
        p1 = (float) p1;
        p0 = p0 * p1;
        p1 = 0.5f; // 0x3f000000
        p0 += p1;
        p0 = (int) p0;
        return p0;
    }

    public static void show(android.app.Activity p0) {
        // virtual: android.app.Activity.isFinishing -> boolean
        result = android.app.Activity.isFinishing(p0);
        v0 = result;
        if (v0 == null) goto L_000e;
        return;
        v0 = new android.app.Dialog();
        v0 = /* new android.app.Dialog(p0); */ android.app.Dialog.<init>(v0, p0);
        v1 = 1;
        // virtual: android.app.Dialog.requestWindowFeature -> boolean
        result = android.app.Dialog.requestWindowFeature(v0, v1);
        v2 = 0;
        android.app.Dialog.setCancelable(v0, v2);
        android.app.Dialog.setCanceledOnTouchOutside(v0, v2);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(p0); */ android.widget.LinearLayout.<init>(v3, p0);
        android.widget.LinearLayout.setOrientation(v3, v1);
        v4 = 22;
        // static: local.telegram.Gate.dp -> int
        result = local.telegram.Gate.dp(p0, v4);
        v5 = result;
        v6 = 32;
        // static: local.telegram.Gate.dp -> int
        result = local.telegram.Gate.dp(p0, v6);
        v6 = result;
        // static: local.telegram.Gate.dp -> int
        result = local.telegram.Gate.dp(p0, v4);
        v7 = result;
        // static: local.telegram.Gate.dp -> int
        result = local.telegram.Gate.dp(p0, v4);
        v4 = result;
        android.widget.LinearLayout.setPadding(v3, v5, v6, v7, v4);
        v4 = new android.graphics.drawable.GradientDrawable();
        v4 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v4);
        v5 = -1;
        android.graphics.drawable.GradientDrawable.setColor(v4, v5);
        v6 = 20;
        // static: local.telegram.Gate.dp -> int
        result = local.telegram.Gate.dp(p0, v6);
        v6 = result;
        v6 = (float) v6;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v4, v6);
        android.widget.LinearLayout.setBackgroundDrawable(v3, v4);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(p0); */ android.widget.TextView.<init>(v4, p0);
        v6 = "Join our official Telegram group for new APK updates.";
        android.widget.TextView.setText(v4, v6);
        v6 = -14079703;
        android.widget.TextView.setTextColor(v4, v6);
        v6 = 18.0f; // 0x41900000
        android.widget.TextView.setTextSize(v4, v6);
        v7 = 17;
        android.widget.TextView.setGravity(v4, v7);
        v8 = 10;
        // static: local.telegram.Gate.dp -> int
        result = local.telegram.Gate.dp(p0, v8);
        v8 = result;
        v9 = 38;
        // static: local.telegram.Gate.dp -> int
        result = local.telegram.Gate.dp(p0, v9);
        v9 = result;
        android.widget.TextView.setPadding(v4, v2, v8, v2, v9);
        v8 = new android.widget.LinearLayout$LayoutParams();
        v9 = -2;
        v8 = /* new android.widget.LinearLayout$LayoutParams(v5, v9); */ android.widget.LinearLayout$LayoutParams.<init>(v8, v5, v9);
        android.widget.LinearLayout.addView(v3, v4, v8);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(p0); */ android.widget.TextView.<init>(v4, p0);
        v8 = "JOIN TELEGRAM";
        android.widget.TextView.setText(v4, v8);
        android.widget.TextView.setTextColor(v4, v5);
        android.widget.TextView.setTextSize(v4, v6);
        v6 = android.graphics.Typeface.DEFAULT; // static android.graphics.Typeface
        android.widget.TextView.setTypeface(v4, v6, v1);
        android.widget.TextView.setGravity(v4, v7);
        v1 = new android.graphics.drawable.GradientDrawable();
        v1 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v1);
        v6 = -9967367;
        android.graphics.drawable.GradientDrawable.setColor(v1, v6);
        v6 = 15;
        // static: local.telegram.Gate.dp -> int
        result = local.telegram.Gate.dp(p0, v6);
        v6 = result;
        v6 = (float) v6;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v1, v6);
        android.widget.TextView.setBackgroundDrawable(v4, v1);
        v1 = "Mở Telegr";
        android.widget.TextView.setContentDescription(v4, v1);
        v1 = new android.widget.LinearLayout$LayoutParams();
        v6 = 62;
        // static: local.telegram.Gate.dp -> int
        result = local.telegram.Gate.dp(p0, v6);
        v6 = result;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v5, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v5, v6);
        android.widget.LinearLayout.addView(v3, v4, v1);
        v1 = new local.telegram.Gate$1();
        v1 = /* new local.telegram.Gate$1(p0, v0); */ local.telegram.Gate$1.<init>(v1, p0, v0);
        android.widget.TextView.setOnClickListener(v4, v1);
        android.app.Dialog.setContentView(v0, v3);
        // virtual: android.app.Dialog.getWindow -> android.view.Window
        result = android.app.Dialog.getWindow(v0);
        v1 = result;
        if (v1 == null) goto L_01d4;
        v3 = new android.graphics.drawable.ColorDrawable();
        v3 = /* new android.graphics.drawable.ColorDrawable(v2); */ android.graphics.drawable.ColorDrawable.<init>(v3, v2);
        android.view.Window.setBackgroundDrawable(v1, v3);
        v2 = 2;
        android.view.Window.addFlags(v1, v2);
        // virtual: android.view.Window.getAttributes -> android.view.WindowManager$LayoutParams
        result = android.view.Window.getAttributes(v1);
        v2 = result;
        v3 = 1059481190;
        v2.dimAmount = v3; // float
        android.view.Window.setAttributes(v1, v2);
        android.app.Dialog.show(v0);
        if (v1 == null) goto L_0206;
        // virtual: android.app.Activity.getResources -> android.content.res.Resources
        result = android.app.Activity.getResources(p0);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v0 = v0.widthPixels; // int
        v2 = 28;
        // static: local.telegram.Gate.dp -> int
        result = local.telegram.Gate.dp(p0, v2);
        p0 = result;
        v0 -= p0;
        android.view.Window.setLayout(v1, v0, v9);
        return;
    }

}
