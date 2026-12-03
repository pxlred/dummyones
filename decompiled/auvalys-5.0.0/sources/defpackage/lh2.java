package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lh2 {
    public static final lh2 X;
    public static final lh2 Y;
    public static final lh2 Z;
    public static final /* synthetic */ lh2[] h0;

    static {
        lh2 lh2Var = new lh2("BARS", 0);
        X = lh2Var;
        lh2 lh2Var2 = new lh2("DOTS", 1);
        Y = lh2Var2;
        lh2 lh2Var3 = new lh2("WAVE", 2);
        Z = lh2Var3;
        h0 = new lh2[]{lh2Var, lh2Var2, lh2Var3};
    }

    public static lh2 valueOf(String str) {
        return (lh2) Enum.valueOf(lh2.class, str);
    }

    public static lh2[] values() {
        return (lh2[]) h0.clone();
    }
}
