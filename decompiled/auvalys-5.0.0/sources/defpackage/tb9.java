package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tb9 {
    public static final tb9 X;
    public static final tb9 Y;
    public static final tb9 Z;
    public static final /* synthetic */ tb9[] h0;

    static {
        tb9 tb9Var = new tb9("On", 0);
        X = tb9Var;
        tb9 tb9Var2 = new tb9("Off", 1);
        Y = tb9Var2;
        tb9 tb9Var3 = new tb9("Indeterminate", 2);
        Z = tb9Var3;
        h0 = new tb9[]{tb9Var, tb9Var2, tb9Var3};
    }

    public static tb9 valueOf(String str) {
        return (tb9) Enum.valueOf(tb9.class, str);
    }

    public static tb9[] values() {
        return (tb9[]) h0.clone();
    }
}
