package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xj5 {
    public static final xj5 X;
    public static final xj5 Y;
    public static final xj5 Z;
    public static final xj5 h0;
    public static final xj5 i0;
    public static final /* synthetic */ xj5[] j0;
    public static final /* synthetic */ dg2 k0;

    static {
        xj5 xj5Var = new xj5("THEME", 0);
        X = xj5Var;
        xj5 xj5Var2 = new xj5("TRANSPARENT", 1);
        Y = xj5Var2;
        xj5 xj5Var3 = new xj5("BLUR", 2);
        Z = xj5Var3;
        xj5 xj5Var4 = new xj5("GRADIENT", 3);
        h0 = xj5Var4;
        xj5 xj5Var5 = new xj5("BLACK", 4);
        i0 = xj5Var5;
        xj5[] xj5VarArr = {xj5Var, xj5Var2, xj5Var3, xj5Var4, xj5Var5};
        j0 = xj5VarArr;
        k0 = new dg2(xj5VarArr);
    }

    public static xj5 valueOf(String str) {
        return (xj5) Enum.valueOf(xj5.class, str);
    }

    public static xj5[] values() {
        return (xj5[]) j0.clone();
    }
}
