package noxid.fox.sckit;

// Decompiled from: Lnoxid/fox/sckit/LiteShieldLogActivity;
public class LiteShieldLogActivity extends android.app.Activity implements android.view.View$OnClickListener {

    // --- Static Fields ---
    private static final java.lang.String EXTRA_ERROR_CODE;
    private static final java.lang.String EXTRA_MESSAGE;

    // --- Instance Fields ---
    private android.widget.Button exitBtn;

    public void LiteShieldLogActivity() {
        super();
        return;
    }

    public static void start(android.content.Context p0, int p1, java.lang.String p2) {
        v0 = new android.content.Intent();
        v1 = noxid.fox.sckit.LiteShieldLogActivity.class;
        v0 = /* new android.content.Intent(p0, v1); */ android.content.Intent.<init>(v0, p0, v1);
        v1 = "errorCode";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v0, v1, p1);
        v1 = "message";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v0, v1, p2);
        v1 = (p0 instanceof android.app.Activity) ? 1 : 0;
        if (v1 != null) goto L_0038;
        v1 = 2.524354896707238e-29f; // 0x10000000
        // virtual: android.content.Intent.addFlags -> android.content.Intent
        result = android.content.Intent.addFlags(v0, v1);
        android.content.Context.startActivity(p0, v0);
        return;
    }

    public void method_48295() {
        android.app.Activity.onBackPressed(this);
        noxid.fox.sckit.LiteShieldLogActivity.finishAndRemoveTask(this);
        v0 = 0;
        java.lang.System.exit(v0);
        return;
    }

    public void method_48296() {
        v0 = this.exitBtn; // android.widget.Button
        if (v2 != v0) goto L_0016;
        noxid.fox.sckit.LiteShieldLogActivity.finish(this);
        v0 = 0;
        java.lang.System.exit(v0);
        return;
    }

    protected void method_48297() {
        v0 = this;
        v1 = 1;
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.requestWindowFeature -> boolean
        result = noxid.fox.sckit.LiteShieldLogActivity.requestWindowFeature(v0, v1);
        android.app.Activity.onCreate(this, v32);
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getIntent -> android.content.Intent
        result = noxid.fox.sckit.LiteShieldLogActivity.getIntent(v0);
        v2 = result;
        v3 = "errorCode";
        v4 = -1;
        // virtual: android.content.Intent.getIntExtra -> int
        result = android.content.Intent.getIntExtra(v2, v3, v4);
        v3 = result;
        v5 = "message";
        // virtual: android.content.Intent.getStringExtra -> java.lang.String
        result = android.content.Intent.getStringExtra(v2, v5);
        v5 = result;
        if (v5 != null) goto L_0040;
        v5 = "";
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v6 = result;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v6);
        v6 = result;
        v6 = v6.locale; // java.util.Locale
        // virtual: java.util.Locale.getLanguage -> java.lang.String
        result = java.util.Locale.getLanguage(v6);
        v7 = result;
        v8 = "zh";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v7, v8);
        v7 = result;
        v8 = new android.widget.LinearLayout();
        v8 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v8, v0);
        android.widget.LinearLayout.setOrientation(v8, v1);
        v9 = "#F4F6FA";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.widget.LinearLayout.setBackgroundColor(v8, v9);
        v9 = new android.widget.LinearLayout$LayoutParams();
        v9 = /* new android.widget.LinearLayout$LayoutParams(v4, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v9, v4, v4);
        android.widget.LinearLayout.setLayoutParams(v8, v9);
        v9 = new android.widget.TextView();
        v9 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v9, v0);
        v10 = "#1565C0";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v10);
        v10 = result;
        android.widget.TextView.setBackgroundColor(v9, v10);
        if (v7 == null) goto L_00c6;
        v10 = "日�";
        goto L_00cc;
        v10 = "Log Details";
        android.widget.TextView.setText(v9, v10);
        android.widget.TextView.setTextColor(v9, v4);
        v10 = 19.0f; // 0x41980000
        v11 = 2;
        android.widget.TextView.setTextSize(v9, v11, v10);
        v10 = 0;
        android.widget.TextView.setTypeface(v9, v10, v1);
        v12 = 17;
        android.widget.TextView.setGravity(v9, v12);
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v12 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v12);
        v12 = result;
        v12 = v12.density; // float
        v13 = 46.0f; // 0x42380000
        v12 = v12 * v13;
        v12 = (int) v12;
        v13 = new android.widget.LinearLayout$LayoutParams();
        v13 = /* new android.widget.LinearLayout$LayoutParams(v4, v12); */ android.widget.LinearLayout$LayoutParams.<init>(v13, v4, v12);
        android.widget.TextView.setLayoutParams(v9, v13);
        android.widget.LinearLayout.addView(v8, v9);
        v13 = new android.widget.ScrollView();
        v13 = /* new android.widget.ScrollView(v0); */ android.widget.ScrollView.<init>(v13, v0);
        v14 = new android.widget.LinearLayout$LayoutParams();
        v15 = 1.0f; // 0x3f800000
        v10 = 0;
        v14 = /* new android.widget.LinearLayout$LayoutParams(v4, v10, v15); */ android.widget.LinearLayout$LayoutParams.<init>(v14, v4, v10, v15);
        android.widget.ScrollView.setLayoutParams(v13, v14);
        v14 = new android.widget.LinearLayout();
        v14 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v14, v0);
        android.widget.LinearLayout.setOrientation(v14, v1);
        android.widget.LinearLayout.setGravity(v14, v1);
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v15 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v15);
        v15 = result;
        v15 = v15.density; // float
        v17 = 26.0f; // 0x41d00000
        v15 = v15 * v17;
        v15 = (int) v15;
        android.widget.LinearLayout.setPadding(v14, v15, v15, v15, v15);
        v10 = new android.widget.TextView();
        v10 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v10, v0);
        if (v7 == null) goto L_019a;
        v18 = "日�";
        goto L_01a0;
        v18 = "Log Info";
        v4 = v18;
        android.widget.TextView.setText(v10, v4);
        v4 = 20.0f; // 0x41a00000
        android.widget.TextView.setTextSize(v10, v11, v4);
        v18 = "#22264A";
        v20 = 20.0f; // 0x41a00000
        result = android.graphics.Color.parseColor(v18); // int
        v4 = result;
        android.widget.TextView.setTextColor(v10, v4);
        v4 = 0;
        android.widget.TextView.setTypeface(v10, v4, v1);
        android.widget.TextView.setGravity(v10, v1);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v1 = -2;
        v11 = -1;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v11, v1); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v11, v1);
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v11 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v11);
        v11 = result;
        v11 = v11.density; // float
        v21 = 18.0f; // 0x41900000
        v11 = v11 * v21;
        v11 = (int) v11;
        v4.bottomMargin = v11; // int
        android.widget.LinearLayout.addView(v14, v10, v4);
        v11 = new android.widget.TextView();
        v11 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v11, v0);
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        if (v7 == null) goto L_0230;
        v22 = "错误";
        goto L_0236;
        v22 = "Error Code: ";
        v23 = v2;
        v2 = v22;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        v1 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        android.widget.TextView.setText(v11, v1);
        v1 = 16.0f; // 0x41800000
        v2 = 2;
        android.widget.TextView.setTextSize(v11, v2, v1);
        v2 = "#D32F2F";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.widget.TextView.setTextColor(v11, v2);
        v2 = 1;
        android.widget.TextView.setGravity(v11, v2);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v24 = v3;
        v1 = -2;
        v3 = -1;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v3, v1); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v3, v1);
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v1 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v1);
        v1 = result;
        v1 = v1.density; // float
        v3 = 8.0f; // 0x41000000
        v1 = v1 * v3;
        v1 = (int) v1;
        v2.bottomMargin = v1; // int
        android.widget.LinearLayout.addView(v14, v11, v2);
        v1 = new android.widget.TextView();
        v1 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v1, v0);
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        if (v7 == null) goto L_02de;
        v25 = "详细";
        goto L_02e4;
        v25 = "Details: ";
        v26 = v2;
        v2 = v25;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        v2 = result;
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        android.widget.TextView.setText(v1, v2);
        v2 = 16.0f; // 0x41800000
        v3 = 2;
        android.widget.TextView.setTextSize(v1, v3, v2);
        v2 = "#38404B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.widget.TextView.setTextColor(v1, v2);
        v2 = 8388627;
        android.widget.TextView.setGravity(v1, v2);
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v2 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v2 = result;
        v2 = v2.density; // float
        v2 = v2 * v21;
        v2 = (int) v2;
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v3 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v3);
        v3 = result;
        v3 = v3.density; // float
        v21 = 13.0f; // 0x41500000
        v3 = v3 * v21;
        v3 = (int) v3;
        android.widget.TextView.setPadding(v1, v2, v3, v2, v3);
        v21 = new android.graphics.drawable.GradientDrawable();
        android.graphics.drawable.GradientDrawable.<init>(v21);
        v25 = v21;
        v21 = "#FAFAFE";
        v27 = v2;
        result = android.graphics.Color.parseColor(v21); // int
        v2 = result;
        v21 = v3;
        v3 = v25;
        android.graphics.drawable.GradientDrawable.setColor(v3, v2);
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v2 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v2 = result;
        v2 = v2.density; // float
        v25 = 14.0f; // 0x41600000
        v2 = v2 * v25;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v3, v2);
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v2 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v2 = result;
        v2 = v2.density; // float
        v28 = v4;
        v25 = v5;
        v4 = (double) v2;
        v29 = 4608083138725491507L;
        v4 = v4 * v29;
        v2 = (int) v4;
        v4 = "#D6D9E6";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v3, v2, v4);
        android.widget.TextView.setBackground(v1, v3);
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v2 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v2 = result;
        v2 = v2.density; // float
        v4 = 1070386381;
        v2 = v2 * v4;
        android.widget.TextView.setElevation(v1, v2);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v4 = -2;
        v5 = -1;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v5, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v5, v4);
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v4 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v4);
        v4 = result;
        v4 = v4.density; // float
        v5 = 22.0f; // 0x41b00000
        v4 = v4 * v5;
        v4 = (int) v4;
        v2.bottomMargin = v4; // int
        android.widget.LinearLayout.addView(v14, v1, v2);
        android.widget.ScrollView.addView(v13, v14);
        android.widget.LinearLayout.addView(v8, v13);
        v4 = new android.widget.Button();
        v4 = /* new android.widget.Button(v0); */ android.widget.Button.<init>(v4, v0);
        v0.exitBtn = v4; // android.widget.Button
        v4 = v0.exitBtn; // android.widget.Button
        if (v7 == null) goto L_0490;
        v5 = "�";
        goto L_0496;
        v5 = "Exit";
        android.widget.Button.setText(v4, v5);
        v4 = v0.exitBtn; // android.widget.Button
        v5 = -1;
        android.widget.Button.setTextColor(v4, v5);
        v4 = v0.exitBtn; // android.widget.Button
        v19 = v1;
        v1 = 2;
        v5 = 16.0f; // 0x41800000
        android.widget.Button.setTextSize(v4, v1, v5);
        v1 = v0.exitBtn; // android.widget.Button
        v4 = 0;
        v5 = 1;
        android.widget.Button.setTypeface(v1, v4, v5);
        v1 = new android.graphics.drawable.GradientDrawable();
        v1 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v1);
        v4 = "#1976D2";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v1, v4);
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v4 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v4);
        v4 = result;
        v4 = v4.density; // float
        v4 = v4 * v20;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v1, v4);
        v4 = v0.exitBtn; // android.widget.Button
        android.widget.Button.setBackground(v4, v1);
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v4 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v4);
        v4 = result;
        v4 = v4.density; // float
        v5 = 9.0f; // 0x41100000
        v4 = v4 * v5;
        v4 = (int) v4;
        v5 = v0.exitBtn; // android.widget.Button
        v16 = v1;
        v1 = 0;
        android.widget.Button.setPadding(v5, v1, v4, v1, v4);
        v1 = new android.widget.LinearLayout$LayoutParams();
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v5 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v5);
        v5 = result;
        v5 = v5.density; // float
        v20 = 170.0f; // 0x432a0000
        v5 = v5 * v20;
        v5 = (int) v5;
        v20 = v2;
        v2 = -2;
        v1 = /* new android.widget.LinearLayout$LayoutParams(v5, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v1, v5, v2);
        v2 = 1;
        v1.gravity = v2; // int
        // virtual: noxid.fox.sckit.LiteShieldLogActivity.getResources -> android.content.res.Resources
        result = noxid.fox.sckit.LiteShieldLogActivity.getResources(v0);
        v2 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v2);
        v2 = result;
        v2 = v2.density; // float
        v5 = 28.0f; // 0x41e00000
        v2 = v2 * v5;
        v2 = (int) v2;
        v5 = 0;
        android.widget.LinearLayout$LayoutParams.setMargins(v1, v5, v5, v5, v2);
        v2 = v0.exitBtn; // android.widget.Button
        android.widget.Button.setOnClickListener(v2, v0);
        v2 = v0.exitBtn; // android.widget.Button
        android.widget.LinearLayout.addView(v8, v2, v1);
        noxid.fox.sckit.LiteShieldLogActivity.setContentView(v0, v8);
        return;
    }

}
