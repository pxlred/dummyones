package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ar1 {
    public static final ar1 X;
    public static final ar1 Y;
    public static final /* synthetic */ ar1[] Z;

    static {
        ar1 ar1Var = new ar1("PERSON", 0);
        X = ar1Var;
        ar1 ar1Var2 = new ar1("COLOUR", 1);
        Y = ar1Var2;
        Z = new ar1[]{ar1Var, ar1Var2};
    }

    public static ar1 valueOf(String str) {
        return (ar1) Enum.valueOf(ar1.class, str);
    }

    public static ar1[] values() {
        return (ar1[]) Z.clone();
    }
}
