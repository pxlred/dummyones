package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f17 {
    public static final ww6 Z;
    public static final f17 h0;
    public static final f17 i0;
    public static final f17 j0;
    public static final f17 k0;
    public static final f17 l0;
    public static final f17 m0;
    public static final f17 n0;
    public static final f17 o0;
    public static final f17 p0;
    public static final /* synthetic */ f17[] q0;
    public static final /* synthetic */ dg2 r0;
    public final String X;
    public final int[] Y;

    static {
        f17 f17Var = new f17("MAJ", 0, "", new int[]{0, 4, 7});
        h0 = f17Var;
        f17 f17Var2 = new f17("MIN", 1, "m", new int[]{0, 3, 7});
        i0 = f17Var2;
        f17 f17Var3 = new f17("DOM7", 2, "7", new int[]{0, 4, 7, 10});
        j0 = f17Var3;
        f17 f17Var4 = new f17("MAJ7", 3, "maj7", new int[]{0, 4, 7, 11});
        k0 = f17Var4;
        f17 f17Var5 = new f17("MIN7", 4, "m7", new int[]{0, 3, 7, 10});
        l0 = f17Var5;
        f17 f17Var6 = new f17("SUS2", 5, "sus2", new int[]{0, 2, 7});
        m0 = f17Var6;
        f17 f17Var7 = new f17("SUS4", 6, "sus4", new int[]{0, 5, 7});
        n0 = f17Var7;
        f17 f17Var8 = new f17("DIM", 7, "dim", new int[]{0, 3, 6});
        o0 = f17Var8;
        f17 f17Var9 = new f17("AUG", 8, "aug", new int[]{0, 4, 8});
        p0 = f17Var9;
        f17[] f17VarArr = {f17Var, f17Var2, f17Var3, f17Var4, f17Var5, f17Var6, f17Var7, f17Var8, f17Var9};
        q0 = f17VarArr;
        r0 = new dg2(f17VarArr);
        Z = new ww6((byte) 6);
    }

    public f17(String str, int i, String str2, int[] iArr) {
        this.X = str2;
        this.Y = iArr;
    }

    public static f17 valueOf(String str) {
        return (f17) Enum.valueOf(f17.class, str);
    }

    public static f17[] values() {
        return (f17[]) q0.clone();
    }

    public final f17 a() {
        int iOrdinal = ordinal();
        return (iOrdinal == 1 || iOrdinal == 4 || iOrdinal == 7) ? i0 : h0;
    }
}
