package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nb6 {
    public static final nb6 X;
    public static final nb6 Y;
    public static final nb6 Z;
    public static final /* synthetic */ nb6[] h0;

    static {
        nb6 nb6Var = new nb6("YEAR", 0);
        X = nb6Var;
        nb6 nb6Var2 = new nb6("DAYS30", 1);
        Y = nb6Var2;
        nb6 nb6Var3 = new nb6("ALL", 2);
        Z = nb6Var3;
        h0 = new nb6[]{nb6Var, nb6Var2, nb6Var3};
    }

    public static nb6 valueOf(String str) {
        return (nb6) Enum.valueOf(nb6.class, str);
    }

    public static nb6[] values() {
        return (nb6[]) h0.clone();
    }
}
