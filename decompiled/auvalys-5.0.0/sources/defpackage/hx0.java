package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hx0 {
    public static final hx0 X;
    public static final hx0 Y;
    public static final hx0 Z;
    public static final /* synthetic */ hx0[] h0;

    static {
        hx0 hx0Var = new hx0("TEXT", 0);
        X = hx0Var;
        hx0 hx0Var2 = new hx0("JUMBO", 1);
        Y = hx0Var2;
        hx0 hx0Var3 = new hx0("INVITE", 2);
        Z = hx0Var3;
        h0 = new hx0[]{hx0Var, hx0Var2, hx0Var3};
    }

    public static hx0 valueOf(String str) {
        return (hx0) Enum.valueOf(hx0.class, str);
    }

    public static hx0[] values() {
        return (hx0[]) h0.clone();
    }
}
