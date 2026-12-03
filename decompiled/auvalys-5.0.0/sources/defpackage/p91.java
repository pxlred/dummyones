package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class p91 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ p91(t91 t91Var) {
        this.X = (byte) 24;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        double d;
        double d2;
        double d3;
        double d4;
        byte b = this.X;
        double d5 = 90.0d;
        lo9 lo9Var = lo9.X;
        ba1 ba1Var = f75.a;
        zb2 zb2Var = (zb2) obj;
        switch (b) {
            case 0:
                zb2Var.getClass();
                return ba1Var.c();
            case 1:
                zb2Var.getClass();
                return new hk1(3.0d, 4.5d, 7.0d, 11.0d);
            case 2:
                zb2Var.getClass();
                return zb2Var.h;
            case 3:
                zb2Var.getClass();
                if (zb2Var.c) {
                    double d6 = zb2Var.d;
                    d = 24.0d;
                    if (d6 > -1.0d) {
                        if (d6 < 0.0d) {
                            d2 = (d6 - (-1.0d)) / 1.0d;
                            d3 = (1.0d - d2) * 24.0d;
                        } else if (d6 < 0.5d) {
                            double d7 = (d6 - 0.0d) / 0.5d;
                            d3 = (1.0d - d7) * 24.0d;
                            d4 = d7 * 29.0d;
                            d = d4 + d3;
                        } else {
                            d = 34.0d;
                            if (d6 < 1.0d) {
                                d2 = (d6 - 0.5d) / 0.5d;
                                d3 = (1.0d - d2) * 29.0d;
                            }
                        }
                        d4 = d2 * d;
                        d = d4 + d3;
                    }
                } else {
                    d = 98.0d;
                }
                return Double.valueOf(d);
            case 4:
                zb2Var.getClass();
                return zb2Var.g;
            case 5:
                zb2Var.getClass();
                return Double.valueOf(zb2Var.b == lo9Var ? 100.0d : 10.0d);
            case 6:
                zb2Var.getClass();
                return ba1Var.B();
            case 7:
                zb2Var.getClass();
                return zb2Var.f;
            case 8:
                zb2Var.getClass();
                return ba1Var.A();
            case 9:
                zb2Var.getClass();
                return new hk1(4.5d, 7.0d, 11.0d, 21.0d);
            case DictionaryEntry.BASE_FORM /* 10 */:
                zb2Var.getClass();
                return zb2Var.g;
            case DictionaryEntry.READING /* 11 */:
                zb2Var.getClass();
                lo9 lo9Var2 = zb2Var.b;
                boolean z = zb2Var.c;
                if (lo9Var2 != lo9Var) {
                    d5 = z ? 20.0d : 100.0d;
                } else if (z) {
                    d5 = 10.0d;
                }
                return Double.valueOf(d5);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                zb2Var.getClass();
                return ba1Var.y();
            case 13:
                zb2Var.getClass();
                return new hk1(4.5d, 7.0d, 11.0d, 21.0d);
            case 14:
                zb2Var.getClass();
                return zb2Var.i;
            case 15:
                zb2Var.getClass();
                return Double.valueOf(zb2Var.c ? 80.0d : 30.0d);
            case 16:
                zb2Var.getClass();
                return new hk1(3.0d, 4.5d, 7.0d, 11.0d);
            case 17:
                zb2Var.getClass();
                return zb2Var.e;
            case 18:
                zb2Var.getClass();
                return Double.valueOf(zb2Var.c ? 80.0d : 40.0d);
            case 19:
                zb2Var.getClass();
                return Double.valueOf(zb2Var.b == lo9Var ? 100.0d : 10.0d);
            case 20:
                zb2Var.getClass();
                return ba1Var.r();
            case 21:
                zb2Var.getClass();
                return ba1Var.q();
            case 22:
                zb2Var.getClass();
                return new hk1(4.5d, 7.0d, 11.0d, 21.0d);
            case 23:
                zb2Var.getClass();
                return zb2Var.g;
            case 24:
                zb2Var.getClass();
                boolean z2 = zb2Var.c;
                if (zb2Var.b == lo9Var) {
                    d5 = z2 ? 60.0d : 49.0d;
                } else if (t91.n(zb2Var)) {
                    d5 = o32.G(zb2Var.g.a(zb2Var.a.d)).d;
                } else if (z2) {
                    d5 = 30.0d;
                }
                return Double.valueOf(d5);
            case 25:
                zb2Var.getClass();
                return new hk1(1.0d, 1.0d, 3.0d, 4.5d);
            case 26:
                zb2Var.getClass();
                return new hk1(3.0d, 4.5d, 7.0d, 7.0d);
            case 27:
                zb2Var.getClass();
                return zb2Var.i;
            case 28:
                zb2Var.getClass();
                return Double.valueOf(zb2Var.c ? 30.0d : 80.0d);
            default:
                zb2Var.getClass();
                return Double.valueOf(0.0d);
        }
    }

    public /* synthetic */ p91(byte b) {
        this.X = b;
    }
}
