package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vp1 {
    public static final vp1 X;
    public static final vp1 Y;
    public static final vp1 Z;
    public static final /* synthetic */ vp1[] h0;

    static {
        vp1 vp1Var = new vp1("CROSSED", 0);
        X = vp1Var;
        vp1 vp1Var2 = new vp1("NOT_CROSSED", 1);
        Y = vp1Var2;
        vp1 vp1Var3 = new vp1("COLLAPSED", 2);
        Z = vp1Var3;
        h0 = new vp1[]{vp1Var, vp1Var2, vp1Var3};
    }

    public static vp1 valueOf(String str) {
        return (vp1) Enum.valueOf(vp1.class, str);
    }

    public static vp1[] values() {
        return (vp1[]) h0.clone();
    }
}
