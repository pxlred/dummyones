package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vc4 {
    public static final vc4 X;
    public static final vc4 Y;
    public static final /* synthetic */ vc4[] Z;

    static {
        vc4 vc4Var = new vc4("WORDS", 0);
        X = vc4Var;
        vc4 vc4Var2 = new vc4("LETTERS", 1);
        Y = vc4Var2;
        Z = new vc4[]{vc4Var, vc4Var2};
    }

    public static vc4 valueOf(String str) {
        return (vc4) Enum.valueOf(vc4.class, str);
    }

    public static vc4[] values() {
        return (vc4[]) Z.clone();
    }
}
