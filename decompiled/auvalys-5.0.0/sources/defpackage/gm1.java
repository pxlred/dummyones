package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gm1 {
    public static final gm1 X;
    public static final gm1 Y;
    public static final gm1 Z;
    public static final gm1 h0;
    public static final gm1 i0;
    public static final /* synthetic */ gm1[] j0;

    static {
        gm1 gm1Var = new gm1("CPU_ACQUIRED", 0);
        X = gm1Var;
        gm1 gm1Var2 = new gm1("BLOCKING", 1);
        Y = gm1Var2;
        gm1 gm1Var3 = new gm1("PARKING", 2);
        Z = gm1Var3;
        gm1 gm1Var4 = new gm1("DORMANT", 3);
        h0 = gm1Var4;
        gm1 gm1Var5 = new gm1("TERMINATED", 4);
        i0 = gm1Var5;
        j0 = new gm1[]{gm1Var, gm1Var2, gm1Var3, gm1Var4, gm1Var5};
    }

    public static gm1 valueOf(String str) {
        return (gm1) Enum.valueOf(gm1.class, str);
    }

    public static gm1[] values() {
        return (gm1[]) j0.clone();
    }
}
