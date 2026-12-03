package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qe9 {
    public static final qe9 X;
    public static final qe9 Y;
    public static final qe9 Z;
    public static final qe9 h0;
    public static final qe9 i0;
    public static final qe9 j0;
    public static final qe9 k0;
    public static final /* synthetic */ qe9[] l0;

    static {
        qe9 qe9Var = new qe9("KEY_REQUIRED", 0);
        X = qe9Var;
        qe9 qe9Var2 = new qe9("NO_LYRICS", 1);
        Y = qe9Var2;
        qe9 qe9Var3 = new qe9("EMPTY", 2);
        Z = qe9Var3;
        qe9 qe9Var4 = new qe9("LANGUAGE_REQUIRED", 3);
        h0 = qe9Var4;
        qe9 qe9Var5 = new qe9("FAILED", 4);
        i0 = qe9Var5;
        qe9 qe9Var6 = new qe9("UNREACHABLE", 5);
        j0 = qe9Var6;
        qe9 qe9Var7 = new qe9("UNKNOWN", 6);
        k0 = qe9Var7;
        l0 = new qe9[]{qe9Var, qe9Var2, qe9Var3, qe9Var4, qe9Var5, qe9Var6, qe9Var7};
    }

    public static qe9 valueOf(String str) {
        return (qe9) Enum.valueOf(qe9.class, str);
    }

    public static qe9[] values() {
        return (qe9[]) l0.clone();
    }
}
