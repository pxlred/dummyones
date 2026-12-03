package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pb4 implements ma4 {
    public final /* synthetic */ wb4 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ x46 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ f13 e;
    public final /* synthetic */ at f;
    public final /* synthetic */ xs g;
    public final /* synthetic */ im1 h;
    public final /* synthetic */ t63 i;
    public final /* synthetic */ jm8 j;
    public final /* synthetic */ lb0 k;
    public final /* synthetic */ mb0 l;

    public pb4(wb4 wb4Var, boolean z, x46 x46Var, boolean z2, t44 t44Var, at atVar, xs xsVar, im1 im1Var, t63 t63Var, jm8 jm8Var, lb0 lb0Var, mb0 mb0Var) {
        this.a = wb4Var;
        this.b = z;
        this.c = x46Var;
        this.d = z2;
        this.e = t44Var;
        this.f = atVar;
        this.g = xsVar;
        this.h = im1Var;
        this.i = t63Var;
        this.j = jm8Var;
        this.k = lb0Var;
        this.l = mb0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x07d7  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0805  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x080e  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0822 A[LOOP:15: B:379:0x0820->B:380:0x0822, LOOP_END] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r4v65, types: [ns3] */
    @Override // defpackage.ma4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c85 a(na4 na4Var, long j) {
        float fA;
        mb4 mb4Var;
        wb4 wb4Var;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iM;
        int i6;
        int i7;
        rb4 rb4Var;
        float f;
        List arrayList;
        int i8;
        int i9;
        ArrayList arrayList2;
        rb4 rb4Var2;
        ArrayList arrayList3;
        int i10;
        float f2;
        Integer numValueOf;
        Integer numValueOf2;
        int i11;
        int size;
        int i12;
        vq8 vq8Var;
        qb4 qb4Var;
        ob4 ob4Var;
        int i13;
        ArrayList arrayList4;
        int i14;
        int i15;
        int i16;
        na4 na4Var2;
        vq8 vq8Var2 = na4Var.Y;
        wb4 wb4Var2 = this.a;
        wb4Var2.t.getValue();
        boolean z = wb4Var2.b || vq8Var2.y0();
        q26 q26Var = q26.Y;
        q26 q26Var2 = q26.X;
        boolean z2 = this.b;
        l6a.q(j, z2 ? q26Var2 : q26Var);
        x46 x46Var = this.c;
        int iM0 = z2 ? vq8Var2.M0(x46Var.b(vq8Var2.getLayoutDirection())) : vq8Var2.M0(rr5.y(x46Var, vq8Var2.getLayoutDirection()));
        int iM02 = z2 ? vq8Var2.M0(x46Var.c(vq8Var2.getLayoutDirection())) : vq8Var2.M0(rr5.x(x46Var, vq8Var2.getLayoutDirection()));
        int iM03 = vq8Var2.M0(x46Var.d());
        int iM04 = vq8Var2.M0(x46Var.a());
        int i17 = iM03 + iM04;
        int i18 = iM0 + iM02;
        int i19 = z2 ? i17 : i18;
        boolean z3 = this.d;
        int i20 = (!z2 || z3) ? (z2 && z3) ? iM04 : (z2 || z3) ? iM02 : iM0 : iM03;
        int i21 = i19 - i20;
        long jI = ri1.i(j, -i18, -i17);
        mb4 mb4Var2 = (mb4) this.e.a();
        o94 o94Var = mb4Var2.c;
        int iH = qi1.h(jI);
        int iG = qi1.g(jI);
        o94Var.a.i(iH);
        o94Var.b.i(iG);
        xs xsVar = this.g;
        at atVar = this.f;
        if (z2) {
            if (atVar == null) {
                throw um2.c("null verticalArrangement when isVertical == true");
            }
            fA = atVar.a();
        } else {
            if (xsVar == null) {
                throw um2.c("null horizontalAlignment when isVertical == false");
            }
            fA = xsVar.a();
        }
        int iM05 = vq8Var2.M0(fA);
        int iA = mb4Var2.a();
        int iG2 = z2 ? qi1.g(j) - i17 : qi1.h(j) - i18;
        boolean z4 = this.d;
        if (z4 && iG2 <= 0) {
            if (!z2) {
                iM0 += iG2;
            }
            if (z2) {
                iM03 += iG2;
            }
        }
        int i22 = i20;
        ob4 ob4Var2 = new ob4(jI, this.b, mb4Var2, na4Var, iA, iM05, this.k, this.l, z4, i22, i21, (iM0 << 32) | (iM03 & 4294967295L), this.a);
        mb4 mb4Var3 = ob4Var2.b;
        yy2 yy2Var = mb4Var3.d;
        z88 z88VarC = ww6.c();
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        try {
            int iH2 = wb4Var2.h();
            b94 b94Var = wb4Var2.e;
            int iO = v62.O(iH2, mb4Var2, b94Var.e);
            if (iH2 != iO) {
                mb4Var = mb4Var3;
                b94Var.b.i(iO);
                b94Var.f.a(iH2);
            } else {
                mb4Var = mb4Var3;
            }
            int i23 = wb4Var2.i();
            ww6.v(z88VarC, z88VarG, h13VarE);
            xp5 xp5VarO = a52.o(mb4Var2, wb4Var2.s, wb4Var2.p);
            float fFloatValue = (vq8Var2.y0() || !z) ? wb4Var2.h : ((Number) ((ro) wb4Var2.x.Y).Y.getValue()).floatValue();
            ga4 ga4Var = wb4Var2.o;
            boolean zY0 = vq8Var2.y0();
            zq5 zq5Var = wb4Var2.w;
            boolean z5 = !wb4Var2.i;
            if (i22 < 0) {
                jq3.a("invalid beforeContentPadding");
            }
            if (i21 < 0) {
                jq3.a("invalid afterContentPadding");
            }
            he2 he2Var = he2.X;
            boolean z6 = this.b;
            int i24 = i23;
            boolean z7 = this.d;
            im1 im1Var = this.h;
            t63 t63Var = this.i;
            ge2 ge2Var = ge2.X;
            if (iA <= 0) {
                int iJ = qi1.j(jI);
                int i25 = qi1.i(jI);
                ga4Var.d(0, iJ, i25, new ArrayList(), yy2Var, ob4Var2, z6, zY0, 1, z, 0, 0, im1Var, t63Var, true);
                if (!zY0) {
                    long jB = ga4Var.b();
                    if (!us3.a(jB, 0L)) {
                        iJ = ri1.g((int) (jB >> 32), jI);
                        i25 = ri1.f((int) (jB & 4294967295L), jI);
                    }
                }
                c85 c85VarC0 = vq8Var2.c0(ri1.g(iJ + i18, j), ri1.f(i25 + i17, j), he2Var, new ov3((byte) 26));
                int i26 = -i22;
                int i27 = iG2 + i21;
                if (!z6) {
                    q26Var2 = q26Var;
                }
                vq8Var = vq8Var2;
                wb4Var = wb4Var2;
                qb4Var = new qb4(null, 0, false, 0.0f, c85VarC0, 0.0f, false, im1Var, na4Var, ob4Var2.d, 0, ge2Var, i26, i27, 0, z7, q26Var2, i21, iM05);
                ob4Var = ob4Var2;
            } else {
                wb4Var = wb4Var2;
                int i28 = iG2;
                mb4 mb4Var4 = mb4Var;
                if (iO >= iA) {
                    iO = iA - 1;
                    i24 = 0;
                }
                int iRound = Math.round(fFloatValue);
                int i29 = i24 - iRound;
                if (iO == 0 && i29 < 0) {
                    iRound += i29;
                    i29 = 0;
                }
                et etVar = new et();
                int i30 = -i22;
                int i31 = iO;
                int i32 = i30 + (iM05 < 0 ? iM05 : 0);
                float f3 = fFloatValue;
                int iM2 = i29 + i32;
                int i33 = iRound;
                int iMax = 0;
                while (true) {
                    j2 = ob4Var2.d;
                    if (iM2 >= 0 || i31 <= 0) {
                        break;
                    }
                    he2 he2Var2 = he2Var;
                    int i34 = i31 - 1;
                    rb4 rb4VarW = ob4Var2.w(i34, j2);
                    etVar.add(0, rb4VarW);
                    iMax = Math.max(iMax, rb4VarW.v);
                    iM2 += rb4VarW.m();
                    i31 = i34;
                    he2Var = he2Var2;
                }
                he2 he2Var3 = he2Var;
                if (iM2 < i32) {
                    i2 = i33 - (i32 - iM2);
                    i = i32;
                } else {
                    i = iM2;
                    i2 = i33;
                }
                int i35 = i - i32;
                int i36 = i28 + i21;
                int i37 = iMax;
                int i38 = i36 < 0 ? 0 : i36;
                int i39 = -i35;
                int iM3 = i35;
                int i40 = i31;
                int i41 = 0;
                boolean z8 = false;
                while (i41 < etVar.Z) {
                    if (i39 >= i38) {
                        etVar.b(i41);
                        z8 = true;
                    } else {
                        i40++;
                        int iM4 = ((rb4) etVar.get(i41)).m() + i39;
                        i41++;
                        i39 = iM4;
                    }
                }
                int i42 = i37;
                boolean z9 = z8;
                int i43 = i40;
                while (i43 < iA && (i39 < i38 || i39 <= 0 || etVar.isEmpty())) {
                    int i44 = i38;
                    rb4 rb4VarW2 = ob4Var2.w(i43, j2);
                    int iM5 = rb4VarW2.m() + i39;
                    if (iM5 <= i32) {
                        i16 = iM5;
                        if (i43 != iA - 1) {
                            iM3 -= rb4VarW2.m();
                            i31 = i43 + 1;
                            z9 = true;
                        }
                        i43++;
                        i38 = i44;
                        i39 = i16;
                    } else {
                        i16 = iM5;
                    }
                    int iMax2 = Math.max(i42, rb4VarW2.v);
                    etVar.addLast(rb4VarW2);
                    i42 = iMax2;
                    i43++;
                    i38 = i44;
                    i39 = i16;
                }
                if (i39 < i28) {
                    int i45 = i28 - i39;
                    int i46 = i39 + i45;
                    int iMax3 = i42;
                    iM = iM3 - i45;
                    while (iM < i22 && i31 > 0) {
                        int i47 = i46;
                        int i48 = i31 - 1;
                        int i49 = i45;
                        rb4 rb4VarW3 = ob4Var2.w(i48, j2);
                        i31 = i48;
                        etVar.add(0, rb4VarW3);
                        iMax3 = Math.max(iMax3, rb4VarW3.v);
                        iM += rb4VarW3.m();
                        i46 = i47;
                        i45 = i49;
                    }
                    int i50 = i46;
                    i3 = i2 + i45;
                    if (iM < 0) {
                        i3 += iM;
                        i39 = i50 + iM;
                        i4 = iMax3;
                        i5 = i31;
                        iM = 0;
                    } else {
                        i39 = i50;
                        i4 = iMax3;
                        i5 = i31;
                    }
                } else {
                    i3 = i2;
                    i4 = i42;
                    i5 = i31;
                    iM = iM3;
                }
                float f4 = (Integer.signum(Math.round(f3)) != Integer.signum(i3) || Math.abs(Math.round(f3)) < Math.abs(i3)) ? f3 : i3;
                float f5 = f3 - f4;
                float f6 = 0.0f;
                if (zY0 && i3 > i2 && f5 <= 0.0f) {
                    f6 = (i3 - i2) + f5;
                }
                float f7 = f6;
                if (iM < 0) {
                    jq3.a("negative currentFirstItemScrollOffset");
                }
                int i51 = -iM;
                rb4 rb4Var3 = (rb4) etVar.first();
                if (i22 > 0 || iM05 < 0) {
                    i6 = i51;
                    int iA2 = etVar.a();
                    rb4 rb4Var4 = rb4Var3;
                    int i52 = iM;
                    int i53 = 0;
                    while (i53 < iA2) {
                        int i54 = iA2;
                        int iM6 = ((rb4) etVar.get(i53)).m();
                        if (i52 == 0 || iM6 > i52 || i53 == etVar.a() - 1) {
                            break;
                        }
                        i52 -= iM6;
                        i53++;
                        rb4Var4 = (rb4) etVar.get(i53);
                        iA2 = i54;
                    }
                    i7 = i52;
                    rb4Var = rb4Var4;
                } else {
                    i6 = i51;
                    rb4Var = rb4Var3;
                    i7 = iM;
                }
                int iMax4 = Math.max(0, i5);
                int i55 = i5 - 1;
                if (iMax4 <= i55) {
                    arrayList = null;
                    while (true) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        f = f7;
                        arrayList.add(ob4Var2.w(i55, j2));
                        if (i55 == iMax4) {
                            break;
                        }
                        i55--;
                        f7 = f;
                    }
                } else {
                    f = f7;
                    arrayList = null;
                }
                int[] iArr = xp5VarO.a;
                for (int i56 = xp5VarO.b - 1; -1 < i56; i56--) {
                    int i57 = iArr[i56];
                    if (i57 < iMax4) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(ob4Var2.w(i57, j2));
                    }
                }
                if (arrayList == null) {
                    arrayList = ge2Var;
                }
                int iMax5 = i4;
                int i58 = 0;
                for (int size2 = arrayList.size(); i58 < size2; size2 = size2) {
                    iMax5 = Math.max(iMax5, ((rb4) arrayList.get(i58)).v);
                    i58++;
                }
                int iMin = Math.min(((rb4) i81.R0(etVar)).a, iA - 1);
                int i59 = ((rb4) i81.R0(etVar)).a + 1;
                if (i59 <= iMin) {
                    ArrayList arrayList5 = null;
                    while (true) {
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                        }
                        i8 = iMax5;
                        i9 = i43;
                        arrayList2 = arrayList5;
                        arrayList2.add(ob4Var2.w(i59, j2));
                        if (i59 == iMin) {
                            break;
                        }
                        i59++;
                        arrayList5 = arrayList2;
                        iMax5 = i8;
                        i43 = i9;
                    }
                } else {
                    i8 = iMax5;
                    i9 = i43;
                    arrayList2 = null;
                }
                if (arrayList2 != null && ((rb4) i81.R0(arrayList2)).a > iMin) {
                    iMin = ((rb4) i81.R0(arrayList2)).a;
                }
                int[] iArr2 = xp5VarO.a;
                int i60 = xp5VarO.b;
                List arrayList6 = arrayList2;
                int i61 = 0;
                while (i61 < i60) {
                    int i62 = i60;
                    int i63 = iArr2[i61];
                    if (i63 > iMin) {
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                        }
                        arrayList6.add(ob4Var2.w(i63, j2));
                    }
                    i61++;
                    i60 = i62;
                }
                if (arrayList6 == null) {
                    arrayList6 = ge2Var;
                }
                int size3 = arrayList6.size();
                int iMax6 = i8;
                for (int i64 = 0; i64 < size3; i64++) {
                    iMax6 = Math.max(iMax6, ((rb4) arrayList6.get(i64)).v);
                }
                boolean z10 = tt3.o0(rb4Var, etVar.first()) && arrayList.isEmpty() && arrayList6.isEmpty();
                int iG3 = ri1.g(z6 ? iMax6 : i39, jI);
                if (z6) {
                    iMax6 = i39;
                }
                int iF = ri1.f(iMax6, jI);
                int i65 = z6 ? iF : iG3;
                boolean z11 = i39 < Math.min(i65, i28);
                if (z11 && i6 != 0) {
                    jq3.c("non-zero itemsScrollOffset");
                }
                int i66 = i39;
                ArrayList arrayList7 = new ArrayList(arrayList6.size() + arrayList.size() + etVar.a());
                if (z11) {
                    if (!arrayList.isEmpty() || !arrayList6.isEmpty()) {
                        jq3.a("no extra items");
                    }
                    int iA3 = etVar.a();
                    int[] iArr3 = new int[iA3];
                    for (int i67 = 0; i67 < iA3; i67++) {
                        iArr3[i67] = ((rb4) etVar.get(!z7 ? i67 : (iA3 - i67) - 1)).q;
                    }
                    int[] iArr4 = new int[iA3];
                    if (z6) {
                        if (atVar == null) {
                            throw um2.c("null verticalArrangement when isVertical == true");
                        }
                        atVar.i(na4Var, i65, iArr3, iArr4);
                        i13 = i28;
                        rb4Var2 = rb4Var;
                        arrayList4 = arrayList7;
                    } else {
                        if (xsVar == null) {
                            throw um2.c("null horizontalArrangement when isVertical == false");
                        }
                        i13 = i28;
                        rb4Var2 = rb4Var;
                        arrayList4 = arrayList7;
                        xsVar.d(na4Var, i65, iArr3, y64.X, iArr4);
                    }
                    ps3 ps3VarM0 = rt.M0(iArr4);
                    if (z7) {
                        i14 = 0;
                        ps3VarM0 = new ns3(ps3VarM0.Y, 0, -ps3VarM0.Z);
                    } else {
                        i14 = 0;
                    }
                    int i68 = ps3VarM0.X;
                    int i69 = ps3VarM0.Y;
                    int i70 = ps3VarM0.Z;
                    if ((i70 <= 0 || i68 > i69) && (i70 >= 0 || i69 > i68)) {
                        i10 = i14;
                        arrayList3 = arrayList4;
                        i28 = i13;
                    } else {
                        while (true) {
                            int i71 = iArr4[i68];
                            rb4 rb4Var5 = (rb4) etVar.get(!z7 ? i68 : (iA3 - i68) - 1);
                            if (z7) {
                                i15 = iA3;
                                i71 = (i65 - i71) - rb4Var5.q;
                            } else {
                                i15 = iA3;
                            }
                            rb4Var5.o(i71, iG3, iF);
                            arrayList4.add(rb4Var5);
                            if (i68 == i69) {
                                break;
                            }
                            i68 += i70;
                            iA3 = i15;
                        }
                        arrayList3 = arrayList4;
                        i28 = i13;
                        i10 = 0;
                    }
                } else {
                    rb4Var2 = rb4Var;
                    arrayList3 = arrayList7;
                    i10 = 0;
                    int size4 = arrayList.size();
                    int iM7 = i6;
                    for (int i72 = 0; i72 < size4; i72++) {
                        rb4 rb4Var6 = (rb4) arrayList.get(i72);
                        iM7 -= rb4Var6.m();
                        rb4Var6.o(iM7, iG3, iF);
                        arrayList3.add(rb4Var6);
                    }
                    int iA4 = etVar.a();
                    int iM8 = i6;
                    for (int i73 = 0; i73 < iA4; i73++) {
                        rb4 rb4Var7 = (rb4) etVar.get(i73);
                        rb4Var7.o(iM8, iG3, iF);
                        arrayList3.add(rb4Var7);
                        iM8 += rb4Var7.m();
                    }
                    int size5 = arrayList6.size();
                    for (int i74 = 0; i74 < size5; i74++) {
                        rb4 rb4Var8 = (rb4) arrayList6.get(i74);
                        rb4Var8.o(iM8, iG3, iF);
                        arrayList3.add(rb4Var8);
                        iM8 += rb4Var8.m();
                    }
                }
                ArrayList arrayList8 = arrayList3;
                ga4Var.d((int) f4, iG3, iF, arrayList8, yy2Var, ob4Var2, z6, zY0, 1, z, i7, i66, im1Var, t63Var, z5);
                int iF2 = iF;
                int i75 = i7;
                int i76 = i9;
                if (zY0) {
                    f2 = f4;
                } else {
                    long jB2 = ga4Var.b();
                    f2 = f4;
                    if (!us3.a(jB2, 0L)) {
                        int i77 = z6 ? iF2 : iG3;
                        iG3 = ri1.g(Math.max(iG3, (int) (jB2 >> 32)), jI);
                        iF2 = ri1.f(Math.max(iF2, (int) (jB2 & 4294967295L)), jI);
                        int i78 = z6 ? iF2 : iG3;
                        if (i78 != i77) {
                            int size6 = arrayList8.size();
                            for (int i79 = i10; i79 < size6; i79++) {
                                rb4 rb4Var9 = (rb4) arrayList8.get(i79);
                                rb4Var9.x = i78;
                                rb4Var9.z = rb4Var9.i + i78;
                            }
                        }
                    }
                }
                int i80 = iG3;
                int i81 = iF2;
                rb4 rb4Var10 = (rb4) etVar.f();
                int i82 = rb4Var10 != null ? rb4Var10.a : i10;
                rb4 rb4Var11 = (rb4) etVar.h();
                int i83 = rb4Var11 != null ? rb4Var11.a : i10;
                xp5 xp5Var = mb4Var4.b.g;
                if (xp5Var == null) {
                    xp5Var = is3.a;
                }
                List listE = kz7.E(this.j, i82, i83, arrayList8, xp5Var, i22, i80, i81, z6, new g94(ob4Var2, (byte) 3));
                if (z10) {
                    rb4 rb4Var12 = (rb4) i81.L0(arrayList8);
                    numValueOf = rb4Var12 != null ? Integer.valueOf(rb4Var12.a) : null;
                    if (z10) {
                        rb4 rb4Var13 = (rb4) etVar.h();
                        if (rb4Var13 != null) {
                            numValueOf2 = Integer.valueOf(rb4Var13.a);
                            i11 = i76;
                        }
                        i11 = i76;
                        numValueOf2 = null;
                    } else {
                        rb4 rb4Var14 = (rb4) i81.S0(arrayList8);
                        if (rb4Var14 != null) {
                            numValueOf2 = Integer.valueOf(rb4Var14.a);
                            i11 = i76;
                        }
                        i11 = i76;
                        numValueOf2 = null;
                    }
                    ?? r3 = (i11 >= iA || i66 > i28) ? 1 : i10;
                    c85 c85VarC02 = vq8Var2.c0(ri1.g(i80 + i18, j), ri1.f(i81 + i17, j), he2Var3, new w84(zq5Var, arrayList8, listE, zY0, (byte) 1));
                    List listH = l6a.H(numValueOf == null ? numValueOf.intValue() : i10, numValueOf2 == null ? numValueOf2.intValue() : i10, arrayList8, listE);
                    if (!z6) {
                        q26Var2 = q26Var;
                    }
                    size = listE.size();
                    i12 = i10;
                    int i84 = i12;
                    while (i12 < size) {
                        i84 += ((rb4) listE.get(i12)).q;
                        i12++;
                    }
                    vq8Var = vq8Var2;
                    mb4Var = mb4Var4;
                    ob4Var = ob4Var2;
                    qb4Var = new qb4(rb4Var2, i75, r3, f2, c85VarC02, f, z9, im1Var, na4Var, ob4Var2.d, i84, listH, i30, i36, iA, z7, q26Var2, i21, iM05);
                } else {
                    rb4 rb4Var15 = (rb4) etVar.f();
                    if (rb4Var15 != null) {
                        numValueOf = Integer.valueOf(rb4Var15.a);
                    }
                    if (z10) {
                    }
                    if (i11 >= iA) {
                        c85 c85VarC022 = vq8Var2.c0(ri1.g(i80 + i18, j), ri1.f(i81 + i17, j), he2Var3, new w84(zq5Var, arrayList8, listE, zY0, (byte) 1));
                        List listH2 = l6a.H(numValueOf == null ? numValueOf.intValue() : i10, numValueOf2 == null ? numValueOf2.intValue() : i10, arrayList8, listE);
                        if (!z6) {
                        }
                        size = listE.size();
                        i12 = i10;
                        int i842 = i12;
                        while (i12 < size) {
                        }
                        vq8Var = vq8Var2;
                        mb4Var = mb4Var4;
                        ob4Var = ob4Var2;
                        qb4Var = new qb4(rb4Var2, i75, r3, f2, c85VarC022, f, z9, im1Var, na4Var, ob4Var2.d, i842, listH2, i30, i36, iA, z7, q26Var2, i21, iM05);
                    }
                }
            }
            qb4 qb4Var2 = qb4Var;
            wb4 wb4Var3 = wb4Var;
            wb4Var3.g(qb4Var2, vq8Var.y0(), false);
            Object obj = wb4Var3.a;
            wi0 wi0Var = obj instanceof wi0 ? (wi0) obj : null;
            if (wi0Var == null) {
                return qb4Var2;
            }
            List list = qb4Var2.l;
            Trace.beginSection("compose:lazy:cache_window:keepAroundItems");
            try {
                if (wi0Var.d() && !list.isEmpty()) {
                    int i85 = ((rb4) i81.J0(list)).a;
                    int i86 = ((rb4) i81.R0(list)).a;
                    int i87 = wi0Var.c()[0];
                    ob4 ob4Var3 = ob4Var;
                    while (true) {
                        na4Var2 = ob4Var3.c;
                        if (i87 >= i85) {
                            break;
                        }
                        if (i87 >= 0 && i87 < mb4Var.a()) {
                            na4Var2.d(i87);
                        }
                        i87++;
                    }
                    int i88 = i86 + 1;
                    int i89 = wi0Var.b()[0];
                    if (i88 <= i89) {
                        while (true) {
                            if (i88 >= 0) {
                                if (i88 < mb4Var.a()) {
                                    na4Var2.d(i88);
                                }
                            }
                            if (i88 == i89) {
                                break;
                            }
                            i88++;
                        }
                    }
                }
                return qb4Var2;
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th) {
            ww6.v(z88VarC, z88VarG, h13VarE);
            throw th;
        }
    }
}
