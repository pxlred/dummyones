package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class my6 {
    public static final my6 X;
    public static final my6 Y;
    public static final my6 Z;
    public static final /* synthetic */ my6[] h0;

    static {
        my6 my6Var = new my6("LIT", 0);
        X = my6Var;
        my6 my6Var2 = new my6("OUT", 1);
        Y = my6Var2;
        my6 my6Var3 = new my6("NONE", 2);
        Z = my6Var3;
        h0 = new my6[]{my6Var, my6Var2, my6Var3};
    }

    public static my6 valueOf(String str) {
        return (my6) Enum.valueOf(my6.class, str);
    }

    public static my6[] values() {
        return (my6[]) h0.clone();
    }
}
