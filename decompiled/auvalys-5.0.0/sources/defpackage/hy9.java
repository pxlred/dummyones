package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hy9 {
    public static final hy9 X;
    public static final hy9 Y;
    public static final /* synthetic */ hy9[] Z;

    static {
        hy9 hy9Var = new hy9("DISC", 0);
        X = hy9Var;
        hy9 hy9Var2 = new hy9("PLAIN", 1);
        Y = hy9Var2;
        Z = new hy9[]{hy9Var, hy9Var2};
    }

    public static hy9 valueOf(String str) {
        return (hy9) Enum.valueOf(hy9.class, str);
    }

    public static hy9[] values() {
        return (hy9[]) Z.clone();
    }
}
