package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zo4 {
    public static final zo4 X;
    public static final zo4 Y;
    public static final zo4 Z;
    public static final zo4 h0;
    public static final zo4 i0;
    public static final /* synthetic */ zo4[] j0;

    static {
        zo4 zo4Var = new zo4("CHECK", 0);
        X = zo4Var;
        zo4 zo4Var2 = new zo4("ACCOUNT", 1);
        Y = zo4Var2;
        zo4 zo4Var3 = new zo4("NAME", 2);
        Z = zo4Var3;
        zo4 zo4Var4 = new zo4("RULES", 3);
        h0 = zo4Var4;
        zo4 zo4Var5 = new zo4("READY", 4);
        i0 = zo4Var5;
        j0 = new zo4[]{zo4Var, zo4Var2, zo4Var3, zo4Var4, zo4Var5};
    }

    public static zo4 valueOf(String str) {
        return (zo4) Enum.valueOf(zo4.class, str);
    }

    public static zo4[] values() {
        return (zo4[]) j0.clone();
    }
}
