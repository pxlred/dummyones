package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ty2 {
    public static final ty2 X;
    public static final ty2 Y;
    public static final ty2 Z;
    public static final ty2 h0;
    public static final /* synthetic */ ty2[] i0;

    static {
        ty2 ty2Var = new ty2("STARTED", 0);
        X = ty2Var;
        ty2 ty2Var2 = new ty2("FRAME_INFO_COMPLETE", 1);
        Y = ty2Var2;
        ty2 ty2Var3 = new ty2("STREAM_RESULTS_COMPLETE", 2);
        Z = ty2Var3;
        ty2 ty2Var4 = new ty2("COMPLETE", 3);
        h0 = ty2Var4;
        i0 = new ty2[]{ty2Var, ty2Var2, ty2Var3, ty2Var4};
    }

    public static ty2 valueOf(String str) {
        return (ty2) Enum.valueOf(ty2.class, str);
    }

    public static ty2[] values() {
        return (ty2[]) i0.clone();
    }
}
