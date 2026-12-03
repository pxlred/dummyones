package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pz4 {
    public static final pz4 X;
    public static final pz4 Y;
    public static final pz4 Z;
    public static final pz4 h0;
    public static final pz4 i0;
    public static final /* synthetic */ pz4[] j0;

    static {
        pz4 pz4Var = new pz4("DONE", 0);
        X = pz4Var;
        pz4 pz4Var2 = new pz4("NOTHING_BETTER", 1);
        Y = pz4Var2;
        pz4 pz4Var3 = new pz4("NOT_FOUND", 2);
        Z = pz4Var3;
        pz4 pz4Var4 = new pz4("OFFLINE", 3);
        h0 = pz4Var4;
        pz4 pz4Var5 = new pz4("NO_OTHER_MATCH", 4);
        i0 = pz4Var5;
        j0 = new pz4[]{pz4Var, pz4Var2, pz4Var3, pz4Var4, pz4Var5};
    }

    public static pz4 valueOf(String str) {
        return (pz4) Enum.valueOf(pz4.class, str);
    }

    public static pz4[] values() {
        return (pz4[]) j0.clone();
    }
}
