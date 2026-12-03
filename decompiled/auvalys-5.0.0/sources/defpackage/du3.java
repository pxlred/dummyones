package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class du3 {
    public static final du3 X;
    public static final du3 Y;
    public static final du3 Z;
    public static final du3 h0;
    public static final /* synthetic */ du3[] i0;

    static {
        du3 du3Var = new du3("LookaheadMeasurement", 0);
        X = du3Var;
        du3 du3Var2 = new du3("LookaheadPlacement", 1);
        Y = du3Var2;
        du3 du3Var3 = new du3("Measurement", 2);
        Z = du3Var3;
        du3 du3Var4 = new du3("Placement", 3);
        h0 = du3Var4;
        i0 = new du3[]{du3Var, du3Var2, du3Var3, du3Var4};
    }

    public static du3 valueOf(String str) {
        return (du3) Enum.valueOf(du3.class, str);
    }

    public static du3[] values() {
        return (du3[]) i0.clone();
    }
}
