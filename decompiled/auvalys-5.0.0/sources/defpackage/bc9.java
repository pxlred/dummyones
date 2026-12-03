package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bc9 {
    public static final bc9 X;
    public static final bc9 Y;
    public static final bc9 Z;
    public static final bc9 h0;
    public static final bc9 i0;
    public static final /* synthetic */ bc9[] j0;

    static {
        bc9 bc9Var = new bc9("DARKER", 0);
        X = bc9Var;
        bc9 bc9Var2 = new bc9("LIGHTER", 1);
        Y = bc9Var2;
        bc9 bc9Var3 = new bc9("RELATIVE_DARKER", 2);
        Z = bc9Var3;
        bc9 bc9Var4 = new bc9("RELATIVE_LIGHTER", 3);
        h0 = bc9Var4;
        bc9 bc9Var5 = new bc9("NEARER", 4);
        i0 = bc9Var5;
        j0 = new bc9[]{bc9Var, bc9Var2, bc9Var3, bc9Var4, bc9Var5, new bc9("FARTHER", 5)};
    }

    public static bc9 valueOf(String str) {
        return (bc9) Enum.valueOf(bc9.class, str);
    }

    public static bc9[] values() {
        return (bc9[]) j0.clone();
    }
}
