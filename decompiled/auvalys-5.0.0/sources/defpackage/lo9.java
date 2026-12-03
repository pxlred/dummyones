package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lo9 {
    public static final lo9 X;
    public static final lo9 Y;
    public static final lo9 Z;
    public static final lo9 h0;
    public static final lo9 i0;
    public static final lo9 j0;
    public static final lo9 k0;
    public static final lo9 l0;
    public static final lo9 m0;
    public static final /* synthetic */ lo9[] n0;

    static {
        lo9 lo9Var = new lo9("MONOCHROME", 0);
        X = lo9Var;
        lo9 lo9Var2 = new lo9("NEUTRAL", 1);
        Y = lo9Var2;
        lo9 lo9Var3 = new lo9("TONAL_SPOT", 2);
        Z = lo9Var3;
        lo9 lo9Var4 = new lo9("VIBRANT", 3);
        h0 = lo9Var4;
        lo9 lo9Var5 = new lo9("EXPRESSIVE", 4);
        i0 = lo9Var5;
        lo9 lo9Var6 = new lo9("FIDELITY", 5);
        j0 = lo9Var6;
        lo9 lo9Var7 = new lo9("CONTENT", 6);
        k0 = lo9Var7;
        lo9 lo9Var8 = new lo9("RAINBOW", 7);
        l0 = lo9Var8;
        lo9 lo9Var9 = new lo9("FRUIT_SALAD", 8);
        m0 = lo9Var9;
        n0 = new lo9[]{lo9Var, lo9Var2, lo9Var3, lo9Var4, lo9Var5, lo9Var6, lo9Var7, lo9Var8, lo9Var9};
    }

    public static lo9 valueOf(String str) {
        return (lo9) Enum.valueOf(lo9.class, str);
    }

    public static lo9[] values() {
        return (lo9[]) n0.clone();
    }
}
