package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xa9 {
    public static final xa9 X;
    public static final xa9 Y;
    public static final xa9 Z;
    public static final xa9 h0;
    public static final xa9 i0;
    public static final xa9 j0;
    public static final xa9 k0;
    public static final xa9 l0;
    public static final xa9 m0;
    public static final xa9 n0;
    public static final xa9 o0;
    public static final /* synthetic */ xa9[] p0;
    public static final /* synthetic */ dg2 q0;

    static {
        xa9 xa9Var = new xa9("LATIN", 0);
        X = xa9Var;
        xa9 xa9Var2 = new xa9("CJK", 1);
        Y = xa9Var2;
        xa9 xa9Var3 = new xa9("HANGUL", 2);
        Z = xa9Var3;
        xa9 xa9Var4 = new xa9("CYRILLIC", 3);
        h0 = xa9Var4;
        xa9 xa9Var5 = new xa9("ARABIC", 4);
        i0 = xa9Var5;
        xa9 xa9Var6 = new xa9("HEBREW", 5);
        j0 = xa9Var6;
        xa9 xa9Var7 = new xa9("INDIC", 6);
        k0 = xa9Var7;
        xa9 xa9Var8 = new xa9("THAI", 7);
        l0 = xa9Var8;
        xa9 xa9Var9 = new xa9("GREEK", 8);
        m0 = xa9Var9;
        xa9 xa9Var10 = new xa9("OTHER", 9);
        n0 = xa9Var10;
        xa9 xa9Var11 = new xa9("NONE", 10);
        o0 = xa9Var11;
        xa9[] xa9VarArr = {xa9Var, xa9Var2, xa9Var3, xa9Var4, xa9Var5, xa9Var6, xa9Var7, xa9Var8, xa9Var9, xa9Var10, xa9Var11};
        p0 = xa9VarArr;
        q0 = new dg2(xa9VarArr);
    }

    public static xa9 valueOf(String str) {
        return (xa9) Enum.valueOf(xa9.class, str);
    }

    public static xa9[] values() {
        return (xa9[]) p0.clone();
    }
}
