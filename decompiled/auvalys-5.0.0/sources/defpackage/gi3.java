package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gi3 {
    public static final gi3 X;
    public static final gi3 Y;
    public static final gi3 Z;
    public static final /* synthetic */ gi3[] h0;
    public static final /* synthetic */ dg2 i0;

    static {
        gi3 gi3Var = new gi3("LINE", 0);
        X = gi3Var;
        gi3 gi3Var2 = new gi3("IOS", 1);
        Y = gi3Var2;
        gi3 gi3Var3 = new gi3("ROUND", 2);
        Z = gi3Var3;
        gi3[] gi3VarArr = {gi3Var, gi3Var2, gi3Var3};
        h0 = gi3VarArr;
        i0 = new dg2(gi3VarArr);
    }

    public static gi3 valueOf(String str) {
        return (gi3) Enum.valueOf(gi3.class, str);
    }

    public static gi3[] values() {
        return (gi3[]) h0.clone();
    }
}
