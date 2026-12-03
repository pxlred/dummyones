package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bw5 {
    public static final bw5 X;
    public static final bw5 Y;
    public static final /* synthetic */ bw5[] Z;

    static {
        bw5 bw5Var = new bw5("Min", 0);
        X = bw5Var;
        bw5 bw5Var2 = new bw5("Max", 1);
        Y = bw5Var2;
        Z = new bw5[]{bw5Var, bw5Var2};
    }

    public static bw5 valueOf(String str) {
        return (bw5) Enum.valueOf(bw5.class, str);
    }

    public static bw5[] values() {
        return (bw5[]) Z.clone();
    }
}
