package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bn3 {
    public static final bn3 X;
    public static final bn3 Y;
    public static final bn3 Z;
    public static final bn3 h0;
    public static final bn3 i0;
    public static final /* synthetic */ bn3[] j0;

    static {
        bn3 bn3Var = new bn3("NOT_RECOGNISED", 0);
        X = bn3Var;
        bn3 bn3Var2 = new bn3("UNREADABLE", 1);
        Y = bn3Var2;
        bn3 bn3Var3 = new bn3("EMPTY", 2);
        Z = bn3Var3;
        bn3 bn3Var4 = new bn3("NONE_FOUND", 3);
        h0 = bn3Var4;
        bn3 bn3Var5 = new bn3("SAVE_FAILED", 4);
        i0 = bn3Var5;
        j0 = new bn3[]{bn3Var, bn3Var2, bn3Var3, bn3Var4, bn3Var5};
    }

    public static bn3 valueOf(String str) {
        return (bn3) Enum.valueOf(bn3.class, str);
    }

    public static bn3[] values() {
        return (bn3[]) j0.clone();
    }
}
