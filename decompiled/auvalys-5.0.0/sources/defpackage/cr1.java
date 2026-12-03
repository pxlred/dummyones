package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cr1 {
    public static final cr1 X;
    public static final cr1 Y;
    public static final cr1 Z;
    public static final cr1 h0;
    public static final /* synthetic */ cr1[] i0;

    static {
        cr1 cr1Var = new cr1("NO_PERSON", 0);
        X = cr1Var;
        cr1 cr1Var2 = new cr1("FAILED", 1);
        Y = cr1Var2;
        cr1 cr1Var3 = new cr1("OUT_OF_MEMORY", 2);
        Z = cr1Var3;
        cr1 cr1Var4 = new cr1("NOT_SUPPORTED", 3);
        h0 = cr1Var4;
        i0 = new cr1[]{cr1Var, cr1Var2, cr1Var3, cr1Var4};
    }

    public static cr1 valueOf(String str) {
        return (cr1) Enum.valueOf(cr1.class, str);
    }

    public static cr1[] values() {
        return (cr1[]) i0.clone();
    }
}
