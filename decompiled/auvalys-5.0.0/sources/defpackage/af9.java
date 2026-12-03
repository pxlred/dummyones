package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class af9 {
    public static final af9 X;
    public static final af9 Y;
    public static final af9 Z;
    public static final af9 h0;
    public static final af9 i0;
    public static final af9 j0;
    public static final af9 k0;
    public static final /* synthetic */ af9[] l0;

    static {
        af9 af9Var = new af9("KEY_REQUIRED", 0);
        X = af9Var;
        af9 af9Var2 = new af9("NO_LYRICS", 1);
        Y = af9Var2;
        af9 af9Var3 = new af9("EMPTY", 2);
        Z = af9Var3;
        af9 af9Var4 = new af9("LANGUAGE_REQUIRED", 3);
        h0 = af9Var4;
        af9 af9Var5 = new af9("FAILED", 4);
        i0 = af9Var5;
        af9 af9Var6 = new af9("UNREACHABLE", 5);
        j0 = af9Var6;
        af9 af9Var7 = new af9("UNKNOWN", 6);
        k0 = af9Var7;
        l0 = new af9[]{af9Var, af9Var2, af9Var3, af9Var4, af9Var5, af9Var6, af9Var7};
    }

    public static af9 valueOf(String str) {
        return (af9) Enum.valueOf(af9.class, str);
    }

    public static af9[] values() {
        return (af9[]) l0.clone();
    }
}
