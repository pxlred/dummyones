package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ph6 {
    public static final ph6 X;
    public static final ph6 Y;
    public static final /* synthetic */ ph6[] Z;
    public static final /* synthetic */ dg2 h0;

    static {
        ph6 ph6Var = new ph6("THEME", 0);
        X = ph6Var;
        ph6 ph6Var2 = new ph6("GRADIENT", 1);
        ph6 ph6Var3 = new ph6("BLUR", 2);
        Y = ph6Var3;
        ph6[] ph6VarArr = {ph6Var, ph6Var2, ph6Var3};
        Z = ph6VarArr;
        h0 = new dg2(ph6VarArr);
    }

    public static ph6 valueOf(String str) {
        return (ph6) Enum.valueOf(ph6.class, str);
    }

    public static ph6[] values() {
        return (ph6[]) Z.clone();
    }
}
