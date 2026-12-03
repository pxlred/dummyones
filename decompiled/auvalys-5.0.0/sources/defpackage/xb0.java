package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xb0 implements o45 {
    public final ya4 a;
    public final short b;
    public final fe8 c;

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public xb0(ya4 ya4Var, long j, fe8 fe8Var) {
        fe8Var.getClass();
        this.a = ya4Var;
        this.b = (int) j;
        this.c = fe8Var;
    }

    @Override // defpackage.o45
    public final Object a(yc8 yc8Var, vt8 vt8Var) {
        return c(yc8Var, 3, vt8Var);
    }

    @Override // defpackage.o45
    public final Object b(yc8 yc8Var, ek1 ek1Var) {
        return c(yc8Var, 1, (fk1) ek1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:30:0x00a9, B:24:0x0096], limit reached: 129 */
    /* JADX WARN: Path cross not found for [B:86:0x022b, B:87:0x022e], limit reached: 129 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x028e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0263  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0211 -> B:82:0x0219). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(yc8 yc8Var, int i, fk1 fk1Var) {
        wb0 wb0Var;
        int i2;
        Iterator it;
        ArrayList arrayList;
        byte b;
        String str;
        String strI;
        ub0 ub0Var;
        ArrayList arrayList2;
        int size;
        int i3;
        yc8 yc8Var2;
        yc8 yc8Var3 = yc8Var;
        if (fk1Var instanceof wb0) {
            wb0Var = (wb0) fk1Var;
            int i4 = wb0Var.p0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                wb0Var.p0 = i4 - Integer.MIN_VALUE;
            } else {
                wb0Var = new wb0(this, fk1Var);
            }
        }
        wb0 wb0Var2 = wb0Var;
        Object objJ = wb0Var2.n0;
        int i5 = wb0Var2.p0;
        ya4 ya4Var = this.a;
        int i6 = 0;
        yc8 yc8Var4 = null;
        jm1 jm1Var = jm1.X;
        if (i5 == 0) {
            x32.R(objJ);
            Map map = ab9.a;
            g76 g76Var = new g76("track", ab9.q(yc8Var3.a));
            g76 g76Var2 = new g76("artist", yc8Var3.a());
            String str2 = yc8Var3.c;
            if (str2 == null || rp8.e0(str2)) {
                str2 = null;
            }
            g76 g76Var3 = new g76("album", str2);
            Integer num = yc8Var3.d;
            if (num != null) {
                if (num.intValue() <= 0) {
                    num = null;
                }
                String strValueOf = num != null ? String.valueOf(num.intValue()) : null;
                String strK = zr8.k("https://lyrics-api.binimum.org/", g76Var, g76Var2, g76Var3, new g76("duration", strValueOf));
                wb0Var2.h0 = yc8Var3;
                i2 = i;
                wb0Var2.m0 = i2 == true ? (byte) 1 : (byte) 0;
                wb0Var2.p0 = 1;
                objJ = ya4.J(ya4Var, strK, null, 0L, wb0Var2, 126);
                if (objJ == jm1Var) {
                    return jm1Var;
                }
            }
            String strK2 = zr8.k("https://lyrics-api.binimum.org/", g76Var, g76Var2, g76Var3, new g76("duration", strValueOf));
            wb0Var2.h0 = yc8Var3;
            i2 = i;
            wb0Var2.m0 = i2 == true ? (byte) 1 : (byte) 0;
            wb0Var2.p0 = 1;
            objJ = ya4.J(ya4Var, strK2, null, 0L, wb0Var2, 126);
            if (objJ == jm1Var) {
            }
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byte b2 = wb0Var2.m0;
                ub0 ub0Var2 = wb0Var2.l0;
                Iterator it2 = wb0Var2.k0;
                String str3 = wb0Var2.j0;
                ArrayList arrayList3 = wb0Var2.i0;
                x32.R(objJ);
                ub0 ub0Var3 = ub0Var2;
                String str4 = str3;
                int i7 = 0;
                ArrayList arrayList4 = arrayList3;
                Iterator it3 = it2;
                wb0 wb0Var3 = wb0Var2;
                jm1 jm1Var2 = jm1Var;
                ya4 ya4Var2 = ya4Var;
                yc8 yc8Var5 = null;
                byte b3 = b2;
                rg3 rg3Var = (rg3) objJ;
                if (rg3Var instanceof qg3) {
                    yc8Var2 = yc8Var5;
                    if (rg3Var instanceof og3) {
                        str = ((og3) rg3Var).a;
                        wb0 wb0Var4 = wb0Var3;
                        jm1Var = jm1Var2;
                        wb0Var2 = wb0Var4;
                        yc8Var4 = yc8Var2;
                        it = it3;
                        ya4Var = ya4Var2;
                        arrayList = arrayList4;
                        i6 = i7;
                        b = b3;
                        if (it.hasNext()) {
                            ub0 ub0Var4 = (ub0) it.next();
                            if (arrayList.size() < b) {
                                i7 = i6;
                                String str5 = ub0Var4.e;
                                wb0Var2.h0 = yc8Var4;
                                wb0Var2.i0 = arrayList;
                                wb0Var2.j0 = str;
                                wb0Var2.k0 = it;
                                wb0Var2.l0 = ub0Var4;
                                wb0Var2.m0 = b;
                                wb0Var2.p0 = 2;
                                ya4Var2 = ya4Var;
                                yc8Var5 = yc8Var4;
                                jm1 jm1Var3 = jm1Var;
                                wb0Var3 = wb0Var2;
                                jm1Var2 = jm1Var3;
                                Object objJ2 = ya4.J(ya4Var2, str5, null, 0L, wb0Var3, 126);
                                if (objJ2 == jm1Var2) {
                                    return jm1Var2;
                                }
                                str4 = str;
                                objJ = objJ2;
                                arrayList4 = arrayList;
                                it3 = it;
                                ub0Var3 = ub0Var4;
                                b3 = b;
                                rg3 rg3Var2 = (rg3) objJ;
                                if (rg3Var2 instanceof qg3) {
                                }
                            }
                        }
                        int i8 = i6;
                        if (!arrayList.isEmpty() && str != null) {
                            return new ce8(str);
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        i3 = i8;
                        while (i3 < size) {
                            Object obj = arrayList.get(i3);
                            i3++;
                            if (!((ht0) obj).b.c()) {
                                arrayList2.add(obj);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            return new ae8(arrayList2);
                        }
                        return be8.a;
                    }
                    if (!(rg3Var2 instanceof pg3)) {
                        k91.d();
                        return yc8Var2;
                    }
                } else {
                    Map map2 = rg9.a;
                    wg9 wg9VarD = rg9.d(((qg3) rg3Var2).b);
                    if (wg9VarD != null) {
                        b15 b15Var = wg9VarD.a;
                        if (!b15Var.c()) {
                            String str6 = ub0Var3.a;
                            String str7 = ub0Var3.b;
                            yc8Var2 = yc8Var5;
                            Long l = ub0Var3.d;
                            if (l == null) {
                                l = wg9VarD.b;
                            }
                            arrayList4.add(new ht0(this.c, b15Var, str6, str7, l, false, false, ub0Var3.c, 96));
                        }
                    }
                    yc8Var2 = yc8Var5;
                }
                wb0 wb0Var5 = wb0Var3;
                jm1Var = jm1Var2;
                wb0Var2 = wb0Var5;
                yc8Var4 = yc8Var2;
                str = str4;
                it = it3;
                ya4Var = ya4Var2;
                arrayList = arrayList4;
                i6 = i7;
                b = b3;
                if (it.hasNext()) {
                }
                int i82 = i6;
                if (!arrayList.isEmpty()) {
                }
                arrayList2 = new ArrayList();
                size = arrayList.size();
                i3 = i82;
                while (i3 < size) {
                }
                if (!arrayList2.isEmpty()) {
                }
                return be8.a;
            }
            byte b4 = wb0Var2.m0;
            yc8 yc8Var6 = wb0Var2.h0;
            x32.R(objJ);
            i2 = b4;
            yc8Var3 = yc8Var6;
        }
        rg3 rg3Var3 = (rg3) objJ;
        if (!(rg3Var3 instanceof qg3)) {
            return k02.m(rg3Var3);
        }
        String str8 = ((qg3) rg3Var3).b;
        yc8Var3.getClass();
        List<h34> listA = zr8.a(zr8.f(zr8.g(str8), "results"));
        ArrayList arrayList5 = new ArrayList();
        for (h34 h34Var : listA) {
            String strI2 = zr8.i(zr8.f(h34Var, "track_name"));
            if (strI2 != null && (strI = zr8.i(zr8.f(h34Var, "lyricsUrl"))) != null) {
                String str9 = zp8.N(strI, "https://", false) ? strI : null;
                if (str9 == null || tt3.o0(zr8.i(zr8.f(h34Var, "timing_type")), "none")) {
                    ub0Var = null;
                } else {
                    Double dC = zr8.c(zr8.f(h34Var, "duration"));
                    ub0Var = new ub0(dC != null ? Long.valueOf((long) (dC.doubleValue() * 1000.0d)) : null, strI2, zr8.i(zr8.f(h34Var, "artist_name")), zr8.i(zr8.f(h34Var, "album_name")), str9);
                }
            }
            if (ub0Var != null) {
                arrayList5.add(ub0Var);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int size2 = arrayList5.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList5.get(i9);
            i9++;
            ub0 ub0Var5 = (ub0) obj2;
            Map map3 = ab9.a;
            if (ab9.b(yc8Var3, ub0Var5.a, ub0Var5.b).a == ya9.X && !zr8.j(yc8Var3, ub0Var5.d, this.b)) {
                arrayList6.add(obj2);
            }
        }
        List listK1 = i81.k1(arrayList6, new vb0(yc8Var3, (byte) 0));
        if (!listK1.isEmpty()) {
            ArrayList arrayList7 = new ArrayList();
            it = listK1.iterator();
            arrayList = arrayList7;
            b = i2;
            str = null;
            if (it.hasNext()) {
            }
            int i822 = i6;
            if (!arrayList.isEmpty()) {
            }
            arrayList2 = new ArrayList();
            size = arrayList.size();
            i3 = i822;
            while (i3 < size) {
            }
            if (!arrayList2.isEmpty()) {
            }
        }
        return be8.a;
    }

    @Override // defpackage.o45
    public final fe8 getId() {
        return this.c;
    }
}
