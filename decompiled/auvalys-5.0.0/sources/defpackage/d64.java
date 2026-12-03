package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d64 {
    public static final d64 Y;
    public static final d64 Z;
    public static final d64 h0;
    public static final d64 i0;
    public static final d64 j0;
    public static final d64 k0;
    public static final d64 l0;
    public static final d64 m0;
    public static final d64 n0;
    public static final d64 o0;
    public static final d64 p0;
    public static final /* synthetic */ d64[] q0;
    public static final /* synthetic */ dg2 r0;
    public final boolean X;

    static {
        d64 d64Var = new d64(0, "JAVANESE", true);
        Y = d64Var;
        d64 d64Var2 = new d64(1, "SUNDANESE", true);
        Z = d64Var2;
        d64 d64Var3 = new d64(2, "INDONESIAN", true);
        h0 = d64Var3;
        d64 d64Var4 = new d64(3, "ENGLISH", false);
        i0 = d64Var4;
        d64 d64Var5 = new d64(4, "KOREAN", false);
        j0 = d64Var5;
        d64 d64Var6 = new d64(5, "JAPANESE", false);
        k0 = d64Var6;
        d64 d64Var7 = new d64(6, "CHINESE", false);
        l0 = d64Var7;
        d64 d64Var8 = new d64(7, "ARABIC", false);
        m0 = d64Var8;
        d64 d64Var9 = new d64(8, "HINDI", false);
        n0 = d64Var9;
        d64 d64Var10 = new d64(9, "THAI", false);
        o0 = d64Var10;
        d64 d64Var11 = new d64(10, "SPANISH", false);
        p0 = d64Var11;
        d64[] d64VarArr = {d64Var, d64Var2, d64Var3, d64Var4, d64Var5, d64Var6, d64Var7, d64Var8, d64Var9, d64Var10, d64Var11};
        q0 = d64VarArr;
        r0 = new dg2(d64VarArr);
    }

    public d64(int i, String str, boolean z) {
        this.X = z;
    }

    public static d64 valueOf(String str) {
        return (d64) Enum.valueOf(d64.class, str);
    }

    public static d64[] values() {
        return (d64[]) q0.clone();
    }
}
