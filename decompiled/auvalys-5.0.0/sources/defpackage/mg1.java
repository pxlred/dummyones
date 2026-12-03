package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mg1 {
    public static final mg1 X;
    public static final mg1 Y;
    public static final mg1 Z;
    public static final /* synthetic */ mg1[] h0;

    static {
        mg1 mg1Var = new mg1("LOSSY", 0);
        X = mg1Var;
        mg1 mg1Var2 = new mg1("LOSSLESS", 1);
        Y = mg1Var2;
        mg1 mg1Var3 = new mg1("NONE", 2);
        Z = mg1Var3;
        h0 = new mg1[]{mg1Var, mg1Var2, mg1Var3};
    }

    public static mg1 valueOf(String str) {
        return (mg1) Enum.valueOf(mg1.class, str);
    }

    public static mg1[] values() {
        return (mg1[]) h0.clone();
    }
}
