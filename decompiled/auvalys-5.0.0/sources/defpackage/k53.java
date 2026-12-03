package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k53 {
    public static final k53 X;
    public static final k53 Y;
    public static final k53 Z;
    public static final /* synthetic */ k53[] h0;
    public static final /* synthetic */ dg2 i0;

    static {
        k53 k53Var = new k53("COVER", 0);
        X = k53Var;
        k53 k53Var2 = new k53("ACCENT", 1);
        Y = k53Var2;
        k53 k53Var3 = new k53("WHITE", 2);
        Z = k53Var3;
        k53[] k53VarArr = {k53Var, k53Var2, k53Var3};
        h0 = k53VarArr;
        i0 = new dg2(k53VarArr);
    }

    public static k53 valueOf(String str) {
        return (k53) Enum.valueOf(k53.class, str);
    }

    public static k53[] values() {
        return (k53[]) h0.clone();
    }
}
