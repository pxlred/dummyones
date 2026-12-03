package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s91 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ s91(t91 t91Var) {
        this.X = (byte) 17;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x014e, code lost:
    
        r21 = r19;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0167  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        double d;
        double d2;
        double d3;
        double d4;
        byte b = this.X;
        double dP = 10.0d;
        double d5 = 80.0d;
        lo9 lo9Var = lo9.X;
        double d6 = 30.0d;
        yb2 yb2Var = yb2.Z;
        ba1 ba1Var = f75.a;
        switch (b) {
            case 0:
                zb2 zb2Var = (zb2) obj;
                zb2Var.getClass();
                return Double.valueOf(zb2Var.c ? 80.0d : 40.0d);
            case 1:
                zb2 zb2Var2 = (zb2) obj;
                zb2Var2.getClass();
                return zb2Var2.f;
            case 2:
                zb2 zb2Var3 = (zb2) obj;
                zb2Var3.getClass();
                boolean z = zb2Var3.c;
                if (zb2Var3.b == lo9Var) {
                    if (z) {
                        dP = 90.0d;
                    }
                } else if (t91.n(zb2Var3)) {
                    dP = x32.p(((Number) ba1Var.t().c.b(zb2Var3)).doubleValue(), 4.5d);
                } else if (!z) {
                    dP = 30.0d;
                }
                return Double.valueOf(dP);
            case 3:
                ((zb2) obj).getClass();
                return ba1Var.t();
            case 4:
                ((zb2) obj).getClass();
                return new hk1(3.0d, 4.5d, 7.0d, 11.0d);
            case 5:
                zb2 zb2Var4 = (zb2) obj;
                zb2Var4.getClass();
                return zb2Var4.e;
            case 6:
                zb2 zb2Var5 = (zb2) obj;
                zb2Var5.getClass();
                return Double.valueOf(zb2Var5.c ? 40.0d : 80.0d);
            case 7:
                ((zb2) obj).getClass();
                return ba1Var.m();
            case 8:
                ((zb2) obj).getClass();
                return new hk1(3.0d, 4.5d, 7.0d, 7.0d);
            case 9:
                zb2 zb2Var6 = (zb2) obj;
                zb2Var6.getClass();
                return zb2Var6.f;
            case DictionaryEntry.BASE_FORM /* 10 */:
                zb2 zb2Var7 = (zb2) obj;
                zb2Var7.getClass();
                return zb2Var7.h;
            case DictionaryEntry.READING /* 11 */:
                zb2 zb2Var8 = (zb2) obj;
                zb2Var8.getClass();
                lo9 lo9Var2 = zb2Var8.b;
                boolean z2 = zb2Var8.c;
                if (lo9Var2 == lo9Var) {
                    if (!z2) {
                        dP = 100.0d;
                    }
                } else if (z2) {
                    dP = 20.0d;
                }
                return Double.valueOf(dP);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((zb2) obj).getClass();
                return ba1Var.s();
            case 13:
                ((zb2) obj).getClass();
                return new hk1(4.5d, 7.0d, 11.0d, 21.0d);
            case 14:
                zb2 zb2Var9 = (zb2) obj;
                zb2Var9.getClass();
                return zb2Var9.h;
            case 15:
                zb2 zb2Var10 = (zb2) obj;
                zb2Var10.getClass();
                double d7 = zb2Var10.d;
                if (!zb2Var10.c) {
                    if (d7 <= -1.0d) {
                        d5 = 90.0d;
                    } else {
                        if (d7 < 0.0d) {
                            double d8 = (d7 - (-1.0d)) / 1.0d;
                            d = (1.0d - d8) * 90.0d;
                            d2 = d8 * 90.0d;
                        } else if (d7 < 0.5d) {
                            double d9 = (d7 - 0.0d) / 0.5d;
                            d = (1.0d - d9) * 90.0d;
                            d2 = d9 * 84.0d;
                        } else if (d7 < 1.0d) {
                            double d10 = (d7 - 0.5d) / 0.5d;
                            d = (1.0d - d10) * 84.0d;
                            d2 = d10 * 80.0d;
                        }
                        d5 = d2 + d;
                    }
                    d6 = d5;
                } else if (d7 <= -1.0d) {
                    d6 = 22.0d;
                } else {
                    if (d7 < 0.0d) {
                        double d11 = (d7 - (-1.0d)) / 1.0d;
                        d3 = (1.0d - d11) * 22.0d;
                        d4 = d11 * 22.0d;
                    } else if (d7 < 0.5d) {
                        double d12 = (d7 - 0.0d) / 0.5d;
                        d3 = (1.0d - d12) * 22.0d;
                        d4 = d12 * 26.0d;
                    } else if (d7 < 1.0d) {
                        double d13 = (d7 - 0.5d) / 0.5d;
                        d3 = (1.0d - d13) * 26.0d;
                        d4 = d13 * 30.0d;
                    }
                    d6 = d4 + d3;
                }
                return Double.valueOf(d6);
            case 16:
                zb2 zb2Var11 = (zb2) obj;
                zb2Var11.getClass();
                return zb2Var11.f;
            case 17:
                zb2 zb2Var12 = (zb2) obj;
                zb2Var12.getClass();
                boolean z3 = zb2Var12.c;
                double d14 = z3 ? 30.0d : 90.0d;
                if (zb2Var12.b == lo9Var) {
                    if (!z3) {
                        d6 = 85.0d;
                    }
                } else if (t91.n(zb2Var12)) {
                    wb9 wb9Var = zb2Var12.f;
                    double d15 = wb9Var.a;
                    double d16 = wb9Var.b;
                    g93 g93Var = new g93(rr5.o0(d15, d16, d14));
                    double dMax = g93Var.c;
                    if (dMax < d16) {
                        d6 = d14;
                        while (true) {
                            double d17 = g93Var.c;
                            if (d17 < d16) {
                                double d18 = d6 + (!z3 ? -1.0d : 1.0d);
                                g93 g93Var2 = new g93(rr5.o0(d15, d16, d18));
                                double d19 = g93Var2.c;
                                if (dMax > d19) {
                                    break;
                                } else {
                                    double d20 = d19 - d16;
                                    if (Math.abs(d20) < 0.4d) {
                                        break;
                                    } else {
                                        if (Math.abs(d20) < Math.abs(d17 - d16)) {
                                            g93Var = g93Var2;
                                        }
                                        dMax = Math.max(dMax, d19);
                                        d6 = d18;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    d6 = d14;
                }
                return Double.valueOf(d6);
            case 18:
                ((zb2) obj).getClass();
                return new hk1(1.0d, 1.0d, 3.0d, 4.5d);
            case 19:
                zb2 zb2Var13 = (zb2) obj;
                zb2Var13.getClass();
                return zb2Var13.h;
            case 20:
                zb2 zb2Var14 = (zb2) obj;
                zb2Var14.getClass();
                return Double.valueOf(zb2Var14.c ? 90.0d : 20.0d);
            case 21:
                zb2 zb2Var15 = (zb2) obj;
                zb2Var15.getClass();
                return zb2Var15.k;
            case 22:
                zb2 zb2Var16 = (zb2) obj;
                zb2Var16.getClass();
                if (zb2Var16.j != yb2Var || zb2Var16.d <= 0.0d) {
                    return null;
                }
                return zh0.n(1.5d);
            case 23:
                zb2 zb2Var17 = (zb2) obj;
                zb2Var17.getClass();
                return zb2Var17.g;
            case 24:
                zb2 zb2Var18 = (zb2) obj;
                zb2Var18.getClass();
                return zb2Var18.j == yb2Var ? ba1Var.y() : ba1Var.J();
            case 25:
                zb2 zb2Var19 = (zb2) obj;
                zb2Var19.getClass();
                return zb2Var19.j == yb2Var ? zh0.n(6.0d) : zh0.n(7.0d);
            case 26:
                zb2 zb2Var20 = (zb2) obj;
                zb2Var20.getClass();
                return zb2Var20.e;
            case 27:
                ((zb2) obj).getClass();
                return ba1Var.p();
            case 28:
                zb2 zb2Var21 = (zb2) obj;
                zb2Var21.getClass();
                return zb2Var21.j == yb2Var ? zh0.n(6.0d) : zh0.n(7.0d);
            default:
                zb2 zb2Var22 = (zb2) obj;
                zb2Var22.getClass();
                return zb2Var22.e;
        }
    }

    public /* synthetic */ s91(byte b) {
        this.X = b;
    }
}
