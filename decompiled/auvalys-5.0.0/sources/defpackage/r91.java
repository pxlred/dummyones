package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r91 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ r91(byte b) {
        this.X = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x023a, code lost:
    
        if (r1 < 1.0d) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x023c, code lost:
    
        r1 = (r1 - 0.5d) / 0.5d;
        r7 = (1.0d - r1) * r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0259, code lost:
    
        if (r1 < 1.0d) goto L127;
     */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        double dP;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        byte b = this.X;
        double d8 = 92.0d;
        ba1 ba1Var = f75.a;
        double d9 = 90.0d;
        lo9 lo9Var = lo9.X;
        switch (b) {
            case 0:
                zb2 zb2Var = (zb2) obj;
                zb2Var.getClass();
                return zb2Var.e;
            case 1:
                zb2 zb2Var2 = (zb2) obj;
                zb2Var2.getClass();
                if (t91.n(zb2Var2)) {
                    dP = x32.p(((Number) ba1Var.p().c.b(zb2Var2)).doubleValue(), 4.5d);
                } else {
                    lo9 lo9Var2 = zb2Var2.b;
                    boolean z = zb2Var2.c;
                    dP = lo9Var2 == lo9Var ? z ? 0.0d : 100.0d : z ? 90.0d : 30.0d;
                }
                return Double.valueOf(dP);
            case 2:
                ((zb2) obj).getClass();
                return ba1Var.p();
            case 3:
                ((zb2) obj).getClass();
                return new hk1(3.0d, 4.5d, 7.0d, 11.0d);
            case 4:
                zb2 zb2Var3 = (zb2) obj;
                zb2Var3.getClass();
                return zb2Var3.h;
            case 5:
                zb2 zb2Var4 = (zb2) obj;
                zb2Var4.getClass();
                double d10 = zb2Var4.d;
                if (zb2Var4.c) {
                    d8 = 17.0d;
                    if (d10 > -1.0d) {
                        if (d10 >= 0.0d) {
                            d = 21.0d;
                            if (d10 >= 0.5d) {
                                d8 = 25.0d;
                                break;
                            }
                            double d11 = (d10 - 0.0d) / 0.5d;
                            d2 = (1.0d - d11) * d8;
                            d3 = d11 * d;
                            d8 = d3 + d2;
                        }
                        double d12 = (d10 - (-1.0d)) / 1.0d;
                        d2 = (1.0d - d12) * d8;
                        d3 = d12 * d8;
                        d8 = d3 + d2;
                    }
                } else if (d10 > -1.0d) {
                    if (d10 >= 0.0d) {
                        d = 88.0d;
                        if (d10 >= 0.5d) {
                            d8 = 85.0d;
                            break;
                        }
                        double d112 = (d10 - 0.0d) / 0.5d;
                        d2 = (1.0d - d112) * d8;
                        d3 = d112 * d;
                        d8 = d3 + d2;
                    }
                    double d122 = (d10 - (-1.0d)) / 1.0d;
                    d2 = (1.0d - d122) * d8;
                    d3 = d122 * d8;
                    d8 = d3 + d2;
                }
                return Double.valueOf(d8);
            case 6:
                zb2 zb2Var5 = (zb2) obj;
                zb2Var5.getClass();
                return zb2Var5.h;
            case 7:
                zb2 zb2Var6 = (zb2) obj;
                zb2Var6.getClass();
                return Double.valueOf(zb2Var6.c ? 20.0d : 95.0d);
            case 8:
                ((zb2) obj).getClass();
                return ba1Var.m();
            case 9:
                ((zb2) obj).getClass();
                return new hk1(4.5d, 7.0d, 11.0d, 21.0d);
            case DictionaryEntry.BASE_FORM /* 10 */:
                zb2 zb2Var7 = (zb2) obj;
                zb2Var7.getClass();
                return Double.valueOf(zb2Var7.c ? 30.0d : 90.0d);
            case DictionaryEntry.READING /* 11 */:
                zb2 zb2Var8 = (zb2) obj;
                zb2Var8.getClass();
                return zb2Var8.f;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                zb2 zb2Var9 = (zb2) obj;
                zb2Var9.getClass();
                return Double.valueOf(zb2Var9.b != lo9Var ? 90.0d : 80.0d);
            case 13:
                ((zb2) obj).getClass();
                return new hk1(1.0d, 1.0d, 3.0d, 4.5d);
            case 14:
                zb2 zb2Var10 = (zb2) obj;
                zb2Var10.getClass();
                return zb2Var10.e;
            case 15:
                zb2 zb2Var11 = (zb2) obj;
                zb2Var11.getClass();
                lo9 lo9Var3 = zb2Var11.b;
                boolean z2 = zb2Var11.c;
                return Double.valueOf(lo9Var3 == lo9Var ? z2 ? 10.0d : 90.0d : z2 ? 20.0d : 100.0d);
            case 16:
                ((zb2) obj).getClass();
                return ba1Var.o();
            case 17:
                ((zb2) obj).getClass();
                return new hk1(4.5d, 7.0d, 11.0d, 21.0d);
            case 18:
                zb2 zb2Var12 = (zb2) obj;
                zb2Var12.getClass();
                return zb2Var12.h;
            case 19:
                zb2 zb2Var13 = (zb2) obj;
                zb2Var13.getClass();
                double d13 = zb2Var13.d;
                if (!zb2Var13.c) {
                    if (d13 <= -1.0d) {
                        d9 = 94.0d;
                    } else {
                        if (d13 < 0.0d) {
                            double d14 = (d13 - (-1.0d)) / 1.0d;
                            d4 = (1.0d - d14) * 94.0d;
                            d5 = d14 * 94.0d;
                        } else if (d13 < 0.5d) {
                            double d15 = (d13 - 0.0d) / 0.5d;
                            d4 = (1.0d - d15) * 94.0d;
                            d5 = d15 * 92.0d;
                        } else if (d13 < 1.0d) {
                            double d16 = (d13 - 0.5d) / 0.5d;
                            d4 = (1.0d - d16) * 92.0d;
                            d5 = d16 * 90.0d;
                        }
                        d9 = d5 + d4;
                    }
                    d = d9;
                } else if (d13 <= -1.0d) {
                    d = 12.0d;
                } else {
                    if (d13 < 0.0d) {
                        double d17 = (d13 - (-1.0d)) / 1.0d;
                        d6 = (1.0d - d17) * 12.0d;
                        d7 = d17 * 12.0d;
                    } else if (d13 < 0.5d) {
                        double d18 = (d13 - 0.0d) / 0.5d;
                        d6 = (1.0d - d18) * 12.0d;
                        d7 = d18 * 16.0d;
                    } else if (d13 < 1.0d) {
                        double d19 = (d13 - 0.5d) / 0.5d;
                        d6 = (1.0d - d19) * 16.0d;
                        d7 = d19 * 20.0d;
                    }
                    d = d7 + d6;
                }
                return Double.valueOf(d);
            case 20:
                zb2 zb2Var14 = (zb2) obj;
                zb2Var14.getClass();
                return zb2Var14.e;
            case 21:
                zb2 zb2Var15 = (zb2) obj;
                zb2Var15.getClass();
                return zb2Var15.i;
            case 22:
                zb2 zb2Var16 = (zb2) obj;
                zb2Var16.getClass();
                return Double.valueOf(zb2Var16.c ? 60.0d : 50.0d);
            case 23:
                ((zb2) obj).getClass();
                return new hk1(1.5d, 3.0d, 4.5d, 7.0d);
            case 24:
                zb2 zb2Var17 = (zb2) obj;
                zb2Var17.getClass();
                return zb2Var17.e;
            case 25:
                zb2 zb2Var18 = (zb2) obj;
                zb2Var18.getClass();
                return Double.valueOf(zb2Var18.b != lo9Var ? 80.0d : 30.0d);
            case 26:
                ((zb2) obj).getClass();
                return new hk1(1.0d, 1.0d, 3.0d, 4.5d);
            case 27:
                zb2 zb2Var19 = (zb2) obj;
                zb2Var19.getClass();
                return zb2Var19.f;
            case 28:
                zb2 zb2Var20 = (zb2) obj;
                zb2Var20.getClass();
                return Double.valueOf(zb2Var20.b == lo9Var ? 70.0d : 80.0d);
            default:
                ((zb2) obj).getClass();
                return new hk1(1.0d, 1.0d, 3.0d, 4.5d);
        }
    }
}
