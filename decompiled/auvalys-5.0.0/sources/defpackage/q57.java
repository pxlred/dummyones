package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class q57 {
    public static final p57 a;
    public static final p57 b;
    public static final p57 c;
    public static final p57 d;
    public static final p57 e;
    public static final p57 f;
    public static final p57 g;
    public static final p57 h;
    public static final p57 i;
    public static final p57 j;

    static {
        xx9 xx9Var = si3.b;
        s57 s57Var = s57.o0;
        n6a n6aVar = r57.a;
        n6a n6aVar2 = r57.b;
        n6a n6aVar3 = r57.c;
        a = new p57("sRGB", xx9Var, s57Var, n6aVar, n6aVar2, n6aVar3, new i07((byte) 6));
        js5 js5Var = js5.L0;
        b = r57.a("Linear sRGB", xx9Var, js5Var, n6aVar, n6aVar2, n6aVar3);
        xx9 xx9Var2 = r57.d;
        c = r57.a("ACES2065-1", xx9Var2, js5Var, r57.e, r57.f, r57.g);
        d dVar = d.X;
        n6a n6aVar4 = r57.h;
        n6a n6aVar5 = r57.i;
        n6a n6aVar6 = r57.j;
        r57.a("ACEScc", xx9Var2, dVar, n6aVar4, n6aVar5, n6aVar6);
        r57.a("ACEScct", xx9Var2, e.X, n6aVar4, n6aVar5, n6aVar6);
        d = r57.a("ACEScg", xx9Var2, js5Var, n6aVar4, n6aVar5, n6aVar6);
        m57 m57Var = new m57(2.19921875d);
        Double dValueOf = Double.valueOf(0.64d);
        Double dValueOf2 = Double.valueOf(0.33d);
        n6a n6aVar7 = new n6a(dValueOf, dValueOf2);
        n6a n6aVar8 = new n6a(Double.valueOf(0.21d), Double.valueOf(0.71d));
        Double dValueOf3 = Double.valueOf(0.15d);
        Double dValueOf4 = Double.valueOf(0.06d);
        e = r57.a("Adobe RGB", xx9Var, m57Var, n6aVar7, n6aVar8, new n6a(dValueOf3, dValueOf4));
        f = new p57("BT.2020", xx9Var, w70.X, new n6a(Double.valueOf(0.708d), Double.valueOf(0.292d)), new n6a(Double.valueOf(0.17d), Double.valueOf(0.797d)), new n6a(Double.valueOf(0.131d), Double.valueOf(0.046d)), new i07((byte) 7));
        g = r57.a("BT.709", xx9Var, x70.X, new n6a(dValueOf, dValueOf2), new n6a(Double.valueOf(0.3d), Double.valueOf(0.6d)), new n6a(dValueOf3, dValueOf4));
        xx9 xx9Var3 = new xx9("DCI P3", new n6a(Double.valueOf(0.314d), Double.valueOf(0.351d)));
        m57 m57Var2 = new m57(2.6d);
        Double dValueOf5 = Double.valueOf(0.68d);
        Double dValueOf6 = Double.valueOf(0.32d);
        n6a n6aVar9 = new n6a(dValueOf5, dValueOf6);
        Double dValueOf7 = Double.valueOf(0.265d);
        Double dValueOf8 = Double.valueOf(0.69d);
        h = r57.a("DCI P3", xx9Var3, m57Var2, n6aVar9, new n6a(dValueOf7, dValueOf8), new n6a(dValueOf3, dValueOf4));
        i = r57.a("Display P3", xx9Var, s57Var, new n6a(dValueOf5, dValueOf6), new n6a(dValueOf7, dValueOf8), new n6a(dValueOf3, dValueOf4));
        j = r57.a("ROMM RGB", si3.a, s57.Y, new n6a(Double.valueOf(0.7347d), Double.valueOf(0.2653d)), new n6a(Double.valueOf(0.1596d), Double.valueOf(0.8404d)), new n6a(Double.valueOf(0.0366d), Double.valueOf(1.0E-4d)));
    }
}
