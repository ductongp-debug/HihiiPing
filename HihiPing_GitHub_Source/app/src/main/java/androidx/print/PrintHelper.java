package androidx.print;

// Decompiled from: Landroidx/print/PrintHelper;
public final class PrintHelper {

    // --- Static Fields ---
    public static final int COLOR_MODE_COLOR;
    public static final int COLOR_MODE_MONOCHROME;
    static final boolean IS_MIN_MARGINS_HANDLING_CORRECT;
    private static java.lang.String LOG_TAG;
    private static final int MAX_PRINT_SIZE;
    public static final int ORIENTATION_LANDSCAPE;
    public static final int ORIENTATION_PORTRAIT;
    static final boolean PRINT_ACTIVITY_RESPECTS_ORIENTATION;
    public static final int SCALE_MODE_FILL;
    public static final int SCALE_MODE_FIT;

    // --- Instance Fields ---
     int mColorMode;
    final android.content.Context mContext;
     android.graphics.BitmapFactory$Options mDecodeOptions;
    final java.lang.Object mLock;
     int mOrientation;
     int mScaleMode;

    static {
        v0 = "PrintHelper";
        androidx.print.PrintHelper.LOG_TAG = v0; // static java.lang.String
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 23;
        v3 = 1;
        v4 = 20;
        if (v0 < v4) goto L_002c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        if (v0 <= v2) goto L_0028;
        goto L_002c;
        v0 = 0;
        goto L_002e;
        v0 = 1;
        androidx.print.PrintHelper.PRINT_ACTIVITY_RESPECTS_ORIENTATION = v0; // static boolean
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        if (v0 == v2) goto L_003c;
        v1 = 1;
        androidx.print.PrintHelper.IS_MIN_MARGINS_HANDLING_CORRECT = v1; // static boolean
        return;
    }

    public void PrintHelper(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 0;
        v1.mDecodeOptions = v0; // android.graphics.BitmapFactory$Options
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v1.mLock = v0; // java.lang.Object
        v0 = 2;
        v1.mScaleMode = v0; // int
        v1.mColorMode = v0; // int
        v0 = 1;
        v1.mOrientation = v0; // int
        v1.mContext = v2; // android.content.Context
        return;
    }

    static android.graphics.Bitmap convertBitmapForColorMode(android.graphics.Bitmap p0, int p1) {
        v6 = p0;
        v7 = p1;
        v0 = 1;
        if (v7 == v0) goto L_0010;
        return v6;
        // virtual: android.graphics.Bitmap.getWidth -> int
        result = android.graphics.Bitmap.getWidth(v6);
        v0 = result;
        // virtual: android.graphics.Bitmap.getHeight -> int
        result = android.graphics.Bitmap.getHeight(v6);
        v1 = result;
        v2 = android.graphics.Bitmap$Config.ARGB_8888; // static android.graphics.Bitmap$Config
        // static: android.graphics.Bitmap.createBitmap -> android.graphics.Bitmap
        result = android.graphics.Bitmap.createBitmap(v0, v1, v2);
        v0 = result;
        v1 = new android.graphics.Canvas();
        v1 = /* new android.graphics.Canvas(v0); */ android.graphics.Canvas.<init>(v1, v0);
        v2 = new android.graphics.Paint();
        v2 = /* new android.graphics.Paint(); */ android.graphics.Paint.<init>(v2);
        v3 = new android.graphics.ColorMatrix();
        v3 = /* new android.graphics.ColorMatrix(); */ android.graphics.ColorMatrix.<init>(v3);
        v4 = 0;
        android.graphics.ColorMatrix.setSaturation(v3, v4);
        v5 = new android.graphics.ColorMatrixColorFilter();
        v5 = /* new android.graphics.ColorMatrixColorFilter(v3); */ android.graphics.ColorMatrixColorFilter.<init>(v5, v3);
        // virtual: android.graphics.Paint.setColorFilter -> android.graphics.ColorFilter
        result = android.graphics.Paint.setColorFilter(v2, v5);
        android.graphics.Canvas.drawBitmap(v1, v6, v4, v4, v2);
        v4 = 0;
        android.graphics.Canvas.setBitmap(v1, v4);
        return v0;
    }

    private static android.print.PrintAttributes$Builder copyAttributes(android.print.PrintAttributes p0) {
        v3 = p0;
        v0 = new android.print.PrintAttributes$Builder();
        v0 = /* new android.print.PrintAttributes$Builder(); */ android.print.PrintAttributes$Builder.<init>(v0);
        // virtual: android.print.PrintAttributes.getMediaSize -> android.print.PrintAttributes$MediaSize
        result = android.print.PrintAttributes.getMediaSize(v3);
        v1 = result;
        // virtual: android.print.PrintAttributes$Builder.setMediaSize -> android.print.PrintAttributes$Builder
        result = android.print.PrintAttributes$Builder.setMediaSize(v0, v1);
        v0 = result;
        // virtual: android.print.PrintAttributes.getResolution -> android.print.PrintAttributes$Resolution
        result = android.print.PrintAttributes.getResolution(v3);
        v1 = result;
        // virtual: android.print.PrintAttributes$Builder.setResolution -> android.print.PrintAttributes$Builder
        result = android.print.PrintAttributes$Builder.setResolution(v0, v1);
        v0 = result;
        // virtual: android.print.PrintAttributes.getMinMargins -> android.print.PrintAttributes$Margins
        result = android.print.PrintAttributes.getMinMargins(v3);
        v1 = result;
        // virtual: android.print.PrintAttributes$Builder.setMinMargins -> android.print.PrintAttributes$Builder
        result = android.print.PrintAttributes$Builder.setMinMargins(v0, v1);
        v0 = result;
        // virtual: android.print.PrintAttributes.getColorMode -> int
        result = android.print.PrintAttributes.getColorMode(v3);
        v1 = result;
        if (v1 == null) goto L_0058;
        // virtual: android.print.PrintAttributes.getColorMode -> int
        result = android.print.PrintAttributes.getColorMode(v3);
        v1 = result;
        // virtual: android.print.PrintAttributes$Builder.setColorMode -> android.print.PrintAttributes$Builder
        result = android.print.PrintAttributes$Builder.setColorMode(v0, v1);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 23;
        if (v1 < v2) goto L_007e;
        // virtual: android.print.PrintAttributes.getDuplexMode -> int
        result = android.print.PrintAttributes.getDuplexMode(v3);
        v1 = result;
        if (v1 == null) goto L_007e;
        // virtual: android.print.PrintAttributes.getDuplexMode -> int
        result = android.print.PrintAttributes.getDuplexMode(v3);
        v1 = result;
        // virtual: android.print.PrintAttributes$Builder.setDuplexMode -> android.print.PrintAttributes$Builder
        result = android.print.PrintAttributes$Builder.setDuplexMode(v0, v1);
        return v0;
    }

    static android.graphics.Matrix getMatrix(int p0, int p1, android.graphics.RectF p2, int p3) {
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        v0 = new android.graphics.Matrix();
        v0 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v0);
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v8);
        v1 = result;
        v2 = (float) v6;
        v1 /= v2;
        v2 = 2;
        if (v9 != v2) goto L_0042;
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v8);
        v2 = result;
        v3 = (float) v7;
        v2 /= v3;
        // static: java.lang.Math.max -> float
        result = java.lang.Math.max(v1, v2);
        v1 = result;
        goto L_0056;
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v8);
        v2 = result;
        v3 = (float) v7;
        v2 /= v3;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v1, v2);
        v1 = result;
        // virtual: android.graphics.Matrix.postScale -> boolean
        result = android.graphics.Matrix.postScale(v0, v1, v1);
        // virtual: android.graphics.RectF.width -> float
        result = android.graphics.RectF.width(v8);
        v2 = result;
        v3 = (float) v6;
        v3 = v3 * v1;
        v2 -= v3;
        v3 = 2.0f; // 0x40000000
        v2 /= v3;
        // virtual: android.graphics.RectF.height -> float
        result = android.graphics.RectF.height(v8);
        v4 = result;
        v5 = (float) v7;
        v5 = v5 * v1;
        v4 -= v5;
        v4 /= v3;
        // virtual: android.graphics.Matrix.postTranslate -> boolean
        result = android.graphics.Matrix.postTranslate(v0, v2, v4);
        return v0;
    }

    static boolean isPortrait(android.graphics.Bitmap p0) {
        v2 = p0;
        // virtual: android.graphics.Bitmap.getWidth -> int
        result = android.graphics.Bitmap.getWidth(v2);
        v0 = result;
        // virtual: android.graphics.Bitmap.getHeight -> int
        result = android.graphics.Bitmap.getHeight(v2);
        v1 = result;
        if (v0 > v1) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    private android.graphics.Bitmap loadBitmap(android.net.Uri p0, android.graphics.BitmapFactory$Options p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = "close fail ";
        v1 = "PrintHelper";
        if (v6 == null) goto L_0070;
        v2 = v5.mContext; // android.content.Context
        if (v2 == null) goto L_0070;
        v3 = 0;
        // virtual: android.content.Context.getContentResolver -> android.content.ContentResolver
        result = android.content.Context.getContentResolver(v2);
        v2 = result;
        // virtual: android.content.ContentResolver.openInputStream -> java.io.InputStream
        result = android.content.ContentResolver.openInputStream(v2, v6);
        v2 = result;
        v3 = v2;
        v2 = 0;
        // static: android.graphics.BitmapFactory.decodeStream -> android.graphics.Bitmap
        result = android.graphics.BitmapFactory.decodeStream(v3, v2, v7);
        v2 = result;
        if (v3 == null) goto L_0056;
        java.io.InputStream.close(v3);
        goto L_0056;
        v4 = exception;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v0, v4);
        return v2;
        v2 = exception;
        if (v3 == null) goto L_006e;
        java.io.InputStream.close(v3);
        goto L_006e;
        v4 = exception;
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v1, v0, v4);
        throw v2;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "bad argument to loadBitmap";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public static boolean systemSupportsPrint() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public void method_28588() {
        v1 = this;
        v0 = v1.mColorMode; // int
        return v0;
    }

    public void method_28590() {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001c;
        v0 = v2.mOrientation; // int
        if (v0 != null) goto L_001c;
        v0 = 1;
        return v0;
        v0 = v2.mOrientation; // int
        return v0;
    }

    public void method_28591() {
        v1 = this;
        v0 = v1.mScaleMode; // int
        return v0;
    }

     void method_28594() {
        v10 = this;
        v11 = v16;
        if (v11 == null) goto L_00da;
        v0 = v10.mContext; // android.content.Context
        if (v0 == null) goto L_00da;
        v0 = new android.graphics.BitmapFactory$Options();
        v0 = /* new android.graphics.BitmapFactory$Options(); */ android.graphics.BitmapFactory$Options.<init>(v0);
        v1 = 1;
        v0.inJustDecodeBounds = v1; // boolean
        // direct: androidx.print.PrintHelper.loadBitmap -> android.graphics.Bitmap
        result = androidx.print.PrintHelper.loadBitmap(v10, v11, v0);
        v2 = v0.outWidth; // int
        v3 = v0.outHeight; // int
        v4 = 0;
        if (v2 <= 0) goto L_00d8;
        if (v3 > 0) goto L_003e;
        goto L_00d8;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v2, v3);
        v5 = result;
        v6 = 1;
        v7 = 3500;
        if (v5 <= v7) goto L_005a;
        v5 = v5 >>> 1;
        v6 = v6 << 1;
        goto L_0048;
        if (v6 <= 0) goto L_00d6;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v2, v3);
        v7 = result;
        v7 /= v6;
        if (v7 > 0) goto L_006e;
        goto L_00d6;
        v7 = v10.mLock; // java.lang.Object
        synchronized (v7) {
        v8 = new android.graphics.BitmapFactory$Options();
        v8 = /* new android.graphics.BitmapFactory$Options(); */ android.graphics.BitmapFactory$Options.<init>(v8);
        v10.mDecodeOptions = v8; // android.graphics.BitmapFactory$Options
        v8.inMutable = v1; // boolean
        v1 = v10.mDecodeOptions; // android.graphics.BitmapFactory$Options
        v1.inSampleSize = v6; // int
        v1 = v10.mDecodeOptions; // android.graphics.BitmapFactory$Options
        } // end synchronized v7
        // direct: androidx.print.PrintHelper.loadBitmap -> android.graphics.Bitmap
        result = androidx.print.PrintHelper.loadBitmap(v10, v11, v1);
        v7 = result;
        v8 = v10.mLock; // java.lang.Object
        synchronized (v8) {
        v10.mDecodeOptions = v4; // android.graphics.BitmapFactory$Options
        } // end synchronized v8
        return v7;
        v4 = exception;
        } // end synchronized v8
        throw v4;
        v7 = exception;
        v8 = v10.mLock; // java.lang.Object
        synchronized (v8) {
        v10.mDecodeOptions = v4; // android.graphics.BitmapFactory$Options
        } // end synchronized v8
        throw v7;
        v4 = exception;
        } // end synchronized v8
        throw v4;
        v1 = exception;
        v9 = v4;
        v4 = v1;
        v1 = v9;
        } // end synchronized v7
        throw v4;
        v4 = exception;
        goto L_00ce;
        return v4;
        return v4;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "bad argument to getScaledBitmap";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public void method_28595() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        androidx.print.PrintHelper.printBitmap(v1, v2, v3, v0);
        return;
    }

    public void method_28596() {
        v10 = this;
        v11 = v18;
        v12 = v19;
        v13 = v20;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0094;
        if (v12 != null) goto L_0022;
        goto L_0094;
        v0 = v10.mContext; // android.content.Context
        v1 = "print";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.print.PrintManager) v0;
        // static: androidx.print.PrintHelper.isPortrait -> boolean
        result = androidx.print.PrintHelper.isPortrait(v12);
        v1 = result;
        if (v1 == null) goto L_004a;
        v1 = android.print.PrintAttributes$MediaSize.UNKNOWN_PORTRAIT; // static android.print.PrintAttributes$MediaSize
        goto L_004e;
        v1 = android.print.PrintAttributes$MediaSize.UNKNOWN_LANDSCAPE; // static android.print.PrintAttributes$MediaSize
        v2 = new android.print.PrintAttributes$Builder();
        v2 = /* new android.print.PrintAttributes$Builder(); */ android.print.PrintAttributes$Builder.<init>(v2);
        // virtual: android.print.PrintAttributes$Builder.setMediaSize -> android.print.PrintAttributes$Builder
        result = android.print.PrintAttributes$Builder.setMediaSize(v2, v1);
        v2 = result;
        v3 = v10.mColorMode; // int
        // virtual: android.print.PrintAttributes$Builder.setColorMode -> android.print.PrintAttributes$Builder
        result = android.print.PrintAttributes$Builder.setColorMode(v2, v3);
        v2 = result;
        // virtual: android.print.PrintAttributes$Builder.build -> android.print.PrintAttributes
        result = android.print.PrintAttributes$Builder.build(v2);
        v2 = result;
        v9 = new androidx.print.PrintHelper$PrintBitmapAdapter();
        v6 = v10.mScaleMode; // int
        v3 = v9;
        v4 = v10;
        v5 = v11;
        v7 = v12;
        v8 = v13;
        androidx.print.PrintHelper$PrintBitmapAdapter.<init>(v3, v4, v5, v6, v7, v8);
        // virtual: android.print.PrintManager.print -> android.print.PrintJob
        result = android.print.PrintManager.print(v0, v11, v9, v2);
        return;
        return;
    }

    public void method_28597() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        androidx.print.PrintHelper.printBitmap(v1, v2, v3, v0);
        return;
    }

    public void method_28598() {
        v8 = this;
        v9 = v16;
        v10 = v17;
        v11 = v18;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 >= v1) goto L_001e;
        return;
        v0 = new androidx.print.PrintHelper$PrintUriAdapter();
        v7 = v8.mScaleMode; // int
        v2 = v0;
        v3 = v8;
        v4 = v9;
        v5 = v10;
        v6 = v11;
        androidx.print.PrintHelper$PrintUriAdapter.<init>(v2, v3, v4, v5, v6, v7);
        v1 = v8.mContext; // android.content.Context
        v2 = "print";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v1, v2);
        v1 = result;
        v1 = (android.print.PrintManager) v0;
        v2 = new android.print.PrintAttributes$Builder();
        v2 = /* new android.print.PrintAttributes$Builder(); */ android.print.PrintAttributes$Builder.<init>(v2);
        v3 = v8.mColorMode; // int
        // virtual: android.print.PrintAttributes$Builder.setColorMode -> android.print.PrintAttributes$Builder
        result = android.print.PrintAttributes$Builder.setColorMode(v2, v3);
        v3 = v8.mOrientation; // int
        v4 = 1;
        if (v3 == v4) goto L_0082;
        if (v3 != null) goto L_0070;
        goto L_0082;
        v4 = 2;
        if (v3 != v4) goto L_008c;
        v3 = android.print.PrintAttributes$MediaSize.UNKNOWN_PORTRAIT; // static android.print.PrintAttributes$MediaSize
        // virtual: android.print.PrintAttributes$Builder.setMediaSize -> android.print.PrintAttributes$Builder
        result = android.print.PrintAttributes$Builder.setMediaSize(v2, v3);
        goto L_008c;
        v3 = android.print.PrintAttributes$MediaSize.UNKNOWN_LANDSCAPE; // static android.print.PrintAttributes$MediaSize
        // virtual: android.print.PrintAttributes$Builder.setMediaSize -> android.print.PrintAttributes$Builder
        result = android.print.PrintAttributes$Builder.setMediaSize(v2, v3);
        // virtual: android.print.PrintAttributes$Builder.build -> android.print.PrintAttributes
        result = android.print.PrintAttributes$Builder.build(v2);
        v3 = result;
        // virtual: android.print.PrintManager.print -> android.print.PrintJob
        result = android.print.PrintManager.print(v1, v9, v0, v3);
        return;
    }

    public void method_28599() {
        v0 = this;
        v1 = v6;
        v0.mColorMode = v1; // int
        return;
    }

    public void method_28600() {
        v0 = this;
        v1 = v6;
        v0.mOrientation = v1; // int
        return;
    }

    public void method_28601() {
        v0 = this;
        v1 = v6;
        v0.mScaleMode = v1; // int
        return;
    }

     void method_28603() {
        v12 = this;
        v13 = v23;
        v14 = v24;
        v15 = v25;
        v16 = v26;
        v17 = v27;
        v18 = v28;
        v0 = androidx.print.PrintHelper.IS_MIN_MARGINS_HANDLING_CORRECT; // static boolean
        v1 = 0;
        if (v0 == null) goto L_002a;
        v0 = v13;
        goto L_004c;
        // static: androidx.print.PrintHelper.copyAttributes -> android.print.PrintAttributes$Builder
        result = androidx.print.PrintHelper.copyAttributes(v13);
        v0 = result;
        v2 = new android.print.PrintAttributes$Margins();
        v2 = /* new android.print.PrintAttributes$Margins(v1, v1, v1, v1); */ android.print.PrintAttributes$Margins.<init>(v2, v1, v1, v1, v1);
        // virtual: android.print.PrintAttributes$Builder.setMinMargins -> android.print.PrintAttributes$Builder
        result = android.print.PrintAttributes$Builder.setMinMargins(v0, v2);
        v0 = result;
        // virtual: android.print.PrintAttributes$Builder.build -> android.print.PrintAttributes
        result = android.print.PrintAttributes$Builder.build(v0);
        v0 = result;
        v11 = new androidx.print.PrintHelper$1();
        v2 = v11;
        v3 = v12;
        v4 = v17;
        v5 = v0;
        v6 = v15;
        v7 = v13;
        v8 = v14;
        v9 = v16;
        v10 = v18;
        androidx.print.PrintHelper$1.<init>(v2, v3, v4, v5, v6, v7, v8, v9, v10);
        v1 = new java.lang.Void[v1];
        // virtual: androidx.print.PrintHelper$1.execute -> android.os.AsyncTask
        result = androidx.print.PrintHelper$1.execute(v11, v1);
        return;
    }

}
