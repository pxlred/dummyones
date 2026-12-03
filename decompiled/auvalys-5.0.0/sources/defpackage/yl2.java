package defpackage;

import android.graphics.Camera;
import android.graphics.Canvas;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yl2 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ yl2(int i, String str, List list) {
        this.X = (byte) 1;
        this.h0 = str;
        this.Y = list;
        this.Z = i;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        zf1 zf1Var;
        long[] jArr;
        zf1 zf1Var2;
        long[] jArr2;
        int i;
        byte b = this.X;
        int i2 = 0;
        dj9 dj9Var = dj9.a;
        final int i3 = this.Z;
        Object obj2 = this.h0;
        Object obj3 = this.Y;
        switch (b) {
            case 0:
                final wp7 wp7Var = (wp7) obj2;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                for (zl5 zl5Var : (List) obj3) {
                    lb4.b0(lb4Var, u06.m("g:", zl5Var.a), new ce1(-147857516, true, new yf0((Object) zl5Var, (byte) 5)), 2);
                    final ArrayList arrayListC0 = i81.C0(zl5Var.b, i3);
                    lb4.d0(lb4Var, arrayListC0.size(), new x41((Object) zl5Var, (byte) 15), new ce1(197977003, true, new y13() { // from class: am2
                        @Override // defpackage.y13
                        public final Object j(Object obj4, Object obj5, Object obj6, Object obj7) {
                            o94 o94Var = (o94) obj4;
                            int iIntValue = ((Integer) obj5).intValue();
                            lf1 lf1Var = (lf1) obj6;
                            int iIntValue2 = ((Integer) obj7).intValue();
                            o94Var.getClass();
                            int i4 = (iIntValue2 & 6) == 0 ? (((b33) lf1Var).g(o94Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                            if ((iIntValue2 & 48) == 0) {
                                i4 |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                            }
                            b33 b33Var = (b33) lf1Var;
                            if (b33Var.S(i4 & 1, (i4 & 147) != 146)) {
                                ll5 ll5VarA = o94.a(o94Var, rr5.h0(il5.b, 14.0f, 0.0f, 2));
                                el7 el7VarA = cl7.a(rw.c, t.s0, b33Var, 0);
                                int iHashCode = Long.hashCode(b33Var.U);
                                sb6 sb6VarM = b33Var.m();
                                ll5 ll5VarB = bi1.B(b33Var, ll5VarA);
                                ff1.l.getClass();
                                b33Var.e0();
                                if (b33Var.T) {
                                    b33Var.l(p74.W0);
                                } else {
                                    b33Var.n0();
                                }
                                nl8.B(b33Var, t.O0, el7VarA);
                                nl8.B(b33Var, t.N0, sb6VarM);
                                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                                nl8.y(b33Var);
                                nl8.B(b33Var, t.M0, ll5VarB);
                                b33Var.b0(325593868);
                                ArrayList arrayList = arrayListC0;
                                Iterator it = ((List) arrayList.get(iIntValue)).iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    ul5 ul5Var = (ul5) it.next();
                                    String str = ul5Var.a;
                                    if (1.0f <= 0.0d) {
                                        eq3.a("invalid weight; must be greater than zero");
                                    }
                                    ll5 ll5VarF0 = rr5.f0(new e84(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 6.0f);
                                    boolean zI = b33Var.i(ul5Var);
                                    wp7 wp7Var2 = wp7Var;
                                    boolean zI2 = zI | b33Var.i(wp7Var2);
                                    Object objP = b33Var.P();
                                    if (zI2 || objP == kf1.a) {
                                        objP = new by1(ul5Var, wp7Var2, (byte) 6);
                                        b33Var.k0(objP);
                                    }
                                    a52.i(0, b33Var, (f13) objP, ll5VarF0, str);
                                }
                                b33Var.q(false);
                                b33Var.b0(325604933);
                                int size = i3 - ((List) arrayList.get(iIntValue)).size();
                                for (int i5 = 0; i5 < size; i5++) {
                                    if (1.0f <= 0.0d) {
                                        eq3.a("invalid weight; must be greater than zero");
                                    }
                                    d6.j(b33Var, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                                }
                                b33Var.q(false);
                                b33Var.q(true);
                            } else {
                                b33Var.V();
                            }
                            return dj9.a;
                        }
                    }), 4);
                }
                return dj9Var;
            case 1:
                List list = (List) obj3;
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0((String) obj2);
                try {
                    Iterator it = list.iterator();
                    int i4 = 1;
                    while (it.hasNext()) {
                        rm7VarZ0.C(i4, (String) it.next());
                        i4++;
                    }
                    rm7VarZ0.g(i3 + 1, 100L);
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(new td7(rm7VarZ0.X(0), (int) rm7VarZ0.getLong(1)));
                    }
                    rm7VarZ0.close();
                    return arrayList;
                } catch (Throwable th) {
                    rm7VarZ0.close();
                    throw th;
                }
            case 2:
                ud6[] ud6VarArr = (ud6[]) obj3;
                int[] iArr = (int[]) obj2;
                td6 td6Var = (td6) obj;
                td6Var.getClass();
                for (int i5 = 0; i5 < i3; i5++) {
                    ud6 ud6Var = ud6VarArr[i5];
                    if (ud6Var != null) {
                        td6Var.x(ud6Var, 0, iArr[i5], 0.0f);
                    }
                }
                return dj9Var;
            case 3:
                return ((List) obj3).get(((Integer) obj).intValue()) + " " + (((((fr6) obj2).x[r0] / i3) / 100000) / 10.0d);
            case 4:
                fr6 fr6Var = (fr6) obj2;
                Canvas canvas = (Canvas) obj;
                canvas.getClass();
                Camera camera = su0.a;
                su0.d(canvas, (vu0) obj3, fr6Var.n, ((Number) fr6Var.o.get(i3)).intValue(), fr6Var.m);
                return dj9Var;
            case 5:
                fp6 fp6Var = (fp6) obj;
                dd6 dd6VarA = dd6.a(fp6Var.h, 1.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f, 0.0f, null, false, null, 2016);
                lm5 lm5Var = fp6Var.o;
                List list2 = cp6.a;
                return fp6.a(fp6Var, null, null, null, null, null, null, 0.0f, dd6VarA, null, null, null, null, 0, (cs6) obj2, lm5.a(lm5Var, null, this.Z, cp6.e(lm5Var.c, true, ((lt9) obj3).e), 0, 0L, 25), 8063);
            case 6:
                zb7 zb7Var = (zb7) obj3;
                hq5 hq5Var = (hq5) obj2;
                zf1 zf1Var3 = (zf1) obj;
                if (zb7Var.e == i3 && tt3.o0(hq5Var, zb7Var.f) && (zf1Var3 instanceof fg1)) {
                    long[] jArr3 = hq5Var.a;
                    int length = jArr3.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j = jArr3[i6];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i7 = 8;
                                int i8 = 8 - ((~(i6 - length)) >>> 31);
                                int i9 = i2;
                                while (i9 < i8) {
                                    if ((255 & j) < 128) {
                                        int i10 = (i6 << 3) + i9;
                                        Object obj4 = hq5Var.b[i10];
                                        boolean z = hq5Var.c[i10] != i3;
                                        if (z) {
                                            i = i7;
                                            fg1 fg1Var = (fg1) zf1Var3;
                                            zf1Var2 = zf1Var3;
                                            tq5 tq5Var = fg1Var.k0;
                                            q42.T(tq5Var, obj4, zb7Var);
                                            jArr2 = jArr3;
                                            if (obj4 instanceof j12) {
                                                j12 j12Var = (j12) obj4;
                                                if (!tq5Var.c(j12Var)) {
                                                    q42.U(fg1Var.n0, j12Var);
                                                }
                                                tq5 tq5Var2 = zb7Var.g;
                                                if (tq5Var2 != null) {
                                                    tq5Var2.k(obj4);
                                                }
                                            }
                                        } else {
                                            zf1Var2 = zf1Var3;
                                            jArr2 = jArr3;
                                            i = i7;
                                        }
                                        if (z) {
                                            hq5Var.f(i10);
                                        }
                                    } else {
                                        zf1Var2 = zf1Var3;
                                        jArr2 = jArr3;
                                        i = i7;
                                    }
                                    j >>= i;
                                    i9++;
                                    i7 = i;
                                    zf1Var3 = zf1Var2;
                                    jArr3 = jArr2;
                                }
                                zf1Var = zf1Var3;
                                jArr = jArr3;
                                if (i8 == i7) {
                                }
                            } else {
                                zf1Var = zf1Var3;
                                jArr = jArr3;
                            }
                            if (i6 != length) {
                                i6++;
                                zf1Var3 = zf1Var;
                                jArr3 = jArr;
                                i2 = 0;
                            }
                        }
                    }
                }
                return dj9Var;
            case 7:
                iq7 iq7Var = (iq7) obj3;
                ud6 ud6Var2 = (ud6) obj2;
                td6 td6Var2 = (td6) obj;
                int iH = iq7Var.s0.a.h();
                if (iH < 0) {
                    iH = 0;
                }
                if (iH <= i3) {
                    i3 = iH;
                }
                int i11 = -i3;
                boolean z2 = iq7Var.t0;
                int i12 = z2 ? 0 : i11;
                int i13 = z2 ? i11 : 0;
                td6Var2.X = true;
                td6.D(td6Var2, ud6Var2, i12, i13, null, 12);
                td6Var2.X = false;
                return dj9Var;
            default:
                up9 up9Var = (up9) obj3;
                ud6 ud6Var3 = (ud6) obj2;
                td6 td6Var3 = (td6) obj;
                int i14 = up9Var.c;
                t59 t59Var = up9Var.b;
                wd9 wd9Var = up9Var.d;
                d79 d79Var = (d79) up9Var.e.a();
                t59Var.a(q26.X, ym8.m(td6Var3, i14, wd9Var, d79Var != null ? d79Var.a : null, false, ud6Var3.X), i3, ud6Var3.Y);
                td6.C(td6Var3, ud6Var3, 0, Math.round(-t59Var.a.h()));
                return dj9Var;
        }
    }

    public /* synthetic */ yl2(int i, Object obj, Object obj2, byte b) {
        this.X = b;
        this.Z = i;
        this.Y = obj;
        this.h0 = obj2;
    }

    public /* synthetic */ yl2(Object obj, int i, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = i;
        this.h0 = obj2;
    }

    public /* synthetic */ yl2(Object obj, Object obj2, int i, byte b) {
        this.X = b;
        this.Y = obj;
        this.h0 = obj2;
        this.Z = i;
    }
}
