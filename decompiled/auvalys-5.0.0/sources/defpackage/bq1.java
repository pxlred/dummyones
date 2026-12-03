package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bq1 {
    public static final bq1 X;
    public static final bq1 Y;
    public static final bq1 Z;
    public static final bq1 h0;
    public static final /* synthetic */ bq1[] i0;

    static {
        bq1 bq1Var = new bq1("IDLE", 0);
        X = bq1Var;
        bq1 bq1Var2 = new bq1("ARMED", 1);
        Y = bq1Var2;
        bq1 bq1Var3 = new bq1("HANDOVER", 2);
        Z = bq1Var3;
        bq1 bq1Var4 = new bq1("FADING", 3);
        h0 = bq1Var4;
        i0 = new bq1[]{bq1Var, bq1Var2, bq1Var3, bq1Var4};
    }

    public static bq1 valueOf(String str) {
        return (bq1) Enum.valueOf(bq1.class, str);
    }

    public static bq1[] values() {
        return (bq1[]) i0.clone();
    }
}
