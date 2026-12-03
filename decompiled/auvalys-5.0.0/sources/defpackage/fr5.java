package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fr5 {
    public static final fr5 X;
    public static final fr5 Y;
    public static final fr5 Z;
    public static final /* synthetic */ fr5[] h0;

    static {
        fr5 fr5Var = new fr5("Default", 0);
        X = fr5Var;
        fr5 fr5Var2 = new fr5("UserInput", 1);
        Y = fr5Var2;
        fr5 fr5Var3 = new fr5("PreventUserInput", 2);
        Z = fr5Var3;
        h0 = new fr5[]{fr5Var, fr5Var2, fr5Var3};
    }

    public static fr5 valueOf(String str) {
        return (fr5) Enum.valueOf(fr5.class, str);
    }

    public static fr5[] values() {
        return (fr5[]) h0.clone();
    }
}
