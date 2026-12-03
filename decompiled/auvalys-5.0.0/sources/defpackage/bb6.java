package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bb6 {
    public static final bb6 X;
    public static final bb6 Y;
    public static final bb6 Z;
    public static final bb6 h0;
    public static final bb6 i0;
    public static final /* synthetic */ bb6[] j0;
    public static final /* synthetic */ dg2 k0;

    static {
        bb6 bb6Var = new bb6("AUTO", 0);
        X = bb6Var;
        bb6 bb6Var2 = new bb6("SAVER", 1);
        Y = bb6Var2;
        bb6 bb6Var3 = new bb6("BALANCED", 2);
        Z = bb6Var3;
        bb6 bb6Var4 = new bb6("MAX", 3);
        h0 = bb6Var4;
        bb6 bb6Var5 = new bb6("CUSTOM", 4);
        i0 = bb6Var5;
        bb6[] bb6VarArr = {bb6Var, bb6Var2, bb6Var3, bb6Var4, bb6Var5};
        j0 = bb6VarArr;
        k0 = new dg2(bb6VarArr);
    }

    public static bb6 valueOf(String str) {
        return (bb6) Enum.valueOf(bb6.class, str);
    }

    public static bb6[] values() {
        return (bb6[]) j0.clone();
    }
}
