package defpackage;

import android.util.Size;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class os8 {
    public static final os8 Z;
    public static final os8 h0;
    public static final os8 i0;
    public static final os8 j0;
    public static final os8 k0;
    public static final os8 l0;
    public static final os8 m0;
    public static final os8 n0;
    public static final os8 o0;
    public static final os8 p0;
    public static final os8 q0;
    public static final os8 r0;
    public static final os8 s0;
    public static final os8 t0;
    public static final os8 u0;
    public static final /* synthetic */ os8[] v0;
    public static final /* synthetic */ dg2 w0;
    public final byte X;
    public final Size Y;

    static {
        os8 os8Var = new os8("VGA", 0, 0, new Size(640, 480));
        Z = os8Var;
        os8 os8Var2 = new os8("X_VGA", 1, 1, new Size(1024, 768));
        h0 = os8Var2;
        os8 os8Var3 = new os8("S720P_16_9", 2, 2, new Size(1280, 720));
        i0 = os8Var3;
        os8 os8Var4 = new os8("PREVIEW", 3, 3, null);
        j0 = os8Var4;
        os8 os8Var5 = new os8("S1080P_4_3", 4, 4, new Size(1440, 1080));
        k0 = os8Var5;
        os8 os8Var6 = new os8("S1080P_16_9", 5, 5, new Size(1920, 1080));
        l0 = os8Var6;
        os8 os8Var7 = new os8("S1440P_4_3", 6, 6, new Size(1920, 1440));
        m0 = os8Var7;
        os8 os8Var8 = new os8("S1440P_16_9", 7, 7, new Size(2560, 1440));
        n0 = os8Var8;
        os8 os8Var9 = new os8("UHD", 8, 8, new Size(3840, 2160));
        o0 = os8Var9;
        os8 os8Var10 = new os8("RECORD", 9, 9, null);
        p0 = os8Var10;
        os8 os8Var11 = new os8("MAXIMUM", 10, 10, null);
        q0 = os8Var11;
        os8 os8Var12 = new os8("MAXIMUM_4_3", 11, 11, null);
        r0 = os8Var12;
        os8 os8Var13 = new os8("MAXIMUM_16_9", 12, 12, null);
        s0 = os8Var13;
        os8 os8Var14 = new os8("ULTRA_MAXIMUM", 13, 13, null);
        t0 = os8Var14;
        os8 os8Var15 = new os8("NOT_SUPPORT", 14, 14, null);
        u0 = os8Var15;
        os8[] os8VarArr = {os8Var, os8Var2, os8Var3, os8Var4, os8Var5, os8Var6, os8Var7, os8Var8, os8Var9, os8Var10, os8Var11, os8Var12, os8Var13, os8Var14, os8Var15};
        v0 = os8VarArr;
        w0 = new dg2(os8VarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public os8(String str, int i, int i2, Size size) {
        this.X = i2;
        this.Y = size;
    }

    public static os8 valueOf(String str) {
        return (os8) Enum.valueOf(os8.class, str);
    }

    public static os8[] values() {
        return (os8[]) v0.clone();
    }
}
