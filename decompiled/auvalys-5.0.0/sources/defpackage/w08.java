package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w08 {
    public static final w08 X;
    public static final w08 Y;
    public static final w08 Z;
    public static final /* synthetic */ w08[] h0;

    static {
        w08 w08Var = new w08("LEFT", 0);
        X = w08Var;
        w08 w08Var2 = new w08("CENTER", 1);
        Y = w08Var2;
        w08 w08Var3 = new w08("RIGHT", 2);
        Z = w08Var3;
        h0 = new w08[]{w08Var, w08Var2, w08Var3};
    }

    public static w08 valueOf(String str) {
        return (w08) Enum.valueOf(w08.class, str);
    }

    public static w08[] values() {
        return (w08[]) h0.clone();
    }
}
