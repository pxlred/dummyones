package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lp9 {
    public static final lp9 X;
    public static final lp9 Y;
    public static final lp9 Z;
    public static final lp9 h0;
    public static final lp9 i0;
    public static final lp9 j0;
    public static final lp9 k0;
    public static final /* synthetic */ lp9[] l0;

    static {
        lp9 lp9Var = new lp9("MISSING", 0);
        X = lp9Var;
        lp9 lp9Var2 = new lp9("SIZE", 1);
        Y = lp9Var2;
        lp9 lp9Var3 = new lp9("HASH", 2);
        Z = lp9Var3;
        lp9 lp9Var4 = new lp9("UNREADABLE", 3);
        h0 = lp9Var4;
        lp9 lp9Var5 = new lp9("PACKAGE", 4);
        i0 = lp9Var5;
        lp9 lp9Var6 = new lp9("VERSION", 5);
        j0 = lp9Var6;
        lp9 lp9Var7 = new lp9("SIGNATURE", 6);
        k0 = lp9Var7;
        l0 = new lp9[]{lp9Var, lp9Var2, lp9Var3, lp9Var4, lp9Var5, lp9Var6, lp9Var7};
    }

    public static lp9 valueOf(String str) {
        return (lp9) Enum.valueOf(lp9.class, str);
    }

    public static lp9[] values() {
        return (lp9[]) l0.clone();
    }
}
