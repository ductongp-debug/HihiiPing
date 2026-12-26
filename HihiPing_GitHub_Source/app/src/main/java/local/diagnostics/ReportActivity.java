package local.diagnostics;

// Decompiled from: Llocal/diagnostics/ReportActivity;
public final class ReportActivity extends android.app.Activity {


    public void ReportActivity() {
        super();
        return;
    }

    protected void method_48231() {
        android.app.Activity.onCreate(this, v9);
        v9 = 1;
        // virtual: local.diagnostics.ReportActivity.requestWindowFeature -> boolean
        result = local.diagnostics.ReportActivity.requestWindowFeature(this, v9);
        // static: local.diagnostics.CrashReporter.read -> java.lang.String
        result = local.diagnostics.CrashReporter.read(this);
        v0 = result;
        v1 = new android.widget.LinearLayout();
        v1 = /* new android.widget.LinearLayout(this); */ android.widget.LinearLayout.<init>(v1, this);
        android.widget.LinearLayout.setOrientation(v1, v9);
        v2 = 24;
        android.widget.LinearLayout.setPadding(v1, v2, v2, v2, v2);
        v2 = -1;
        android.widget.LinearLayout.setBackgroundColor(v1, v2);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(this); */ android.widget.TextView.<init>(v3, this);
        v4 = "Báo lỗi Hihi";
        android.widget.TextView.setText(v3, v4);
        v4 = 22.0f; // 0x41b00000
        android.widget.TextView.setTextSize(v3, v4);
        v4 = -1.7014118346046923e+38f; // 0xff000000
        android.widget.TextView.setTextColor(v3, v4);
        android.widget.LinearLayout.addView(v1, v3);
        v3 = new android.widget.TextView();
        v3 = /* new android.widget.TextView(this); */ android.widget.TextView.<init>(v3, this);
        v5 = "Bản này lấy báo lỗi, chưa xác nhận sửa nguyên nhân văng. Bấm SAO CHÉP LỖI rồi dán nộ";
        android.widget.TextView.setText(v3, v5);
        v5 = 15.0f; // 0x41700000
        android.widget.TextView.setTextSize(v3, v5);
        v5 = -12303292;
        android.widget.TextView.setTextColor(v3, v5);
        v5 = 12;
        v6 = 0;
        android.widget.TextView.setPadding(v3, v6, v5, v6, v5);
        android.widget.LinearLayout.addView(v1, v3);
        v3 = new android.widget.ScrollView();
        v3 = /* new android.widget.ScrollView(this); */ android.widget.ScrollView.<init>(v3, this);
        v5 = new android.widget.TextView();
        v5 = /* new android.widget.TextView(this); */ android.widget.TextView.<init>(v5, this);
        android.widget.TextView.setText(v5, v0);
        v7 = 12.0f; // 0x41400000
        android.widget.TextView.setTextSize(v5, v7);
        android.widget.TextView.setTextColor(v5, v4);
        v4 = android.graphics.Typeface.MONOSPACE; // static android.graphics.Typeface
        android.widget.TextView.setTypeface(v5, v4);
        android.widget.TextView.setTextIsSelectable(v5, v9);
        android.widget.ScrollView.addView(v3, v5);
        v9 = new android.widget.LinearLayout$LayoutParams();
        v4 = 1.0f; // 0x3f800000
        v9 = /* new android.widget.LinearLayout$LayoutParams(v2, v6, v4); */ android.widget.LinearLayout$LayoutParams.<init>(v9, v2, v6, v4);
        android.widget.LinearLayout.addView(v1, v3, v9);
        v9 = new android.widget.Button();
        v9 = /* new android.widget.Button(this); */ android.widget.Button.<init>(v9, this);
        v3 = "SAO CHÉP L�";
        android.widget.Button.setText(v9, v3);
        v3 = new local.diagnostics.ReportActivity$1();
        v3 = /* new local.diagnostics.ReportActivity$1(this, v0); */ local.diagnostics.ReportActivity$1.<init>(v3, this, v0);
        android.widget.Button.setOnClickListener(v9, v3);
        v0 = new android.widget.LinearLayout$LayoutParams();
        v3 = -2;
        v0 = /* new android.widget.LinearLayout$LayoutParams(v2, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v2, v3);
        android.widget.LinearLayout.addView(v1, v9, v0);
        v9 = new android.widget.Button();
        v9 = /* new android.widget.Button(this); */ android.widget.Button.<init>(v9, this);
        v0 = "THỬ L";
        android.widget.Button.setText(v9, v0);
        v0 = new local.diagnostics.ReportActivity$2();
        v0 = /* new local.diagnostics.ReportActivity$2(this); */ local.diagnostics.ReportActivity$2.<init>(v0, this);
        android.widget.Button.setOnClickListener(v9, v0);
        v0 = new android.widget.LinearLayout$LayoutParams();
        v0 = /* new android.widget.LinearLayout$LayoutParams(v2, v3); */ android.widget.LinearLayout$LayoutParams.<init>(v0, v2, v3);
        android.widget.LinearLayout.addView(v1, v9, v0);
        local.diagnostics.ReportActivity.setContentView(this, v1);
        return;
    }

}
