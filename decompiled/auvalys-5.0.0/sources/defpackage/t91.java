package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class t91 {
    public static boolean n(zb2 zb2Var) {
        lo9 lo9Var = zb2Var.b;
        return lo9Var == lo9.j0 || lo9Var == lo9.k0;
    }

    public ib2 A() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "tertiary_fixed";
        hb2Var.c = new o91((byte) 4);
        hb2Var.d = new o91((byte) 5);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 26);
        hb2Var.h = new o91((byte) 6);
        hb2Var.i = new n91(this, (byte) 1);
        return hb2Var.a();
    }

    public ib2 B() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "tertiary_fixed_dim";
        hb2Var.c = new h11((byte) 20);
        hb2Var.d = new h11((byte) 21);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 27);
        hb2Var.h = new h11((byte) 22);
        hb2Var.i = new n91(this, (byte) 0);
        return hb2Var.a();
    }

    public ib2 a() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "background";
        hb2Var.c = new q91((byte) 9);
        hb2Var.d = new q91((byte) 20);
        hb2Var.a = true;
        return hb2Var.a();
    }

    public ib2 b() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "error";
        hb2Var.c = new q91((byte) 5);
        hb2Var.d = new q91((byte) 6);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 10);
        byte b = 7;
        hb2Var.h = new q91(b);
        hb2Var.i = new n91(this, b);
        return hb2Var.a();
    }

    public ib2 c() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "error_container";
        hb2Var.c = new q91((byte) 22);
        hb2Var.d = new q91((byte) 23);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 11);
        hb2Var.h = new q91((byte) 24);
        hb2Var.i = new n91(this, (byte) 9);
        return hb2Var.a();
    }

    public wb9 d(lo9 lo9Var, g93 g93Var, boolean z, yb2 yb2Var, double d) {
        switch (lo9Var.ordinal()) {
            default:
                k91.d();
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
        }
    }

    public g93 e(ib2 ib2Var, zb2 zb2Var) {
        return ((wb9) ib2Var.b.b(zb2Var)).a(k(ib2Var, zb2Var));
    }

    public wb9 f(lo9 lo9Var, g93 g93Var, boolean z, yb2 yb2Var, double d) {
        double d2 = g93Var.b;
        switch (lo9Var.ordinal()) {
            case 0:
                return ub9.a(d2, 0.0d);
            case 1:
                return ub9.a(d2, 2.0d);
            case 2:
                return ub9.a(d2, 6.0d);
            case 3:
                return ub9.a(d2, 10.0d);
            case 4:
                double d3 = (d2 + 15.0d) % 360.0d;
                if (d3 < 0.0d) {
                    d3 += 360.0d;
                }
                return ub9.a(d3, 8.0d);
            case 5:
            case 6:
                return ub9.a(d2, g93Var.c / 8.0d);
            case 7:
                return ub9.a(d2, 0.0d);
            case 8:
                return ub9.a(d2, 10.0d);
            default:
                k91.d();
                return null;
        }
    }

    public wb9 g(lo9 lo9Var, g93 g93Var, boolean z, yb2 yb2Var, double d) {
        double d2 = g93Var.c;
        double d3 = g93Var.b;
        switch (lo9Var.ordinal()) {
            case 0:
                return ub9.a(d3, 0.0d);
            case 1:
                return ub9.a(d3, 2.0d);
            case 2:
                return ub9.a(d3, 8.0d);
            case 3:
                return ub9.a(d3, 12.0d);
            case 4:
                double d4 = (d3 + 15.0d) % 360.0d;
                if (d4 < 0.0d) {
                    d4 += 360.0d;
                }
                return ub9.a(d4, 12.0d);
            case 5:
                return ub9.a(d3, (d2 / 8.0d) + 4.0d);
            case 6:
                return ub9.a(d3, (d2 / 8.0d) + 4.0d);
            case 7:
                return ub9.a(d3, 0.0d);
            case 8:
                return ub9.a(d3, 16.0d);
            default:
                k91.d();
                return null;
        }
    }

    public wb9 h(lo9 lo9Var, g93 g93Var, boolean z, yb2 yb2Var, double d) {
        double d2 = g93Var.b;
        switch (lo9Var.ordinal()) {
            case 0:
                return ub9.a(d2, 0.0d);
            case 1:
                return ub9.a(d2, 12.0d);
            case 2:
                return ub9.a(d2, 36.0d);
            case 3:
                return ub9.a(d2, 200.0d);
            case 4:
                double d3 = (d2 + 240.0d) % 360.0d;
                if (d3 < 0.0d) {
                    d3 += 360.0d;
                }
                return ub9.a(d3, 40.0d);
            case 5:
            case 6:
                return ub9.a(d2, g93Var.c);
            case 7:
                return ub9.a(d2, 48.0d);
            case 8:
                double d4 = (d2 - 50.0d) % 360.0d;
                if (d4 < 0.0d) {
                    d4 += 360.0d;
                }
                return ub9.a(d4, 48.0d);
            default:
                k91.d();
                return null;
        }
    }

    public wb9 i(lo9 lo9Var, g93 g93Var, boolean z, yb2 yb2Var, double d) {
        double d2 = g93Var.b;
        switch (lo9Var.ordinal()) {
            case 0:
                return ub9.a(d2, 0.0d);
            case 1:
                return ub9.a(d2, 8.0d);
            case 2:
                return ub9.a(d2, 16.0d);
            case 3:
                return ub9.a(o42.Q(g93Var, new double[]{0.0d, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d}, new double[]{18.0d, 15.0d, 10.0d, 12.0d, 15.0d, 18.0d, 15.0d, 12.0d, 12.0d}), 24.0d);
            case 4:
                return ub9.a(o42.Q(g93Var, new double[]{0.0d, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d}, new double[]{45.0d, 95.0d, 45.0d, 20.0d, 45.0d, 90.0d, 45.0d, 45.0d, 45.0d}), 24.0d);
            case 5:
            case 6:
                double d3 = g93Var.c;
                return ub9.a(d2, Math.max(d3 - 32.0d, d3 * 0.5d));
            case 7:
                return ub9.a(d2, 16.0d);
            case 8:
                double d4 = (d2 - 50.0d) % 360.0d;
                if (d4 < 0.0d) {
                    d4 += 360.0d;
                }
                return ub9.a(d4, 36.0d);
            default:
                k91.d();
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wb9 j(lo9 lo9Var, g93 g93Var, boolean z, yb2 yb2Var, double d) {
        double dAbs;
        double d2 = g93Var.b;
        boolean z2 = false;
        double d3 = 0.0d;
        switch (lo9Var.ordinal()) {
            case 0:
                return ub9.a(d2, 0.0d);
            case 1:
                return ub9.a(d2, 16.0d);
            case 2:
            case 7:
                double d4 = (d2 + 60.0d) % 360.0d;
                if (d4 < 0.0d) {
                    d4 += 360.0d;
                }
                return ub9.a(d4, 24.0d);
            case 3:
                return ub9.a(o42.Q(g93Var, new double[]{0.0d, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d}, new double[]{35.0d, 30.0d, 20.0d, 25.0d, 30.0d, 35.0d, 30.0d, 25.0d, 25.0d}), 32.0d);
            case 4:
                return ub9.a(o42.Q(g93Var, new double[]{0.0d, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d}, new double[]{120.0d, 120.0d, 20.0d, 45.0d, 20.0d, 15.0d, 20.0d, 120.0d, 120.0d}), 32.0d);
            case 5:
                yz8 yz8Var = new yz8(g93Var);
                g93 g93Var2 = yz8Var.b;
                if (g93Var2 == null) {
                    double d5 = yz8Var.a().b;
                    Object obj = ((HashMap) yz8Var.e()).get(yz8Var.a());
                    obj.getClass();
                    double dDoubleValue = ((Number) obj).doubleValue();
                    double d6 = yz8Var.f().b;
                    Object obj2 = ((HashMap) yz8Var.e()).get(yz8Var.f());
                    obj2.getClass();
                    double dDoubleValue2 = ((Number) obj2).doubleValue() - dDoubleValue;
                    if (d5 >= d6 ? d5 <= d2 || d2 <= d6 : d5 <= d2 && d2 <= d6) {
                        z2 = true;
                    }
                    double d7 = z2 ? d6 : d5;
                    if (!z2) {
                        d5 = d6;
                    }
                    g93 g93Var3 = (g93) ((ArrayList) yz8Var.b()).get((int) Math.rint(d2));
                    double d8 = 1.0d - yz8Var.d(g93Var);
                    double d9 = 1000.0d;
                    double d10 = 0.0d;
                    while (d10 <= 360.0d) {
                        double d11 = ((1.0d * d10) + d7) % 360.0d;
                        if (d11 < d3) {
                            d11 += 360.0d;
                        }
                        if (d7 < d5) {
                            if (d7 > d11 || d11 > d5) {
                                d10 += 1.0d;
                            } else {
                                double d12 = d3;
                                g93 g93Var4 = (g93) ((ArrayList) yz8Var.b()).get((int) Math.rint(d11));
                                Object obj3 = ((HashMap) yz8Var.e()).get(g93Var4);
                                obj3.getClass();
                                dAbs = Math.abs(d8 - ((((Number) obj3).doubleValue() - dDoubleValue) / dDoubleValue2));
                                if (dAbs < d9) {
                                    g93Var3 = g93Var4;
                                    d9 = dAbs;
                                }
                                d10 += 1.0d;
                                d3 = d12;
                            }
                        } else if (d7 <= d11 || d11 <= d5) {
                            double d122 = d3;
                            g93 g93Var42 = (g93) ((ArrayList) yz8Var.b()).get((int) Math.rint(d11));
                            Object obj32 = ((HashMap) yz8Var.e()).get(g93Var42);
                            obj32.getClass();
                            dAbs = Math.abs(d8 - ((((Number) obj32).doubleValue() - dDoubleValue) / dDoubleValue2));
                            if (dAbs < d9) {
                            }
                            d10 += 1.0d;
                            d3 = d122;
                        } else {
                            d10 += 1.0d;
                        }
                    }
                    yz8Var.b = g93Var3;
                    g93Var3.getClass();
                    g93Var2 = g93Var3;
                }
                g93 g93VarG = o32.G(g93Var2);
                return new wb9(g93VarG.b, g93VarG.c, g93VarG);
            case 6:
                yz8 yz8Var2 = new yz8(g93Var);
                int iRint = (int) Math.rint(d2);
                g93 g93Var5 = (g93) ((ArrayList) yz8Var2.b()).get(iRint);
                double d13 = yz8Var2.d(g93Var5);
                ArrayList arrayList = new ArrayList();
                arrayList.add(g93Var5);
                int i = 0;
                double dAbs2 = 0.0d;
                while (i < 360) {
                    int i2 = (iRint + i) % 360;
                    if (i2 < 0) {
                        i2 += 360;
                    }
                    double d14 = yz8Var2.d((g93) ((ArrayList) yz8Var2.b()).get(i2));
                    dAbs2 += Math.abs(d14 - d13);
                    i++;
                    d13 = d14;
                }
                double d15 = dAbs2 / 6.0d;
                double d16 = yz8Var2.d(g93Var5);
                int i3 = 1;
                while (true) {
                    if (arrayList.size() < 6) {
                        int i4 = (iRint + i3) % 360;
                        if (i4 < 0) {
                            i4 += 360;
                        }
                        g93 g93Var6 = (g93) ((ArrayList) yz8Var2.b()).get(i4);
                        double d17 = yz8Var2.d(g93Var6);
                        double dAbs3 = d3 + Math.abs(d17 - d16);
                        boolean z3 = dAbs3 >= ((double) arrayList.size()) * d15;
                        int i5 = 1;
                        while (z3 && arrayList.size() < 6) {
                            arrayList.add(g93Var6);
                            double d18 = dAbs3;
                            z3 = d18 >= ((double) (arrayList.size() + i5)) * d15;
                            i5++;
                            dAbs3 = d18;
                        }
                        double d19 = dAbs3;
                        i3++;
                        if (i3 > 360) {
                            while (arrayList.size() < 6) {
                                arrayList.add(g93Var6);
                            }
                        } else {
                            d3 = d19;
                            d16 = d17;
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(g93Var);
                int iFloor = (int) Math.floor(1.0d);
                int i6 = iFloor + 1;
                for (int i7 = 1; i7 < i6; i7++) {
                    int size = 0 - i7;
                    while (size < 0) {
                        size += arrayList.size();
                    }
                    if (size >= arrayList.size()) {
                        size %= arrayList.size();
                    }
                    arrayList2.add(0, arrayList.get(size));
                }
                int i8 = 3 - iFloor;
                for (int i9 = 1; i9 < i8; i9++) {
                    int size2 = i9;
                    while (size2 < 0) {
                        size2 += arrayList.size();
                    }
                    if (size2 >= arrayList.size()) {
                        size2 %= arrayList.size();
                    }
                    arrayList2.add(arrayList.get(size2));
                }
                g93 g93VarG2 = o32.G((g93) arrayList2.get(2));
                return new wb9(g93VarG2.b, g93VarG2.c, g93VarG2);
            case 8:
                return ub9.a(d2, 36.0d);
            default:
                k91.d();
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double k(ib2 ib2Var, zb2 zb2Var) {
        ib2 ib2Var2;
        double d;
        double d2;
        double dZ;
        double d3;
        zb2Var.getClass();
        boolean z = zb2Var.c;
        h13 h13Var = ib2Var.h;
        h13 h13Var2 = ib2Var.f;
        double d4 = zb2Var.d;
        boolean z2 = d4 < 0.0d;
        h13 h13Var3 = ib2Var.i;
        Double dValueOf = null;
        zb9 zb9Var = h13Var3 == null ? null : (zb9) h13Var3.b(zb2Var);
        if (zb9Var == null) {
            boolean z3 = z2;
            double dDoubleValue = ((Number) ib2Var.c.b(zb2Var)).doubleValue();
            if (h13Var2 == null || h13Var == null) {
                return dDoubleValue;
            }
            ib2 ib2Var3 = (ib2) h13Var2.b(zb2Var);
            double dA = ib2Var3 != null ? ib2Var3.a(zb2Var) : 0.0d;
            hk1 hk1Var = (hk1) h13Var.b(zb2Var);
            double dA2 = hk1Var != null ? hk1Var.a(d4) : 0.0d;
            if (eh9.u0(dA, dDoubleValue) < dA2) {
                dDoubleValue = x32.p(dA, dA2);
            }
            if (z3) {
                dDoubleValue = x32.p(dA, dA2);
            }
            if (ib2Var.d && 50.0d <= dDoubleValue && dDoubleValue < 60.0d) {
                dDoubleValue = eh9.u0(49.0d, dA) >= dA2 ? 49.0d : 60.0d;
            }
            h13 h13Var4 = ib2Var.g;
            if (h13Var4 != null && (ib2Var2 = (ib2) h13Var4.b(zb2Var)) != null) {
                dValueOf = Double.valueOf(ib2Var2.a(zb2Var));
            }
            if (dValueOf != null) {
                ib2 ib2Var4 = (ib2) h13Var2.b(zb2Var);
                double dA3 = ib2Var4 != null ? ib2Var4.a(zb2Var) : 0.0d;
                double dMax = Math.max(dA3, dValueOf.doubleValue());
                double dMin = Math.min(dA3, dValueOf.doubleValue());
                if (eh9.u0(dMax, dDoubleValue) < dA2 || eh9.u0(dMin, dDoubleValue) < dA2) {
                    double dP0 = eh9.p0(dMax, dA2);
                    double dE0 = eh9.e0(dMin, dA2);
                    ArrayList arrayList = new ArrayList();
                    if (dP0 != -1.0d) {
                        arrayList.add(Double.valueOf(dP0));
                    }
                    if (dE0 != -1.0d) {
                        arrayList.add(Double.valueOf(dE0));
                    }
                    if (Math.rint(dA3) < 60.0d || Math.rint(dValueOf.doubleValue()) < 60.0d) {
                        if (dP0 == -1.0d) {
                            return 100.0d;
                        }
                        return dP0;
                    }
                    if (arrayList.size() == 1) {
                        return ((Number) i81.J0(arrayList)).doubleValue();
                    }
                    if (dE0 == -1.0d) {
                        return 0.0d;
                    }
                    return dE0;
                }
            }
            return dDoubleValue;
        }
        ib2 ib2Var5 = zb9Var.a;
        ib2 ib2Var6 = zb9Var.b;
        double d5 = zb9Var.c;
        bc9 bc9Var = zb9Var.d;
        boolean z4 = zb9Var.e;
        boolean z5 = bc9Var == bc9.i0 || (bc9Var == bc9.Y && !z) || (bc9Var == bc9.X && !z);
        ib2 ib2Var7 = z5 ? ib2Var5 : ib2Var6;
        if (z5) {
            ib2Var5 = ib2Var6;
        }
        String str = ib2Var.a;
        String str2 = ib2Var7.a;
        h13 h13Var5 = ib2Var7.h;
        boolean zO0 = tt3.o0(str, str2);
        double d6 = z ? 1 : -1;
        double dDoubleValue2 = ((Number) ib2Var7.c.b(zb2Var)).doubleValue();
        h13 h13Var6 = ib2Var5.c;
        h13 h13Var7 = ib2Var5.h;
        double dDoubleValue3 = ((Number) h13Var6.b(zb2Var)).doubleValue();
        if (h13Var2 == null || h13Var5 == null || h13Var7 == null) {
            d = d6;
            d2 = dDoubleValue2;
            dZ = d2;
        } else {
            ib2 ib2Var8 = (ib2) h13Var2.b(zb2Var);
            hk1 hk1Var2 = (hk1) h13Var5.b(zb2Var);
            hk1 hk1Var3 = (hk1) h13Var7.b(zb2Var);
            if (ib2Var8 != null && hk1Var2 != null && hk1Var3 != null) {
                d = d6;
                double dA4 = hk1Var2.a(d4);
                double dA5 = hk1Var3.a(d4);
                double dA6 = ib2Var8.a(zb2Var);
                double dJ0 = rw.j0(dA6);
                boolean z6 = z2;
                double dJ02 = rw.j0(dDoubleValue2);
                double dMax2 = Math.max(dJ0, dJ02);
                if (dMax2 != dJ02) {
                    dJ0 = dJ02;
                }
                double dP = (dMax2 + 5.0d) / (dJ0 + 5.0d) < dA4 ? x32.p(dA6, dA4) : dDoubleValue2;
                double dJ03 = rw.j0(dA6);
                d2 = dP;
                double dJ04 = rw.j0(dDoubleValue3);
                double dMax3 = Math.max(dJ03, dJ04);
                if (dMax3 != dJ04) {
                    dJ03 = dJ04;
                }
                if ((dMax3 + 5.0d) / (dJ03 + 5.0d) < dA5) {
                    dDoubleValue3 = x32.p(dA6, dA5);
                }
                if (z6) {
                    dZ = x32.p(dA6, dA4);
                    dDoubleValue3 = x32.p(dA6, dA5);
                }
            }
            dZ = d2;
        }
        if ((dDoubleValue3 - dZ) * d < d5) {
            double d7 = d5 * d;
            dDoubleValue3 = v62.z(dZ + d7, 0.0d, 100.0d);
            if ((dDoubleValue3 - dZ) * d < d5) {
                dZ = v62.z(dDoubleValue3 - d7, 0.0d, 100.0d);
            }
        }
        double dMin2 = dDoubleValue3;
        if (50.0d > dZ || dZ >= 60.0d) {
            if (50.0d <= dMin2 && dMin2 < 60.0d) {
                if (!z4) {
                    dMin2 = d > 0.0d ? 60.0d : 49.0d;
                } else if (d > 0.0d) {
                    dMin2 = Math.max(dMin2, (d5 * d) + 60.0d);
                    d3 = 60.0d;
                } else {
                    dMin2 = Math.min(dMin2, (d5 * d) + 49.0d);
                    d3 = 49.0d;
                }
            }
            d3 = dZ;
        } else if (d > 0.0d) {
            dMin2 = Math.max(dMin2, (d5 * d) + 60.0d);
            d3 = 60.0d;
        } else {
            dMin2 = Math.min(dMin2, (d5 * d) + 49.0d);
            d3 = 49.0d;
        }
        return zO0 ? d3 : dMin2;
    }

    public final ib2 l(zb2 zb2Var) {
        zb2Var.getClass();
        return zb2Var.c ? w() : x();
    }

    public ib2 m() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "inverse_surface";
        hb2Var.c = new s91((byte) 10);
        hb2Var.d = new s91((byte) 20);
        hb2Var.a = true;
        return hb2Var.a();
    }

    public ib2 o() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "primary";
        hb2Var.c = new o91((byte) 8);
        hb2Var.d = new o91((byte) 9);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 16);
        hb2Var.h = new o91((byte) 10);
        hb2Var.i = new n91(this, (byte) 2);
        return hb2Var.a();
    }

    public ib2 p() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "primary_container";
        hb2Var.c = new h11((byte) 27);
        hb2Var.d = new o91(this);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 17);
        hb2Var.h = new o91((byte) 17);
        hb2Var.i = new n91(this, (byte) 4);
        return hb2Var.a();
    }

    public ib2 q() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "primary_fixed";
        hb2Var.c = new o91((byte) 15);
        hb2Var.d = new o91((byte) 16);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 18);
        hb2Var.h = new o91((byte) 18);
        hb2Var.i = new n91(this, (byte) 3);
        return hb2Var.a();
    }

    public ib2 r() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "primary_fixed_dim";
        hb2Var.c = new r91((byte) 24);
        hb2Var.d = new r91((byte) 25);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 19);
        hb2Var.h = new r91((byte) 26);
        hb2Var.i = new n91(this, (byte) 11);
        return hb2Var.a();
    }

    public ib2 s() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "secondary";
        hb2Var.c = new p91((byte) 7);
        hb2Var.d = new p91((byte) 18);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 20);
        hb2Var.h = new p91((byte) 26);
        hb2Var.i = new n91(this, (byte) 6);
        return hb2Var.a();
    }

    public ib2 t() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "secondary_container";
        hb2Var.c = new s91((byte) 16);
        hb2Var.d = new s91(this);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 21);
        hb2Var.h = new s91((byte) 18);
        hb2Var.i = new n91(this, (byte) 13);
        return hb2Var.a();
    }

    public ib2 u() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "secondary_fixed";
        hb2Var.c = new r91((byte) 11);
        hb2Var.d = new r91((byte) 12);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 22);
        hb2Var.h = new r91((byte) 13);
        hb2Var.i = new n91(this, (byte) 10);
        return hb2Var.a();
    }

    public ib2 v() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "secondary_fixed_dim";
        hb2Var.c = new r91((byte) 27);
        hb2Var.d = new r91((byte) 28);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 23);
        hb2Var.h = new r91((byte) 29);
        hb2Var.i = new n91(this, (byte) 12);
        return hb2Var.a();
    }

    public ib2 w() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "surface_bright";
        hb2Var.c = new p91((byte) 2);
        hb2Var.d = new p91((byte) 3);
        hb2Var.a = true;
        return hb2Var.a();
    }

    public ib2 x() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "surface_dim";
        hb2Var.c = new q91((byte) 3);
        hb2Var.d = new q91((byte) 4);
        hb2Var.a = true;
        return hb2Var.a();
    }

    public ib2 y() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "tertiary";
        hb2Var.c = new q91((byte) 18);
        hb2Var.d = new q91((byte) 19);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 24);
        hb2Var.h = new q91((byte) 21);
        hb2Var.i = new n91(this, (byte) 8);
        return hb2Var.a();
    }

    public ib2 z() {
        hb2 hb2Var = new hb2();
        hb2Var.b = "tertiary_container";
        hb2Var.c = new p91((byte) 23);
        hb2Var.d = new p91(this);
        hb2Var.a = true;
        hb2Var.f = new l0(1, this, t91.class, "highestSurface", "highestSurface(Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/dynamiccolor/DynamicColor;", 0, (byte) 25);
        hb2Var.h = new p91((byte) 25);
        hb2Var.i = new n91(this, (byte) 5);
        return hb2Var.a();
    }
}
