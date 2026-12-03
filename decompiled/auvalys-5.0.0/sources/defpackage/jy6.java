package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jy6 {
    public static final jy6 X;
    public static final jy6 Y;
    public static final jy6 Z;
    public static final /* synthetic */ jy6[] h0;

    static {
        jy6 jy6Var = new jy6("NONE", 0);
        X = jy6Var;
        jy6 jy6Var2 = new jy6("HIDDEN", 1);
        Y = jy6Var2;
        jy6 jy6Var3 = new jy6("NOTHING_YET", 2);
        Z = jy6Var3;
        h0 = new jy6[]{jy6Var, jy6Var2, jy6Var3};
    }

    public static jy6 valueOf(String str) {
        return (jy6) Enum.valueOf(jy6.class, str);
    }

    public static jy6[] values() {
        return (jy6[]) h0.clone();
    }
}
