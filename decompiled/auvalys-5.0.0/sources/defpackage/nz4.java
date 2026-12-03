package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nz4 {
    public static final nz4 X;
    public static final nz4 Y;
    public static final nz4 Z;
    public static final /* synthetic */ nz4[] h0;

    static {
        nz4 nz4Var = new nz4("IsPlacedInLookahead", 0);
        X = nz4Var;
        nz4 nz4Var2 = new nz4("IsPlacedInApproach", 1);
        Y = nz4Var2;
        nz4 nz4Var3 = new nz4("IsNotPlaced", 2);
        Z = nz4Var3;
        h0 = new nz4[]{nz4Var, nz4Var2, nz4Var3};
    }

    public static nz4 valueOf(String str) {
        return (nz4) Enum.valueOf(nz4.class, str);
    }

    public static nz4[] values() {
        return (nz4[]) h0.clone();
    }
}
