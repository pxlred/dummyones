package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rv8 {
    public static final rv8 X;
    public static final rv8 Y;
    public static final rv8 Z;
    public static final rv8 h0;
    public static final rv8 i0;
    public static final rv8 j0;
    public static final rv8 k0;
    public static final rv8 l0;
    public static final /* synthetic */ rv8[] m0;

    static {
        rv8 rv8Var = new rv8("CONNECTING", 0);
        X = rv8Var;
        rv8 rv8Var2 = new rv8("CONTACTING", 1);
        Y = rv8Var2;
        rv8 rv8Var3 = new rv8("READING", 2);
        Z = rv8Var3;
        rv8 rv8Var4 = new rv8("SENDING", 3);
        h0 = rv8Var4;
        rv8 rv8Var5 = new rv8("WAITING", 4);
        i0 = rv8Var5;
        rv8 rv8Var6 = new rv8("BACKUP", 5);
        j0 = rv8Var6;
        rv8 rv8Var7 = new rv8("MERGING", 6);
        k0 = rv8Var7;
        rv8 rv8Var8 = new rv8("FINISHING", 7);
        l0 = rv8Var8;
        m0 = new rv8[]{rv8Var, rv8Var2, rv8Var3, rv8Var4, rv8Var5, rv8Var6, rv8Var7, rv8Var8};
    }

    public static rv8 valueOf(String str) {
        return (rv8) Enum.valueOf(rv8.class, str);
    }

    public static rv8[] values() {
        return (rv8[]) m0.clone();
    }
}
