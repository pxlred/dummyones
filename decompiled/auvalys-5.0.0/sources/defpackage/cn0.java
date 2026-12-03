package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cn0 {
    public static final cn0 X;
    public static final cn0 Y;
    public static final cn0 Z;
    public static final cn0 h0;
    public static final cn0 i0;
    public static final cn0 j0;
    public static final cn0 k0;
    public static final /* synthetic */ cn0[] l0;

    static {
        cn0 cn0Var = new cn0("UNKNOWN", 0);
        X = cn0Var;
        cn0 cn0Var2 = new cn0("INACTIVE", 1);
        Y = cn0Var2;
        cn0 cn0Var3 = new cn0("SCANNING", 2);
        Z = cn0Var3;
        cn0 cn0Var4 = new cn0("PASSIVE_FOCUSED", 3);
        h0 = cn0Var4;
        cn0 cn0Var5 = new cn0("PASSIVE_NOT_FOCUSED", 4);
        i0 = cn0Var5;
        cn0 cn0Var6 = new cn0("LOCKED_FOCUSED", 5);
        j0 = cn0Var6;
        cn0 cn0Var7 = new cn0("LOCKED_NOT_FOCUSED", 6);
        k0 = cn0Var7;
        l0 = new cn0[]{cn0Var, cn0Var2, cn0Var3, cn0Var4, cn0Var5, cn0Var6, cn0Var7};
    }

    public static cn0 valueOf(String str) {
        return (cn0) Enum.valueOf(cn0.class, str);
    }

    public static cn0[] values() {
        return (cn0[]) l0.clone();
    }
}
