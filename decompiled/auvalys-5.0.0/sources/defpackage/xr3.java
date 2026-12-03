package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xr3 {
    public static final xr3 X;
    public static final xr3 Y;
    public static final xr3 Z;
    public static final xr3 h0;
    public static final xr3 i0;
    public static final xr3 j0;
    public static final xr3 k0;
    public static final xr3 l0;
    public static final /* synthetic */ xr3[] m0;

    static {
        xr3 xr3Var = new xr3("ABORTED", 0);
        X = xr3Var;
        xr3 xr3Var2 = new xr3("BLOCKED", 1);
        Y = xr3Var2;
        xr3 xr3Var3 = new xr3("STORAGE", 2);
        Z = xr3Var3;
        xr3 xr3Var4 = new xr3("INVALID", 3);
        h0 = xr3Var4;
        xr3 xr3Var5 = new xr3("CONFLICT", 4);
        i0 = xr3Var5;
        xr3 xr3Var6 = new xr3("INCOMPATIBLE", 5);
        j0 = xr3Var6;
        xr3 xr3Var7 = new xr3("TIMEOUT", 6);
        k0 = xr3Var7;
        xr3 xr3Var8 = new xr3("OTHER", 7);
        l0 = xr3Var8;
        m0 = new xr3[]{xr3Var, xr3Var2, xr3Var3, xr3Var4, xr3Var5, xr3Var6, xr3Var7, xr3Var8};
    }

    public static xr3 valueOf(String str) {
        return (xr3) Enum.valueOf(xr3.class, str);
    }

    public static xr3[] values() {
        return (xr3[]) m0.clone();
    }
}
