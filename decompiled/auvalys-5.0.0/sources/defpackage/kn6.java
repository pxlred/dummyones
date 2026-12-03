package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kn6 {
    public static final kn6 X;
    public static final kn6 Y;
    public static final kn6 Z;
    public static final /* synthetic */ kn6[] h0;

    static {
        kn6 kn6Var = new kn6("Initial", 0);
        X = kn6Var;
        kn6 kn6Var2 = new kn6("Main", 1);
        Y = kn6Var2;
        kn6 kn6Var3 = new kn6("Final", 2);
        Z = kn6Var3;
        h0 = new kn6[]{kn6Var, kn6Var2, kn6Var3};
    }

    public static kn6 valueOf(String str) {
        return (kn6) Enum.valueOf(kn6.class, str);
    }

    public static kn6[] values() {
        return (kn6[]) h0.clone();
    }
}
