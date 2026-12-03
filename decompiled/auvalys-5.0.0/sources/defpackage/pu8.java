package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pu8 {
    public static final pu8 X;
    public static final pu8 Y;
    public static final pu8 Z;
    public static final pu8 h0;
    public static final pu8 i0;
    public static final pu8 j0;
    public static final pu8 k0;
    public static final pu8 l0;
    public static final pu8 m0;
    public static final /* synthetic */ pu8[] n0;

    static {
        pu8 pu8Var = new pu8("CONNECT", 0);
        X = pu8Var;
        pu8 pu8Var2 = new pu8("CLOSED", 1);
        Y = pu8Var2;
        pu8 pu8Var3 = new pu8("TIMEOUT", 2);
        Z = pu8Var3;
        pu8 pu8Var4 = new pu8("VERSION", 3);
        h0 = pu8Var4;
        pu8 pu8Var5 = new pu8("PC_ERROR", 4);
        i0 = pu8Var5;
        pu8 pu8Var6 = new pu8("UNEXPECTED", 5);
        j0 = pu8Var6;
        pu8 pu8Var7 = new pu8("PHONE", 6);
        k0 = pu8Var7;
        pu8 pu8Var8 = new pu8("BACKUP", 7);
        l0 = pu8Var8;
        pu8 pu8Var9 = new pu8("LOST", 8);
        m0 = pu8Var9;
        n0 = new pu8[]{pu8Var, pu8Var2, pu8Var3, pu8Var4, pu8Var5, pu8Var6, pu8Var7, pu8Var8, pu8Var9};
    }

    public static pu8 valueOf(String str) {
        return (pu8) Enum.valueOf(pu8.class, str);
    }

    public static pu8[] values() {
        return (pu8[]) n0.clone();
    }
}
