package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p72 {
    public static final p72 X;
    public static final p72 Y;
    public static final p72 Z;
    public static final /* synthetic */ p72[] h0;

    static {
        p72 p72Var = new p72("Yes", 0);
        X = p72Var;
        p72 p72Var2 = new p72("No", 1);
        Y = p72Var2;
        p72 p72Var3 = new p72("NotInitialized", 2);
        Z = p72Var3;
        h0 = new p72[]{p72Var, p72Var2, p72Var3};
    }

    public static p72 valueOf(String str) {
        return (p72) Enum.valueOf(p72.class, str);
    }

    public static p72[] values() {
        return (p72[]) h0.clone();
    }
}
