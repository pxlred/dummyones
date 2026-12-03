package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zz7 {
    public static final zz7 X;
    public static final zz7 Y;
    public static final zz7 Z;
    public static final /* synthetic */ zz7[] h0;

    static {
        zz7 zz7Var = new zz7("OFF", 0);
        X = zz7Var;
        zz7 zz7Var2 = new zz7("SOFT", 1);
        Y = zz7Var2;
        zz7 zz7Var3 = new zz7("STRONG", 2);
        Z = zz7Var3;
        h0 = new zz7[]{zz7Var, zz7Var2, zz7Var3};
    }

    public static zz7 valueOf(String str) {
        return (zz7) Enum.valueOf(zz7.class, str);
    }

    public static zz7[] values() {
        return (zz7[]) h0.clone();
    }
}
