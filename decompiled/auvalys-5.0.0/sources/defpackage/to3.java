package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class to3 {
    public static final to3 X;
    public static final to3 Y;
    public static final to3 Z;
    public static final to3 h0;
    public static final to3 i0;
    public static final /* synthetic */ to3[] j0;

    static {
        to3 to3Var = new to3("NEEDS_DOWNLOAD", 0);
        X = to3Var;
        to3 to3Var2 = new to3("LOADING", 1);
        Y = to3Var2;
        to3 to3Var3 = new to3("DOWNLOADING", 2);
        Z = to3Var3;
        to3 to3Var4 = new to3("READY", 3);
        h0 = to3Var4;
        to3 to3Var5 = new to3("FAILED", 4);
        i0 = to3Var5;
        j0 = new to3[]{to3Var, to3Var2, to3Var3, to3Var4, to3Var5};
    }

    public static to3 valueOf(String str) {
        return (to3) Enum.valueOf(to3.class, str);
    }

    public static to3[] values() {
        return (to3[]) j0.clone();
    }
}
