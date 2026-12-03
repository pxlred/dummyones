package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xf0 {
    public static final xf0 X;
    public static final xf0 Y;
    public static final xf0 Z;
    public static final /* synthetic */ xf0[] h0;

    static {
        xf0 xf0Var = new xf0("SUSPEND", 0);
        X = xf0Var;
        xf0 xf0Var2 = new xf0("DROP_OLDEST", 1);
        Y = xf0Var2;
        xf0 xf0Var3 = new xf0("DROP_LATEST", 2);
        Z = xf0Var3;
        h0 = new xf0[]{xf0Var, xf0Var2, xf0Var3};
    }

    public static xf0 valueOf(String str) {
        return (xf0) Enum.valueOf(xf0.class, str);
    }

    public static xf0[] values() {
        return (xf0[]) h0.clone();
    }
}
