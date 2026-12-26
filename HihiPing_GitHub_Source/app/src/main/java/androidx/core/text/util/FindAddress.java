package androidx.core.text.util;

// Decompiled from: Landroidx/core/text/util/FindAddress;
 class FindAddress {

    // --- Static Fields ---
    private static java.lang.String HOUSE_COMPONENT;
    private static java.lang.String HOUSE_END;
    private static java.lang.String HOUSE_POST_DELIM;
    private static java.lang.String HOUSE_PRE_DELIM;
    private static final int MAX_ADDRESS_LINES;
    private static final int MAX_ADDRESS_WORDS;
    private static final int MAX_LOCATION_NAME_DISTANCE;
    private static final int MIN_ADDRESS_WORDS;
    private static java.lang.String NL;
    private static java.lang.String SP;
    private static java.lang.String WORD_DELIM;
    private static java.lang.String WORD_END;
    private static java.lang.String WS;
    private static final int kMaxAddressNameWordLength;
    private static final java.util.regex.Pattern sHouseNumberRe;
    private static final java.util.regex.Pattern sLocationNameRe;
    private static final java.util.regex.Pattern sStateRe;
    private static final androidx.core.text.util.FindAddress$ZipRange[] sStateZipCodeRanges;
    private static final java.util.regex.Pattern sSuffixedNumberRe;
    private static final java.util.regex.Pattern sWordRe;
    private static final java.util.regex.Pattern sZipCodeRe;

    static {
        v0 = "(?:one|\\d+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)";
        androidx.core.text.util.FindAddress.HOUSE_COMPONENT = v0; // static java.lang.String
        v0 = "(?=[,\"'\t          �";
        androidx.core.text.util.FindAddress.HOUSE_END = v0; // static java.lang.String
        v0 = ",\"'\t         ";
        androidx.core.text.util.FindAddress.HOUSE_POST_DELIM = v0; // static java.lang.String
        v0 = ":,\"'\t         ";
        androidx.core.text.util.FindAddress.HOUSE_PRE_DELIM = v0; // static java.lang.String
        v0 = "\n\r�";
        androidx.core.text.util.FindAddress.NL = v0; // static java.lang.String
        v0 = "\t      �";
        androidx.core.text.util.FindAddress.SP = v0; // static java.lang.String
        v0 = ",*•\t        �";
        androidx.core.text.util.FindAddress.WORD_DELIM = v0; // static java.lang.String
        v0 = "(?=[,*•\t         �";
        androidx.core.text.util.FindAddress.WORD_END = v0; // static java.lang.String
        v0 = "\t         ";
        androidx.core.text.util.FindAddress.WS = v0; // static java.lang.String
        v0 = 59;
        v0 = new androidx.core.text.util.FindAddress$ZipRange[v0];
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v2 = 99;
        v3 = -1;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v2, v2, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v2, v2, v3, v3);
        v4 = 0;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v5 = 35;
        v6 = 36;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v5, v6, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v5, v6, v3, v3);
        v5 = 1;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v6 = 71;
        v7 = 72;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v6, v7, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v6, v7, v3, v3);
        v6 = 2;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v7 = 96;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v7, v7, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v7, v7, v3, v3);
        v8 = 3;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v9 = 85;
        v10 = 86;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v9, v10, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v9, v10, v3, v3);
        v9 = 4;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v10 = 90;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v10, v7, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v10, v7, v3, v3);
        v10 = 5;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v11 = 80;
        v12 = 81;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v11, v12, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v11, v12, v3, v3);
        v11 = 6;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v11, v11, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v11, v11, v3, v3);
        v12 = 7;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v12 = 20;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v12, v12, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v12, v12, v3, v3);
        v13 = 8;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v13 = 19;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v13, v13, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v13, v13, v3, v3);
        v14 = 9;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v15 = 32;
        v2 = 34;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v15, v2, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v15, v2, v3, v3);
        v2 = 10;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v7, v7, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v7, v7, v3, v3);
        v2 = 11;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v2 = 30;
        v15 = 31;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v2, v15, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v2, v15, v3, v3);
        v2 = 12;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v7, v7, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v7, v7, v3, v3);
        v2 = 13;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v7, v7, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v7, v7, v3, v3);
        v2 = 14;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v2 = 50;
        v15 = 52;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v2, v15, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v2, v15, v3, v3);
        v2 = 15;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v2 = 83;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v2, v2, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v2, v2, v3, v3);
        v15 = 16;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v15 = 60;
        v2 = 62;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v15, v2, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v15, v2, v3, v3);
        v2 = 17;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v2 = 46;
        v15 = 47;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v2, v15, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v2, v15, v3, v3);
        v2 = 18;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v2 = 66;
        v15 = 67;
        v10 = 73;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v2, v15, v10, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v2, v15, v10, v3);
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v2 = 40;
        v10 = 42;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v2, v10, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v2, v10, v3, v3);
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v2 = 70;
        v10 = 71;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v2, v10, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v2, v10, v3, v3);
        v2 = 21;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v5, v6, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v5, v6, v3, v3);
        v2 = 22;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v2 = 21;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v12, v2, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v12, v2, v3, v3);
        v2 = 23;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v8, v9, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v8, v9, v3, v3);
        v2 = 24;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v7, v7, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v7, v7, v3, v3);
        v5 = 25;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v5 = 48;
        v10 = 49;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v5, v10, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v5, v10, v3, v3);
        v5 = 26;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v5 = 55;
        v10 = 56;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v5, v10, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v5, v10, v3, v3);
        v15 = 27;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v15 = 63;
        v2 = 65;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v15, v2, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v15, v2, v3, v3);
        v2 = 28;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v7, v7, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v7, v7, v3, v3);
        v2 = 29;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v15 = 38;
        v12 = 39;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v15, v12, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v15, v12, v3, v3);
        v12 = 30;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v5, v10, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v5, v10, v3, v3);
        v12 = 31;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v12 = 27;
        v10 = 28;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v12, v10, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v12, v10, v3, v3);
        v10 = 32;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v10 = 58;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v10, v10, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v10, v10, v3, v3);
        v12 = 33;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v12 = 68;
        v10 = 69;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v12, v10, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v12, v10, v3, v3);
        v10 = 34;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v8, v9, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v8, v9, v3, v3);
        v8 = 35;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v8 = 7;
        v9 = 8;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v8, v9, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v8, v9, v3, v3);
        v8 = 36;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v8 = 87;
        v9 = 88;
        v10 = 86;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v8, v9, v10, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v8, v9, v10, v3);
        v8 = 37;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v8 = 89;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v9, v8, v7, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v9, v8, v7, v3);
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v8 = 10;
        v10 = 14;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v8, v10, v4, v11); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v8, v10, v4, v11);
        v8 = 39;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v8 = 43;
        v10 = 45;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v8, v10, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v8, v10, v3, v3);
        v8 = 40;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v8 = 73;
        v10 = 74;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v8, v10, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v8, v10, v3, v3);
        v8 = 41;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v8 = 97;
        v10 = 97;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v8, v10, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v8, v10, v3, v3);
        v8 = 42;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v8 = 15;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v8, v13, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v8, v13, v3, v3);
        v8 = 43;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v11, v11, v4, v14); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v11, v11, v4, v14);
        v4 = 44;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v7, v7, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v7, v7, v3, v3);
        v4 = 45;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v6, v6, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v6, v6, v3, v3);
        v4 = 46;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v2, v2, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v2, v2, v3, v3);
        v2 = 47;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v2 = 57;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v2, v2, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v2, v2, v3, v3);
        v4 = 48;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v4 = 37;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v4, v15, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v4, v15, v3, v3);
        v4 = 49;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v4 = 75;
        v7 = 79;
        v8 = 87;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v4, v7, v8, v9); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v4, v7, v8, v9);
        v4 = 50;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v4 = 84;
        v7 = 84;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v4, v7, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v4, v7, v3, v3);
        v4 = 51;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v4 = 22;
        v7 = 24;
        v8 = 20;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v4, v7, v8, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v4, v7, v8, v3);
        v4 = 52;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v11, v14, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v11, v14, v3, v3);
        v4 = 53;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v4 = 5;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v4, v4, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v4, v4, v3, v3);
        v4 = 54;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v4 = 98;
        v7 = 99;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v4, v7, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v4, v7, v3, v3);
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v4 = 53;
        v5 = 54;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v4, v5, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v4, v5, v3, v3);
        v4 = 56;
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v4 = 26;
        v5 = 24;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v5, v4, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v5, v4, v3, v3);
        v0[v0] = v1;
        v1 = new androidx.core.text.util.FindAddress$ZipRange();
        v2 = 82;
        v4 = 83;
        v1 = /* new androidx.core.text.util.FindAddress$ZipRange(v2, v4, v3, v3); */ androidx.core.text.util.FindAddress$ZipRange.<init>(v1, v2, v4, v3, v3);
        v2 = 58;
        v0[v0] = v1;
        androidx.core.text.util.FindAddress.sStateZipCodeRanges = v0; // static androidx.core.text.util.FindAddress$ZipRange[]
        v0 = "[^,*•\t                　\n\r  ";
        // static: java.util.regex.Pattern.compile -> java.util.regex.Pattern
        result = java.util.regex.Pattern.compile(v0, v6);
        v0 = result;
        androidx.core.text.util.FindAddress.sWordRe = v0; // static java.util.regex.Pattern
        v0 = "(?:one|\\d+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)(?:-(?:one|\\d+([a-z](?=[^a-z]|$)|st|nd|rd|th)?))*(?=[,\"'\t          �";
        // static: java.util.regex.Pattern.compile -> java.util.regex.Pattern
        result = java.util.regex.Pattern.compile(v0, v6);
        v0 = result;
        androidx.core.text.util.FindAddress.sHouseNumberRe = v0; // static java.util.regex.Pattern
        v0 = "(?:(ak|alaska)|(al|alabama)|(ar|arkansas)|(as|american[\t                　]+samoa)|(az|arizona)|(ca|california)|(co|colorado)|(ct|connecticut)|(dc|district[\t                　]+of[\t                　]+columbia)|(de|delaware)|(fl|florida)|(fm|federated[\t                　]+states[\t                　]+of[\t                　]+micronesia)|(ga|georgia)|(gu|guam)|(hi|hawaii)|(ia|iowa)|(id|idaho)|(il|illinois)|(in|indiana)|(ks|kansas)|(ky|kentucky)|(la|louisiana)|(ma|massachusetts)|(md|maryland)|(me|maine)|(mh|marshall[\t                　]+islands)|(mi|michigan)|(mn|minnesota)|(mo|missouri)|(mp|northern[\t                　]+mariana[\t                　]+islands)|(ms|mississippi)|(mt|montana)|(nc|north[\t                　]+carolina)|(nd|north[\t                　]+dakota)|(ne|nebraska)|(nh|new[\t                　]+hampshire)|(nj|new[\t                　]+jersey)|(nm|new[\t                　]+mexico)|(nv|nevada)|(ny|new[\t           �";
        // static: java.util.regex.Pattern.compile -> java.util.regex.Pattern
        result = java.util.regex.Pattern.compile(v0, v6);
        v0 = result;
        androidx.core.text.util.FindAddress.sStateRe = v0; // static java.util.regex.Pattern
        v0 = "(?:alley|annex|arcade|ave[.]?|avenue|alameda|bayou|beach|bend|bluffs?|bottom|boulevard|branch|bridge|brooks?|burgs?|bypass|broadway|camino|camp|canyon|cape|causeway|centers?|circles?|cliffs?|club|common|corners?|course|courts?|coves?|creek|crescent|crest|crossing|crossroad|curve|circulo|dale|dam|divide|drives?|estates?|expressway|extensions?|falls?|ferry|fields?|flats?|fords?|forest|forges?|forks?|fort|freeway|gardens?|gateway|glens?|greens?|groves?|harbors?|haven|heights|highway|hills?|hollow|inlet|islands?|isle|junctions?|keys?|knolls?|lakes?|land|landing|lane|lights?|loaf|locks?|lodge|loop|mall|manors?|meadows?|mews|mills?|mission|motorway|mount|mountains?|neck|orchard|oval|overpass|parks?|parkways?|pass|passage|path|pike|pines?|plains?|plaza|points?|ports?|prairie|privada|radial|ramp|ranch|rapids?|rd[.]?|rest|ridges?|river|roads?|route|row|rue|run|shoals?|shores?|skyway|springs?|spurs?|squares?|station|stravenue|stream|st[.]?|streets?|summit|speedway|terrace|throughway|trace|track|trafficway|trail|tunnel|turnpike|underpass|unions?|valleys?|viaduct|views?|villages?|ville|vista|walks?|wall|ways?|wells?|xing|xrd)(?=[,*•\t         �";
        // static: java.util.regex.Pattern.compile -> java.util.regex.Pattern
        result = java.util.regex.Pattern.compile(v0, v6);
        v0 = result;
        androidx.core.text.util.FindAddress.sLocationNameRe = v0; // static java.util.regex.Pattern
        v0 = "(\\d+)(st|nd|rd|th)";
        // static: java.util.regex.Pattern.compile -> java.util.regex.Pattern
        result = java.util.regex.Pattern.compile(v0, v6);
        v0 = result;
        androidx.core.text.util.FindAddress.sSuffixedNumberRe = v0; // static java.util.regex.Pattern
        v0 = "(?:\\d{5}(?:-\\d{4})?)(?=[,*•\t         �";
        // static: java.util.regex.Pattern.compile -> java.util.regex.Pattern
        result = java.util.regex.Pattern.compile(v0, v6);
        v0 = result;
        androidx.core.text.util.FindAddress.sZipCodeRe = v0; // static java.util.regex.Pattern
        return;
    }

    private void FindAddress() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static int attemptMatch(java.lang.String p0, java.util.regex.MatchResult p1) {
        v13 = p0;
        v14 = p1;
        v0 = -1;
        v1 = -1;
        // interface: java.util.regex.MatchResult.end -> int
        result = java.util.regex.MatchResult.end(v14);
        v2 = result;
        v3 = 1;
        v4 = 1;
        v5 = 0;
        v6 = 1;
        v7 = "";
        v8 = androidx.core.text.util.FindAddress.sWordRe; // static java.util.regex.Pattern
        // virtual: java.util.regex.Pattern.matcher -> java.util.regex.Matcher
        result = java.util.regex.Pattern.matcher(v8, v13);
        v8 = result;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v13);
        v9 = result;
        if (v2 >= v9) goto L_01ba;
        // virtual: java.util.regex.Matcher.find -> boolean
        result = java.util.regex.Matcher.find(v8, v2);
        v9 = result;
        if (v9 != null) goto L_0050;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v13);
        v9 = result;
        v9 = -v9;
        return v9;
        // virtual: java.util.regex.Matcher.end -> int
        result = java.util.regex.Matcher.end(v8);
        v9 = result;
        // virtual: java.util.regex.Matcher.start -> int
        result = java.util.regex.Matcher.start(v8);
        v10 = result;
        v9 -= v10;
        v10 = 25;
        if (v9 <= v10) goto L_0076;
        // virtual: java.util.regex.Matcher.end -> int
        result = java.util.regex.Matcher.end(v8);
        v9 = result;
        v9 = -v9;
        return v9;
        // virtual: java.util.regex.Matcher.start -> int
        result = java.util.regex.Matcher.start(v8);
        v9 = result;
        v10 = -1;
        if (v2 >= v9) goto L_00aa;
        v9 = v2 + 1;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v13, v2);
        v2 = result;
        v11 = "\n\r�";
        // virtual: java.lang.String.indexOf -> int
        result = java.lang.String.indexOf(v11, v2);
        v2 = result;
        if (v2 == v10) goto L_00a6;
        v3 = v3 + 1;
        v2 = v9;
        goto L_0076;
        v9 = 5;
        if (v3 <= v9) goto L_00b4;
        goto L_01ba;
        v6 = v6 + 1;
        v11 = 14;
        if (v6 <= v11) goto L_00c4;
        goto L_01ba;
        // static: androidx.core.text.util.FindAddress.matchHouseNumber -> java.util.regex.MatchResult
        result = androidx.core.text.util.FindAddress.matchHouseNumber(v13, v2);
        v11 = result;
        v12 = 0;
        if (v11 == null) goto L_00e8;
        if (v4 == null) goto L_00e0;
        v9 = 1;
        if (v3 <= v9) goto L_00e0;
        v9 = -v2;
        return v9;
        if (v0 != v10) goto L_01a6;
        v0 = v2;
        goto L_01a6;
        v4 = 0;
        // virtual: java.util.regex.Matcher.group -> java.lang.String
        result = java.util.regex.Matcher.group(v8, v12);
        v10 = result;
        // static: androidx.core.text.util.FindAddress.isValidLocationName -> boolean
        result = androidx.core.text.util.FindAddress.isValidLocationName(v10);
        v10 = result;
        if (v10 == null) goto L_0102;
        v5 = 1;
        goto L_01a6;
        if (v6 != v9) goto L_0114;
        if (v5 != null) goto L_0114;
        // virtual: java.util.regex.Matcher.end -> int
        result = java.util.regex.Matcher.end(v8);
        v2 = result;
        goto L_01ba;
        if (v5 == null) goto L_01a6;
        v9 = 4;
        if (v6 <= v9) goto L_01a6;
        // static: androidx.core.text.util.FindAddress.matchState -> java.util.regex.MatchResult
        result = androidx.core.text.util.FindAddress.matchState(v13, v2);
        v9 = result;
        if (v9 == null) goto L_01a6;
        v10 = "et";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v7, v10);
        v10 = result;
        if (v10 == null) goto L_0160;
        // interface: java.util.regex.MatchResult.group -> java.lang.String
        result = java.util.regex.MatchResult.group(v9, v12);
        v10 = result;
        v11 = "al";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v10, v11);
        v10 = result;
        if (v10 == null) goto L_0160;
        // interface: java.util.regex.MatchResult.end -> int
        result = java.util.regex.MatchResult.end(v9);
        v2 = result;
        goto L_01ba;
        v10 = androidx.core.text.util.FindAddress.sWordRe; // static java.util.regex.Pattern
        // virtual: java.util.regex.Pattern.matcher -> java.util.regex.Matcher
        result = java.util.regex.Pattern.matcher(v10, v13);
        v10 = result;
        // interface: java.util.regex.MatchResult.end -> int
        result = java.util.regex.MatchResult.end(v9);
        v11 = result;
        // virtual: java.util.regex.Matcher.find -> boolean
        result = java.util.regex.Matcher.find(v10, v11);
        v11 = result;
        if (v11 == null) goto L_019e;
        // virtual: java.util.regex.Matcher.group -> java.lang.String
        result = java.util.regex.Matcher.group(v10, v12);
        v11 = result;
        // static: androidx.core.text.util.FindAddress.isValidZipCode -> boolean
        result = androidx.core.text.util.FindAddress.isValidZipCode(v11, v9);
        v11 = result;
        if (v11 == null) goto L_01a6;
        // virtual: java.util.regex.Matcher.end -> int
        result = java.util.regex.Matcher.end(v10);
        v11 = result;
        return v11;
        // interface: java.util.regex.MatchResult.end -> int
        result = java.util.regex.MatchResult.end(v9);
        v1 = result;
        // virtual: java.util.regex.Matcher.group -> java.lang.String
        result = java.util.regex.Matcher.group(v8, v12);
        v7 = result;
        // virtual: java.util.regex.Matcher.end -> int
        result = java.util.regex.Matcher.end(v8);
        v2 = result;
        goto L_002c;
        if (v1 <= 0) goto L_01c0;
        return v1;
        if (v0 <= 0) goto L_01c8;
        v9 = v0;
        goto L_01ca;
        v9 = v2;
        v9 = -v9;
        return v9;
    }

    private static boolean checkHouseNumber(java.lang.String p0) {
        v7 = p0;
        v0 = 0;
        v1 = 0;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v7);
        v2 = result;
        if (v1 >= v2) goto L_0032;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v7, v1);
        v2 = result;
        // static: java.lang.Character.isDigit -> boolean
        result = java.lang.Character.isDigit(v2);
        v2 = result;
        if (v2 == null) goto L_002c;
        v0 = v0 + 1;
        v1 = v1 + 1;
        goto L_0008;
        v1 = 5;
        v2 = 0;
        if (v0 <= v1) goto L_003c;
        return v2;
        v1 = androidx.core.text.util.FindAddress.sSuffixedNumberRe; // static java.util.regex.Pattern
        // virtual: java.util.regex.Pattern.matcher -> java.util.regex.Matcher
        result = java.util.regex.Pattern.matcher(v1, v7);
        v1 = result;
        // virtual: java.util.regex.Matcher.find -> boolean
        result = java.util.regex.Matcher.find(v1);
        v3 = result;
        v4 = 1;
        if (v3 == null) goto L_00fa;
        // virtual: java.util.regex.Matcher.group -> java.lang.String
        result = java.util.regex.Matcher.group(v1, v4);
        v3 = result;
        // static: java.lang.Integer.parseInt -> int
        result = java.lang.Integer.parseInt(v3);
        v3 = result;
        if (v3 != null) goto L_006c;
        return v2;
        v2 = 2;
        // virtual: java.util.regex.Matcher.group -> java.lang.String
        result = java.util.regex.Matcher.group(v1, v2);
        v2 = result;
        // static: java.util.Locale.getDefault -> java.util.Locale
        result = java.util.Locale.getDefault();
        v4 = result;
        // virtual: java.lang.String.toLowerCase -> java.lang.String
        result = java.lang.String.toLowerCase(v2, v4);
        v2 = result;
        v4 = v3 % 10;
        v5 = "th";
        switch (v4) { /* packed/sparse-switch */ }
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v5);
        v4 = result;
        return v4;
        v4 = v3 % 100;
        v6 = 13;
        if (v4 != v6) goto L_00ae;
        goto L_00b4;
        v5 = "rd";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v5);
        v4 = result;
        return v4;
        v4 = v3 % 100;
        v6 = 12;
        if (v4 != v6) goto L_00cc;
        goto L_00d2;
        v5 = "nd";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v5);
        v4 = result;
        return v4;
        v4 = v3 % 100;
        v6 = 11;
        if (v4 != v6) goto L_00ea;
        goto L_00f0;
        v5 = "st";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v5);
        v4 = result;
        return v4;
        return v4;
        v1 = v0;
        // fill-array-data v0
        v0 = v0;
    }

    static java.lang.String findAddress(java.lang.String p0) {
        v4 = p0;
        v0 = androidx.core.text.util.FindAddress.sHouseNumberRe; // static java.util.regex.Pattern
        // virtual: java.util.regex.Pattern.matcher -> java.util.regex.Matcher
        result = java.util.regex.Pattern.matcher(v0, v4);
        v0 = result;
        v1 = 0;
        // virtual: java.util.regex.Matcher.find -> boolean
        result = java.util.regex.Matcher.find(v0, v1);
        v2 = result;
        if (v2 == null) goto L_0060;
        v2 = 0;
        // virtual: java.util.regex.Matcher.group -> java.lang.String
        result = java.util.regex.Matcher.group(v0, v2);
        v2 = result;
        // static: androidx.core.text.util.FindAddress.checkHouseNumber -> boolean
        result = androidx.core.text.util.FindAddress.checkHouseNumber(v2);
        v2 = result;
        if (v2 == null) goto L_0056;
        // virtual: java.util.regex.Matcher.start -> int
        result = java.util.regex.Matcher.start(v0);
        v1 = result;
        // static: androidx.core.text.util.FindAddress.attemptMatch -> int
        result = androidx.core.text.util.FindAddress.attemptMatch(v4, v0);
        v2 = result;
        if (v2 <= 0) goto L_0052;
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v4, v1, v2);
        v3 = result;
        return v3;
        v1 = -v2;
        goto L_0012;
        // virtual: java.util.regex.Matcher.end -> int
        result = java.util.regex.Matcher.end(v0);
        v1 = result;
        goto L_0012;
        v2 = 0;
        return v2;
    }

    public static boolean isValidLocationName(java.lang.String p0) {
        v1 = p0;
        v0 = androidx.core.text.util.FindAddress.sLocationNameRe; // static java.util.regex.Pattern
        // virtual: java.util.regex.Pattern.matcher -> java.util.regex.Matcher
        result = java.util.regex.Pattern.matcher(v0, v1);
        v0 = result;
        // virtual: java.util.regex.Matcher.matches -> boolean
        result = java.util.regex.Matcher.matches(v0);
        v0 = result;
        return v0;
    }

    public static boolean isValidZipCode(java.lang.String p0) {
        v1 = p0;
        v0 = androidx.core.text.util.FindAddress.sZipCodeRe; // static java.util.regex.Pattern
        // virtual: java.util.regex.Pattern.matcher -> java.util.regex.Matcher
        result = java.util.regex.Pattern.matcher(v0, v1);
        v0 = result;
        // virtual: java.util.regex.Matcher.matches -> boolean
        result = java.util.regex.Matcher.matches(v0);
        v0 = result;
        return v0;
    }

    public static boolean isValidZipCode(java.lang.String p0, java.lang.String p1) {
        v1 = p0;
        v2 = p1;
        v0 = 0;
        // static: androidx.core.text.util.FindAddress.matchState -> java.util.regex.MatchResult
        result = androidx.core.text.util.FindAddress.matchState(v2, v0);
        v0 = result;
        // static: androidx.core.text.util.FindAddress.isValidZipCode -> boolean
        result = androidx.core.text.util.FindAddress.isValidZipCode(v1, v0);
        v0 = result;
        return v0;
    }

    private static boolean isValidZipCode(java.lang.String p0, java.util.regex.MatchResult p1) {
        v3 = p0;
        v4 = p1;
        v0 = 0;
        if (v4 != null) goto L_0010;
        return v0;
        // interface: java.util.regex.MatchResult.groupCount -> int
        result = java.util.regex.MatchResult.groupCount(v4);
        v1 = result;
        if (v1 <= 0) goto L_0034;
        v2 = v1 + -1;
        // interface: java.util.regex.MatchResult.group -> java.lang.String
        result = java.util.regex.MatchResult.group(v4, v1);
        v1 = result;
        if (v1 == null) goto L_0030;
        v1 = v2;
        goto L_0034;
        v1 = v2;
        goto L_0018;
        v2 = androidx.core.text.util.FindAddress.sZipCodeRe; // static java.util.regex.Pattern
        // virtual: java.util.regex.Pattern.matcher -> java.util.regex.Matcher
        result = java.util.regex.Pattern.matcher(v2, v3);
        v2 = result;
        // virtual: java.util.regex.Matcher.matches -> boolean
        result = java.util.regex.Matcher.matches(v2);
        v2 = result;
        if (v2 == null) goto L_0064;
        v2 = androidx.core.text.util.FindAddress.sStateZipCodeRanges; // static androidx.core.text.util.FindAddress$ZipRange[]
        v2 = v0[v2];
        // virtual: androidx.core.text.util.FindAddress$ZipRange.matches -> boolean
        result = androidx.core.text.util.FindAddress$ZipRange.matches(v2, v3);
        v2 = result;
        if (v2 == null) goto L_0064;
        v0 = 1;
        goto L_0066;
        return v0;
    }

    public static java.util.regex.MatchResult matchHouseNumber(java.lang.String p0, int p1) {
        v4 = p0;
        v5 = p1;
        v0 = 0;
        if (v5 <= 0) goto L_0030;
        v1 = v5 + -1;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v4, v1);
        v1 = result;
        v2 = ":,\"'\t         ";
        // virtual: java.lang.String.indexOf -> int
        result = java.lang.String.indexOf(v2, v1);
        v1 = result;
        v2 = -1;
        if (v1 != v2) goto L_0030;
        return v0;
        v1 = androidx.core.text.util.FindAddress.sHouseNumberRe; // static java.util.regex.Pattern
        // virtual: java.util.regex.Pattern.matcher -> java.util.regex.Matcher
        result = java.util.regex.Pattern.matcher(v1, v4);
        v1 = result;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v4);
        v2 = result;
        // virtual: java.util.regex.Matcher.region -> java.util.regex.Matcher
        result = java.util.regex.Matcher.region(v1, v5, v2);
        v1 = result;
        // virtual: java.util.regex.Matcher.lookingAt -> boolean
        result = java.util.regex.Matcher.lookingAt(v1);
        v2 = result;
        if (v2 == null) goto L_0078;
        // virtual: java.util.regex.Matcher.toMatchResult -> java.util.regex.MatchResult
        result = java.util.regex.Matcher.toMatchResult(v1);
        v2 = result;
        v3 = 0;
        // interface: java.util.regex.MatchResult.group -> java.lang.String
        result = java.util.regex.MatchResult.group(v2, v3);
        v3 = result;
        // static: androidx.core.text.util.FindAddress.checkHouseNumber -> boolean
        result = androidx.core.text.util.FindAddress.checkHouseNumber(v3);
        v3 = result;
        if (v3 == null) goto L_0078;
        return v2;
        return v0;
    }

    public static java.util.regex.MatchResult matchState(java.lang.String p0, int p1) {
        v3 = p0;
        v4 = p1;
        v0 = 0;
        if (v4 <= 0) goto L_0030;
        v1 = v4 + -1;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v3, v1);
        v1 = result;
        v2 = ",*•\t        �";
        // virtual: java.lang.String.indexOf -> int
        result = java.lang.String.indexOf(v2, v1);
        v1 = result;
        v2 = -1;
        if (v1 != v2) goto L_0030;
        return v0;
        v1 = androidx.core.text.util.FindAddress.sStateRe; // static java.util.regex.Pattern
        // virtual: java.util.regex.Pattern.matcher -> java.util.regex.Matcher
        result = java.util.regex.Pattern.matcher(v1, v3);
        v1 = result;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v3);
        v2 = result;
        // virtual: java.util.regex.Matcher.region -> java.util.regex.Matcher
        result = java.util.regex.Matcher.region(v1, v4, v2);
        v1 = result;
        // virtual: java.util.regex.Matcher.lookingAt -> boolean
        result = java.util.regex.Matcher.lookingAt(v1);
        v2 = result;
        if (v2 == null) goto L_0060;
        // virtual: java.util.regex.Matcher.toMatchResult -> java.util.regex.MatchResult
        result = java.util.regex.Matcher.toMatchResult(v1);
        v0 = result;
        return v0;
    }

}
