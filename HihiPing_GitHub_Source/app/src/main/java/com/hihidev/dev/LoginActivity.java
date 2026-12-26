package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/LoginActivity;
public class LoginActivity extends android.app.Activity {

    // --- Static Fields ---
    private static java.lang.String COLOR_BG_MAIN;
    private static java.lang.String COLOR_BTN_DISABLED;
    private static java.lang.String COLOR_BTN_DIS_TEXT;
    private static java.lang.String COLOR_DANGER;
    private static java.lang.String COLOR_INPUT_BG;
    private static java.lang.String COLOR_INPUT_STROKE;
    private static java.lang.String COLOR_NEON_CYAN;
    private static java.lang.String COLOR_NEON_GREEN;
    private static java.lang.String COLOR_NEON_PURPLE;
    private static java.lang.String COLOR_SURFACE_CARD;
    private static java.lang.String COLOR_TEXT_PRIMARY;
    private static java.lang.String COLOR_TEXT_SECONDARY;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private boolean appStatusAllowsLogin;
    private boolean appStatusReady;
    private android.widget.Button btnBuyKey;
    private android.widget.Button btnGetKey;
    private android.widget.ProgressBar btnLoadingProgress;
    private android.widget.Button btnLogin;
    private android.graphics.Typeface customFont;
    private android.animation.ObjectAnimator dotPulseAnim;
    private android.widget.EditText etKey;
    private com.hihidev.dev.LoginActivity$CyberCardLayout formCardView;
    private android.widget.FrameLayout getkeyProcessOverlay;
    private android.os.Handler handler;
    private android.graphics.Typeface headerFont;
    private com.hihidev.dev.LoginActivity$HexagonLogoView hexagonLogoView;
    private android.widget.FrameLayout inputContainer;
    private boolean isLoggingIn;
    private boolean isTransitioning;
    private android.widget.FrameLayout loadingOverlay;
    private android.widget.ProgressBar loadingProgress;
    private android.widget.TextView loadingText;
    private boolean loginSecurityBlocked;
    private boolean nativeGateReady;
    private com.hihidev.dev.CyberParticleView particleView;
    private android.widget.ProgressBar pbProcessHorizontal;
    private android.animation.ObjectAnimator pulseAnimator;
    private android.widget.FrameLayout rootLayout;
    private boolean showUpdateDialogActive;
    private boolean statusChecked;
    private android.view.View statusDotView;
    private android.widget.TextView tvIcon;
    private android.widget.TextView tvProcessStep;
    private android.widget.TextView tvServerStatus;
    private android.widget.TextView tvStatus;
    private android.widget.TextView tvSubtitle;
    private android.widget.TextView tvTitle;
    private com.hihidev.dev.VideoHelper$VideoPlayerController videoController;
    private android.view.View viewGetKey;
    private android.view.View viewLogin;
    private java.util.List viewsToAnimate;

    static {
        v0 = "#0B0C10";
        com.hihidev.dev.LoginActivity.COLOR_BG_MAIN = v0; // static java.lang.String
        v0 = "#221518";
        com.hihidev.dev.LoginActivity.COLOR_BTN_DISABLED = v0; // static java.lang.String
        v0 = "#5A6678";
        com.hihidev.dev.LoginActivity.COLOR_BTN_DIS_TEXT = v0; // static java.lang.String
        v0 = "#FF334B";
        com.hihidev.dev.LoginActivity.COLOR_DANGER = v0; // static java.lang.String
        v0 = "#12141D";
        com.hihidev.dev.LoginActivity.COLOR_INPUT_BG = v0; // static java.lang.String
        v0 = "#FF334B";
        com.hihidev.dev.LoginActivity.COLOR_INPUT_STROKE = v0; // static java.lang.String
        v0 = "#FF334B";
        com.hihidev.dev.LoginActivity.COLOR_NEON_CYAN = v0; // static java.lang.String
        v0 = "#00E676";
        com.hihidev.dev.LoginActivity.COLOR_NEON_GREEN = v0; // static java.lang.String
        v0 = "#FF334B";
        com.hihidev.dev.LoginActivity.COLOR_NEON_PURPLE = v0; // static java.lang.String
        v0 = "#101218";
        com.hihidev.dev.LoginActivity.COLOR_SURFACE_CARD = v0; // static java.lang.String
        v0 = "#FFFFFF";
        com.hihidev.dev.LoginActivity.COLOR_TEXT_PRIMARY = v0; // static java.lang.String
        v0 = "#8A94A6";
        com.hihidev.dev.LoginActivity.COLOR_TEXT_SECONDARY = v0; // static java.lang.String
        v0 = "RealPing_Login";
        com.hihidev.dev.LoginActivity.TAG = v0; // static java.lang.String
        return;
    }

    public void LoginActivity() {
        v2 = this;
        v2 = /* new android.app.Activity(); */ android.app.Activity.<init>(v2);
        v0 = new android.os.Handler();
        // static: android.os.Looper.getMainLooper -> android.os.Looper
        result = android.os.Looper.getMainLooper();
        v1 = result;
        v0 = /* new android.os.Handler(v1); */ android.os.Handler.<init>(v0, v1);
        v2.handler = v0; // android.os.Handler
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.viewsToAnimate = v0; // java.util.List
        v0 = 0;
        v2.isLoggingIn = v0; // boolean
        v2.isTransitioning = v0; // boolean
        v2.statusChecked = v0; // boolean
        v2.showUpdateDialogActive = v0; // boolean
        v2.nativeGateReady = v0; // boolean
        v2.appStatusReady = v0; // boolean
        v2.appStatusAllowsLogin = v0; // boolean
        v2.loginSecurityBlocked = v0; // boolean
        v0 = 0;
        v2.videoController = v0; // com.hihidev.dev.VideoHelper$VideoPlayerController
        return;
    }

    static boolean access$002(com.hihidev.dev.LoginActivity p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.statusChecked = v1; // boolean
        return v1;
    }

    static android.animation.ObjectAnimator access$1000(com.hihidev.dev.LoginActivity p0) {
        v1 = p0;
        v0 = v1.dotPulseAnim; // android.animation.ObjectAnimator
        return v0;
    }

    static android.animation.ObjectAnimator access$1002(com.hihidev.dev.LoginActivity p0, android.animation.ObjectAnimator p1) {
        v0 = p0;
        v1 = p1;
        v0.dotPulseAnim = v1; // android.animation.ObjectAnimator
        return v1;
    }

    static boolean access$102(com.hihidev.dev.LoginActivity p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.appStatusReady = v1; // boolean
        return v1;
    }

    static int access$1100(com.hihidev.dev.LoginActivity p0, int p1) {
        v1 = p0;
        v2 = p1;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v1, v2);
        v0 = result;
        return v0;
    }

    static boolean access$1202(com.hihidev.dev.LoginActivity p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.nativeGateReady = v1; // boolean
        return v1;
    }

    static boolean access$1302(com.hihidev.dev.LoginActivity p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.loginSecurityBlocked = v1; // boolean
        return v1;
    }

    static void access$1400(com.hihidev.dev.LoginActivity p0) {
        v0 = p0;
        com.hihidev.dev.LoginActivity.checkAppStatus(v0);
        return;
    }

    static android.widget.FrameLayout access$1500(com.hihidev.dev.LoginActivity p0) {
        v1 = p0;
        v0 = v1.loadingOverlay; // android.widget.FrameLayout
        return v0;
    }

    static void access$1600(com.hihidev.dev.LoginActivity p0, java.io.File p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.LoginActivity.promptInstallApk(v0, v1);
        return;
    }

    static void access$1700(com.hihidev.dev.LoginActivity p0) {
        v0 = p0;
        com.hihidev.dev.LoginActivity.attemptLogin(v0);
        return;
    }

    static void access$1800(com.hihidev.dev.LoginActivity p0) {
        v0 = p0;
        com.hihidev.dev.LoginActivity.showGetKeyViewWithAnimation(v0);
        return;
    }

    static android.widget.EditText access$1900(com.hihidev.dev.LoginActivity p0) {
        v1 = p0;
        v0 = v1.etKey; // android.widget.EditText
        return v0;
    }

    static void access$2000(com.hihidev.dev.LoginActivity p0) {
        v0 = p0;
        com.hihidev.dev.LoginActivity.showLoginViewWithAnimation(v0);
        return;
    }

    static boolean access$202(com.hihidev.dev.LoginActivity p0, boolean p1) {
        v0 = p0;
        v1 = p1;
        v0.appStatusAllowsLogin = v1; // boolean
        return v1;
    }

    static void access$2100(com.hihidev.dev.LoginActivity p0) {
        v0 = p0;
        com.hihidev.dev.LoginActivity.showGetkeyProcessingAnimation(v0);
        return;
    }

    static android.widget.TextView access$2200(com.hihidev.dev.LoginActivity p0) {
        v1 = p0;
        v0 = v1.tvProcessStep; // android.widget.TextView
        return v0;
    }

    static android.widget.ProgressBar access$2300(com.hihidev.dev.LoginActivity p0) {
        v1 = p0;
        v0 = v1.pbProcessHorizontal; // android.widget.ProgressBar
        return v0;
    }

    static android.widget.FrameLayout access$2400(com.hihidev.dev.LoginActivity p0) {
        v1 = p0;
        v0 = v1.getkeyProcessOverlay; // android.widget.FrameLayout
        return v0;
    }

    static android.view.View access$2500(com.hihidev.dev.LoginActivity p0) {
        v1 = p0;
        v0 = v1.viewLogin; // android.view.View
        return v0;
    }

    static android.view.View access$2600(com.hihidev.dev.LoginActivity p0) {
        v1 = p0;
        v0 = v1.viewGetKey; // android.view.View
        return v0;
    }

    static android.widget.Button access$2700(com.hihidev.dev.LoginActivity p0) {
        v1 = p0;
        v0 = v1.btnLogin; // android.widget.Button
        return v0;
    }

    static android.widget.TextView access$2800(com.hihidev.dev.LoginActivity p0) {
        v1 = p0;
        v0 = v1.tvStatus; // android.widget.TextView
        return v0;
    }

    static void access$2900(com.hihidev.dev.LoginActivity p0, com.hihidev.dev.LoginHelper$LoginResult p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.LoginActivity.handleLoginResult(v0, v1);
        return;
    }

    static void access$300(com.hihidev.dev.LoginActivity p0, java.lang.String p1, int p2, int p3) {
        v0 = p0;
        v1 = p1;
        v2 = p2;
        v3 = p3;
        com.hihidev.dev.LoginActivity.updateServerStatus(v0, v1, v2, v3);
        return;
    }

    static void access$3000(com.hihidev.dev.LoginActivity p0) {
        v0 = p0;
        com.hihidev.dev.LoginActivity.openMainActivity(v0);
        return;
    }

    static void access$3100(com.hihidev.dev.LoginActivity p0) {
        v0 = p0;
        com.hihidev.dev.LoginActivity.playLoginToMainTransition(v0);
        return;
    }

    static int access$3200(com.hihidev.dev.LoginActivity p0, float p1) {
        v1 = p0;
        v2 = p1;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v1, v2);
        v0 = result;
        return v0;
    }

    static void access$400(com.hihidev.dev.LoginActivity p0) {
        v0 = p0;
        com.hihidev.dev.LoginActivity.hideStartupOverlay(v0);
        return;
    }

    static void access$500(com.hihidev.dev.LoginActivity p0) {
        v0 = p0;
        com.hihidev.dev.LoginActivity.completeStartupIfReady(v0);
        return;
    }

    static android.os.Handler access$600(com.hihidev.dev.LoginActivity p0) {
        v1 = p0;
        v0 = v1.handler; // android.os.Handler
        return v0;
    }

    static void access$700(com.hihidev.dev.LoginActivity p0, com.hihidev.dev.a$c p1) {
        v0 = p0;
        v1 = p1;
        com.hihidev.dev.LoginActivity.handleStatusResult(v0, v1);
        return;
    }

    static android.widget.TextView access$800(com.hihidev.dev.LoginActivity p0) {
        v1 = p0;
        v0 = v1.tvServerStatus; // android.widget.TextView
        return v0;
    }

    static android.view.View access$900(com.hihidev.dev.LoginActivity p0) {
        v1 = p0;
        v0 = v1.statusDotView; // android.view.View
        return v0;
    }

    private void attemptLogin() {
        v0 = 431;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private boolean canCommitMainTransition() {
        v2 = this;
        v0 = 0;
        // static: com.hihidev.dev.NativeBridge.isNativeAvailable -> boolean
        result = com.hihidev.dev.NativeBridge.isNativeAvailable();
        v1 = result;
        if (v1 == null) goto L_0030;
        // static: com.hihidev.dev.NativeBridge.nb_is_poisoned -> boolean
        result = com.hihidev.dev.NativeBridge.nb_is_poisoned();
        v1 = result;
        if (v1 != null) goto L_0030;
        // static: com.hihidev.dev.security.KimQuynh.checkLogin -> boolean
        result = com.hihidev.dev.security.KimQuynh.checkLogin(v2);
        v1 = result;
        if (v1 == null) goto L_0030;
        v0 = 1;
        goto L_0032;
        return v0;
        v1 = exception;
        return v0;
    }

    private void checkAppStatus() {
        v0 = 444;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void completeStartupIfReady() {
        v2 = this;
        v0 = v2.nativeGateReady; // boolean
        if (v0 == null) goto L_0050;
        v0 = v2.appStatusReady; // boolean
        if (v0 != null) goto L_0018;
        goto L_0050;
        com.hihidev.dev.LoginActivity.hideStartupOverlay(v2);
        v0 = v2.appStatusAllowsLogin; // boolean
        if (v0 == null) goto L_003c;
        v0 = v2.nativeGateReady; // boolean
        if (v0 == null) goto L_003c;
        v0 = v2.loginSecurityBlocked; // boolean
        if (v0 != null) goto L_003c;
        v0 = 1;
        goto L_003e;
        v0 = 0;
        v1 = v2.btnLogin; // android.widget.Button
        android.widget.Button.setEnabled(v1, v0);
        com.hihidev.dev.LoginActivity.setLoginButtonEnabledVisual(v2, v0);
        return;
        return;
    }

    private android.view.View createGetKeyView() {
        v42 = this;
        v0 = v42;
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v1, v0);
        v2 = 1;
        android.widget.LinearLayout.setOrientation(v1, v2);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = -1;
        v5 = -2;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v4, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v4, v5);
        android.widget.LinearLayout.setLayoutParams(v1, v3);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v3, v0);
        v6 = 0;
        android.widget.LinearLayout.setOrientation(v3, v6);
        v7 = 16;
        android.widget.LinearLayout.setGravity(v3, v7);
        v8 = new android.widget.LinearLayout$LayoutParams();
        v8 = /* new android.widget.LinearLayout$LayoutParams(v4, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v8, v4, v5);
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v9 = result;
        v8.topMargin = v9; // int
        v9 = 24;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v9);
        v9 = result;
        v8.bottomMargin = v9; // int
        android.widget.LinearLayout.setLayoutParams(v3, v8);
        v9 = new android.widget.FrameLayout();
        v9 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v9, v0);
        v10 = new android.widget.LinearLayout$LayoutParams();
        v11 = 44;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v12 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v11 = result;
        v10 = /* new android.widget.LinearLayout$LayoutParams(v12, v11); */ android.widget.LinearLayout$LayoutParams.<init>(v10, v12, v11);
        v11 = 14;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v12 = result;
        v10.rightMargin = v12; // int
        android.widget.FrameLayout.setLayoutParams(v9, v10);
        v12 = new android.graphics.drawable.GradientDrawable();
        v12 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v12);
        v13 = "#161820";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v13 = result;
        android.graphics.drawable.GradientDrawable.setColor(v12, v13);
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v13 = result;
        v13 = (float) v13;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v12, v13);
        v13 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v13);
        v14 = result;
        v15 = "#222836";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v15);
        v15 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v12, v14, v15);
        v14 = android.os.Build$VERSION.SDK_INT; // static int
        if (v14 < v7) goto L_0114;
        android.widget.FrameLayout.setBackground(v9, v12);
        goto L_011a;
        android.widget.FrameLayout.setBackgroundDrawable(v9, v12);
        v14 = new android.widget.ImageView();
        v14 = /* new android.widget.ImageView(v0); */ android.widget.ImageView.<init>(v14, v0);
        v15 = 2131165283;
        android.widget.ImageView.setImageResource(v14, v15);
        v15 = android.widget.ImageView$ScaleType.FIT_CENTER; // static android.widget.ImageView$ScaleType
        android.widget.ImageView.setScaleType(v14, v15);
        v15 = new android.widget.FrameLayout$LayoutParams();
        v11 = 22;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v7 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v11 = result;
        v15 = /* new android.widget.FrameLayout$LayoutParams(v7, v11); */ android.widget.FrameLayout$LayoutParams.<init>(v15, v7, v11);
        v7 = v15;
        v11 = 17;
        v7.gravity = v11; // int
        android.widget.FrameLayout.addView(v9, v14, v7);
        v15 = new com.hihidev.dev.LoginActivity$21();
        v15 = /* new com.hihidev.dev.LoginActivity$21(v0); */ com.hihidev.dev.LoginActivity$21.<init>(v15, v0);
        android.widget.FrameLayout.setOnClickListener(v9, v15);
        android.widget.LinearLayout.addView(v3, v9);
        v15 = new android.widget.LinearLayout();
        v15 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v15, v0);
        android.widget.LinearLayout.setOrientation(v15, v2);
        v11 = new android.widget.LinearLayout$LayoutParams();
        v11 = /* new android.widget.LinearLayout$LayoutParams(v6, v5, v13); */ android.widget.LinearLayout$LayoutParams.<init>(v11, v6, v5, v13);
        android.widget.LinearLayout.setLayoutParams(v15, v11);
        v11 = new android.widget.TextView();
        v11 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v11, v0);
        v13 = "CHỌN LOẠI";
        android.widget.TextView.setText(v11, v13);
        android.widget.TextView.setTextColor(v11, v4);
        v13 = 2;
        v4 = 20.0f; // 0x41a00000
        android.widget.TextView.setTextSize(v11, v13, v4);
        v4 = v0.headerFont; // android.graphics.Typeface
        android.widget.TextView.setTypeface(v11, v4, v2);
        v4 = 1025758986;
        android.widget.TextView.setLetterSpacing(v11, v4);
        android.widget.LinearLayout.addView(v15, v11);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v4, v0);
        v5 = "Mỗi loại tối đa 2 l�";
        android.widget.TextView.setText(v4, v5);
        v5 = "#6E7788";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v5 = result;
        android.widget.TextView.setTextColor(v4, v5);
        v5 = 12.0f; // 0x41400000
        android.widget.TextView.setTextSize(v4, v13, v5);
        v5 = v0.customFont; // android.graphics.Typeface
        android.widget.TextView.setTypeface(v4, v5);
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v13);
        v5 = result;
        android.widget.TextView.setPadding(v4, v6, v5, v6, v6);
        android.widget.LinearLayout.addView(v15, v4);
        android.widget.LinearLayout.addView(v3, v15);
        android.widget.LinearLayout.addView(v1, v3);
        v5 = new android.widget.LinearLayout();
        v5 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v5, v0);
        android.widget.LinearLayout.setOrientation(v5, v2);
        v2 = 18;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v13 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v6 = result;
        v19 = v3;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v3 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v2 = result;
        android.widget.LinearLayout.setPadding(v5, v13, v6, v3, v2);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v3 = -1;
        v6 = -2;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v3, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v3, v6);
        v3 = 16;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v3);
        v6 = result;
        v2.bottomMargin = v6; // int
        android.widget.LinearLayout.setLayoutParams(v5, v2);
        v3 = new android.graphics.drawable.GradientDrawable();
        v3 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v3);
        v6 = "#10131A";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.graphics.drawable.GradientDrawable.setColor(v3, v6);
        v6 = 20;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v6 = result;
        v6 = (float) v6;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v3, v6);
        v6 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v13 = result;
        v6 = "#1D2330";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v3, v13, v6);
        v6 = android.os.Build$VERSION.SDK_INT; // static int
        v13 = 16;
        if (v6 < v13) goto L_030a;
        android.widget.LinearLayout.setBackground(v5, v3);
        goto L_0310;
        android.widget.LinearLayout.setBackgroundDrawable(v5, v3);
        v6 = new android.widget.LinearLayout();
        v6 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v6, v0);
        v13 = 0;
        android.widget.LinearLayout.setOrientation(v6, v13);
        v13 = 16;
        android.widget.LinearLayout.setGravity(v6, v13);
        v13 = new android.widget.LinearLayout$LayoutParams();
        v20 = v2;
        v21 = v3;
        v2 = -1;
        v3 = -2;
        v13 = /* new android.widget.LinearLayout$LayoutParams(v2, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v13, v2, v3);
        v2 = v13;
        android.widget.LinearLayout.setLayoutParams(v6, v2);
        v3 = new android.widget.FrameLayout();
        v3 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v3, v0);
        v13 = new android.widget.LinearLayout$LayoutParams();
        v22 = v2;
        v2 = 48;
        v23 = v4;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v4 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v2 = result;
        v13 = /* new android.widget.LinearLayout$LayoutParams(v4, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v13, v4, v2);
        v2 = v13;
        v4 = 14;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v13 = result;
        v2.rightMargin = v13; // int
        android.widget.FrameLayout.setLayoutParams(v3, v2);
        v4 = new android.graphics.drawable.GradientDrawable();
        v4 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v4);
        v13 = "#0A2318";
        v24 = v2;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v2 = result;
        android.graphics.drawable.GradientDrawable.setColor(v4, v2);
        v25 = v7;
        v2 = 14;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v7 = result;
        v2 = (float) v7;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v4, v2);
        v2 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v7 = result;
        v2 = "#164D31";
        v26 = v8;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v8 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v4, v7, v8);
        v7 = android.os.Build$VERSION.SDK_INT; // static int
        v8 = 16;
        if (v7 < v8) goto L_0406;
        android.widget.FrameLayout.setBackground(v3, v4);
        goto L_040c;
        android.widget.FrameLayout.setBackgroundDrawable(v3, v4);
        v7 = new android.widget.TextView();
        v7 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v7, v0);
        v8 = "��";
        android.widget.TextView.setText(v7, v8);
        v18 = v4;
        v4 = 2;
        v8 = 20.0f; // 0x41a00000
        android.widget.TextView.setTextSize(v7, v4, v8);
        v4 = new android.widget.FrameLayout$LayoutParams();
        v8 = -2;
        v4 = /* new android.widget.FrameLayout$LayoutParams(v8, v8); */ android.widget.FrameLayout$LayoutParams.<init>(v4, v8, v8);
        v8 = 17;
        v4.gravity = v8; // int
        android.widget.FrameLayout.addView(v3, v7, v4);
        android.widget.LinearLayout.addView(v6, v3);
        v8 = new android.widget.LinearLayout();
        v8 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v8, v0);
        v27 = v3;
        v3 = 1;
        android.widget.LinearLayout.setOrientation(v8, v3);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v28 = v4;
        v29 = v7;
        v30 = v9;
        v4 = 1.0f; // 0x3f800000
        v7 = -2;
        v9 = 0;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v9, v7, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v9, v7, v4);
        android.widget.LinearLayout.setLayoutParams(v8, v3);
        v4 = new android.widget.LinearLayout();
        v4 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v4, v0);
        android.widget.LinearLayout.setOrientation(v4, v9);
        v7 = 16;
        android.widget.LinearLayout.setGravity(v4, v7);
        v7 = new android.widget.TextView();
        v7 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v7, v0);
        v9 = "Key 24 Gi�";
        android.widget.TextView.setText(v7, v9);
        v9 = -1;
        android.widget.TextView.setTextColor(v7, v9);
        v9 = 17.0f; // 0x41880000
        v31 = v3;
        v3 = 2;
        android.widget.TextView.setTextSize(v7, v3, v9);
        v3 = v0.headerFont; // android.graphics.Typeface
        v9 = 1;
        android.widget.TextView.setTypeface(v7, v3, v9);
        android.widget.LinearLayout.addView(v4, v7);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v3, v0);
        v9 = "PHỔ BI";
        android.widget.TextView.setText(v3, v9);
        v9 = "#FFA726";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.widget.TextView.setTextColor(v3, v9);
        v9 = 10.0f; // 0x41200000
        v32 = v7;
        v7 = 2;
        android.widget.TextView.setTextSize(v3, v7, v9);
        v9 = v0.headerFont; // android.graphics.Typeface
        v7 = 1;
        android.widget.TextView.setTypeface(v3, v9, v7);
        v7 = 6;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v9 = result;
        v33 = v10;
        v34 = v11;
        v10 = 2;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v10);
        v11 = result;
        v35 = v12;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v12 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v10);
        v7 = result;
        android.widget.TextView.setPadding(v3, v9, v11, v12, v7);
        v7 = new android.graphics.drawable.GradientDrawable();
        v7 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v7);
        v9 = "#33230A";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.graphics.drawable.GradientDrawable.setColor(v7, v9);
        v9 = 6;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v9);
        v10 = result;
        v9 = (float) v10;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v7, v9);
        v9 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v9);
        v10 = result;
        v9 = "#5C3E10";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v7, v10, v9);
        v9 = android.os.Build$VERSION.SDK_INT; // static int
        v10 = 16;
        if (v9 < v10) goto L_05c8;
        android.widget.TextView.setBackground(v3, v7);
        goto L_05ce;
        android.widget.TextView.setBackgroundDrawable(v3, v7);
        v9 = new android.widget.LinearLayout$LayoutParams();
        v10 = -2;
        v9 = /* new android.widget.LinearLayout$LayoutParams(v10, v10); */ android.widget.LinearLayout$LayoutParams.<init>(v9, v10, v10);
        v10 = 8;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v10);
        v10 = result;
        v9.leftMargin = v10; // int
        android.widget.TextView.setLayoutParams(v3, v9);
        android.widget.LinearLayout.addView(v4, v3);
        android.widget.LinearLayout.addView(v8, v4);
        v10 = new android.widget.TextView();
        v10 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v10, v0);
        v11 = "Dùng cả ngày, bá kh";
        android.widget.TextView.setText(v10, v11);
        v11 = "#6A7384";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v11 = result;
        android.widget.TextView.setTextColor(v10, v11);
        v11 = 12.0f; // 0x41400000
        v12 = 2;
        android.widget.TextView.setTextSize(v10, v12, v11);
        v11 = v0.customFont; // android.graphics.Typeface
        android.widget.TextView.setTypeface(v10, v11);
        v11 = 3;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v11 = result;
        v12 = 0;
        android.widget.TextView.setPadding(v10, v12, v11, v12, v12);
        android.widget.LinearLayout.addView(v8, v10);
        android.widget.LinearLayout.addView(v6, v8);
        v11 = new android.widget.TextView();
        v11 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v11, v0);
        v12 = "24h";
        android.widget.TextView.setText(v11, v12);
        v12 = "#00E676";
        v37 = v3;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v12);
        v3 = result;
        android.widget.TextView.setTextColor(v11, v3);
        v3 = 15.0f; // 0x41700000
        v38 = v4;
        v4 = 2;
        android.widget.TextView.setTextSize(v11, v4, v3);
        v3 = v0.headerFont; // android.graphics.Typeface
        v4 = 1;
        android.widget.TextView.setTypeface(v11, v3, v4);
        v3 = 12;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v3);
        v4 = result;
        v39 = v7;
        v36 = v8;
        v7 = 6;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v8 = result;
        v40 = v9;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v3);
        v9 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v7 = result;
        android.widget.TextView.setPadding(v11, v4, v8, v9, v7);
        v4 = new android.graphics.drawable.GradientDrawable();
        v4 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v4);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v7 = result;
        android.graphics.drawable.GradientDrawable.setColor(v4, v7);
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v3);
        v7 = result;
        v7 = (float) v7;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v4, v7);
        v7 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v8 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v4, v8, v2);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v7 = 16;
        if (v2 < v7) goto L_0734;
        android.widget.TextView.setBackground(v11, v4);
        goto L_073a;
        android.widget.TextView.setBackgroundDrawable(v11, v4);
        android.widget.LinearLayout.addView(v6, v11);
        android.widget.LinearLayout.addView(v5, v6);
        v2 = new android.widget.LinearLayout();
        v2 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v2, v0);
        v7 = 0;
        android.widget.LinearLayout.setOrientation(v2, v7);
        v7 = 16;
        android.widget.LinearLayout.setGravity(v2, v7);
        v8 = new android.widget.LinearLayout$LayoutParams();
        v9 = -1;
        v13 = -2;
        v8 = /* new android.widget.LinearLayout$LayoutParams(v9, v13); */ android.widget.LinearLayout$LayoutParams.<init>(v8, v9, v13);
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v9 = result;
        v8.topMargin = v9; // int
        android.widget.LinearLayout.setLayoutParams(v2, v8);
        v7 = new android.widget.TextView();
        v7 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v7, v0);
        v9 = "LINK4M → GTRAFFIC → KEY HIH";
        android.widget.TextView.setText(v7, v9);
        v9 = "#485265";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.widget.TextView.setTextColor(v7, v9);
        v9 = 11.0f; // 0x41300000
        v13 = 2;
        android.widget.TextView.setTextSize(v7, v13, v9);
        v13 = v0.headerFont; // android.graphics.Typeface
        v3 = 1;
        android.widget.TextView.setTypeface(v7, v13, v3);
        v3 = 1025758986;
        android.widget.TextView.setLetterSpacing(v7, v3);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v41 = v4;
        v4 = 0;
        v9 = -2;
        v13 = 1.0f; // 0x3f800000
        v3 = /* new android.widget.LinearLayout$LayoutParams(v4, v9, v13); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v4, v9, v13);
        android.widget.LinearLayout.addView(v2, v7, v3);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v3, v0);
        v4 = "������ ���";
        android.widget.TextView.setText(v3, v4);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v12);
        v4 = result;
        android.widget.TextView.setTextColor(v3, v4);
        v4 = 11.0f; // 0x41300000
        v9 = 2;
        android.widget.TextView.setTextSize(v3, v9, v4);
        v4 = v0.headerFont; // android.graphics.Typeface
        v9 = 1;
        android.widget.TextView.setTypeface(v3, v4, v9);
        android.widget.LinearLayout.addView(v2, v3);
        android.widget.LinearLayout.addView(v5, v2);
        v4 = new com.hihidev.dev.LoginActivity$22();
        v4 = /* new com.hihidev.dev.LoginActivity$22(v0); */ com.hihidev.dev.LoginActivity$22.<init>(v4, v0);
        android.widget.LinearLayout.setOnClickListener(v5, v4);
        android.widget.LinearLayout.addView(v1, v5);
        v4 = new android.widget.LinearLayout();
        v4 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v4, v0);
        v9 = 0;
        android.widget.LinearLayout.setOrientation(v4, v9);
        v9 = 17;
        android.widget.LinearLayout.setGravity(v4, v9);
        v9 = 14;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v9);
        v12 = result;
        v16 = v2;
        v13 = 12;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v13);
        v2 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v9);
        v9 = result;
        v17 = v3;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v13);
        v3 = result;
        android.widget.LinearLayout.setPadding(v4, v12, v2, v9, v3);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v3 = -1;
        v9 = -2;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v3, v9); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v3, v9);
        android.widget.LinearLayout.setLayoutParams(v4, v2);
        v3 = new android.graphics.drawable.GradientDrawable();
        v3 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v3);
        v9 = "#0E1117";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.graphics.drawable.GradientDrawable.setColor(v3, v9);
        v9 = 12;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v9);
        v9 = result;
        v9 = (float) v9;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v3, v9);
        v9 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v9);
        v9 = result;
        v12 = "#1A1F2B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v12);
        v12 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v3, v9, v12);
        v9 = android.os.Build$VERSION.SDK_INT; // static int
        v12 = 16;
        if (v9 < v12) goto L_0918;
        android.widget.LinearLayout.setBackground(v4, v3);
        goto L_091e;
        android.widget.LinearLayout.setBackgroundDrawable(v4, v3);
        v9 = new android.widget.TextView();
        v9 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v9, v0);
        v12 = "ℹ  Reset lượt vào 00:00 (giờ VN) ";
        android.widget.TextView.setText(v9, v12);
        v12 = "#5C6678";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v12);
        v12 = result;
        android.widget.TextView.setTextColor(v9, v12);
        v12 = 12.0f; // 0x41400000
        v13 = 2;
        android.widget.TextView.setTextSize(v9, v13, v12);
        v12 = v0.customFont; // android.graphics.Typeface
        android.widget.TextView.setTypeface(v9, v12);
        android.widget.LinearLayout.addView(v4, v9);
        android.widget.LinearLayout.addView(v1, v4);
        return v1;
    }

    private void createGetkeyProcessOverlay() {
        v16 = this;
        v0 = v16;
        v1 = new android.widget.FrameLayout();
        v1 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v1, v0);
        v0.getkeyProcessOverlay = v1; // android.widget.FrameLayout
        v2 = new android.widget.FrameLayout$LayoutParams();
        v3 = -1;
        v2 = /* new android.widget.FrameLayout$LayoutParams(v3, v3); */ android.widget.FrameLayout$LayoutParams.<init>(v2, v3, v3);
        android.widget.FrameLayout.setLayoutParams(v1, v2);
        v1 = v0.getkeyProcessOverlay; // android.widget.FrameLayout
        v2 = "#E6080A10";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.widget.FrameLayout.setBackgroundColor(v1, v2);
        v1 = v0.getkeyProcessOverlay; // android.widget.FrameLayout
        v2 = 1;
        android.widget.FrameLayout.setClickable(v1, v2);
        v1 = v0.getkeyProcessOverlay; // android.widget.FrameLayout
        v4 = 8;
        android.widget.FrameLayout.setVisibility(v1, v4);
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v1, v0);
        android.widget.LinearLayout.setOrientation(v1, v2);
        android.widget.LinearLayout.setGravity(v1, v2);
        v5 = 26;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v6 = result;
        v7 = 28;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v8 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v5 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v7 = result;
        android.widget.LinearLayout.setPadding(v1, v6, v8, v5, v7);
        v5 = 340;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v5 = result;
        result = com.hihidev.dev.LoginActivity.getResources(v16); // android.content.res.Resources
        v6 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v6);
        v6 = result;
        v6 = v6.widthPixels; // int
        v6 = (float) v6;
        v7 = 1063675494;
        v6 = v6 * v7;
        v6 = (int) v6;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v5, v6);
        v5 = result;
        v6 = new android.widget.FrameLayout$LayoutParams();
        v7 = -2;
        v6 = /* new android.widget.FrameLayout$LayoutParams(v5, v7); */ android.widget.FrameLayout$LayoutParams.<init>(v6, v5, v7);
        v7 = 17;
        v6.gravity = v7; // int
        android.widget.LinearLayout.setLayoutParams(v1, v6);
        v8 = new android.graphics.drawable.GradientDrawable();
        v8 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v8);
        v9 = "#11141C";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.graphics.drawable.GradientDrawable.setColor(v8, v9);
        v9 = 20;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v9);
        v10 = result;
        v10 = (float) v10;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v8, v10);
        v10 = 1067030938;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v10);
        v10 = result;
        v11 = "#FF334B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v11 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v8, v10, v11);
        v10 = android.os.Build$VERSION.SDK_INT; // static int
        v11 = 16;
        if (v10 < v11) goto L_0158;
        android.widget.LinearLayout.setBackground(v1, v8);
        goto L_015e;
        android.widget.LinearLayout.setBackgroundDrawable(v1, v8);
        v10 = new android.widget.ProgressBar();
        v10 = /* new android.widget.ProgressBar(v0); */ android.widget.ProgressBar.<init>(v10, v0);
        v12 = new android.widget.LinearLayout$LayoutParams();
        v13 = 48;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v13);
        v14 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v13);
        v13 = result;
        v12 = /* new android.widget.LinearLayout$LayoutParams(v14, v13); */ android.widget.LinearLayout$LayoutParams.<init>(v12, v14, v13);
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v11 = result;
        v12.bottomMargin = v11; // int
        android.widget.ProgressBar.setLayoutParams(v10, v12);
        android.widget.LinearLayout.addView(v1, v10);
        v11 = new android.widget.TextView();
        v11 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v11, v0);
        v13 = "ĐANG KHỞI TẠO KE";
        android.widget.TextView.setText(v11, v13);
        android.widget.TextView.setTextColor(v11, v3);
        v13 = 16.0f; // 0x41800000
        v14 = 2;
        android.widget.TextView.setTextSize(v11, v14, v13);
        v13 = v0.headerFont; // android.graphics.Typeface
        android.widget.TextView.setTypeface(v11, v13, v2);
        android.widget.TextView.setGravity(v11, v7);
        v2 = 1025758986;
        android.widget.TextView.setLetterSpacing(v11, v2);
        android.widget.LinearLayout.addView(v1, v11);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v2, v0);
        v0.tvProcessStep = v2; // android.widget.TextView
        v13 = "Đang kết nối máy chủ Hihi Pin";
        android.widget.TextView.setText(v2, v13);
        v2 = v0.tvProcessStep; // android.widget.TextView
        v13 = "#FF6680";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v13);
        v13 = result;
        android.widget.TextView.setTextColor(v2, v13);
        v2 = v0.tvProcessStep; // android.widget.TextView
        v13 = 13.0f; // 0x41500000
        android.widget.TextView.setTextSize(v2, v14, v13);
        v2 = v0.tvProcessStep; // android.widget.TextView
        v13 = v0.customFont; // android.graphics.Typeface
        android.widget.TextView.setTypeface(v2, v13);
        v2 = v0.tvProcessStep; // android.widget.TextView
        android.widget.TextView.setGravity(v2, v7);
        v2 = v0.tvProcessStep; // android.widget.TextView
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v4 = result;
        v13 = 14;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v13);
        v15 = result;
        v7 = 0;
        android.widget.TextView.setPadding(v2, v7, v4, v7, v15);
        v2 = v0.tvProcessStep; // android.widget.TextView
        android.widget.LinearLayout.addView(v1, v2);
        v2 = new android.widget.ProgressBar();
        v4 = 0;
        v7 = 16842872;
        v2 = /* new android.widget.ProgressBar(v0, v4, v7); */ android.widget.ProgressBar.<init>(v2, v0, v4, v7);
        v0.pbProcessHorizontal = v2; // android.widget.ProgressBar
        v4 = 100;
        android.widget.ProgressBar.setMax(v2, v4);
        v2 = v0.pbProcessHorizontal; // android.widget.ProgressBar
        android.widget.ProgressBar.setProgress(v2, v9);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v4 = 6;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v4 = result;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v3, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v3, v4);
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v13);
        v3 = result;
        v2.bottomMargin = v3; // int
        v3 = v0.pbProcessHorizontal; // android.widget.ProgressBar
        android.widget.ProgressBar.setLayoutParams(v3, v2);
        v3 = v0.pbProcessHorizontal; // android.widget.ProgressBar
        android.widget.LinearLayout.addView(v1, v3);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v3, v0);
        v4 = "Vui lòng vượt link để nhận key sử dụng";
        android.widget.TextView.setText(v3, v4);
        v4 = "#5A6577";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.widget.TextView.setTextColor(v3, v4);
        v4 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v3, v14, v4);
        v4 = v0.customFont; // android.graphics.Typeface
        android.widget.TextView.setTypeface(v3, v4);
        v4 = 17;
        android.widget.TextView.setGravity(v3, v4);
        android.widget.LinearLayout.addView(v1, v3);
        v4 = v0.getkeyProcessOverlay; // android.widget.FrameLayout
        android.widget.FrameLayout.addView(v4, v1);
        v4 = v0.rootLayout; // android.widget.FrameLayout
        v7 = v0.getkeyProcessOverlay; // android.widget.FrameLayout
        android.widget.FrameLayout.addView(v4, v7);
        return;
    }

    private void createLoadingOverlay() {
        v8 = this;
        v0 = new android.widget.FrameLayout();
        v0 = /* new android.widget.FrameLayout(v8); */ android.widget.FrameLayout.<init>(v0, v8);
        v8.loadingOverlay = v0; // android.widget.FrameLayout
        v1 = new android.widget.FrameLayout$LayoutParams();
        v2 = -1;
        v1 = /* new android.widget.FrameLayout$LayoutParams(v2, v2); */ android.widget.FrameLayout$LayoutParams.<init>(v1, v2, v2);
        android.widget.FrameLayout.setLayoutParams(v0, v1);
        v0 = v8.loadingOverlay; // android.widget.FrameLayout
        v1 = "#E0080B14";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v1);
        v1 = result;
        android.widget.FrameLayout.setBackgroundColor(v0, v1);
        v0 = v8.loadingOverlay; // android.widget.FrameLayout
        v1 = 1;
        android.widget.FrameLayout.setClickable(v0, v1);
        v0 = v8.loadingOverlay; // android.widget.FrameLayout
        v2 = 8;
        android.widget.FrameLayout.setVisibility(v0, v2);
        v0 = new android.widget.LinearLayout();
        v0 = /* new android.widget.LinearLayout(v8); */ android.widget.LinearLayout.<init>(v0, v8);
        android.widget.LinearLayout.setOrientation(v0, v1);
        v1 = 17;
        android.widget.LinearLayout.setGravity(v0, v1);
        v3 = new android.widget.FrameLayout$LayoutParams();
        v4 = -2;
        v3 = /* new android.widget.FrameLayout$LayoutParams(v4, v4); */ android.widget.FrameLayout$LayoutParams.<init>(v3, v4, v4);
        v3.gravity = v1; // int
        android.widget.LinearLayout.setLayoutParams(v0, v3);
        v4 = new com.hihidev.dev.LoginActivity$CyberSpinnerView();
        v4 = /* new com.hihidev.dev.LoginActivity$CyberSpinnerView(v8, v8); */ com.hihidev.dev.LoginActivity$CyberSpinnerView.<init>(v4, v8, v8);
        v5 = new android.widget.LinearLayout$LayoutParams();
        v6 = 64;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v8, v6);
        v7 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v8, v6);
        v6 = result;
        v5 = /* new android.widget.LinearLayout$LayoutParams(v7, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v5, v7, v6);
        v6 = 20;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v8, v6);
        v6 = result;
        v5.bottomMargin = v6; // int
        android.widget.LinearLayout.addView(v0, v4, v5);
        v6 = new android.widget.ProgressBar();
        v6 = /* new android.widget.ProgressBar(v8); */ android.widget.ProgressBar.<init>(v6, v8);
        v8.loadingProgress = v6; // android.widget.ProgressBar
        android.widget.ProgressBar.setVisibility(v6, v2);
        v2 = v8.loadingProgress; // android.widget.ProgressBar
        android.widget.LinearLayout.addView(v0, v2);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v8); */ android.widget.TextView.<init>(v2, v8);
        v8.loadingText = v2; // android.widget.TextView
        v6 = "Đang xử l�";
        android.widget.TextView.setText(v2, v6);
        v2 = v8.loadingText; // android.widget.TextView
        v6 = "#8A94A6";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.widget.TextView.setTextColor(v2, v6);
        v2 = v8.loadingText; // android.widget.TextView
        v6 = 2;
        v7 = 14.0f; // 0x41600000
        android.widget.TextView.setTextSize(v2, v6, v7);
        v2 = v8.loadingText; // android.widget.TextView
        v6 = v8.customFont; // android.graphics.Typeface
        android.widget.TextView.setTypeface(v2, v6);
        v2 = v8.loadingText; // android.widget.TextView
        android.widget.TextView.setGravity(v2, v1);
        v1 = v8.loadingText; // android.widget.TextView
        android.widget.LinearLayout.addView(v0, v1);
        v1 = v8.loadingOverlay; // android.widget.FrameLayout
        android.widget.FrameLayout.addView(v1, v0);
        v1 = v8.rootLayout; // android.widget.FrameLayout
        v2 = v8.loadingOverlay; // android.widget.FrameLayout
        android.widget.FrameLayout.addView(v1, v2);
        return;
    }

    private android.view.View createLoginView() {
        v71 = this;
        v0 = v71;
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v1, v0);
        v2 = 1;
        android.widget.LinearLayout.setOrientation(v1, v2);
        android.widget.LinearLayout.setGravity(v1, v2);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v4 = -1;
        v5 = -2;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v4, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v4, v5);
        android.widget.LinearLayout.setLayoutParams(v1, v3);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v3, v0);
        v6 = 0;
        android.widget.LinearLayout.setOrientation(v3, v6);
        v7 = 16;
        android.widget.LinearLayout.setGravity(v3, v7);
        v8 = new android.widget.LinearLayout$LayoutParams();
        v8 = /* new android.widget.LinearLayout$LayoutParams(v4, v5); */ android.widget.LinearLayout$LayoutParams.<init>(v8, v4, v5);
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v9 = result;
        v8.topMargin = v9; // int
        v9 = 24;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v9);
        v9 = result;
        v8.bottomMargin = v9; // int
        android.widget.LinearLayout.setLayoutParams(v3, v8);
        v9 = new android.widget.FrameLayout();
        v9 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v9, v0);
        v10 = new android.widget.LinearLayout$LayoutParams();
        v11 = 54;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v12 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v13 = result;
        v10 = /* new android.widget.LinearLayout$LayoutParams(v12, v13); */ android.widget.LinearLayout$LayoutParams.<init>(v10, v12, v13);
        v12 = 14;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v12);
        v13 = result;
        v10.rightMargin = v13; // int
        android.widget.FrameLayout.setLayoutParams(v9, v10);
        v13 = new android.graphics.drawable.GradientDrawable();
        v13 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v13);
        v14 = "#171115";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v14);
        v14 = result;
        android.graphics.drawable.GradientDrawable.setColor(v13, v14);
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v14 = result;
        v14 = (float) v14;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v13, v14);
        v14 = 1067030938;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v14);
        v14 = result;
        v15 = "#2D141C";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v15);
        v15 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v13, v14, v15);
        v14 = android.os.Build$VERSION.SDK_INT; // static int
        if (v14 < v7) goto L_011c;
        android.widget.FrameLayout.setBackground(v9, v13);
        goto L_0122;
        android.widget.FrameLayout.setBackgroundDrawable(v9, v13);
        v14 = new android.widget.ImageView();
        v14 = /* new android.widget.ImageView(v0); */ android.widget.ImageView.<init>(v14, v0);
        v15 = 2131165287;
        android.widget.ImageView.setImageResource(v14, v15);
        v15 = android.widget.ImageView$ScaleType.FIT_CENTER; // static android.widget.ImageView$ScaleType
        android.widget.ImageView.setScaleType(v14, v15);
        v15 = new android.widget.FrameLayout$LayoutParams();
        v11 = 30;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v11 = result;
        v12 = 30;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v12);
        v12 = result;
        v15 = /* new android.widget.FrameLayout$LayoutParams(v11, v12); */ android.widget.FrameLayout$LayoutParams.<init>(v15, v11, v12);
        v11 = v15;
        v12 = 17;
        v11.gravity = v12; // int
        android.widget.FrameLayout.addView(v9, v14, v11);
        v15 = new android.view.View();
        v15 = /* new android.view.View(v0); */ android.view.View.<init>(v15, v0);
        v12 = new android.widget.FrameLayout$LayoutParams();
        v4 = 8;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v5 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v6 = result;
        v12 = /* new android.widget.FrameLayout$LayoutParams(v5, v6); */ android.widget.FrameLayout$LayoutParams.<init>(v12, v5, v6);
        v5 = v12;
        v6 = 8388661;
        v5.gravity = v6; // int
        v6 = 4;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v12 = result;
        v5.topMargin = v12; // int
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v12 = result;
        v5.rightMargin = v12; // int
        v12 = new android.graphics.drawable.GradientDrawable();
        v12 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v12);
        android.graphics.drawable.GradientDrawable.setShape(v12, v2);
        v19 = "#00E676";
        result = android.graphics.Color.parseColor(v19); // int
        v6 = result;
        android.graphics.drawable.GradientDrawable.setColor(v12, v6);
        v6 = android.os.Build$VERSION.SDK_INT; // static int
        if (v6 < v7) goto L_01f8;
        android.view.View.setBackground(v15, v12);
        goto L_01fe;
        android.view.View.setBackgroundDrawable(v15, v12);
        android.widget.FrameLayout.addView(v9, v15, v5);
        android.widget.LinearLayout.addView(v3, v9);
        v6 = new android.widget.LinearLayout();
        v6 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v6, v0);
        android.widget.LinearLayout.setOrientation(v6, v2);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v2 = 1.0f; // 0x3f800000
        v24 = v5;
        v5 = 0;
        v7 = -2;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v5, v7, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v5, v7, v2);
        android.widget.LinearLayout.setLayoutParams(v6, v4);
        v7 = new android.widget.LinearLayout();
        v7 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v7, v0);
        android.widget.LinearLayout.setOrientation(v7, v5);
        v5 = 16;
        android.widget.LinearLayout.setGravity(v7, v5);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v5, v0);
        v0.tvIcon = v5; // android.widget.TextView
        v2 = "Hihi ";
        android.widget.TextView.setText(v5, v2);
        v2 = v0.tvIcon; // android.widget.TextView
        v5 = -1;
        android.widget.TextView.setTextColor(v2, v5);
        v2 = v0.tvIcon; // android.widget.TextView
        v5 = 25.0f; // 0x41c80000
        v25 = v4;
        v4 = 2;
        android.widget.TextView.setTextSize(v2, v4, v5);
        v2 = v0.tvIcon; // android.widget.TextView
        v5 = v0.headerFont; // android.graphics.Typeface
        v4 = 1;
        android.widget.TextView.setTypeface(v2, v5, v4);
        v2 = v0.tvIcon; // android.widget.TextView
        android.widget.LinearLayout.addView(v7, v2);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v2, v0);
        v0.tvTitle = v2; // android.widget.TextView
        v4 = "Ping Vip";
        android.widget.TextView.setText(v2, v4);
        v2 = v0.tvTitle; // android.widget.TextView
        v4 = "#00E5FF";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v5 = result;
        android.widget.TextView.setTextColor(v2, v5);
        v2 = v0.tvTitle; // android.widget.TextView
        v5 = 25.0f; // 0x41c80000
        v26 = v8;
        v8 = 2;
        android.widget.TextView.setTextSize(v2, v8, v5);
        v2 = v0.tvTitle; // android.widget.TextView
        v5 = v0.headerFont; // android.graphics.Typeface
        v8 = 1;
        android.widget.TextView.setTypeface(v2, v5, v8);
        v2 = v0.tvTitle; // android.widget.TextView
        android.widget.LinearLayout.addView(v7, v2);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v2, v0);
        v5 = "V3";
        android.widget.TextView.setText(v2, v5);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v5 = result;
        android.widget.TextView.setTextColor(v2, v5);
        v5 = 11.0f; // 0x41300000
        v8 = 2;
        android.widget.TextView.setTextSize(v2, v8, v5);
        v5 = v0.headerFont; // android.graphics.Typeface
        v8 = 1;
        android.widget.TextView.setTypeface(v2, v5, v8);
        v5 = 7;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v8 = result;
        v27 = v9;
        v28 = v10;
        v9 = 2;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v9);
        v10 = result;
        v29 = v11;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v11 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v9);
        v5 = result;
        android.widget.TextView.setPadding(v2, v8, v10, v11, v5);
        v5 = new android.graphics.drawable.GradientDrawable();
        v5 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v5);
        v8 = "#122533";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        android.graphics.drawable.GradientDrawable.setColor(v5, v8);
        v8 = 6;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v8);
        v9 = result;
        v9 = (float) v9;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v5, v9);
        v9 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v9);
        v10 = result;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v9 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v5, v10, v9);
        v9 = android.os.Build$VERSION.SDK_INT; // static int
        v10 = 16;
        if (v9 < v10) goto L_03d6;
        android.widget.TextView.setBackground(v2, v5);
        goto L_03dc;
        android.widget.TextView.setBackgroundDrawable(v2, v5);
        v9 = new android.widget.LinearLayout$LayoutParams();
        v10 = -2;
        v9 = /* new android.widget.LinearLayout$LayoutParams(v10, v10); */ android.widget.LinearLayout$LayoutParams.<init>(v9, v10, v10);
        v10 = 8;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v10);
        v11 = result;
        v9.leftMargin = v11; // int
        android.widget.TextView.setLayoutParams(v2, v9);
        android.widget.LinearLayout.addView(v7, v2);
        android.widget.LinearLayout.addView(v6, v7);
        v10 = new android.widget.TextView();
        v10 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v10, v0);
        v0.tvSubtitle = v10; // android.widget.TextView
        v11 = "• Hihi Ping vip V3";
        android.widget.TextView.setText(v10, v11);
        v10 = v0.tvSubtitle; // android.widget.TextView
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.widget.TextView.setTextColor(v10, v4);
        v4 = v0.tvSubtitle; // android.widget.TextView
        v10 = 11.0f; // 0x41300000
        v11 = 2;
        android.widget.TextView.setTextSize(v4, v11, v10);
        v4 = v0.tvSubtitle; // android.widget.TextView
        v10 = v0.headerFont; // android.graphics.Typeface
        v11 = 1;
        android.widget.TextView.setTypeface(v4, v10, v11);
        v4 = v0.tvSubtitle; // android.widget.TextView
        v10 = 1034147594;
        android.widget.TextView.setLetterSpacing(v4, v10);
        v4 = v0.tvSubtitle; // android.widget.TextView
        v10 = 4;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v10);
        v11 = result;
        v10 = 0;
        android.widget.TextView.setPadding(v4, v10, v11, v10, v10);
        v4 = v0.tvSubtitle; // android.widget.TextView
        android.widget.LinearLayout.addView(v6, v4);
        android.widget.LinearLayout.addView(v3, v6);
        android.widget.LinearLayout.addView(v1, v3);
        v4 = new com.hihidev.dev.LoginActivity$CyberCardLayout();
        v4 = /* new com.hihidev.dev.LoginActivity$CyberCardLayout(v0, v0); */ com.hihidev.dev.LoginActivity$CyberCardLayout.<init>(v4, v0, v0);
        v0.formCardView = v4; // com.hihidev.dev.LoginActivity$CyberCardLayout
        v10 = 1;
        com.hihidev.dev.LoginActivity$CyberCardLayout.setOrientation(v4, v10);
        v4 = v0.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        v10 = 20;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v10);
        v11 = result;
        v8 = 22;
        v32 = v2;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v8);
        v2 = result;
        v33 = v3;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v10);
        v3 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v8);
        v10 = result;
        com.hihidev.dev.LoginActivity$CyberCardLayout.setPadding(v4, v11, v2, v3, v10);
        v2 = new android.widget.LinearLayout$LayoutParams();
        v3 = -2;
        v4 = -1;
        v2 = /* new android.widget.LinearLayout$LayoutParams(v4, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v2, v4, v3);
        v3 = 16;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v3);
        v4 = result;
        v2.bottomMargin = v4; // int
        v3 = v0.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        com.hihidev.dev.LoginActivity$CyberCardLayout.setLayoutParams(v3, v2);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v3, v0);
        v4 = 0;
        android.widget.LinearLayout.setOrientation(v3, v4);
        v4 = 16;
        android.widget.LinearLayout.setGravity(v3, v4);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v10 = -2;
        v11 = -1;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v11, v10); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v11, v10);
        v10 = 20;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v10);
        v10 = result;
        v4.bottomMargin = v10; // int
        android.widget.LinearLayout.setLayoutParams(v3, v4);
        v10 = new android.widget.LinearLayout();
        v10 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v10, v0);
        v11 = 0;
        android.widget.LinearLayout.setOrientation(v10, v11);
        v11 = 16;
        android.widget.LinearLayout.setGravity(v10, v11);
        v11 = 12;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v8 = result;
        v35 = v2;
        v36 = v4;
        v2 = 6;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v4 = result;
        v37 = v5;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v5 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v11 = result;
        android.widget.LinearLayout.setPadding(v10, v8, v4, v5, v11);
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        v4 = "#092215";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v4);
        v4 = 14;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v5 = result;
        v4 = (float) v5;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v4);
        v4 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v5 = result;
        v4 = "#12422A";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v2, v5, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 16;
        if (v4 < v5) goto L_0606;
        android.widget.LinearLayout.setBackground(v10, v2);
        goto L_060c;
        android.widget.LinearLayout.setBackgroundDrawable(v10, v2);
        v4 = new android.view.View();
        v4 = /* new android.view.View(v0); */ android.view.View.<init>(v4, v0);
        v0.statusDotView = v4; // android.view.View
        v4 = new android.widget.LinearLayout$LayoutParams();
        v5 = 7;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v8 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v11 = result;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v8, v11); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v8, v11);
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v5 = result;
        v4.rightMargin = v5; // int
        v5 = new android.graphics.drawable.GradientDrawable();
        v5 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v5);
        v8 = 1;
        android.graphics.drawable.GradientDrawable.setShape(v5, v8);
        result = android.graphics.Color.parseColor(v19); // int
        v8 = result;
        android.graphics.drawable.GradientDrawable.setColor(v5, v8);
        v8 = android.os.Build$VERSION.SDK_INT; // static int
        v11 = 16;
        if (v8 < v11) goto L_067c;
        v8 = v0.statusDotView; // android.view.View
        android.view.View.setBackground(v8, v5);
        goto L_0686;
        v8 = v0.statusDotView; // android.view.View
        android.view.View.setBackgroundDrawable(v8, v5);
        v8 = v0.statusDotView; // android.view.View
        android.widget.LinearLayout.addView(v10, v8, v4);
        v8 = new android.widget.TextView();
        v8 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v8, v0);
        v0.tvServerStatus = v8; // android.widget.TextView
        v11 = "HỆ THỐNG ON";
        android.widget.TextView.setText(v8, v11);
        v8 = v0.tvServerStatus; // android.widget.TextView
        result = android.graphics.Color.parseColor(v19); // int
        v11 = result;
        android.widget.TextView.setTextColor(v8, v11);
        v8 = v0.tvServerStatus; // android.widget.TextView
        v19 = v2;
        v2 = 2;
        v11 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v8, v2, v11);
        v2 = v0.tvServerStatus; // android.widget.TextView
        v8 = v0.headerFont; // android.graphics.Typeface
        v11 = 1;
        android.widget.TextView.setTypeface(v2, v8, v11);
        v2 = v0.tvServerStatus; // android.widget.TextView
        v8 = 1031127695;
        android.widget.TextView.setLetterSpacing(v2, v8);
        v2 = v0.tvServerStatus; // android.widget.TextView
        android.widget.LinearLayout.addView(v10, v2);
        android.widget.LinearLayout.addView(v3, v10);
        v2 = new android.view.View();
        v2 = /* new android.view.View(v0); */ android.view.View.<init>(v2, v0);
        v8 = new android.widget.LinearLayout$LayoutParams();
        v30 = v4;
        v39 = v5;
        v4 = 1;
        v5 = 0;
        v11 = 1.0f; // 0x3f800000
        v8 = /* new android.widget.LinearLayout$LayoutParams(v5, v4, v11); */ android.widget.LinearLayout$LayoutParams.<init>(v8, v5, v4, v11);
        v4 = v8;
        android.widget.LinearLayout.addView(v3, v2, v4);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v5, v0);
        v8 = "v12.0";
        android.widget.TextView.setText(v5, v8);
        v8 = "#6C757D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        android.widget.TextView.setTextColor(v5, v8);
        v8 = 11.0f; // 0x41300000
        v11 = 2;
        android.widget.TextView.setTextSize(v5, v11, v8);
        v8 = v0.headerFont; // android.graphics.Typeface
        v11 = 1;
        android.widget.TextView.setTypeface(v5, v8, v11);
        v8 = 10;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v8);
        v11 = result;
        v40 = v2;
        v2 = 5;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v2 = result;
        v41 = v4;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v8);
        v4 = result;
        v8 = 5;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v8);
        v8 = result;
        android.widget.TextView.setPadding(v5, v11, v2, v4, v8);
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        v4 = "#171A21";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v4);
        v4 = 14;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v8 = result;
        v4 = (float) v8;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v4);
        v4 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v8 = result;
        v4 = "#222733";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v2, v8, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v8 = 16;
        if (v4 < v8) goto L_080c;
        android.widget.TextView.setBackground(v5, v2);
        goto L_0812;
        android.widget.TextView.setBackgroundDrawable(v5, v2);
        android.widget.LinearLayout.addView(v3, v5);
        v4 = v0.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        com.hihidev.dev.LoginActivity$CyberCardLayout.addView(v4, v3);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v4, v0);
        v8 = "LICENSE KEY";
        android.widget.TextView.setText(v4, v8);
        v8 = "#555F70";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        android.widget.TextView.setTextColor(v4, v8);
        v8 = 11.0f; // 0x41300000
        v11 = 2;
        android.widget.TextView.setTextSize(v4, v11, v8);
        v8 = v0.headerFont; // android.graphics.Typeface
        v11 = 1;
        android.widget.TextView.setTypeface(v4, v8, v11);
        v8 = 1039516303;
        android.widget.TextView.setLetterSpacing(v4, v8);
        v8 = new android.widget.LinearLayout$LayoutParams();
        v43 = v2;
        v2 = -1;
        v11 = -2;
        v8 = /* new android.widget.LinearLayout$LayoutParams(v2, v11); */ android.widget.LinearLayout$LayoutParams.<init>(v8, v2, v11);
        v2 = v8;
        v8 = 10;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v8);
        v11 = result;
        v2.bottomMargin = v11; // int
        android.widget.TextView.setLayoutParams(v4, v2);
        v8 = v0.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        com.hihidev.dev.LoginActivity$CyberCardLayout.addView(v8, v4);
        v8 = new android.widget.FrameLayout();
        v8 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v8, v0);
        v0.inputContainer = v8; // android.widget.FrameLayout
        v8 = new android.widget.LinearLayout$LayoutParams();
        v11 = 54;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v11 = result;
        v16 = v2;
        v2 = -1;
        v8 = /* new android.widget.LinearLayout$LayoutParams(v2, v11); */ android.widget.LinearLayout$LayoutParams.<init>(v8, v2, v11);
        v2 = v8;
        v8 = 8;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v8);
        v11 = result;
        v2.bottomMargin = v11; // int
        v8 = v0.inputContainer; // android.widget.FrameLayout
        android.widget.FrameLayout.setLayoutParams(v8, v2);
        v8 = new android.graphics.drawable.GradientDrawable();
        v8 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v8);
        v11 = "#12141D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v11 = result;
        android.graphics.drawable.GradientDrawable.setColor(v8, v11);
        v44 = v2;
        v11 = 14;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v2 = result;
        v2 = (float) v2;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v8, v2);
        v2 = 1.5f; // 0x3fc00000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v2 = result;
        v11 = "#FF334B";
        v45 = v3;
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v8, v2, v3);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 16;
        if (v2 < v3) goto L_095e;
        v2 = v0.inputContainer; // android.widget.FrameLayout
        android.widget.FrameLayout.setBackground(v2, v8);
        goto L_0968;
        v2 = v0.inputContainer; // android.widget.FrameLayout
        android.widget.FrameLayout.setBackgroundDrawable(v2, v8);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v2, v0);
        v3 = "��";
        android.widget.TextView.setText(v2, v3);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v3 = result;
        android.widget.TextView.setTextColor(v2, v3);
        v3 = 16.0f; // 0x41800000
        v46 = v4;
        v4 = 2;
        android.widget.TextView.setTextSize(v2, v4, v3);
        v3 = new android.widget.FrameLayout$LayoutParams();
        v4 = -2;
        v3 = /* new android.widget.FrameLayout$LayoutParams(v4, v4); */ android.widget.FrameLayout$LayoutParams.<init>(v3, v4, v4);
        v4 = 8388627;
        v3.gravity = v4; // int
        v47 = v5;
        v4 = 16;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v5 = result;
        v3.leftMargin = v5; // int
        android.widget.TextView.setLayoutParams(v2, v3);
        v4 = v0.inputContainer; // android.widget.FrameLayout
        android.widget.FrameLayout.addView(v4, v2);
        v4 = new android.widget.EditText();
        v4 = /* new android.widget.EditText(v0); */ android.widget.EditText.<init>(v4, v0);
        v0.etKey = v4; // android.widget.EditText
        v5 = "Nhập license key.";
        android.widget.EditText.setHint(v4, v5);
        v4 = v0.etKey; // android.widget.EditText
        v5 = "#3D4758";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v5 = result;
        android.widget.EditText.setHintTextColor(v4, v5);
        v4 = v0.etKey; // android.widget.EditText
        v5 = -1;
        android.widget.EditText.setTextColor(v4, v5);
        v4 = v0.etKey; // android.widget.EditText
        v5 = v0.customFont; // android.graphics.Typeface
        android.widget.EditText.setTypeface(v4, v5);
        v4 = v0.etKey; // android.widget.EditText
        v5 = 0;
        android.widget.EditText.setBackgroundColor(v4, v5);
        v4 = v0.etKey; // android.widget.EditText
        v5 = 48;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v5 = result;
        v48 = v2;
        v2 = 95;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v2 = result;
        v49 = v3;
        v3 = 0;
        android.widget.EditText.setPadding(v4, v5, v3, v2, v3);
        v2 = v0.etKey; // android.widget.EditText
        v3 = 14.0f; // 0x41600000
        v4 = 2;
        android.widget.EditText.setTextSize(v2, v4, v3);
        v2 = v0.etKey; // android.widget.EditText
        v3 = 1;
        android.widget.EditText.setSingleLine(v2, v3);
        v2 = v0.etKey; // android.widget.EditText
        v3 = 129;
        android.widget.EditText.setInputType(v2, v3);
        v2 = new android.widget.FrameLayout$LayoutParams();
        v3 = -1;
        v2 = /* new android.widget.FrameLayout$LayoutParams(v3, v3); */ android.widget.FrameLayout$LayoutParams.<init>(v2, v3, v3);
        v3 = v0.inputContainer; // android.widget.FrameLayout
        v4 = v0.etKey; // android.widget.EditText
        android.widget.FrameLayout.addView(v3, v4, v2);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v3, v0);
        v4 = 0;
        android.widget.LinearLayout.setOrientation(v3, v4);
        v4 = 16;
        android.widget.LinearLayout.setGravity(v3, v4);
        v4 = new android.widget.FrameLayout$LayoutParams();
        v5 = -2;
        v4 = /* new android.widget.FrameLayout$LayoutParams(v5, v5); */ android.widget.FrameLayout$LayoutParams.<init>(v4, v5, v5);
        v5 = 8388629;
        v4.gravity = v5; // int
        v5 = 10;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v5 = result;
        v4.rightMargin = v5; // int
        android.widget.LinearLayout.setLayoutParams(v3, v4);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v5, v0);
        v42 = v2;
        v2 = "Dá";
        android.widget.TextView.setText(v5, v2);
        v2 = "#FF6680";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.widget.TextView.setTextColor(v5, v2);
        v50 = v4;
        v2 = 11.0f; // 0x41300000
        v4 = 2;
        android.widget.TextView.setTextSize(v5, v4, v2);
        v2 = v0.customFont; // android.graphics.Typeface
        v4 = 1;
        android.widget.TextView.setTypeface(v5, v2, v4);
        v2 = 8;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v4 = result;
        v51 = v6;
        v52 = v7;
        v6 = 4;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v7 = result;
        v53 = v8;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v8 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v2 = result;
        android.widget.TextView.setPadding(v5, v4, v7, v8, v2);
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        v4 = "#1C1520";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v4);
        v4 = 8;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v6 = result;
        v4 = (float) v6;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v4);
        v4 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v6 = result;
        v4 = "#381F2A";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v2, v6, v4);
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v6 = 16;
        if (v4 < v6) goto L_0bd0;
        android.widget.TextView.setBackground(v5, v2);
        goto L_0bd6;
        android.widget.TextView.setBackgroundDrawable(v5, v2);
        v4 = new com.hihidev.dev.LoginActivity$19();
        v4 = /* new com.hihidev.dev.LoginActivity$19(v0); */ com.hihidev.dev.LoginActivity$19.<init>(v4, v0);
        android.widget.TextView.setOnClickListener(v5, v4);
        android.widget.LinearLayout.addView(v3, v5);
        v4 = new android.widget.TextView();
        v4 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v4, v0);
        v6 = "��";
        android.widget.TextView.setText(v4, v6);
        v6 = 15.0f; // 0x41700000
        v7 = 2;
        android.widget.TextView.setTextSize(v4, v7, v6);
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v6 = result;
        android.widget.TextView.setTextColor(v4, v6);
        v6 = 8;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v7 = result;
        v6 = 4;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v8 = result;
        v20 = v2;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v2 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v6 = result;
        android.widget.TextView.setPadding(v4, v7, v8, v2, v6);
        v2 = new com.hihidev.dev.LoginActivity$20();
        v2 = /* new com.hihidev.dev.LoginActivity$20(v0, v4); */ com.hihidev.dev.LoginActivity$20.<init>(v2, v0, v4);
        android.widget.TextView.setOnClickListener(v4, v2);
        android.widget.LinearLayout.addView(v3, v4);
        v2 = v0.inputContainer; // android.widget.FrameLayout
        android.widget.FrameLayout.addView(v2, v3);
        v2 = v0.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        v6 = v0.inputContainer; // android.widget.FrameLayout
        com.hihidev.dev.LoginActivity$CyberCardLayout.addView(v2, v6);
        v2 = new android.widget.LinearLayout();
        v2 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v2, v0);
        v6 = 0;
        android.widget.LinearLayout.setOrientation(v2, v6);
        v6 = 16;
        android.widget.LinearLayout.setGravity(v2, v6);
        v6 = new android.widget.LinearLayout$LayoutParams();
        v7 = -2;
        v8 = -1;
        v6 = /* new android.widget.LinearLayout$LayoutParams(v8, v7); */ android.widget.LinearLayout$LayoutParams.<init>(v6, v8, v7);
        v7 = 22;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v7 = result;
        v6.bottomMargin = v7; // int
        android.widget.LinearLayout.setLayoutParams(v2, v6);
        v7 = new android.widget.TextView();
        v7 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v7, v0);
        v8 = "• HIHIVIP - XXXX   • License";
        android.widget.TextView.setText(v7, v8);
        v8 = "#555F70";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        android.widget.TextView.setTextColor(v7, v8);
        v34 = v3;
        v3 = 2;
        v8 = 11.0f; // 0x41300000
        android.widget.TextView.setTextSize(v7, v3, v8);
        v3 = v0.customFont; // android.graphics.Typeface
        android.widget.TextView.setTypeface(v7, v3);
        android.widget.LinearLayout.addView(v2, v7);
        v3 = v0.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        com.hihidev.dev.LoginActivity$CyberCardLayout.addView(v3, v2);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v3, v0);
        v0.tvStatus = v3; // android.widget.TextView
        v8 = "";
        android.widget.TextView.setText(v3, v8);
        v3 = v0.tvStatus; // android.widget.TextView
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v8 = result;
        android.widget.TextView.setTextColor(v3, v8);
        v3 = v0.tvStatus; // android.widget.TextView
        v8 = 12.0f; // 0x41400000
        v11 = 2;
        android.widget.TextView.setTextSize(v3, v11, v8);
        v3 = v0.tvStatus; // android.widget.TextView
        v8 = v0.customFont; // android.graphics.Typeface
        android.widget.TextView.setTypeface(v3, v8);
        v3 = v0.tvStatus; // android.widget.TextView
        v8 = 17;
        android.widget.TextView.setGravity(v3, v8);
        v3 = v0.tvStatus; // android.widget.TextView
        v8 = 8;
        android.widget.TextView.setVisibility(v3, v8);
        v3 = new android.widget.LinearLayout$LayoutParams();
        v8 = -2;
        v11 = -1;
        v3 = /* new android.widget.LinearLayout$LayoutParams(v11, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v3, v11, v8);
        v8 = 12;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v8);
        v11 = result;
        v3.bottomMargin = v11; // int
        v8 = v0.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        v11 = v0.tvStatus; // android.widget.TextView
        com.hihidev.dev.LoginActivity$CyberCardLayout.addView(v8, v11, v3);
        v8 = new android.widget.FrameLayout();
        v8 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v8, v0);
        v11 = new android.widget.LinearLayout$LayoutParams();
        v54 = v2;
        v2 = 52;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v2 = result;
        v55 = v3;
        v3 = -1;
        v11 = /* new android.widget.LinearLayout$LayoutParams(v3, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v11, v3, v2);
        v2 = v11;
        v3 = 16;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v3);
        v11 = result;
        v2.bottomMargin = v11; // int
        android.widget.FrameLayout.setLayoutParams(v8, v2);
        v3 = new android.widget.Button();
        v3 = /* new android.widget.Button(v0); */ android.widget.Button.<init>(v3, v0);
        v0.btnLogin = v3; // android.widget.Button
        v11 = "➔  ĐĂNG ";
        android.widget.Button.setText(v3, v11);
        v3 = v0.btnLogin; // android.widget.Button
        v11 = -1;
        android.widget.Button.setTextColor(v3, v11);
        v3 = v0.btnLogin; // android.widget.Button
        v11 = 15.0f; // 0x41700000
        v56 = v2;
        v2 = 2;
        android.widget.Button.setTextSize(v3, v2, v11);
        v2 = v0.btnLogin; // android.widget.Button
        v3 = v0.headerFont; // android.graphics.Typeface
        v11 = 1;
        android.widget.Button.setTypeface(v2, v3, v11);
        v2 = v0.btnLogin; // android.widget.Button
        v3 = 1031127695;
        android.widget.Button.setLetterSpacing(v2, v3);
        v2 = v0.btnLogin; // android.widget.Button
        v3 = 0;
        android.widget.Button.setAllCaps(v2, v3);
        com.hihidev.dev.LoginActivity.setLoginButtonEnabledVisual(v0, v3);
        v2 = new android.widget.FrameLayout$LayoutParams();
        v3 = -1;
        v2 = /* new android.widget.FrameLayout$LayoutParams(v3, v3); */ android.widget.FrameLayout$LayoutParams.<init>(v2, v3, v3);
        v3 = v0.btnLogin; // android.widget.Button
        android.widget.Button.setLayoutParams(v3, v2);
        v3 = v0.btnLogin; // android.widget.Button
        android.widget.FrameLayout.addView(v8, v3);
        v3 = new android.widget.ProgressBar();
        v3 = /* new android.widget.ProgressBar(v0); */ android.widget.ProgressBar.<init>(v3, v0);
        v0.btnLoadingProgress = v3; // android.widget.ProgressBar
        v11 = 8;
        android.widget.ProgressBar.setVisibility(v3, v11);
        v3 = new android.widget.FrameLayout$LayoutParams();
        v11 = 26;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v11 = result;
        v21 = v2;
        v2 = 26;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v2 = result;
        v3 = /* new android.widget.FrameLayout$LayoutParams(v11, v2); */ android.widget.FrameLayout$LayoutParams.<init>(v3, v11, v2);
        v2 = v3;
        v3 = 17;
        v2.gravity = v3; // int
        v3 = v0.btnLoadingProgress; // android.widget.ProgressBar
        android.widget.ProgressBar.setLayoutParams(v3, v2);
        v3 = v0.btnLoadingProgress; // android.widget.ProgressBar
        android.widget.FrameLayout.addView(v8, v3);
        v3 = v0.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        com.hihidev.dev.LoginActivity$CyberCardLayout.addView(v3, v8);
        v3 = new android.widget.LinearLayout();
        v3 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v3, v0);
        v11 = 0;
        android.widget.LinearLayout.setOrientation(v3, v11);
        v11 = 16;
        android.widget.LinearLayout.setGravity(v3, v11);
        v11 = new android.widget.LinearLayout$LayoutParams();
        v57 = v2;
        v58 = v4;
        v2 = -2;
        v4 = -1;
        v11 = /* new android.widget.LinearLayout$LayoutParams(v4, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v11, v4, v2);
        v2 = v11;
        v4 = 16;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v11 = result;
        v2.bottomMargin = v11; // int
        android.widget.LinearLayout.setLayoutParams(v3, v2);
        v4 = new android.view.View();
        v4 = /* new android.view.View(v0); */ android.view.View.<init>(v4, v0);
        v11 = "#1E232F";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v11);
        v11 = result;
        android.view.View.setBackgroundColor(v4, v11);
        v11 = new android.widget.LinearLayout$LayoutParams();
        v59 = v2;
        v60 = v5;
        v2 = 1;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v2);
        v5 = result;
        v61 = v6;
        v2 = 1.0f; // 0x3f800000
        v6 = 0;
        v11 = /* new android.widget.LinearLayout$LayoutParams(v6, v5, v2); */ android.widget.LinearLayout$LayoutParams.<init>(v11, v6, v5, v2);
        android.widget.LinearLayout.addView(v3, v4, v11);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v2, v0);
        v5 = "ho�";
        android.widget.TextView.setText(v2, v5);
        v5 = "#4D5668";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v5 = result;
        android.widget.TextView.setTextColor(v2, v5);
        v5 = 12.0f; // 0x41400000
        v6 = 2;
        android.widget.TextView.setTextSize(v2, v6, v5);
        v5 = v0.customFont; // android.graphics.Typeface
        android.widget.TextView.setTypeface(v2, v5);
        v5 = 12;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v6 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v11 = result;
        v5 = 0;
        android.widget.TextView.setPadding(v2, v6, v5, v11, v5);
        android.widget.LinearLayout.addView(v3, v2);
        v5 = new android.view.View();
        v5 = /* new android.view.View(v0); */ android.view.View.<init>(v5, v0);
        v6 = "#1E232F";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.view.View.setBackgroundColor(v5, v6);
        v6 = new android.widget.LinearLayout$LayoutParams();
        v62 = v2;
        v11 = 1;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v11);
        v2 = result;
        v63 = v4;
        v4 = 0;
        v11 = 1.0f; // 0x3f800000
        v6 = /* new android.widget.LinearLayout$LayoutParams(v4, v2, v11); */ android.widget.LinearLayout$LayoutParams.<init>(v6, v4, v2, v11);
        android.widget.LinearLayout.addView(v3, v5, v6);
        v2 = v0.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        com.hihidev.dev.LoginActivity$CyberCardLayout.addView(v2, v3);
        v2 = new android.widget.FrameLayout();
        v2 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v2, v0);
        v4 = new android.widget.LinearLayout$LayoutParams();
        v6 = 50;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v6 = result;
        v11 = -1;
        v4 = /* new android.widget.LinearLayout$LayoutParams(v11, v6); */ android.widget.LinearLayout$LayoutParams.<init>(v4, v11, v6);
        v6 = 12;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v6 = result;
        v4.bottomMargin = v6; // int
        android.widget.FrameLayout.setLayoutParams(v2, v4);
        v6 = new android.widget.Button();
        v6 = /* new android.widget.Button(v0); */ android.widget.Button.<init>(v6, v0);
        v0.btnGetKey = v6; // android.widget.Button
        v11 = 0;
        android.widget.Button.setBackgroundColor(v6, v11);
        v6 = v0.btnGetKey; // android.widget.Button
        v11 = new android.widget.FrameLayout$LayoutParams();
        v38 = v3;
        v3 = -1;
        v11 = /* new android.widget.FrameLayout$LayoutParams(v3, v3); */ android.widget.FrameLayout$LayoutParams.<init>(v11, v3, v3);
        android.widget.Button.setLayoutParams(v6, v11);
        v3 = new android.graphics.drawable.GradientDrawable();
        v3 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v3);
        v6 = "#16171D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.graphics.drawable.GradientDrawable.setColor(v3, v6);
        v6 = 14;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v11 = result;
        v6 = (float) v11;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v3, v6);
        v6 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v6);
        v11 = result;
        v6 = "#332B18";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v3, v11, v6);
        v6 = android.os.Build$VERSION.SDK_INT; // static int
        v11 = 16;
        if (v6 < v11) goto L_10e8;
        android.widget.FrameLayout.setBackground(v2, v3);
        goto L_10ee;
        android.widget.FrameLayout.setBackgroundDrawable(v2, v3);
        v6 = new android.widget.LinearLayout();
        v6 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v6, v0);
        v11 = 0;
        android.widget.LinearLayout.setOrientation(v6, v11);
        v11 = 17;
        android.widget.LinearLayout.setGravity(v6, v11);
        v11 = new android.widget.FrameLayout$LayoutParams();
        v64 = v3;
        v3 = -2;
        v11 = /* new android.widget.FrameLayout$LayoutParams(v3, v3); */ android.widget.FrameLayout$LayoutParams.<init>(v11, v3, v3);
        v3 = v11;
        v11 = 17;
        v3.gravity = v11; // int
        android.widget.LinearLayout.setLayoutParams(v6, v3);
        v11 = new android.widget.TextView();
        v11 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v11, v0);
        v65 = v3;
        v3 = "������  Get ";
        android.widget.TextView.setText(v11, v3);
        v3 = "#FFD54F";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.widget.TextView.setTextColor(v11, v3);
        v3 = 14.0f; // 0x41600000
        v66 = v4;
        v4 = 2;
        android.widget.TextView.setTextSize(v11, v4, v3);
        v3 = v0.headerFont; // android.graphics.Typeface
        v4 = 1;
        android.widget.TextView.setTypeface(v11, v3, v4);
        android.widget.LinearLayout.addView(v6, v11);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v3, v0);
        v4 = "FREE";
        android.widget.TextView.setText(v3, v4);
        v4 = "#FFD54F";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        android.widget.TextView.setTextColor(v3, v4);
        v4 = 10.0f; // 0x41200000
        v67 = v5;
        v5 = 2;
        android.widget.TextView.setTextSize(v3, v5, v4);
        v4 = v0.headerFont; // android.graphics.Typeface
        v5 = 1;
        android.widget.TextView.setTypeface(v3, v4, v5);
        v4 = 6;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v5 = result;
        v68 = v7;
        v69 = v8;
        v7 = 2;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v8 = result;
        v70 = v9;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v4);
        v9 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v7);
        v4 = result;
        android.widget.TextView.setPadding(v3, v5, v8, v9, v4);
        v4 = new android.graphics.drawable.GradientDrawable();
        v4 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v4);
        v5 = "#262010";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v5 = result;
        android.graphics.drawable.GradientDrawable.setColor(v4, v5);
        v5 = 6;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v7 = result;
        v5 = (float) v7;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v4, v5);
        v5 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v5);
        v7 = result;
        v5 = "#5C4616";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v5);
        v5 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v4, v7, v5);
        v5 = android.os.Build$VERSION.SDK_INT; // static int
        v7 = 16;
        if (v5 < v7) goto L_125c;
        android.widget.TextView.setBackground(v3, v4);
        goto L_1262;
        android.widget.TextView.setBackgroundDrawable(v3, v4);
        android.widget.LinearLayout.addView(v6, v3);
        android.widget.FrameLayout.addView(v2, v6);
        v5 = v0.btnGetKey; // android.widget.Button
        android.widget.FrameLayout.addView(v2, v5);
        v5 = v0.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        com.hihidev.dev.LoginActivity$CyberCardLayout.addView(v5, v2);
        v5 = new android.widget.FrameLayout();
        v5 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v5, v0);
        v7 = new android.widget.LinearLayout$LayoutParams();
        v8 = 50;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v8);
        v8 = result;
        v9 = -1;
        v7 = /* new android.widget.LinearLayout$LayoutParams(v9, v8); */ android.widget.LinearLayout$LayoutParams.<init>(v7, v9, v8);
        v8 = 6;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v8);
        v8 = result;
        v7.bottomMargin = v8; // int
        android.widget.FrameLayout.setLayoutParams(v5, v7);
        v8 = new android.widget.Button();
        v8 = /* new android.widget.Button(v0); */ android.widget.Button.<init>(v8, v0);
        v0.btnBuyKey = v8; // android.widget.Button
        v9 = 0;
        android.widget.Button.setBackgroundColor(v8, v9);
        v8 = v0.btnBuyKey; // android.widget.Button
        v9 = new android.widget.FrameLayout$LayoutParams();
        v31 = v2;
        v2 = -1;
        v9 = /* new android.widget.FrameLayout$LayoutParams(v2, v2); */ android.widget.FrameLayout$LayoutParams.<init>(v9, v2, v2);
        android.widget.Button.setLayoutParams(v8, v9);
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        v8 = "#16171D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v8);
        v8 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v8);
        v8 = 14;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v8);
        v9 = result;
        v8 = (float) v9;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v8);
        v8 = 1.0f; // 0x3f800000
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v8);
        v8 = result;
        v9 = "#332B18";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v9);
        v9 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v2, v8, v9);
        v8 = android.os.Build$VERSION.SDK_INT; // static int
        v9 = 16;
        if (v8 < v9) goto L_1350;
        android.widget.FrameLayout.setBackground(v5, v2);
        goto L_1356;
        android.widget.FrameLayout.setBackgroundDrawable(v5, v2);
        v8 = new android.widget.LinearLayout();
        v8 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v8, v0);
        v9 = 0;
        android.widget.LinearLayout.setOrientation(v8, v9);
        v9 = 17;
        android.widget.LinearLayout.setGravity(v8, v9);
        v9 = new android.widget.FrameLayout$LayoutParams();
        v17 = v2;
        v2 = -2;
        v9 = /* new android.widget.FrameLayout$LayoutParams(v2, v2); */ android.widget.FrameLayout$LayoutParams.<init>(v9, v2, v2);
        v2 = v9;
        v9 = 17;
        v2.gravity = v9; // int
        android.widget.LinearLayout.setLayoutParams(v8, v2);
        v9 = new android.widget.TextView();
        v9 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v9, v0);
        v18 = v2;
        v2 = "������  Mua key";
        android.widget.TextView.setText(v9, v2);
        v2 = "#FFD54F";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v2);
        v2 = result;
        android.widget.TextView.setTextColor(v9, v2);
        v2 = 14.0f; // 0x41600000
        v23 = v3;
        v3 = 2;
        android.widget.TextView.setTextSize(v9, v3, v2);
        v2 = v0.headerFont; // android.graphics.Typeface
        v3 = 1;
        android.widget.TextView.setTypeface(v9, v2, v3);
        android.widget.LinearLayout.addView(v8, v9);
        android.widget.FrameLayout.addView(v5, v8);
        v2 = v0.btnBuyKey; // android.widget.Button
        android.widget.FrameLayout.addView(v5, v2);
        v2 = v0.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        com.hihidev.dev.LoginActivity$CyberCardLayout.addView(v2, v5);
        v2 = v0.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        android.widget.LinearLayout.addView(v1, v2);
        v2 = new android.widget.TextView();
        v2 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v2, v0);
        v3 = "Hihi Ping Vip v12.0.0  •  Hihi Dev & Vb";
        android.widget.TextView.setText(v2, v3);
        v3 = "#3E4656";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.widget.TextView.setTextColor(v2, v3);
        v22 = v4;
        v3 = 11.0f; // 0x41300000
        v4 = 2;
        android.widget.TextView.setTextSize(v2, v4, v3);
        v3 = v0.customFont; // android.graphics.Typeface
        android.widget.TextView.setTypeface(v2, v3);
        v3 = 17;
        android.widget.TextView.setGravity(v2, v3);
        v3 = 14;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v0, v3);
        v3 = result;
        v4 = 0;
        android.widget.TextView.setPadding(v2, v4, v3, v4, v4);
        android.widget.LinearLayout.addView(v1, v2);
        return v1;
    }

    private void createModernCyberUI() {
        v11 = this;
        v0 = new android.widget.FrameLayout();
        v0 = /* new android.widget.FrameLayout(v11); */ android.widget.FrameLayout.<init>(v0, v11);
        v11.rootLayout = v0; // android.widget.FrameLayout
        v1 = new android.widget.FrameLayout$LayoutParams();
        v2 = -1;
        v1 = /* new android.widget.FrameLayout$LayoutParams(v2, v2); */ android.widget.FrameLayout$LayoutParams.<init>(v1, v2, v2);
        android.widget.FrameLayout.setLayoutParams(v0, v1);
        v0 = new android.graphics.drawable.GradientDrawable();
        v1 = android.graphics.drawable.GradientDrawable$Orientation.TOP_BOTTOM; // static android.graphics.drawable.GradientDrawable$Orientation
        v3 = 3;
        v3 = new int[v3];
        v4 = "#0B0C10";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        v5 = 0;
        v0[v3] = v4;
        v4 = "#07080B";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        v6 = 1;
        v0[v3] = v4;
        v4 = "#0A0B0E";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v4);
        v4 = result;
        v7 = 2;
        v0[v3] = v4;
        v0 = /* new android.graphics.drawable.GradientDrawable(v1, v3); */ android.graphics.drawable.GradientDrawable.<init>(v0, v1, v3);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 16;
        if (v1 < v3) goto L_008e;
        v1 = v11.rootLayout; // android.widget.FrameLayout
        android.widget.FrameLayout.setBackground(v1, v0);
        goto L_0098;
        v1 = v11.rootLayout; // android.widget.FrameLayout
        android.widget.FrameLayout.setBackgroundDrawable(v1, v0);
        v1 = new com.hihidev.dev.LoginActivity$15();
        v1 = /* new com.hihidev.dev.LoginActivity$15(v11, v11); */ com.hihidev.dev.LoginActivity$15.<init>(v1, v11, v11);
        android.view.View.setWillNotDraw(v1, v5);
        v3 = new android.widget.FrameLayout$LayoutParams();
        v4 = 260;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v11, v4);
        v4 = result;
        v3 = /* new android.widget.FrameLayout$LayoutParams(v2, v4); */ android.widget.FrameLayout$LayoutParams.<init>(v3, v2, v4);
        v4 = 48;
        v3.gravity = v4; // int
        v4 = v11.rootLayout; // android.widget.FrameLayout
        android.widget.FrameLayout.addView(v4, v1, v3);
        v4 = new android.widget.ScrollView();
        v4 = /* new android.widget.ScrollView(v11); */ android.widget.ScrollView.<init>(v4, v11);
        android.widget.ScrollView.setFillViewport(v4, v6);
        android.widget.ScrollView.setOverScrollMode(v4, v7);
        android.widget.ScrollView.setVerticalScrollBarEnabled(v4, v5);
        v5 = new android.widget.FrameLayout$LayoutParams();
        v5 = /* new android.widget.FrameLayout$LayoutParams(v2, v2); */ android.widget.FrameLayout$LayoutParams.<init>(v5, v2, v2);
        android.widget.ScrollView.setLayoutParams(v4, v5);
        v5 = new android.widget.FrameLayout();
        v5 = /* new android.widget.FrameLayout(v11); */ android.widget.FrameLayout.<init>(v5, v11);
        v7 = new android.widget.FrameLayout$LayoutParams();
        v8 = -2;
        v7 = /* new android.widget.FrameLayout$LayoutParams(v2, v8); */ android.widget.FrameLayout$LayoutParams.<init>(v7, v2, v8);
        android.widget.FrameLayout.setLayoutParams(v5, v7);
        v2 = 18;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v11, v2);
        v7 = result;
        v9 = 36;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v11, v9);
        v10 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v11, v2);
        v2 = result;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v11, v9);
        v9 = result;
        android.widget.FrameLayout.setPadding(v5, v7, v10, v2, v9);
        v2 = new android.widget.LinearLayout();
        v2 = /* new android.widget.LinearLayout(v11); */ android.widget.LinearLayout.<init>(v2, v11);
        android.widget.LinearLayout.setOrientation(v2, v6);
        android.widget.LinearLayout.setGravity(v2, v6);
        v7 = 410;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v11, v7);
        v7 = result;
        // virtual: com.hihidev.dev.LoginActivity.getResources -> android.content.res.Resources
        result = com.hihidev.dev.LoginActivity.getResources(v11);
        v9 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v9);
        v9 = result;
        v9 = v9.widthPixels; // int
        v9 = (float) v9;
        v10 = 1064682127;
        v9 = v9 * v10;
        v9 = (int) v9;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v7, v9);
        v7 = result;
        v9 = new android.widget.FrameLayout$LayoutParams();
        v9 = /* new android.widget.FrameLayout$LayoutParams(v7, v8); */ android.widget.FrameLayout$LayoutParams.<init>(v9, v7, v8);
        v8 = v9;
        v8.gravity = v6; // int
        android.widget.LinearLayout.setLayoutParams(v2, v8);
        // direct: com.hihidev.dev.LoginActivity.createLoginView -> android.view.View
        result = com.hihidev.dev.LoginActivity.createLoginView(v11);
        v6 = result;
        v11.viewLogin = v6; // android.view.View
        android.widget.LinearLayout.addView(v2, v6);
        // direct: com.hihidev.dev.LoginActivity.createGetKeyView -> android.view.View
        result = com.hihidev.dev.LoginActivity.createGetKeyView(v11);
        v6 = result;
        v11.viewGetKey = v6; // android.view.View
        v9 = 8;
        android.view.View.setVisibility(v6, v9);
        v6 = v11.viewGetKey; // android.view.View
        android.widget.LinearLayout.addView(v2, v6);
        android.widget.FrameLayout.addView(v5, v2);
        android.widget.ScrollView.addView(v4, v5);
        v6 = v11.rootLayout; // android.widget.FrameLayout
        android.widget.FrameLayout.addView(v6, v4);
        com.hihidev.dev.LoginActivity.createGetkeyProcessOverlay(v11);
        com.hihidev.dev.LoginActivity.createLoadingOverlay(v11);
        v6 = v11.rootLayout; // android.widget.FrameLayout
        com.hihidev.dev.LoginActivity.setContentView(v11, v6);
        com.hihidev.dev.LoginActivity.setupButtonInteractions(v11);
        v6 = v11.btnLogin; // android.widget.Button
        v9 = new com.hihidev.dev.LoginActivity$16();
        v9 = /* new com.hihidev.dev.LoginActivity$16(v11); */ com.hihidev.dev.LoginActivity$16.<init>(v9, v11);
        android.widget.Button.setOnClickListener(v6, v9);
        v6 = v11.btnGetKey; // android.widget.Button
        v9 = new com.hihidev.dev.LoginActivity$17();
        v9 = /* new com.hihidev.dev.LoginActivity$17(v11); */ com.hihidev.dev.LoginActivity$17.<init>(v9, v11);
        android.widget.Button.setOnClickListener(v6, v9);
        v6 = v11.btnBuyKey; // android.widget.Button
        if (v6 == null) goto L_024c;
        v9 = new com.hihidev.dev.LoginActivity$18();
        v9 = /* new com.hihidev.dev.LoginActivity$18(v11); */ com.hihidev.dev.LoginActivity$18.<init>(v9, v11);
        android.widget.Button.setOnClickListener(v6, v9);
        return;
    }

    private int dp(float p0) {
        v2 = this;
        v3 = p0;
        // virtual: com.hihidev.dev.LoginActivity.getResources -> android.content.res.Resources
        result = com.hihidev.dev.LoginActivity.getResources(v2);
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
        // virtual: com.hihidev.dev.LoginActivity.getResources -> android.content.res.Resources
        result = com.hihidev.dev.LoginActivity.getResources(v3);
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

    private int evaluateColor(float p0, int p1, int p2) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v0 = v12 >> 24;
        v0 = v0 & 255;
        v1 = v12 >> 16;
        v1 = v1 & 255;
        v2 = v12 >> 8;
        v2 = v2 & 255;
        v3 = v12 & 255;
        v4 = v13 >> 24;
        v4 = v4 & 255;
        v5 = v13 >> 16;
        v5 = v5 & 255;
        v6 = v13 >> 8;
        v6 = v6 & 255;
        v7 = v13 & 255;
        v8 = v4 - v0;
        v8 = (float) v8;
        v8 = v8 * v11;
        v8 = (int) v8;
        v8 += v0;
        v8 = v8 << 24;
        v9 = v5 - v1;
        v9 = (float) v9;
        v9 = v9 * v11;
        v9 = (int) v9;
        v9 += v1;
        v9 = v9 << 16;
        v8 |= v9;
        v9 = v6 - v2;
        v9 = (float) v9;
        v9 = v9 * v11;
        v9 = (int) v9;
        v9 += v2;
        v9 = v9 << 8;
        v8 |= v9;
        v9 = v7 - v3;
        v9 = (float) v9;
        v9 = v9 * v11;
        v9 = (int) v9;
        v9 += v3;
        v8 |= v9;
        return v8;
    }

    private void handleLoginResult(com.hihidev.dev.LoginHelper$LoginResult p0) {
        v0 = 447;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    private void handleStatusResult(com.hihidev.dev.a$c p0) {
        v0 = 479;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    private void hideStartupOverlay() {
        v3 = this;
        v0 = v3.loadingOverlay; // android.widget.FrameLayout
        if (v0 == null) goto L_0048;
        // virtual: android.widget.FrameLayout.animate -> android.view.ViewPropertyAnimator
        result = android.widget.FrameLayout.animate(v0);
        v0 = result;
        v1 = 0;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v0, v1);
        v0 = result;
        v1 = 220L;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v0, v1, v2);
        v0 = result;
        v1 = new com.hihidev.dev.LoginActivity$4();
        v1 = /* new com.hihidev.dev.LoginActivity$4(v3); */ com.hihidev.dev.LoginActivity$4.<init>(v1, v3);
        // virtual: android.view.ViewPropertyAnimator.withEndAction -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.withEndAction(v0, v1);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        goto L_0048;
        v0 = exception;
        return;
    }

    private void openMainActivity() {
        v0 = 492;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void playLoginToMainTransition() {
        v4 = this;
        v0 = v4.isTransitioning; // boolean
        if (v0 == null) goto L_000e;
        return;
        // direct: com.hihidev.dev.LoginActivity.canCommitMainTransition -> boolean
        result = com.hihidev.dev.LoginActivity.canCommitMainTransition(v4);
        v0 = result;
        v1 = 1;
        v2 = 0;
        if (v0 != null) goto L_0036;
        v0 = "Phiên đăng nhập không còn hợp lệ. Vui lòng x";
        com.hihidev.dev.LoginActivity.setStatusMessage(v4, v0, v1);
        v4.isLoggingIn = v2; // boolean
        com.hihidev.dev.LoginActivity.hideStartupOverlay(v4);
        return;
        v4.isTransitioning = v1; // boolean
        v0 = v4.btnLogin; // android.widget.Button
        if (v0 == null) goto L_0048;
        android.widget.Button.setEnabled(v0, v2);
        v0 = v4.btnGetKey; // android.widget.Button
        if (v0 == null) goto L_0056;
        android.widget.Button.setEnabled(v0, v2);
        v0 = v4.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        v1 = 0;
        if (v0 == null) goto L_00aa;
        // virtual: com.hihidev.dev.LoginActivity$CyberCardLayout.animate -> android.view.ViewPropertyAnimator
        result = com.hihidev.dev.LoginActivity$CyberCardLayout.animate(v0);
        v0 = result;
        v2 = 1064514355;
        // virtual: android.view.ViewPropertyAnimator.scaleX -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.scaleX(v0, v2);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.scaleY -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.scaleY(v0, v2);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v0, v1);
        v0 = result;
        v2 = 250L;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v0, v2, v3);
        v0 = result;
        v2 = new android.view.animation.DecelerateInterpolator();
        v2 = /* new android.view.animation.DecelerateInterpolator(); */ android.view.animation.DecelerateInterpolator.<init>(v2);
        // virtual: android.view.ViewPropertyAnimator.setInterpolator -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setInterpolator(v0, v2);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        v0 = v4.rootLayout; // android.widget.FrameLayout
        if (v0 != null) goto L_00ba;
        com.hihidev.dev.LoginActivity.openMainActivity(v4);
        return;
        // virtual: android.widget.FrameLayout.animate -> android.view.ViewPropertyAnimator
        result = android.widget.FrameLayout.animate(v0);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v0, v1);
        v0 = result;
        v1 = 300L;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v0, v1, v2);
        v0 = result;
        v1 = new android.view.animation.DecelerateInterpolator();
        v1 = /* new android.view.animation.DecelerateInterpolator(); */ android.view.animation.DecelerateInterpolator.<init>(v1);
        // virtual: android.view.ViewPropertyAnimator.setInterpolator -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setInterpolator(v0, v1);
        v0 = result;
        v1 = new com.hihidev.dev.LoginActivity$34();
        v1 = /* new com.hihidev.dev.LoginActivity$34(v4); */ com.hihidev.dev.LoginActivity$34.<init>(v1, v4);
        // virtual: android.view.ViewPropertyAnimator.withEndAction -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.withEndAction(v0, v1);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        return;
    }

    private void promptInstallApk(java.io.File p0) {
        v0 = 501;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    private void setLoginButtonEnabledVisual(boolean p0) {
        v7 = this;
        v8 = p0;
        v0 = v7.btnLogin; // android.widget.Button
        if (v0 != null) goto L_0012;
        return;
        v0 = 1.0f; // 0x3f800000
        v1 = 16;
        if (v8 == null) goto L_00a4;
        v2 = new android.graphics.drawable.GradientDrawable();
        v3 = android.graphics.drawable.GradientDrawable$Orientation.LEFT_RIGHT; // static android.graphics.drawable.GradientDrawable$Orientation
        v4 = 2;
        v4 = new int[v4];
        v5 = 0;
        v6 = "#FF2E4D";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        v0[v4] = v6;
        v5 = 1;
        v6 = "#DF1D38";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v6);
        v6 = result;
        v0[v4] = v6;
        v2 = /* new android.graphics.drawable.GradientDrawable(v3, v4); */ android.graphics.drawable.GradientDrawable.<init>(v2, v3, v4);
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v7, v1);
        v3 = result;
        v3 = (float) v3;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v3);
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        if (v3 < v1) goto L_0080;
        v1 = v7.btnLogin; // android.widget.Button
        android.widget.Button.setBackground(v1, v2);
        goto L_008a;
        v1 = v7.btnLogin; // android.widget.Button
        android.widget.Button.setBackgroundDrawable(v1, v2);
        v1 = v7.btnLogin; // android.widget.Button
        v3 = -1;
        android.widget.Button.setTextColor(v1, v3);
        v1 = v7.btnLogin; // android.widget.Button
        android.widget.Button.setAlpha(v1, v0);
        goto L_0136;
        v2 = new android.graphics.drawable.GradientDrawable();
        v2 = /* new android.graphics.drawable.GradientDrawable(); */ android.graphics.drawable.GradientDrawable.<init>(v2);
        v3 = "#221518";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setColor(v2, v3);
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v7, v1);
        v3 = result;
        v3 = (float) v3;
        android.graphics.drawable.GradientDrawable.setCornerRadius(v2, v3);
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v7, v0);
        v0 = result;
        v3 = "#381F25";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v3);
        v3 = result;
        android.graphics.drawable.GradientDrawable.setStroke(v2, v0, v3);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        if (v0 < v1) goto L_0104;
        v0 = v7.btnLogin; // android.widget.Button
        android.widget.Button.setBackground(v0, v2);
        goto L_010e;
        v0 = v7.btnLogin; // android.widget.Button
        android.widget.Button.setBackgroundDrawable(v0, v2);
        v0 = v7.btnLogin; // android.widget.Button
        v1 = "#664E54";
        // static: android.graphics.Color.parseColor -> int
        result = android.graphics.Color.parseColor(v1);
        v1 = result;
        android.widget.Button.setTextColor(v0, v1);
        v0 = v7.btnLogin; // android.widget.Button
        v1 = 1058642330;
        android.widget.Button.setAlpha(v0, v1);
        return;
    }

    private void setStatusMessage(java.lang.String p0, boolean p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = v4.tvStatus; // android.widget.TextView
        if (v0 != null) goto L_0016;
        return;
        v0 = 100L;
        v2 = 0;
        if (v5 == null) goto L_006e;
        // virtual: java.lang.String.trim -> java.lang.String
        result = java.lang.String.trim(v5);
        v3 = result;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v3);
        v3 = result;
        if (v3 != null) goto L_0038;
        goto L_006e;
        v3 = v4.tvStatus; // android.widget.TextView
        // virtual: android.widget.TextView.animate -> android.view.ViewPropertyAnimator
        result = android.widget.TextView.animate(v3);
        v3 = result;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v3, v2);
        v2 = result;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v2, v0, v1);
        v0 = result;
        v1 = new com.hihidev.dev.LoginActivity$31();
        v1 = /* new com.hihidev.dev.LoginActivity$31(v4, v5, v6); */ com.hihidev.dev.LoginActivity$31.<init>(v1, v4, v5, v6);
        // virtual: android.view.ViewPropertyAnimator.withEndAction -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.withEndAction(v0, v1);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        return;
        v3 = v4.tvStatus; // android.widget.TextView
        // virtual: android.widget.TextView.animate -> android.view.ViewPropertyAnimator
        result = android.widget.TextView.animate(v3);
        v3 = result;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v3, v2);
        v2 = result;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v2, v0, v1);
        v0 = result;
        v1 = new com.hihidev.dev.LoginActivity$30();
        v1 = /* new com.hihidev.dev.LoginActivity$30(v4); */ com.hihidev.dev.LoginActivity$30.<init>(v1, v4);
        // virtual: android.view.ViewPropertyAnimator.withEndAction -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.withEndAction(v0, v1);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        return;
    }

    private void setupButtonInteractions() {
        v2 = this;
        v0 = v2.btnLogin; // android.widget.Button
        if (v0 == null) goto L_001c;
        v1 = new com.hihidev.dev.LoginActivity$29();
        v1 = /* new com.hihidev.dev.LoginActivity$29(v2); */ com.hihidev.dev.LoginActivity$29.<init>(v1, v2);
        android.widget.Button.setOnTouchListener(v0, v1);
        return;
    }

    private void shakeAnimation(android.view.View p0) {
        v3 = this;
        v4 = p0;
        if (v4 != null) goto L_000e;
        return;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v4);
        v0 = result;
        v1 = 12;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v3, v1);
        v1 = result;
        v1 = (float) v1;
        // virtual: android.view.ViewPropertyAnimator.translationX -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationX(v0, v1);
        v0 = result;
        v1 = 40L;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v0, v1, v2);
        v0 = result;
        v1 = new com.hihidev.dev.LoginActivity$32();
        v1 = /* new com.hihidev.dev.LoginActivity$32(v3, v4); */ com.hihidev.dev.LoginActivity$32.<init>(v1, v3, v4);
        // virtual: android.view.ViewPropertyAnimator.withEndAction -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.withEndAction(v0, v1);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        return;
    }

    private void showBlockDialog(java.lang.String p0) {
        v0 = 508;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    private void showBroadcastDialog(java.lang.String p0, java.lang.String p1, java.lang.String p2) {
        if (p1 == null) goto L_0016;
        v0 = "Chào m�";
        // virtual: java.lang.String.contains -> boolean
        result = java.lang.String.contains(p1, v0);
        v0 = result;
        if (v0 == null) goto L_0016;
        return;
        v0 = 488;
        noxid.fox.sckit.VMPPBridge.i_LLL_V(v0, this, p0, p1, p2);
        return;
    }

    private void showClosedDialog(java.lang.String p0) {
        v0 = 491;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    private void showGetKeyViewWithAnimation() {
        v3 = this;
        v0 = v3.viewLogin; // android.view.View
        if (v0 == null) goto L_007a;
        v1 = v3.viewGetKey; // android.view.View
        if (v1 != null) goto L_0018;
        goto L_007a;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v0);
        v0 = result;
        v1 = 0;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v0, v1);
        v0 = result;
        v1 = 30;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v3, v1);
        v1 = result;
        v1 = -v1;
        v1 = (float) v1;
        // virtual: android.view.ViewPropertyAnimator.translationX -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationX(v0, v1);
        v0 = result;
        v1 = 160L;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v0, v1, v2);
        v0 = result;
        v1 = new android.view.animation.AccelerateInterpolator();
        v1 = /* new android.view.animation.AccelerateInterpolator(); */ android.view.animation.AccelerateInterpolator.<init>(v1);
        // virtual: android.view.ViewPropertyAnimator.setInterpolator -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setInterpolator(v0, v1);
        v0 = result;
        v1 = new com.hihidev.dev.LoginActivity$27();
        v1 = /* new com.hihidev.dev.LoginActivity$27(v3); */ com.hihidev.dev.LoginActivity$27.<init>(v1, v3);
        // virtual: android.view.ViewPropertyAnimator.withEndAction -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.withEndAction(v0, v1);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        return;
        return;
    }

    private void showGetkeyProcessingAnimation() {
        v0 = 536;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void showInAppUpdateDialog(java.lang.String p0, java.lang.String p1, int p2) {
        v0 = 486;
        noxid.fox.sckit.VMPPBridge.i_LLI_V(v0, this, p0, p1, p2);
        return;
    }

    private void showLoadingOverlay(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.loadingOverlay; // android.widget.FrameLayout
        if (v0 == null) goto L_004e;
        v0 = v2.loadingText; // android.widget.TextView
        if (v0 == null) goto L_0022;
        if (v3 == null) goto L_0022;
        android.widget.TextView.setText(v0, v3);
        v0 = v2.loadingOverlay; // android.widget.FrameLayout
        // virtual: android.widget.FrameLayout.animate -> android.view.ViewPropertyAnimator
        result = android.widget.FrameLayout.animate(v0);
        v0 = result;
        android.view.ViewPropertyAnimator.cancel(v0);
        v0 = v2.loadingOverlay; // android.widget.FrameLayout
        v1 = 1.0f; // 0x3f800000
        android.widget.FrameLayout.setAlpha(v0, v1);
        v0 = v2.loadingOverlay; // android.widget.FrameLayout
        v1 = 0;
        android.widget.FrameLayout.setVisibility(v0, v1);
        return;
    }

    private void showLoginViewWithAnimation() {
        v3 = this;
        v0 = v3.viewLogin; // android.view.View
        if (v0 == null) goto L_0078;
        v0 = v3.viewGetKey; // android.view.View
        if (v0 != null) goto L_0018;
        goto L_0078;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v0);
        v0 = result;
        v1 = 0;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v0, v1);
        v0 = result;
        v1 = 30;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v3, v1);
        v1 = result;
        v1 = (float) v1;
        // virtual: android.view.ViewPropertyAnimator.translationX -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationX(v0, v1);
        v0 = result;
        v1 = 160L;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v0, v1, v2);
        v0 = result;
        v1 = new android.view.animation.AccelerateInterpolator();
        v1 = /* new android.view.animation.AccelerateInterpolator(); */ android.view.animation.AccelerateInterpolator.<init>(v1);
        // virtual: android.view.ViewPropertyAnimator.setInterpolator -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setInterpolator(v0, v1);
        v0 = result;
        v1 = new com.hihidev.dev.LoginActivity$28();
        v1 = /* new com.hihidev.dev.LoginActivity$28(v3); */ com.hihidev.dev.LoginActivity$28.<init>(v1, v3);
        // virtual: android.view.ViewPropertyAnimator.withEndAction -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.withEndAction(v0, v1);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        return;
        return;
    }

    private void showMaintenanceUpdatingDialog(java.lang.String p0) {
        v0 = 490;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    private void showServerUnavailableDialog() {
        v0 = 566;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    private void showServerUnavailableDialog(java.lang.String p0) {
        v0 = 568;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, p0);
        return;
    }

    private void showUpdateDialog(java.lang.String p0, java.lang.String p1) {
        v0 = 571;
        noxid.fox.sckit.VMPPBridge.i_LL_V(v0, this, p0, p1);
        return;
    }

    private void startEntranceAnimation() {
        v3 = this;
        v0 = v3.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        v1 = 1.0f; // 0x3f800000
        if (v0 == null) goto L_003e;
        // virtual: com.hihidev.dev.LoginActivity$CyberCardLayout.getParent -> android.view.ViewParent
        result = com.hihidev.dev.LoginActivity$CyberCardLayout.getParent(v0);
        v0 = result;
        v0 = (v0 instanceof android.view.View) ? 1 : 0;
        if (v0 == null) goto L_003e;
        v0 = v3.formCardView; // com.hihidev.dev.LoginActivity$CyberCardLayout
        // virtual: com.hihidev.dev.LoginActivity$CyberCardLayout.getParent -> android.view.ViewParent
        result = com.hihidev.dev.LoginActivity$CyberCardLayout.getParent(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        android.view.View.setAlpha(v0, v1);
        v2 = 0;
        android.view.View.setTranslationY(v0, v2);
        v0 = v3.inputContainer; // android.widget.FrameLayout
        if (v0 == null) goto L_004c;
        android.widget.FrameLayout.setAlpha(v0, v1);
        v0 = v3.btnLogin; // android.widget.Button
        if (v0 == null) goto L_005a;
        android.widget.Button.setAlpha(v0, v1);
        v0 = v3.btnGetKey; // android.widget.Button
        if (v0 == null) goto L_0068;
        android.widget.Button.setAlpha(v0, v1);
        return;
    }

    private void startTypewriterHint() {
        v2 = this;
        v0 = v2.etKey; // android.widget.EditText
        if (v0 == null) goto L_0018;
        v1 = "Nhập key từ se";
        android.widget.EditText.setHint(v0, v1);
        return;
    }

    private void updateLoadingProgress(int p0, java.lang.String p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.loadingOverlay; // android.widget.FrameLayout
        if (v0 == null) goto L_0032;
        // virtual: android.widget.FrameLayout.getVisibility -> int
        result = android.widget.FrameLayout.getVisibility(v0);
        v0 = result;
        if (v0 != null) goto L_0032;
        v0 = v1.loadingText; // android.widget.TextView
        if (v0 == null) goto L_0032;
        if (v3 == null) goto L_0032;
        android.widget.TextView.setText(v0, v3);
        return;
    }

    private void updateServerStatus(java.lang.String p0, int p1, int p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = v3.tvServerStatus; // android.widget.TextView
        if (v0 != null) goto L_001a;
        return;
        // virtual: android.widget.TextView.animate -> android.view.ViewPropertyAnimator
        result = android.widget.TextView.animate(v0);
        v0 = result;
        v1 = 0;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v0, v1);
        v0 = result;
        v1 = 6;
        // direct: com.hihidev.dev.LoginActivity.dp -> int
        result = com.hihidev.dev.LoginActivity.dp(v3, v1);
        v1 = result;
        v1 = -v1;
        v1 = (float) v1;
        // virtual: android.view.ViewPropertyAnimator.translationY -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationY(v0, v1);
        v0 = result;
        v1 = 70L;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v0, v1, v2);
        v0 = result;
        v1 = new com.hihidev.dev.LoginActivity$2();
        v1 = /* new com.hihidev.dev.LoginActivity$2(v3, v4, v5, v6); */ com.hihidev.dev.LoginActivity$2.<init>(v1, v3, v4, v5, v6);
        // virtual: android.view.ViewPropertyAnimator.withEndAction -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.withEndAction(v0, v1);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        goto L_006c;
        v0 = exception;
        return;
    }

    private void verifyNativeGateInBackground() {
        v3 = this;
        v0 = new java.lang.Thread();
        v1 = new com.hihidev.dev.LoginActivity$3();
        v1 = /* new com.hihidev.dev.LoginActivity$3(v3); */ com.hihidev.dev.LoginActivity$3.<init>(v1, v3);
        v2 = "realping-native-gate";
        v0 = /* new java.lang.Thread(v1, v2); */ java.lang.Thread.<init>(v0, v1, v2);
        java.lang.Thread.start(v0);
        return;
    }

    public void method_44541() {
        v0 = 572;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        return;
    }

    protected void method_44542() {
        android.app.Activity.onCreate(this, v3);
        v0 = new android.content.Intent();
        v1 = com.hihidev.dev.MainActivity.class;
        v0 = /* new android.content.Intent(this, v1); */ android.content.Intent.<init>(v0, this, v1);
        android.app.Activity.startActivity(this, v0);
        android.app.Activity.finish(this);
        return;
    }

    protected void method_44543() {
        v2 = this;
        android.app.Activity.onDestroy(v2);
        v0 = v2.particleView; // com.hihidev.dev.CyberParticleView
        if (v0 == null) goto L_0018;
        com.hihidev.dev.CyberParticleView.pause(v0);
        v0 = v2.videoController; // com.hihidev.dev.VideoHelper$VideoPlayerController
        if (v0 == null) goto L_0026;
        com.hihidev.dev.VideoHelper$VideoPlayerController.release(v0);
        v0 = v2.handler; // android.os.Handler
        if (v0 == null) goto L_0036;
        v1 = 0;
        android.os.Handler.removeCallbacksAndMessages(v0, v1);
        v0 = v2.dotPulseAnim; // android.animation.ObjectAnimator
        if (v0 == null) goto L_0044;
        android.animation.ObjectAnimator.cancel(v0);
        v0 = v2.pulseAnimator; // android.animation.ObjectAnimator
        if (v0 == null) goto L_0052;
        android.animation.ObjectAnimator.cancel(v0);
        return;
    }

    protected void method_44544() {
        v1 = this;
        android.app.Activity.onPause(v1);
        v0 = v1.particleView; // com.hihidev.dev.CyberParticleView
        if (v0 == null) goto L_0018;
        com.hihidev.dev.CyberParticleView.pause(v0);
        v0 = v1.videoController; // com.hihidev.dev.VideoHelper$VideoPlayerController
        if (v0 == null) goto L_0026;
        com.hihidev.dev.VideoHelper$VideoPlayerController.onPause(v0);
        return;
    }

    protected void method_44545() {
        v1 = this;
        android.app.Activity.onResume(v1);
        v0 = v1.particleView; // com.hihidev.dev.CyberParticleView
        if (v0 == null) goto L_0018;
        com.hihidev.dev.CyberParticleView.resume(v0);
        v0 = v1.videoController; // com.hihidev.dev.VideoHelper$VideoPlayerController
        if (v0 == null) goto L_0026;
        com.hihidev.dev.VideoHelper$VideoPlayerController.onResume(v0);
        return;
    }

}
