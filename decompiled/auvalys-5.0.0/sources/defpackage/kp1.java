package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kp1 {
    public static final kp1 X;
    public static final kp1 Y;
    public static final kp1 Z;
    public static final kp1 h0;
    public static final /* synthetic */ kp1[] i0;

    static {
        kp1 kp1Var = new kp1("SENT", 0);
        X = kp1Var;
        kp1 kp1Var2 = new kp1("REFUSED", 1);
        Y = kp1Var2;
        kp1 kp1Var3 = new kp1("LATER", 2);
        Z = kp1Var3;
        kp1 kp1Var4 = new kp1("SKIPPED", 3);
        h0 = kp1Var4;
        i0 = new kp1[]{kp1Var, kp1Var2, kp1Var3, kp1Var4};
    }

    public static kp1 valueOf(String str) {
        return (kp1) Enum.valueOf(kp1.class, str);
    }

    public static kp1[] values() {
        return (kp1[]) i0.clone();
    }
}
