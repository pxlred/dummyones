package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n90 {
    public static final n90 X;
    public static final /* synthetic */ n90[] Y;

    /* JADX INFO: Fake field, exist only in values array */
    n90 EF1;

    static {
        n90 n90Var = new n90("AZTEC", 0);
        n90 n90Var2 = new n90("CODABAR", 1);
        n90 n90Var3 = new n90("CODE_39", 2);
        n90 n90Var4 = new n90("CODE_93", 3);
        n90 n90Var5 = new n90("CODE_128", 4);
        n90 n90Var6 = new n90("DATA_MATRIX", 5);
        n90 n90Var7 = new n90("EAN_8", 6);
        n90 n90Var8 = new n90("EAN_13", 7);
        n90 n90Var9 = new n90("ITF", 8);
        n90 n90Var10 = new n90("MAXICODE", 9);
        n90 n90Var11 = new n90("PDF_417", 10);
        n90 n90Var12 = new n90("QR_CODE", 11);
        X = n90Var12;
        Y = new n90[]{n90Var, n90Var2, n90Var3, n90Var4, n90Var5, n90Var6, n90Var7, n90Var8, n90Var9, n90Var10, n90Var11, n90Var12, new n90("RSS_14", 12), new n90("RSS_EXPANDED", 13), new n90("UPC_A", 14), new n90("UPC_E", 15), new n90("UPC_EAN_EXTENSION", 16)};
    }

    public static n90 valueOf(String str) {
        return (n90) Enum.valueOf(n90.class, str);
    }

    public static n90[] values() {
        return (n90[]) Y.clone();
    }
}
