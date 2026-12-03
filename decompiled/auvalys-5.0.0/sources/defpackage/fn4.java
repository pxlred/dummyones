package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fn4 {
    public static final fn4 X;
    public static final fn4 Y;
    public static final fn4 Z;
    public static final fn4 h0;
    public static final fn4 i0;
    public static final /* synthetic */ fn4[] j0;

    static {
        fn4 fn4Var = new fn4("IDENTITY", 0);
        X = fn4Var;
        fn4 fn4Var2 = new fn4("BANNED", 1);
        Y = fn4Var2;
        fn4 fn4Var3 = new fn4("REPLACED", 2);
        Z = fn4Var3;
        fn4 fn4Var4 = new fn4("NEED_ACCOUNT", 3);
        h0 = fn4Var4;
        fn4 fn4Var5 = new fn4("UNKNOWN_COPY", 4);
        i0 = fn4Var5;
        j0 = new fn4[]{fn4Var, fn4Var2, fn4Var3, fn4Var4, fn4Var5};
    }

    public static fn4 valueOf(String str) {
        return (fn4) Enum.valueOf(fn4.class, str);
    }

    public static fn4[] values() {
        return (fn4[]) j0.clone();
    }
}
