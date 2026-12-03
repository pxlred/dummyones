package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pf6 {
    public static final pf6 X;
    public static final pf6 Y;
    public static final pf6 Z;
    public static final /* synthetic */ pf6[] h0;

    static {
        pf6 pf6Var = new pf6("SLEEP", 0);
        X = pf6Var;
        pf6 pf6Var2 = new pf6("TEMPO", 1);
        Y = pf6Var2;
        pf6 pf6Var3 = new pf6("STYLE", 2);
        Z = pf6Var3;
        h0 = new pf6[]{pf6Var, pf6Var2, pf6Var3};
    }

    public static pf6 valueOf(String str) {
        return (pf6) Enum.valueOf(pf6.class, str);
    }

    public static pf6[] values() {
        return (pf6[]) h0.clone();
    }
}
