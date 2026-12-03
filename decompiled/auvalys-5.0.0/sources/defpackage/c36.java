package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c36 implements b85 {
    public final h13 a;
    public final boolean b;
    public final k59 c;
    public final d59 d;
    public final d59 e;
    public final d59 f;
    public final x46 g;
    public final float h;

    public c36(h13 h13Var, boolean z, k59 k59Var, d59 d59Var, d59 d59Var2, d59 d59Var3, x46 x46Var, float f) {
        this.a = h13Var;
        this.b = z;
        this.c = k59Var;
        this.d = d59Var;
        this.e = d59Var2;
        this.f = d59Var3;
        this.g = x46Var;
        this.h = f;
    }

    public static final int j(int i, c36 c36Var, int i2, int i3, ud6 ud6Var, ud6 ud6Var2) {
        if (c36Var.b) {
            i3 = Math.round(((i2 - ud6Var2.Y) / 2.0f) * 1.0f);
        }
        return Math.max(i + i3, (ud6Var != null ? ud6Var.Y : 0) / 2);
    }

    @Override // defpackage.b85
    public final int a(kt3 kt3Var, List list, int i) {
        return i(kt3Var, list, i, new o84((byte) 20));
    }

    @Override // defpackage.b85
    public final c85 b(final e85 e85Var, List list, long j) {
        Object obj;
        Object obj2;
        ud6 ud6Var;
        int i;
        ud6 ud6VarS;
        Object obj3;
        ud6 ud6Var2;
        int i2;
        ud6 ud6VarS2;
        Object obj4;
        ud6 ud6Var3;
        int i3;
        ud6 ud6VarS3;
        Object obj5;
        long jFloatToRawIntBits;
        Object obj6;
        Object obj7;
        ud6 ud6Var4;
        int i4;
        ad7 ad7Var;
        int i5;
        ad7 ad7Var2;
        ud6 ud6Var5;
        int i6;
        long j2;
        int i7;
        ud6 ud6Var6;
        ud6 ud6Var7;
        int i8;
        ud6 ud6Var8;
        x75 x75Var;
        c36 c36Var;
        e85 e85Var2;
        ud6 ud6Var9;
        int i9;
        ud6 ud6Var10;
        ud6 ud6Var11;
        int i10;
        int i11;
        int i12;
        ad7 ad7Var3;
        int i13;
        c36 c36Var2;
        ud6 ud6Var12;
        ud6 ud6Var13;
        int i14;
        ud6 ud6Var14;
        int i15;
        e85 e85Var3;
        float f;
        List list2 = list;
        float fA = this.d.a();
        x46 x46Var = this.g;
        int iM0 = e85Var.M0(x46Var.a());
        long jA = qi1.a(0, 0, 0, 0, 10, j);
        int size = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i16);
            if (tt3.o0(rr5.P((x75) obj), "Leading")) {
                break;
            }
            i16++;
        }
        x75 x75Var2 = (x75) obj;
        ud6 ud6VarS4 = x75Var2 != null ? x75Var2.S(jA) : null;
        int i17 = ud6VarS4 != null ? ud6VarS4.X : 0;
        int iMax = Math.max(0, ud6VarS4 != null ? ud6VarS4.Y : 0);
        int size2 = list2.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i18);
            if (tt3.o0(rr5.P((x75) obj2), "Trailing")) {
                break;
            }
            i18++;
        }
        x75 x75Var3 = (x75) obj2;
        if (x75Var3 != null) {
            ud6Var = ud6VarS4;
            i = i17;
            ud6VarS = x75Var3.S(ri1.j(-i17, 0, 2, jA));
        } else {
            ud6Var = ud6VarS4;
            i = i17;
            ud6VarS = null;
        }
        int i19 = i + (ud6VarS != null ? ud6VarS.X : 0);
        int iMax2 = Math.max(iMax, ud6VarS != null ? ud6VarS.Y : 0);
        int size3 = list2.size();
        int i20 = 0;
        while (true) {
            if (i20 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list2.get(i20);
            int i21 = size3;
            if (tt3.o0(rr5.P((x75) obj3), "Prefix")) {
                break;
            }
            i20++;
            size3 = i21;
        }
        x75 x75Var4 = (x75) obj3;
        if (x75Var4 != null) {
            ud6Var2 = ud6VarS;
            i2 = i19;
            ud6VarS2 = x75Var4.S(ri1.j(-i19, 0, 2, jA));
        } else {
            ud6Var2 = ud6VarS;
            i2 = i19;
            ud6VarS2 = null;
        }
        int i22 = i2 + (ud6VarS2 != null ? ud6VarS2.X : 0);
        int iMax3 = Math.max(iMax2, ud6VarS2 != null ? ud6VarS2.Y : 0);
        int size4 = list2.size();
        int i23 = 0;
        while (true) {
            if (i23 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list2.get(i23);
            int i24 = size4;
            if (tt3.o0(rr5.P((x75) obj4), "Suffix")) {
                break;
            }
            i23++;
            size4 = i24;
        }
        x75 x75Var5 = (x75) obj4;
        if (x75Var5 != null) {
            ud6Var3 = ud6VarS2;
            i3 = i22;
            ud6VarS3 = x75Var5.S(ri1.j(-i22, 0, 2, jA));
        } else {
            ud6Var3 = ud6VarS2;
            i3 = i22;
            ud6VarS3 = null;
        }
        int i25 = i3 + (ud6VarS3 != null ? ud6VarS3.X : 0);
        int iMax4 = Math.max(iMax3, ud6VarS3 != null ? ud6VarS3.Y : 0);
        int size5 = list2.size();
        int i26 = 0;
        while (true) {
            if (i26 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list2.get(i26);
            int i27 = size5;
            if (tt3.o0(rr5.P((x75) obj5), "Label")) {
                break;
            }
            i26++;
            size5 = i27;
        }
        x75 x75Var6 = (x75) obj5;
        ad7 ad7Var4 = new ad7();
        int iM02 = e85Var.M0(x46Var.c(e85Var.getLayoutDirection())) + e85Var.M0(x46Var.b(e85Var.getLayoutDirection()));
        int i28 = -x32.C(fA, i25 + iM02, iM02);
        int i29 = -iM0;
        ud6 ud6VarS5 = x75Var6 != null ? x75Var6.S(ri1.i(jA, i28, i29)) : null;
        ad7Var4.X = ud6VarS5;
        if (ud6VarS5 != null) {
            float f2 = ud6VarS5.X;
            jFloatToRawIntBits = (Float.floatToRawIntBits(ud6VarS5.Y) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
        } else {
            jFloatToRawIntBits = 0;
        }
        this.a.b(new f68(jFloatToRawIntBits));
        int size6 = list2.size();
        int i30 = 0;
        while (true) {
            if (i30 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list2.get(i30);
            if (tt3.o0(rr5.P((x75) obj6), "Supporting")) {
                break;
            }
            i30++;
        }
        x75 x75Var7 = (x75) obj6;
        int iS0 = x75Var7 != null ? x75Var7.s0(qi1.j(j)) : 0;
        ud6 ud6Var15 = (ud6) ad7Var4.X;
        int iMax5 = Math.max((ud6Var15 != null ? ud6Var15.Y : 0) / 2, e85Var.M0(x46Var.d()));
        long j3 = j;
        long jI = ri1.i(j3, -i25, (i29 - iMax5) - iS0);
        x75 x75Var8 = x75Var7;
        long jA2 = qi1.a(0, 0, 0, 0, 11, jI);
        int size7 = list2.size();
        int i31 = 0;
        while (i31 < size7) {
            x75 x75Var9 = x75Var8;
            x75 x75Var10 = (x75) list2.get(i31);
            int i32 = iMax5;
            int i33 = size7;
            if (tt3.o0(rr5.P(x75Var10), "TextField")) {
                ud6 ud6VarS6 = x75Var10.S(jA2);
                long jA3 = qi1.a(0, 0, 0, 0, 14, jA2);
                int size8 = list2.size();
                int i34 = 0;
                while (true) {
                    if (i34 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj8 = list2.get(i34);
                    int i35 = size8;
                    if (tt3.o0(rr5.P((x75) obj8), "Hint")) {
                        obj7 = obj8;
                        break;
                    }
                    i34++;
                    size8 = i35;
                }
                x75 x75Var11 = (x75) obj7;
                ud6 ud6VarS7 = x75Var11 != null ? x75Var11.S(jA3) : null;
                int iMax6 = Math.max(iMax4, Math.max(ud6VarS6.Y, ud6VarS7 != null ? ud6VarS7.Y : 0) + i32 + iM0);
                int i36 = ud6Var != null ? ud6Var.X : 0;
                ud6 ud6Var16 = ud6Var2;
                int i37 = ud6Var2 != null ? ud6Var16.X : 0;
                ud6 ud6Var17 = ud6Var3;
                int i38 = ud6Var3 != null ? ud6Var17.X : 0;
                if (ud6VarS3 != null) {
                    i4 = ud6VarS3.X;
                    ud6Var4 = ud6Var16;
                } else {
                    ud6Var4 = ud6Var16;
                    i4 = 0;
                }
                int i39 = ud6VarS6.X;
                ud6 ud6Var18 = ud6Var4;
                ud6 ud6Var19 = (ud6) ad7Var4.X;
                if (ud6Var19 != null) {
                    i5 = ud6Var19.X;
                    ad7Var = ad7Var4;
                } else {
                    ad7Var = ad7Var4;
                    i5 = 0;
                }
                if (ud6VarS7 != null) {
                    ud6Var5 = ud6VarS6;
                    i6 = i36;
                    ad7Var2 = ad7Var;
                    j2 = j3;
                    i7 = ud6VarS7.X;
                    ud6Var6 = ud6VarS7;
                    ud6Var7 = ud6VarS3;
                    i8 = i38;
                    ud6Var8 = ud6Var17;
                    x75Var = x75Var9;
                    c36Var = this;
                    ud6Var9 = ud6Var;
                    i9 = iMax6;
                    ud6Var10 = ud6Var18;
                    e85Var2 = e85Var;
                } else {
                    ad7Var2 = ad7Var;
                    ud6Var5 = ud6VarS6;
                    i6 = i36;
                    j2 = j3;
                    i7 = 0;
                    ud6Var6 = ud6VarS7;
                    ud6Var7 = ud6VarS3;
                    i8 = i38;
                    ud6Var8 = ud6Var17;
                    x75Var = x75Var9;
                    c36Var = this;
                    e85Var2 = e85Var;
                    ud6Var9 = ud6Var;
                    i9 = iMax6;
                    ud6Var10 = ud6Var18;
                }
                final int iG = c36Var.g(e85Var2, i6, i37, i8, i4, i39, i5, i7, j2, fA);
                ud6 ud6VarS8 = x75Var != null ? x75Var.S(qi1.a(0, iG, 0, 0, 9, ri1.j(0, -i9, 1, jA))) : null;
                int i40 = ud6VarS8 != null ? ud6VarS8.Y : 0;
                ud6 ud6Var20 = ud6Var9;
                int i41 = ud6Var9 != null ? ud6Var20.Y : 0;
                final ud6 ud6Var21 = ud6Var10;
                int i42 = ud6Var10 != null ? ud6Var21.Y : 0;
                ud6 ud6Var22 = ud6Var8;
                int i43 = ud6Var22 != null ? ud6Var22.Y : 0;
                ud6 ud6Var23 = ud6Var7;
                int i44 = ud6Var23 != null ? ud6Var23.Y : 0;
                ud6 ud6Var24 = ud6Var5;
                int i45 = ud6Var24.Y;
                ad7 ad7Var5 = ad7Var2;
                ud6 ud6Var25 = (ud6) ad7Var5.X;
                int i46 = ud6Var25 != null ? ud6Var25.Y : 0;
                int i47 = i40;
                final ud6 ud6Var26 = ud6Var6;
                if (ud6Var26 != null) {
                    ud6Var11 = ud6Var23;
                    i10 = i44;
                    i11 = i45;
                    i12 = ud6Var26.Y;
                } else {
                    ud6Var11 = ud6Var23;
                    i10 = i44;
                    i11 = i45;
                    i12 = 0;
                }
                if (ud6VarS8 != null) {
                    ad7Var3 = ad7Var5;
                    i13 = ud6VarS8.Y;
                    ud6Var12 = ud6Var22;
                    ud6Var13 = ud6Var24;
                    i14 = i46;
                    ud6Var14 = ud6Var20;
                    i15 = 0;
                    e85Var3 = e85Var;
                    f = fA;
                    c36Var2 = this;
                } else {
                    ad7Var3 = ad7Var5;
                    i13 = 0;
                    c36Var2 = this;
                    ud6Var12 = ud6Var22;
                    ud6Var13 = ud6Var24;
                    i14 = i46;
                    ud6Var14 = ud6Var20;
                    i15 = 0;
                    e85Var3 = e85Var;
                    f = fA;
                }
                final int iF = c36Var2.f(e85Var3, i41, i42, i43, i10, i11, i14, i12, i13, j, f);
                final float f3 = f;
                int i48 = iF - i47;
                int size9 = list.size();
                int i49 = i15;
                while (i49 < size9) {
                    x75 x75Var12 = (x75) list.get(i49);
                    if (tt3.o0(rr5.P(x75Var12), "Container")) {
                        final ud6 ud6VarS9 = x75Var12.S(ri1.a(iG != Integer.MAX_VALUE ? iG : i15, iG, i48 != Integer.MAX_VALUE ? i48 : i15, i48));
                        final ud6 ud6Var27 = ud6Var14;
                        final ud6 ud6Var28 = ud6Var12;
                        final ud6 ud6Var29 = ud6Var11;
                        final ad7 ad7Var6 = ad7Var3;
                        final ud6 ud6Var30 = ud6Var13;
                        final ud6 ud6Var31 = ud6VarS8;
                        return e85Var.c0(iG, iF, he2.X, new h13() { // from class: a36
                            @Override // defpackage.h13
                            public final Object b(Object obj9) {
                                float f4;
                                c36 c36Var3;
                                int i50;
                                int i51;
                                int i52;
                                int i53;
                                c36 c36Var4;
                                int i54;
                                int i55;
                                int i56;
                                ud6 ud6Var32;
                                int i57;
                                float f5;
                                float f6;
                                float f7;
                                float f8;
                                float f9;
                                td6 td6Var = (td6) obj9;
                                ud6 ud6Var33 = (ud6) ad7Var6.X;
                                c36 c36Var5 = this.X;
                                d59 d59Var = c36Var5.e;
                                d59 d59Var2 = c36Var5.f;
                                float fA2 = td6Var.a();
                                y64 layoutDirection = e85Var.getLayoutDirection();
                                float fA3 = td6Var.a() * c36Var5.h;
                                k59 k59Var = c36Var5.c;
                                x46 x46Var2 = c36Var5.g;
                                td6Var.x(ud6VarS9, 0, 0, 0.0f);
                                ud6 ud6Var34 = ud6Var31;
                                int i58 = iF - (ud6Var34 != null ? ud6Var34.Y : 0);
                                int iM03 = k75.m0(x46Var2.d() * fA2);
                                ud6 ud6Var35 = ud6Var27;
                                if (ud6Var35 != null) {
                                    f4 = fA2;
                                    td6.C(td6Var, ud6Var35, 0, Math.round(((i58 - ud6Var35.Y) / 2.0f) * 1.0f));
                                } else {
                                    f4 = fA2;
                                }
                                int i59 = iG;
                                ud6 ud6Var36 = ud6Var21;
                                if (ud6Var33 != null) {
                                    int iRound = c36Var5.b ? Math.round(((i58 - ud6Var33.Y) / 2.0f) * 1.0f) : iM03;
                                    c36Var3 = c36Var5;
                                    int i60 = -(ud6Var33.Y / 2);
                                    float f10 = f3;
                                    int iC = x32.C(f10, iRound, i60);
                                    float fY = rr5.y(x46Var2, layoutDirection) * f4;
                                    float fX = rr5.x(x46Var2, layoutDirection) * f4;
                                    if (ud6Var35 == null) {
                                        f5 = fY;
                                    } else {
                                        f5 = fY;
                                        float f11 = ud6Var35.X;
                                        float f12 = f5 - fA3;
                                        if (f12 < 0.0f) {
                                            f12 = 0.0f;
                                        }
                                        fY = f11 + f12;
                                    }
                                    if (ud6Var36 == null) {
                                        f6 = fY;
                                        f7 = fX;
                                    } else {
                                        f6 = fY;
                                        float f13 = ud6Var36.X;
                                        float f14 = fX - fA3;
                                        if (f14 < 0.0f) {
                                            f14 = 0.0f;
                                        }
                                        f7 = f13 + f14;
                                    }
                                    y64 y64Var = y64.X;
                                    float f15 = layoutDirection == y64Var ? f5 : fX;
                                    if (layoutDirection == y64Var) {
                                        f9 = f7;
                                        f8 = f6;
                                    } else {
                                        f8 = f7;
                                        f9 = f8;
                                    }
                                    i50 = i58;
                                    td6Var.x(ud6Var33, k75.m0(x32.B(nl8.m(k59Var).a(ud6Var33.X, i59 - k75.m0(f6 + f9), layoutDirection) + f8, nl8.n(k59Var).a(ud6Var33.X, i59 - k75.m0(f5 + fX), layoutDirection) + f15, f10)), iC, 0.0f);
                                } else {
                                    c36Var3 = c36Var5;
                                    i50 = i58;
                                }
                                ud6 ud6Var37 = ud6Var28;
                                if (ud6Var37 != null) {
                                    if (ud6Var35 != null) {
                                        ud6Var32 = ud6Var37;
                                        i57 = ud6Var35.X;
                                    } else {
                                        ud6Var32 = ud6Var37;
                                        i57 = 0;
                                    }
                                    c36 c36Var6 = c36Var3;
                                    int i61 = i50;
                                    int iJ = c36.j(0, c36Var6, i61, iM03, ud6Var33, ud6Var32);
                                    i52 = 0;
                                    c36Var3 = c36Var6;
                                    i50 = i61;
                                    int i62 = i57;
                                    ud6Var37 = ud6Var32;
                                    i51 = iM03;
                                    td6.D(td6Var, ud6Var37, i62, iJ, new b36(d59Var2, (byte) 0), 4);
                                } else {
                                    i51 = iM03;
                                    i52 = 0;
                                }
                                int i63 = (ud6Var37 != null ? ud6Var37.X : 0) + (ud6Var35 != null ? ud6Var35.X : 0);
                                int i64 = i51;
                                ud6 ud6Var38 = ud6Var30;
                                int i65 = i52;
                                c36 c36Var7 = c36Var3;
                                int i66 = i50;
                                td6.C(td6Var, ud6Var38, i63, c36.j(i65, c36Var7, i66, i64, ud6Var33, ud6Var38));
                                ud6 ud6Var39 = ud6Var26;
                                if (ud6Var39 != null) {
                                    int iJ2 = c36.j(i65, c36Var7, i66, i64, ud6Var33, ud6Var39);
                                    i53 = i65;
                                    c36Var4 = c36Var7;
                                    i54 = i66;
                                    i55 = i64;
                                    td6.D(td6Var, ud6Var39, i63, iJ2, new b36(d59Var, (byte) 1), 4);
                                } else {
                                    i53 = i65;
                                    c36Var4 = c36Var7;
                                    i54 = i66;
                                    i55 = i64;
                                }
                                ud6 ud6Var40 = ud6Var29;
                                if (ud6Var40 != null) {
                                    int i67 = i54;
                                    i56 = i67;
                                    td6.D(td6Var, ud6Var40, (i59 - (ud6Var36 != null ? ud6Var36.X : 0)) - ud6Var40.X, c36.j(i53, c36Var4, i67, i55, ud6Var33, ud6Var40), new b36(d59Var2, (byte) 2), 4);
                                    td6Var = td6Var;
                                } else {
                                    i56 = i54;
                                }
                                if (ud6Var36 != null) {
                                    td6.C(td6Var, ud6Var36, i59 - ud6Var36.X, Math.round(((i56 - ud6Var36.Y) / 2.0f) * 1.0f));
                                }
                                if (ud6Var34 != null) {
                                    td6.C(td6Var, ud6Var34, 0, i56);
                                }
                                return dj9.a;
                            }
                        });
                    }
                    i49++;
                    iF = iF;
                }
                sk4.b("Collection contains no element matching the predicate.");
                ju1.j();
                return null;
            }
            i31++;
            j3 = j;
            x75Var8 = x75Var9;
            size7 = i33;
            ud6Var3 = ud6Var3;
            list2 = list2;
            iMax5 = i32;
        }
        sk4.b("Collection contains no element matching the predicate.");
        ju1.j();
        return null;
    }

    @Override // defpackage.b85
    public final int c(kt3 kt3Var, List list, int i) {
        return i(kt3Var, list, i, new o84((byte) 19));
    }

    @Override // defpackage.b85
    public final int d(kt3 kt3Var, List list, int i) {
        return h(kt3Var, list, i, new o84((byte) 22));
    }

    @Override // defpackage.b85
    public final int e(kt3 kt3Var, List list, int i) {
        return h(kt3Var, list, i, new o84((byte) 21));
    }

    public final int f(r02 r02Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, float f) {
        int iK0 = bd1.K0(i5, i7, i3, i4, x32.C(f, i6, 0));
        x46 x46Var = this.g;
        float fD0 = r02Var.D0(x46Var.d());
        return ri1.f(Math.max(i, Math.max(i2, k75.m0(x32.B(fD0, Math.max(fD0, i6 / 2.0f), f) + iK0 + r02Var.D0(x46Var.a())))) + i8, j);
    }

    public final int g(r02 r02Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, float f) {
        int i8 = i3 + i4;
        int iMax = Math.max(i5 + i8, Math.max(i7 + i8, x32.C(f, i6, 0))) + i + i2;
        x46 x46Var = this.g;
        y64 y64Var = y64.X;
        return ri1.g(Math.max(iMax, k75.m0((i6 + r02Var.D0(x46Var.c(y64Var) + x46Var.b(y64Var) + 0.0f)) * f)), j);
    }

    public final int h(kt3 kt3Var, List list, int i, v13 v13Var) {
        Object obj;
        int iS0;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int iIntValue4;
        Object obj6;
        Object obj7;
        c36 c36Var = this;
        float fA = c36Var.d.a();
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (tt3.o0(s22.K((x75) obj), "Leading")) {
                break;
            }
            i2++;
        }
        x75 x75Var = (x75) obj;
        if (x75Var != null) {
            iS0 = s22.s0(i, x75Var.P(Integer.MAX_VALUE));
            iIntValue = ((Number) v13Var.l(x75Var, Integer.valueOf(i))).intValue();
        } else {
            iS0 = i;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i3);
            if (tt3.o0(s22.K((x75) obj2), "Trailing")) {
                break;
            }
            i3++;
        }
        x75 x75Var2 = (x75) obj2;
        if (x75Var2 != null) {
            iS0 = s22.s0(iS0, x75Var2.P(Integer.MAX_VALUE));
            iIntValue2 = ((Number) v13Var.l(x75Var2, Integer.valueOf(i))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i4);
            if (tt3.o0(s22.K((x75) obj3), "Label")) {
                break;
            }
            i4++;
        }
        Object obj8 = (x75) obj3;
        int iIntValue5 = obj8 != null ? ((Number) v13Var.l(obj8, Integer.valueOf(x32.C(fA, iS0, i)))).intValue() : 0;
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
        if (x75Var3 != null) {
            iIntValue3 = ((Number) v13Var.l(x75Var3, Integer.valueOf(iS0))).intValue();
            iS0 = s22.s0(iS0, x75Var3.P(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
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
        if (x75Var4 != null) {
            iIntValue4 = ((Number) v13Var.l(x75Var4, Integer.valueOf(iS0))).intValue();
            iS0 = s22.s0(iS0, x75Var4.P(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj9 = list.get(i7);
            if (tt3.o0(s22.K((x75) obj9), "TextField")) {
                int iIntValue6 = ((Number) v13Var.l(obj9, Integer.valueOf(iS0))).intValue();
                int size7 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i8);
                    if (tt3.o0(s22.K((x75) obj6), "Hint")) {
                        break;
                    }
                    i8++;
                }
                Object obj10 = (x75) obj6;
                int iIntValue7 = obj10 != null ? ((Number) v13Var.l(obj10, Integer.valueOf(iS0))).intValue() : 0;
                int size8 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i9);
                    if (tt3.o0(s22.K((x75) obj7), "Supporting")) {
                        break;
                    }
                    i9++;
                }
                Object obj11 = (x75) obj7;
                return c36Var.f(kt3Var, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue6, iIntValue5, iIntValue7, obj11 != null ? ((Number) v13Var.l(obj11, Integer.valueOf(i))).intValue() : 0, ri1.b(0, 0, 0, 0, 15), fA);
            }
            i7++;
            iIntValue4 = iIntValue4;
            c36Var = this;
            iIntValue3 = iIntValue3;
        }
        sk4.b("Collection contains no element matching the predicate.");
        ju1.j();
        return 0;
    }

    public final int i(kt3 kt3Var, List list, int i, v13 v13Var) {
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
                    if (tt3.o0(s22.K((x75) obj4), "Leading")) {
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
                    if (tt3.o0(s22.K((x75) obj5), "Prefix")) {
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
                    if (tt3.o0(s22.K((x75) obj6), "Suffix")) {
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
                return g(kt3Var, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, x75Var6 != null ? ((Number) v13Var.l(x75Var6, Integer.valueOf(i))).intValue() : 0, ri1.b(0, 0, 0, 0, 15), this.d.a());
            }
        }
        sk4.b("Collection contains no element matching the predicate.");
        ju1.j();
        return 0;
    }
}
