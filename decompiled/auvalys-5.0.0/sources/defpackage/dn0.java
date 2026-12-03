package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dn0 {
    public static final dn0 X;
    public static final dn0 Y;
    public static final dn0 Z;
    public static final dn0 h0;
    public static final dn0 i0;
    public static final /* synthetic */ dn0[] j0;

    static {
        dn0 dn0Var = new dn0("UNKNOWN", 0);
        X = dn0Var;
        dn0 dn0Var2 = new dn0("INACTIVE", 1);
        Y = dn0Var2;
        dn0 dn0Var3 = new dn0("METERING", 2);
        Z = dn0Var3;
        dn0 dn0Var4 = new dn0("CONVERGED", 3);
        h0 = dn0Var4;
        dn0 dn0Var5 = new dn0("LOCKED", 4);
        i0 = dn0Var5;
        j0 = new dn0[]{dn0Var, dn0Var2, dn0Var3, dn0Var4, dn0Var5};
    }

    public static dn0 valueOf(String str) {
        return (dn0) Enum.valueOf(dn0.class, str);
    }

    public static dn0[] values() {
        return (dn0[]) j0.clone();
    }
}
