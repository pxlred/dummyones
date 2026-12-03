package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vg1 {
    public static final vg1 X;
    public static final vg1 Y;
    public static final vg1 Z;
    public static final vg1 h0;
    public static final /* synthetic */ vg1[] i0;

    static {
        vg1 vg1Var = new vg1("ALWAYS_OVERRIDE", 0);
        X = vg1Var;
        vg1 vg1Var2 = new vg1("HIGH_PRIORITY_REQUIRED", 1);
        Y = vg1Var2;
        vg1 vg1Var3 = new vg1("REQUIRED", 2);
        Z = vg1Var3;
        vg1 vg1Var4 = new vg1("OPTIONAL", 3);
        h0 = vg1Var4;
        i0 = new vg1[]{vg1Var, vg1Var2, vg1Var3, vg1Var4};
    }

    public static vg1 valueOf(String str) {
        return (vg1) Enum.valueOf(vg1.class, str);
    }

    public static vg1[] values() {
        return (vg1[]) i0.clone();
    }
}
