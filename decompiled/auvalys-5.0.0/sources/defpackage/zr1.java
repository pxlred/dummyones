package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zr1 {
    public static final zr1 X;
    public static final zr1 Y;
    public static final zr1 Z;
    public static final zr1 h0;
    public static final /* synthetic */ zr1[] i0;

    static {
        zr1 zr1Var = new zr1("MEMORY_CACHE", 0);
        X = zr1Var;
        zr1 zr1Var2 = new zr1("MEMORY", 1);
        Y = zr1Var2;
        zr1 zr1Var3 = new zr1("DISK", 2);
        Z = zr1Var3;
        zr1 zr1Var4 = new zr1("NETWORK", 3);
        h0 = zr1Var4;
        i0 = new zr1[]{zr1Var, zr1Var2, zr1Var3, zr1Var4};
    }

    public static zr1 valueOf(String str) {
        return (zr1) Enum.valueOf(zr1.class, str);
    }

    public static zr1[] values() {
        return (zr1[]) i0.clone();
    }
}
