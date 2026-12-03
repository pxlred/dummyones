package defpackage;

import ai.onnxruntime.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yd8 {
    public static final yd8 k0;
    public static final /* synthetic */ yd8[] l0;
    public static final /* synthetic */ dg2 m0;
    public final float X;
    public final float Y;
    public final boolean Z;
    public final boolean h0;
    public final int i0;
    public final int j0;

    static {
        yd8 yd8Var = new yd8("NORMAL", 0, 1.0f, 0.0f, false, false, R.string.sound_style_normal, R.string.sound_style_normal_desc);
        k0 = yd8Var;
        yd8[] yd8VarArr = {yd8Var, new yd8("SPED_UP", 1, 1.25f, 0.0f, false, false, R.string.sound_style_sped_up, R.string.sound_style_sped_up_desc), new yd8("SLOWED_REVERB", 2, 0.85f, 1.0f, false, false, R.string.sound_style_slowed, R.string.sound_style_slowed_desc), new yd8("NIGHTCORE", 3, 1.4f, 0.0f, false, false, R.string.sound_style_nightcore, R.string.sound_style_nightcore_desc), new yd8("LOFI", 4, 0.94f, 0.45f, true, false, R.string.sound_style_lofi, R.string.sound_style_lofi_desc), new yd8("EIGHT_D", 5, 1.0f, 0.35f, false, true, R.string.sound_style_8d, R.string.sound_style_8d_desc), new yd8("CONCERT", 6, 1.0f, 0.75f, false, false, R.string.sound_style_concert, R.string.sound_style_concert_desc)};
        l0 = yd8VarArr;
        m0 = new dg2(yd8VarArr);
    }

    public yd8(String str, int i, float f, float f2, boolean z, boolean z2, int i2, int i3) {
        this.X = f;
        this.Y = f2;
        this.Z = z;
        this.h0 = z2;
        this.i0 = i2;
        this.j0 = i3;
    }

    public static yd8 valueOf(String str) {
        return (yd8) Enum.valueOf(yd8.class, str);
    }

    public static yd8[] values() {
        return (yd8[]) l0.clone();
    }
}
