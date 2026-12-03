package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zg7 {
    public static final zg7 X;
    public static final zg7 Y;
    public static final zg7 Z;
    public static final zg7 h0;
    public static final zg7 i0;
    public static final zg7 j0;
    public static final /* synthetic */ zg7[] k0;

    /* JADX INFO: Fake field, exist only in values array */
    zg7 EF0;

    static {
        zg7 zg7Var = new zg7("OTHER", 0);
        zg7 zg7Var2 = new zg7("ORIENTATION", 1);
        zg7 zg7Var3 = new zg7("BYTE_SEGMENTS", 2);
        X = zg7Var3;
        zg7 zg7Var4 = new zg7("ERROR_CORRECTION_LEVEL", 3);
        Y = zg7Var4;
        zg7 zg7Var5 = new zg7("ERRORS_CORRECTED", 4);
        Z = zg7Var5;
        zg7 zg7Var6 = new zg7("ERASURES_CORRECTED", 5);
        zg7 zg7Var7 = new zg7("ISSUE_NUMBER", 6);
        zg7 zg7Var8 = new zg7("SUGGESTED_PRICE", 7);
        zg7 zg7Var9 = new zg7("POSSIBLE_COUNTRY", 8);
        zg7 zg7Var10 = new zg7("UPC_EAN_EXTENSION", 9);
        zg7 zg7Var11 = new zg7("PDF417_EXTRA_METADATA", 10);
        zg7 zg7Var12 = new zg7("STRUCTURED_APPEND_SEQUENCE", 11);
        h0 = zg7Var12;
        zg7 zg7Var13 = new zg7("STRUCTURED_APPEND_PARITY", 12);
        i0 = zg7Var13;
        zg7 zg7Var14 = new zg7("SYMBOLOGY_IDENTIFIER", 13);
        j0 = zg7Var14;
        k0 = new zg7[]{zg7Var, zg7Var2, zg7Var3, zg7Var4, zg7Var5, zg7Var6, zg7Var7, zg7Var8, zg7Var9, zg7Var10, zg7Var11, zg7Var12, zg7Var13, zg7Var14};
    }

    public static zg7 valueOf(String str) {
        return (zg7) Enum.valueOf(zg7.class, str);
    }

    public static zg7[] values() {
        return (zg7[]) k0.clone();
    }
}
