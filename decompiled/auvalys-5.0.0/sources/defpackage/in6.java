package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class in6 {
    public static final in6 X;
    public static final in6 Y;
    public static final in6 Z;
    public static final in6 h0;
    public static final in6 i0;
    public static final /* synthetic */ in6[] j0;

    static {
        in6 in6Var = new in6("None", 0);
        X = in6Var;
        in6 in6Var2 = new in6("Ambiguous", 1);
        Y = in6Var2;
        in6 in6Var3 = new in6("DeepPress", 2);
        Z = in6Var3;
        in6 in6Var4 = new in6("Pinch", 3);
        h0 = in6Var4;
        in6 in6Var5 = new in6("Pan", 4);
        i0 = in6Var5;
        j0 = new in6[]{in6Var, in6Var2, in6Var3, in6Var4, in6Var5};
    }

    public static in6 valueOf(String str) {
        return (in6) Enum.valueOf(in6.class, str);
    }

    public static in6[] values() {
        return (in6[]) j0.clone();
    }
}
