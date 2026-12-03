package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kf2 {
    public static final kf2 X;
    public static final kf2 Y;
    public static final kf2 Z;
    public static final /* synthetic */ kf2[] h0;

    static {
        kf2 kf2Var = new kf2("PreEnter", 0);
        X = kf2Var;
        kf2 kf2Var2 = new kf2("Visible", 1);
        Y = kf2Var2;
        kf2 kf2Var3 = new kf2("PostExit", 2);
        Z = kf2Var3;
        h0 = new kf2[]{kf2Var, kf2Var2, kf2Var3};
    }

    public static kf2 valueOf(String str) {
        return (kf2) Enum.valueOf(kf2.class, str);
    }

    public static kf2[] values() {
        return (kf2[]) h0.clone();
    }
}
