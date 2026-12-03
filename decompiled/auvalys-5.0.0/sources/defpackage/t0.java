package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t0 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ t0(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0414  */
    /* JADX WARN: Type inference failed for: r3v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r3v27, types: [java.lang.Object, r98] */
    /* JADX WARN: Type inference failed for: r3v69 */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        ad0 ad0Var;
        int i;
        boolean z;
        nf0 nf0Var;
        lt0 lt0Var;
        eq eqVar;
        float f;
        float f2;
        long jF;
        String strA;
        byte b = this.X;
        byte b2 = 4;
        byte b3 = 5;
        byte b4 = 1;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                return obj == ((u0) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                tb6 tb6Var = (tb6) obj2;
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object key = entry.getKey();
                StringBuilder sb = new StringBuilder(key == tb6Var ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry.getValue();
                sb.append(value != tb6Var ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 2:
                qa qaVar = (qa) obj2;
                t39 t39Var = (t39) obj;
                v13 v13Var = qaVar.u0;
                Context context = (Context) qaVar.w0.getValue();
                if (context == null) {
                    context = (Context) dt1.M(qaVar, ch.b);
                }
                v13Var.l(t39Var, context);
                return dj9Var;
            case 3:
                qp5 qp5Var = (qp5) obj2;
                String str = qp5Var.a;
                List<qp5> list = (List) obj;
                list.getClass();
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (tt3.o0(((qp5) it.next()).a, str)) {
                            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                            for (qp5 qp5Var2 : list) {
                                if (tt3.o0(qp5Var2.a, str)) {
                                    qp5Var2 = qp5Var;
                                }
                                arrayList.add(qp5Var2);
                            }
                            return arrayList;
                        }
                    }
                }
                return i81.a1(qp5Var, list);
            case 4:
                q74 q74Var = (q74) obj2;
                vd vdVar = (vd) obj;
                if (vdVar.G() != Integer.MAX_VALUE) {
                    if (vdVar.d().b) {
                        vdVar.f0();
                    }
                    for (Map.Entry entry2 : vdVar.d().i.entrySet()) {
                        q74Var.a((rd) entry2.getKey(), ((Number) entry2.getValue()).intValue(), vdVar.u());
                    }
                    yv5 yv5Var = vdVar.u().A0;
                    yv5Var.getClass();
                    while (!yv5Var.equals(q74Var.a.u())) {
                        for (rd rdVar : q74Var.b(yv5Var).keySet()) {
                            q74Var.a(rdVar, q74Var.c(yv5Var, rdVar), yv5Var);
                        }
                        yv5Var = yv5Var.A0;
                        yv5Var.getClass();
                    }
                }
                return dj9Var;
            case 5:
                return Boolean.valueOf(((sv2) obj).y1(((du2) obj2).a));
            case 6:
                gz4 gz4Var = (gz4) obj;
                rg rgVar = ((lg) obj2).t0;
                or3 insetsListener = rgVar.getInsetsListener();
                b86 b86Var = insetsListener != null ? insetsListener.l0 : null;
                if (b86Var != null && b86Var.h() > 0) {
                    yp5 yp5Var = j0a.a;
                    gz4Var.Y = true;
                    iz4 iz4Var = gz4Var.j0;
                    x64 x64VarA1 = iz4Var.a1();
                    if (ms3.b(gz4Var.Z, 9223372034707292159L)) {
                        gz4Var.Z = t32.I(x64VarA1.R(0L));
                        gz4Var.h0 = x64VarA1.D();
                    }
                    iz4Var.f1().K0.b();
                    long jD = x64VarA1.D();
                    or3 insetsListener2 = rgVar.getInsetsListener();
                    tq5 tq5Var = insetsListener2 != null ? insetsListener2.k0 : null;
                    tq5Var.getClass();
                    int i2 = (int) (jD >> 32);
                    int i3 = (int) (jD & 4294967295L);
                    for (h0a h0aVar : j0a.b) {
                        Object objG = tq5Var.g(h0aVar);
                        objG.getClass();
                        a1a a1aVar = (a1a) objG;
                        j0a.a(gz4Var, ((i0a) h0aVar).c, a1aVar.h, i2, i3);
                        if (((Boolean) a1aVar.b.getValue()).booleanValue()) {
                            j0a.a(gz4Var, a1aVar.f, a1aVar.j, i2, i3);
                            j0a.a(gz4Var, a1aVar.g, a1aVar.k, i2, i3);
                        }
                        j0a.a(gz4Var, ((i0a) h0aVar).d, a1aVar.i, i2, i3);
                    }
                    or3 insetsListener3 = rgVar.getInsetsListener();
                    lq5 lq5Var = insetsListener3 != null ? insetsListener3.m0 : null;
                    lq5Var.getClass();
                    if (lq5Var.j()) {
                        or3 insetsListener4 = rgVar.getInsetsListener();
                         = insetsListener4 != null ? insetsListener4.n0 : 0;
                        getClass();
                        Object[] objArr = lq5Var.a;
                        int i4 = lq5Var.b;
                        for (int i5 = 0; i5 < i4; i5++) {
                            Rect rect = (Rect) ((zq5) objArr[i5]).getValue();
                            mq3 mq3Var = (mq3) get(i5);
                            float f3 = rect.left;
                            float f4 = rect.top;
                            float f5 = rect.right;
                            float f6 = rect.bottom;
                            gz4Var.d(mq3Var.b(), f3);
                            gz4Var.d(mq3Var.d(), f4);
                            gz4Var.d(mq3Var.c(), f5);
                            gz4Var.d(mq3Var.a(), f6);
                        }
                    }
                }
                return dj9Var;
            case 7:
                return Boolean.valueOf(((ks3) obj2).a(((qw7) obj).f));
            case 8:
                ((ww7) obj).a(iv7.a, new hv7(m83.X, ((iy5) obj2).a(), gv7.Y, true));
                return dj9Var;
            case 9:
                ((p74) obj2).a0((r02) obj);
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                ((a08) obj2).a(n92Var, 1.0f);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                ((fa0) obj2).B0.i(((Number) ((um) obj).e()).floatValue() % 1.0f);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new ca((qa0) obj2, b2);
            case 13:
                pd0 pd0Var = (pd0) obj2;
                ni0 ni0Var = (ni0) obj;
                if (ni0Var.a() * pd0Var.v0 < 0.0f || f68.b(ni0Var.X.b()) <= 0.0f) {
                    return ni0Var.j(new w10((byte) 20));
                }
                final float fMin = Math.min(d72.b(pd0Var.v0, 0.0f) ? 1.0f : (float) Math.ceil(ni0Var.a() * pd0Var.v0), (float) Math.ceil(f68.b(ni0Var.X.b()) / 2.0f));
                final float f7 = fMin / 2.0f;
                final long jFloatToRawIntBits = (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(f7) & 4294967295L);
                final long jFloatToRawIntBits2 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (ni0Var.X.b() >> 32)) - fMin) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (ni0Var.X.b() & 4294967295L)) - fMin) & 4294967295L);
                float f8 = fMin * 2.0f;
                boolean z2 = f8 > f68.b(ni0Var.X.b());
                m52 m52VarA = pd0Var.x0.a(ni0Var.X.b(), ni0Var.X.getLayoutDirection(), ni0Var);
                if (!(m52VarA instanceof t26)) {
                    if (!(m52VarA instanceof v26)) {
                        boolean z3 = z2;
                        if (!(m52VarA instanceof u26)) {
                            k91.d();
                            return null;
                        }
                        final nf0 nf0Var2 = pd0Var.w0;
                        final long j = z3 ? 0L : jFloatToRawIntBits;
                        if (z3) {
                            jFloatToRawIntBits2 = ni0Var.X.b();
                        }
                        final long j2 = jFloatToRawIntBits2;
                        final o92 bq8Var = z3 ? lp2.a : new bq8(fMin, 0.0f, 0, 0, null, 30);
                        return ni0Var.j(new h13() { // from class: nd0
                            @Override // defpackage.h13
                            public final Object b(Object obj3) {
                                r74 r74Var = (r74) obj3;
                                r74Var.d();
                                n92.T0(r74Var, nf0Var2, j, j2, 0.0f, bq8Var, 0, 104);
                                return dj9.a;
                            }
                        });
                    }
                    final nf0 nf0Var3 = pd0Var.w0;
                    dk7 dk7Var = ((v26) m52VarA).f;
                    if (m52.G(dk7Var)) {
                        final long j3 = dk7Var.e;
                        final bq8 bq8Var2 = new bq8(fMin, 0.0f, 0, 0, null, 30);
                        final boolean z4 = z2;
                        return ni0Var.j(new h13() { // from class: od0
                            @Override // defpackage.h13
                            public final Object b(Object obj3) throws Throwable {
                                long j4;
                                r74 r74Var = (r74) obj3;
                                r74Var.d();
                                lt0 lt0Var2 = r74Var.X;
                                boolean z5 = z4;
                                nf0 nf0Var4 = nf0Var3;
                                long j5 = j3;
                                if (z5) {
                                    n92.b0(r74Var, nf0Var4, 0L, 0L, j5, 0.0f, null, 246);
                                } else {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
                                    float f9 = f7;
                                    if (fIntBitsToFloat < f9) {
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lt0Var2.b() >> 32));
                                        float f10 = fMin;
                                        float f11 = fIntBitsToFloat2 - f10;
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (lt0Var2.b() & 4294967295L)) - f10;
                                        eq eqVar2 = lt0Var2.Y;
                                        long jF2 = eqVar2.F();
                                        eqVar2.z().i();
                                        try {
                                            ((n85) eqVar2.Y).x(f10, f10, f11, fIntBitsToFloat3, 0);
                                            j4 = jF2;
                                            try {
                                                n92.b0(r74Var, nf0Var4, 0L, 0L, j5, 0.0f, null, 246);
                                                wl1.t(eqVar2, j4);
                                            } catch (Throwable th) {
                                                th = th;
                                                wl1.t(eqVar2, j4);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j4 = jF2;
                                        }
                                    } else {
                                        n92.b0(r74Var, nf0Var4, jFloatToRawIntBits, jFloatToRawIntBits2, bi1.J(j5, f9), 0.0f, bq8Var2, 208);
                                    }
                                }
                                return dj9.a;
                            }
                        });
                    }
                    boolean z5 = z2;
                    md0 md0Var = pd0Var.u0;
                    if (md0Var == null) {
                        md0Var = new md0();
                        pd0Var.u0 = md0Var;
                    }
                    sj sjVarA = md0Var.d;
                    if (sjVarA == null) {
                        sjVarA = vj.a();
                        md0Var.d = sjVarA;
                    }
                    sjVarA.j();
                    sj.c(sjVarA, dk7Var);
                    if (!z5) {
                        sj sjVarA2 = vj.a();
                        sj.c(sjVarA2, new dk7(fMin, fMin, dk7Var.b() - fMin, dk7Var.a() - fMin, bi1.J(dk7Var.e, fMin), bi1.J(dk7Var.f, fMin), bi1.J(dk7Var.g, fMin), bi1.J(dk7Var.h, fMin)));
                        sjVarA.i(sjVarA, sjVarA2, 0);
                    }
                    return ni0Var.j(new p70(sjVarA, nf0Var3, b2));
                }
                nf0 nf0Var4 = pd0Var.w0;
                t26 t26Var = (t26) m52VarA;
                sj sjVar = t26Var.f;
                if (z2) {
                    return ni0Var.j(new p70(t26Var, nf0Var4, b3));
                }
                if (nf0Var4 instanceof nb8) {
                    ad0Var = new ad0(p81.c(((nb8) nf0Var4).a, 1.0f), 5);
                    i = 1;
                } else {
                    ad0Var = null;
                    i = 0;
                }
                qc7 qc7VarF = sjVar.f();
                float f9 = qc7VarF.b;
                float f10 = qc7VarF.a;
                md0 md0Var2 = pd0Var.u0;
                if (md0Var2 == null) {
                    md0Var2 = new md0();
                    pd0Var.u0 = md0Var2;
                }
                sj sjVarA3 = md0Var2.d;
                if (sjVarA3 == null) {
                    sjVarA3 = vj.a();
                    md0Var2.d = sjVarA3;
                }
                sjVarA3.j();
                sj.b(sjVarA3, qc7VarF);
                sjVarA3.i(sjVarA3, sjVar, 0);
                ad7 ad7Var = new ad7();
                long jCeil = (((int) Math.ceil(qc7VarF.c - f10)) << 32) | (((int) Math.ceil(qc7VarF.d - f9)) & 4294967295L);
                md0 md0Var3 = pd0Var.u0;
                md0Var3.getClass();
                ti tiVarE = md0Var3.a;
                wf wfVar = md0Var3.b;
                mj3 mj3Var = tiVarE != null ? new mj3(tiVarE.a()) : null;
                if (mj3Var != null && mj3Var.a == 0) {
                    z = true;
                } else {
                    mj3 mj3Var2 = tiVarE != null ? new mj3(tiVarE.a()) : null;
                    if (mj3Var2 == null || i != mj3Var2.a) {
                        z = false;
                    }
                }
                try {
                    try {
                        if (tiVarE != null && wfVar != null) {
                            nf0Var = nf0Var4;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (ni0Var.X.b() >> 32));
                            Bitmap bitmap = tiVarE.a;
                            if (fIntBitsToFloat > bitmap.getWidth() || Float.intBitsToFloat((int) (ni0Var.X.b() & 4294967295L)) > bitmap.getHeight() || !z) {
                            }
                            lt0Var = md0Var3.c;
                            if (lt0Var == null) {
                                lt0Var = new lt0();
                                md0Var3.c = lt0Var;
                            }
                            eqVar = lt0Var.Y;
                            kt0 kt0Var = lt0Var.X;
                            long jE0 = y32.e0(jCeil);
                            y64 layoutDirection = ni0Var.X.getLayoutDirection();
                            r02 r02Var = kt0Var.a;
                            lt0 lt0Var2 = lt0Var;
                            y64 y64Var = kt0Var.b;
                            sj sjVar2 = sjVarA3;
                            it0 it0Var = kt0Var.c;
                            nf0 nf0Var5 = nf0Var;
                            long j4 = kt0Var.d;
                            kt0Var.a = ni0Var;
                            kt0Var.b = layoutDirection;
                            kt0Var.c = wfVar;
                            kt0Var.d = jE0;
                            wfVar.i();
                            n92.I0(lt0Var2, -72057594037927936L, 0L, jE0, 0.0f, null, 0, 58);
                            f = -f10;
                            f2 = -f9;
                            ((n85) eqVar.Y).J(f, f2);
                            n92.E0(lt0Var2, t26Var.f, nf0Var5, 0.0f, new bq8(f8, 0.0f, 0, 0, null, 30), 0, 52);
                            float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (lt0Var2.b() >> 32)) + 1.0f) / Float.intBitsToFloat((int) (lt0Var2.b() >> 32));
                            float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (lt0Var2.b() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (lt0Var2.b() & 4294967295L));
                            long jP0 = lt0Var2.P0();
                            ti tiVar = tiVarE;
                            wf wfVar2 = wfVar;
                            jF = eqVar.F();
                            eqVar.z().i();
                            ((n85) eqVar.Y).I(fIntBitsToFloat2, fIntBitsToFloat3, jP0);
                            n92.E0(lt0Var2, sjVar2, nf0Var5, 0.0f, null, 0, 28);
                            ((n85) eqVar.Y).J(-f, -f2);
                            wfVar2.q();
                            kt0Var.a = r02Var;
                            kt0Var.b = y64Var;
                            kt0Var.c = it0Var;
                            kt0Var.d = j4;
                            tiVar.a.prepareToDraw();
                            ad7Var.X = tiVar;
                            return ni0Var.j(new h60((Object) qc7VarF, (Object) ad7Var, jCeil, (Object) ad0Var, (byte) 1));
                        }
                        nf0Var = nf0Var4;
                        ((n85) eqVar.Y).I(fIntBitsToFloat2, fIntBitsToFloat3, jP0);
                        n92.E0(lt0Var2, sjVar2, nf0Var5, 0.0f, null, 0, 28);
                        ((n85) eqVar.Y).J(-f, -f2);
                        wfVar2.q();
                        kt0Var.a = r02Var;
                        kt0Var.b = y64Var;
                        kt0Var.c = it0Var;
                        kt0Var.d = j4;
                        tiVar.a.prepareToDraw();
                        ad7Var.X = tiVar;
                        return ni0Var.j(new h60((Object) qc7VarF, (Object) ad7Var, jCeil, (Object) ad0Var, (byte) 1));
                    } finally {
                        eqVar.z().q();
                        eqVar.R(jF);
                    }
                    n92.E0(lt0Var2, t26Var.f, nf0Var5, 0.0f, new bq8(f8, 0.0f, 0, 0, null, 30), 0, 52);
                    float fIntBitsToFloat22 = (Float.intBitsToFloat((int) (lt0Var2.b() >> 32)) + 1.0f) / Float.intBitsToFloat((int) (lt0Var2.b() >> 32));
                    float fIntBitsToFloat32 = (Float.intBitsToFloat((int) (lt0Var2.b() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (lt0Var2.b() & 4294967295L));
                    long jP02 = lt0Var2.P0();
                    ti tiVar2 = tiVarE;
                    wf wfVar22 = wfVar;
                    jF = eqVar.F();
                    eqVar.z().i();
                } catch (Throwable th) {
                    ((n85) eqVar.Y).J(-f, -f2);
                    throw th;
                }
                tiVarE = y12.e((int) (jCeil >> 32), (int) (jCeil & 4294967295L), i);
                md0Var3.a = tiVarE;
                Canvas canvas = xf.a;
                wfVar = new wf();
                wfVar.a = new Canvas(tt3.p0(tiVarE));
                md0Var3.b = wfVar;
                lt0Var = md0Var3.c;
                if (lt0Var == null) {
                }
                eqVar = lt0Var.Y;
                kt0 kt0Var2 = lt0Var.X;
                long jE02 = y32.e0(jCeil);
                y64 layoutDirection2 = ni0Var.X.getLayoutDirection();
                r02 r02Var2 = kt0Var2.a;
                lt0 lt0Var22 = lt0Var;
                y64 y64Var2 = kt0Var2.b;
                sj sjVar22 = sjVarA3;
                it0 it0Var2 = kt0Var2.c;
                nf0 nf0Var52 = nf0Var;
                long j42 = kt0Var2.d;
                kt0Var2.a = ni0Var;
                kt0Var2.b = layoutDirection2;
                kt0Var2.c = wfVar;
                kt0Var2.d = jE02;
                wfVar.i();
                n92.I0(lt0Var22, -72057594037927936L, 0L, jE02, 0.0f, null, 0, 58);
                f = -f10;
                f2 = -f9;
                ((n85) eqVar.Y).J(f, f2);
                break;
            case 14:
                xe0 xe0Var = (xe0) obj2;
                qc7 qc7Var = (qc7) obj;
                if (xe0Var.r0) {
                    rr5.Y(xe0Var.f1(), null, null, new k0(xe0Var, qc7Var, , (byte) 16), 3);
                }
                return dj9Var;
            case 15:
                ((kf7) obj2).b.X(dj9Var);
                return dj9Var;
            case 16:
                k9 k9Var = (k9) obj;
                k9Var.getClass();
                ((hg0) ((dm0) obj2).f.e).b(new if7(k9Var));
                return dj9Var;
            case 17:
                return Boolean.valueOf(((gq0) obj).a == ((lu1) obj2));
            case 18:
                return new ca((ot8) obj2, b3);
            case 19:
                di8 di8Var = (di8) obj;
                di8Var.getClass();
                Integer num = ((kj6) obj2).d;
                Long l = di8Var.d;
                Integer numValueOf = l != null ? Integer.valueOf((int) (l.longValue() / 1000)) : null;
                if (num == null || numValueOf == null) {
                    return Integer.MAX_VALUE;
                }
                return Integer.valueOf(Math.abs(num.intValue() - numValueOf.intValue()));
            case 20:
                ((rb8) obj2).d.n(null, new f11(((Float) obj).floatValue()));
                return dj9Var;
            case 21:
                ty0 ty0Var = (ty0) obj2;
                z01 z01Var = (z01) obj;
                z01Var.getClass();
                long j5 = z01Var.a;
                py0 py0Var = z01Var.c;
                if (py0Var != null) {
                    char[] cArr = np5.a;
                    strA = np5.a(py0Var, ty0Var.b(j5));
                } else {
                    strA = "N";
                }
                return strA + "@" + ((j5 / 100) / 10.0d);
            case 22:
                double[] dArr = (double[]) obj2;
                ((Integer) obj).getClass();
                return dArr;
            case 23:
                ((k42) obj).getClass();
                return new ca((fc5) obj2, (byte) 6);
            case 24:
                q31 q31Var = (q31) obj2;
                xu2.a((xu2) dt1.M(q31Var, jg1.j));
                rr5.Y(q31Var.f1(), null, null, new n31(q31Var, (dy5) obj, , b4), 3);
                return dj9Var;
            case 25:
                q7 q7Var = (q7) obj;
                q7Var.getClass();
                return q7.a(q7Var, null, null, null, 0L, false, 0L, 0L, null, null, (m51) obj2, 0L, 0L, 0L, 0L, null, null, 127999);
            case 26:
                dc dcVar = (dc) obj2;
                gc7 gc7Var = (gc7) obj;
                gc7Var.getClass();
                gc7Var.f("id", dcVar.a);
                gc7Var.f("t", dcVar.b);
                String str2 = dcVar.c;
                if (str2.length() == 0) {
                    str2 = null;
                }
                gc7Var.f("an", str2);
                String str3 = dcVar.d;
                gc7Var.f("ai", str3.length() != 0 ? str3 : null);
                gc7Var.b(dcVar.e, "y");
                h51 h51Var = h51.a;
                gc7Var.f("th", h51.d(dcVar.f));
                gc7Var.f("pl", dcVar.g);
                gc7Var.b(dcVar.h, "sc");
                gc7Var.e("s", dcVar.i);
                gc7Var.a("up", dcVar.k);
                return dj9Var;
            case 27:
                nd6 nd6Var = (nd6) obj2;
                gc7 gc7Var2 = (gc7) obj;
                gc7Var2.getClass();
                gc7Var2.f("id", nd6Var.a);
                gc7Var2.f("ty", nd6Var.b);
                gc7Var2.f("tg", nd6Var.c);
                gc7Var2.f("t", nd6Var.d);
                gc7Var2.f("st", nd6Var.e);
                h51 h51Var2 = h51.a;
                gc7Var2.f("th", h51.d(nd6Var.f));
                gc7Var2.a("x", nd6Var.g);
                gc7Var2.e("c", Long.valueOf(nd6Var.h));
                return dj9Var;
            case 28:
                wm6 wm6Var = (wm6) obj2;
                gc7 gc7Var3 = (gc7) obj;
                gc7Var3.getClass();
                gc7Var3.f("id", wm6Var.a);
                gc7Var3.f("t", wm6Var.b);
                gc7Var3.f("au", wm6Var.c);
                h51 h51Var3 = h51.a;
                gc7Var3.f("th", h51.d(wm6Var.d));
                gc7Var3.f("ch", wm6Var.e);
                gc7Var3.e("s", wm6Var.f);
                gc7Var3.b(wm6Var.h, "ec");
                return dj9Var;
            default:
                bu buVar = (bu) obj2;
                gc7 gc7Var4 = (gc7) obj;
                gc7Var4.getClass();
                gc7Var4.f("id", buVar.a);
                gc7Var4.f("n", buVar.b);
                h51 h51Var4 = h51.a;
                gc7Var4.f("th", h51.d(buVar.c));
                gc7Var4.a("ch", buVar.d);
                gc7Var4.e("f", buVar.e);
                gc7Var4.a("pc", buVar.g);
                return dj9Var;
        }
    }
}
