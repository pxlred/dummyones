package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j80 {
    public static final i80 Companion;
    public static final g84 X;
    public static final j80 Y;
    public static final j80 Z;
    public static final j80 h0;
    public static final j80 i0;
    public static final /* synthetic */ j80[] j0;
    public static final /* synthetic */ dg2 k0;

    static {
        j80 j80Var = new j80("ORIGINAL", 0);
        Y = j80Var;
        j80 j80Var2 = new j80("BLURRED_COVER", 1);
        Z = j80Var2;
        j80 j80Var3 = new j80("GRADIENT", 2);
        h0 = j80Var3;
        j80 j80Var4 = new j80("PLAIN", 3);
        i0 = j80Var4;
        j80[] j80VarArr = {j80Var, j80Var2, j80Var3, j80Var4};
        j0 = j80VarArr;
        k0 = new dg2(j80VarArr);
        Companion = new i80();
        X = q42.I(fc4.X, new v40((byte) 4));
    }

    public static j80 valueOf(String str) {
        return (j80) Enum.valueOf(j80.class, str);
    }

    public static j80[] values() {
        return (j80[]) j0.clone();
    }
}
