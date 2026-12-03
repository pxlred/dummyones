package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bm5 {
    public static final bm5 Y;
    public static final bm5 Z;
    public static final bm5 h0;
    public static final bm5 i0;
    public static final /* synthetic */ bm5[] j0;
    public static final /* synthetic */ dg2 k0;
    public final float X;

    static {
        bm5 bm5Var = new bm5("SLOWED", 0, 0.1f);
        Y = bm5Var;
        bm5 bm5Var2 = new bm5("PARTY", 1, 0.82f);
        Z = bm5Var2;
        bm5 bm5Var3 = new bm5("LIVELY", 2, 0.7f);
        h0 = bm5Var3;
        bm5 bm5Var4 = new bm5("CALM", 3, 0.2f);
        i0 = bm5Var4;
        bm5[] bm5VarArr = {bm5Var, bm5Var2, bm5Var3, bm5Var4};
        j0 = bm5VarArr;
        k0 = new dg2(bm5VarArr);
    }

    public bm5(String str, int i, float f) {
        this.X = f;
    }

    public static bm5 valueOf(String str) {
        return (bm5) Enum.valueOf(bm5.class, str);
    }

    public static bm5[] values() {
        return (bm5[]) j0.clone();
    }
}
