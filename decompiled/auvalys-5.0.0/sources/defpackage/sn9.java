package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sn9 {
    public static final sn9 X;
    public static final sn9 Y;
    public static final sn9 Z;
    public static final sn9 h0;
    public static final sn9 i0;
    public static final sn9 j0;
    public static final sn9 k0;
    public static final /* synthetic */ sn9[] l0;

    static {
        sn9 sn9Var = new sn9("SHORT", 0);
        X = sn9Var;
        sn9 sn9Var2 = new sn9("LONG", 1);
        Y = sn9Var2;
        sn9 sn9Var3 = new sn9("CHARS", 2);
        Z = sn9Var3;
        sn9 sn9Var4 = new sn9("START", 3);
        h0 = sn9Var4;
        sn9 sn9Var5 = new sn9("DOTS", 4);
        i0 = sn9Var5;
        sn9 sn9Var6 = new sn9("END", 5);
        j0 = sn9Var6;
        sn9 sn9Var7 = new sn9("RESERVED", 6);
        k0 = sn9Var7;
        l0 = new sn9[]{sn9Var, sn9Var2, sn9Var3, sn9Var4, sn9Var5, sn9Var6, sn9Var7};
    }

    public static sn9 valueOf(String str) {
        return (sn9) Enum.valueOf(sn9.class, str);
    }

    public static sn9[] values() {
        return (sn9[]) l0.clone();
    }
}
