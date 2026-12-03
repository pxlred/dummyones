package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.view.textclassifier.TextClassification;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ s4(dj1 dj1Var, yj9 yj9Var, t14 t14Var, cr7 cr7Var) {
        this.X = (byte) 12;
        this.Y = dj1Var;
        this.Z = t14Var;
        this.h0 = cr7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Throwable {
        it0 it0Var;
        qd9 qd9Var;
        byte b = this.X;
        byte b2 = 23;
        byte b3 = 6;
        byte b4 = 7;
        byte b5 = 2;
        boolean z = false;
        int i = 0;
        boolean zBooleanValue = false;
        c = 0;
        char c = 0;
        z = false;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        char c5 = 1;
        char c6 = 1;
        char c7 = 1;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.h0;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (b) {
            case 0:
                bi4 bi4Var = (bi4) obj4;
                u uVar = new u(obj3, (byte) (c3 == true ? 1 : 0));
                bi4Var.g().a(uVar);
                return new d0(obj2, (Object) bi4Var, (Object) uVar, (byte) (c2 == true ? 1 : 0));
            case 1:
                final List list = (List) obj4;
                final List list2 = (List) obj3;
                final wp7 wp7Var = (wp7) obj2;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                final byte b6 = 1;
                lb4.b0(lb4Var, null, new ce1(-526246141, true, new k8(wp7Var, z ? (byte) 1 : (byte) 0)), 3);
                if (!list.isEmpty()) {
                    lb4.b0(lb4Var, null, l80.h, 3);
                    int size = list.size();
                    final byte b7 = z ? (byte) 1 : (byte) 0;
                    lb4.d0(lb4Var, size, null, new ce1(1291428711, true, new y13() { // from class: l8
                        @Override // defpackage.y13
                        public final Object j(Object obj5, Object obj6, Object obj7, Object obj8) {
                            byte b8 = b7;
                            dj9 dj9Var2 = dj9.a;
                            wp7 wp7Var2 = wp7Var;
                            List list3 = list;
                            switch (b8) {
                                case 0:
                                    int iIntValue = ((Integer) obj6).intValue();
                                    lf1 lf1Var = (lf1) obj7;
                                    int iIntValue2 = ((Integer) obj8).intValue();
                                    ((o94) obj5).getClass();
                                    if ((iIntValue2 & 48) == 0) {
                                        iIntValue2 |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                                    }
                                    b33 b33Var = (b33) lf1Var;
                                    if (!b33Var.S(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                        b33Var.V();
                                        break;
                                    } else {
                                        nc1.d((sp5) list3.get(iIntValue), wp7Var2.c, null, false, b33Var, 0, 12);
                                        break;
                                    }
                                default:
                                    int iIntValue3 = ((Integer) obj6).intValue();
                                    lf1 lf1Var2 = (lf1) obj7;
                                    int iIntValue4 = ((Integer) obj8).intValue();
                                    ((o94) obj5).getClass();
                                    if ((iIntValue4 & 48) == 0) {
                                        iIntValue4 |= ((b33) lf1Var2).e(iIntValue3) ? 32 : 16;
                                    }
                                    b33 b33Var2 = (b33) lf1Var2;
                                    if (!b33Var2.S(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                                        b33Var2.V();
                                        break;
                                    } else {
                                        nc1.d((sp5) list3.get(iIntValue3), wp7Var2.c, null, false, b33Var2, 0, 12);
                                        break;
                                    }
                            }
                            return dj9Var2;
                        }
                    }), 6);
                }
                if (!list2.isEmpty()) {
                    lb4.b0(lb4Var, null, l80.i, 3);
                    lb4.d0(lb4Var, list2.size(), null, new ce1(-1179919074, true, new y13() { // from class: l8
                        @Override // defpackage.y13
                        public final Object j(Object obj5, Object obj6, Object obj7, Object obj8) {
                            byte b8 = b6;
                            dj9 dj9Var2 = dj9.a;
                            wp7 wp7Var2 = wp7Var;
                            List list3 = list2;
                            switch (b8) {
                                case 0:
                                    int iIntValue = ((Integer) obj6).intValue();
                                    lf1 lf1Var = (lf1) obj7;
                                    int iIntValue2 = ((Integer) obj8).intValue();
                                    ((o94) obj5).getClass();
                                    if ((iIntValue2 & 48) == 0) {
                                        iIntValue2 |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                                    }
                                    b33 b33Var = (b33) lf1Var;
                                    if (!b33Var.S(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                        b33Var.V();
                                        break;
                                    } else {
                                        nc1.d((sp5) list3.get(iIntValue), wp7Var2.c, null, false, b33Var, 0, 12);
                                        break;
                                    }
                                default:
                                    int iIntValue3 = ((Integer) obj6).intValue();
                                    lf1 lf1Var2 = (lf1) obj7;
                                    int iIntValue4 = ((Integer) obj8).intValue();
                                    ((o94) obj5).getClass();
                                    if ((iIntValue4 & 48) == 0) {
                                        iIntValue4 |= ((b33) lf1Var2).e(iIntValue3) ? 32 : 16;
                                    }
                                    b33 b33Var2 = (b33) lf1Var2;
                                    if (!b33Var2.S(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                                        b33Var2.V();
                                        break;
                                    } else {
                                        nc1.d((sp5) list3.get(iIntValue3), wp7Var2.c, null, false, b33Var2, 0, 12);
                                        break;
                                    }
                            }
                            return dj9Var2;
                        }
                    }), 6);
                }
                return dj9Var;
            case 2:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                px1 px1Var = w32.a;
                rr5.Y((im1) obj4, mw1.Z, null, new m0((Context) obj3, (qp5) obj2, zBooleanValue2, (ek1) null), 2);
                return dj9Var;
            case 3:
                du9 du9Var = (du9) obj4;
                p74 p74Var = (p74) obj3;
                du9 du9Var2 = (du9) obj2;
                it0 it0VarZ = ((n92) obj).H0().z();
                if (du9Var.i0.getVisibility() != 8) {
                    du9Var.F0 = true;
                    p46 p46Var = p74Var.r0;
                    rg rgVar = p46Var instanceof rg ? (rg) p46Var : null;
                    if (rgVar != null) {
                        Canvas canvasB = xf.b(it0VarZ);
                        if (rgVar.V0 != null) {
                            du9Var2.draw(canvasB);
                        }
                    }
                    du9Var.F0 = false;
                }
                return dj9Var;
            case 4:
                return new d0((r98) obj4, obj3, (pn) obj2, b5);
            case 5:
                List list3 = (List) obj4;
                p84 p84Var = (p84) obj;
                p84Var.getClass();
                p84.a0(p84Var, null, new gk((byte) 27), new ce1(-933793435, true, new ew(list3, z ? (byte) 1 : (byte) 0)), 5);
                p84Var.b0(list3.size(), new z8(new n(b2), list3, (byte) 7), null, new b9(list3, (byte) 3), new ce1(-1942245546, true, new lw(list3, (wp7) obj3, (Context) obj2, z ? (byte) 1 : (byte) 0)));
                return dj9Var;
            case 6:
                Context context = (Context) obj4;
                bq bqVar = (bq) obj3;
                zq5 zq5Var = (zq5) obj2;
                Uri uri = (Uri) obj;
                if (uri != null) {
                    e86 e86Var = v10.a;
                    r4 r4Var = new r4(uri, zq5Var, (byte) 12);
                    context.getClass();
                    bqVar.getClass();
                    if (tt3.o0(v10.c(), p10.a)) {
                        v10.e(n10.a);
                        rr5.Y(bqVar.b, null, null, new re(context, uri, bqVar, r4Var, (ek1) null), 3);
                    }
                }
                return dj9Var;
            case 7:
                h13 h13Var = (h13) obj3;
                zq5 zq5Var2 = (zq5) obj2;
                h69 h69Var = (h69) obj;
                ((zq5) obj4).setValue(h69Var);
                boolean zO0 = tt3.o0((String) zq5Var2.getValue(), h69Var.a.Y);
                cp cpVar = h69Var.a;
                zq5Var2.setValue(cpVar.Y);
                if (!zO0) {
                    h13Var.b(cpVar.Y);
                }
                return dj9Var;
            case 8:
                ((h13) ((zq5) obj3).getValue()).b((ks0) obj4);
                return new p60((zq5) obj2, (byte) 1);
            case 9:
                ((fv9) obj).b = new is0((ot8) obj4, (zq5) obj3, (zq5) obj2, (ek1) null);
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                yy2 yy2Var = (yy2) obj3;
                yc7 yc7Var = (yc7) obj2;
                c15 c15Var = (c15) obj;
                c15Var.getClass();
                Integer num = (Integer) ((HashMap) obj4).get(c15Var.a);
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (c15Var.f && (c15Var.c != null || c15Var.d != null)) {
                        z = true;
                    }
                    if (z || c15Var.e != 0 || !c15Var.k) {
                        yy2Var.x(new u41(iIntValue, c15Var, z), "lyrics");
                        yc7Var.X++;
                    }
                }
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                List list4 = ((m38) obj4).b;
                lb4Var2.c0(list4.size(), null, new b9(list4, (byte) 7), new ce1(802480018, true, new jc1(list4, (ny3) obj3, (ArrayList) obj2, z ? (byte) 1 : (byte) 0)));
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                dj1 dj1Var = (dj1) obj4;
                t14 t14Var = (t14) obj3;
                cr7 cr7Var = (cr7) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                f = dj1Var.u0 ? 1.0f : -1.0f;
                er7 er7Var = dj1Var.t0;
                long jF = er7Var.f(er7Var.i(f * fFloatValue));
                er7 er7Var2 = cr7Var.a;
                float fH = er7Var.h(er7Var.f(er7Var2.d(er7Var2.k, jF, 1))) * f;
                if (Math.abs(fH) < Math.abs(fFloatValue)) {
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + fH + " < " + fFloatValue + ")");
                    cancellationException.initCause(null);
                    t14Var.j(cancellationException);
                }
                return dj9Var;
            case 13:
                ((r02) obj).getClass();
                return new ms3(k75.m0(((Number) ((pj8) obj2).getValue()).floatValue() * ((r02) obj4).D0((48.0f - ((d72) ((pj8) obj3).getValue()).X) + 0.0f)) << 32);
            case 14:
                rc4 rc4Var = (rc4) obj4;
                h69 h69Var2 = (h69) obj3;
                gy5 gy5Var = (gy5) obj2;
                n92 n92Var = (n92) obj;
                d79 d79VarD = rc4Var.d();
                if (d79VarD == null) {
                    return dj9Var;
                }
                it0 it0VarZ2 = n92Var.H0().z();
                long j = ((q79) rc4Var.A.getValue()).a;
                long j2 = ((q79) rc4Var.B.getValue()).a;
                c79 c79Var = d79VarD.a;
                oo5 oo5Var = c79Var.b;
                b79 b79Var = c79Var.a;
                cd9 cd9Var = rc4Var.y;
                long j3 = rc4Var.z;
                if (!q79.c(j)) {
                    cd9Var.t(j3);
                    int iN = gy5Var.n(q79.f(j));
                    int iN2 = gy5Var.n(q79.e(j));
                    if (iN != iN2) {
                        it0VarZ2.b(c79Var.k(iN, iN2), cd9Var);
                    }
                } else if (!q79.c(j2)) {
                    long jB = b79Var.b.b();
                    p81 p81Var = new p81(jB);
                    if (jB == 16) {
                        p81Var = null;
                    }
                    long j4 = p81Var != null ? p81Var.a : -72057594037927936L;
                    cd9Var.t(p81.c(j4, p81.d(j4) * 0.2f));
                    int iN3 = gy5Var.n(q79.f(j2));
                    int iN4 = gy5Var.n(q79.e(j2));
                    if (iN3 != iN4) {
                        it0VarZ2.b(c79Var.k(iN3, iN4), cd9Var);
                    }
                } else if (!q79.c(h69Var2.b)) {
                    cd9Var.t(j3);
                    long j5 = h69Var2.b;
                    int iN5 = gy5Var.n(q79.f(j5));
                    int iN6 = gy5Var.n(q79.e(j5));
                    if (iN5 != iN6) {
                        it0VarZ2.b(c79Var.k(iN5, iN6), cd9Var);
                    }
                }
                if (c79Var.e() && b79Var.f != 3) {
                    c = 1;
                }
                if (c != 0) {
                    long j6 = c79Var.c;
                    qc7 qc7VarK = n62.k(0L, (Float.floatToRawIntBits((int) (j6 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j6 >> 32)) << 32));
                    it0VarZ2.i();
                    it0.r(it0VarZ2, qc7VarK);
                }
                ke8 ke8Var = b79Var.b.a;
                l49 l49Var = ke8Var.m;
                l69 l69Var = ke8Var.a;
                if (l49Var == null) {
                    l49Var = l49.b;
                }
                l49 l49Var2 = l49Var;
                g08 g08Var = ke8Var.n;
                if (g08Var == null) {
                    g08Var = g08.d;
                }
                g08 g08Var2 = g08Var;
                o92 o92Var = ke8Var.p;
                if (o92Var == null) {
                    o92Var = lp2.a;
                }
                o92 o92Var2 = o92Var;
                try {
                    nf0 nf0VarB = l69Var.b();
                    k69 k69Var = k69.a;
                    try {
                        if (nf0VarB != null) {
                            it0Var = it0VarZ2;
                            k75.I(oo5Var, it0Var, nf0VarB, l69Var != k69Var ? l69Var.u() : 1.0f, g08Var2, l49Var2, o92Var2);
                        } else {
                            it0Var = it0VarZ2;
                            oo5Var.i(it0Var, l69Var != k69Var ? l69Var.a() : -72057594037927936L, g08Var2, l49Var2, o92Var2);
                        }
                        if (c == 0) {
                            return dj9Var;
                        }
                        it0Var.q();
                        return dj9Var;
                    } catch (Throwable th) {
                        th = th;
                        if (c != 0) {
                            it0VarZ2.q();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
            case 15:
                qp1 qp1Var = (qp1) obj3;
                qp1 qp1Var2 = (qp1) obj2;
                float fFloatValue2 = ((Number) ((um) obj).e()).floatValue();
                float f = qp1Var.a;
                float fB = wl1.b(qp1Var2.a, f, fFloatValue2, f);
                float f2 = qp1Var.b;
                float fB2 = wl1.b(qp1Var2.b, f2, fFloatValue2, f2);
                float f3 = qp1Var.c;
                ((sp1) obj4).c.setValue(new qp1(fB, fB2, wl1.b(qp1Var2.c, f3, fFloatValue2, f3)));
                return dj9Var;
            case 16:
                xc7 xc7Var = (xc7) obj4;
                po poVar = (po) obj;
                float fFloatValue3 = ((Number) poVar.e.getValue()).floatValue() - xc7Var.X;
                float fA = ((ar7) obj3).a(fFloatValue3);
                xc7Var.X = ((Number) poVar.e.getValue()).floatValue();
                ((xc7) obj2).X = ((Number) poVar.a.b.b(poVar.f)).floatValue();
                if (Math.abs(fFloatValue3 - fA) > 0.5f) {
                    poVar.a();
                }
                return dj9Var;
            case 17:
                Context context2 = (Context) obj3;
                h49 h49Var = (h49) obj2;
                wj1 wj1Var = (wj1) obj;
                List list5 = ((v39) obj4).a;
                int size2 = list5.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    u39 u39Var = (u39) list5.get(i2);
                    if (u39Var instanceof c49) {
                        c49 c49Var = (c49) u39Var;
                        wj1.b(wj1Var, new w0(c49Var, (byte) 10), c49Var.c == 0 ? null : new ce1(-1930700965, true, new dy1(c49Var, z ? (byte) 1 : (byte) 0)), new by1(c49Var, h49Var, c5 == true ? 1 : 0), 6);
                    } else if (u39Var instanceof i49) {
                        if (Build.VERSION.SDK_INT >= 28) {
                            i49 i49Var = (i49) u39Var;
                            if (context2 != null) {
                                int i3 = i49Var.c;
                                TextClassification textClassification = i49Var.b;
                                Drawable drawable = i49Var.d;
                                if (i3 < 0) {
                                    wj1.b(wj1Var, new gk5(textClassification, b2), drawable != null ? new ce1(-1123224187, true, new b49(drawable, z ? (byte) 1 : (byte) 0)) : null, new w78(context2, textClassification, (byte) 14), 6);
                                } else {
                                    RemoteAction remoteAction = (RemoteAction) textClassification.getActions().get(i3);
                                    wj1.b(wj1Var, new gk5(remoteAction, (byte) 24), drawable != null ? new ce1(1106162332, true, new b49(drawable, c4 == true ? 1 : 0)) : null, new qg8((Object) remoteAction, (byte) 7), 6);
                                }
                            }
                        }
                    } else if (u39Var instanceof g49) {
                        wj1Var.a.add(eh9.b);
                    }
                }
                return dj9Var;
            case 18:
                qd9 qd9Var2 = (qd9) obj4;
                vf2 vf2Var = (vf2) obj3;
                zj2 zj2Var = (zj2) obj2;
                int iOrdinal = ((kf2) obj).ordinal();
                if (iOrdinal == 0) {
                    bp7 bp7Var = vf2Var.a.d;
                    if (bp7Var != null) {
                        qd9Var = new qd9(bp7Var.b);
                    } else {
                        bp7 bp7Var2 = zj2Var.a.d;
                        qd9Var = bp7Var2 != null ? new qd9(bp7Var2.b) : null;
                    }
                } else if (iOrdinal == 1) {
                    qd9Var = qd9Var2;
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        return null;
                    }
                    bp7 bp7Var3 = zj2Var.a.d;
                    qd9Var = new qd9(bp7Var3 != null ? bp7Var3.b : ut8.a(0.5f, 0.5f));
                }
                return new qd9(qd9Var != null ? qd9Var.a : ut8.a(0.5f, 0.5f));
            case 19:
                im1 im1Var = (im1) obj4;
                i88 i88Var = (i88) obj3;
                Context context3 = (Context) obj2;
                Uri uri2 = (Uri) obj;
                if (uri2 != null) {
                    rr5.Y(im1Var, null, null, new re(i88Var, context3, uri2, (ek1) null), 3);
                }
                return dj9Var;
            case 20:
                zu2 zu2Var = (zu2) obj2;
                h13 h13Var2 = (h13) obj3;
                sv2 sv2Var = (sv2) obj;
                if (!tt3.o0(sv2Var, (sv2) obj4)) {
                    if (tt3.o0(sv2Var, zu2Var.c)) {
                        qi0.p("Focus search landed at the root.");
                        return null;
                    }
                    zBooleanValue = ((Boolean) h13Var2.b(sv2Var)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 21:
                ej6 ej6Var = (ej6) obj4;
                ((k42) obj).getClass();
                by1 by1Var = new by1((HashMap) obj3, (zq5) obj2, (byte) 11);
                ej6Var.l = by1Var;
                return new e0(ej6Var, by1Var, b3);
            case 22:
                ei4 ei4Var = (ei4) obj4;
                zq5 zq5Var3 = (zq5) obj3;
                b86 b86Var = (b86) obj2;
                ((k42) obj).getClass();
                zq5Var3.setValue(Boolean.valueOf(ei4Var.i.compareTo(oh4.h0) >= 0));
                n43 n43Var = new n43(ei4Var, zq5Var3, b86Var, z ? (byte) 1 : (byte) 0);
                ei4Var.a(n43Var);
                return new e0((Object) ei4Var, (Object) n43Var, (byte) 7);
            case 23:
                Context context4 = (Context) obj2;
                k42 k42Var = (k42) obj;
                k42Var.getClass();
                v43 v43Var = new v43((PowerManager) obj4, (zq5) obj3);
                try {
                    context4.registerReceiver(v43Var, new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED"));
                } catch (Throwable unused) {
                }
                return new e0(k42Var, context4, v43Var);
            case 24:
                m52 m52Var = (m52) obj4;
                sj sjVar = (sj) obj3;
                na3 na3Var = (na3) obj2;
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                ((n85) n92Var2.H0().Y).J(1.0f, 1.0f);
                try {
                    it0 it0VarZ3 = n92Var2.H0().z();
                    it0VarZ3.i();
                    n62.t(it0VarZ3, m52Var, sjVar);
                    v62.K(it0VarZ3, m52Var, na3Var.v0);
                    it0VarZ3.q();
                    return dj9Var;
                } finally {
                    ((n85) n92Var2.H0().Y).J(-1.0f, -1.0f);
                }
            case 25:
                ArrayList arrayList = (ArrayList) obj4;
                ny3 ny3Var = (ny3) obj2;
                lb4 lb4Var3 = (lb4) obj;
                lb4Var3.getClass();
                lb4.b0(lb4Var3, "chips", new ce1(1951317322, true, new ib3((ce1) obj3, c6 == true ? 1 : 0)), 2);
                int size3 = arrayList.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj5 = arrayList.get(i4);
                    i4++;
                    int i5 = i + 1;
                    if (i < 0) {
                        r55.l0();
                        throw null;
                    }
                    g76 g76Var = (g76) obj5;
                    nb3 nb3Var = (nb3) g76Var.X;
                    List list6 = (List) g76Var.Y;
                    lb4.b0(lb4Var3, u06.k(i, "rh:"), new ce1(-877514873, true, new yf0(nb3Var, b4)), 2);
                    lb4.d0(lb4Var3, list6.size(), new oc(i, list6, b3), new ce1(-1284681200, true, new n71(list6, ny3Var, b5)), 4);
                    i = i5;
                    b4 = 7;
                }
                return dj9Var;
            case 26:
                List list7 = (List) obj4;
                v13 v13Var = (v13) obj3;
                ce1 ce1Var = (ce1) obj2;
                lb4 lb4Var4 = (lb4) obj;
                lb4Var4.getClass();
                lb4Var4.c0(list7.size(), v13Var != null ? new z8(v13Var, list7, (byte) 22) : null, new b9(list7, (byte) 15), new ce1(2039820996, true, new ji2(list7, ce1Var, c7 == true ? 1 : 0)));
                return dj9Var;
            case 27:
                v21 v21Var = (v21) obj4;
                g5a g5aVar = (g5a) obj3;
                String str = (String) obj2;
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                s22.b0(y34Var, "clientName", v21Var.a);
                s22.b0(y34Var, "clientVersion", v21Var.c);
                s22.b0(y34Var, "hl", g5aVar.a);
                s22.b0(y34Var, "gl", g5aVar.b);
                if (str != null) {
                    s22.b0(y34Var, "visitorData", str);
                }
                for (Map.Entry entry : v21Var.f.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof Number) {
                        s22.a0(y34Var, str2, (Number) value);
                    } else if (value instanceof Boolean) {
                        s22.Z(y34Var, str2, (Boolean) value);
                    } else {
                        s22.b0(y34Var, str2, value.toString());
                    }
                }
                return dj9Var;
            case 28:
                um umVar = (um) obj3;
                pd9 pd9Var = (pd9) obj2;
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                float fFloatValue4 = po6.a() ? 1.0f : (((Number) ((um) obj4).e()).floatValue() * 0.75f) + 0.25f;
                z63Var.q(fFloatValue4);
                z63Var.i(fFloatValue4);
                float fFloatValue5 = ((Number) umVar.e()).floatValue() * 1.4f;
                z63Var.m(fFloatValue5 <= 1.0f ? fFloatValue5 : 1.0f);
                z63Var.N0(ut8.a(pd9Var.a, pd9Var.b));
                return dj9Var;
            default:
                sj sjVar2 = (sj) obj4;
                ej4 ej4Var = (ej4) obj3;
                bq8 bq8Var = (bq8) obj2;
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                r74Var.d();
                eq eqVar = r74Var.X.Y;
                long jF2 = eqVar.F();
                eqVar.z().i();
                try {
                    ((n85) eqVar.Y).w(sjVar2);
                    n92.E0(r74Var, sjVar2, ej4Var, 0.0f, bq8Var, 0, 52);
                    return dj9Var;
                } finally {
                    wl1.t(eqVar, jF2);
                }
        }
    }

    public /* synthetic */ s4(sv2 sv2Var, zu2 zu2Var, h13 h13Var) {
        this.X = (byte) 20;
        this.Y = sv2Var;
        this.h0 = zu2Var;
        this.Z = h13Var;
    }

    public /* synthetic */ s4(h13 h13Var, zq5 zq5Var, zq5 zq5Var2) {
        this.X = (byte) 7;
        this.Z = h13Var;
        this.Y = zq5Var;
        this.h0 = zq5Var2;
    }

    public /* synthetic */ s4(xc7 xc7Var, ar7 ar7Var, xc7 xc7Var2, cw1 cw1Var) {
        this.X = (byte) 16;
        this.Y = xc7Var;
        this.Z = ar7Var;
        this.h0 = xc7Var2;
    }

    public /* synthetic */ s4(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }
}
