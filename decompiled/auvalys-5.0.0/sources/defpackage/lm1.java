package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lm1 {
    public static final lm1 X;
    public static final lm1 Y;
    public static final lm1 Z;
    public static final lm1 h0;
    public static final /* synthetic */ lm1[] i0;

    static {
        lm1 lm1Var = new lm1("DEFAULT", 0);
        X = lm1Var;
        lm1 lm1Var2 = new lm1("LAZY", 1);
        Y = lm1Var2;
        lm1 lm1Var3 = new lm1("ATOMIC", 2);
        Z = lm1Var3;
        lm1 lm1Var4 = new lm1("UNDISPATCHED", 3);
        h0 = lm1Var4;
        i0 = new lm1[]{lm1Var, lm1Var2, lm1Var3, lm1Var4};
    }

    public static lm1 valueOf(String str) {
        return (lm1) Enum.valueOf(lm1.class, str);
    }

    public static lm1[] values() {
        return (lm1[]) i0.clone();
    }
}
