package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n59 implements b85 {
    public final boolean a;
    public final tm8 b;
    public final d59 c;
    public final d59 d;
    public final d59 e;
    public final x46 f;
    public final float g;

    public n59(boolean z, tm8 tm8Var, d59 d59Var, d59 d59Var2, d59 d59Var3, x46 x46Var, float f) {
        this.a = z;
        this.b = tm8Var;
        this.c = d59Var;
        this.d = d59Var2;
        this.e = d59Var3;
        this.f = x46Var;
        this.g = f;
    }

    public static int h(List list, int i, v13 v13Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (tt3.o0(s22.K((x75) obj7), "TextField")) {
                int iIntValue = ((Number) v13Var.l(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (tt3.o0(s22.K((x75) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                x75 x75Var = (x75) obj2;
                int iIntValue2 = x75Var != null ? ((Number) v13Var.l(x75Var, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (tt3.o0(s22.K((x75) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                x75 x75Var2 = (x75) obj3;
                int iIntValue3 = x75Var2 != null ? ((Number) v13Var.l(x75Var2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (tt3.o0(s22.K((x75) obj4), "Prefix")) {
                        break;
                    }
                    i5++;
                }
                x75 x75Var3 = (x75) obj4;
                int iIntValue4 = x75Var3 != null ? ((Number) v13Var.l(x75Var3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (tt3.o0(s22.K((x75) obj5), "Suffix")) {
                        break;
                    }
                    i6++;
                }
                x75 x75Var4 = (x75) obj5;
                int iIntValue5 = x75Var4 != null ? ((Number) v13Var.l(x75Var4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (tt3.o0(s22.K((x75) obj6), "Leading")) {
                        break;
                    }
                    i7++;
                }
                x75 x75Var5 = (x75) obj6;
                int iIntValue6 = x75Var5 != null ? ((Number) v13Var.l(x75Var5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        break;
                    }
                    Object obj8 = list.get(i8);
                    if (tt3.o0(s22.K((x75) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                    i8++;
                }
                x75 x75Var6 = (x75) obj;
                int i9 = iIntValue4 + iIntValue5;
                return ri1.g(Math.max(iIntValue + i9, Math.max((x75Var6 != null ? ((Number) v13Var.l(x75Var6, Integer.valueOf(i))).intValue() : 0) + i9, iIntValue2)) + iIntValue6 + iIntValue3, ri1.b(0, 0, 0, 0, 15));
            }
        }
        sk4.b("Collection contains no element matching the predicate.");
        ju1.j();
        return 0;
    }

    public static final int i(n59 n59Var, int i, int i2, ud6 ud6Var) {
        return n59Var.a ? Math.round(((i - ud6Var.Y) / 2.0f) * 1.0f) : i2;
    }

    @Override // defpackage.b85
    public final int a(kt3 kt3Var, List list, int i) {
        return h(list, i, new mh8((byte) 8));
    }

    @Override // defpackage.b85
    public final c85 b(final e85 e85Var, List list, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        ud6 ud6Var;
        int i;
        ud6 ud6VarS;
        Object obj4;
        ud6 ud6Var2;
        Object obj5;
        int i2;
        Object obj6;
        Object obj7;
        ud6 ud6Var3;
        int i3;
        ad7 ad7Var;
        int i4;
        int i5;
        ud6 ud6Var4;
        int i6;
        ad7 ad7Var2;
        int i7;
        ud6 ud6Var5;
        float f;
        ad7 ad7Var3;
        ud6 ud6Var6;
        int i8;
        int i9;
        float fA = this.c.a();
        x46 x46Var = this.f;
        final int iM0 = e85Var.M0(x46Var.d());
        int iM02 = e85Var.M0(x46Var.a());
        long jA = qi1.a(0, 0, 0, 0, 10, j);
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i10);
            if (tt3.o0(rr5.P((x75) obj), "Leading")) {
                break;
            }
            i10++;
        }
        x75 x75Var = (x75) obj;
        ud6 ud6VarS2 = x75Var != null ? x75Var.S(jA) : null;
        int i11 = ud6VarS2 != null ? ud6VarS2.X : 0;
        int iMax = Math.max(0, ud6VarS2 != null ? ud6VarS2.Y : 0);
        int size2 = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i12);
            if (tt3.o0(rr5.P((x75) obj2), "Trailing")) {
                break;
            }
            i12++;
        }
        x75 x75Var2 = (x75) obj2;
        ud6 ud6VarS3 = x75Var2 != null ? x75Var2.S(ri1.j(-i11, 0, 2, jA)) : null;
        int i13 = i11 + (ud6VarS3 != null ? ud6VarS3.X : 0);
        int iMax2 = Math.max(iMax, ud6VarS3 != null ? ud6VarS3.Y : 0);
        int size3 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i14);
            if (tt3.o0(rr5.P((x75) obj3), "Prefix")) {
                break;
            }
            i14++;
        }
        x75 x75Var3 = (x75) obj3;
        if (x75Var3 != null) {
            ud6Var = ud6VarS2;
            i = i13;
            ud6VarS = x75Var3.S(ri1.j(-i13, 0, 2, jA));
        } else {
            ud6Var = ud6VarS2;
            i = i13;
            ud6VarS = null;
        }
        int i15 = i + (ud6VarS != null ? ud6VarS.X : 0);
        int iMax3 = Math.max(iMax2, ud6VarS != null ? ud6VarS.Y : 0);
        int size4 = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i16);
            if (tt3.o0(rr5.P((x75) obj4), "Suffix")) {
                break;
            }
            i16++;
        }
        x75 x75Var4 = (x75) obj4;
        ud6 ud6VarS4 = x75Var4 != null ? x75Var4.S(ri1.j(-i15, 0, 2, jA)) : null;
        int i17 = i15 + (ud6VarS4 != null ? ud6VarS4.X : 0);
        int iMax4 = Math.max(iMax3, ud6VarS4 != null ? ud6VarS4.Y : 0);
        int size5 = list.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size5) {
                ud6Var2 = ud6VarS4;
                obj5 = null;
                break;
            }
            obj5 = list.get(i18);
            ud6Var2 = ud6VarS4;
            if (tt3.o0(rr5.P((x75) obj5), "Label")) {
                break;
            }
            i18++;
            ud6VarS4 = ud6Var2;
        }
        x75 x75Var5 = (x75) obj5;
        ad7 ad7Var4 = new ad7();
        int i19 = -i17;
        ad7Var4.X = x75Var5 != null ? x75Var5.S(ri1.i(jA, i19, -iM02)) : null;
        int size6 = list.size();
        int i20 = 0;
        while (true) {
            if (i20 >= size6) {
                i2 = iM02;
                obj6 = null;
                break;
            }
            obj6 = list.get(i20);
            i2 = iM02;
            if (tt3.o0(rr5.P((x75) obj6), "Supporting")) {
                break;
            }
            i20++;
            iM02 = i2;
        }
        x75 x75Var6 = (x75) obj6;
        int iS0 = x75Var6 != null ? x75Var6.s0(qi1.j(j)) : 0;
        ud6 ud6Var7 = (ud6) ad7Var4.X;
        int i21 = (ud6Var7 != null ? ud6Var7.Y : 0) + iM0;
        final ud6 ud6Var8 = ud6Var;
        ud6 ud6Var9 = ud6Var2;
        float f2 = fA;
        ud6 ud6Var10 = ud6Var9;
        long j2 = jA;
        x75 x75Var7 = x75Var6;
        long jI = ri1.i(qi1.a(0, 0, 0, 0, 11, j), i19, ((-i21) - i2) - iS0);
        int size7 = list.size();
        int i22 = 0;
        while (i22 < size7) {
            x75 x75Var8 = (x75) list.get(i22);
            if (tt3.o0(rr5.P(x75Var8), "TextField")) {
                ud6 ud6VarS5 = x75Var8.S(jI);
                long jA2 = qi1.a(0, 0, 0, 0, 14, jI);
                int size8 = list.size();
                int i23 = 0;
                while (true) {
                    if (i23 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i23);
                    if (tt3.o0(rr5.P((x75) obj7), "Hint")) {
                        break;
                    }
                    i23++;
                }
                x75 x75Var9 = (x75) obj7;
                ud6 ud6VarS6 = x75Var9 != null ? x75Var9.S(jA2) : null;
                int iMax5 = Math.max(iMax4, Math.max(ud6VarS5.Y, ud6VarS6 != null ? ud6VarS6.Y : 0) + i21 + i2);
                int i24 = ud6Var8 != null ? ud6Var8.X : 0;
                int i25 = ud6VarS3 != null ? ud6VarS3.X : 0;
                int i26 = ud6VarS != null ? ud6VarS.X : 0;
                int i27 = ud6Var10 != null ? ud6Var10.X : 0;
                int i28 = ud6VarS5.X;
                ud6 ud6Var11 = (ud6) ad7Var4.X;
                int i29 = i26 + i27;
                final int iG = ri1.g(Math.max(i28 + i29, Math.max((ud6VarS6 != null ? ud6VarS6.X : 0) + i29, ud6Var11 != null ? ud6Var11.X : 0)) + i24 + i25, j);
                ud6 ud6VarS7 = x75Var7 != null ? x75Var7.S(qi1.a(0, iG, 0, 0, 9, ri1.j(0, -iMax5, 1, j2))) : null;
                int i30 = ud6VarS7 != null ? ud6VarS7.Y : 0;
                int i31 = ud6VarS5.Y;
                ud6 ud6Var12 = (ud6) ad7Var4.X;
                if (ud6Var12 != null) {
                    int i32 = ud6Var12.Y;
                    ud6Var3 = ud6VarS5;
                    i3 = i32;
                } else {
                    ud6Var3 = ud6VarS5;
                    i3 = 0;
                }
                if (ud6Var8 != null) {
                    ad7Var = ad7Var4;
                    i4 = i31;
                    i5 = ud6Var8.Y;
                } else {
                    ad7Var = ad7Var4;
                    i4 = i31;
                    i5 = 0;
                }
                int i33 = ud6VarS3 != null ? ud6VarS3.Y : 0;
                int i34 = ud6VarS != null ? ud6VarS.Y : 0;
                final ud6 ud6Var13 = ud6VarS;
                if (ud6Var10 != null) {
                    ud6 ud6Var14 = ud6Var3;
                    i6 = ud6Var10.Y;
                    ud6Var4 = ud6Var14;
                } else {
                    ud6Var4 = ud6Var3;
                    i6 = 0;
                }
                ud6 ud6Var15 = ud6Var4;
                if (ud6VarS6 != null) {
                    ad7 ad7Var5 = ad7Var;
                    i7 = ud6VarS6.Y;
                    ad7Var2 = ad7Var5;
                } else {
                    ad7Var2 = ad7Var;
                    i7 = 0;
                }
                if (ud6VarS7 != null) {
                    ad7Var3 = ad7Var2;
                    float f3 = f2;
                    ud6Var5 = ud6Var10;
                    f = f3;
                    ud6Var6 = ud6VarS6;
                    i8 = i33;
                    i9 = ud6VarS7.Y;
                } else {
                    float f4 = f2;
                    ud6Var5 = ud6Var10;
                    f = f4;
                    ad7Var3 = ad7Var2;
                    ud6Var6 = ud6VarS6;
                    i8 = i33;
                    i9 = 0;
                }
                final ud6 ud6Var16 = ud6VarS7;
                final int iF = f(e85Var, i4, i3, i5, i8, i34, i6, i7, i9, j, f);
                final int i35 = iF - i30;
                int size9 = list.size();
                int i36 = 0;
                while (i36 < size9) {
                    x75 x75Var10 = (x75) list.get(i36);
                    if (tt3.o0(rr5.P(x75Var10), "Container")) {
                        final ud6 ud6VarS8 = x75Var10.S(ri1.a(iG != Integer.MAX_VALUE ? iG : 0, iG, i35 != Integer.MAX_VALUE ? i35 : 0, i35));
                        final ud6 ud6Var17 = ud6VarS3;
                        final ud6 ud6Var18 = ud6Var6;
                        final ud6 ud6Var19 = ud6Var15;
                        final ad7 ad7Var6 = ad7Var3;
                        final float f5 = f;
                        final ud6 ud6Var20 = ud6Var5;
                        return e85Var.c0(iG, iF, he2.X, new h13() { // from class: m59
                            /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
                            /* JADX WARN: Removed duplicated region for block: B:25:0x00aa  */
                            /* JADX WARN: Removed duplicated region for block: B:26:0x00ad  */
                            /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
                            /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
                            /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
                            /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
                            /* JADX WARN: Removed duplicated region for block: B:37:0x00d4  */
                            /* JADX WARN: Removed duplicated region for block: B:38:0x00d7  */
                            /* JADX WARN: Removed duplicated region for block: B:41:0x00ea  */
                            /* JADX WARN: Removed duplicated region for block: B:45:0x0100  */
                            /* JADX WARN: Removed duplicated region for block: B:47:0x0106  */
                            /* JADX WARN: Removed duplicated region for block: B:48:0x0109  */
                            /* JADX WARN: Removed duplicated region for block: B:50:0x010c  */
                            /* JADX WARN: Removed duplicated region for block: B:51:0x010f  */
                            /* JADX WARN: Removed duplicated region for block: B:54:0x0117  */
                            /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
                            /* JADX WARN: Removed duplicated region for block: B:61:0x013f  */
                            /* JADX WARN: Removed duplicated region for block: B:63:0x0155  */
                            @Override // defpackage.h13
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object b(Object obj8) {
                                ud6 ud6Var21;
                                int i37;
                                int i38;
                                int iM03;
                                int i39;
                                int i40;
                                ud6 ud6Var22;
                                int i41;
                                n59 n59Var = this;
                                d59 d59Var = n59Var.e;
                                d59 d59Var2 = n59Var.d;
                                td6 td6Var = (td6) obj8;
                                ad7 ad7Var7 = ad7Var6;
                                Object obj9 = ad7Var7.X;
                                int i42 = iG;
                                int i43 = iF;
                                ud6 ud6Var23 = ud6Var19;
                                ud6 ud6Var24 = ud6Var18;
                                ud6 ud6Var25 = ud6Var8;
                                ud6 ud6Var26 = ud6Var17;
                                ud6 ud6Var27 = ud6Var13;
                                ud6 ud6Var28 = ud6Var20;
                                ud6 ud6Var29 = ud6VarS8;
                                ud6 ud6Var30 = ud6Var16;
                                if (obj9 != null) {
                                    boolean z = n59Var.a;
                                    int i44 = iM0;
                                    if (z) {
                                        i38 = i43;
                                        iM03 = Math.round(((i35 - ((ud6) obj9).Y) / 2.0f) * 1.0f);
                                    } else {
                                        i38 = i43;
                                        iM03 = td6Var.M0(n59Var.g) + i44;
                                    }
                                    ud6 ud6Var31 = (ud6) ad7Var7.X;
                                    int i45 = ud6Var31.Y + i44;
                                    y64 layoutDirection = e85Var.getLayoutDirection();
                                    tm8 tm8Var = n59Var.b;
                                    td6Var.x(ud6Var29, 0, 0, 0.0f);
                                    int i46 = i38 - (ud6Var30 != null ? ud6Var30.Y : 0);
                                    if (ud6Var25 != null) {
                                        i39 = i45;
                                        td6.C(td6Var, ud6Var25, 0, Math.round(((i46 - ud6Var25.Y) / 2.0f) * 1.0f));
                                    } else {
                                        i39 = i45;
                                    }
                                    float f6 = f5;
                                    int iC = x32.C(f6, iM03, i44);
                                    if (layoutDirection == y64.X) {
                                        i40 = ud6Var25 != null ? ud6Var25.X : 0;
                                        int i47 = i40;
                                        td6Var.x(ud6Var31, x32.C(f6, nl8.m(tm8Var).a(ud6Var31.X, (i42 - (ud6Var25 == null ? ud6Var25.X : 0)) - (ud6Var26 == null ? ud6Var26.X : 0), layoutDirection) + i47, nl8.n(tm8Var).a(ud6Var31.X, (i42 - (ud6Var25 == null ? ud6Var25.X : 0)) - (ud6Var26 == null ? ud6Var26.X : 0), layoutDirection) + i47), iC, 0.0f);
                                        if (ud6Var27 == null) {
                                            ud6Var22 = ud6Var27;
                                            i41 = i39;
                                            td6.D(td6Var, ud6Var22, ud6Var25 != null ? ud6Var25.X : 0, i41, new b36(d59Var, (byte) 7), 4);
                                        } else {
                                            ud6Var22 = ud6Var27;
                                            i41 = i39;
                                        }
                                        int i48 = (ud6Var25 == null ? ud6Var25.X : 0) + (ud6Var22 == null ? ud6Var22.X : 0);
                                        td6.C(td6Var, ud6Var23, i48, i41);
                                        if (ud6Var24 != null) {
                                            td6.D(td6Var, ud6Var24, i48, i41, new b36(d59Var2, (byte) 8), 4);
                                        }
                                        if (ud6Var28 != null) {
                                            td6.D(td6Var, ud6Var28, (i42 - (ud6Var26 != null ? ud6Var26.X : 0)) - ud6Var28.X, i41, new b36(d59Var, (byte) 3), 4);
                                        }
                                        if (ud6Var26 != null) {
                                            td6.C(td6Var, ud6Var26, i42 - ud6Var26.X, Math.round(((i46 - ud6Var26.Y) / 2.0f) * 1.0f));
                                        }
                                        if (ud6Var30 != null) {
                                            td6.C(td6Var, ud6Var30, 0, i46);
                                        }
                                    } else {
                                        if (ud6Var26 != null) {
                                            i40 = ud6Var26.X;
                                        }
                                        int i472 = i40;
                                        td6Var.x(ud6Var31, x32.C(f6, nl8.m(tm8Var).a(ud6Var31.X, (i42 - (ud6Var25 == null ? ud6Var25.X : 0)) - (ud6Var26 == null ? ud6Var26.X : 0), layoutDirection) + i472, nl8.n(tm8Var).a(ud6Var31.X, (i42 - (ud6Var25 == null ? ud6Var25.X : 0)) - (ud6Var26 == null ? ud6Var26.X : 0), layoutDirection) + i472), iC, 0.0f);
                                        if (ud6Var27 == null) {
                                        }
                                        int i482 = (ud6Var25 == null ? ud6Var25.X : 0) + (ud6Var22 == null ? ud6Var22.X : 0);
                                        td6.C(td6Var, ud6Var23, i482, i41);
                                        if (ud6Var24 != null) {
                                        }
                                        if (ud6Var28 != null) {
                                        }
                                        if (ud6Var26 != null) {
                                        }
                                        if (ud6Var30 != null) {
                                        }
                                    }
                                } else {
                                    float fA2 = td6Var.a();
                                    td6.z(td6Var, ud6Var29, 0L);
                                    int i49 = i43 - (ud6Var30 != null ? ud6Var30.Y : 0);
                                    int iM04 = k75.m0(n59Var.f.d() * fA2);
                                    if (ud6Var25 != null) {
                                        td6.C(td6Var, ud6Var25, 0, Math.round(((i49 - ud6Var25.Y) / 2.0f) * 1.0f));
                                    }
                                    if (ud6Var27 != null) {
                                        ud6Var21 = ud6Var30;
                                        i37 = iM04;
                                        td6Var = td6Var;
                                        td6.D(td6Var, ud6Var27, ud6Var25 != null ? ud6Var25.X : 0, n59.i(n59Var, i49, iM04, ud6Var27), new b36(d59Var, (byte) 4), 4);
                                    } else {
                                        ud6Var21 = ud6Var30;
                                        i37 = iM04;
                                    }
                                    int i50 = (ud6Var25 != null ? ud6Var25.X : 0) + (ud6Var27 != null ? ud6Var27.X : 0);
                                    td6.C(td6Var, ud6Var23, i50, n59.i(n59Var, i49, i37, ud6Var23));
                                    if (ud6Var24 != null) {
                                        td6.D(td6Var, ud6Var24, i50, n59.i(n59Var, i49, i37, ud6Var24), new b36(d59Var2, (byte) 5), 4);
                                    }
                                    if (ud6Var28 != null) {
                                        td6.D(td6Var, ud6Var28, (i42 - (ud6Var26 != null ? ud6Var26.X : 0)) - ud6Var28.X, n59.i(n59Var, i49, i37, ud6Var28), new b36(d59Var, (byte) 6), 4);
                                    }
                                    if (ud6Var26 != null) {
                                        td6.C(td6Var, ud6Var26, i42 - ud6Var26.X, Math.round(((i49 - ud6Var26.Y) / 2.0f) * 1.0f));
                                    }
                                    if (ud6Var21 != null) {
                                        td6.C(td6Var, ud6Var21, 0, i49);
                                    }
                                }
                                return dj9.a;
                            }
                        });
                    }
                    i36++;
                    ud6Var15 = ud6Var15;
                }
                sk4.b("Collection contains no element matching the predicate.");
                ju1.j();
                return null;
            }
            i22++;
            f2 = f2;
            ud6Var10 = ud6Var10;
            ud6VarS = ud6VarS;
            j2 = j2;
            x75Var7 = x75Var7;
        }
        sk4.b("Collection contains no element matching the predicate.");
        ju1.j();
        return null;
    }

    @Override // defpackage.b85
    public final int c(kt3 kt3Var, List list, int i) {
        return h(list, i, new mh8((byte) 7));
    }

    @Override // defpackage.b85
    public final int d(kt3 kt3Var, List list, int i) {
        return g(kt3Var, list, i, new mh8((byte) 5));
    }

    @Override // defpackage.b85
    public final int e(kt3 kt3Var, List list, int i) {
        return g(kt3Var, list, i, new mh8((byte) 6));
    }

    public final int f(r02 r02Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, float f) {
        x46 x46Var = this.f;
        return ri1.f(Math.max(i3, Math.max(i4, r02Var.M0(x46Var.a() + x46Var.d() + 0.0f) + (i2 > 0 ? Math.max(r02Var.M0((this.g * 2.0f) + 0.0f), x32.C(new iq1(0.3f, 0.0f, 0.8f, 0.15f).e(f), 0, i2)) : 0) + bd1.K0(i, i7, i5, i6, x32.C(f, i2, 0)))) + i8, j);
    }

    public final int g(kt3 kt3Var, List list, int i, v13 v13Var) {
        Object obj;
        int i2;
        int iIntValue;
        int iS0;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int i3;
        Object obj5;
        int i4;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i5);
            if (tt3.o0(s22.K((x75) obj), "Leading")) {
                break;
            }
            i5++;
        }
        x75 x75Var = (x75) obj;
        if (x75Var != null) {
            i2 = i;
            iS0 = s22.s0(i2, x75Var.P(Integer.MAX_VALUE));
            iIntValue = ((Number) v13Var.l(x75Var, Integer.valueOf(i2))).intValue();
        } else {
            i2 = i;
            iIntValue = 0;
            iS0 = i2;
        }
        int size2 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i6);
            if (tt3.o0(s22.K((x75) obj2), "Trailing")) {
                break;
            }
            i6++;
        }
        x75 x75Var2 = (x75) obj2;
        if (x75Var2 != null) {
            iS0 = s22.s0(iS0, x75Var2.P(Integer.MAX_VALUE));
            iIntValue2 = ((Number) v13Var.l(x75Var2, Integer.valueOf(i2))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i7);
            if (tt3.o0(s22.K((x75) obj3), "Label")) {
                break;
            }
            i7++;
        }
        Object obj8 = (x75) obj3;
        int iIntValue3 = obj8 != null ? ((Number) v13Var.l(obj8, Integer.valueOf(iS0))).intValue() : 0;
        int size4 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i8);
            if (tt3.o0(s22.K((x75) obj4), "Prefix")) {
                break;
            }
            i8++;
        }
        x75 x75Var3 = (x75) obj4;
        if (x75Var3 != null) {
            int iIntValue4 = ((Number) v13Var.l(x75Var3, Integer.valueOf(iS0))).intValue();
            iS0 = s22.s0(iS0, x75Var3.P(Integer.MAX_VALUE));
            i3 = iIntValue4;
        } else {
            i3 = 0;
        }
        int size5 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i9);
            if (tt3.o0(s22.K((x75) obj5), "Suffix")) {
                break;
            }
            i9++;
        }
        x75 x75Var4 = (x75) obj5;
        if (x75Var4 != null) {
            int iIntValue5 = ((Number) v13Var.l(x75Var4, Integer.valueOf(iS0))).intValue();
            iS0 = s22.s0(iS0, x75Var4.P(Integer.MAX_VALUE));
            i4 = iIntValue5;
        } else {
            i4 = 0;
        }
        int size6 = list.size();
        for (int i10 = 0; i10 < size6; i10++) {
            Object obj9 = list.get(i10);
            if (tt3.o0(s22.K((x75) obj9), "TextField")) {
                int iIntValue6 = ((Number) v13Var.l(obj9, Integer.valueOf(iS0))).intValue();
                int size7 = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i11);
                    if (tt3.o0(s22.K((x75) obj6), "Hint")) {
                        break;
                    }
                    i11++;
                }
                Object obj10 = (x75) obj6;
                int iIntValue7 = obj10 != null ? ((Number) v13Var.l(obj10, Integer.valueOf(iS0))).intValue() : 0;
                int size8 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i12);
                    if (tt3.o0(s22.K((x75) obj7), "Supporting")) {
                        break;
                    }
                    i12++;
                }
                Object obj11 = (x75) obj7;
                return f(kt3Var, iIntValue6, iIntValue3, iIntValue, iIntValue2, i3, i4, iIntValue7, obj11 != null ? ((Number) v13Var.l(obj11, Integer.valueOf(i2))).intValue() : 0, ri1.b(0, 0, 0, 0, 15), this.c.a());
            }
        }
        sk4.b("Collection contains no element matching the predicate.");
        ju1.j();
        return 0;
    }
}
