package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bs4 {
    public static final bs4 X;
    public static final bs4 Y;
    public static final bs4 Z;
    public static final /* synthetic */ bs4[] h0;

    static {
        bs4 bs4Var = new bs4("OK", 0);
        X = bs4Var;
        bs4 bs4Var2 = new bs4("CATCHING_UP", 1);
        Y = bs4Var2;
        bs4 bs4Var3 = new bs4("UNPLAYABLE", 2);
        Z = bs4Var3;
        h0 = new bs4[]{bs4Var, bs4Var2, bs4Var3};
    }

    public static bs4 valueOf(String str) {
        return (bs4) Enum.valueOf(bs4.class, str);
    }

    public static bs4[] values() {
        return (bs4[]) h0.clone();
    }
}
