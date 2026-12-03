package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class me2 {
    public static final me2 X;
    public static final me2 Y;
    public static final me2 Z;
    public static final me2 h0;
    public static final me2 i0;
    public static final me2 j0;
    public static final me2 k0;
    public static final /* synthetic */ me2[] l0;

    static {
        me2 me2Var = new me2("ERROR_CORRECTION", 0);
        X = me2Var;
        me2 me2Var2 = new me2("CHARACTER_SET", 1);
        Y = me2Var2;
        me2 me2Var3 = new me2("DATA_MATRIX_SHAPE", 2);
        me2 me2Var4 = new me2("DATA_MATRIX_COMPACT", 3);
        me2 me2Var5 = new me2("MIN_SIZE", 4);
        me2 me2Var6 = new me2("MAX_SIZE", 5);
        me2 me2Var7 = new me2("MARGIN", 6);
        Z = me2Var7;
        me2 me2Var8 = new me2("PDF417_COMPACT", 7);
        me2 me2Var9 = new me2("PDF417_COMPACTION", 8);
        me2 me2Var10 = new me2("PDF417_DIMENSIONS", 9);
        me2 me2Var11 = new me2("PDF417_AUTO_ECI", 10);
        me2 me2Var12 = new me2("AZTEC_LAYERS", 11);
        me2 me2Var13 = new me2("QR_VERSION", 12);
        h0 = me2Var13;
        me2 me2Var14 = new me2("QR_MASK_PATTERN", 13);
        i0 = me2Var14;
        me2 me2Var15 = new me2("QR_COMPACT", 14);
        j0 = me2Var15;
        me2 me2Var16 = new me2("GS1_FORMAT", 15);
        k0 = me2Var16;
        l0 = new me2[]{me2Var, me2Var2, me2Var3, me2Var4, me2Var5, me2Var6, me2Var7, me2Var8, me2Var9, me2Var10, me2Var11, me2Var12, me2Var13, me2Var14, me2Var15, me2Var16, new me2("FORCE_CODE_SET", 16), new me2("FORCE_C40", 17), new me2("CODE128_COMPACT", 18)};
    }

    public static me2 valueOf(String str) {
        return (me2) Enum.valueOf(me2.class, str);
    }

    public static me2[] values() {
        return (me2[]) l0.clone();
    }
}
