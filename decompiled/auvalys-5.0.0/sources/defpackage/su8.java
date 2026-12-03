package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class su8 {
    public static final su8 X;
    public static final su8 Y;
    public static final su8 Z;
    public static final /* synthetic */ su8[] h0;

    static {
        su8 su8Var = new su8("WORD", 0);
        X = su8Var;
        su8 su8Var2 = new su8("LINE", 1);
        Y = su8Var2;
        su8 su8Var3 = new su8("NONE", 2);
        Z = su8Var3;
        h0 = new su8[]{su8Var, su8Var2, su8Var3};
    }

    public static su8 valueOf(String str) {
        return (su8) Enum.valueOf(su8.class, str);
    }

    public static su8[] values() {
        return (su8[]) h0.clone();
    }
}
