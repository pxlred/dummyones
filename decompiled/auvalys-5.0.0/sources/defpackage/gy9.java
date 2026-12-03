package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gy9 {
    public static final gy9 X;
    public static final gy9 Y;
    public static final gy9 Z;
    public static final /* synthetic */ gy9[] h0;

    static {
        gy9 gy9Var = new gy9("ROUNDED", 0);
        X = gy9Var;
        gy9 gy9Var2 = new gy9("CIRCLE", 1);
        Y = gy9Var2;
        gy9 gy9Var3 = new gy9("SQUARE", 2);
        Z = gy9Var3;
        h0 = new gy9[]{gy9Var, gy9Var2, gy9Var3};
    }

    public static gy9 valueOf(String str) {
        return (gy9) Enum.valueOf(gy9.class, str);
    }

    public static gy9[] values() {
        return (gy9[]) h0.clone();
    }
}
