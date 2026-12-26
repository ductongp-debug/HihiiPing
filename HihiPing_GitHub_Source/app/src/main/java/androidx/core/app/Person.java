package androidx.core.app;

// Decompiled from: Landroidx/core/app/Person;
public class Person {

    // --- Static Fields ---
    private static java.lang.String ICON_KEY;
    private static java.lang.String IS_BOT_KEY;
    private static java.lang.String IS_IMPORTANT_KEY;
    private static java.lang.String KEY_KEY;
    private static java.lang.String NAME_KEY;
    private static java.lang.String URI_KEY;

    // --- Instance Fields ---
     androidx.core.graphics.drawable.IconCompat mIcon;
     boolean mIsBot;
     boolean mIsImportant;
     java.lang.String mKey;
     java.lang.CharSequence mName;
     java.lang.String mUri;

    static {
        v0 = "icon";
        androidx.core.app.Person.ICON_KEY = v0; // static java.lang.String
        v0 = "isBot";
        androidx.core.app.Person.IS_BOT_KEY = v0; // static java.lang.String
        v0 = "isImportant";
        androidx.core.app.Person.IS_IMPORTANT_KEY = v0; // static java.lang.String
        v0 = "key";
        androidx.core.app.Person.KEY_KEY = v0; // static java.lang.String
        v0 = "name";
        androidx.core.app.Person.NAME_KEY = v0; // static java.lang.String
        v0 = "uri";
        androidx.core.app.Person.URI_KEY = v0; // static java.lang.String
        return;
    }

     void Person(androidx.core.app.Person$Builder p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = v2.mName; // java.lang.CharSequence
        v1.mName = v0; // java.lang.CharSequence
        v0 = v2.mIcon; // androidx.core.graphics.drawable.IconCompat
        v1.mIcon = v0; // androidx.core.graphics.drawable.IconCompat
        v0 = v2.mUri; // java.lang.String
        v1.mUri = v0; // java.lang.String
        v0 = v2.mKey; // java.lang.String
        v1.mKey = v0; // java.lang.String
        v0 = v2.mIsBot; // boolean
        v1.mIsBot = v0; // boolean
        v0 = v2.mIsImportant; // boolean
        v1.mIsImportant = v0; // boolean
        return;
    }

    public static androidx.core.app.Person fromAndroidPerson(android.app.Person p0) {
        v2 = p0;
        v0 = new androidx.core.app.Person$Builder();
        v0 = /* new androidx.core.app.Person$Builder(); */ androidx.core.app.Person$Builder.<init>(v0);
        // virtual: android.app.Person.getName -> java.lang.CharSequence
        result = android.app.Person.getName(v2);
        v1 = result;
        // virtual: androidx.core.app.Person$Builder.setName -> androidx.core.app.Person$Builder
        result = androidx.core.app.Person$Builder.setName(v0, v1);
        v0 = result;
        // virtual: android.app.Person.getIcon -> android.graphics.drawable.Icon
        result = android.app.Person.getIcon(v2);
        v1 = result;
        if (v1 == null) goto L_003c;
        // virtual: android.app.Person.getIcon -> android.graphics.drawable.Icon
        result = android.app.Person.getIcon(v2);
        v1 = result;
        // static: androidx.core.graphics.drawable.IconCompat.createFromIcon -> androidx.core.graphics.drawable.IconCompat
        result = androidx.core.graphics.drawable.IconCompat.createFromIcon(v1);
        v1 = result;
        goto L_003e;
        v1 = 0;
        // virtual: androidx.core.app.Person$Builder.setIcon -> androidx.core.app.Person$Builder
        result = androidx.core.app.Person$Builder.setIcon(v0, v1);
        v0 = result;
        // virtual: android.app.Person.getUri -> java.lang.String
        result = android.app.Person.getUri(v2);
        v1 = result;
        // virtual: androidx.core.app.Person$Builder.setUri -> androidx.core.app.Person$Builder
        result = androidx.core.app.Person$Builder.setUri(v0, v1);
        v0 = result;
        // virtual: android.app.Person.getKey -> java.lang.String
        result = android.app.Person.getKey(v2);
        v1 = result;
        // virtual: androidx.core.app.Person$Builder.setKey -> androidx.core.app.Person$Builder
        result = androidx.core.app.Person$Builder.setKey(v0, v1);
        v0 = result;
        // virtual: android.app.Person.isBot -> boolean
        result = android.app.Person.isBot(v2);
        v1 = result;
        // virtual: androidx.core.app.Person$Builder.setBot -> androidx.core.app.Person$Builder
        result = androidx.core.app.Person$Builder.setBot(v0, v1);
        v0 = result;
        // virtual: android.app.Person.isImportant -> boolean
        result = android.app.Person.isImportant(v2);
        v1 = result;
        // virtual: androidx.core.app.Person$Builder.setImportant -> androidx.core.app.Person$Builder
        result = androidx.core.app.Person$Builder.setImportant(v0, v1);
        v0 = result;
        // virtual: androidx.core.app.Person$Builder.build -> androidx.core.app.Person
        result = androidx.core.app.Person$Builder.build(v0);
        v0 = result;
        return v0;
    }

    public static androidx.core.app.Person fromBundle(android.os.Bundle p0) {
        v3 = p0;
        v0 = "icon";
        // virtual: android.os.Bundle.getBundle -> android.os.Bundle
        result = android.os.Bundle.getBundle(v3, v0);
        v0 = result;
        v1 = new androidx.core.app.Person$Builder();
        v1 = /* new androidx.core.app.Person$Builder(); */ androidx.core.app.Person$Builder.<init>(v1);
        v2 = "name";
        // virtual: android.os.Bundle.getCharSequence -> java.lang.CharSequence
        result = android.os.Bundle.getCharSequence(v3, v2);
        v2 = result;
        // virtual: androidx.core.app.Person$Builder.setName -> androidx.core.app.Person$Builder
        result = androidx.core.app.Person$Builder.setName(v1, v2);
        v1 = result;
        if (v0 == null) goto L_0040;
        // static: androidx.core.graphics.drawable.IconCompat.createFromBundle -> androidx.core.graphics.drawable.IconCompat
        result = androidx.core.graphics.drawable.IconCompat.createFromBundle(v0);
        v2 = result;
        goto L_0042;
        v2 = 0;
        // virtual: androidx.core.app.Person$Builder.setIcon -> androidx.core.app.Person$Builder
        result = androidx.core.app.Person$Builder.setIcon(v1, v2);
        v1 = result;
        v2 = "uri";
        // virtual: android.os.Bundle.getString -> java.lang.String
        result = android.os.Bundle.getString(v3, v2);
        v2 = result;
        // virtual: androidx.core.app.Person$Builder.setUri -> androidx.core.app.Person$Builder
        result = androidx.core.app.Person$Builder.setUri(v1, v2);
        v1 = result;
        v2 = "key";
        // virtual: android.os.Bundle.getString -> java.lang.String
        result = android.os.Bundle.getString(v3, v2);
        v2 = result;
        // virtual: androidx.core.app.Person$Builder.setKey -> androidx.core.app.Person$Builder
        result = androidx.core.app.Person$Builder.setKey(v1, v2);
        v1 = result;
        v2 = "isBot";
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v3, v2);
        v2 = result;
        // virtual: androidx.core.app.Person$Builder.setBot -> androidx.core.app.Person$Builder
        result = androidx.core.app.Person$Builder.setBot(v1, v2);
        v1 = result;
        v2 = "isImportant";
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v3, v2);
        v2 = result;
        // virtual: androidx.core.app.Person$Builder.setImportant -> androidx.core.app.Person$Builder
        result = androidx.core.app.Person$Builder.setImportant(v1, v2);
        v1 = result;
        // virtual: androidx.core.app.Person$Builder.build -> androidx.core.app.Person
        result = androidx.core.app.Person$Builder.build(v1);
        v1 = result;
        return v1;
    }

    public android.text.TextUtils$TruncateAt getEllipsize() {
        v1 = this;
        v0 = v1.mIcon; // androidx.core.graphics.drawable.IconCompat
        return v0;
    }

    public void getFocusedRect(android.graphics.Rect p0) {
        v1 = this;
        v0 = v1.mKey; // java.lang.String
        return v0;
    }

    public com.google.android.material.animation.MotionSpec getHideMotionSpec() {
        v1 = this;
        v0 = v1.mName; // java.lang.CharSequence
        return v0;
    }

    public float getIconEndPadding() {
        v1 = this;
        v0 = v1.mUri; // java.lang.String
        return v0;
    }

    public float getIconStartPadding() {
        v1 = this;
        v0 = v1.mIsBot; // boolean
        return v0;
    }

    public int getId() {
        v1 = this;
        v0 = v1.mIsImportant; // boolean
        return v0;
    }

    public int getPaddingBottom() {
        v2 = this;
        v0 = new android.app.Person$Builder();
        v0 = /* new android.app.Person$Builder(); */ android.app.Person$Builder.<init>(v0);
        // virtual: androidx.core.app.Person.getName -> java.lang.CharSequence
        result = androidx.core.app.Person.getName(v2);
        v1 = result;
        // virtual: android.app.Person$Builder.setName -> android.app.Person$Builder
        result = android.app.Person$Builder.setName(v0, v1);
        v0 = result;
        // virtual: androidx.core.app.Person.getIcon -> androidx.core.graphics.drawable.IconCompat
        result = androidx.core.app.Person.getIcon(v2);
        v1 = result;
        if (v1 == null) goto L_003c;
        // virtual: androidx.core.app.Person.getIcon -> androidx.core.graphics.drawable.IconCompat
        result = androidx.core.app.Person.getIcon(v2);
        v1 = result;
        // virtual: androidx.core.graphics.drawable.IconCompat.toIcon -> android.graphics.drawable.Icon
        result = androidx.core.graphics.drawable.IconCompat.toIcon(v1);
        v1 = result;
        goto L_003e;
        v1 = 0;
        // virtual: android.app.Person$Builder.setIcon -> android.app.Person$Builder
        result = android.app.Person$Builder.setIcon(v0, v1);
        v0 = result;
        // virtual: androidx.core.app.Person.getUri -> java.lang.String
        result = androidx.core.app.Person.getUri(v2);
        v1 = result;
        // virtual: android.app.Person$Builder.setUri -> android.app.Person$Builder
        result = android.app.Person$Builder.setUri(v0, v1);
        v0 = result;
        // virtual: androidx.core.app.Person.getKey -> java.lang.String
        result = androidx.core.app.Person.getKey(v2);
        v1 = result;
        // virtual: android.app.Person$Builder.setKey -> android.app.Person$Builder
        result = android.app.Person$Builder.setKey(v0, v1);
        v0 = result;
        // virtual: androidx.core.app.Person.isBot -> boolean
        result = androidx.core.app.Person.isBot(v2);
        v1 = result;
        // virtual: android.app.Person$Builder.setBot -> android.app.Person$Builder
        result = android.app.Person$Builder.setBot(v0, v1);
        v0 = result;
        // virtual: androidx.core.app.Person.isImportant -> boolean
        result = androidx.core.app.Person.isImportant(v2);
        v1 = result;
        // virtual: android.app.Person$Builder.setImportant -> android.app.Person$Builder
        result = android.app.Person$Builder.setImportant(v0, v1);
        v0 = result;
        // virtual: android.app.Person$Builder.build -> android.app.Person
        result = android.app.Person$Builder.build(v0);
        v0 = result;
        return v0;
    }

    public int getPaddingTop() {
        v1 = this;
        v0 = new androidx.core.app.Person$Builder();
        v0 = /* new androidx.core.app.Person$Builder(v1); */ androidx.core.app.Person$Builder.<init>(v0, v1);
        return v0;
    }

    public android.text.TextPaint getPaint() {
        v3 = this;
        v0 = new android.os.Bundle();
        v0 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v0);
        v1 = v3.mName; // java.lang.CharSequence
        v2 = "name";
        android.os.Bundle.putCharSequence(v0, v2, v1);
        v1 = v3.mIcon; // androidx.core.graphics.drawable.IconCompat
        if (v1 == null) goto L_0030;
        // virtual: androidx.core.graphics.drawable.IconCompat.toBundle -> android.os.Bundle
        result = androidx.core.graphics.drawable.IconCompat.toBundle(v1);
        v1 = result;
        goto L_0032;
        v1 = 0;
        v2 = "icon";
        android.os.Bundle.putBundle(v0, v2, v1);
        v1 = v3.mUri; // java.lang.String
        v2 = "uri";
        android.os.Bundle.putString(v0, v2, v1);
        v1 = v3.mKey; // java.lang.String
        v2 = "key";
        android.os.Bundle.putString(v0, v2, v1);
        v1 = v3.mIsBot; // boolean
        v2 = "isBot";
        android.os.Bundle.putBoolean(v0, v2, v1);
        v1 = v3.mIsImportant; // boolean
        v2 = "isImportant";
        android.os.Bundle.putBoolean(v0, v2, v1);
        return v0;
    }

}
