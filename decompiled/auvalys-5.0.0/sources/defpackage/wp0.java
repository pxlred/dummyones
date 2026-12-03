package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wp0 {
    public static final wp0 X;
    public static final wp0 Y;
    public static final wp0 Z;
    public static final /* synthetic */ wp0[] h0;

    static {
        wp0 wp0Var = new wp0("CAMERA", 0);
        X = wp0Var;
        wp0 wp0Var2 = new wp0("SCOPE", 1);
        Y = wp0Var2;
        wp0 wp0Var3 = new wp0("THREAD", 2);
        Z = wp0Var3;
        h0 = new wp0[]{wp0Var, wp0Var2, wp0Var3};
    }

    public static wp0 valueOf(String str) {
        return (wp0) Enum.valueOf(wp0.class, str);
    }

    public static wp0[] values() {
        return (wp0[]) h0.clone();
    }
}
