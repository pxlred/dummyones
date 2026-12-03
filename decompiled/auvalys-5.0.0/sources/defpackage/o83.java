package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o83 {
    public static final o83 X;
    public static final o83 Y;
    public static final o83 Z;
    public static final /* synthetic */ o83[] h0;

    static {
        o83 o83Var = new o83("None", 0);
        X = o83Var;
        o83 o83Var2 = new o83("Selection", 1);
        Y = o83Var2;
        o83 o83Var3 = new o83("Cursor", 2);
        Z = o83Var3;
        h0 = new o83[]{o83Var, o83Var2, o83Var3};
    }

    public static o83 valueOf(String str) {
        return (o83) Enum.valueOf(o83.class, str);
    }

    public static o83[] values() {
        return (o83[]) h0.clone();
    }
}
