package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x81 {
    public static final x81 X;
    public static final x81 Y;
    public static final x81 Z;
    public static final /* synthetic */ x81[] h0;
    public static final /* synthetic */ dg2 i0;

    static {
        x81 x81Var = new x81("NEUTRAL", 0);
        X = x81Var;
        x81 x81Var2 = new x81("COVER", 1);
        Y = x81Var2;
        x81 x81Var3 = new x81("CUSTOM", 2);
        Z = x81Var3;
        x81[] x81VarArr = {x81Var, x81Var2, x81Var3};
        h0 = x81VarArr;
        i0 = new dg2(x81VarArr);
    }

    public static x81 valueOf(String str) {
        return (x81) Enum.valueOf(x81.class, str);
    }

    public static x81[] values() {
        return (x81[]) h0.clone();
    }
}
