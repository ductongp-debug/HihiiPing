package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/SearchView;
public class SearchView extends androidx.appcompat.widget.LinearLayoutCompat implements androidx.appcompat.view.CollapsibleActionView {

    // --- Static Fields ---
    static final boolean DBG;
    static final androidx.appcompat.widget.SearchView$AutoCompleteTextViewReflector HIDDEN_METHOD_INVOKER;
    private static java.lang.String IME_OPTION_NO_MICROPHONE;
    static java.lang.String LOG_TAG;

    // --- Instance Fields ---
    private android.os.Bundle mAppSearchData;
    private boolean mClearingFocus;
    final android.widget.ImageView mCloseButton;
    private final android.widget.ImageView mCollapsedIcon;
    private int mCollapsedImeOptions;
    private final java.lang.CharSequence mDefaultQueryHint;
    private final android.view.View mDropDownAnchor;
    private boolean mExpandedInActionView;
    final android.widget.ImageView mGoButton;
    private boolean mIconified;
    private boolean mIconifiedByDefault;
    private int mMaxWidth;
    private java.lang.CharSequence mOldQueryText;
    private final android.view.View$OnClickListener mOnClickListener;
    private androidx.appcompat.widget.SearchView$OnCloseListener mOnCloseListener;
    private final android.widget.TextView$OnEditorActionListener mOnEditorActionListener;
    private final android.widget.AdapterView$OnItemClickListener mOnItemClickListener;
    private final android.widget.AdapterView$OnItemSelectedListener mOnItemSelectedListener;
    private androidx.appcompat.widget.SearchView$OnQueryTextListener mOnQueryChangeListener;
     android.view.View$OnFocusChangeListener mOnQueryTextFocusChangeListener;
    private android.view.View$OnClickListener mOnSearchClickListener;
    private androidx.appcompat.widget.SearchView$OnSuggestionListener mOnSuggestionListener;
    private final java.util.WeakHashMap mOutsideDrawablesCache;
    private java.lang.CharSequence mQueryHint;
    private boolean mQueryRefinement;
    private java.lang.Runnable mReleaseCursorRunnable;
    final android.widget.ImageView mSearchButton;
    private final android.view.View mSearchEditFrame;
    private final android.graphics.drawable.Drawable mSearchHintIcon;
    private final android.view.View mSearchPlate;
    final androidx.appcompat.widget.SearchView$SearchAutoComplete mSearchSrcTextView;
    private android.graphics.Rect mSearchSrcTextViewBounds;
    private android.graphics.Rect mSearchSrtTextViewBoundsExpanded;
     android.app.SearchableInfo mSearchable;
    private final android.view.View mSubmitArea;
    private boolean mSubmitButtonEnabled;
    private final int mSuggestionCommitIconResId;
    private final int mSuggestionRowLayout;
     androidx.cursoradapter.widget.CursorAdapter mSuggestionsAdapter;
    private int[] mTemp;
    private int[] mTemp2;
     android.view.View$OnKeyListener mTextKeyListener;
    private android.text.TextWatcher mTextWatcher;
    private androidx.appcompat.widget.SearchView$UpdatableTouchDelegate mTouchDelegate;
    private final java.lang.Runnable mUpdateDrawableStateRunnable;
    private java.lang.CharSequence mUserQuery;
    private final android.content.Intent mVoiceAppSearchIntent;
    final android.widget.ImageView mVoiceButton;
    private boolean mVoiceButtonEnabled;
    private final android.content.Intent mVoiceWebSearchIntent;

    static {
        v0 = "nm";
        androidx.appcompat.widget.SearchView.IME_OPTION_NO_MICROPHONE = v0; // static java.lang.String
        v0 = "SearchView";
        androidx.appcompat.widget.SearchView.LOG_TAG = v0; // static java.lang.String
        v0 = new androidx.appcompat.widget.SearchView$AutoCompleteTextViewReflector();
        v0 = /* new androidx.appcompat.widget.SearchView$AutoCompleteTextViewReflector(); */ androidx.appcompat.widget.SearchView$AutoCompleteTextViewReflector.<init>(v0);
        androidx.appcompat.widget.SearchView.HIDDEN_METHOD_INVOKER = v0; // static androidx.appcompat.widget.SearchView$AutoCompleteTextViewReflector
        return;
    }

    public void SearchView(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.SearchView(v2, v0); */ androidx.appcompat.widget.SearchView.<init>(v1, v2, v0);
        return;
    }

    public void SearchView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.searchViewStyle; // static int
        v1 = /* new androidx.appcompat.widget.SearchView(v2, v3, v0); */ androidx.appcompat.widget.SearchView.<init>(v1, v2, v3, v0);
        return;
    }

    public void SearchView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v17 = this;
        v18 = p0;
        v19 = p1;
        v20 = p2;
        v0 = v17;
        androidx.appcompat.widget.LinearLayoutCompat.<init>(v17, v18, v19, v20);
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        v0.mSearchSrcTextViewBounds = v1; // android.graphics.Rect
        v1 = new android.graphics.Rect();
        v1 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v1);
        v0.mSearchSrtTextViewBoundsExpanded = v1; // android.graphics.Rect
        v1 = 2;
        v2 = new int[v1];
        v0.mTemp = v2; // int[]
        v1 = new int[v1];
        v0.mTemp2 = v1; // int[]
        v1 = new androidx.appcompat.widget.SearchView$1();
        v1 = /* new androidx.appcompat.widget.SearchView$1(v0); */ androidx.appcompat.widget.SearchView$1.<init>(v1, v0);
        v0.mUpdateDrawableStateRunnable = v1; // java.lang.Runnable
        v1 = new androidx.appcompat.widget.SearchView$2();
        v1 = /* new androidx.appcompat.widget.SearchView$2(v0); */ androidx.appcompat.widget.SearchView$2.<init>(v1, v0);
        v0.mReleaseCursorRunnable = v1; // java.lang.Runnable
        v1 = new java.util.WeakHashMap();
        v1 = /* new java.util.WeakHashMap(); */ java.util.WeakHashMap.<init>(v1);
        v0.mOutsideDrawablesCache = v1; // java.util.WeakHashMap
        v1 = new androidx.appcompat.widget.SearchView$5();
        v1 = /* new androidx.appcompat.widget.SearchView$5(v0); */ androidx.appcompat.widget.SearchView$5.<init>(v1, v0);
        v0.mOnClickListener = v1; // android.view.View$OnClickListener
        v2 = new androidx.appcompat.widget.SearchView$6();
        v2 = /* new androidx.appcompat.widget.SearchView$6(v0); */ androidx.appcompat.widget.SearchView$6.<init>(v2, v0);
        v0.mTextKeyListener = v2; // android.view.View$OnKeyListener
        v2 = new androidx.appcompat.widget.SearchView$7();
        v2 = /* new androidx.appcompat.widget.SearchView$7(v0); */ androidx.appcompat.widget.SearchView$7.<init>(v2, v0);
        v0.mOnEditorActionListener = v2; // android.widget.TextView$OnEditorActionListener
        v3 = new androidx.appcompat.widget.SearchView$8();
        v3 = /* new androidx.appcompat.widget.SearchView$8(v0); */ androidx.appcompat.widget.SearchView$8.<init>(v3, v0);
        v0.mOnItemClickListener = v3; // android.widget.AdapterView$OnItemClickListener
        v4 = new androidx.appcompat.widget.SearchView$9();
        v4 = /* new androidx.appcompat.widget.SearchView$9(v0); */ androidx.appcompat.widget.SearchView$9.<init>(v4, v0);
        v0.mOnItemSelectedListener = v4; // android.widget.AdapterView$OnItemSelectedListener
        v5 = new androidx.appcompat.widget.SearchView$10();
        v5 = /* new androidx.appcompat.widget.SearchView$10(v0); */ androidx.appcompat.widget.SearchView$10.<init>(v5, v0);
        v0.mTextWatcher = v5; // android.text.TextWatcher
        v5 = androidx.appcompat.R$styleable.SearchView; // static int[]
        v6 = 0;
        v7 = v18;
        v8 = v19;
        v9 = v20;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v7, v8, v5, v9, v6);
        v5 = result;
        result = android.view.LayoutInflater.from(v18); // android.view.LayoutInflater
        v10 = result;
        v11 = androidx.appcompat.R$styleable.SearchView_layout; // static int
        v12 = androidx.appcompat.R$layout.abc_search_view; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v5, v11, v12);
        v11 = result;
        v12 = 1;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v10, v11, v0, v12);
        v13 = androidx.appcompat.R$id.search_src_text; // static int
        // virtual: androidx.appcompat.widget.SearchView.findViewById -> android.view.View
        result = androidx.appcompat.widget.SearchView.findViewById(v0, v13);
        v13 = result;
        v13 = (androidx.appcompat.widget.SearchView$SearchAutoComplete) v0;
        v0.mSearchSrcTextView = v13; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setSearchView(v13, v0);
        v14 = androidx.appcompat.R$id.search_edit_frame; // static int
        // virtual: androidx.appcompat.widget.SearchView.findViewById -> android.view.View
        result = androidx.appcompat.widget.SearchView.findViewById(v0, v14);
        v14 = result;
        v0.mSearchEditFrame = v14; // android.view.View
        v14 = androidx.appcompat.R$id.search_plate; // static int
        // virtual: androidx.appcompat.widget.SearchView.findViewById -> android.view.View
        result = androidx.appcompat.widget.SearchView.findViewById(v0, v14);
        v14 = result;
        v0.mSearchPlate = v14; // android.view.View
        v15 = androidx.appcompat.R$id.submit_area; // static int
        // virtual: androidx.appcompat.widget.SearchView.findViewById -> android.view.View
        result = androidx.appcompat.widget.SearchView.findViewById(v0, v15);
        v15 = result;
        v0.mSubmitArea = v15; // android.view.View
        v12 = androidx.appcompat.R$id.search_button; // static int
        // virtual: androidx.appcompat.widget.SearchView.findViewById -> android.view.View
        result = androidx.appcompat.widget.SearchView.findViewById(v0, v12);
        v12 = result;
        v12 = (android.widget.ImageView) v0;
        v0.mSearchButton = v12; // android.widget.ImageView
        v6 = androidx.appcompat.R$id.search_go_btn; // static int
        // virtual: androidx.appcompat.widget.SearchView.findViewById -> android.view.View
        result = androidx.appcompat.widget.SearchView.findViewById(v0, v6);
        v6 = result;
        v6 = (android.widget.ImageView) v0;
        v0.mGoButton = v6; // android.widget.ImageView
        v7 = androidx.appcompat.R$id.search_close_btn; // static int
        // virtual: androidx.appcompat.widget.SearchView.findViewById -> android.view.View
        result = androidx.appcompat.widget.SearchView.findViewById(v0, v7);
        v7 = result;
        v7 = (android.widget.ImageView) v0;
        v0.mCloseButton = v7; // android.widget.ImageView
        v8 = androidx.appcompat.R$id.search_voice_btn; // static int
        // virtual: androidx.appcompat.widget.SearchView.findViewById -> android.view.View
        result = androidx.appcompat.widget.SearchView.findViewById(v0, v8);
        v8 = result;
        v8 = (android.widget.ImageView) v0;
        v0.mVoiceButton = v8; // android.widget.ImageView
        v9 = androidx.appcompat.R$id.search_mag_icon; // static int
        // virtual: androidx.appcompat.widget.SearchView.findViewById -> android.view.View
        result = androidx.appcompat.widget.SearchView.findViewById(v0, v9);
        v9 = result;
        v9 = (android.widget.ImageView) v0;
        v0.mCollapsedIcon = v9; // android.widget.ImageView
        v16 = v10;
        v10 = androidx.appcompat.R$styleable.SearchView_queryBackground; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v5, v10);
        v10 = result;
        androidx.core.view.ViewCompat.setBackground(v14, v10);
        v10 = androidx.appcompat.R$styleable.SearchView_submitBackground; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v5, v10);
        v10 = result;
        androidx.core.view.ViewCompat.setBackground(v15, v10);
        v10 = androidx.appcompat.R$styleable.SearchView_searchIcon; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v5, v10);
        v10 = result;
        android.widget.ImageView.setImageDrawable(v12, v10);
        v10 = androidx.appcompat.R$styleable.SearchView_goIcon; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v5, v10);
        v10 = result;
        android.widget.ImageView.setImageDrawable(v6, v10);
        v10 = androidx.appcompat.R$styleable.SearchView_closeIcon; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v5, v10);
        v10 = result;
        android.widget.ImageView.setImageDrawable(v7, v10);
        v10 = androidx.appcompat.R$styleable.SearchView_voiceIcon; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v5, v10);
        v10 = result;
        android.widget.ImageView.setImageDrawable(v8, v10);
        v10 = androidx.appcompat.R$styleable.SearchView_searchIcon; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v5, v10);
        v10 = result;
        android.widget.ImageView.setImageDrawable(v9, v10);
        v9 = androidx.appcompat.R$styleable.SearchView_searchHintIcon; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v5, v9);
        v9 = result;
        v0.mSearchHintIcon = v9; // android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SearchView.getResources(v17); // android.content.res.Resources
        v9 = result;
        v10 = androidx.appcompat.R$string.abc_searchview_description_search; // static int
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v9, v10);
        v9 = result;
        androidx.appcompat.widget.TooltipCompat.setTooltipText(v12, v9);
        v9 = androidx.appcompat.R$styleable.SearchView_suggestionRowLayout; // static int
        v10 = androidx.appcompat.R$layout.abc_search_dropdown_item_icons_2line; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v5, v9, v10);
        v9 = result;
        v0.mSuggestionRowLayout = v9; // int
        v9 = androidx.appcompat.R$styleable.SearchView_commitIcon; // static int
        v10 = 0;
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v5, v9, v10);
        v9 = result;
        v0.mSuggestionCommitIconResId = v9; // int
        android.widget.ImageView.setOnClickListener(v12, v1);
        android.widget.ImageView.setOnClickListener(v7, v1);
        android.widget.ImageView.setOnClickListener(v6, v1);
        android.widget.ImageView.setOnClickListener(v8, v1);
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setOnClickListener(v13, v1);
        v1 = v0.mTextWatcher; // android.text.TextWatcher
        androidx.appcompat.widget.SearchView$SearchAutoComplete.addTextChangedListener(v13, v1);
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setOnEditorActionListener(v13, v2);
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setOnItemClickListener(v13, v3);
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setOnItemSelectedListener(v13, v4);
        v1 = v0.mTextKeyListener; // android.view.View$OnKeyListener
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setOnKeyListener(v13, v1);
        v1 = new androidx.appcompat.widget.SearchView$3();
        v1 = /* new androidx.appcompat.widget.SearchView$3(v0); */ androidx.appcompat.widget.SearchView$3.<init>(v1, v0);
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setOnFocusChangeListener(v13, v1);
        v1 = androidx.appcompat.R$styleable.SearchView_iconifiedByDefault; // static int
        v2 = 1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v5, v1, v2);
        v1 = result;
        androidx.appcompat.widget.SearchView.setIconifiedByDefault(v0, v1);
        v1 = androidx.appcompat.R$styleable.SearchView_android_maxWidth; // static int
        v2 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v5, v1, v2);
        v1 = result;
        if (v1 == v2) goto L_0302;
        androidx.appcompat.widget.SearchView.setMaxWidth(v0, v1);
        v3 = androidx.appcompat.R$styleable.SearchView_defaultQueryHint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v5, v3);
        v3 = result;
        v0.mDefaultQueryHint = v3; // java.lang.CharSequence
        v3 = androidx.appcompat.R$styleable.SearchView_queryHint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v5, v3);
        v3 = result;
        v0.mQueryHint = v3; // java.lang.CharSequence
        v3 = androidx.appcompat.R$styleable.SearchView_android_imeOptions; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v5, v3, v2);
        v3 = result;
        if (v3 == v2) goto L_0338;
        androidx.appcompat.widget.SearchView.setImeOptions(v0, v3);
        v4 = androidx.appcompat.R$styleable.SearchView_android_inputType; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v5, v4, v2);
        v4 = result;
        if (v4 == v2) goto L_034e;
        androidx.appcompat.widget.SearchView.setInputType(v0, v4);
        v2 = 1;
        v6 = androidx.appcompat.R$styleable.SearchView_android_focusable; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v5, v6, v2);
        v2 = result;
        androidx.appcompat.widget.SearchView.setFocusable(v0, v2);
        androidx.appcompat.widget.TintTypedArray.recycle(v5);
        v6 = new android.content.Intent();
        v7 = "android.speech.action.WEB_SEARCH";
        v6 = /* new android.content.Intent(v7); */ android.content.Intent.<init>(v6, v7);
        v0.mVoiceWebSearchIntent = v6; // android.content.Intent
        v7 = 2.524354896707238e-29f; // 0x10000000
        // virtual: android.content.Intent.addFlags -> android.content.Intent
        result = android.content.Intent.addFlags(v6, v7);
        v8 = "android.speech.extra.LANGUAGE_MODEL";
        v9 = "web_search";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v6, v8, v9);
        v6 = new android.content.Intent();
        v8 = "android.speech.action.RECOGNIZE_SPEECH";
        v6 = /* new android.content.Intent(v8); */ android.content.Intent.<init>(v6, v8);
        v0.mVoiceAppSearchIntent = v6; // android.content.Intent
        // virtual: android.content.Intent.addFlags -> android.content.Intent
        result = android.content.Intent.addFlags(v6, v7);
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getDropDownAnchor -> int
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getDropDownAnchor(v13);
        v6 = result;
        // virtual: androidx.appcompat.widget.SearchView.findViewById -> android.view.View
        result = androidx.appcompat.widget.SearchView.findViewById(v0, v6);
        v6 = result;
        v0.mDropDownAnchor = v6; // android.view.View
        if (v6 == null) goto L_03da;
        v7 = new androidx.appcompat.widget.SearchView$4();
        v7 = /* new androidx.appcompat.widget.SearchView$4(v0); */ androidx.appcompat.widget.SearchView$4.<init>(v7, v0);
        android.view.View.addOnLayoutChangeListener(v6, v7);
        v6 = v0.mIconifiedByDefault; // boolean
        androidx.appcompat.widget.SearchView.updateViewsVisibility(v0, v6);
        androidx.appcompat.widget.SearchView.updateQueryHint(v17);
        return;
    }

    private android.content.Intent createIntent(java.lang.String p0, android.net.Uri p1, java.lang.String p2, java.lang.String p3, int p4, java.lang.String p5) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v8 = p4;
        v9 = p5;
        v0 = new android.content.Intent();
        v0 = /* new android.content.Intent(v4); */ android.content.Intent.<init>(v0, v4);
        v1 = 2.524354896707238e-29f; // 0x10000000
        // virtual: android.content.Intent.addFlags -> android.content.Intent
        result = android.content.Intent.addFlags(v0, v1);
        if (v5 == null) goto L_003a;
        // virtual: android.content.Intent.setData -> android.content.Intent
        result = android.content.Intent.setData(v0, v5);
        v1 = v3.mUserQuery; // java.lang.CharSequence
        v2 = "user_query";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v0, v2, v1);
        if (v7 == null) goto L_005a;
        v1 = "query";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v0, v1, v7);
        if (v6 == null) goto L_006a;
        v1 = "intent_extra_data_key";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v0, v1, v6);
        v1 = v3.mAppSearchData; // android.os.Bundle
        if (v1 == null) goto L_007e;
        v2 = "app_data";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v0, v2, v1);
        if (v8 == null) goto L_009a;
        v1 = "action_key";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v0, v1, v8);
        v1 = "action_msg";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v0, v1, v9);
        v1 = v3.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.getSearchActivity -> android.content.ComponentName
        result = android.app.SearchableInfo.getSearchActivity(v1);
        v1 = result;
        // virtual: android.content.Intent.setComponent -> android.content.Intent
        result = android.content.Intent.setComponent(v0, v1);
        return v0;
    }

    private android.content.Intent createIntentFromSuggestion(android.database.Cursor p0, int p1, java.lang.String p2) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v0 = 0;
        v1 = "suggest_intent_action";
        // static: androidx.appcompat.widget.SuggestionsAdapter.getColumnString -> java.lang.String
        result = androidx.appcompat.widget.SuggestionsAdapter.getColumnString(v11, v1);
        v1 = result;
        if (v1 != null) goto L_0032;
        v2 = v10.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.getSuggestIntentAction -> java.lang.String
        result = android.app.SearchableInfo.getSuggestIntentAction(v2);
        v2 = result;
        v1 = v2;
        if (v1 != null) goto L_003e;
        v2 = "android.intent.action.SEARCH";
        v1 = v2;
        v2 = "suggest_intent_data";
        // static: androidx.appcompat.widget.SuggestionsAdapter.getColumnString -> java.lang.String
        result = androidx.appcompat.widget.SuggestionsAdapter.getColumnString(v11, v2);
        v2 = result;
        if (v2 != null) goto L_005e;
        v3 = v10.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.getSuggestIntentData -> java.lang.String
        result = android.app.SearchableInfo.getSuggestIntentData(v3);
        v3 = result;
        v2 = v3;
        if (v2 == null) goto L_00ac;
        v3 = "suggest_intent_data_id";
        // static: androidx.appcompat.widget.SuggestionsAdapter.getColumnString -> java.lang.String
        result = androidx.appcompat.widget.SuggestionsAdapter.getColumnString(v11, v3);
        v3 = result;
        if (v3 == null) goto L_00ac;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        v5 = "/";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // static: android.net.Uri.encode -> java.lang.String
        result = android.net.Uri.encode(v3);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        v2 = v4;
        v9 = v2;
        goto L_00ae;
        v9 = v2;
        if (v9 != null) goto L_00b6;
        v4 = v0;
        goto L_00c0;
        // static: android.net.Uri.parse -> android.net.Uri
        result = android.net.Uri.parse(v9);
        v2 = result;
        v4 = v2;
        v2 = "suggest_intent_query";
        // static: androidx.appcompat.widget.SuggestionsAdapter.getColumnString -> java.lang.String
        result = androidx.appcompat.widget.SuggestionsAdapter.getColumnString(v11, v2);
        v6 = result;
        v2 = "suggest_intent_extra_data";
        // static: androidx.appcompat.widget.SuggestionsAdapter.getColumnString -> java.lang.String
        result = androidx.appcompat.widget.SuggestionsAdapter.getColumnString(v11, v2);
        v5 = result;
        v2 = v10;
        v3 = v1;
        v7 = v12;
        v8 = v13;
        result = androidx.appcompat.widget.SearchView.createIntent(v2, v3, v4, v5, v6, v7, v8); // android.content.Intent
        v0 = result;
        return v0;
        v1 = exception;
        // interface: android.database.Cursor.getPosition -> int
        result = android.database.Cursor.getPosition(v11);
        v2 = result;
        goto L_0100;
        v2 = exception;
        v3 = -1;
        v2 = v3;
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Search suggestions cursor at row ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        v4 = " returned exception.";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v4 = "SearchView";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v4, v3, v1);
        return v0;
    }

    private android.content.Intent createVoiceAppSearchIntent(android.content.Intent p0, android.app.SearchableInfo p1) {
        v12 = this;
        v13 = p0;
        v14 = p1;
        // virtual: android.app.SearchableInfo.getSearchActivity -> android.content.ComponentName
        result = android.app.SearchableInfo.getSearchActivity(v14);
        v0 = result;
        v1 = new android.content.Intent();
        v2 = "android.intent.action.SEARCH";
        v1 = /* new android.content.Intent(v2); */ android.content.Intent.<init>(v1, v2);
        // virtual: android.content.Intent.setComponent -> android.content.Intent
        result = android.content.Intent.setComponent(v1, v0);
        // virtual: androidx.appcompat.widget.SearchView.getContext -> android.content.Context
        result = androidx.appcompat.widget.SearchView.getContext(v12);
        v2 = result;
        v3 = 0;
        v4 = 2.0f; // 0x40000000
        // static: android.app.PendingIntent.getActivity -> android.app.PendingIntent
        result = android.app.PendingIntent.getActivity(v2, v3, v1, v4);
        v2 = result;
        v3 = new android.os.Bundle();
        v3 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v3);
        v4 = v12.mAppSearchData; // android.os.Bundle
        if (v4 == null) goto L_005e;
        v5 = "app_data";
        android.os.Bundle.putParcelable(v3, v5, v4);
        v4 = new android.content.Intent();
        v4 = /* new android.content.Intent(v13); */ android.content.Intent.<init>(v4, v13);
        v5 = "free_form";
        v6 = 0;
        v7 = 0;
        v8 = 1;
        // virtual: androidx.appcompat.widget.SearchView.getResources -> android.content.res.Resources
        result = androidx.appcompat.widget.SearchView.getResources(v12);
        v9 = result;
        // virtual: android.app.SearchableInfo.getVoiceLanguageModeId -> int
        result = android.app.SearchableInfo.getVoiceLanguageModeId(v14);
        v10 = result;
        if (v10 == null) goto L_0098;
        // virtual: android.app.SearchableInfo.getVoiceLanguageModeId -> int
        result = android.app.SearchableInfo.getVoiceLanguageModeId(v14);
        v10 = result;
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v9, v10);
        v5 = result;
        // virtual: android.app.SearchableInfo.getVoicePromptTextId -> int
        result = android.app.SearchableInfo.getVoicePromptTextId(v14);
        v10 = result;
        if (v10 == null) goto L_00b4;
        // virtual: android.app.SearchableInfo.getVoicePromptTextId -> int
        result = android.app.SearchableInfo.getVoicePromptTextId(v14);
        v10 = result;
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v9, v10);
        v6 = result;
        // virtual: android.app.SearchableInfo.getVoiceLanguageId -> int
        result = android.app.SearchableInfo.getVoiceLanguageId(v14);
        v10 = result;
        if (v10 == null) goto L_00d0;
        // virtual: android.app.SearchableInfo.getVoiceLanguageId -> int
        result = android.app.SearchableInfo.getVoiceLanguageId(v14);
        v10 = result;
        // virtual: android.content.res.Resources.getString -> java.lang.String
        result = android.content.res.Resources.getString(v9, v10);
        v7 = result;
        // virtual: android.app.SearchableInfo.getVoiceMaxResults -> int
        result = android.app.SearchableInfo.getVoiceMaxResults(v14);
        v10 = result;
        if (v10 == null) goto L_00e4;
        // virtual: android.app.SearchableInfo.getVoiceMaxResults -> int
        result = android.app.SearchableInfo.getVoiceMaxResults(v14);
        v8 = result;
        v10 = "android.speech.extra.LANGUAGE_MODEL";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v4, v10, v5);
        v10 = "android.speech.extra.PROMPT";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v4, v10, v6);
        v10 = "android.speech.extra.LANGUAGE";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v4, v10, v7);
        v10 = "android.speech.extra.MAX_RESULTS";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v4, v10, v8);
        if (v0 != null) goto L_011c;
        v10 = 0;
        goto L_0124;
        // virtual: android.content.ComponentName.flattenToShortString -> java.lang.String
        result = android.content.ComponentName.flattenToShortString(v0);
        v10 = result;
        v11 = "calling_package";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v4, v11, v10);
        v10 = "android.speech.extra.RESULTS_PENDINGINTENT";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v4, v10, v2);
        v10 = "android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v4, v10, v3);
        return v4;
    }

    private android.content.Intent createVoiceWebSearchIntent(android.content.Intent p0, android.app.SearchableInfo p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = new android.content.Intent();
        v0 = /* new android.content.Intent(v5); */ android.content.Intent.<init>(v0, v5);
        // virtual: android.app.SearchableInfo.getSearchActivity -> android.content.ComponentName
        result = android.app.SearchableInfo.getSearchActivity(v6);
        v1 = result;
        if (v1 != null) goto L_0026;
        v2 = 0;
        goto L_002e;
        // virtual: android.content.ComponentName.flattenToShortString -> java.lang.String
        result = android.content.ComponentName.flattenToShortString(v1);
        v2 = result;
        v3 = "calling_package";
        // virtual: android.content.Intent.putExtra -> android.content.Intent
        result = android.content.Intent.putExtra(v0, v3, v2);
        return v0;
    }

    private void dismissSuggestions() {
        v1 = this;
        v0 = v1.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.dismissDropDown(v0);
        return;
    }

    private void getChildBoundsWithinSearchView(android.view.View p0, android.graphics.Rect p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = v4.mTemp; // int[]
        android.view.View.getLocationInWindow(v5, v0);
        v0 = v4.mTemp2; // int[]
        androidx.appcompat.widget.SearchView.getLocationInWindow(v4, v0);
        v0 = v4.mTemp; // int[]
        v1 = 1;
        v2 = v0[v0];
        v3 = v4.mTemp2; // int[]
        v1 = v0[v3];
        v2 -= v1;
        v1 = 0;
        v0 = v0[v0];
        v1 = v0[v3];
        v0 -= v1;
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v5);
        v1 = result;
        v1 += v0;
        // virtual: android.view.View.getHeight -> int
        result = android.view.View.getHeight(v5);
        v3 = result;
        v3 += v2;
        android.graphics.Rect.set(v6, v0, v2, v1, v3);
        return;
    }

    private java.lang.CharSequence getDecoratedHint(java.lang.CharSequence p0) {
        v6 = this;
        v7 = p0;
        v0 = v6.mIconifiedByDefault; // boolean
        if (v0 == null) goto L_0072;
        v0 = v6.mSearchHintIcon; // android.graphics.drawable.Drawable
        if (v0 != null) goto L_001a;
        goto L_0072;
        v0 = v6.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getTextSize -> float
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getTextSize(v0);
        v0 = result;
        v0 = (double) v0;
        v2 = 4608308318706860032L;
        v0 = v0 * v2;
        v0 = (int) v0;
        v1 = v6.mSearchHintIcon; // android.graphics.drawable.Drawable
        v2 = 0;
        android.graphics.drawable.Drawable.setBounds(v1, v2, v2, v0, v0);
        v1 = new android.text.SpannableStringBuilder();
        v2 = "   ";
        v1 = /* new android.text.SpannableStringBuilder(v2); */ android.text.SpannableStringBuilder.<init>(v1, v2);
        v2 = new android.text.style.ImageSpan();
        v3 = v6.mSearchHintIcon; // android.graphics.drawable.Drawable
        v2 = /* new android.text.style.ImageSpan(v3); */ android.text.style.ImageSpan.<init>(v2, v3);
        v3 = 1;
        v4 = 2;
        v5 = 33;
        android.text.SpannableStringBuilder.setSpan(v1, v2, v3, v4, v5);
        // virtual: android.text.SpannableStringBuilder.append -> android.text.SpannableStringBuilder
        result = android.text.SpannableStringBuilder.append(v1, v7);
        return v1;
        return v7;
    }

    private int getPreferredHeight() {
        v2 = this;
        // virtual: androidx.appcompat.widget.SearchView.getContext -> android.content.Context
        result = androidx.appcompat.widget.SearchView.getContext(v2);
        v0 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        v1 = androidx.appcompat.R$dimen.abc_search_view_preferred_height; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v1);
        v0 = result;
        return v0;
    }

    private int getPreferredWidth() {
        v2 = this;
        // virtual: androidx.appcompat.widget.SearchView.getContext -> android.content.Context
        result = androidx.appcompat.widget.SearchView.getContext(v2);
        v0 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        v1 = androidx.appcompat.R$dimen.abc_search_view_preferred_width; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v1);
        v0 = result;
        return v0;
    }

    private boolean hasVoiceSearch() {
        v4 = this;
        v0 = v4.mSearchable; // android.app.SearchableInfo
        v1 = 0;
        if (v0 == null) goto L_006e;
        // virtual: android.app.SearchableInfo.getVoiceSearchEnabled -> boolean
        result = android.app.SearchableInfo.getVoiceSearchEnabled(v0);
        v0 = result;
        if (v0 == null) goto L_006e;
        v0 = 0;
        v2 = v4.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.getVoiceSearchLaunchWebSearch -> boolean
        result = android.app.SearchableInfo.getVoiceSearchLaunchWebSearch(v2);
        v2 = result;
        if (v2 == null) goto L_0032;
        v0 = v4.mVoiceWebSearchIntent; // android.content.Intent
        goto L_0046;
        v2 = v4.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.getVoiceSearchLaunchRecognizer -> boolean
        result = android.app.SearchableInfo.getVoiceSearchLaunchRecognizer(v2);
        v2 = result;
        if (v2 == null) goto L_0046;
        v0 = v4.mVoiceAppSearchIntent; // android.content.Intent
        if (v0 == null) goto L_006e;
        // virtual: androidx.appcompat.widget.SearchView.getContext -> android.content.Context
        result = androidx.appcompat.widget.SearchView.getContext(v4);
        v2 = result;
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v2);
        v2 = result;
        v3 = 9.183549615799121e-41f; // 0x00010000
        // virtual: android.content.pm.PackageManager.resolveActivity -> android.content.pm.ResolveInfo
        result = android.content.pm.PackageManager.resolveActivity(v2, v0, v3);
        v2 = result;
        if (v2 == null) goto L_006c;
        v1 = 1;
        return v1;
        return v1;
    }

    static boolean isLandscapeMode(android.content.Context p0) {
        v2 = p0;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v0 = result;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v0);
        v0 = result;
        v0 = v0.orientation; // int
        v1 = 2;
        if (v0 != v1) goto L_0022;
        v0 = 1;
        goto L_0024;
        v0 = 0;
        return v0;
    }

    private boolean isSubmitAreaEnabled() {
        v1 = this;
        v0 = v1.mSubmitButtonEnabled; // boolean
        if (v0 != null) goto L_0014;
        v0 = v1.mVoiceButtonEnabled; // boolean
        if (v0 == null) goto L_0024;
        // virtual: androidx.appcompat.widget.SearchView.isIconified -> boolean
        result = androidx.appcompat.widget.SearchView.isIconified(v1);
        v0 = result;
        if (v0 != null) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    private void launchIntent(android.content.Intent p0) {
        v3 = this;
        v4 = p0;
        if (v4 != null) goto L_000e;
        return;
        // virtual: androidx.appcompat.widget.SearchView.getContext -> android.content.Context
        result = androidx.appcompat.widget.SearchView.getContext(v3);
        v0 = result;
        android.content.Context.startActivity(v0, v4);
        goto L_0050;
        v0 = exception;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "Failed launch activity: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "SearchView";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v1, v0);
        return;
    }

    private boolean launchSuggestion(int p0, int p1, java.lang.String p2) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v0 = v3.mSuggestionsAdapter; // androidx.cursoradapter.widget.CursorAdapter
        // virtual: androidx.cursoradapter.widget.CursorAdapter.getCursor -> android.database.Cursor
        result = androidx.cursoradapter.widget.CursorAdapter.getCursor(v0);
        v0 = result;
        if (v0 == null) goto L_003e;
        // interface: android.database.Cursor.moveToPosition -> boolean
        result = android.database.Cursor.moveToPosition(v0, v4);
        v1 = result;
        if (v1 == null) goto L_003e;
        // direct: androidx.appcompat.widget.SearchView.createIntentFromSuggestion -> android.content.Intent
        result = androidx.appcompat.widget.SearchView.createIntentFromSuggestion(v3, v0, v5, v6);
        v1 = result;
        androidx.appcompat.widget.SearchView.launchIntent(v3, v1);
        v2 = 1;
        return v2;
        v1 = 0;
        return v1;
    }

    private void postUpdateFocusedState() {
        v1 = this;
        v0 = v1.mUpdateDrawableStateRunnable; // java.lang.Runnable
        // virtual: androidx.appcompat.widget.SearchView.post -> boolean
        result = androidx.appcompat.widget.SearchView.post(v1, v0);
        return;
    }

    private void rewriteQueryFromSuggestion(int p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getText -> android.text.Editable
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getText(v0);
        v0 = result;
        v1 = v3.mSuggestionsAdapter; // androidx.cursoradapter.widget.CursorAdapter
        // virtual: androidx.cursoradapter.widget.CursorAdapter.getCursor -> android.database.Cursor
        result = androidx.cursoradapter.widget.CursorAdapter.getCursor(v1);
        v1 = result;
        if (v1 != null) goto L_0026;
        return;
        // interface: android.database.Cursor.moveToPosition -> boolean
        result = android.database.Cursor.moveToPosition(v1, v4);
        v2 = result;
        if (v2 == null) goto L_0052;
        v2 = v3.mSuggestionsAdapter; // androidx.cursoradapter.widget.CursorAdapter
        // virtual: androidx.cursoradapter.widget.CursorAdapter.convertToString -> java.lang.CharSequence
        result = androidx.cursoradapter.widget.CursorAdapter.convertToString(v2, v1);
        v2 = result;
        if (v2 == null) goto L_004a;
        androidx.appcompat.widget.SearchView.setQuery(v3, v2);
        goto L_0050;
        androidx.appcompat.widget.SearchView.setQuery(v3, v0);
        goto L_0058;
        androidx.appcompat.widget.SearchView.setQuery(v3, v0);
        return;
    }

    private void setQuery(java.lang.CharSequence p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setText(v0, v3);
        v0 = v2.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v3);
        v1 = result;
        if (v1 == null) goto L_0026;
        v1 = 0;
        goto L_002e;
        // interface: java.lang.CharSequence.length -> int
        result = java.lang.CharSequence.length(v3);
        v1 = result;
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setSelection(v0, v1);
        return;
    }

    private void updateCloseButton() {
        v4 = this;
        v0 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getText -> android.text.Editable
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getText(v0);
        v0 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        v1 = 1;
        v0 ^= v1;
        v2 = 0;
        if (v0 != null) goto L_0036;
        v3 = v4.mIconifiedByDefault; // boolean
        if (v3 == null) goto L_0034;
        v3 = v4.mExpandedInActionView; // boolean
        if (v3 != null) goto L_0034;
        goto L_0036;
        v1 = 0;
        v3 = v4.mCloseButton; // android.widget.ImageView
        if (v1 == null) goto L_0040;
        goto L_0044;
        v2 = 8;
        android.widget.ImageView.setVisibility(v3, v2);
        v2 = v4.mCloseButton; // android.widget.ImageView
        // virtual: android.widget.ImageView.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getDrawable(v2);
        v2 = result;
        if (v2 == null) goto L_006e;
        if (v0 == null) goto L_0064;
        v3 = androidx.appcompat.widget.SearchView.ENABLED_STATE_SET; // static int[]
        goto L_0068;
        v3 = androidx.appcompat.widget.SearchView.EMPTY_STATE_SET; // static int[]
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v2, v3);
        return;
    }

    private void updateQueryHint() {
        v3 = this;
        // virtual: androidx.appcompat.widget.SearchView.getQueryHint -> java.lang.CharSequence
        result = androidx.appcompat.widget.SearchView.getQueryHint(v3);
        v0 = result;
        v1 = v3.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        if (v0 != null) goto L_001a;
        v2 = "";
        goto L_001c;
        v2 = v0;
        // direct: androidx.appcompat.widget.SearchView.getDecoratedHint -> java.lang.CharSequence
        result = androidx.appcompat.widget.SearchView.getDecoratedHint(v3, v2);
        v2 = result;
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setHint(v1, v2);
        return;
    }

    private void updateSearchAutoComplete() {
        v6 = this;
        v0 = v6.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        v1 = v6.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.getSuggestThreshold -> int
        result = android.app.SearchableInfo.getSuggestThreshold(v1);
        v1 = result;
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setThreshold(v0, v1);
        v0 = v6.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        v1 = v6.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.getImeOptions -> int
        result = android.app.SearchableInfo.getImeOptions(v1);
        v1 = result;
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setImeOptions(v0, v1);
        v0 = v6.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.getInputType -> int
        result = android.app.SearchableInfo.getInputType(v0);
        v0 = result;
        v1 = v0 & 15;
        v2 = 1;
        if (v1 != v2) goto L_006a;
        v1 = -65537;
        v0 &= v1;
        v1 = v6.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.getSuggestAuthority -> java.lang.String
        result = android.app.SearchableInfo.getSuggestAuthority(v1);
        v1 = result;
        if (v1 == null) goto L_006a;
        v1 = 9.183549615799121e-41f; // 0x00010000
        v0 |= v1;
        v1 = 7.346839692639297e-40f; // 0x00080000
        v0 |= v1;
        v1 = v6.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setInputType(v1, v0);
        v1 = v6.mSuggestionsAdapter; // androidx.cursoradapter.widget.CursorAdapter
        if (v1 == null) goto L_0084;
        v3 = 0;
        androidx.cursoradapter.widget.CursorAdapter.changeCursor(v1, v3);
        v1 = v6.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.getSuggestAuthority -> java.lang.String
        result = android.app.SearchableInfo.getSuggestAuthority(v1);
        v1 = result;
        if (v1 == null) goto L_00d4;
        v1 = new androidx.appcompat.widget.SuggestionsAdapter();
        // virtual: androidx.appcompat.widget.SearchView.getContext -> android.content.Context
        result = androidx.appcompat.widget.SearchView.getContext(v6);
        v3 = result;
        v4 = v6.mSearchable; // android.app.SearchableInfo
        v5 = v6.mOutsideDrawablesCache; // java.util.WeakHashMap
        v1 = /* new androidx.appcompat.widget.SuggestionsAdapter(v3, v6, v4, v5); */ androidx.appcompat.widget.SuggestionsAdapter.<init>(v1, v3, v6, v4, v5);
        v6.mSuggestionsAdapter = v1; // androidx.cursoradapter.widget.CursorAdapter
        v3 = v6.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setAdapter(v3, v1);
        v1 = v6.mSuggestionsAdapter; // androidx.cursoradapter.widget.CursorAdapter
        v1 = (androidx.appcompat.widget.SuggestionsAdapter) v0;
        v3 = v6.mQueryRefinement; // boolean
        if (v3 == null) goto L_00ce;
        v2 = 2;
        androidx.appcompat.widget.SuggestionsAdapter.setQueryRefinement(v1, v2);
        return;
    }

    private void updateSubmitArea() {
        v2 = this;
        v0 = 8;
        // direct: androidx.appcompat.widget.SearchView.isSubmitAreaEnabled -> boolean
        result = androidx.appcompat.widget.SearchView.isSubmitAreaEnabled(v2);
        v1 = result;
        if (v1 == null) goto L_0036;
        v1 = v2.mGoButton; // android.widget.ImageView
        // virtual: android.widget.ImageView.getVisibility -> int
        result = android.widget.ImageView.getVisibility(v1);
        v1 = result;
        if (v1 == null) goto L_0034;
        v1 = v2.mVoiceButton; // android.widget.ImageView
        // virtual: android.widget.ImageView.getVisibility -> int
        result = android.widget.ImageView.getVisibility(v1);
        v1 = result;
        if (v1 != null) goto L_0036;
        v0 = 0;
        v1 = v2.mSubmitArea; // android.view.View
        android.view.View.setVisibility(v1, v0);
        return;
    }

    private void updateSubmitButton(boolean p0) {
        v2 = this;
        v3 = p0;
        v0 = 8;
        v1 = v2.mSubmitButtonEnabled; // boolean
        if (v1 == null) goto L_003a;
        // direct: androidx.appcompat.widget.SearchView.isSubmitAreaEnabled -> boolean
        result = androidx.appcompat.widget.SearchView.isSubmitAreaEnabled(v2);
        v1 = result;
        if (v1 == null) goto L_003a;
        // virtual: androidx.appcompat.widget.SearchView.hasFocus -> boolean
        result = androidx.appcompat.widget.SearchView.hasFocus(v2);
        v1 = result;
        if (v1 == null) goto L_003a;
        if (v3 != null) goto L_0038;
        v1 = v2.mVoiceButtonEnabled; // boolean
        if (v1 != null) goto L_003a;
        v0 = 0;
        v1 = v2.mGoButton; // android.widget.ImageView
        android.widget.ImageView.setVisibility(v1, v0);
        return;
    }

    private void updateViewsVisibility(boolean p0) {
        v6 = this;
        v7 = p0;
        v6.mIconified = v7; // boolean
        v0 = 8;
        v1 = 0;
        if (v7 == null) goto L_001a;
        v2 = 0;
        goto L_001e;
        v2 = 8;
        v3 = v6.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getText -> android.text.Editable
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getText(v3);
        v3 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v3);
        v3 = result;
        v4 = 1;
        v3 ^= v4;
        v5 = v6.mSearchButton; // android.widget.ImageView
        android.widget.ImageView.setVisibility(v5, v2);
        androidx.appcompat.widget.SearchView.updateSubmitButton(v6, v3);
        v5 = v6.mSearchEditFrame; // android.view.View
        if (v7 == null) goto L_0050;
        goto L_0052;
        v0 = 0;
        android.view.View.setVisibility(v5, v0);
        v0 = v6.mCollapsedIcon; // android.widget.ImageView
        // virtual: android.widget.ImageView.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getDrawable(v0);
        v0 = result;
        if (v0 == null) goto L_0076;
        v0 = v6.mIconifiedByDefault; // boolean
        if (v0 == null) goto L_0072;
        goto L_0076;
        v0 = 0;
        goto L_007a;
        v0 = 8;
        v5 = v6.mCollapsedIcon; // android.widget.ImageView
        android.widget.ImageView.setVisibility(v5, v0);
        androidx.appcompat.widget.SearchView.updateCloseButton(v6);
        if (v3 != null) goto L_0090;
        v1 = 1;
        androidx.appcompat.widget.SearchView.updateVoiceButton(v6, v1);
        androidx.appcompat.widget.SearchView.updateSubmitArea(v6);
        return;
    }

    private void updateVoiceButton(boolean p0) {
        v3 = this;
        v4 = p0;
        v0 = 8;
        v1 = v3.mVoiceButtonEnabled; // boolean
        if (v1 == null) goto L_0034;
        // virtual: androidx.appcompat.widget.SearchView.isIconified -> boolean
        result = androidx.appcompat.widget.SearchView.isIconified(v3);
        v1 = result;
        if (v1 != null) goto L_0034;
        if (v4 == null) goto L_0034;
        v0 = 0;
        v1 = v3.mGoButton; // android.widget.ImageView
        v2 = 8;
        android.widget.ImageView.setVisibility(v1, v2);
        v1 = v3.mVoiceButton; // android.widget.ImageView
        android.widget.ImageView.setVisibility(v1, v0);
        return;
    }

     boolean performAccessibilityActionForItem(android.view.View p0, int p1, android.os.Bundle p2) {
        v8 = this;
        v0 = v8.mDropDownAnchor; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v0);
        v0 = result;
        v1 = 1;
        if (v0 <= v1) goto L_00c2;
        // virtual: androidx.appcompat.widget.SearchView.getContext -> android.content.Context
        result = androidx.appcompat.widget.SearchView.getContext(v8);
        v0 = result;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        v1 = v8.mSearchPlate; // android.view.View
        // virtual: android.view.View.getPaddingLeft -> int
        result = android.view.View.getPaddingLeft(v1);
        v1 = result;
        v2 = new android.graphics.Rect();
        v2 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v2);
        // static: androidx.appcompat.widget.ViewUtils.isLayoutRtl -> boolean
        result = androidx.appcompat.widget.ViewUtils.isLayoutRtl(v8);
        v3 = result;
        v4 = v8.mIconifiedByDefault; // boolean
        if (v4 == null) goto L_0068;
        v4 = androidx.appcompat.R$dimen.abc_dropdownitem_icon_width; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v4);
        v4 = result;
        v5 = androidx.appcompat.R$dimen.abc_dropdownitem_text_padding_left; // static int
        // virtual: android.content.res.Resources.getDimensionPixelSize -> int
        result = android.content.res.Resources.getDimensionPixelSize(v0, v5);
        v5 = result;
        v4 += v5;
        goto L_006a;
        v4 = 0;
        v5 = v8.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getDropDownBackground -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getDropDownBackground(v5);
        v5 = result;
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v5, v2);
        if (v3 == null) goto L_0088;
        v5 = v2.left; // int
        v5 = -v5;
        goto L_0092;
        v5 = v2.left; // int
        v5 += v4;
        v5 = v1 - v5;
        v6 = v8.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setDropDownHorizontalOffset(v6, v5);
        v6 = v8.mDropDownAnchor; // android.view.View
        // virtual: android.view.View.getWidth -> int
        result = android.view.View.getWidth(v6);
        v6 = result;
        v7 = v2.left; // int
        v6 += v7;
        v7 = v2.right; // int
        v6 += v7;
        v6 += v4;
        v6 -= v1;
        v7 = v8.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setDropDownWidth(v7, v6);
        return;
    }

    public boolean performAccessibilityActionForItem(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, android.view.View p2, int p3, android.os.Bundle p4) {
        v2 = this;
        v0 = 1;
        v2.mClearingFocus = v0; // boolean
        androidx.appcompat.widget.LinearLayoutCompat.clearFocus(v2);
        v0 = v2.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.clearFocus(v0);
        v0 = v2.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        v1 = 0;
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setImeVisibility(v0, v1);
        v2.mClearingFocus = v1; // boolean
        return;
    }

     boolean removeCallbacks(java.lang.Runnable p0) {
        v2 = this;
        v0 = androidx.appcompat.widget.SearchView.HIDDEN_METHOD_INVOKER; // static androidx.appcompat.widget.SearchView$AutoCompleteTextViewReflector
        v1 = v2.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$AutoCompleteTextViewReflector.doBeforeTextChanged(v0, v1);
        v1 = v2.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$AutoCompleteTextViewReflector.doAfterTextChanged(v0, v1);
        return;
    }

    public boolean requestChildRectangleOnScreen(androidx.recyclerview.widget.RecyclerView p0, android.view.View p1, android.graphics.Rect p2, boolean p3) {
        v1 = this;
        v0 = v1.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getImeOptions -> int
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getImeOptions(v0);
        v0 = result;
        return v0;
    }

    public boolean requestChildRectangleOnScreen(androidx.recyclerview.widget.RecyclerView p0, android.view.View p1, android.graphics.Rect p2, boolean p3, boolean p4) {
        v1 = this;
        v0 = v1.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getInputType -> int
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getInputType(v0);
        v0 = result;
        return v0;
    }

    public void requestSimpleAnimationsInNextLayout() {
        v1 = this;
        v0 = v1.mMaxWidth; // int
        return v0;
    }

    public void scrollToPosition(int p0) {
        v1 = this;
        v0 = v1.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getText -> android.text.Editable
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getText(v0);
        v0 = result;
        return v0;
    }

    public int scrollVerticallyBy(int p0, androidx.recyclerview.widget.RecyclerView$Recycler p1, androidx.recyclerview.widget.RecyclerView$State p2) {
        v2 = this;
        v0 = v2.mQueryHint; // java.lang.CharSequence
        if (v0 == null) goto L_0012;
        v0 = v2.mQueryHint; // java.lang.CharSequence
        goto L_0048;
        v0 = v2.mSearchable; // android.app.SearchableInfo
        if (v0 == null) goto L_0044;
        // virtual: android.app.SearchableInfo.getHintId -> int
        result = android.app.SearchableInfo.getHintId(v0);
        v0 = result;
        if (v0 == null) goto L_0044;
        // virtual: androidx.appcompat.widget.SearchView.getContext -> android.content.Context
        result = androidx.appcompat.widget.SearchView.getContext(v2);
        v0 = result;
        v1 = v2.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.getHintId -> int
        result = android.app.SearchableInfo.getHintId(v1);
        v1 = result;
        // virtual: android.content.Context.getText -> java.lang.CharSequence
        result = android.content.Context.getText(v0, v1);
        v0 = result;
        goto L_0048;
        v0 = v2.mDefaultQueryHint; // java.lang.CharSequence
        return v0;
    }

     void setExactMeasureSpecsFrom(androidx.recyclerview.widget.RecyclerView p0) {
        v1 = this;
        v0 = v1.mSuggestionCommitIconResId; // int
        return v0;
    }

     void setItemPrefetchEnabled(boolean p0) {
        v1 = this;
        v0 = v1.mSuggestionRowLayout; // int
        return v0;
    }

    public void setMeasureSpecs(int p0, int p1) {
        v1 = this;
        v0 = v1.mSuggestionsAdapter; // androidx.cursoradapter.widget.CursorAdapter
        return v0;
    }

    public boolean shouldMeasureTwice() {
        v1 = this;
        v0 = v1.mIconifiedByDefault; // boolean
        return v0;
    }

    public boolean shouldReMeasureChild(android.view.View p0, int p1, int p2, androidx.recyclerview.widget.RecyclerView$LayoutParams p3) {
        v1 = this;
        v0 = v1.mIconified; // boolean
        return v0;
    }

    public void startSmoothScroll(androidx.recyclerview.widget.RecyclerView$SmoothScroller p0) {
        v1 = this;
        v0 = v1.mQueryRefinement; // boolean
        return v0;
    }

    public void stopSmoothScroller() {
        v1 = this;
        v0 = v1.mSubmitButtonEnabled; // boolean
        return v0;
    }

     void SearchView(int p0, int p1) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = v18;
        v7 = "android.intent.action.SEARCH";
        v2 = 0;
        v3 = 0;
        v0 = v8;
        v1 = v7;
        v4 = v11;
        v5 = v9;
        v6 = v10;
        result = androidx.appcompat.widget.SearchView.createIntent(v0, v1, v2, v3, v4, v5, v6); // android.content.Intent
        v0 = result;
        // virtual: androidx.appcompat.widget.SearchView.getContext -> android.content.Context
        result = androidx.appcompat.widget.SearchView.getContext(v8);
        v1 = result;
        android.content.Context.startActivity(v1, v0);
        return;
    }

    public void SearchView(android.view.ViewGroup$LayoutParams p0) {
        v3 = this;
        v0 = "";
        v1 = 0;
        androidx.appcompat.widget.SearchView.setQuery(v3, v0, v1);
        androidx.appcompat.widget.SearchView.clearFocus(v3);
        v0 = 1;
        androidx.appcompat.widget.SearchView.updateViewsVisibility(v3, v0);
        v0 = v3.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        v2 = v3.mCollapsedImeOptions; // int
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setImeOptions(v0, v2);
        v3.mExpandedInActionView = v1; // boolean
        return;
    }

    public void SearchView(android.view.ViewGroup$MarginLayoutParams p0) {
        v3 = this;
        v0 = v3.mExpandedInActionView; // boolean
        if (v0 == null) goto L_000e;
        return;
        v0 = 1;
        v3.mExpandedInActionView = v0; // boolean
        v0 = v3.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getImeOptions -> int
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getImeOptions(v0);
        v0 = result;
        v3.mCollapsedImeOptions = v0; // int
        v1 = v3.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        v2 = 9.4039548065783e-38f; // 0x02000000
        v0 |= v2;
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setImeOptions(v1, v0);
        v0 = v3.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        v1 = "";
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setText(v0, v1);
        v0 = 0;
        androidx.appcompat.widget.SearchView.setIconified(v3, v0);
        return;
    }

     void SearchView(androidx.recyclerview.widget.RecyclerView$LayoutParams p0) {
        v4 = this;
        v0 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getText -> android.text.Editable
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getText(v0);
        v0 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v1 = result;
        v2 = 1;
        if (v1 == null) goto L_0048;
        v1 = v4.mIconifiedByDefault; // boolean
        if (v1 == null) goto L_006a;
        v1 = v4.mOnCloseListener; // androidx.appcompat.widget.SearchView$OnCloseListener
        if (v1 == null) goto L_003a;
        // interface: androidx.appcompat.widget.SearchView$OnCloseListener.onClose -> boolean
        result = androidx.appcompat.widget.SearchView$OnCloseListener.onClose(v1);
        v1 = result;
        if (v1 != null) goto L_006a;
        androidx.appcompat.widget.SearchView.clearFocus(v4);
        androidx.appcompat.widget.SearchView.updateViewsVisibility(v4, v2);
        goto L_006a;
        v1 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        v3 = "";
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setText(v1, v3);
        v1 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.requestFocus -> boolean
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.requestFocus(v1);
        v1 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setImeVisibility(v1, v2);
        return;
    }

    protected int getViewAdapterPosition() {
        v1 = this;
        v0 = v1.mUpdateDrawableStateRunnable; // java.lang.Runnable
        // virtual: androidx.appcompat.widget.SearchView.removeCallbacks -> boolean
        result = androidx.appcompat.widget.SearchView.removeCallbacks(v1, v0);
        v0 = v1.mReleaseCursorRunnable; // java.lang.Runnable
        // virtual: androidx.appcompat.widget.SearchView.post -> boolean
        result = androidx.appcompat.widget.SearchView.post(v1, v0);
        androidx.appcompat.widget.LinearLayoutCompat.onDetachedFromWindow(v1);
        return;
    }

     int getViewLayoutPosition() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = v2.mOnSuggestionListener; // androidx.appcompat.widget.SearchView$OnSuggestionListener
        v1 = 0;
        if (v0 == null) goto L_002a;
        // interface: androidx.appcompat.widget.SearchView$OnSuggestionListener.onSuggestionClick -> boolean
        result = androidx.appcompat.widget.SearchView$OnSuggestionListener.onSuggestionClick(v0, v3);
        v0 = result;
        if (v0 != null) goto L_0028;
        goto L_002a;
        return v1;
        v0 = 0;
        // direct: androidx.appcompat.widget.SearchView.launchSuggestion -> boolean
        result = androidx.appcompat.widget.SearchView.launchSuggestion(v2, v3, v1, v0);
        v0 = v2.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setImeVisibility(v0, v1);
        androidx.appcompat.widget.SearchView.dismissSuggestions(v2);
        v0 = 1;
        return v0;
    }

     int getViewPosition() {
        v1 = this;
        v2 = v7;
        v0 = v1.mOnSuggestionListener; // androidx.appcompat.widget.SearchView$OnSuggestionListener
        if (v0 == null) goto L_0022;
        // interface: androidx.appcompat.widget.SearchView$OnSuggestionListener.onSuggestionSelect -> boolean
        result = androidx.appcompat.widget.SearchView$OnSuggestionListener.onSuggestionSelect(v0, v2);
        v0 = result;
        if (v0 != null) goto L_001e;
        goto L_0022;
        v0 = 0;
        return v0;
        androidx.appcompat.widget.SearchView.rewriteQueryFromSuggestion(v1, v2);
        v0 = 1;
        return v0;
    }

    protected boolean isItemChanged() {
        v5 = this;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        v9 = v18;
        v10 = v19;
        androidx.appcompat.widget.LinearLayoutCompat.onLayout(v5, v6, v7, v8, v9, v10);
        if (v6 == null) goto L_0088;
        v0 = v5.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        v1 = v5.mSearchSrcTextViewBounds; // android.graphics.Rect
        androidx.appcompat.widget.SearchView.getChildBoundsWithinSearchView(v5, v0, v1);
        v0 = v5.mSearchSrtTextViewBoundsExpanded; // android.graphics.Rect
        v1 = v5.mSearchSrcTextViewBounds; // android.graphics.Rect
        v1 = v1.left; // int
        v2 = 0;
        v3 = v5.mSearchSrcTextViewBounds; // android.graphics.Rect
        v3 = v3.right; // int
        v4 = v10 - v8;
        android.graphics.Rect.set(v0, v1, v2, v3, v4);
        v0 = v5.mTouchDelegate; // androidx.appcompat.widget.SearchView$UpdatableTouchDelegate
        if (v0 != null) goto L_007a;
        v0 = new androidx.appcompat.widget.SearchView$UpdatableTouchDelegate();
        v1 = v5.mSearchSrtTextViewBoundsExpanded; // android.graphics.Rect
        v2 = v5.mSearchSrcTextViewBounds; // android.graphics.Rect
        v3 = v5.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        v0 = /* new androidx.appcompat.widget.SearchView$UpdatableTouchDelegate(v1, v2, v3); */ androidx.appcompat.widget.SearchView$UpdatableTouchDelegate.<init>(v0, v1, v2, v3);
        v5.mTouchDelegate = v0; // androidx.appcompat.widget.SearchView$UpdatableTouchDelegate
        androidx.appcompat.widget.SearchView.setTouchDelegate(v5, v0);
        goto L_0088;
        v1 = v5.mSearchSrtTextViewBoundsExpanded; // android.graphics.Rect
        v2 = v5.mSearchSrcTextViewBounds; // android.graphics.Rect
        androidx.appcompat.widget.SearchView$UpdatableTouchDelegate.setBounds(v0, v1, v2);
        return;
    }

    protected boolean isItemRemoved() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        // virtual: androidx.appcompat.widget.SearchView.isIconified -> boolean
        result = androidx.appcompat.widget.SearchView.isIconified(v6);
        v0 = result;
        if (v0 == null) goto L_0020;
        androidx.appcompat.widget.LinearLayoutCompat.onMeasure(v6, v7, v8);
        return;
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v7);
        v0 = result;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v7);
        v1 = result;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_0084;
        v2 = v6.mMaxWidth; // int
        if (v2 <= 0) goto L_0084;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v2, v1);
        v1 = result;
        goto L_0084;
        v2 = v6.mMaxWidth; // int
        if (v2 <= 0) goto L_0054;
        goto L_005c;
        // direct: androidx.appcompat.widget.SearchView.getPreferredWidth -> int
        result = androidx.appcompat.widget.SearchView.getPreferredWidth(v6);
        v2 = result;
        v1 = v2;
        goto L_0084;
        v2 = v6.mMaxWidth; // int
        if (v2 <= 0) goto L_0072;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v2, v1);
        v1 = result;
        goto L_0084;
        // direct: androidx.appcompat.widget.SearchView.getPreferredWidth -> int
        result = androidx.appcompat.widget.SearchView.getPreferredWidth(v6);
        v2 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v2, v1);
        v1 = result;
        v0 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.getMode -> int
        result = android.view.View$MeasureSpec.getMode(v8);
        v2 = result;
        // static: android.view.View$MeasureSpec.getSize -> int
        result = android.view.View$MeasureSpec.getSize(v8);
        v3 = result;
        switch (v2) { /* packed/sparse-switch */ }
        goto L_00bc;
        // direct: androidx.appcompat.widget.SearchView.getPreferredHeight -> int
        result = androidx.appcompat.widget.SearchView.getPreferredHeight(v6);
        v3 = result;
        goto L_00bc;
        // direct: androidx.appcompat.widget.SearchView.getPreferredHeight -> int
        result = androidx.appcompat.widget.SearchView.getPreferredHeight(v6);
        v4 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v4, v3);
        v3 = result;
        v2 = 2.0f; // 0x40000000
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v1, v0);
        v4 = result;
        // static: android.view.View$MeasureSpec.makeMeasureSpec -> int
        result = android.view.View$MeasureSpec.makeMeasureSpec(v3, v2);
        v5 = result;
        androidx.appcompat.widget.LinearLayoutCompat.onMeasure(v6, v4, v5);
        return;
        v0 = v32768;
        v0 = 1125899907694592L;
        v0 = v0;
        v0 = v4;
    }

     boolean isViewInvalid() {
        v0 = this;
        v1 = v6;
        androidx.appcompat.widget.SearchView.setQuery(v0, v1);
        return;
    }

    protected boolean viewNeedsUpdate() {
        v2 = this;
        v3 = v8;
        v0 = (v3 instanceof androidx.appcompat.widget.SearchView$SavedState) ? 1 : 0;
        if (v0 != null) goto L_0018;
        androidx.appcompat.widget.LinearLayoutCompat.onRestoreInstanceState(v2, v3);
        return;
        v0 = v3;
        v0 = (androidx.appcompat.widget.SearchView$SavedState) v0;
        // virtual: androidx.appcompat.widget.SearchView$SavedState.getSuperState -> android.os.Parcelable
        result = androidx.appcompat.widget.SearchView$SavedState.getSuperState(v0);
        v1 = result;
        androidx.appcompat.widget.LinearLayoutCompat.onRestoreInstanceState(v2, v1);
        v1 = v0.isIconified; // boolean
        androidx.appcompat.widget.SearchView.updateViewsVisibility(v2, v1);
        androidx.appcompat.widget.SearchView.requestLayout(v2);
        return;
    }

    protected void onChildViewAttachedToWindow(android.view.View p0) {
        v3 = this;
        // super: androidx.appcompat.widget.LinearLayoutCompat.onSaveInstanceState -> android.os.Parcelable
        result = androidx.appcompat.widget.LinearLayoutCompat.onSaveInstanceState(v3);
        v0 = result;
        v1 = new androidx.appcompat.widget.SearchView$SavedState();
        v1 = /* new androidx.appcompat.widget.SearchView$SavedState(v0); */ androidx.appcompat.widget.SearchView$SavedState.<init>(v1, v0);
        // virtual: androidx.appcompat.widget.SearchView.isIconified -> boolean
        result = androidx.appcompat.widget.SearchView.isIconified(v3);
        v2 = result;
        v1.isIconified = v2; // boolean
        return v1;
    }

     void onChildViewDetachedFromWindow(android.view.View p0) {
        v2 = this;
        v0 = 0;
        androidx.appcompat.widget.SearchView.updateViewsVisibility(v2, v0);
        v0 = v2.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.requestFocus -> boolean
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.requestFocus(v0);
        v0 = v2.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        v1 = 1;
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setImeVisibility(v0, v1);
        v0 = v2.mOnSearchClickListener; // android.view.View$OnClickListener
        if (v0 == null) goto L_0030;
        android.view.View$OnClickListener.onClick(v0, v2);
        return;
    }

     void SearchView() {
        v4 = this;
        v0 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getText -> android.text.Editable
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getText(v0);
        v0 = result;
        if (v0 == null) goto L_0066;
        // static: android.text.TextUtils.getTrimmedLength -> int
        result = android.text.TextUtils.getTrimmedLength(v0);
        v1 = result;
        if (v1 <= 0) goto L_0066;
        v1 = v4.mOnQueryChangeListener; // androidx.appcompat.widget.SearchView$OnQueryTextListener
        if (v1 == null) goto L_003c;
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v0);
        v2 = result;
        // interface: androidx.appcompat.widget.SearchView$OnQueryTextListener.onQueryTextSubmit -> boolean
        result = androidx.appcompat.widget.SearchView$OnQueryTextListener.onQueryTextSubmit(v1, v2);
        v1 = result;
        if (v1 != null) goto L_0066;
        v1 = v4.mSearchable; // android.app.SearchableInfo
        v2 = 0;
        if (v1 == null) goto L_0056;
        v1 = 0;
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v0);
        v3 = result;
        androidx.appcompat.widget.SearchView.launchQuerySearch(v4, v2, v1, v3);
        v1 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setImeVisibility(v1, v2);
        androidx.appcompat.widget.SearchView.dismissSuggestions(v4);
        return;
    }

     boolean onFling(int p0, int p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = v14;
        v0 = v4.mSearchable; // android.app.SearchableInfo
        v1 = 0;
        if (v0 != null) goto L_001c;
        return v1;
        v0 = v4.mSuggestionsAdapter; // androidx.cursoradapter.widget.CursorAdapter
        if (v0 != null) goto L_0026;
        return v1;
        // virtual: android.view.KeyEvent.getAction -> int
        result = android.view.KeyEvent.getAction(v7);
        v0 = result;
        if (v0 != null) goto L_00dc;
        // virtual: android.view.KeyEvent.hasNoModifiers -> boolean
        result = android.view.KeyEvent.hasNoModifiers(v7);
        v0 = result;
        if (v0 == null) goto L_00dc;
        v0 = 66;
        if (v6 == v0) goto L_00c4;
        v0 = 84;
        if (v6 == v0) goto L_00c4;
        v0 = 61;
        if (v6 != v0) goto L_0058;
        goto L_00c4;
        v0 = 21;
        if (v6 == v0) goto L_007e;
        v2 = 22;
        if (v6 != v2) goto L_006a;
        goto L_007e;
        v0 = 19;
        if (v6 != v0) goto L_00dc;
        v0 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getListSelection -> int
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getListSelection(v0);
        return v1;
        if (v6 != v0) goto L_0086;
        v0 = 0;
        goto L_0092;
        v0 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.length -> int
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.length(v0);
        v0 = result;
        v2 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setSelection(v2, v0);
        v2 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setListSelection(v2, v1);
        v1 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.clearListSelection(v1);
        v1 = androidx.appcompat.widget.SearchView.HIDDEN_METHOD_INVOKER; // static androidx.appcompat.widget.SearchView$AutoCompleteTextViewReflector
        v2 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        v3 = 1;
        androidx.appcompat.widget.SearchView$AutoCompleteTextViewReflector.ensureImeVisible(v1, v2, v3);
        return v3;
        v0 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getListSelection -> int
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getListSelection(v0);
        v0 = result;
        v2 = 0;
        // virtual: androidx.appcompat.widget.SearchView.onItemClicked -> boolean
        result = androidx.appcompat.widget.SearchView.onItemClicked(v4, v0, v1, v2);
        v1 = result;
        return v1;
        return v1;
    }

     boolean onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView p0, android.view.MotionEvent p1) {
        v4 = this;
        v5 = p0;
        v0 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.getText -> android.text.Editable
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.getText(v0);
        v0 = result;
        v4.mUserQuery = v0; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v1 = result;
        v2 = 1;
        v1 ^= v2;
        androidx.appcompat.widget.SearchView.updateSubmitButton(v4, v1);
        if (v1 != null) goto L_0030;
        goto L_0032;
        v2 = 0;
        androidx.appcompat.widget.SearchView.updateVoiceButton(v4, v2);
        androidx.appcompat.widget.SearchView.updateCloseButton(v4);
        androidx.appcompat.widget.SearchView.updateSubmitArea(v4);
        v2 = v4.mOnQueryChangeListener; // androidx.appcompat.widget.SearchView$OnQueryTextListener
        if (v2 == null) goto L_006e;
        v2 = v4.mOldQueryText; // java.lang.CharSequence
        // static: android.text.TextUtils.equals -> boolean
        result = android.text.TextUtils.equals(v5, v2);
        v2 = result;
        if (v2 != null) goto L_006e;
        v2 = v4.mOnQueryChangeListener; // androidx.appcompat.widget.SearchView$OnQueryTextListener
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v5);
        v3 = result;
        // interface: androidx.appcompat.widget.SearchView$OnQueryTextListener.onQueryTextChange -> boolean
        result = androidx.appcompat.widget.SearchView$OnQueryTextListener.onQueryTextChange(v2, v3);
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v5);
        v2 = result;
        v4.mOldQueryText = v2; // java.lang.CharSequence
        return;
    }

     void onRequestDisallowInterceptTouchEvent(boolean p0) {
        v1 = this;
        // virtual: androidx.appcompat.widget.SearchView.isIconified -> boolean
        result = androidx.appcompat.widget.SearchView.isIconified(v1);
        v0 = result;
        androidx.appcompat.widget.SearchView.updateViewsVisibility(v1, v0);
        androidx.appcompat.widget.SearchView.postUpdateFocusedState(v1);
        v0 = v1.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.hasFocus -> boolean
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.hasFocus(v0);
        v0 = result;
        if (v0 == null) goto L_002e;
        androidx.appcompat.widget.SearchView.forceSuggestionQuery(v1);
        return;
    }

     void onTouchEvent(androidx.recyclerview.widget.RecyclerView p0, android.view.MotionEvent p1) {
        v4 = this;
        v0 = v4.mSearchable; // android.app.SearchableInfo
        if (v0 != null) goto L_000e;
        return;
        v0 = v4.mSearchable; // android.app.SearchableInfo
        // virtual: android.app.SearchableInfo.getVoiceSearchLaunchWebSearch -> boolean
        result = android.app.SearchableInfo.getVoiceSearchLaunchWebSearch(v0);
        v1 = result;
        if (v1 == null) goto L_003a;
        v1 = v4.mVoiceWebSearchIntent; // android.content.Intent
        // direct: androidx.appcompat.widget.SearchView.createVoiceWebSearchIntent -> android.content.Intent
        result = androidx.appcompat.widget.SearchView.createVoiceWebSearchIntent(v4, v1, v0);
        v1 = result;
        // virtual: androidx.appcompat.widget.SearchView.getContext -> android.content.Context
        result = androidx.appcompat.widget.SearchView.getContext(v4);
        v2 = result;
        android.content.Context.startActivity(v2, v1);
        goto L_0062;
        // virtual: android.app.SearchableInfo.getVoiceSearchLaunchRecognizer -> boolean
        result = android.app.SearchableInfo.getVoiceSearchLaunchRecognizer(v0);
        v1 = result;
        if (v1 == null) goto L_0062;
        v1 = v4.mVoiceAppSearchIntent; // android.content.Intent
        // direct: androidx.appcompat.widget.SearchView.createVoiceAppSearchIntent -> android.content.Intent
        result = androidx.appcompat.widget.SearchView.createVoiceAppSearchIntent(v4, v1, v0);
        v1 = result;
        // virtual: androidx.appcompat.widget.SearchView.getContext -> android.content.Context
        result = androidx.appcompat.widget.SearchView.getContext(v4);
        v2 = result;
        android.content.Context.startActivity(v2, v1);
        goto L_0064;
        goto L_007a;
        v1 = exception;
        v2 = "SearchView";
        v3 = "Could not find voice search activity";
        // static: android.util.Log.w -> int
        result = android.util.Log.w(v2, v3);
        return;
    }

    public void SearchView() {
        v0 = this;
        v1 = v6;
        androidx.appcompat.widget.LinearLayoutCompat.onWindowFocusChanged(v0, v1);
        androidx.appcompat.widget.SearchView.postUpdateFocusedState(v0);
        return;
    }

    public void SearchView() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = v2.mClearingFocus; // boolean
        v1 = 0;
        if (v0 == null) goto L_0018;
        return v1;
        // virtual: androidx.appcompat.widget.SearchView.isFocusable -> boolean
        result = androidx.appcompat.widget.SearchView.isFocusable(v2);
        v0 = result;
        if (v0 != null) goto L_0026;
        return v1;
        // virtual: androidx.appcompat.widget.SearchView.isIconified -> boolean
        result = androidx.appcompat.widget.SearchView.isIconified(v2);
        v0 = result;
        if (v0 != null) goto L_004a;
        v0 = v2.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.requestFocus -> boolean
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.requestFocus(v0, v3, v4);
        v0 = result;
        if (v0 == null) goto L_0048;
        androidx.appcompat.widget.SearchView.updateViewsVisibility(v2, v1);
        return v0;
        // super: androidx.appcompat.widget.LinearLayoutCompat.requestFocus -> boolean
        result = androidx.appcompat.widget.LinearLayoutCompat.requestFocus(v2, v3, v4);
        v0 = result;
        return v0;
    }

    public void detach() {
        v0 = this;
        v1 = v6;
        v0.mAppSearchData = v1; // android.os.Bundle
        return;
    }

    public void factorInCreateTime(int p0, long p1) {
        v0 = this;
        v1 = p0;
        if (v1 == null) goto L_0014;
        androidx.appcompat.widget.SearchView.onCloseClicked(v0);
        goto L_001a;
        androidx.appcompat.widget.SearchView.onSearchClicked(v0);
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder getRecycledView(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mIconifiedByDefault; // boolean
        if (v0 != v2) goto L_0012;
        return;
        v1.mIconifiedByDefault = v2; // boolean
        androidx.appcompat.widget.SearchView.updateViewsVisibility(v1, v2);
        androidx.appcompat.widget.SearchView.updateQueryHint(v1);
        return;
    }

    public int getRecycledViewCount(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setImeOptions(v0, v2);
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$RecycledViewPool$ScrapData getScrapDataForType(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setInputType(v0, v2);
        return;
    }

    public void onAdapterChanged(androidx.recyclerview.widget.RecyclerView$Adapter p0, androidx.recyclerview.widget.RecyclerView$Adapter p1, boolean p2) {
        v0 = this;
        v1 = p0;
        v0.mMaxWidth = v1; // int
        androidx.appcompat.widget.SearchView.requestLayout(v0);
        return;
    }

    public void putRecycledView(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v0 = this;
        v1 = p0;
        v0.mOnCloseListener = v1; // androidx.appcompat.widget.SearchView$OnCloseListener
        return;
    }

    public long runningAverage(long p0, long p1) {
        v0 = this;
        v1 = p0;
        v0.mOnQueryTextFocusChangeListener = v1; // android.view.View$OnFocusChangeListener
        return;
    }

    public void setMaxRecycledViews(int p0, int p1) {
        v0 = this;
        v1 = p0;
        v0.mOnQueryChangeListener = v1; // androidx.appcompat.widget.SearchView$OnQueryTextListener
        return;
    }

    public int size() {
        v0 = this;
        v1 = v6;
        v0.mOnSearchClickListener = v1; // android.view.View$OnClickListener
        return;
    }

    public boolean willBindInTime(int p0, long p1, long p2) {
        v0 = this;
        v1 = p0;
        v0.mOnSuggestionListener = v1; // androidx.appcompat.widget.SearchView$OnSuggestionListener
        return;
    }

    public void SearchView(androidx.recyclerview.widget.RecyclerView p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v2.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setText(v0, v3);
        if (v3 == null) goto L_0030;
        v0 = v2.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.length -> int
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.length(v0);
        v1 = result;
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setSelection(v0, v1);
        v2.mUserQuery = v3; // java.lang.CharSequence
        if (v4 == null) goto L_0046;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v3);
        v0 = result;
        if (v0 != null) goto L_0046;
        androidx.appcompat.widget.SearchView.onSubmitQuery(v2);
        return;
    }

    public void addViewHolderToRecycledViewPool(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, boolean p1) {
        v0 = this;
        v1 = p0;
        v0.mQueryHint = v1; // java.lang.CharSequence
        androidx.appcompat.widget.SearchView.updateQueryHint(v0);
        return;
    }

    public void attachAccessibilityDelegateOnBind(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v2 = this;
        v3 = p0;
        v2.mQueryRefinement = v3; // boolean
        v0 = v2.mSuggestionsAdapter; // androidx.cursoradapter.widget.CursorAdapter
        v1 = (v0 instanceof androidx.appcompat.widget.SuggestionsAdapter) ? 1 : 0;
        if (v1 == null) goto L_002c;
        v0 = (androidx.appcompat.widget.SuggestionsAdapter) v0;
        if (v3 == null) goto L_0024;
        v1 = 2;
        goto L_0026;
        v1 = 1;
        androidx.appcompat.widget.SuggestionsAdapter.setQueryRefinement(v0, v1);
        return;
    }

    public void bindViewToPosition(android.view.View p0, int p1) {
        v2 = this;
        v3 = p0;
        v2.mSearchable = v3; // android.app.SearchableInfo
        if (v3 == null) goto L_001c;
        androidx.appcompat.widget.SearchView.updateSearchAutoComplete(v2);
        androidx.appcompat.widget.SearchView.updateQueryHint(v2);
        // direct: androidx.appcompat.widget.SearchView.hasVoiceSearch -> boolean
        result = androidx.appcompat.widget.SearchView.hasVoiceSearch(v2);
        v0 = result;
        v2.mVoiceButtonEnabled = v0; // boolean
        if (v0 == null) goto L_003c;
        v0 = v2.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        v1 = "nm";
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setPrivateImeOptions(v0, v1);
        // virtual: androidx.appcompat.widget.SearchView.isIconified -> boolean
        result = androidx.appcompat.widget.SearchView.isIconified(v2);
        v0 = result;
        androidx.appcompat.widget.SearchView.updateViewsVisibility(v2, v0);
        return;
    }

    public void clear() {
        v1 = this;
        v2 = v7;
        v1.mSubmitButtonEnabled = v2; // boolean
        // virtual: androidx.appcompat.widget.SearchView.isIconified -> boolean
        result = androidx.appcompat.widget.SearchView.isIconified(v1);
        v0 = result;
        androidx.appcompat.widget.SearchView.updateViewsVisibility(v1, v0);
        return;
    }

    public void clearOldPositions() {
        v1 = this;
        v2 = v7;
        v1.mSuggestionsAdapter = v2; // androidx.cursoradapter.widget.CursorAdapter
        v0 = v1.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        androidx.appcompat.widget.SearchView$SearchAutoComplete.setAdapter(v0, v2);
        return;
    }

     void dispatchViewRecycled(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v4 = this;
        v0 = v4.mSearchSrcTextView; // androidx.appcompat.widget.SearchView$SearchAutoComplete
        // virtual: androidx.appcompat.widget.SearchView$SearchAutoComplete.hasFocus -> boolean
        result = androidx.appcompat.widget.SearchView$SearchAutoComplete.hasFocus(v0);
        v0 = result;
        if (v0 == null) goto L_001a;
        v1 = androidx.appcompat.widget.SearchView.FOCUSED_STATE_SET; // static int[]
        goto L_001e;
        v1 = androidx.appcompat.widget.SearchView.EMPTY_STATE_SET; // static int[]
        v2 = v4.mSearchPlate; // android.view.View
        // virtual: android.view.View.getBackground -> android.graphics.drawable.Drawable
        result = android.view.View.getBackground(v2);
        v2 = result;
        if (v2 == null) goto L_0034;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v2, v1);
        v3 = v4.mSubmitArea; // android.view.View
        // virtual: android.view.View.getBackground -> android.graphics.drawable.Drawable
        result = android.view.View.getBackground(v3);
        v3 = result;
        if (v3 == null) goto L_004a;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v3, v1);
        androidx.appcompat.widget.SearchView.invalidate(v4);
        return;
    }

}
