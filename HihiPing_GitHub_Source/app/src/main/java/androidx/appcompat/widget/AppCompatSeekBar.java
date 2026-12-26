package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatSeekBar;
public class AppCompatSeekBar extends android.widget.SeekBar {


    // --- Instance Fields ---
    private final androidx.appcompat.widget.AppCompatSeekBarHelper mAppCompatSeekBarHelper;

    public void AppCompatSeekBar(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AppCompatSeekBar(v2, v0); */ androidx.appcompat.widget.AppCompatSeekBar.<init>(v1, v2, v0);
        return;
    }

    public void AppCompatSeekBar(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.seekBarStyle; // static int
        v1 = /* new androidx.appcompat.widget.AppCompatSeekBar(v2, v3, v0); */ androidx.appcompat.widget.AppCompatSeekBar.<init>(v1, v2, v3, v0);
        return;
    }

    public void AppCompatSeekBar(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new android.widget.SeekBar(v2, v3, v4); */ android.widget.SeekBar.<init>(v1, v2, v3, v4);
        v0 = new androidx.appcompat.widget.AppCompatSeekBarHelper();
        v0 = /* new androidx.appcompat.widget.AppCompatSeekBarHelper(v1); */ androidx.appcompat.widget.AppCompatSeekBarHelper.<init>(v0, v1);
        v1.mAppCompatSeekBarHelper = v0; // androidx.appcompat.widget.AppCompatSeekBarHelper
        androidx.appcompat.widget.AppCompatSeekBarHelper.loadFromAttributes(v0, v3, v4);
        return;
    }

    static {
        v1 = v5;
        android.widget.SeekBar.drawableStateChanged(v1);
        v0 = v1.mAppCompatSeekBarHelper; // androidx.appcompat.widget.AppCompatSeekBarHelper
        androidx.appcompat.widget.AppCompatSeekBarHelper.drawableStateChanged(v0);
        return;
    }

    public void AppCompatSeekBar(androidx.fragment.app.FragmentManager p0) {
        v1 = this;
        android.widget.SeekBar.jumpDrawablesToCurrentState(v1);
        v0 = v1.mAppCompatSeekBarHelper; // androidx.appcompat.widget.AppCompatSeekBarHelper
        androidx.appcompat.widget.AppCompatSeekBarHelper.jumpDrawablesToCurrentState(v0);
        return;
    }

    protected void destroyItem(android.view.ViewGroup p0, int p1, java.lang.Object p2) {
        v1 = this;
        v2 = p0;
        synchronized (v1) {
        android.widget.SeekBar.onDraw(v1, v2);
        v0 = v1.mAppCompatSeekBarHelper; // androidx.appcompat.widget.AppCompatSeekBarHelper
        androidx.appcompat.widget.AppCompatSeekBarHelper.drawTickMarks(v0, v2);
        } // end synchronized v1
        return;
        v2 = exception;
        } // end synchronized v1
        throw v2;
    }

}
