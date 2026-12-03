package defpackage;

import ai.onnxruntime.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rz4 {
    public static final rz4 Z;
    public static final /* synthetic */ rz4[] h0;
    public static final /* synthetic */ dg2 i0;
    public final double X;
    public final int Y;

    static {
        rz4 rz4Var = new rz4("AGGRESSIVE", 0, -7.0d, R.string.sound_loudness_aggressive);
        Z = rz4Var;
        rz4[] rz4VarArr = {rz4Var, new rz4("LOUD", 1, -11.0d, R.string.sound_loudness_loud), new rz4("BALANCED", 2, -14.0d, R.string.sound_loudness_balanced), new rz4("QUIET", 3, -19.0d, R.string.sound_loudness_quiet)};
        h0 = rz4VarArr;
        i0 = new dg2(rz4VarArr);
    }

    public rz4(String str, int i, double d, int i2) {
        this.X = d;
        this.Y = i2;
    }

    public static rz4 valueOf(String str) {
        return (rz4) Enum.valueOf(rz4.class, str);
    }

    public static rz4[] values() {
        return (rz4[]) h0.clone();
    }
}
