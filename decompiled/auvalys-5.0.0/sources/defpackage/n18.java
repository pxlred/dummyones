package defpackage;

import ai.onnxruntime.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n18 {
    public static final n18 h0;
    public static final n18 i0;
    public static final n18 j0;
    public static final /* synthetic */ n18[] k0;
    public static final /* synthetic */ dg2 l0;
    public final int X;
    public final byte Y;
    public final byte Z;

    static {
        n18 n18Var = new n18("SQUARE", 0, R.string.lyrics_share_ratio_square, 1, 1);
        h0 = n18Var;
        n18 n18Var2 = new n18("PORTRAIT", 1, R.string.lyrics_share_ratio_portrait, 4, 5);
        i0 = n18Var2;
        n18 n18Var3 = new n18("STORY", 2, R.string.lyrics_share_ratio_story, 9, 16);
        j0 = n18Var3;
        n18[] n18VarArr = {n18Var, n18Var2, n18Var3, new n18("WIDE", 3, R.string.lyrics_share_ratio_wide, 16, 9)};
        k0 = n18VarArr;
        l0 = new dg2(n18VarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n18(String str, int i, int i2, int i3, int i4) {
        this.X = i2;
        this.Y = i3;
        this.Z = i4;
    }

    public static n18 valueOf(String str) {
        return (n18) Enum.valueOf(n18.class, str);
    }

    public static n18[] values() {
        return (n18[]) k0.clone();
    }

    public final g76 a(int i) {
        byte b = this.Y;
        byte b2 = this.Z;
        int iM0 = k75.m0((i * Math.max((int) b, (int) b2)) / Math.min((int) b, (int) b2));
        int i2 = iM0 - (iM0 % 2);
        return b > b2 ? new g76(Integer.valueOf(i2), Integer.valueOf(i)) : b == b2 ? new g76(Integer.valueOf(i), Integer.valueOf(i)) : new g76(Integer.valueOf(i), Integer.valueOf(i2));
    }
}
