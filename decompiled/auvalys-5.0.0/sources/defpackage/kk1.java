package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kk1 {
    public static final kk1 X;
    public static final kk1 Y;
    public static final kk1 Z;
    public static final kk1 h0;
    public static final /* synthetic */ kk1[] i0;

    static {
        kk1 kk1Var = new kk1("OWN_APP", 0);
        X = kk1Var;
        kk1 kk1Var2 = new kk1("MEDIA_NOTIFICATION", 1);
        Y = kk1Var2;
        kk1 kk1Var3 = new kk1("CAR", 2);
        Z = kk1Var3;
        kk1 kk1Var4 = new kk1("OTHER", 3);
        h0 = kk1Var4;
        i0 = new kk1[]{kk1Var, kk1Var2, kk1Var3, kk1Var4};
    }

    public static kk1 valueOf(String str) {
        return (kk1) Enum.valueOf(kk1.class, str);
    }

    public static kk1[] values() {
        return (kk1[]) i0.clone();
    }
}
