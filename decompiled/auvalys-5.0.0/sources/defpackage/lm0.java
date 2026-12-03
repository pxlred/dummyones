package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lm0 {
    public static final lm0 X;
    public static final lm0 Y;
    public static final /* synthetic */ lm0[] Z;

    static {
        lm0 lm0Var = new lm0("STOPPED", 0);
        X = lm0Var;
        lm0 lm0Var2 = new lm0("STARTED", 1);
        Y = lm0Var2;
        Z = new lm0[]{lm0Var, lm0Var2};
    }

    public static lm0 valueOf(String str) {
        return (lm0) Enum.valueOf(lm0.class, str);
    }

    public static lm0[] values() {
        return (lm0[]) Z.clone();
    }
}
