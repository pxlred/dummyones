package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mt1 {
    public static final mt1 X;
    public static final mt1 Y;
    public static final mt1 Z;
    public static final mt1 h0;
    public static final mt1 i0;
    public static final /* synthetic */ mt1[] j0;

    /* JADX INFO: Fake field, exist only in values array */
    mt1 EF0;

    static {
        mt1 mt1Var = new mt1("OTHER", 0);
        mt1 mt1Var2 = new mt1("PURE_BARCODE", 1);
        X = mt1Var2;
        mt1 mt1Var3 = new mt1("POSSIBLE_FORMATS", 2);
        Y = mt1Var3;
        mt1 mt1Var4 = new mt1("TRY_HARDER", 3);
        Z = mt1Var4;
        mt1 mt1Var5 = new mt1("CHARACTER_SET", 4);
        h0 = mt1Var5;
        mt1 mt1Var6 = new mt1("ALLOWED_LENGTHS", 5);
        mt1 mt1Var7 = new mt1("ASSUME_CODE_39_CHECK_DIGIT", 6);
        mt1 mt1Var8 = new mt1("ASSUME_GS1", 7);
        mt1 mt1Var9 = new mt1("RETURN_CODABAR_START_END", 8);
        mt1 mt1Var10 = new mt1("NEED_RESULT_POINT_CALLBACK", 9);
        i0 = mt1Var10;
        j0 = new mt1[]{mt1Var, mt1Var2, mt1Var3, mt1Var4, mt1Var5, mt1Var6, mt1Var7, mt1Var8, mt1Var9, mt1Var10, new mt1("ALLOWED_EAN_EXTENSIONS", 10), new mt1("ALSO_INVERTED", 11)};
    }

    public static mt1 valueOf(String str) {
        return (mt1) Enum.valueOf(mt1.class, str);
    }

    public static mt1[] values() {
        return (mt1[]) j0.clone();
    }
}
