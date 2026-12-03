package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zb8 {
    public static final zb8 X;
    public static final zb8 Y;
    public static final zb8 Z;
    public static final zb8 h0;
    public static final /* synthetic */ zb8[] i0;
    public static final /* synthetic */ dg2 j0;

    static {
        zb8 zb8Var = new zb8("LIKED", 0);
        X = zb8Var;
        zb8 zb8Var2 = new zb8("LIBRARY", 1);
        Y = zb8Var2;
        zb8 zb8Var3 = new zb8("UPLOADED", 2);
        Z = zb8Var3;
        zb8 zb8Var4 = new zb8("DOWNLOADED", 3);
        h0 = zb8Var4;
        zb8[] zb8VarArr = {zb8Var, zb8Var2, zb8Var3, zb8Var4};
        i0 = zb8VarArr;
        j0 = new dg2(zb8VarArr);
    }

    public static zb8 valueOf(String str) {
        return (zb8) Enum.valueOf(zb8.class, str);
    }

    public static zb8[] values() {
        return (zb8[]) i0.clone();
    }
}
