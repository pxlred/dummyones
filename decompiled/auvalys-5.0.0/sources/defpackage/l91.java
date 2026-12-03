package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l91 {
    public static final float[] a;
    public static final float[] b;
    public static final nd9 c;
    public static final nd9 d;
    public static final di7 e;
    public static final di7 f;
    public static final di7 g;
    public static final di7 h;
    public static final di7 i;
    public static final di7 j;
    public static final di7 k;
    public static final di7 l;
    public static final di7 m;
    public static final di7 n;
    public static final di7 o;
    public static final di7 p;
    public static final di7 q;
    public static final di7 r;
    public static final a64 s;
    public static final a64 t;
    public static final di7 u;
    public static final di7 v;
    public static final di7 w;
    public static final xy5 x;
    public static final h91[] y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        nd9 nd9Var = new nd9(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        nd9 nd9Var2 = new nd9(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        nd9 nd9Var3 = new nd9(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        c = nd9Var3;
        nd9 nd9Var4 = new nd9(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        d = nd9Var4;
        yx9 yx9Var = rw.B;
        di7 di7Var = new di7("sRGB IEC61966-2.1", fArr, yx9Var, nd9Var, 0);
        e = di7Var;
        di7 di7Var2 = new di7("sRGB IEC61966-2.1 (Linear)", fArr, yx9Var, 1.0d, 0.0f, 1.0f, 1);
        f = di7Var2;
        di7 di7Var3 = new di7("scRGB-nl IEC 61966-2-2:2003", fArr, yx9Var, null, new qi0((byte) 26), new qi0((byte) 27), -0.799f, 2.399f, nd9Var, 2);
        g = di7Var3;
        di7 di7Var4 = new di7("scRGB IEC 61966-2-2:2003", fArr, yx9Var, 1.0d, -0.5f, 7.499f, 3);
        h = di7Var4;
        di7 di7Var5 = new di7("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, yx9Var, new nd9(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        i = di7Var5;
        di7 di7Var6 = new di7("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, yx9Var, new nd9(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        j = di7Var6;
        di7 di7Var7 = new di7("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new yx9(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        k = di7Var7;
        di7 di7Var8 = new di7("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, yx9Var, nd9Var, 7);
        l = di7Var8;
        double d2 = 0.2222222222222222d;
        double d3 = 0.081d;
        double d4 = 2.2222222222222223d;
        double d5 = 0.9099181073703367d;
        double d6 = 0.09008189262966333d;
        di7 di7Var9 = new di7("NTSC (1953)", fArr2, rw.y, new nd9(d4, d5, d6, d2, d3), 8);
        m = di7Var9;
        di7 di7Var10 = new di7("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, yx9Var, new nd9(d4, d5, d6, d2, d3), 9);
        n = di7Var10;
        di7 di7Var11 = new di7("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, yx9Var, 2.2d, 0.0f, 1.0f, 10);
        o = di7Var11;
        di7 di7Var12 = new di7("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, rw.z, new nd9(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        p = di7Var12;
        yx9 yx9Var2 = rw.A;
        di7 di7Var13 = new di7("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, yx9Var2, 1.0d, -65504.0f, 65504.0f, 12);
        q = di7Var13;
        di7 di7Var14 = new di7("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, yx9Var2, 1.0d, -65504.0f, 65504.0f, 13);
        r = di7Var14;
        a64 a64Var = new a64("Generic XYZ", 12884901889L, 14, (byte) 1);
        s = a64Var;
        a64 a64Var2 = new a64("Generic L*a*b*", 12884901890L, 15, (byte) 0);
        t = a64Var2;
        di7 di7Var15 = new di7("None", fArr, yx9Var, nd9Var2, 16);
        u = di7Var15;
        di7 di7Var16 = new di7("Hybrid Log Gamma encoding", fArr3, yx9Var, null, new qi0((byte) 28), new qi0((byte) 29), 0.0f, 1.0f, nd9Var3, 17);
        v = di7Var16;
        di7 di7Var17 = new di7("Perceptual Quantizer encoding", fArr3, yx9Var, null, new k91((byte) 0), new k91((byte) 1), 0.0f, 1.0f, nd9Var4, 18);
        w = di7Var17;
        xy5 xy5Var = new xy5(12884901890L, 19, "Oklab");
        x = xy5Var;
        y = new h91[]{di7Var, di7Var2, di7Var3, di7Var4, di7Var5, di7Var6, di7Var7, di7Var8, di7Var9, di7Var10, di7Var11, di7Var12, di7Var13, di7Var14, a64Var, a64Var2, di7Var15, di7Var16, di7Var17, xy5Var};
    }

    public static double a(nd9 nd9Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = nd9Var.b;
        double d6 = nd9Var.c;
        double d7 = nd9Var.d;
        double d8 = nd9Var.e;
        double d9 = nd9Var.f;
        double d10 = d5 * d4;
        return (nd9Var.g + 1.0d) * d3 * (d10 <= 1.0d ? Math.pow(d10, d6) : Math.exp((d4 - d9) * d7) + d8);
    }

    public static double b(nd9 nd9Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = 1.0d / nd9Var.b;
        double d5 = 1.0d / nd9Var.c;
        double d6 = 1.0d / nd9Var.d;
        double d7 = nd9Var.e;
        double d8 = nd9Var.f;
        double d9 = (d2 * d3) / (nd9Var.g + 1.0d);
        return d3 * (d9 <= 1.0d ? Math.pow(d9, d5) * d4 : (Math.log(d9 - d7) * d6) + d8);
    }

    public static double c(nd9 nd9Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = nd9Var.b;
        double d6 = nd9Var.d;
        double dPow = (Math.pow(d4, d6) * nd9Var.c) + d5;
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d4, d6) * nd9Var.f) + nd9Var.e), nd9Var.g) * d3;
    }

    public static double d(nd9 nd9Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = -nd9Var.b;
        double d6 = nd9Var.e;
        double d7 = 1.0d / nd9Var.g;
        return Math.pow(Math.max((Math.pow(d4, d7) * d6) + d5, 0.0d) / ((Math.pow(d4, d7) * (-nd9Var.f)) + nd9Var.c), 1.0d / nd9Var.d) * d3;
    }
}
