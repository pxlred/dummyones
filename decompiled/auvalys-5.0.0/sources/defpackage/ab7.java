package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ab7 {
    public static final ab7 X;
    public static final ab7 Y;
    public static final ab7 Z;
    public static final ab7 h0;
    public static final /* synthetic */ ab7[] i0;

    static {
        ab7 ab7Var = new ab7("NETWORK", 0);
        X = ab7Var;
        ab7 ab7Var2 = new ab7("RATE_LIMITED", 1);
        Y = ab7Var2;
        ab7 ab7Var3 = new ab7("UNAVAILABLE", 2);
        Z = ab7Var3;
        ab7 ab7Var4 = new ab7("BAD_ANSWER", 3);
        h0 = ab7Var4;
        i0 = new ab7[]{ab7Var, ab7Var2, ab7Var3, ab7Var4};
    }

    public static ab7 valueOf(String str) {
        return (ab7) Enum.valueOf(ab7.class, str);
    }

    public static ab7[] values() {
        return (ab7[]) i0.clone();
    }
}
