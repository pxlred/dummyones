package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xn8 {
    public static final xn8 X;
    public static final xn8 Y;
    public static final /* synthetic */ xn8[] Z;
    public static final /* synthetic */ dg2 h0;

    static {
        xn8 xn8Var = new xn8("HIGH", 0);
        X = xn8Var;
        xn8 xn8Var2 = new xn8("MEDIUM", 1);
        xn8 xn8Var3 = new xn8("LOW", 2);
        Y = xn8Var3;
        xn8[] xn8VarArr = {xn8Var, xn8Var2, xn8Var3};
        Z = xn8VarArr;
        h0 = new dg2(xn8VarArr);
    }

    public static xn8 valueOf(String str) {
        return (xn8) Enum.valueOf(xn8.class, str);
    }

    public static xn8[] values() {
        return (xn8[]) Z.clone();
    }
}
