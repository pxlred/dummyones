package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rc0 {
    public static final rc0 X;
    public static final rc0 Y;
    public static final rc0 Z;
    public static final /* synthetic */ rc0[] h0;

    static {
        rc0 rc0Var = new rc0("AVERAGE", 0);
        X = rc0Var;
        rc0 rc0Var2 = new rc0("HEADER", 1);
        Y = rc0Var2;
        rc0 rc0Var3 = new rc0("DECLARED", 2);
        Z = rc0Var3;
        h0 = new rc0[]{rc0Var, rc0Var2, rc0Var3};
    }

    public static rc0 valueOf(String str) {
        return (rc0) Enum.valueOf(rc0.class, str);
    }

    public static rc0[] values() {
        return (rc0[]) h0.clone();
    }
}
