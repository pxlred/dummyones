package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rp2 {
    public static final qp2 Companion;
    public static final g84 X;
    public static final rp2 Y;
    public static final rp2 Z;
    public static final rp2 h0;
    public static final rp2 i0;
    public static final rp2 j0;
    public static final /* synthetic */ rp2[] k0;

    static {
        rp2 rp2Var = new rp2("PEAK", 0);
        Y = rp2Var;
        rp2 rp2Var2 = new rp2("LOW_SHELF", 1);
        Z = rp2Var2;
        rp2 rp2Var3 = new rp2("HIGH_SHELF", 2);
        h0 = rp2Var3;
        rp2 rp2Var4 = new rp2("LOW_PASS", 3);
        i0 = rp2Var4;
        rp2 rp2Var5 = new rp2("HIGH_PASS", 4);
        j0 = rp2Var5;
        k0 = new rp2[]{rp2Var, rp2Var2, rp2Var3, rp2Var4, rp2Var5};
        Companion = new qp2();
        X = q42.I(fc4.X, new dh2((byte) 10));
    }

    public static rp2 valueOf(String str) {
        return (rp2) Enum.valueOf(rp2.class, str);
    }

    public static rp2[] values() {
        return (rp2[]) k0.clone();
    }
}
