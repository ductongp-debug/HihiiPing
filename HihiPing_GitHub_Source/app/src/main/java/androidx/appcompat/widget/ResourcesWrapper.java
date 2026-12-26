package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ResourcesWrapper;
 class ResourcesWrapper extends android.content.res.Resources {


    // --- Instance Fields ---
    private final android.content.res.Resources mResources;

    public void ResourcesWrapper(android.content.res.Resources p0) {
        v3 = this;
        v4 = p0;
        // virtual: android.content.res.Resources.getAssets -> android.content.res.AssetManager
        result = android.content.res.Resources.getAssets(v4);
        v0 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v4);
        v1 = result;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v4);
        v2 = result;
        v3 = /* new android.content.res.Resources(v0, v1, v2); */ android.content.res.Resources.<init>(v3, v0, v1, v2);
        v3.mResources = v4; // android.content.res.Resources
        return;
    }

    public void assignPositionFromScrapList() {
        v1 = this;
        v2 = v7;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getAnimation -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getAnimation(v0, v2);
        v0 = result;
        return v0;
    }

    public void assignPositionFromScrapList(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getBoolean -> boolean
        result = android.content.res.Resources.getBoolean(v0, v2);
        v0 = result;
        return v0;
    }

    public boolean hasMore(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getColor -> int
        result = android.content.res.Resources.getColor(v0, v2);
        v0 = result;
        return v0;
    }

    public void log() {
        v1 = this;
        v2 = v7;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getColorStateList -> android.content.res.ColorStateList
        result = android.content.res.Resources.getColorStateList(v0, v2);
        v0 = result;
        return v0;
    }

    public android.view.View next(androidx.recyclerview.widget.RecyclerView$Recycler p0) {
        v1 = this;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v0);
        v0 = result;
        return v0;
    }

    public android.view.View nextViewFromScrapList() {
        v1 = this;
        v2 = v7;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getDimension -> float
        result = android.content.res.Resources.getDimension(v0, v2);
        v0 = result;
        return v0;
    }

    public android.view.View nextViewInLimitedList(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getDimensionPixelOffset -> int
        result = android.content.res.Resources.getDimensionPixelOffset(v0, v2);
        v0 = result;
        return v0;
    }

    public void ResourcesWrapper() {
        v1 = this;
        v2 = v7;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v2);
        v0 = result;
        return v0;
    }

    public androidx.recyclerview.widget.LinearLayoutManager$SavedState createFromParcel(android.os.Parcel p0) {
        v1 = this;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v0);
        v0 = result;
        return v0;
    }

    public java.lang.Object createFromParcel(android.os.Parcel p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawable(v0, v2);
        v0 = result;
        return v0;
    }

    public androidx.recyclerview.widget.LinearLayoutManager$SavedState[] newArray(int p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawable(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public java.lang.Object[] newArray(int p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getDrawableForDensity -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawableForDensity(v0, v2, v3);
        v0 = result;
        return v0;
    }

    static {
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getDrawableForDensity -> android.graphics.drawable.Drawable
        result = android.content.res.Resources.getDrawableForDensity(v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void ResourcesWrapper() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getFraction -> float
        result = android.content.res.Resources.getFraction(v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void ResourcesWrapper(android.os.Parcel p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getIdentifier -> int
        result = android.content.res.Resources.getIdentifier(v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void ResourcesWrapper(androidx.recyclerview.widget.LinearLayoutManager$SavedState p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getIntArray -> int[]
        result = android.content.res.Resources.getIntArray(v0, v2);
        v0 = result;
        return v0;
    }

    public int describeContents() {
        v1 = this;
        v2 = v7;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getInteger -> int
        result = android.content.res.Resources.getInteger(v0, v2);
        v0 = result;
        return v0;
    }

    public boolean hasValidAnchor() {
        v1 = this;
        v2 = v7;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getLayout -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getLayout(v0, v2);
        v0 = result;
        return v0;
    }

    public void invalidateAnchor() {
        v1 = this;
        v2 = v7;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getMovie -> android.graphics.Movie
        result = android.content.res.Resources.getMovie(v0, v2);
        v0 = result;
        return v0;
    }

    public void writeToParcel(android.os.Parcel p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getQuantityString -> java.lang.String
        result = android.content.res.Resources.getQuantityString(v0, v2, v3);
        v0 = result;
        return v0;
    }

    static {
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getQuantityString -> java.lang.String
        result = android.content.res.Resources.getQuantityString(v0, v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void ResourcesWrapper(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getQuantityText -> java.lang.CharSequence
        result = android.content.res.Resources.getQuantityText(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void ResourcesWrapper(android.content.Context p0, int p1, boolean p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getResourceEntryName -> java.lang.String
        result = android.content.res.Resources.getResourceEntryName(v0, v2);
        v0 = result;
        return v0;
    }

    public void ResourcesWrapper(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getResourceName -> java.lang.String
        result = android.content.res.Resources.getResourceName(v0, v2);
        v0 = result;
        return v0;
    }

    public void addDisappearingView(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getResourcePackageName -> java.lang.String
        result = android.content.res.Resources.getResourcePackageName(v0, v2);
        v0 = result;
        return v0;
    }

    public void addDisappearingView(android.view.View p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getResourceTypeName -> java.lang.String
        result = android.content.res.Resources.getResourceTypeName(v0, v2);
        v0 = result;
        return v0;
    }

    public void addView(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v0, v2);
        v0 = result;
        return v0;
    }

    public void addView(android.view.View p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void assertNotInLayoutOrScroll(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getStringArray -> java.lang.String[]
        result = android.content.res.Resources.getStringArray(v0, v2);
        v0 = result;
        return v0;
    }

    public boolean canScrollHorizontally() {
        v1 = this;
        v2 = v7;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getText -> java.lang.CharSequence
        result = android.content.res.Resources.getText(v0, v2);
        v0 = result;
        return v0;
    }

    public boolean canScrollVertically() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getText -> java.lang.CharSequence
        result = android.content.res.Resources.getText(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void collectAdjacentPrefetchPositions(int p0, int p1, androidx.recyclerview.widget.RecyclerView$State p2, androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getTextArray -> java.lang.CharSequence[]
        result = android.content.res.Resources.getTextArray(v0, v2);
        v0 = result;
        return v0;
    }

    public void collectInitialPrefetchPositions(int p0, androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = v11;
        v0 = v1.mResources; // android.content.res.Resources
        android.content.res.Resources.getValue(v0, v2, v3, v4);
        return;
    }

    public void collectPrefetchPositionsForLayoutState(androidx.recyclerview.widget.RecyclerView$State p0, androidx.recyclerview.widget.LinearLayoutManager$LayoutState p1, androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = v1.mResources; // android.content.res.Resources
        android.content.res.Resources.getValue(v0, v2, v3, v4);
        return;
    }

    public int computeHorizontalScrollExtent(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v2 = p0;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mResources; // android.content.res.Resources
        android.content.res.Resources.getValueForDensity(v0, v2, v3, v4, v5);
        return;
    }

    public int computeHorizontalScrollOffset(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.getXml -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getXml(v0, v2);
        v0 = result;
        return v0;
    }

    public int computeHorizontalScrollRange(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.obtainAttributes -> android.content.res.TypedArray
        result = android.content.res.Resources.obtainAttributes(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public int computeScrollExtent(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.obtainTypedArray -> android.content.res.TypedArray
        result = android.content.res.Resources.obtainTypedArray(v0, v2);
        v0 = result;
        return v0;
    }

    public int computeScrollOffset(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.openRawResource -> java.io.InputStream
        result = android.content.res.Resources.openRawResource(v0, v2);
        v0 = result;
        return v0;
    }

    public int computeScrollRange(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.openRawResource -> java.io.InputStream
        result = android.content.res.Resources.openRawResource(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public android.graphics.PointF computeScrollVectorForPosition(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mResources; // android.content.res.Resources
        // virtual: android.content.res.Resources.openRawResourceFd -> android.content.res.AssetFileDescriptor
        result = android.content.res.Resources.openRawResourceFd(v0, v2);
        v0 = result;
        return v0;
    }

    public int computeVerticalScrollExtent(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        v0 = v1.mResources; // android.content.res.Resources
        android.content.res.Resources.parseBundleExtra(v0, v2, v3, v4);
        return;
    }

    public int computeVerticalScrollOffset(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mResources; // android.content.res.Resources
        android.content.res.Resources.parseBundleExtras(v0, v2, v3);
        return;
    }

    public int computeVerticalScrollRange(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        android.content.res.Resources.updateConfiguration(v1, v2, v3);
        v0 = v1.mResources; // android.content.res.Resources
        if (v0 == null) goto L_0020;
        android.content.res.Resources.updateConfiguration(v0, v2, v3);
        return;
    }

}
