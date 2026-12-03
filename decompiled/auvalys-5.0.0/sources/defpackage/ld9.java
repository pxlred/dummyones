package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ld9 {
    public static final ld9 X;
    public static final ld9 Y;
    public static final /* synthetic */ ld9[] Z;

    static {
        ld9 ld9Var = new ld9("DEFERRED", 0);
        X = ld9Var;
        ld9 ld9Var2 = new ld9("IMMEDIATE", 1);
        Y = ld9Var2;
        Z = new ld9[]{ld9Var, ld9Var2, new ld9("EXCLUSIVE", 2)};
    }

    public static ld9 valueOf(String str) {
        return (ld9) Enum.valueOf(ld9.class, str);
    }

    public static ld9[] values() {
        return (ld9[]) Z.clone();
    }
}
