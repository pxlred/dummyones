package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jm1 {
    public static final jm1 X;
    public static final jm1 Y;
    public static final jm1 Z;
    public static final /* synthetic */ jm1[] h0;

    static {
        jm1 jm1Var = new jm1("COROUTINE_SUSPENDED", 0);
        X = jm1Var;
        jm1 jm1Var2 = new jm1("UNDECIDED", 1);
        Y = jm1Var2;
        jm1 jm1Var3 = new jm1("RESUMED", 2);
        Z = jm1Var3;
        h0 = new jm1[]{jm1Var, jm1Var2, jm1Var3};
    }

    public static jm1 valueOf(String str) {
        return (jm1) Enum.valueOf(jm1.class, str);
    }

    public static jm1[] values() {
        return (jm1[]) h0.clone();
    }
}
