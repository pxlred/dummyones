package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rn9 {
    public static final rn9 X;
    public static final rn9 Y;
    public static final rn9 Z;
    public static final /* synthetic */ rn9[] h0;

    static {
        rn9 rn9Var = new rn9("AFTER_SIGN_IN", 0);
        X = rn9Var;
        rn9 rn9Var2 = new rn9("LIVE", 1);
        Y = rn9Var2;
        rn9 rn9Var3 = new rn9("CHANGE", 2);
        Z = rn9Var3;
        h0 = new rn9[]{rn9Var, rn9Var2, rn9Var3};
    }

    public static rn9 valueOf(String str) {
        return (rn9) Enum.valueOf(rn9.class, str);
    }

    public static rn9[] values() {
        return (rn9[]) h0.clone();
    }
}
