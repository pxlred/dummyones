package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kn7 {
    public static final kn7 X;
    public static final kn7 Y;
    public static final kn7 Z;
    public static final /* synthetic */ kn7[] h0;

    static {
        kn7 kn7Var = new kn7("INTRO", 0);
        X = kn7Var;
        kn7 kn7Var2 = new kn7("USERNAME", 1);
        Y = kn7Var2;
        kn7 kn7Var3 = new kn7("YOUTUBE", 2);
        Z = kn7Var3;
        h0 = new kn7[]{kn7Var, kn7Var2, kn7Var3};
    }

    public static kn7 valueOf(String str) {
        return (kn7) Enum.valueOf(kn7.class, str);
    }

    public static kn7[] values() {
        return (kn7[]) h0.clone();
    }
}
