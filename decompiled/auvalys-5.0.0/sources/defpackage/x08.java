package defpackage;

import ai.onnxruntime.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x08 {
    public static final x08 Y;
    public static final x08 Z;
    public static final x08 h0;
    public static final x08 i0;
    public static final /* synthetic */ x08[] j0;
    public static final /* synthetic */ dg2 k0;
    public final int X;

    static {
        x08 x08Var = new x08("GLASS", 0, R.string.lyrics_share_glass);
        Y = x08Var;
        x08 x08Var2 = new x08("SOLID", 1, R.string.lyrics_share_solid);
        Z = x08Var2;
        x08 x08Var3 = new x08("BLUR", 2, R.string.lyrics_share_blur);
        h0 = x08Var3;
        x08 x08Var4 = new x08("GRADIENT", 3, R.string.lyrics_share_gradient);
        i0 = x08Var4;
        x08[] x08VarArr = {x08Var, x08Var2, x08Var3, x08Var4};
        j0 = x08VarArr;
        k0 = new dg2(x08VarArr);
    }

    public x08(String str, int i, int i2) {
        this.X = i2;
    }

    public static x08 valueOf(String str) {
        return (x08) Enum.valueOf(x08.class, str);
    }

    public static x08[] values() {
        return (x08[]) j0.clone();
    }
}
