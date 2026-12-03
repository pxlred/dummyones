package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cw5 {
    public static final cw5 X;
    public static final cw5 Y;
    public static final /* synthetic */ cw5[] Z;

    static {
        cw5 cw5Var = new cw5("Width", 0);
        X = cw5Var;
        cw5 cw5Var2 = new cw5("Height", 1);
        Y = cw5Var2;
        Z = new cw5[]{cw5Var, cw5Var2};
    }

    public static cw5 valueOf(String str) {
        return (cw5) Enum.valueOf(cw5.class, str);
    }

    public static cw5[] values() {
        return (cw5[]) Z.clone();
    }
}
