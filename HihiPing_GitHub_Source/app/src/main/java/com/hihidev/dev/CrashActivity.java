package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/CrashActivity;
public class CrashActivity extends android.app.Activity {

    // --- Static Fields ---
    private static java.lang.String COLOR_ACCENT_CYAN;
    private static java.lang.String COLOR_BG_END;
    private static java.lang.String COLOR_BG_START;
    private static java.lang.String COLOR_CARD_BG;
    private static java.lang.String COLOR_CARD_STROKE;
    private static java.lang.String COLOR_DANGER_RED;
    private static java.lang.String COLOR_GOLD;
    private static java.lang.String COLOR_SUCCESS_GREEN;
    private static java.lang.String COLOR_TEXT_PRIMARY;
    private static java.lang.String COLOR_TEXT_SECONDARY;
    public static java.lang.String EXTRA_CRASH_REPORT;
    public static java.lang.String EXTRA_ERROR_MESSAGE;

    // --- Instance Fields ---
    private java.lang.String crashReportText;
    private java.lang.String errorMessage;

    static {
        v0 = "#00F2FE";
        com.hihidev.dev.CrashActivity.COLOR_ACCENT_CYAN = v0; // static java.lang.String
        v0 = "#0B0F19";
        com.hihidev.dev.CrashActivity.COLOR_BG_END = v0; // static java.lang.String
        v0 = "#030712";
        com.hihidev.dev.CrashActivity.COLOR_BG_START = v0; // static java.lang.String
        v0 = "#0F172A";
        com.hihidev.dev.CrashActivity.COLOR_CARD_BG = v0; // static java.lang.String
        v0 = "#1E293B";
        com.hihidev.dev.CrashActivity.COLOR_CARD_STROKE = v0; // static java.lang.String
        v0 = "#EF4444";
        com.hihidev.dev.CrashActivity.COLOR_DANGER_RED = v0; // static java.lang.String
        v0 = "#F59E0B";
        com.hihidev.dev.CrashActivity.COLOR_GOLD = v0; // static java.lang.String
        v0 = "#10B981";
        com.hihidev.dev.CrashActivity.COLOR_SUCCESS_GREEN = v0; // static java.lang.String
        v0 = "#F8FAFC";
        com.hihidev.dev.CrashActivity.COLOR_TEXT_PRIMARY = v0; // static java.lang.String
        v0 = "#94A3B8";
        com.hihidev.dev.CrashActivity.COLOR_TEXT_SECONDARY = v0; // static java.lang.String
        v0 = "extra_crash_report";
        com.hihidev.dev.CrashActivity.EXTRA_CRASH_REPORT = v0; // static java.lang.String
        v0 = "extra_error_message";
        com.hihidev.dev.CrashActivity.EXTRA_ERROR_MESSAGE = v0; // static java.lang.String
        return;
    }

    public void CrashActivity() {
        v1 = this;
        v1 = /* new android.app.Activity(); */ android.app.Activity.<init>(v1);
        v0 = "";
        v1.crashReportText = v0; // java.lang.String
        v1.errorMessage = v0; // java.lang.String
        return;
    }

    static java.lang.String access$000(com.hihidev.dev.CrashActivity p0) {
        v1 = p0;
        v0 = v1.crashReportText; // java.lang.String
        return v0;
    }

    private android.widget.Button createCyberButton(java.lang.String p0, java.lang.String p1, boolean p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v0 = new android.widget.Button();
        v0 = /* new android.widget.Button(v6); */ android.widget.Button.<init>(v0, v6);
        android.widget.Button.setText(v0, v7);
        v1 = 2;
        v2 = 11.0f; // 0x41300000
        android.widget.Button.setTextSize(v0, v1, v2);
        v1 = 0;
        v2 = 1;
        android.widget.Button.setTypeface(v0, v1, v2);
        v1 = new android.graphics.drawable.GradientDrawable();
        v1 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v1);
        if (v9 == null) goto L_005e;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v2 = result;
        android.graphics.drawable.GradientDrawable.setColor(v1, v2);
        v2 = -1;
        android.widget.Button.setTextColor(v0, v2);
        goto L_00c6;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "#1A";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = "#";
        v5 = "";
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v8, v4, v5);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setColor(v1, v3);
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v6, v2);
        v2 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v1, v2, v3);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v2 = result;
        android.widget.Button.setTextColor(v0, v2);
        v2 = 12;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v6, v2);
        v2 = result;
        v2 = (float) v2;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v1, v2);
        android.widget.Button.setBackground(v0, v1);
        return v0;
    }

    private void createCyberCrashUI() {
        v34 = this;
        v0 = v34;
        v1 = new android.widget.ScrollView();
        v1 = /* new android.widget.ScrollView(v0); */ android.widget.ScrollView.<init>(v1, v0);
        v2 = 1;
        android.widget.ScrollView.setFillViewport(v1, v2);
        v3 = 2;
        android.widget.ScrollView.setOverScrollMode(v1, v3);
        v4 = new android.graphics.drawable.GradientDrawable();
        v5 = android.graphics.drawable.GradientDrawable$Orientation.TOP_BOTTOM; // static android.graphics.drawable.GradientDrawable$Orientation
        v6 = new int[v3];
        v7 = "#030712";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v7);
        v7 = result;
        v8 = 0;
        v0[v6] = v7;
        v7 = "#0B0F19";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v7);
        v7 = result;
        v0[v6] = v7;
        v4 = /* new android.graphics.drawable.GradientDrawable(v5, v6); */ android.graphics.drawable.GradientDrawable.<init>(v4, v5, v6);
        android.widget.ScrollView.setBackground(v1, v4);
        v5 = new android.widget.LinearLayout();
        v5 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v5, v0);
        android.widget.LinearLayout.setOrientation(v5, v2);
        v6 = 18;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v6);
        v7 = result;
        v9 = 24;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v9);
        v10 = result;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v6);
        v11 = result;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v9);
        v9 = result;
        android.widget.LinearLayout.setPadding(v5, v7, v10, v11, v9);
        v7 = new android.widget.LinearLayout$LayoutParams();
        v9 = -1;
        v10 = -2;
        v7 = /* new android.widget.LinearLayout$LayoutParams(v9, v10); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v9, v10);
        android.widget.LinearLayout.setLayoutParams(v5, v7);
        v7 = new android.widget.LinearLayout();
        v7 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v7, v0);
        android.widget.LinearLayout.setOrientation(v7, v2);
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v6);
        v11 = result;
        v12 = 20;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v12);
        v13 = result;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v6);
        v14 = result;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v12);
        v15 = result;
        android.widget.LinearLayout.setPadding(v7, v11, v13, v14, v15);
        v11 = new android.graphics.drawable.GradientDrawable();
        v11 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v11);
        v13 = new java.lang.StringBuilder();
        v13 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v13);
        v14 = "#1A";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v14);
        v14 = "#EF4444";
        v15 = "#";
        v12 = "";
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v14, v15, v12);
        v9 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v9);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v13);
        v9 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.graphics.drawable.GradientDrawable.setColor(v11, v9);
        v9 = 1.5f; // 0x3fc00000
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v9);
        v9 = result;
        v13 = new java.lang.StringBuilder();
        v13 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v13);
        v10 = "#80";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v10);
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v14, v15, v12);
        v10 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v10);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v13);
        v10 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v10);
        v10 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v11, v9, v10);
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v6);
        v6 = result;
        v6 = (float) v6;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v11, v6);
        android.widget.LinearLayout.setBackground(v7, v11);
        v6 = new android.widget.LinearLayout();
        v6 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v6, v0);
        android.widget.LinearLayout.setOrientation(v6, v8);
        v9 = 16;
        android.widget.LinearLayout.setGravity(v6, v9);
        v10 = new android.widget.TextView();
        v10 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v10, v0);
        v12 = "⚠";
        android.widget.TextView.setText(v10, v12);
        v12 = 22.0f; // 0x41b00000
        android.widget.TextView.setTextSize(v10, v3, v12);
        android.widget.LinearLayout.addView(v6, v10);
        v12 = new android.widget.TextView();
        v12 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v12, v0);
        v13 = "PHÁT HIỆN SỰ CỐ / CR";
        android.widget.TextView.setText(v12, v13);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v14);
        v13 = result;
        android.widget.TextView.setTextColor(v12, v13);
        v13 = 15.0f; // 0x41700000
        android.widget.TextView.setTextSize(v12, v3, v13);
        v13 = 0;
        android.widget.TextView.setTypeface(v12, v13, v2);
        android.widget.LinearLayout.addView(v6, v12);
        android.widget.LinearLayout.addView(v7, v6);
        v14 = new android.widget.TextView();
        v14 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v14, v0);
        v15 = "Ứng dụng đã bắt được ngoại lệ để hiển thị nguyên nhân chi tiết bê";
        android.widget.TextView.setText(v14, v15);
        v15 = "#94A3B8";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v15);
        v13 = result;
        android.widget.TextView.setTextColor(v14, v13);
        v13 = 12.0f; // 0x41400000
        android.widget.TextView.setTextSize(v14, v3, v13);
        v13 = 8;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v13);
        v3 = result;
        android.widget.TextView.setPadding(v14, v8, v3, v8, v8);
        v3 = 0;
        v13 = 1067030938;
        android.widget.TextView.setLineSpacing(v14, v3, v13);
        android.widget.LinearLayout.addView(v7, v14);
        android.widget.LinearLayout.addView(v5, v7);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v3, v0);
        android.widget.LinearLayout.setOrientation(v3, v2);
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v9);
        v13 = result;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v9);
        v8 = result;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v9);
        v2 = result;
        v21 = v4;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v9);
        v4 = result;
        android.widget.LinearLayout.setPadding(v3, v13, v8, v2, v4);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v4 = -2;
        v8 = -1;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v8, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v8, v4);
        v4 = 14;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v4);
        v8 = result;
        v2.topMargin = v8; // int
        android.widget.LinearLayout.setLayoutParams(v3, v2);
        v8 = new android.graphics.drawable.GradientDrawable();
        v8 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v8);
        v13 = "#0F172A";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v13 = result;
        android.graphics.drawable.GradientDrawable.setColor(v8, v13);
        v13 = 1;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v13);
        v4 = result;
        v13 = "#1E293B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v13 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v8, v4, v13);
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v9);
        v4 = result;
        v4 = (float) v4;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v8, v4);
        android.widget.LinearLayout.setBackground(v3, v8);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v4, v0);
        v13 = "NGUYÊN NHÂN GÂY L";
        android.widget.TextView.setText(v4, v13);
        v13 = "#F59E0B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v13 = result;
        android.widget.TextView.setTextColor(v4, v13);
        v13 = 11.0f; // 0x41300000
        v9 = 2;
        android.widget.TextView.setTextSize(v4, v9, v13);
        v9 = 0;
        v13 = 1;
        android.widget.TextView.setTypeface(v4, v9, v13);
        android.widget.LinearLayout.addView(v3, v4);
        v9 = new android.widget.TextView();
        v9 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v9, v0);
        v13 = v0.errorMessage; // java.lang.String
        android.widget.TextView.setText(v9, v13);
        v13 = -1;
        android.widget.TextView.setTextColor(v9, v13);
        v13 = 13.0f; // 0x41500000
        v23 = v2;
        v2 = 2;
        android.widget.TextView.setTextSize(v9, v2, v13);
        v2 = android.graphics.Typeface.MONOSPACE; // static android.graphics.Typeface
        android.widget.TextView.setTypeface(v9, v2);
        v2 = 6;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v2);
        v13 = result;
        v2 = 0;
        android.widget.TextView.setPadding(v9, v2, v13, v2, v2);
        android.widget.LinearLayout.addView(v3, v9);
        android.widget.LinearLayout.addView(v5, v3);
        v13 = new android.widget.LinearLayout();
        v13 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v13, v0);
        android.widget.LinearLayout.setOrientation(v13, v2);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v25 = v3;
        v16 = v4;
        v3 = -2;
        v4 = -1;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v4, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v4, v3);
        v3 = 14;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v3);
        v4 = result;
        v2.topMargin = v4; // int
        android.widget.LinearLayout.setLayoutParams(v13, v2);
        v3 = "Ὄb SAO CHÉP ";
        v4 = "#00F2FE";
        v26 = v2;
        v2 = 0;
        // direct: com.hihidev.dev.CrashActivity.createCyberButton -> android.widget.Button
        result = com.hihidev.dev.CrashActivity.createCyberButton(v0, v3, v4, v2);
        v3 = result;
        v27 = v6;
        v6 = "Ὃe LƯU FILE ";
        v28 = v7;
        v7 = "#10B981";
        // direct: com.hihidev.dev.CrashActivity.createCyberButton -> android.widget.Button
        result = com.hihidev.dev.CrashActivity.createCyberButton(v0, v6, v7, v2);
        v6 = result;
        v7 = new android.widget.LinearLayout$LayoutParams();
        v2 = 44;
        v29 = v8;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v2);
        v8 = result;
        v2 = 1.0f; // 0x3f800000
        v31 = v9;
        v9 = 0;
        v7 = /* new android.widget.LinearLayout$LayoutParams(v9, v8, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v9, v8, v2);
        v8 = 6;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v8);
        v2 = result;
        v7.rightMargin = v2; // int
        android.widget.Button.setLayoutParams(v3, v7);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v8 = 44;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v8);
        v8 = result;
        v30 = v7;
        v7 = 1.0f; // 0x3f800000
        v2 = /* new android.widget.LinearLayout$LayoutParams(v9, v8, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v9, v8, v7);
        v7 = 6;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v7);
        v7 = result;
        v2.leftMargin = v7; // int
        android.widget.Button.setLayoutParams(v6, v2);
        v7 = new com.hihidev.dev.CrashActivity$1();
        v7 = /* new com.hihidev.dev.CrashActivity$1(v0); */ com.hihidev.dev.CrashActivity$1.<init>(v7, v0);
        android.widget.Button.setOnClickListener(v3, v7);
        v7 = new com.hihidev.dev.CrashActivity$2();
        v7 = /* new com.hihidev.dev.CrashActivity$2(v0); */ com.hihidev.dev.CrashActivity$2.<init>(v7, v0);
        android.widget.Button.setOnClickListener(v6, v7);
        android.widget.LinearLayout.addView(v13, v3);
        android.widget.LinearLayout.addView(v13, v6);
        android.widget.LinearLayout.addView(v5, v13);
        v7 = new android.widget.LinearLayout();
        v7 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v7, v0);
        v8 = 1;
        android.widget.LinearLayout.setOrientation(v7, v8);
        v8 = 14;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v8);
        v9 = result;
        v24 = v2;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v8);
        v2 = result;
        v32 = v3;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v8);
        v3 = result;
        v33 = v6;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v8);
        v6 = result;
        android.widget.LinearLayout.setPadding(v7, v9, v2, v3, v6);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v3 = 280;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v3);
        v3 = result;
        v6 = -1;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v6, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v6, v3);
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v8);
        v3 = result;
        v2.topMargin = v3; // int
        android.widget.LinearLayout.setLayoutParams(v7, v2);
        v3 = new android.graphics.drawable.GradientDrawable();
        v3 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v3);
        v6 = "#050B14";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.graphics.drawable.GradientDrawable.setColor(v3, v6);
        v6 = 1;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v6);
        v8 = result;
        v6 = "#334155";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v3, v8, v6);
        v6 = 14;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v6);
        v6 = result;
        v6 = (float) v6;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v3, v6);
        android.widget.LinearLayout.setBackground(v7, v3);
        v6 = new android.widget.TextView();
        v6 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v6, v0);
        v8 = "CHI TIẾT LOGCAT & STACK TRAC";
        android.widget.TextView.setText(v6, v8);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v15);
        v8 = result;
        android.widget.TextView.setTextColor(v6, v8);
        v8 = 10.0f; // 0x41200000
        v9 = 2;
        android.widget.TextView.setTextSize(v6, v9, v8);
        v8 = 0;
        v9 = 1;
        android.widget.TextView.setTypeface(v6, v8, v9);
        android.widget.LinearLayout.addView(v7, v6);
        v8 = new android.widget.HorizontalScrollView();
        v8 = /* new android.widget.HorizontalScrollView(v0); */ android.widget.HorizontalScrollView.<init>(v8, v0);
        v9 = new android.widget.LinearLayout$LayoutParams();
        v15 = -1;
        v9 = /* new android.widget.LinearLayout$LayoutParams(v15, v15); */ android.widget.LinearLayout$LayoutParams.<init>(v9, v15, v15);
        android.widget.HorizontalScrollView.setLayoutParams(v8, v9);
        v9 = new android.widget.TextView();
        v9 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v9, v0);
        v15 = v0.crashReportText; // java.lang.String
        android.widget.TextView.setText(v9, v15);
        v15 = "#CBD5E1";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v15);
        v15 = result;
        android.widget.TextView.setTextColor(v9, v15);
        v15 = 10.5f; // 0x41280000
        v22 = v2;
        v2 = 2;
        android.widget.TextView.setTextSize(v9, v2, v15);
        v2 = android.graphics.Typeface.MONOSPACE; // static android.graphics.Typeface
        android.widget.TextView.setTypeface(v9, v2);
        v2 = 1;
        android.widget.TextView.setTextIsSelectable(v9, v2);
        v2 = 8;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v2);
        v2 = result;
        v15 = 0;
        android.widget.TextView.setPadding(v9, v15, v2, v15, v15);
        android.widget.HorizontalScrollView.addView(v8, v9);
        android.widget.LinearLayout.addView(v7, v8);
        android.widget.LinearLayout.addView(v5, v7);
        v2 = new android.widget.Button();
        v2 = /* new android.widget.Button(v0); */ android.widget.Button.<init>(v2, v0);
        v15 = "⚡ KHỞI ĐỘNG LẠI";
        android.widget.Button.setText(v2, v15);
        v15 = -1;
        android.widget.Button.setTextColor(v2, v15);
        v19 = v3;
        v3 = 2;
        v15 = 13.0f; // 0x41500000
        android.widget.Button.setTextSize(v2, v3, v15);
        v3 = 0;
        v15 = 1;
        android.widget.Button.setTypeface(v2, v3, v15);
        v3 = new android.graphics.drawable.GradientDrawable();
        v15 = android.graphics.drawable.GradientDrawable$Orientation.LEFT_RIGHT; // static android.graphics.drawable.GradientDrawable$Orientation
        v17 = v6;
        v6 = 3;
        v6 = new int[v6];
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        v20 = 0;
        v0[v6] = v4;
        v4 = "#3B82F6";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        v20 = 1;
        v0[v6] = v4;
        v4 = "#8B5CF6";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        v18 = 2;
        v0[v6] = v4;
        v3 = /* new android.graphics.drawable.GradientDrawable(v15, v6); */ android.graphics.drawable.GradientDrawable.<init>(v3, v15, v6);
        v4 = 16;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v4);
        v6 = result;
        v4 = (float) v6;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v3, v4);
        android.widget.Button.setBackground(v2, v3);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v6 = 48;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v6);
        v6 = result;
        v15 = -1;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v15, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v15, v6);
        v6 = 16;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v6);
        v6 = result;
        v4.topMargin = v6; // int
        v6 = 20;
        // direct: com.hihidev.dev.CrashActivity.dp -> int
        result = com.hihidev.dev.CrashActivity.dp(v0, v6);
        v6 = result;
        v4.bottomMargin = v6; // int
        android.widget.Button.setLayoutParams(v2, v4);
        v6 = new com.hihidev.dev.CrashActivity$3();
        v6 = /* new com.hihidev.dev.CrashActivity$3(v0); */ com.hihidev.dev.CrashActivity$3.<init>(v6, v0);
        android.widget.Button.setOnClickListener(v2, v6);
        android.widget.LinearLayout.addView(v5, v2);
        android.widget.ScrollView.addView(v1, v5);
        com.hihidev.dev.CrashActivity.setContentView(v0, v1);
        return;
    }

    private int dp(float p0) {
        v2 = this;
        v3 = p0;
        // virtual: com.hihidev.dev.CrashActivity.getResources -> android.content.res.Resources
        result = com.hihidev.dev.CrashActivity.getResources(v2);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        v1 = 1;
        // static: android.util.TypedValue.applyDimension -> float
        result = android.util.TypedValue.applyDimension(v1, v3, v0);
        v0 = result;
        v0 = (int) v0;
        return v0;
    }

    private int dp(int p0) {
        v3 = this;
        v4 = p0;
        v0 = (float) v4;
        // virtual: com.hihidev.dev.CrashActivity.getResources -> android.content.res.Resources
        result = com.hihidev.dev.CrashActivity.getResources(v3);
        v1 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v1);
        v1 = result;
        v2 = 1;
        // static: android.util.TypedValue.applyDimension -> float
        result = android.util.TypedValue.applyDimension(v2, v0, v1);
        v0 = result;
        v0 = (int) v0;
        return v0;
    }

    public void method_43329() {
        v0 = this;
        com.hihidev.dev.CrashActivity.finish(v0);
        return;
    }

    protected void method_43330() {
        v0 = 54;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, v2);
        return;
    }

}
