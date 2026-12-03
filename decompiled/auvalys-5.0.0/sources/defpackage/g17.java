package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g17 {
    public static final g17 X;
    public static final g17 Y;
    public static final g17 Z;
    public static final g17 h0;
    public static final /* synthetic */ g17[] i0;

    static {
        g17 g17Var = new g17("BEST_OF_SOURCE", 0);
        X = g17Var;
        g17 g17Var2 = new g17("HIGHER_AVAILABLE", 1);
        Y = g17Var2;
        g17 g17Var3 = new g17("FROM_CACHE", 2);
        Z = g17Var3;
        g17 g17Var4 = new g17("LOSSLESS_FILE", 3);
        h0 = g17Var4;
        i0 = new g17[]{g17Var, g17Var2, g17Var3, g17Var4};
    }

    public static g17 valueOf(String str) {
        return (g17) Enum.valueOf(g17.class, str);
    }

    public static g17[] values() {
        return (g17[]) i0.clone();
    }
}
