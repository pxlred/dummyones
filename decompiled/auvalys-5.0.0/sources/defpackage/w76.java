package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w76 {
    public static final w76 X;
    public static final w76 Y;
    public static final w76 Z;
    public static final w76 h0;
    public static final w76 i0;
    public static final w76 j0;
    public static final w76 k0;
    public static final w76 l0;
    public static final /* synthetic */ w76[] m0;

    static {
        w76 w76Var = new w76("NO_FILTERS", 0);
        X = w76Var;
        w76 w76Var2 = new w76("TOO_MANY_FILTERS", 1);
        Y = w76Var2;
        w76 w76Var3 = new w76("PREAMP", 2);
        Z = w76Var3;
        w76 w76Var4 = new w76("FREQUENCY", 3);
        h0 = w76Var4;
        w76 w76Var5 = new w76("GAIN", 4);
        i0 = w76Var5;
        w76 w76Var6 = new w76("Q", 5);
        j0 = w76Var6;
        w76 w76Var7 = new w76("LINE", 6);
        k0 = w76Var7;
        w76 w76Var8 = new w76("TYPE", 7);
        l0 = w76Var8;
        m0 = new w76[]{w76Var, w76Var2, w76Var3, w76Var4, w76Var5, w76Var6, w76Var7, w76Var8};
    }

    public static w76 valueOf(String str) {
        return (w76) Enum.valueOf(w76.class, str);
    }

    public static w76[] values() {
        return (w76[]) m0.clone();
    }
}
