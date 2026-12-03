package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a21 {
    public static final a21 X;
    public static final a21 Y;
    public static final a21 Z;
    public static final /* synthetic */ a21[] h0;

    static {
        a21 a21Var = new a21("EASY", 0);
        X = a21Var;
        a21 a21Var2 = new a21("KEY_C", 1);
        Y = a21Var2;
        a21 a21Var3 = new a21("ORIGINAL", 2);
        Z = a21Var3;
        h0 = new a21[]{a21Var, a21Var2, a21Var3};
    }

    public static a21 valueOf(String str) {
        return (a21) Enum.valueOf(a21.class, str);
    }

    public static a21[] values() {
        return (a21[]) h0.clone();
    }
}
