package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kp3 {
    public static final kp3 X;
    public static final kp3 Y;
    public static final kp3 Z;
    public static final /* synthetic */ kp3[] h0;

    static {
        kp3 kp3Var = new kp3("Yes", 0);
        X = kp3Var;
        kp3 kp3Var2 = new kp3("No", 1);
        Y = kp3Var2;
        kp3 kp3Var3 = new kp3("NotInitialized", 2);
        Z = kp3Var3;
        h0 = new kp3[]{kp3Var, kp3Var2, kp3Var3};
    }

    public static kp3 valueOf(String str) {
        return (kp3) Enum.valueOf(kp3.class, str);
    }

    public static kp3[] values() {
        return (kp3[]) h0.clone();
    }
}
