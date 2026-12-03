package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m66 implements ma4 {
    public final /* synthetic */ v66 a;
    public final /* synthetic */ x46 b;
    public final /* synthetic */ float c;
    public final /* synthetic */ js5 d;
    public final /* synthetic */ f13 e;
    public final /* synthetic */ f13 f;
    public final /* synthetic */ mb0 g;
    public final /* synthetic */ s57 h;
    public final /* synthetic */ im1 i;

    public m66(v66 v66Var, x46 x46Var, float f, js5 js5Var, t44 t44Var, f13 f13Var, mb0 mb0Var, s57 s57Var, im1 im1Var) {
        this.a = v66Var;
        this.b = x46Var;
        this.c = f;
        this.d = js5Var;
        this.e = t44Var;
        this.f = f13Var;
        this.g = mb0Var;
        this.h = s57Var;
        this.i = im1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v25, types: [ge2] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v9 */
    @Override // defpackage.ma4
    public final c85 a(na4 na4Var, long j) {
        mb0 mb0Var;
        int i;
        int i2;
        int iMax;
        int i3;
        int i4;
        long j2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        f85 f85Var;
        int i19;
        et etVar;
        int i20;
        ArrayList arrayList;
        int i21;
        int i22;
        ArrayList arrayList2;
        int i23;
        ArrayList arrayList3;
        int i24;
        int i25;
        vq8 vq8Var;
        et etVar2;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        Object obj;
        s57 s57Var;
        int i26;
        int i27;
        ArrayList arrayList8;
        ArrayList arrayList9;
        int i28;
        n66 n66Var;
        v66 v66Var;
        na4 na4Var2;
        mb0 mb0Var2;
        int i29;
        et etVar3;
        int i30;
        long j3;
        int i31;
        int i32;
        int i33;
        xp5 xp5Var;
        int iMax2;
        m66 m66Var = this;
        v66 v66Var2 = m66Var.a;
        v66Var2.B.getValue();
        q26 q26Var = q26.Y;
        l6a.q(j, q26Var);
        vq8 vq8Var2 = na4Var.Y;
        y64 layoutDirection = vq8Var2.getLayoutDirection();
        x46 x46Var = m66Var.b;
        int iM0 = vq8Var2.M0(rr5.y(x46Var, layoutDirection));
        int iM02 = vq8Var2.M0(rr5.x(x46Var, vq8Var2.getLayoutDirection()));
        int iM03 = vq8Var2.M0(x46Var.d());
        int iM04 = vq8Var2.M0(x46Var.a()) + iM03;
        int i34 = iM02 + iM0;
        int i35 = i34 - iM0;
        long jI = ri1.i(j, -i34, -iM04);
        v66Var2.n = na4Var;
        int iM05 = vq8Var2.M0(m66Var.c);
        int iH = qi1.h(j) - i34;
        int i36 = iM04;
        int i37 = i34;
        long j4 = (iM0 << 32) | (iM03 & 4294967295L);
        m66Var.d.getClass();
        int i38 = iH < 0 ? 0 : iH;
        ri1.b(0, i38, 0, qi1.g(jI), 5);
        l66 l66Var = (l66) m66Var.e.a();
        int i39 = iH + iM0 + i35;
        s57 s57Var2 = m66Var.h;
        long j5 = jI;
        z88 z88VarC = ww6.c();
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        try {
            int iK = v66Var2.k();
            x36 x36Var = v66Var2.d;
            vq8 vq8Var3 = vq8Var2;
            int iO = v62.O(iK, l66Var, x36Var.e);
            if (iK != iO) {
                ((b86) x36Var.c).i(iO);
                ((pa4) x36Var.f).a(iK);
            }
            v66Var2.k();
            float fL = v66Var2.l();
            v66Var2.n();
            int i40 = i38 + iM05;
            int iM06 = k75.m0(s57Var2.D(i39, i38, iM0, i35) - (fL * i40));
            ww6.v(z88VarC, z88VarG, h13VarE);
            xp5 xp5VarO = a52.o(l66Var, v66Var2.z, v66Var2.v);
            yp5 yp5Var = ls3.a;
            yp5 yp5Var2 = new yp5();
            int iIntValue = ((Number) m66Var.f.a()).intValue();
            zq5 zq5Var = v66Var2.A;
            if (iM0 < 0) {
                jq3.a("negative beforeContentPadding");
            }
            if (i35 < 0) {
                jq3.a("negative afterContentPadding");
            }
            int i41 = i40 < 0 ? 0 : i40;
            int i42 = iM06;
            int i43 = iIntValue < 0 ? iIntValue : 0;
            l66 l66Var2 = l66Var;
            long jB = ri1.b(0, i38, 0, qi1.g(j5), 5);
            he2 he2Var = he2.X;
            s57 s57Var3 = m66Var.h;
            int i44 = i41;
            im1 im1Var = m66Var.i;
            if (iIntValue <= 0) {
                n66Var = new n66(i38, iM05, i35, -iM0, iH + i35, i43, s57Var3, vq8Var3.c0(ri1.g(qi1.j(j5) + i37, j), ri1.f(qi1.i(j5) + i36, j), he2Var, new r46((byte) 6)), im1Var, na4Var, jB);
                na4Var2 = na4Var;
                v66Var = v66Var2;
            } else {
                long j6 = j4;
                int i45 = i35;
                int i46 = 0;
                int i47 = i38;
                int i48 = iO;
                while (i48 > 0 && i42 > 0) {
                    i48--;
                    i42 -= i44;
                }
                int i49 = i42 * (-1);
                if (i48 >= iIntValue) {
                    i48 = iIntValue - 1;
                    i49 = 0;
                }
                et etVar4 = new et();
                int i50 = -iM0;
                int i51 = i50 + (iM05 < 0 ? iM05 : 0);
                int i52 = i49 + i51;
                int iMax3 = 0;
                while (true) {
                    mb0Var = m66Var.g;
                    if (i52 >= 0 || i48 <= 0) {
                        break;
                    }
                    int i53 = i48 - 1;
                    int i54 = i50;
                    yp5 yp5Var3 = yp5Var2;
                    int i55 = i47;
                    int i56 = iMax3;
                    int i57 = i43;
                    l66 l66Var3 = l66Var2;
                    int i58 = iIntValue;
                    int i59 = i37;
                    int i60 = i46;
                    int i61 = i36;
                    xp5 xp5Var2 = xp5VarO;
                    et etVar5 = etVar4;
                    long j7 = j6;
                    f85 f85VarH = o32.H(na4Var, i53, jB, l66Var3, j7, mb0Var, vq8Var3.getLayoutDirection(), i55, yp5Var3);
                    i47 = i55;
                    yp5Var2 = yp5Var3;
                    etVar5.add(i60, f85VarH);
                    i52 += i44;
                    i48 = i53;
                    j6 = j7;
                    etVar4 = etVar5;
                    xp5VarO = xp5Var2;
                    i36 = i61;
                    i37 = i59;
                    iM0 = iM0;
                    i50 = i54;
                    i43 = i57;
                    he2Var = he2Var;
                    iMax3 = Math.max(i56, f85VarH.h);
                    l66Var2 = l66Var3;
                    i46 = i60;
                    i45 = i45;
                    iIntValue = i58;
                    j5 = j5;
                    m66Var = this;
                }
                he2 he2Var2 = he2Var;
                int i62 = iMax3;
                int i63 = i43;
                int i64 = i50;
                long j8 = j5;
                long j9 = j6;
                int i65 = i45;
                int i66 = iIntValue;
                l66 l66Var4 = l66Var2;
                int i67 = i46;
                int i68 = iM0;
                int i69 = i37;
                int i70 = i36;
                xp5 xp5Var3 = xp5VarO;
                et etVar6 = etVar4;
                mb0 mb0Var3 = mb0Var;
                if (i52 < i51) {
                    i52 = i51;
                }
                int i71 = i52 - i51;
                int i72 = iH + i65;
                int i73 = i72 < 0 ? i67 : i72;
                int i74 = -i71;
                int i75 = i48;
                int i76 = i67;
                int i77 = i76;
                while (i76 < etVar6.Z) {
                    if (i74 >= i73) {
                        etVar6.b(i76);
                        i77 = 1;
                    } else {
                        i75++;
                        i74 += i44;
                        i76++;
                    }
                }
                ?? r16 = i77;
                int i78 = i74;
                int i79 = i66;
                int i80 = i71;
                int i81 = i48;
                int i82 = i75;
                while (true) {
                    if (i82 >= i79) {
                        i = i72;
                        i2 = i81;
                        iMax = i62;
                        i3 = i82;
                        i4 = i79;
                        j2 = jB;
                        i5 = iH;
                        break;
                    }
                    if (i78 >= i73 && i78 > 0 && !etVar6.isEmpty()) {
                        i = i72;
                        i2 = i81;
                        i5 = iH;
                        iMax = i62;
                        i3 = i82;
                        i4 = i79;
                        j2 = jB;
                        break;
                    }
                    int i83 = i72;
                    int i84 = i81;
                    int i85 = i62;
                    int i86 = i79;
                    long j10 = jB;
                    int i87 = i73;
                    f85 f85VarH2 = o32.H(na4Var, i82, j10, l66Var4, j9, mb0Var3, vq8Var3.getLayoutDirection(), i47, yp5Var2);
                    int i88 = i82;
                    int i89 = i86 - 1;
                    i78 += i88 == i89 ? i47 : i44;
                    if (i78 > i51 || i88 == i89) {
                        iMax2 = Math.max(i85, f85VarH2.h);
                        etVar6.addLast(f85VarH2);
                    } else {
                        i80 -= i44;
                        i84 = i88 + 1;
                        iMax2 = i85;
                        r16 = 1;
                    }
                    int i90 = iMax2;
                    i82 = i88 + 1;
                    i62 = i90;
                    i73 = i87;
                    jB = j10;
                    i72 = i83;
                    i79 = i86;
                    i81 = i84;
                    r16 = r16;
                }
                if (i78 < i5) {
                    int i91 = i5 - i78;
                    int i92 = i78 + i91;
                    int i93 = i68;
                    int i94 = i80 - i91;
                    while (i94 < i93 && i2 > 0) {
                        i2--;
                        int i95 = i93;
                        f85 f85VarH3 = o32.H(na4Var, i2, j2, l66Var4, j9, mb0Var3, vq8Var3.getLayoutDirection(), i47, yp5Var2);
                        etVar6.add(0, f85VarH3);
                        iMax = Math.max(iMax, f85VarH3.h);
                        i93 = i95;
                        i92 = i92;
                        i94 += i44;
                        i3 = i3;
                    }
                    i6 = i3;
                    int i96 = i94;
                    i8 = i92;
                    i7 = i93;
                    if (i96 < 0) {
                        i8 += i96;
                        i9 = 0;
                    } else {
                        i9 = i96;
                    }
                } else {
                    i6 = i3;
                    int i97 = i78;
                    i7 = i68;
                    int i98 = i80;
                    i8 = i97;
                    i9 = i98;
                }
                if (i9 < 0) {
                    jq3.a("invalid currentFirstPageScrollOffset");
                }
                int i99 = -i9;
                f85 f85Var2 = (f85) etVar6.first();
                if (i7 > 0 || iM05 < 0) {
                    int i100 = i9;
                    int iA = etVar6.a();
                    f85 f85Var3 = f85Var2;
                    int i101 = i100;
                    i10 = i99;
                    int i102 = 0;
                    while (i102 < iA && i101 != 0) {
                        i11 = iMax;
                        int i103 = i44;
                        if (i103 > i101) {
                            i44 = i103;
                            break;
                        }
                        i44 = i103;
                        i12 = 1;
                        if (i102 == etVar6.a() - 1) {
                            break;
                        }
                        i101 -= i44;
                        i102++;
                        f85Var3 = (f85) etVar6.get(i102);
                        iMax = i11;
                    }
                    i11 = iMax;
                    i12 = 1;
                    i13 = i101;
                    f85Var2 = f85Var3;
                } else {
                    i10 = i99;
                    i11 = iMax;
                    i12 = 1;
                    i13 = i9;
                }
                int iMax4 = Math.max(0, i2 - i63);
                int i104 = i2 - 1;
                if (iMax4 <= i104) {
                    ArrayList arrayList10 = null;
                    while (true) {
                        if (arrayList10 == null) {
                            arrayList10 = new ArrayList();
                        }
                        i14 = i13;
                        arrayList = arrayList10;
                        i15 = i5;
                        f85Var = f85Var2;
                        i16 = i7;
                        i17 = i8;
                        i18 = iMax4;
                        i19 = i10;
                        etVar = etVar6;
                        i20 = i63;
                        arrayList.add(o32.H(na4Var, i104, j2, l66Var4, j9, mb0Var3, vq8Var3.getLayoutDirection(), i47, yp5Var2));
                        if (i104 == i18) {
                            break;
                        }
                        i104--;
                        f85Var2 = f85Var;
                        i63 = i20;
                        iMax4 = i18;
                        etVar6 = etVar;
                        i10 = i19;
                        i5 = i15;
                        i7 = i16;
                        i8 = i17;
                        arrayList10 = arrayList;
                        i13 = i14;
                    }
                } else {
                    i14 = i13;
                    i15 = i5;
                    i16 = i7;
                    i17 = i8;
                    i18 = iMax4;
                    f85Var = f85Var2;
                    i19 = i10;
                    etVar = etVar6;
                    i20 = i63;
                    arrayList = null;
                }
                xp5 xp5Var4 = xp5Var3;
                int[] iArr = xp5Var4.a;
                int i105 = xp5Var4.b;
                ArrayList arrayList11 = arrayList;
                int i106 = 0;
                while (i106 < i105) {
                    int[] iArr2 = iArr;
                    int i107 = iArr2[i106];
                    if (i107 < i18) {
                        if (arrayList11 == null) {
                            arrayList11 = new ArrayList();
                        }
                        i32 = i106;
                        ArrayList arrayList12 = arrayList11;
                        i33 = i18;
                        i31 = i105;
                        xp5Var = xp5Var4;
                        arrayList12.add(o32.H(na4Var, i107, j2, l66Var4, j9, mb0Var3, vq8Var3.getLayoutDirection(), i47, yp5Var2));
                        arrayList11 = arrayList12;
                    } else {
                        i31 = i105;
                        i32 = i106;
                        i33 = i18;
                        xp5Var = xp5Var4;
                    }
                    i106 = i32 + 1;
                    xp5Var4 = xp5Var;
                    iArr = iArr2;
                    i18 = i33;
                    i105 = i31;
                }
                xp5 xp5Var5 = xp5Var4;
                ?? r11 = ge2.X;
                ArrayList arrayList13 = arrayList11 == null ? r11 : arrayList11;
                int size = arrayList13.size();
                int iMax5 = i11;
                int i108 = 0;
                while (i108 < size) {
                    iMax5 = Math.max(iMax5, ((f85) arrayList13.get(i108)).h);
                    i108++;
                    arrayList13 = arrayList13;
                }
                ArrayList arrayList14 = arrayList13;
                int i109 = ((f85) etVar.last()).a;
                int iMin = Math.min(i20, (i4 - i109) - 1) + i109;
                int i110 = i109 + 1;
                if (i110 <= iMin) {
                    ArrayList arrayList15 = null;
                    while (true) {
                        if (arrayList15 == null) {
                            arrayList15 = new ArrayList();
                        }
                        i22 = i20;
                        arrayList2 = arrayList14;
                        arrayList3 = arrayList15;
                        i21 = iMax5;
                        i23 = iMin;
                        int i111 = i110;
                        arrayList3.add(o32.H(na4Var, i111, j2, l66Var4, j9, mb0Var3, vq8Var3.getLayoutDirection(), i47, yp5Var2));
                        if (i111 == i23) {
                            break;
                        }
                        i110 = i111 + 1;
                        iMin = i23;
                        arrayList15 = arrayList3;
                        iMax5 = i21;
                        arrayList14 = arrayList2;
                        i20 = i22;
                    }
                } else {
                    i21 = iMax5;
                    i22 = i20;
                    arrayList2 = arrayList14;
                    i23 = iMin;
                    arrayList3 = null;
                }
                int[] iArr3 = xp5Var5.a;
                int i112 = xp5Var5.b;
                ArrayList arrayList16 = arrayList3;
                int i113 = 0;
                while (i113 < i112) {
                    ArrayList arrayList17 = arrayList16;
                    int i114 = iArr3[i113];
                    int[] iArr4 = iArr3;
                    if (i23 + 1 > i114 || i114 >= i4) {
                        mb0Var2 = mb0Var3;
                        i29 = i23;
                        etVar3 = etVar;
                        i30 = i65;
                        j3 = j2;
                        arrayList16 = arrayList17;
                    } else {
                        i29 = i23;
                        ArrayList arrayList18 = arrayList17 == null ? new ArrayList() : arrayList17;
                        f85 f85VarH4 = o32.H(na4Var, i114, j2, l66Var4, j9, mb0Var3, vq8Var3.getLayoutDirection(), i47, yp5Var2);
                        mb0Var2 = mb0Var3;
                        etVar3 = etVar;
                        i30 = i65;
                        j3 = j2;
                        arrayList18.add(f85VarH4);
                        arrayList16 = arrayList18;
                    }
                    i113++;
                    j2 = j3;
                    i23 = i29;
                    etVar = etVar3;
                    i65 = i30;
                    mb0Var3 = mb0Var2;
                    iArr3 = iArr4;
                }
                ArrayList arrayList19 = arrayList16;
                et etVar7 = etVar;
                int i115 = i65;
                long j11 = j2;
                if (arrayList19 == null) {
                    arrayList19 = r11;
                }
                int size2 = arrayList19.size();
                int iMax6 = i21;
                for (int i116 = 0; i116 < size2; i116++) {
                    iMax6 = Math.max(iMax6, ((f85) arrayList19.get(i116)).h);
                }
                int i117 = (tt3.o0(f85Var, etVar7.first()) && arrayList2.isEmpty() && arrayList19.isEmpty()) ? i12 : 0;
                int i118 = i17;
                int iG = ri1.g(i118, j8);
                int iF = ri1.f(iMax6, j8);
                int i119 = i15;
                int i120 = i118 < Math.min(iG, i119) ? i12 : 0;
                if (i120 == 0 || i19 == 0) {
                    i24 = i19;
                } else {
                    StringBuilder sb = new StringBuilder("non-zero pagesScrollOffset=");
                    i24 = i19;
                    sb.append(i24);
                    jq3.c(sb.toString());
                }
                ArrayList arrayList20 = new ArrayList(arrayList19.size() + arrayList2.size() + etVar7.a());
                if (i120 != 0) {
                    if (!arrayList2.isEmpty() || !arrayList19.isEmpty()) {
                        jq3.a("No extra pages");
                    }
                    int iA2 = etVar7.a();
                    int[] iArr5 = new int[iA2];
                    for (int i121 = 0; i121 < iA2; i121++) {
                        iArr5[i121] = i47;
                    }
                    int[] iArr6 = new int[iA2];
                    i25 = i117;
                    vq8Var = vq8Var3;
                    new ys(vq8Var3.j0(iM05), false, null).d(na4Var, iG, iArr5, y64.X, iArr6);
                    ps3 ps3VarM0 = rt.M0(iArr6);
                    int i122 = ps3VarM0.Y;
                    int i123 = ps3VarM0.Z;
                    if ((i123 > 0 && i122 >= 0) || (i123 < 0 && i122 <= 0)) {
                        int i124 = 0;
                        while (true) {
                            int i125 = iArr6[i124];
                            int i126 = i123;
                            etVar2 = etVar7;
                            int[] iArr7 = iArr6;
                            f85 f85Var4 = (f85) etVar2.get(i124);
                            f85Var4.b(i125, iG, iF);
                            arrayList20.add(f85Var4);
                            if (i124 == i122) {
                                break;
                            }
                            i124 += i126;
                            etVar7 = etVar2;
                            i123 = i126;
                            iArr6 = iArr7;
                        }
                    } else {
                        etVar2 = etVar7;
                    }
                    arrayList4 = arrayList2;
                } else {
                    i25 = i117;
                    vq8Var = vq8Var3;
                    etVar2 = etVar7;
                    int size3 = arrayList2.size();
                    int i127 = i24;
                    int i128 = 0;
                    while (i128 < size3) {
                        int i129 = i24;
                        ArrayList arrayList21 = arrayList2;
                        f85 f85Var5 = (f85) arrayList21.get(i128);
                        i127 -= i40;
                        f85Var5.b(i127, iG, iF);
                        arrayList20.add(f85Var5);
                        i128++;
                        i24 = i129;
                        arrayList2 = arrayList21;
                    }
                    int i130 = i24;
                    arrayList4 = arrayList2;
                    int iA3 = etVar2.a();
                    int i131 = i130;
                    for (int i132 = 0; i132 < iA3; i132++) {
                        f85 f85Var6 = (f85) etVar2.get(i132);
                        f85Var6.b(i131, iG, iF);
                        arrayList20.add(f85Var6);
                        i131 += i40;
                    }
                    int size4 = arrayList19.size();
                    for (int i133 = 0; i133 < size4; i133++) {
                        f85 f85Var7 = (f85) arrayList19.get(i133);
                        f85Var7.b(i131, iG, iF);
                        arrayList20.add(f85Var7);
                        i131 += i40;
                    }
                }
                if (i25 != 0) {
                    arrayList5 = arrayList20;
                } else {
                    arrayList5 = new ArrayList(arrayList20.size());
                    int size5 = arrayList20.size();
                    int i134 = 0;
                    while (i134 < size5) {
                        Object obj2 = arrayList20.get(i134);
                        et etVar8 = etVar2;
                        f85 f85Var8 = (f85) obj2;
                        int i135 = iG;
                        int i136 = size5;
                        if (f85Var8.a >= ((f85) etVar8.first()).a && f85Var8.a <= ((f85) etVar8.last()).a) {
                            arrayList5.add(obj2);
                        }
                        i134++;
                        iG = i135;
                        size5 = i136;
                        etVar2 = etVar8;
                    }
                }
                et etVar9 = etVar2;
                int i137 = iG;
                if (arrayList4.isEmpty()) {
                    arrayList6 = r11;
                } else {
                    arrayList6 = new ArrayList(arrayList20.size());
                    int size6 = arrayList20.size();
                    int i138 = 0;
                    while (i138 < size6) {
                        Object obj3 = arrayList20.get(i138);
                        int i139 = size6;
                        if (((f85) obj3).a < ((f85) etVar9.first()).a) {
                            arrayList6.add(obj3);
                        }
                        i138++;
                        size6 = i139;
                    }
                }
                if (arrayList19.isEmpty()) {
                    arrayList7 = r11;
                } else {
                    arrayList7 = new ArrayList(arrayList20.size());
                    int size7 = arrayList20.size();
                    int i140 = 0;
                    arrayList6 = arrayList6;
                    while (i140 < size7) {
                        Object obj4 = arrayList20.get(i140);
                        ArrayList arrayList22 = arrayList6;
                        if (((f85) obj4).a > ((f85) etVar9.last()).a) {
                            arrayList7.add(obj4);
                        }
                        i140++;
                        arrayList6 = arrayList22;
                    }
                }
                ArrayList arrayList23 = arrayList6;
                if (arrayList5.isEmpty()) {
                    arrayList9 = arrayList5;
                    i28 = iF;
                    s57Var = s57Var3;
                    i26 = i16;
                    i27 = i39;
                    obj = null;
                    arrayList8 = arrayList7;
                } else {
                    obj = arrayList5.get(0);
                    s57Var = s57Var3;
                    i26 = i16;
                    i27 = i39;
                    arrayList8 = arrayList7;
                    float f = -Math.abs(((f85) obj).j - s57Var.D(i27, i47, i26, i115));
                    int size8 = arrayList5.size() - 1;
                    int i141 = i12;
                    if (i141 <= size8) {
                        Object obj5 = obj;
                        float f2 = f;
                        while (true) {
                            Object obj6 = arrayList5.get(i141);
                            arrayList9 = arrayList5;
                            i28 = iF;
                            float f3 = -Math.abs(((f85) obj6).j - s57Var.D(i27, i47, i26, i115));
                            if (Float.compare(f2, f3) < 0) {
                                f2 = f3;
                                obj5 = obj6;
                            }
                            if (i141 == size8) {
                                break;
                            }
                            i141++;
                            arrayList5 = arrayList9;
                            iF = i28;
                        }
                        obj = obj5;
                    } else {
                        arrayList9 = arrayList5;
                        i28 = iF;
                    }
                }
                f85 f85Var9 = (f85) obj;
                vq8Var3 = vq8Var;
                v66Var = v66Var2;
                n66Var = new n66(arrayList9, i47, iM05, i115, q26Var, i64, i, i22, f85Var, f85Var9, i44 == 0 ? 0.0f : v62.A((s57Var.D(i27, i47, i26, i115) - (f85Var9 != null ? f85Var9.j : 0)) / i44, -0.5f, 0.5f), i14, i6 < i4 || i118 > i119, s57Var, vq8Var.c0(ri1.g(i137 + i69, j), ri1.f(i28 + i70, j), he2Var2, new ac4(zq5Var, arrayList20, (byte) 25)), r16, arrayList23, arrayList8, im1Var, na4Var, j11);
                na4Var2 = na4Var;
            }
            v66 v66Var3 = v66Var;
            v66Var3.h(n66Var, vq8Var3.y0(), false);
            f66 f66Var = v66Var3.u;
            List list = n66Var.a;
            Trace.beginSection("compose:pager:cache_window:keepAroundItems");
            try {
                no5 no5Var = f66Var.a;
                no5 no5Var2 = f66Var.a;
                if (no5Var.d() && !list.isEmpty()) {
                    int i142 = ((f85) i81.J0(list)).a;
                    int i143 = ((f85) i81.R0(list)).a;
                    for (int i144 = no5Var2.k[0]; i144 < i142; i144++) {
                        na4Var2.d(i144);
                    }
                    int i145 = i143 + 1;
                    int i146 = no5Var2.l[0];
                    if (i145 <= i146) {
                        while (true) {
                            na4Var2.d(i145);
                            if (i145 == i146) {
                                break;
                            }
                            i145++;
                        }
                    }
                }
                return n66Var;
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th) {
            ww6.v(z88VarC, z88VarG, h13VarE);
            throw th;
        }
    }
}
