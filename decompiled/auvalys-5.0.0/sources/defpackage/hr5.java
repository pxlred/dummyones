package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hr5 {
    public static final hr5 X;
    public static final hr5 Y;
    public static final hr5 Z;
    public static final hr5 h0;
    public static final hr5 i0;
    public static final /* synthetic */ hr5[] j0;

    static {
        hr5 hr5Var = new hr5("Idle", 0);
        X = hr5Var;
        hr5 hr5Var2 = new hr5("MutatingPendingCatchUp", 1);
        Y = hr5Var2;
        hr5 hr5Var3 = new hr5("MutatingCatchingUp", 2);
        Z = hr5Var3;
        hr5 hr5Var4 = new hr5("Mutating", 3);
        h0 = hr5Var4;
        hr5 hr5Var5 = new hr5("Handoff", 4);
        i0 = hr5Var5;
        j0 = new hr5[]{hr5Var, hr5Var2, hr5Var3, hr5Var4, hr5Var5};
    }

    public static hr5 valueOf(String str) {
        return (hr5) Enum.valueOf(hr5.class, str);
    }

    public static hr5[] values() {
        return (hr5[]) j0.clone();
    }
}
