package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xw3 {
    public static final xw3 X;
    public static final xw3 Y;
    public static final xw3 Z;
    public static final xw3 h0;
    public static final xw3 i0;
    public static final /* synthetic */ xw3[] j0;

    static {
        xw3 xw3Var = new xw3("PLAY", 0);
        X = xw3Var;
        xw3 xw3Var2 = new xw3("PAUSE", 1);
        Y = xw3Var2;
        xw3 xw3Var3 = new xw3("PREV", 2);
        Z = xw3Var3;
        xw3 xw3Var4 = new xw3("NEXT", 3);
        h0 = xw3Var4;
        xw3 xw3Var5 = new xw3("LYRICS", 4);
        i0 = xw3Var5;
        j0 = new xw3[]{xw3Var, xw3Var2, xw3Var3, xw3Var4, xw3Var5};
    }

    public static xw3 valueOf(String str) {
        return (xw3) Enum.valueOf(xw3.class, str);
    }

    public static xw3[] values() {
        return (xw3[]) j0.clone();
    }
}
