package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class in1 {
    public static final in1 X;
    public static final in1 Y;
    public static final /* synthetic */ in1[] Z;
    public static final /* synthetic */ dg2 h0;

    static {
        in1 in1Var = new in1("ROUNDED", 0);
        X = in1Var;
        in1 in1Var2 = new in1("CIRCLE", 1);
        Y = in1Var2;
        in1[] in1VarArr = {in1Var, in1Var2};
        Z = in1VarArr;
        h0 = new dg2(in1VarArr);
    }

    public static in1 valueOf(String str) {
        return (in1) Enum.valueOf(in1.class, str);
    }

    public static in1[] values() {
        return (in1[]) Z.clone();
    }
}
