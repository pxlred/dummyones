package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ks8 {
    public static final ks8 X;
    public static final ks8 Y;
    public static final ks8 Z;
    public static final /* synthetic */ ks8[] h0;

    static {
        ks8 ks8Var = new ks8("WITHOUT_FEATURE_COMBO", 0);
        X = ks8Var;
        ks8 ks8Var2 = new ks8("WITH_FEATURE_COMBO", 1);
        Y = ks8Var2;
        ks8 ks8Var3 = new ks8("WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT", 2);
        Z = ks8Var3;
        h0 = new ks8[]{ks8Var, ks8Var2, ks8Var3};
    }

    public static ks8 valueOf(String str) {
        return (ks8) Enum.valueOf(ks8.class, str);
    }

    public static ks8[] values() {
        return (ks8[]) h0.clone();
    }
}
