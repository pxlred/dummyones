package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w19 {
    public static final w19 X;
    public static final w19 Y;
    public static final w19 Z;
    public static final /* synthetic */ w19[] h0;

    static {
        w19 w19Var = new w19("CODE", 0);
        X = w19Var;
        w19 w19Var2 = new w19("PAGE", 1);
        Y = w19Var2;
        w19 w19Var3 = new w19("OTHER", 2);
        Z = w19Var3;
        h0 = new w19[]{w19Var, w19Var2, w19Var3};
    }

    public static w19 valueOf(String str) {
        return (w19) Enum.valueOf(w19.class, str);
    }

    public static w19[] values() {
        return (w19[]) h0.clone();
    }
}
