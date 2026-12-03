package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dr3 {
    public static final dr3 X;
    public static final dr3 Y;
    public static final dr3 Z;
    public static final /* synthetic */ dr3[] h0;

    static {
        dr3 dr3Var = new dr3("Focused", 0);
        X = dr3Var;
        dr3 dr3Var2 = new dr3("UnfocusedEmpty", 1);
        Y = dr3Var2;
        dr3 dr3Var3 = new dr3("UnfocusedNotEmpty", 2);
        Z = dr3Var3;
        h0 = new dr3[]{dr3Var, dr3Var2, dr3Var3};
    }

    public static dr3 valueOf(String str) {
        return (dr3) Enum.valueOf(dr3.class, str);
    }

    public static dr3[] values() {
        return (dr3[]) h0.clone();
    }
}
