package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ox5 {
    public static final ox5 X;
    public static final ox5 Y;
    public static final ox5 Z;
    public static final /* synthetic */ ox5[] h0;

    static {
        ox5 ox5Var = new ox5("NO_OP", 0);
        X = ox5Var;
        ox5 ox5Var2 = new ox5("ADD", 1);
        Y = ox5Var2;
        ox5 ox5Var3 = new ox5("REMOVE", 2);
        Z = ox5Var3;
        h0 = new ox5[]{ox5Var, ox5Var2, ox5Var3};
    }

    public static ox5 valueOf(String str) {
        return (ox5) Enum.valueOf(ox5.class, str);
    }

    public static ox5[] values() {
        return (ox5[]) h0.clone();
    }
}
