package androidx.core.app;

// Decompiled from: Landroidx/core/app/RemoteInput;
public final class RemoteInput {

    // --- Static Fields ---
    private static java.lang.String EXTRA_DATA_TYPE_RESULTS_DATA;
    public static java.lang.String EXTRA_RESULTS_DATA;
    public static java.lang.String RESULTS_CLIP_LABEL;
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private final boolean mAllowFreeFormTextInput;
    private final java.util.Set mAllowedDataTypes;
    private final java.lang.CharSequence[] mChoices;
    private final android.os.Bundle mExtras;
    private final java.lang.CharSequence mLabel;
    private final java.lang.String mResultKey;

    static {
        v0 = "android.remoteinput.dataTypeResultsData";
        androidx.core.app.RemoteInput.EXTRA_DATA_TYPE_RESULTS_DATA = v0; // static java.lang.String
        v0 = "android.remoteinput.resultsData";
        androidx.core.app.RemoteInput.EXTRA_RESULTS_DATA = v0; // static java.lang.String
        v0 = "android.remoteinput.results";
        androidx.core.app.RemoteInput.RESULTS_CLIP_LABEL = v0; // static java.lang.String
        v0 = "RemoteInput";
        androidx.core.app.RemoteInput.TAG = v0; // static java.lang.String
        return;
    }

     void RemoteInput(java.lang.String p0, java.lang.CharSequence p1, java.lang.CharSequence[] p2, boolean p3, android.os.Bundle p4, java.util.Set p5) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v5 = p4;
        v6 = p5;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mResultKey = v1; // java.lang.String
        v0.mLabel = v2; // java.lang.CharSequence
        v0.mChoices = v3; // java.lang.CharSequence[]
        v0.mAllowFreeFormTextInput = v4; // boolean
        v0.mExtras = v5; // android.os.Bundle
        v0.mAllowedDataTypes = v6; // java.util.Set
        return;
    }

    public static void addDataResultToIntent(androidx.core.app.RemoteInput p0, android.content.Intent p1, java.util.Map p2) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_002a;
        // static: androidx.core.app.RemoteInput.fromCompat -> android.app.RemoteInput
        result = androidx.core.app.RemoteInput.fromCompat(v8);
        v0 = result;
        android.app.RemoteInput.addDataResultToIntent(v0, v9, v10);
        goto L_0104;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_00f2;
        // static: androidx.core.app.RemoteInput.getClipDataIntentFromIntent -> android.content.Intent
        result = androidx.core.app.RemoteInput.getClipDataIntentFromIntent(v9);
        v0 = result;
        if (v0 != null) goto L_004e;
        v1 = new android.content.Intent();
        v1 = /* new android.content.Intent(); */ android.content.Intent.<init>(v1);
        v0 = v1;
        // interface: java.util.Map.entrySet -> java.util.Set
        result = java.util.Map.entrySet(v10);
        v1 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v1);
        v1 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v1);
        v2 = result;
        if (v2 == null) goto L_00dc;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v1);
        v2 = result;
        v2 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getKey -> java.lang.Object
        result = java.util.Map$Entry.getKey(v2);
        v3 = result;
        v3 = (java.lang.String) v0;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v2);
        v4 = result;
        v4 = (android.net.Uri) v0;
        if (v3 != null) goto L_0094;
        goto L_005e;
        // static: androidx.core.app.RemoteInput.getExtraResultsKeyForData -> java.lang.String
        result = androidx.core.app.RemoteInput.getExtraResultsKeyForData(v3);
        v5 = result;
        // virtual: android.content.Intent.getBundleExtra -> android.os.Bundle
        result = android.content.Intent.getBundleExtra(v0, v5);
        v5 = result;
        if (v5 != null) goto L_00b6;
        v6 = new android.os.Bundle();
        v6 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v6);
        v5 = v6;
        // virtual: androidx.core.app.RemoteInput.getResultKey -> java.lang.String
        result = androidx.core.app.RemoteInput.getResultKey(v8);
        v6 = result;
        // virtual: android.net.Uri.toString -> java.lang.String
        result = android.net.Uri.toString(v4);
        v7 = result;
        android.os.Bundle.putString(v5, v6, v7);
        // static: androidx.core.app.RemoteInput.getExtraResultsKeyForData -> java.lang.String
        result = androidx.core.app.RemoteInput.getExtraResultsKeyForData(v3);
        v6 = result;
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v0, v6, v5);
        goto L_005e;
        v1 = "android.remoteinput.results";
        // static: android.content.ClipData.newIntent -> android.content.ClipData
        result = android.content.ClipData.newIntent(v1, v0);
        v1 = result;
        android.content.Intent.setClipData(v9, v1);
        goto L_0104;
        v0 = "RemoteInput";
        v1 = "RemoteInput is only supported from API Level 16";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v1);
        return;
    }

    public static void addResultsToIntent(androidx.core.app.RemoteInput[] p0, android.content.Intent p1, android.os.Bundle p2) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_002a;
        // static: androidx.core.app.RemoteInput.fromCompat -> android.app.RemoteInput[]
        result = androidx.core.app.RemoteInput.fromCompat(v9);
        v0 = result;
        android.app.RemoteInput.addResultsToIntent(v0, v10, v11);
        goto L_0148;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        v2 = 0;
        if (v0 < v1) goto L_009a;
        // static: androidx.core.app.RemoteInput.getResultsFromIntent -> android.os.Bundle
        result = androidx.core.app.RemoteInput.getResultsFromIntent(v10);
        v0 = result;
        if (v0 != null) goto L_004a;
        v0 = v11;
        goto L_0050;
        android.os.Bundle.putAll(v0, v11);
        v1 = v9.length;
        v3 = 0;
        if (v3 >= v1) goto L_0098;
        v4 = v0[v9];
        // virtual: androidx.core.app.RemoteInput.getResultKey -> java.lang.String
        result = androidx.core.app.RemoteInput.getResultKey(v4);
        v5 = result;
        // static: androidx.core.app.RemoteInput.getDataResultsFromIntent -> java.util.Map
        result = androidx.core.app.RemoteInput.getDataResultsFromIntent(v10, v5);
        v5 = result;
        v6 = 1;
        v6 = new androidx.core.app.RemoteInput[v6];
        v0[v6] = v4;
        // static: androidx.core.app.RemoteInput.fromCompat -> android.app.RemoteInput[]
        result = androidx.core.app.RemoteInput.fromCompat(v6);
        v7 = result;
        android.app.RemoteInput.addResultsToIntent(v7, v10, v0);
        if (v5 == null) goto L_0092;
        androidx.core.app.RemoteInput.addDataResultToIntent(v4, v10, v5);
        v3 = v3 + 1;
        goto L_0054;
        goto L_0148;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0136;
        // static: androidx.core.app.RemoteInput.getClipDataIntentFromIntent -> android.content.Intent
        result = androidx.core.app.RemoteInput.getClipDataIntentFromIntent(v10);
        v0 = result;
        if (v0 != null) goto L_00be;
        v1 = new android.content.Intent();
        v1 = /* new android.content.Intent(); */ android.content.Intent.<init>(v1);
        v0 = v1;
        v1 = "android.remoteinput.resultsData";
        // virtual: android.content.Intent.getBundleExtra -> android.os.Bundle
        result = android.content.Intent.getBundleExtra(v0, v1);
        v3 = result;
        if (v3 != null) goto L_00dc;
        v4 = new android.os.Bundle();
        v4 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v4);
        v3 = v4;
        v4 = v9.length;
        if (v2 >= v4) goto L_011a;
        v5 = v0[v9];
        // virtual: androidx.core.app.RemoteInput.getResultKey -> java.lang.String
        result = androidx.core.app.RemoteInput.getResultKey(v5);
        v6 = result;
        // virtual: android.os.Bundle.get -> java.lang.Object
        result = android.os.Bundle.get(v11, v6);
        v6 = result;
        v7 = (v6 instanceof java.lang.CharSequence) ? 1 : 0;
        if (v7 == null) goto L_0114;
        // virtual: androidx.core.app.RemoteInput.getResultKey -> java.lang.String
        result = androidx.core.app.RemoteInput.getResultKey(v5);
        v7 = result;
        v8 = v6;
        v8 = (java.lang.CharSequence) v0;
        android.os.Bundle.putCharSequence(v3, v7, v8);
        v2 = v2 + 1;
        goto L_00de;
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v0, v1, v3);
        v1 = "android.remoteinput.results";
        // static: android.content.ClipData.newIntent -> android.content.ClipData
        result = android.content.ClipData.newIntent(v1, v0);
        v1 = result;
        android.content.Intent.setClipData(v10, v1);
        goto L_0148;
        v0 = "RemoteInput";
        v1 = "RemoteInput is only supported from API Level 16";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v1);
        return;
    }

    static android.app.RemoteInput fromCompat(androidx.core.app.RemoteInput p0) {
        v2 = p0;
        v0 = new android.app.RemoteInput$Builder();
        // virtual: androidx.core.app.RemoteInput.getResultKey -> java.lang.String
        result = androidx.core.app.RemoteInput.getResultKey(v2);
        v1 = result;
        v0 = /* new android.app.RemoteInput$Builder(v1); */ android.app.RemoteInput$Builder.<init>(v0, v1);
        // virtual: androidx.core.app.RemoteInput.getLabel -> java.lang.CharSequence
        result = androidx.core.app.RemoteInput.getLabel(v2);
        v1 = result;
        // virtual: android.app.RemoteInput$Builder.setLabel -> android.app.RemoteInput$Builder
        result = android.app.RemoteInput$Builder.setLabel(v0, v1);
        v0 = result;
        // virtual: androidx.core.app.RemoteInput.getChoices -> java.lang.CharSequence[]
        result = androidx.core.app.RemoteInput.getChoices(v2);
        v1 = result;
        // virtual: android.app.RemoteInput$Builder.setChoices -> android.app.RemoteInput$Builder
        result = android.app.RemoteInput$Builder.setChoices(v0, v1);
        v0 = result;
        // virtual: androidx.core.app.RemoteInput.getAllowFreeFormInput -> boolean
        result = androidx.core.app.RemoteInput.getAllowFreeFormInput(v2);
        v1 = result;
        // virtual: android.app.RemoteInput$Builder.setAllowFreeFormInput -> android.app.RemoteInput$Builder
        result = android.app.RemoteInput$Builder.setAllowFreeFormInput(v0, v1);
        v0 = result;
        // virtual: androidx.core.app.RemoteInput.getExtras -> android.os.Bundle
        result = androidx.core.app.RemoteInput.getExtras(v2);
        v1 = result;
        // virtual: android.app.RemoteInput$Builder.addExtras -> android.app.RemoteInput$Builder
        result = android.app.RemoteInput$Builder.addExtras(v0, v1);
        v0 = result;
        // virtual: android.app.RemoteInput$Builder.build -> android.app.RemoteInput
        result = android.app.RemoteInput$Builder.build(v0);
        v0 = result;
        return v0;
    }

    static android.app.RemoteInput[] fromCompat(androidx.core.app.RemoteInput[] p0) {
        v3 = p0;
        if (v3 != null) goto L_000c;
        v0 = 0;
        return v0;
        v0 = v3.length;
        v0 = new android.app.RemoteInput[v0];
        v1 = 0;
        v2 = v3.length;
        if (v1 >= v2) goto L_0030;
        v2 = v0[v3];
        // static: androidx.core.app.RemoteInput.fromCompat -> android.app.RemoteInput
        result = androidx.core.app.RemoteInput.fromCompat(v2);
        v2 = result;
        v0[v0] = v2;
        v1 = v1 + 1;
        goto L_0014;
        return v0;
    }

    private static android.content.Intent getClipDataIntentFromIntent(android.content.Intent p0) {
        v5 = p0;
        // virtual: android.content.Intent.getClipData -> android.content.ClipData
        result = android.content.Intent.getClipData(v5);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0014;
        return v1;
        // virtual: android.content.ClipData.getDescription -> android.content.ClipDescription
        result = android.content.ClipData.getDescription(v0);
        v2 = result;
        v3 = "text/vnd.android.intent";
        // virtual: android.content.ClipDescription.hasMimeType -> boolean
        result = android.content.ClipDescription.hasMimeType(v2, v3);
        v3 = result;
        if (v3 != null) goto L_0030;
        return v1;
        // virtual: android.content.ClipDescription.getLabel -> java.lang.CharSequence
        result = android.content.ClipDescription.getLabel(v2);
        v3 = result;
        v4 = "android.remoteinput.results";
        // virtual: java.lang.Object.equals -> boolean
        result = java.lang.Object.equals(v3, v4);
        v3 = result;
        if (v3 != null) goto L_004c;
        return v1;
        v1 = 0;
        // virtual: android.content.ClipData.getItemAt -> android.content.ClipData$Item
        result = android.content.ClipData.getItemAt(v0, v1);
        v1 = result;
        // virtual: android.content.ClipData$Item.getIntent -> android.content.Intent
        result = android.content.ClipData$Item.getIntent(v1);
        v1 = result;
        return v1;
    }

    public static java.util.Map getDataResultsFromIntent(android.content.Intent p0, java.lang.String p1) {
        v10 = p0;
        v11 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001e;
        // static: android.app.RemoteInput.getDataResultsFromIntent -> java.util.Map
        result = android.app.RemoteInput.getDataResultsFromIntent(v10, v11);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        v2 = 0;
        if (v0 < v1) goto L_00e8;
        // static: androidx.core.app.RemoteInput.getClipDataIntentFromIntent -> android.content.Intent
        result = androidx.core.app.RemoteInput.getClipDataIntentFromIntent(v10);
        v0 = result;
        if (v0 != null) goto L_003a;
        return v2;
        v1 = new java.util.HashMap();
        v1 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v1);
        // virtual: android.content.Intent.getExtras -> android.os.Bundle
        result = android.content.Intent.getExtras(v0);
        v3 = result;
        // virtual: android.os.Bundle.keySet -> java.util.Set
        result = android.os.Bundle.keySet(v3);
        v4 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v4);
        v4 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v4);
        v5 = result;
        if (v5 == null) goto L_00d6;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v4);
        v5 = result;
        v5 = (java.lang.String) v0;
        v6 = "android.remoteinput.dataTypeResultsData";
        // virtual: java.lang.String.startsWith -> boolean
        result = java.lang.String.startsWith(v5, v6);
        v7 = result;
        if (v7 == null) goto L_00d4;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v6);
        v6 = result;
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v5, v6);
        v6 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v6);
        v7 = result;
        if (v7 == null) goto L_00a4;
        goto L_005c;
        // virtual: android.content.Intent.getBundleExtra -> android.os.Bundle
        result = android.content.Intent.getBundleExtra(v0, v5);
        v7 = result;
        // virtual: android.os.Bundle.getString -> java.lang.String
        result = android.os.Bundle.getString(v7, v11);
        v8 = result;
        if (v8 == null) goto L_005c;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v8);
        v9 = result;
        if (v9 == null) goto L_00c6;
        goto L_005c;
        // static: android.net.Uri.parse -> android.net.Uri
        result = android.net.Uri.parse(v8);
        v9 = result;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v6, v9);
        goto L_005c;
        // interface: java.util.Map.isEmpty -> boolean
        result = java.util.Map.isEmpty(v1);
        v4 = result;
        if (v4 == null) goto L_00e4;
        goto L_00e6;
        v2 = v1;
        return v2;
        v0 = "RemoteInput";
        v1 = "RemoteInput is only supported from API Level 16";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v1);
        return v2;
    }

    private static java.lang.String getExtraResultsKeyForData(java.lang.String p0) {
        v2 = p0;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = "android.remoteinput.dataTypeResultsData";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

    public static android.os.Bundle getResultsFromIntent(android.content.Intent p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_001a;
        // static: android.app.RemoteInput.getResultsFromIntent -> android.os.Bundle
        result = android.app.RemoteInput.getResultsFromIntent(v3);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        v2 = 0;
        if (v0 < v1) goto L_0052;
        // static: androidx.core.app.RemoteInput.getClipDataIntentFromIntent -> android.content.Intent
        result = androidx.core.app.RemoteInput.getClipDataIntentFromIntent(v3);
        v0 = result;
        if (v0 != null) goto L_0036;
        return v2;
        // virtual: android.content.Intent.getExtras -> android.os.Bundle
        result = android.content.Intent.getExtras(v0);
        v1 = result;
        v2 = "android.remoteinput.resultsData";
        // virtual: android.os.Bundle.getParcelable -> android.os.Parcelable
        result = android.os.Bundle.getParcelable(v1, v2);
        v1 = result;
        v1 = (android.os.Bundle) v0;
        return v1;
        v0 = "RemoteInput";
        v1 = "RemoteInput is only supported from API Level 16";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v0, v1);
        return v2;
    }

    public void setCheckedIconEnabled(boolean p0) {
        v1 = this;
        v0 = v1.mAllowFreeFormTextInput; // boolean
        return v0;
    }

    public void setCheckedIconEnabledResource(int p0) {
        v1 = this;
        v0 = v1.mAllowedDataTypes; // java.util.Set
        return v0;
    }

    public void setCheckedIconResource(int p0) {
        v1 = this;
        v0 = v1.mChoices; // java.lang.CharSequence[]
        return v0;
    }

    public void setChipBackgroundColorResource(int p0) {
        v1 = this;
        v0 = v1.mExtras; // android.os.Bundle
        return v0;
    }

    public void setChipCornerRadius(float p0) {
        v1 = this;
        v0 = v1.mLabel; // java.lang.CharSequence
        return v0;
    }

    public void setChipCornerRadiusResource(int p0) {
        v1 = this;
        v0 = v1.mResultKey; // java.lang.String
        return v0;
    }

    public void setChipEndPadding(float p0) {
        v1 = this;
        // virtual: androidx.core.app.RemoteInput.getAllowFreeFormInput -> boolean
        result = androidx.core.app.RemoteInput.getAllowFreeFormInput(v1);
        v0 = result;
        if (v0 != null) goto L_004e;
        // virtual: androidx.core.app.RemoteInput.getChoices -> java.lang.CharSequence[]
        result = androidx.core.app.RemoteInput.getChoices(v1);
        v0 = result;
        if (v0 == null) goto L_002a;
        // virtual: androidx.core.app.RemoteInput.getChoices -> java.lang.CharSequence[]
        result = androidx.core.app.RemoteInput.getChoices(v1);
        v0 = result;
        v0 = v0.length;
        if (v0 != null) goto L_004e;
        // virtual: androidx.core.app.RemoteInput.getAllowedDataTypes -> java.util.Set
        result = androidx.core.app.RemoteInput.getAllowedDataTypes(v1);
        v0 = result;
        if (v0 == null) goto L_004e;
        // virtual: androidx.core.app.RemoteInput.getAllowedDataTypes -> java.util.Set
        result = androidx.core.app.RemoteInput.getAllowedDataTypes(v1);
        v0 = result;
        // interface: java.util.Set.isEmpty -> boolean
        result = java.util.Set.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_004e;
        v0 = 1;
        goto L_0050;
        v0 = 0;
        return v0;
    }

}
