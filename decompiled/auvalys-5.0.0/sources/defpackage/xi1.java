package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xi1 {
    public static final xi1 X;
    public static final xi1 Y;
    public static final /* synthetic */ xi1[] Z;

    static {
        xi1 xi1Var = new xi1("VIEW_APPEAR", 0);
        X = xi1Var;
        xi1 xi1Var2 = new xi1("VIEW_DISAPPEAR", 1);
        Y = xi1Var2;
        Z = new xi1[]{xi1Var, xi1Var2};
    }

    public static xi1 valueOf(String str) {
        return (xi1) Enum.valueOf(xi1.class, str);
    }

    public static xi1[] values() {
        return (xi1[]) Z.clone();
    }
}
