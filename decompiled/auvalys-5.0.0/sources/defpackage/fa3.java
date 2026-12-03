package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fa3 {
    public static final ww1 X;
    public static final fa3 Y;
    public static final fa3 Z;
    public static final fa3 h0;
    public static final /* synthetic */ fa3[] i0;
    public static final /* synthetic */ dg2 j0;

    static {
        fa3 fa3Var = new fa3("VERY_HIGH", 0);
        Y = fa3Var;
        fa3 fa3Var2 = new fa3("LOSSLESS", 1);
        Z = fa3Var2;
        fa3 fa3Var3 = new fa3("HIRES", 2);
        h0 = fa3Var3;
        fa3[] fa3VarArr = {fa3Var, fa3Var2, fa3Var3};
        i0 = fa3VarArr;
        j0 = new dg2(fa3VarArr);
        X = new ww1();
    }

    public static fa3 valueOf(String str) {
        return (fa3) Enum.valueOf(fa3.class, str);
    }

    public static fa3[] values() {
        return (fa3[]) i0.clone();
    }

    public final Integer a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal == 1) {
            return 16;
        }
        if (iOrdinal == 2) {
            return 24;
        }
        k91.d();
        return null;
    }

    public final int b() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return -101;
        }
        if (iOrdinal == 1) {
            return -102;
        }
        if (iOrdinal == 2) {
            return -103;
        }
        k91.d();
        return 0;
    }

    public final String c() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "very_high";
        }
        if (iOrdinal == 1) {
            return "lossless";
        }
        if (iOrdinal == 2) {
            return "hires";
        }
        k91.d();
        return null;
    }
}
