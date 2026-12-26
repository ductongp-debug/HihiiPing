package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/ListFragment;
public class ListFragment extends androidx.fragment.app.Fragment {

    // --- Static Fields ---
    static final int INTERNAL_EMPTY_ID;
    static final int INTERNAL_LIST_CONTAINER_ID;
    static final int INTERNAL_PROGRESS_CONTAINER_ID;

    // --- Instance Fields ---
     android.widget.ListAdapter mAdapter;
     java.lang.CharSequence mEmptyText;
     android.view.View mEmptyView;
    private final android.os.Handler mHandler;
     android.widget.ListView mList;
     android.view.View mListContainer;
     boolean mListShown;
    private final android.widget.AdapterView$OnItemClickListener mOnClickListener;
     android.view.View mProgressContainer;
    private final java.lang.Runnable mRequestFocus;
     android.widget.TextView mStandardEmptyView;

    public void ListFragment() {
        v1 = this;
        v1 = /* new androidx.fragment.app.Fragment(); */ androidx.fragment.app.Fragment.<init>(v1);
        v0 = new android.os.Handler();
        v0 = /* new android.os.Handler(); */ android.os.Handler.<init>(v0);
        v1.mHandler = v0; // android.os.Handler
        v0 = new androidx.fragment.app.ListFragment$1();
        v0 = /* new androidx.fragment.app.ListFragment$1(v1); */ androidx.fragment.app.ListFragment$1.<init>(v0, v1);
        v1.mRequestFocus = v0; // java.lang.Runnable
        v0 = new androidx.fragment.app.ListFragment$2();
        v0 = /* new androidx.fragment.app.ListFragment$2(v1); */ androidx.fragment.app.ListFragment$2.<init>(v0, v1);
        v1.mOnClickListener = v0; // android.widget.AdapterView$OnItemClickListener
        return;
    }

    private void ensureList() {
        v4 = this;
        v0 = v4.mList; // android.widget.ListView
        if (v0 == null) goto L_000e;
        return;
        // virtual: androidx.fragment.app.ListFragment.getView -> android.view.View
        result = androidx.fragment.app.ListFragment.getView(v4);
        v0 = result;
        if (v0 == null) goto L_0150;
        v1 = (v0 instanceof android.widget.ListView) ? 1 : 0;
        if (v1 == null) goto L_002e;
        v1 = v0;
        v1 = (android.widget.ListView) v0;
        v4.mList = v1; // android.widget.ListView
        goto L_0102;
        v1 = 16711681;
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v0, v1);
        v1 = result;
        v1 = (android.widget.TextView) v0;
        v4.mStandardEmptyView = v1; // android.widget.TextView
        if (v1 != null) goto L_005c;
        v1 = 16908292;
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v0, v1);
        v1 = result;
        v4.mEmptyView = v1; // android.view.View
        goto L_0066;
        v2 = 8;
        android.widget.TextView.setVisibility(v1, v2);
        v1 = 16711682;
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v0, v1);
        v1 = result;
        v4.mProgressContainer = v1; // android.view.View
        v1 = 16711683;
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v0, v1);
        v1 = result;
        v4.mListContainer = v1; // android.view.View
        v1 = 16908298;
        // virtual: android.view.View.findViewById -> android.view.View
        result = android.view.View.findViewById(v0, v1);
        v1 = result;
        v2 = (v1 instanceof android.widget.ListView) ? 1 : 0;
        if (v2 != null) goto L_00c8;
        if (v1 != null) goto L_00b6;
        v2 = new java.lang.RuntimeException();
        v3 = "Your content must have a ListView whose id attribute is 'android.R.id.list'";
        v2 = /* new java.lang.RuntimeException(v3); */ java.lang.RuntimeException.<init>(v2, v3);
        throw v2;
        v2 = new java.lang.RuntimeException();
        v3 = "Content has view with id attribute 'android.R.id.list' that is not a ListView class";
        v2 = /* new java.lang.RuntimeException(v3); */ java.lang.RuntimeException.<init>(v2, v3);
        throw v2;
        v2 = v1;
        v2 = (android.widget.ListView) v0;
        v4.mList = v2; // android.widget.ListView
        v3 = v4.mEmptyView; // android.view.View
        if (v3 == null) goto L_00e2;
        android.widget.ListView.setEmptyView(v2, v3);
        goto L_0102;
        v2 = v4.mEmptyText; // java.lang.CharSequence
        if (v2 == null) goto L_0102;
        v3 = v4.mStandardEmptyView; // android.widget.TextView
        android.widget.TextView.setText(v3, v2);
        v2 = v4.mList; // android.widget.ListView
        v3 = v4.mStandardEmptyView; // android.widget.TextView
        android.widget.ListView.setEmptyView(v2, v3);
        v1 = 1;
        v4.mListShown = v1; // boolean
        v1 = v4.mList; // android.widget.ListView
        v2 = v4.mOnClickListener; // android.widget.AdapterView$OnItemClickListener
        android.widget.ListView.setOnItemClickListener(v1, v2);
        v1 = v4.mAdapter; // android.widget.ListAdapter
        if (v1 == null) goto L_0130;
        v1 = v4.mAdapter; // android.widget.ListAdapter
        v2 = 0;
        v4.mAdapter = v2; // android.widget.ListAdapter
        androidx.fragment.app.ListFragment.setListAdapter(v4, v1);
        goto L_0140;
        v1 = v4.mProgressContainer; // android.view.View
        if (v1 == null) goto L_0140;
        v1 = 0;
        androidx.fragment.app.ListFragment.setListShown(v4, v1, v1);
        v1 = v4.mHandler; // android.os.Handler
        v2 = v4.mRequestFocus; // java.lang.Runnable
        // virtual: android.os.Handler.post -> boolean
        result = android.os.Handler.post(v1, v2);
        return;
        v1 = new java.lang.IllegalStateException();
        v2 = "Content view not yet created";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    private void setListShown(boolean p0, boolean p1) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        androidx.fragment.app.ListFragment.ensureList(v6);
        v0 = v6.mProgressContainer; // android.view.View
        if (v0 == null) goto L_00f8;
        v1 = v6.mListShown; // boolean
        if (v1 != v7) goto L_0024;
        return;
        v6.mListShown = v7; // boolean
        v1 = 8;
        v2 = 0;
        v3 = 17432577;
        v4 = 2.5346596939605574e-38f; // 0x010a0000
        if (v7 == null) goto L_009a;
        if (v8 == null) goto L_0074;
        // virtual: androidx.fragment.app.ListFragment.getContext -> android.content.Context
        result = androidx.fragment.app.ListFragment.getContext(v6);
        v5 = result;
        // static: android.view.animation.AnimationUtils.loadAnimation -> android.view.animation.Animation
        result = android.view.animation.AnimationUtils.loadAnimation(v5, v3);
        v3 = result;
        android.view.View.startAnimation(v0, v3);
        v0 = v6.mListContainer; // android.view.View
        // virtual: androidx.fragment.app.ListFragment.getContext -> android.content.Context
        result = androidx.fragment.app.ListFragment.getContext(v6);
        v3 = result;
        // static: android.view.animation.AnimationUtils.loadAnimation -> android.view.animation.Animation
        result = android.view.animation.AnimationUtils.loadAnimation(v3, v4);
        v3 = result;
        android.view.View.startAnimation(v0, v3);
        goto L_0084;
        android.view.View.clearAnimation(v0);
        v0 = v6.mListContainer; // android.view.View
        android.view.View.clearAnimation(v0);
        v0 = v6.mProgressContainer; // android.view.View
        android.view.View.setVisibility(v0, v1);
        v0 = v6.mListContainer; // android.view.View
        android.view.View.setVisibility(v0, v2);
        goto L_00f6;
        if (v8 == null) goto L_00d2;
        // virtual: androidx.fragment.app.ListFragment.getContext -> android.content.Context
        result = androidx.fragment.app.ListFragment.getContext(v6);
        v5 = result;
        // static: android.view.animation.AnimationUtils.loadAnimation -> android.view.animation.Animation
        result = android.view.animation.AnimationUtils.loadAnimation(v5, v4);
        v4 = result;
        android.view.View.startAnimation(v0, v4);
        v0 = v6.mListContainer; // android.view.View
        // virtual: androidx.fragment.app.ListFragment.getContext -> android.content.Context
        result = androidx.fragment.app.ListFragment.getContext(v6);
        v4 = result;
        // static: android.view.animation.AnimationUtils.loadAnimation -> android.view.animation.Animation
        result = android.view.animation.AnimationUtils.loadAnimation(v4, v3);
        v3 = result;
        android.view.View.startAnimation(v0, v3);
        goto L_00e2;
        android.view.View.clearAnimation(v0);
        v0 = v6.mListContainer; // android.view.View
        android.view.View.clearAnimation(v0);
        v0 = v6.mProgressContainer; // android.view.View
        android.view.View.setVisibility(v0, v2);
        v0 = v6.mListContainer; // android.view.View
        android.view.View.setVisibility(v0, v1);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Can't be used with a custom content view";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_27334() {
        v1 = this;
        v0 = v1.mAdapter; // android.widget.ListAdapter
        return v0;
    }

    public void method_27335() {
        v1 = this;
        androidx.fragment.app.ListFragment.ensureList(v1);
        v0 = v1.mList; // android.widget.ListView
        return v0;
    }

    public void method_27336() {
        v2 = this;
        androidx.fragment.app.ListFragment.ensureList(v2);
        v0 = v2.mList; // android.widget.ListView
        // virtual: android.widget.ListView.getSelectedItemId -> long
        result = android.widget.ListView.getSelectedItemId(v0);
        v0 = result;
        return v0;
    }

    public void method_27337() {
        v1 = this;
        androidx.fragment.app.ListFragment.ensureList(v1);
        v0 = v1.mList; // android.widget.ListView
        // virtual: android.widget.ListView.getSelectedItemPosition -> int
        result = android.widget.ListView.getSelectedItemPosition(v0);
        v0 = result;
        return v0;
    }

    public void method_27339() {
        v9 = this;
        v10 = v17;
        v11 = v18;
        v12 = v19;
        // virtual: androidx.fragment.app.ListFragment.getContext -> android.content.Context
        result = androidx.fragment.app.ListFragment.getContext(v9);
        v0 = result;
        v1 = new android.widget.FrameLayout();
        v1 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v1, v0);
        v2 = new android.widget.LinearLayout();
        v2 = /* new android.widget.LinearLayout(v0); */ android.widget.LinearLayout.<init>(v2, v0);
        v3 = 16711682;
        android.widget.LinearLayout.setId(v2, v3);
        v3 = 1;
        android.widget.LinearLayout.setOrientation(v2, v3);
        v3 = 8;
        android.widget.LinearLayout.setVisibility(v2, v3);
        v3 = 17;
        android.widget.LinearLayout.setGravity(v2, v3);
        v4 = new android.widget.ProgressBar();
        v5 = 0;
        v6 = 16842874;
        v4 = /* new android.widget.ProgressBar(v0, v5, v6); */ android.widget.ProgressBar.<init>(v4, v0, v5, v6);
        v5 = new android.widget.FrameLayout$LayoutParams();
        v6 = -2;
        v5 = /* new android.widget.FrameLayout$LayoutParams(v6, v6); */ android.widget.FrameLayout$LayoutParams.<init>(v5, v6, v6);
        android.widget.LinearLayout.addView(v2, v4, v5);
        v5 = new android.widget.FrameLayout$LayoutParams();
        v6 = -1;
        v5 = /* new android.widget.FrameLayout$LayoutParams(v6, v6); */ android.widget.FrameLayout$LayoutParams.<init>(v5, v6, v6);
        android.widget.FrameLayout.addView(v1, v2, v5);
        v5 = new android.widget.FrameLayout();
        v5 = /* new android.widget.FrameLayout(v0); */ android.widget.FrameLayout.<init>(v5, v0);
        v7 = 16711683;
        android.widget.FrameLayout.setId(v5, v7);
        v7 = new android.widget.TextView();
        v7 = /* new android.widget.TextView(v0); */ android.widget.TextView.<init>(v7, v0);
        v8 = 16711681;
        android.widget.TextView.setId(v7, v8);
        android.widget.TextView.setGravity(v7, v3);
        v3 = new android.widget.FrameLayout$LayoutParams();
        v3 = /* new android.widget.FrameLayout$LayoutParams(v6, v6); */ android.widget.FrameLayout$LayoutParams.<init>(v3, v6, v6);
        android.widget.FrameLayout.addView(v5, v7, v3);
        v3 = new android.widget.ListView();
        v3 = /* new android.widget.ListView(v0); */ android.widget.ListView.<init>(v3, v0);
        v8 = 16908298;
        android.widget.ListView.setId(v3, v8);
        v8 = 0;
        android.widget.ListView.setDrawSelectorOnTop(v3, v8);
        v8 = new android.widget.FrameLayout$LayoutParams();
        v8 = /* new android.widget.FrameLayout$LayoutParams(v6, v6); */ android.widget.FrameLayout$LayoutParams.<init>(v8, v6, v6);
        android.widget.FrameLayout.addView(v5, v3, v8);
        v8 = new android.widget.FrameLayout$LayoutParams();
        v8 = /* new android.widget.FrameLayout$LayoutParams(v6, v6); */ android.widget.FrameLayout$LayoutParams.<init>(v8, v6, v6);
        android.widget.FrameLayout.addView(v1, v5, v8);
        v8 = new android.widget.FrameLayout$LayoutParams();
        v8 = /* new android.widget.FrameLayout$LayoutParams(v6, v6); */ android.widget.FrameLayout$LayoutParams.<init>(v8, v6, v6);
        android.widget.FrameLayout.setLayoutParams(v1, v8);
        return v1;
    }

    public void method_27340() {
        v2 = this;
        v0 = v2.mHandler; // android.os.Handler
        v1 = v2.mRequestFocus; // java.lang.Runnable
        android.os.Handler.removeCallbacks(v0, v1);
        v0 = 0;
        v2.mList = v0; // android.widget.ListView
        v1 = 0;
        v2.mListShown = v1; // boolean
        v2.mListContainer = v0; // android.view.View
        v2.mProgressContainer = v0; // android.view.View
        v2.mEmptyView = v0; // android.view.View
        v2.mStandardEmptyView = v0; // android.widget.TextView
        androidx.fragment.app.Fragment.onDestroyView(v2);
        return;
    }

    public void method_27341() {
        v0 = this;
        v1 = v10;
        v2 = v11;
        v3 = v12;
        v4 = v0;
        return;
    }

    public void method_27342() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.fragment.app.Fragment.onViewCreated(v0, v1, v2);
        androidx.fragment.app.ListFragment.ensureList(v0);
        return;
    }

    public void method_27343() {
        v2 = this;
        v3 = v8;
        androidx.fragment.app.ListFragment.ensureList(v2);
        v0 = v2.mStandardEmptyView; // android.widget.TextView
        if (v0 == null) goto L_0038;
        android.widget.TextView.setText(v0, v3);
        v0 = v2.mEmptyText; // java.lang.CharSequence
        if (v0 != null) goto L_0032;
        v0 = v2.mList; // android.widget.ListView
        v1 = v2.mStandardEmptyView; // android.widget.TextView
        android.widget.ListView.setEmptyView(v0, v1);
        v2.mEmptyText = v3; // java.lang.CharSequence
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "Can't be used with a custom content view";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public void method_27344() {
        v4 = this;
        v5 = v10;
        v0 = v4.mAdapter; // android.widget.ListAdapter
        v1 = 0;
        v2 = 1;
        if (v0 == null) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        v4.mAdapter = v5; // android.widget.ListAdapter
        v3 = v4.mList; // android.widget.ListView
        if (v3 == null) goto L_0054;
        android.widget.ListView.setAdapter(v3, v5);
        v3 = v4.mListShown; // boolean
        if (v3 != null) goto L_0054;
        if (v0 != null) goto L_0054;
        // virtual: androidx.fragment.app.ListFragment.getView -> android.view.View
        result = androidx.fragment.app.ListFragment.getView(v4);
        v3 = result;
        // virtual: android.view.View.getWindowToken -> android.os.IBinder
        result = android.view.View.getWindowToken(v3);
        v3 = result;
        if (v3 == null) goto L_004e;
        v1 = 1;
        androidx.fragment.app.ListFragment.setListShown(v4, v2, v1);
        return;
    }

    public void method_27345() {
        v1 = this;
        v2 = v7;
        v0 = 1;
        androidx.fragment.app.ListFragment.setListShown(v1, v2, v0);
        return;
    }

    public void method_27347() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        androidx.fragment.app.ListFragment.setListShown(v1, v2, v0);
        return;
    }

    public void method_27348() {
        v1 = this;
        v2 = v7;
        androidx.fragment.app.ListFragment.ensureList(v1);
        v0 = v1.mList; // android.widget.ListView
        android.widget.ListView.setSelection(v0, v2);
        return;
    }

}
