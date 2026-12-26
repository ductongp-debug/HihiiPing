package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/AppCompatViewInflater;
public class AppCompatViewInflater {

    // --- Static Fields ---
    private static java.lang.String LOG_TAG;
    private static final java.lang.String[] sClassPrefixList;
    private static final java.util.Map sConstructorMap;
    private static final java.lang.Class[] sConstructorSignature;
    private static final int[] sOnClickAttrs;

    // --- Instance Fields ---
    private final java.lang.Object[] mConstructorArgs;

    static {
        v0 = "AppCompatViewInflater";
        androidx.appcompat.app.AppCompatViewInflater.LOG_TAG = v0; // static java.lang.String
        v0 = 2;
        v0 = new java.lang.Class[v0];
        v1 = android.content.Context.class;
        v2 = 0;
        v0[v0] = v1;
        v1 = android.util.AttributeSet.class;
        v3 = 1;
        v0[v0] = v1;
        androidx.appcompat.app.AppCompatViewInflater.sConstructorSignature = v0; // static java.lang.Class[]
        v0 = new int[v3];
        v1 = 16843375;
        v0[v0] = v1;
        androidx.appcompat.app.AppCompatViewInflater.sOnClickAttrs = v0; // static int[]
        v0 = "android.widget.";
        v1 = "android.view.";
        v2 = "android.webkit.";
        // filled-new-array java.lang.String[](v0, v1, v2)
        v0 = result;
        androidx.appcompat.app.AppCompatViewInflater.sClassPrefixList = v0; // static java.lang.String[]
        v0 = new androidx.collection.ArrayMap();
        v0 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v0);
        androidx.appcompat.app.AppCompatViewInflater.sConstructorMap = v0; // static java.util.Map
        return;
    }

    public void AppCompatViewInflater() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 2;
        v0 = new java.lang.Object[v0];
        v1.mConstructorArgs = v0; // java.lang.Object[]
        return;
    }

    private void checkOnClickListener(android.view.View p0, android.util.AttributeSet p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v5);
        v0 = result;
        v1 = (v0 instanceof android.content.ContextWrapper) ? 1 : 0;
        if (v1 == null) goto L_0068;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 15;
        if (v1 < v2) goto L_0036;
        // static: androidx.core.view.ViewCompat.hasOnClickListeners -> boolean
        result = androidx.core.view.ViewCompat.hasOnClickListeners(v5);
        v1 = result;
        if (v1 != null) goto L_0036;
        goto L_0068;
        v1 = androidx.appcompat.app.AppCompatViewInflater.sOnClickAttrs; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v0, v6, v1);
        v1 = result;
        v2 = 0;
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v1, v2);
        v2 = result;
        if (v2 == null) goto L_0060;
        v3 = new androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener();
        v3 = /* new androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener(v5, v2); */ androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener.<init>(v3, v5, v2);
        android.view.View.setOnClickListener(v5, v3);
        android.content.res.TypedArray.recycle(v1);
        return;
        return;
    }

    private android.view.View createViewByPrefix(android.content.Context p0, java.lang.String p1, java.lang.String p2) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v0 = androidx.appcompat.app.AppCompatViewInflater.sConstructorMap; // static java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v6);
        v1 = result;
        v1 = (java.lang.reflect.Constructor) v0;
        if (v1 != null) goto L_007a;
        // virtual: android.content.Context.getClassLoader -> java.lang.ClassLoader
        result = android.content.Context.getClassLoader(v5);
        v2 = result;
        if (v7 == null) goto L_0050;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        goto L_0052;
        v3 = v6;
        // virtual: java.lang.ClassLoader.loadClass -> java.lang.Class
        result = java.lang.ClassLoader.loadClass(v2, v3);
        v2 = result;
        v3 = android.view.View.class;
        // virtual: java.lang.Class.asSubclass -> java.lang.Class
        result = java.lang.Class.asSubclass(v2, v3);
        v2 = result;
        v3 = androidx.appcompat.app.AppCompatViewInflater.sConstructorSignature; // static java.lang.Class[]
        // virtual: java.lang.Class.getConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getConstructor(v2, v3);
        v3 = result;
        v1 = v3;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v0, v6, v1);
        v0 = 1;
        java.lang.reflect.Constructor.setAccessible(v1, v0);
        v0 = v4.mConstructorArgs; // java.lang.Object[]
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v1, v0);
        v0 = result;
        v0 = (android.view.View) v0;
        return v0;
        v0 = exception;
        v2 = 0;
        return v2;
    }

    private android.view.View createViewFromTag(android.content.Context p0, java.lang.String p1, android.util.AttributeSet p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v0 = "view";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v0);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_0032;
        v0 = "class";
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v9, v1, v0);
        v8 = result;
        v0 = 0;
        v2 = 1;
        v3 = v6.mConstructorArgs; // java.lang.Object[]
        v0[v3] = v7;
        v0[v3] = v9;
        v3 = -1;
        v4 = 46;
        // virtual: java.lang.String.indexOf -> int
        result = java.lang.String.indexOf(v8, v4);
        v4 = result;
        if (v3 != v4) goto L_0096;
        v3 = 0;
        v4 = androidx.appcompat.app.AppCompatViewInflater.sClassPrefixList; // static java.lang.String[]
        v5 = v4.length;
        if (v3 >= v5) goto L_0086;
        v4 = v0[v4];
        // direct: androidx.appcompat.app.AppCompatViewInflater.createViewByPrefix -> android.view.View
        result = androidx.appcompat.app.AppCompatViewInflater.createViewByPrefix(v6, v7, v8, v4);
        v4 = result;
        if (v4 == null) goto L_0080;
        v5 = v6.mConstructorArgs; // java.lang.Object[]
        v0[v5] = v1;
        v0[v5] = v1;
        return v4;
        v3 = v3 + 1;
        goto L_0056;
        v3 = v6.mConstructorArgs; // java.lang.Object[]
        v0[v3] = v1;
        v0[v3] = v1;
        return v1;
        // direct: androidx.appcompat.app.AppCompatViewInflater.createViewByPrefix -> android.view.View
        result = androidx.appcompat.app.AppCompatViewInflater.createViewByPrefix(v6, v7, v8, v1);
        v3 = result;
        v4 = v6.mConstructorArgs; // java.lang.Object[]
        v0[v4] = v1;
        v0[v4] = v1;
        return v3;
        v3 = exception;
        v4 = v6.mConstructorArgs; // java.lang.Object[]
        v0[v4] = v1;
        v0[v4] = v1;
        throw v3;
        v3 = exception;
        v4 = v6.mConstructorArgs; // java.lang.Object[]
        v0[v4] = v1;
        v0[v4] = v1;
        return v1;
    }

    private static android.content.Context themifyContext(android.content.Context p0, android.util.AttributeSet p1, boolean p2, boolean p3) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v0 = androidx.appcompat.R$styleable.View; // static int[]
        v1 = 0;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v4, v5, v0, v1, v1);
        v0 = result;
        v2 = 0;
        if (v6 == null) goto L_0030;
        v3 = androidx.appcompat.R$styleable.View_android_theme; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v3, v1);
        v2 = result;
        if (v7 == null) goto L_005a;
        if (v2 != null) goto L_005a;
        v3 = androidx.appcompat.R$styleable.View_theme; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v3, v1);
        v2 = result;
        if (v2 == null) goto L_005a;
        v1 = "AppCompatViewInflater";
        v3 = "app:theme is now deprecated. Please move to using android:theme instead.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v1, v3);
        android.content.res.TypedArray.recycle(v0);
        if (v2 == null) goto L_008a;
        v1 = (v4 instanceof androidx.appcompat.view.ContextThemeWrapper) ? 1 : 0;
        if (v1 == null) goto L_007e;
        v1 = v4;
        v1 = (androidx.appcompat.view.ContextThemeWrapper) v0;
        // virtual: androidx.appcompat.view.ContextThemeWrapper.getThemeResId -> int
        result = androidx.appcompat.view.ContextThemeWrapper.getThemeResId(v1);
        v1 = result;
        if (v1 == v2) goto L_008a;
        v1 = new androidx.appcompat.view.ContextThemeWrapper();
        v1 = /* new androidx.appcompat.view.ContextThemeWrapper(v4, v2); */ androidx.appcompat.view.ContextThemeWrapper.<init>(v1, v4, v2);
        v4 = v1;
        return v4;
    }

    private void verifyNotNull(android.view.View p0, java.lang.String p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        if (v4 == null) goto L_0012;
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v3);
        v2 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v2);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = " asked to inflate view for <";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v5);
        v2 = ">, but returned null";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    protected androidx.collection.LongSparseArray clone() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = new androidx.appcompat.widget.AppCompatAutoCompleteTextView();
        v0 = /* new androidx.appcompat.widget.AppCompatAutoCompleteTextView(v2, v3); */ androidx.appcompat.widget.AppCompatAutoCompleteTextView.<init>(v0, v2, v3);
        return v0;
    }

    protected java.lang.Object clone() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = new androidx.appcompat.widget.AppCompatButton();
        v0 = /* new androidx.appcompat.widget.AppCompatButton(v2, v3); */ androidx.appcompat.widget.AppCompatButton.<init>(v0, v2, v3);
        return v0;
    }

    protected boolean containsKey(long p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = new androidx.appcompat.widget.AppCompatCheckBox();
        v0 = /* new androidx.appcompat.widget.AppCompatCheckBox(v2, v3); */ androidx.appcompat.widget.AppCompatCheckBox.<init>(v0, v2, v3);
        return v0;
    }

    protected boolean containsValue(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = new androidx.appcompat.widget.AppCompatCheckedTextView();
        v0 = /* new androidx.appcompat.widget.AppCompatCheckedTextView(v2, v3); */ androidx.appcompat.widget.AppCompatCheckedTextView.<init>(v0, v2, v3);
        return v0;
    }

    protected void delete(long p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = new androidx.appcompat.widget.AppCompatEditText();
        v0 = /* new androidx.appcompat.widget.AppCompatEditText(v2, v3); */ androidx.appcompat.widget.AppCompatEditText.<init>(v0, v2, v3);
        return v0;
    }

    protected void gc() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = new androidx.appcompat.widget.AppCompatImageButton();
        v0 = /* new androidx.appcompat.widget.AppCompatImageButton(v2, v3); */ androidx.appcompat.widget.AppCompatImageButton.<init>(v0, v2, v3);
        return v0;
    }

    protected java.lang.Object get(long p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = new androidx.appcompat.widget.AppCompatImageView();
        v0 = /* new androidx.appcompat.widget.AppCompatImageView(v2, v3); */ androidx.appcompat.widget.AppCompatImageView.<init>(v0, v2, v3);
        return v0;
    }

    protected java.lang.Object get(long p0, java.lang.Object p1) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = new androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView();
        v0 = /* new androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView(v2, v3); */ androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView.<init>(v0, v2, v3);
        return v0;
    }

    protected int indexOfKey(long p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = new androidx.appcompat.widget.AppCompatRadioButton();
        v0 = /* new androidx.appcompat.widget.AppCompatRadioButton(v2, v3); */ androidx.appcompat.widget.AppCompatRadioButton.<init>(v0, v2, v3);
        return v0;
    }

    protected int indexOfValue(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = new androidx.appcompat.widget.AppCompatRatingBar();
        v0 = /* new androidx.appcompat.widget.AppCompatRatingBar(v2, v3); */ androidx.appcompat.widget.AppCompatRatingBar.<init>(v0, v2, v3);
        return v0;
    }

    protected boolean isEmpty() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = new androidx.appcompat.widget.AppCompatSeekBar();
        v0 = /* new androidx.appcompat.widget.AppCompatSeekBar(v2, v3); */ androidx.appcompat.widget.AppCompatSeekBar.<init>(v0, v2, v3);
        return v0;
    }

    protected long keyAt(int p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = new androidx.appcompat.widget.AppCompatSpinner();
        v0 = /* new androidx.appcompat.widget.AppCompatSpinner(v2, v3); */ androidx.appcompat.widget.AppCompatSpinner.<init>(v0, v2, v3);
        return v0;
    }

    protected void put(long p0, java.lang.Object p1) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = new androidx.appcompat.widget.AppCompatTextView();
        v0 = /* new androidx.appcompat.widget.AppCompatTextView(v2, v3); */ androidx.appcompat.widget.AppCompatTextView.<init>(v0, v2, v3);
        return v0;
    }

    protected void putAll(androidx.collection.LongSparseArray p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        v0 = 0;
        return v0;
    }

    final void remove(long p0) {
        v4 = this;
        v5 = p0;
        v6 = v18;
        v7 = v19;
        v8 = v20;
        v9 = v21;
        v10 = v22;
        v11 = v23;
        v12 = v24;
        v0 = v7;
        if (v9 == null) goto L_0036;
        if (v5 == null) goto L_0036;
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v5);
        v7 = result;
        if (v10 != null) goto L_003e;
        if (v11 == null) goto L_0046;
        // static: androidx.appcompat.app.AppCompatViewInflater.themifyContext -> android.content.Context
        result = androidx.appcompat.app.AppCompatViewInflater.themifyContext(v7, v8, v10, v11);
        v7 = result;
        if (v12 == null) goto L_0052;
        // static: androidx.appcompat.widget.TintContextWrapper.wrap -> android.content.Context
        result = androidx.appcompat.widget.TintContextWrapper.wrap(v7);
        v7 = result;
        v1 = 0;
        v2 = -1;
        // virtual: java.lang.String.hashCode -> int
        result = java.lang.String.hashCode(v6);
        v3 = result;
        switch (v3) { /* packed/sparse-switch */ }
        goto L_019a;
        v3 = "Button";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        v2 = 2;
        goto L_019a;
        v3 = "EditText";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        v2 = 3;
        goto L_019a;
        v3 = "CheckBox";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        v2 = 6;
        goto L_019a;
        v3 = "AutoCompleteTextView";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        v2 = 9;
        goto L_019a;
        v3 = "ImageView";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        v2 = 1;
        goto L_019a;
        v3 = "RadioButton";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        v2 = 7;
        goto L_019a;
        v3 = "Spinner";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        v2 = 4;
        goto L_019a;
        v3 = "SeekBar";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        v2 = 12;
        goto L_019a;
        v3 = "ImageButton";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        v2 = 5;
        goto L_019a;
        v3 = "TextView";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        v2 = 0;
        goto L_019a;
        v3 = "MultiAutoCompleteTextView";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        v2 = 10;
        goto L_019a;
        v3 = "CheckedTextView";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        v2 = 8;
        goto L_019a;
        v3 = "RatingBar";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v3);
        v3 = result;
        if (v3 == null) goto L_0064;
        v2 = 11;
        switch (v2) { /* packed/sparse-switch */ }
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createView -> android.view.View
        result = androidx.appcompat.app.AppCompatViewInflater.createView(v4, v7, v6, v8);
        v1 = result;
        goto L_027c;
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createSeekBar -> androidx.appcompat.widget.AppCompatSeekBar
        result = androidx.appcompat.app.AppCompatViewInflater.createSeekBar(v4, v7, v8);
        v1 = result;
        androidx.appcompat.app.AppCompatViewInflater.verifyNotNull(v4, v1, v6);
        goto L_027c;
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createRatingBar -> androidx.appcompat.widget.AppCompatRatingBar
        result = androidx.appcompat.app.AppCompatViewInflater.createRatingBar(v4, v7, v8);
        v1 = result;
        androidx.appcompat.app.AppCompatViewInflater.verifyNotNull(v4, v1, v6);
        goto L_027c;
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createMultiAutoCompleteTextView -> androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView
        result = androidx.appcompat.app.AppCompatViewInflater.createMultiAutoCompleteTextView(v4, v7, v8);
        v1 = result;
        androidx.appcompat.app.AppCompatViewInflater.verifyNotNull(v4, v1, v6);
        goto L_027c;
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createAutoCompleteTextView -> androidx.appcompat.widget.AppCompatAutoCompleteTextView
        result = androidx.appcompat.app.AppCompatViewInflater.createAutoCompleteTextView(v4, v7, v8);
        v1 = result;
        androidx.appcompat.app.AppCompatViewInflater.verifyNotNull(v4, v1, v6);
        goto L_027c;
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createCheckedTextView -> androidx.appcompat.widget.AppCompatCheckedTextView
        result = androidx.appcompat.app.AppCompatViewInflater.createCheckedTextView(v4, v7, v8);
        v1 = result;
        androidx.appcompat.app.AppCompatViewInflater.verifyNotNull(v4, v1, v6);
        goto L_027c;
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createRadioButton -> androidx.appcompat.widget.AppCompatRadioButton
        result = androidx.appcompat.app.AppCompatViewInflater.createRadioButton(v4, v7, v8);
        v1 = result;
        androidx.appcompat.app.AppCompatViewInflater.verifyNotNull(v4, v1, v6);
        goto L_027c;
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createCheckBox -> androidx.appcompat.widget.AppCompatCheckBox
        result = androidx.appcompat.app.AppCompatViewInflater.createCheckBox(v4, v7, v8);
        v1 = result;
        androidx.appcompat.app.AppCompatViewInflater.verifyNotNull(v4, v1, v6);
        goto L_027c;
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createImageButton -> androidx.appcompat.widget.AppCompatImageButton
        result = androidx.appcompat.app.AppCompatViewInflater.createImageButton(v4, v7, v8);
        v1 = result;
        androidx.appcompat.app.AppCompatViewInflater.verifyNotNull(v4, v1, v6);
        goto L_027c;
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createSpinner -> androidx.appcompat.widget.AppCompatSpinner
        result = androidx.appcompat.app.AppCompatViewInflater.createSpinner(v4, v7, v8);
        v1 = result;
        androidx.appcompat.app.AppCompatViewInflater.verifyNotNull(v4, v1, v6);
        goto L_027c;
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createEditText -> androidx.appcompat.widget.AppCompatEditText
        result = androidx.appcompat.app.AppCompatViewInflater.createEditText(v4, v7, v8);
        v1 = result;
        androidx.appcompat.app.AppCompatViewInflater.verifyNotNull(v4, v1, v6);
        goto L_027c;
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createButton -> androidx.appcompat.widget.AppCompatButton
        result = androidx.appcompat.app.AppCompatViewInflater.createButton(v4, v7, v8);
        v1 = result;
        androidx.appcompat.app.AppCompatViewInflater.verifyNotNull(v4, v1, v6);
        goto L_027c;
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createImageView -> androidx.appcompat.widget.AppCompatImageView
        result = androidx.appcompat.app.AppCompatViewInflater.createImageView(v4, v7, v8);
        v1 = result;
        androidx.appcompat.app.AppCompatViewInflater.verifyNotNull(v4, v1, v6);
        goto L_027c;
        // virtual: androidx.appcompat.app.AppCompatViewInflater.createTextView -> androidx.appcompat.widget.AppCompatTextView
        result = androidx.appcompat.app.AppCompatViewInflater.createTextView(v4, v7, v8);
        v1 = result;
        androidx.appcompat.app.AppCompatViewInflater.verifyNotNull(v4, v1, v6);
        if (v1 != null) goto L_028c;
        if (v0 == v7) goto L_028c;
        // direct: androidx.appcompat.app.AppCompatViewInflater.createViewFromTag -> android.view.View
        result = androidx.appcompat.app.AppCompatViewInflater.createViewFromTag(v4, v7, v6, v8);
        v1 = result;
        if (v1 == null) goto L_0296;
        androidx.appcompat.app.AppCompatViewInflater.checkOnClickListener(v4, v1, v8);
        return v1;
        v0 = exception;
        v49 = -29701L;
        v234 = 12195466315942592512L;
        v8 = v5.field_44997; // Object
        v249 = v8 * v200;
        v11[v31] = v4;
        v9.field_55487 = v10; // Object
        // op_0xf9
        v11 %= v14;
        // op_0xed
        v14 = v2[v128];
        v67 = "str_1413872058";
        v7 <<= v0;
        Unknown.method_30327(v25431, v25432, v25433, v25434, v25435, v25436, v25437, v25438, v25439, v25440, v25441, v25442, v25443, v25444, v25445, v25446, v25447, v25448, v25449, v25450, v25451, v25452, v25453, v25454, v25455, v25456, v25457, v25458, v25459, v25460, v25461, v25462, v25463, v25464, v25465, v25466, v25467, v25468, v25469, v25470, v25471, v25472, v25473, v25474, v25475, v25476, v25477, v25478, v25479, v25480, v25481, v25482, v25483, v25484, v25485, v25486, v25487, v25488, v25489, v25490, v25491, v25492, v25493, v25494, v25495, v25496, v25497, v25498, v25499, v25500, v25501, v25502, v25503, v25504, v25505, v25506, v25507, v25508, v25509, v25510, v25511, v25512, v25513, v25514, v25515, v25516, v25517, v25518, v25519, v25520, v25521, v25522, v25523, v25524, v25525);
        v3 = v1.field_30535; // Object
        v0 = v0 / v0;
        v0 = (int) v0;
        v0 = -v0;
        // direct: android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent -> boolean
        result = android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent();
        v0.availMem = v0; // long
        v0[v0] = v0;
        // op_0x42
        if (v0 > v0) goto L_02f0;
        goto L_02f4;
        synchronized (v0) {
        return v0;
        v0 = v0;
        v0 = exception;
        android.app.ActivityManager$MemoryInfo.availMem = v0; // static long
        v0 = android.app.ActivityManager$MemoryInfo.availMem; // static long
        v0.availMem = v0; // long
        v0[v0] = v0;
        v0 = v0[v0];
        // op_0x41
        if (v0 != null) goto L_0324;
        v0 = cmp-long(v0, v0);
        goto L_032c;
        v0 = v0.length;
        v0 = 0L;
        return v0;
        v0 = v0;
    }

}
