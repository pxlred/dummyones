package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qs7 {
    public static final qs7 X;
    public static final qs7 Y;
    public static final /* synthetic */ qs7[] Z;

    static {
        qs7 qs7Var = new qs7("YOUTUBE", 0);
        X = qs7Var;
        qs7 qs7Var2 = new qs7("DEVICE", 1);
        Y = qs7Var2;
        Z = new qs7[]{qs7Var, qs7Var2};
    }

    public static qs7 valueOf(String str) {
        return (qs7) Enum.valueOf(qs7.class, str);
    }

    public static qs7[] values() {
        return (qs7[]) Z.clone();
    }
}
