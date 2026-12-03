package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.util.Log;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eo8 extends jl9 {
    public at8 A;
    public at8 B;
    public at8 C;
    public at8 D;
    public hy7 E;
    public hy7 F;
    public iy7 G;
    public final fo8 u;
    public final qv9 v;
    public final xd5 w;
    public final xd5 x;
    public z44 y;
    public r81 z;

    public eo8(ep0 ep0Var, ep0 ep0Var2, xd5 xd5Var, xd5 xd5Var2, HashSet hashSet, lm9 lm9Var) {
        super(J(hashSet));
        this.u = J(hashSet);
        this.w = xd5Var;
        this.x = xd5Var2;
        this.v = new qv9(ep0Var, ep0Var2, hashSet, lm9Var, new tc7((Object) this, (byte) 12));
        HashSet hashSet2 = ((jl9) hashSet.iterator().next()).g;
        this.g = hashSet2 != null ? new HashSet(hashSet2) : null;
    }

    public static fo8 J(HashSet hashSet) {
        mq5 mq5VarV = mq5.v();
        new gm0(mq5VarV);
        mq5VarV.y(bk3.q, 34);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            jl9 jl9Var = (jl9) it.next();
            if (jl9Var.h.g(im9.b0)) {
                arrayList.add(jl9Var.h.o());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        mq5VarV.y(fo8.Y, arrayList);
        mq5VarV.y(gk3.w, 2);
        mq5VarV.y(im9.g0, bp8.PREVIEW_VIDEO_STILL);
        return new fo8(k26.m(mq5VarV));
    }

    public final void G() {
        iy7 iy7Var = this.G;
        if (iy7Var != null) {
            iy7Var.b();
            this.G = null;
        }
        qv9 qv9Var = this.v;
        qv9Var.getClass();
        kl8.h();
        qv9Var.o0.clear();
        at8 at8Var = this.A;
        if (at8Var != null) {
            at8Var.b();
            this.A = null;
        }
        at8 at8Var2 = this.B;
        if (at8Var2 != null) {
            at8Var2.b();
            this.B = null;
        }
        at8 at8Var3 = this.C;
        if (at8Var3 != null) {
            at8Var3.b();
            this.C = null;
        }
        at8 at8Var4 = this.D;
        if (at8Var4 != null) {
            at8Var4.b();
            this.D = null;
        }
        z44 z44Var = this.y;
        if (z44Var != null) {
            ((yx1) z44Var.Y).a();
            kl8.x(new zm2((Object) z44Var, (byte) 28));
            this.y = null;
        }
        r81 r81Var = this.z;
        if (r81Var != null) {
            ((jt8) r81Var.X).a();
            kl8.x(new x0((Object) r81Var, (byte) 26));
            this.z = null;
        }
    }

    public final at8 H(String str, String str2, im9 im9Var, z30 z30Var, z30 z30Var2) {
        Matrix matrix = this.m;
        ep0 ep0VarD = d();
        Objects.requireNonNull(ep0VarD);
        boolean zP = ep0VarD.p();
        Size size = z30Var.a;
        Rect rect = this.l;
        if (rect == null) {
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        ep0 ep0VarD2 = d();
        Objects.requireNonNull(ep0VarD2);
        int i = i(ep0VarD2, false);
        ep0 ep0VarD3 = d();
        Objects.requireNonNull(ep0VarD3);
        at8 at8Var = new at8(3, 34, z30Var, matrix, zP, rect, i, -1, n(ep0VarD3));
        this.A = at8Var;
        Objects.requireNonNull(d());
        this.C = at8Var;
        hy7 hy7VarI = I(this.A, im9Var, z30Var);
        this.E = hy7VarI;
        iy7 iy7Var = this.G;
        if (iy7Var != null) {
            iy7Var.b();
        }
        iy7 iy7Var2 = new iy7(new do8(this, str, str2, im9Var, z30Var, z30Var2));
        this.G = iy7Var2;
        hy7VarI.f = iy7Var2;
        return this.C;
    }

    public final hy7 I(at8 at8Var, im9 im9Var, z30 z30Var) {
        hy7 hy7VarD = hy7.d(im9Var, z30Var.a);
        cd9 cd9Var = hy7VarD.b;
        qv9 qv9Var = this.v;
        Iterator it = qv9Var.X.iterator();
        int i = -1;
        while (it.hasNext()) {
            int i2 = ((ly7) ((jl9) it.next()).h.d(im9.N)).g.c;
            List list = ly7.j;
            if (list.indexOf(Integer.valueOf(i)) < list.indexOf(Integer.valueOf(i2))) {
                i = i2;
            }
        }
        if (i != -1) {
            cd9Var.Y = i;
        }
        Size size = z30Var.a;
        Iterator it2 = qv9Var.X.iterator();
        while (it2.hasNext()) {
            ly7 ly7VarC = hy7.d(((jl9) it2.next()).h, size).c();
            ut0 ut0Var = ly7VarC.g;
            cd9Var.d(ut0Var.d);
            List<ym0> list2 = ly7VarC.e;
            ArrayList arrayList = hy7VarD.e;
            for (ym0 ym0Var : list2) {
                cd9Var.e(ym0Var);
                if (!arrayList.contains(ym0Var)) {
                    arrayList.add(ym0Var);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback : ly7VarC.d) {
                ArrayList arrayList2 = hy7VarD.d;
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraDevice.StateCallback stateCallback2 : ly7VarC.c) {
                ArrayList arrayList3 = hy7VarD.c;
                if (!arrayList3.contains(stateCallback2)) {
                    arrayList3.add(stateCallback2);
                }
            }
            cd9Var.f(ut0Var.b);
        }
        at8Var.getClass();
        kl8.h();
        at8Var.a();
        d6.w("Consumer can only be linked once.", !at8Var.j);
        at8Var.j = true;
        hy7VarD.b(at8Var.l, z30Var.c, null, -1);
        cd9Var.e(qv9Var.l0);
        wg1 wg1Var = z30Var.f;
        if (wg1Var != null) {
            cd9Var.f(wg1Var);
        }
        hy7VarD.h = z30Var.d;
        a(hy7VarD, z30Var);
        return hy7VarD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K(String str, String str2, im9 im9Var, z30 z30Var, z30 z30Var2) {
        boolean z;
        eo8 eo8Var;
        List listUnmodifiableList;
        kl8.h();
        kl8.h();
        G();
        qv9 qv9Var = this.v;
        qv9Var.getClass();
        kl8.h();
        HashMap map = qv9Var.o0;
        map.clear();
        HashSet hashSet = qv9Var.X;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            jl9 jl9Var = (jl9) it.next();
            map.put(jl9Var, jl9Var.h);
        }
        if (z30Var2 == null) {
            at8 at8VarH = H(str, str2, im9Var, z30Var, null);
            eo8Var = this;
            ep0 ep0VarD = eo8Var.d();
            Objects.requireNonNull(ep0VarD);
            z44 z44Var = new z44(ep0VarD, new yx1(z30Var.c));
            eo8Var.y = z44Var;
            boolean z2 = eo8Var.l != null;
            int iU = ((gk3) eo8Var.h).u(0);
            qv9Var.getClass();
            HashMap map2 = new HashMap();
            Iterator it2 = qv9Var.X.iterator();
            while (it2.hasNext()) {
                jl9 jl9Var2 = (jl9) it2.next();
                at8 at8Var = at8VarH;
                yf7 yf7Var = qv9Var.q0;
                ep0 ep0Var = qv9Var.j0;
                qv9 qv9Var2 = qv9Var;
                boolean z3 = z2;
                u30 u30VarS = qv9Var2.s(jl9Var2, yf7Var, ep0Var, at8Var, iU, z3);
                int iA = qv9Var2.j0.b().A(((gk3) jl9Var2.h).u(0));
                pv9 pv9Var = (pv9) qv9Var2.Z.get(jl9Var2);
                Objects.requireNonNull(pv9Var);
                pv9Var.Y.Z = iA;
                map2.put(jl9Var2, u30VarS);
                qv9Var = qv9Var2;
                z2 = z3;
                at8VarH = at8Var;
            }
            qv9 qv9Var3 = qv9Var;
            boolean z4 = z2;
            at8 at8Var2 = at8VarH;
            ArrayList arrayList = new ArrayList(map2.values());
            if (at8Var2 == null) {
                w57.e("Null surfaceEdge");
                return;
            }
            yx1 yx1Var = (yx1) z44Var.Y;
            kl8.h();
            o32.z("SurfaceProcessorNode", "[StreamSharing] SurfaceProcessorNode Transform (Processor=" + yx1Var + "\n   inputEdge = " + at8Var2);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                o32.z("SurfaceProcessorNode", "   outputConfig = " + ((u30) obj));
            }
            z44Var.h0 = new ra2();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                int i3 = i2 + 1;
                u30 u30Var = (u30) obj2;
                ra2 ra2Var = (ra2) z44Var.h0;
                Rect rect = u30Var.d;
                int i4 = u30Var.f;
                boolean z5 = u30Var.g;
                ArrayList arrayList2 = arrayList;
                Matrix matrix = new Matrix(at8Var2.b);
                RectF rectF = new RectF(rect);
                int i5 = size2;
                Size size3 = u30Var.e;
                matrix.postConcat(rd9.a(rectF, rd9.h(size3), i4, z5));
                d6.r(rd9.d(rd9.g(i4, rd9.f(rect)), size3));
                HashMap map3 = map2;
                Rect rect2 = new Rect(0, 0, size3.getWidth(), size3.getHeight());
                eb2 eb2VarB = at8Var2.g.b();
                eb2VarB.X = size3;
                ra2Var.put(u30Var, new at8(u30Var.b, u30Var.c, eb2VarB.a(), matrix, false, rect2, at8Var2.i - i4, -1, at8Var2.e != z5));
                arrayList = arrayList2;
                size2 = i5;
                i2 = i3;
                map2 = map3;
            }
            HashMap map4 = map2;
            yx1Var.b(at8Var2.c((ep0) z44Var.Z, true));
            for (Map.Entry entry : ((ra2) z44Var.h0).entrySet()) {
                z44Var.r(at8Var2, entry);
                at8 at8Var3 = (at8) entry.getValue();
                g0 g0Var = new g0((Object) z44Var, (Object) at8Var2, (Object) entry, (byte) 27);
                at8Var3.getClass();
                kl8.h();
                at8Var3.a();
                at8Var3.m.add(g0Var);
            }
            at8Var2.o.add(new sq((ra2) z44Var.h0, (byte) 1));
            ra2 ra2Var2 = (ra2) z44Var.h0;
            HashMap map5 = new HashMap();
            for (Map.Entry entry2 : map4.entrySet()) {
                map5.put((jl9) entry2.getKey(), (at8) ra2Var2.get(entry2.getValue()));
            }
            qv9Var3.z(map5, qv9Var3.v(at8Var2, z4));
            Object[] objArr = {eo8Var.E.c()};
            ArrayList arrayList3 = new ArrayList(1);
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            arrayList3.add(obj3);
            listUnmodifiableList = Collections.unmodifiableList(arrayList3);
        } else {
            qv9 qv9Var4 = qv9Var;
            at8 at8VarH2 = H(str, str2, im9Var, z30Var, z30Var2);
            Matrix matrix2 = this.m;
            ep0 ep0VarJ = j();
            Objects.requireNonNull(ep0VarJ);
            boolean zP = ep0VarJ.p();
            Size size4 = z30Var2.a;
            Rect rect3 = this.l;
            if (rect3 != null) {
                z = false;
            } else {
                z = false;
                rect3 = new Rect(0, 0, size4.getWidth(), size4.getHeight());
            }
            Rect rect4 = rect3;
            ep0 ep0VarJ2 = j();
            Objects.requireNonNull(ep0VarJ2);
            int i6 = i(ep0VarJ2, z);
            ep0 ep0VarJ3 = j();
            Objects.requireNonNull(ep0VarJ3);
            at8 at8Var4 = new at8(3, 34, z30Var2, matrix2, zP, rect4, i6, -1, n(ep0VarJ3));
            this.B = at8Var4;
            Objects.requireNonNull(j());
            this.D = at8Var4;
            hy7 hy7VarI = I(this.B, im9Var, z30Var2);
            this.F = hy7VarI;
            iy7 iy7Var = this.G;
            if (iy7Var != null) {
                iy7Var.b();
            }
            iy7 iy7Var2 = new iy7(new do8(this, str, str2, im9Var, z30Var, z30Var2));
            this.G = iy7Var2;
            hy7VarI.f = iy7Var2;
            at8 at8Var5 = this.D;
            ep0 ep0VarD2 = d();
            Objects.requireNonNull(ep0VarD2);
            ep0 ep0VarJ4 = j();
            Objects.requireNonNull(ep0VarJ4);
            pa2 pa2Var = new pa2(z30Var.c, this.w, this.x);
            r81 r81Var = new r81();
            r81Var.Y = ep0VarD2;
            r81Var.Z = ep0VarJ4;
            r81Var.X = pa2Var;
            this.z = r81Var;
            boolean z6 = this.l != null;
            int iU2 = ((gk3) this.h).u(0);
            HashMap map6 = new HashMap();
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                jl9 jl9Var3 = (jl9) it3.next();
                qv9 qv9Var5 = qv9Var4;
                at8 at8Var6 = at8VarH2;
                u30 u30VarS2 = qv9Var5.s(jl9Var3, qv9Var4.q0, qv9Var4.j0, at8Var6, iU2, z6);
                yf7 yf7Var2 = qv9Var5.r0;
                Objects.requireNonNull(yf7Var2);
                ep0 ep0Var2 = qv9Var5.k0;
                Objects.requireNonNull(ep0Var2);
                at8 at8Var7 = at8Var5;
                u30 u30VarS3 = qv9Var5.s(jl9Var3, yf7Var2, ep0Var2, at8Var7, iU2, z6);
                int iA2 = qv9Var5.j0.b().A(((gk3) jl9Var3.h).u(0));
                pv9 pv9Var2 = (pv9) qv9Var5.Z.get(jl9Var3);
                Objects.requireNonNull(pv9Var2);
                pv9Var2.Y.Z = iA2;
                map6.put(jl9Var3, new k30(u30VarS2, u30VarS3));
                at8Var5 = at8Var7;
                at8VarH2 = at8Var6;
                qv9Var4 = qv9Var5;
            }
            at8 at8Var8 = at8Var5;
            qv9 qv9Var6 = qv9Var4;
            at8 at8Var9 = at8VarH2;
            r81 r81Var2 = this.z;
            Objects.requireNonNull(r81Var2);
            ArrayList arrayList4 = new ArrayList(map6.values());
            l30 l30Var = new l30(at8Var9, at8Var8, arrayList4);
            ep0 ep0Var3 = (ep0) r81Var2.Z;
            ep0 ep0Var4 = (ep0) r81Var2.Y;
            kl8.h();
            StringBuilder sb = new StringBuilder("[StreamSharing] DualSurfaceProcessorNode Transform Processor = ");
            jt8 jt8Var = (jt8) r81Var2.X;
            sb.append(jt8Var);
            sb.append("\n   primary input = ");
            sb.append(at8Var9);
            sb.append("\n   secondary input = ");
            sb.append(at8Var8);
            o32.z("DualSurfaceProcessorNode", sb.toString());
            int size5 = arrayList4.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj4 = arrayList4.get(i7);
                i7++;
                o32.z("SurfaceProcessorNode", "   outputConfig = " + ((k30) obj4));
                arrayList4 = arrayList4;
            }
            r81Var2.i0 = l30Var;
            r81Var2.h0 = new ra2();
            l30 l30Var2 = (l30) r81Var2.i0;
            at8 at8Var10 = l30Var2.a;
            at8 at8Var11 = l30Var2.b;
            ArrayList arrayList5 = l30Var2.c;
            int size6 = arrayList5.size();
            int i8 = 0;
            while (i8 < size6) {
                Object obj5 = arrayList5.get(i8);
                int i9 = i8 + 1;
                k30 k30Var = (k30) obj5;
                ra2 ra2Var3 = (ra2) r81Var2.h0;
                ArrayList arrayList6 = arrayList5;
                u30 u30Var2 = k30Var.a;
                HashMap map7 = map6;
                Rect rect5 = u30Var2.d;
                int i10 = size6;
                int i11 = u30Var2.f;
                boolean z7 = u30Var2.g;
                qv9 qv9Var7 = qv9Var6;
                Matrix matrix3 = new Matrix(at8Var10.b);
                RectF rectF2 = new RectF(rect5);
                Size size7 = u30Var2.e;
                boolean z8 = z6;
                matrix3.postConcat(rd9.a(rectF2, rd9.h(size7), i11, z7));
                d6.r(rd9.d(rd9.g(i11, rd9.f(rect5)), size7));
                Rect rect6 = new Rect(0, 0, size7.getWidth(), size7.getHeight());
                eb2 eb2VarB2 = at8Var10.g.b();
                eb2VarB2.X = size7;
                ra2Var3.put(k30Var, new at8(u30Var2.b, u30Var2.c, eb2VarB2.a(), matrix3, false, rect6, at8Var10.i - i11, -1, at8Var10.e != z7));
                map6 = map7;
                size6 = i10;
                i8 = i9;
                arrayList5 = arrayList6;
                qv9Var6 = qv9Var7;
                z6 = z8;
            }
            qv9 qv9Var8 = qv9Var6;
            boolean z9 = z6;
            HashMap map8 = map6;
            jt8Var.b(at8Var10.c(ep0Var4, true));
            jt8Var.b(at8Var11.c(ep0Var3, false));
            for (Map.Entry entry3 : ((ra2) r81Var2.h0).entrySet()) {
                r81 r81Var3 = r81Var2;
                at8 at8Var12 = at8Var10;
                at8 at8Var13 = at8Var11;
                ep0 ep0Var5 = ep0Var3;
                r81Var3.p(ep0Var4, ep0Var5, at8Var12, at8Var13, entry3);
                at8 at8Var14 = (at8) entry3.getValue();
                ep0 ep0Var6 = ep0Var4;
                qa2 qa2Var = new qa2(r81Var3, ep0Var6, ep0Var5, at8Var12, at8Var13, entry3, (byte) 0);
                at8Var14.getClass();
                kl8.h();
                at8Var14.a();
                at8Var14.m.add(qa2Var);
                r81Var2 = r81Var3;
                ep0Var4 = ep0Var6;
                ep0Var3 = ep0Var5;
                at8Var10 = at8Var12;
                at8Var11 = at8Var13;
            }
            ra2 ra2Var4 = (ra2) r81Var2.h0;
            HashMap map9 = new HashMap();
            for (Map.Entry entry4 : map8.entrySet()) {
                map9.put((jl9) entry4.getKey(), (at8) ra2Var4.get(entry4.getValue()));
            }
            qv9Var8.z(map9, qv9Var8.v(at8Var9, z9));
            eo8Var = this;
            Object[] objArr2 = {eo8Var.E.c(), eo8Var.F.c()};
            ArrayList arrayList7 = new ArrayList(2);
            for (int i12 = 0; i12 < 2; i12++) {
                Object obj6 = objArr2[i12];
                Objects.requireNonNull(obj6);
                arrayList7.add(obj6);
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList7);
        }
        eo8Var.E(listUnmodifiableList);
    }

    @Override // defpackage.jl9
    public final im9 g(boolean z, lm9 lm9Var) {
        fo8 fo8Var = this.u;
        wg1 wg1VarA = lm9Var.a(fo8Var.o(), 1);
        if (z) {
            wg1VarA = wg1.l(wg1VarA, fo8Var.X);
        }
        if (wg1VarA == null) {
            return null;
        }
        return ((gm0) l(wg1VarA)).k();
    }

    @Override // defpackage.jl9
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        hashSet.add(3);
        return hashSet;
    }

    @Override // defpackage.jl9
    public final hm9 l(wg1 wg1Var) {
        return new gm0(mq5.w(wg1Var));
    }

    @Override // defpackage.jl9
    public final void r() {
        qv9 qv9Var = this.v;
        Iterator it = qv9Var.X.iterator();
        while (it.hasNext()) {
            jl9 jl9Var = (jl9) it.next();
            pv9 pv9Var = (pv9) qv9Var.Z.get(jl9Var);
            Objects.requireNonNull(pv9Var);
            jl9Var.b(pv9Var, null, null, jl9Var.g(true, qv9Var.i0));
        }
    }

    @Override // defpackage.jl9
    public final void s() {
        Iterator it = this.v.X.iterator();
        while (it.hasNext()) {
            ((jl9) it.next()).s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x010f, code lost:
    
        r17 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0111, code lost:
    
        if (r14 != false) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x022b  */
    @Override // defpackage.jl9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final im9 t(cp0 cp0Var, hm9 hm9Var) {
        im9 im9Var;
        im9 im9Var2;
        Object sb2Var;
        im9 im9Var3;
        im9 im9Var4;
        mq5 mq5VarG = hm9Var.g();
        qv9 qv9Var = this.v;
        HashSet hashSet = qv9Var.m0;
        yf7 yf7Var = qv9Var.q0;
        List listF = yf7Var.f.F(34);
        boolean z = false;
        HashSet hashSet2 = yf7Var.d;
        Iterator it = hashSet2.iterator();
        while (true) {
            im9Var = null;
            if (!it.hasNext()) {
                break;
            }
            im9 im9Var5 = (im9) it.next();
            if (!((Boolean) im9Var5.a(im9.a0, Boolean.FALSE)).booleanValue() && (im9Var5 instanceof gk3)) {
            }
        }
        List list = (List) mq5VarG.a(gk3.A, null);
        if (list != null) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    listF = new ArrayList();
                    break;
                }
                Pair pair = (Pair) it2.next();
                if (((Integer) pair.first).equals(34)) {
                    listF = Arrays.asList((Size[]) pair.second);
                    break;
                }
            }
        }
        Rational rational = yf7Var.c;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet3 = new HashSet();
        Iterator it3 = hashSet2.iterator();
        while (it3.hasNext()) {
            hashSet3.addAll(yf7Var.c((im9) it3.next()));
        }
        Iterator it4 = hashSet3.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            if (!vw.a(rational, (Size) it4.next())) {
                arrayList.addAll(yf7Var.g(yf7Var.b, listF, false));
                break;
            }
        }
        int size = arrayList.size();
        if (hashSet2.isEmpty()) {
            im9Var2 = null;
        } else {
            Iterator it5 = hashSet2.iterator();
            loop9: while (true) {
                if (!it5.hasNext()) {
                    im9Var2 = im9Var;
                    size = 0;
                    break;
                }
                Iterator it6 = yf7Var.c((im9) it5.next()).iterator();
                boolean z2 = false;
                boolean z3 = false;
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    }
                    im9Var2 = im9Var;
                    boolean zA = vw.a(rational, (Size) it6.next());
                    if (zA) {
                        z2 = true;
                    }
                    if (z3 && zA) {
                        break loop9;
                    }
                    if (!zA) {
                        z3 = true;
                    }
                    im9Var = im9Var2;
                }
                im9Var = im9Var2;
            }
        }
        arrayList.addAll(size, yf7Var.g(rational, listF, false));
        arrayList.addAll(yf7Var.f(listF, false));
        if (arrayList.isEmpty()) {
            o32.e0("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList.addAll(yf7Var.f(listF, true));
        }
        o32.z("ResolutionsMerger", "Parent resolutions: " + arrayList);
        mq5VarG.y(gk3.C, arrayList);
        i30 i30Var = im9.R;
        Iterator it7 = hashSet.iterator();
        int iMax = 0;
        while (it7.hasNext()) {
            iMax = Math.max(iMax, ((Integer) ((im9) it7.next()).a(im9.R, 0)).intValue());
        }
        mq5VarG.y(i30Var, Integer.valueOf(iMax));
        ArrayList arrayList2 = new ArrayList();
        Iterator it8 = hashSet.iterator();
        while (it8.hasNext()) {
            sb2 sb2Var2 = (sb2) ((im9) it8.next()).a(bk3.s, sb2.c);
            sb2Var2.getClass();
            arrayList2.add(sb2Var2);
        }
        if (arrayList2.isEmpty()) {
            sb2Var = im9Var2;
            break;
        }
        sb2 sb2Var3 = (sb2) arrayList2.get(0);
        Integer numValueOf = Integer.valueOf(sb2Var3.a);
        int i = 1;
        Integer numValueOf2 = Integer.valueOf(sb2Var3.b);
        Integer num = numValueOf;
        while (i < arrayList2.size()) {
            sb2 sb2Var4 = (sb2) arrayList2.get(i);
            Integer numValueOf3 = Integer.valueOf(sb2Var4.a);
            if (!num.equals(0)) {
                im9Var3 = num;
                if (!numValueOf3.equals(0)) {
                    if (!num.equals(2) || numValueOf3.equals(1) || numValueOf3.equals(1001)) {
                        if (!numValueOf3.equals(2) || num.equals(1)) {
                            boolean zEquals = num.equals(numValueOf3);
                            im9Var3 = num;
                            if (!zEquals) {
                                im9Var3 = im9Var2;
                            }
                        } else {
                            boolean zEquals2 = num.equals(1001);
                            im9Var3 = num;
                            if (zEquals2) {
                            }
                        }
                    }
                }
                Integer numValueOf4 = Integer.valueOf(sb2Var4.b);
                if (numValueOf2.equals(0)) {
                }
                if (im9Var3 != null) {
                }
                sb2Var = im9Var2;
                break;
            }
            im9Var3 = numValueOf3;
            Integer numValueOf42 = Integer.valueOf(sb2Var4.b);
            if (numValueOf2.equals(0)) {
                im9Var4 = numValueOf2;
                if (!numValueOf42.equals(0)) {
                    boolean zEquals3 = numValueOf2.equals(numValueOf42);
                    im9Var4 = numValueOf2;
                    if (!zEquals3) {
                        im9Var4 = im9Var2;
                    }
                }
            } else {
                im9Var4 = numValueOf42;
            }
            if (im9Var3 != null || im9Var4 == null) {
                sb2Var = im9Var2;
                break;
            }
            i++;
            numValueOf2 = im9Var4;
            num = im9Var3;
        }
        sb2Var = new sb2(num.intValue(), numValueOf2.intValue());
        if (sb2Var == null) {
            qi0.n("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
            return im9Var2;
        }
        mq5VarG.y(bk3.s, sb2Var);
        i30 i30Var2 = im9.T;
        Range rangeExtend = z30.h;
        Iterator it9 = hashSet.iterator();
        while (it9.hasNext()) {
            Range range = (Range) ((im9) it9.next()).a(im9.T, rangeExtend);
            Objects.requireNonNull(range);
            if (z30.h.equals(rangeExtend)) {
                rangeExtend = range;
            } else {
                try {
                    rangeExtend = rangeExtend.intersect(range);
                } catch (IllegalArgumentException unused) {
                    o32.z("VirtualCameraAdapter", "No intersected frame rate can be found from the target frame rate settings of the UseCases! Resolved: " + rangeExtend + " <<>> " + range);
                    rangeExtend = rangeExtend.extend(range);
                }
            }
        }
        mq5VarG.y(i30Var2, rangeExtend);
        Iterator it10 = qv9Var.X.iterator();
        while (it10.hasNext()) {
            im9 im9Var6 = (im9) qv9Var.n0.get((jl9) it10.next());
            Objects.requireNonNull(im9Var6);
            if (im9Var6.p() != 0) {
                mq5VarG.y(im9.d0, Integer.valueOf(im9Var6.p()));
            }
            if (im9Var6.s() != 0) {
                mq5VarG.y(im9.c0, Integer.valueOf(im9Var6.s()));
            }
            if (!z && ((Boolean) im9Var6.a(im9.W, Boolean.FALSE)).booleanValue()) {
                z = true;
            }
        }
        if (z) {
            mq5VarG.y(im9.W, Boolean.TRUE);
        }
        return hm9Var.k();
    }

    @Override // defpackage.jl9
    public final void v() {
        Iterator it = this.v.X.iterator();
        while (it.hasNext()) {
            ((jl9) it.next()).v();
        }
    }

    @Override // defpackage.jl9
    public final void w() {
        Iterator it = this.v.X.iterator();
        while (it.hasNext()) {
            ((jl9) it.next()).w();
        }
    }

    @Override // defpackage.jl9
    public final z30 x(wg1 wg1Var) {
        this.E.a(wg1Var);
        Object[] objArr = {this.E.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        z30 z30Var = this.i;
        Objects.requireNonNull(z30Var);
        eb2 eb2VarB = z30Var.b();
        eb2VarB.j0 = wg1Var;
        return eb2VarB.a();
    }

    @Override // defpackage.jl9
    public final z30 y(z30 z30Var, z30 z30Var2) {
        o32.z("StreamSharing", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + z30Var + ", secondaryStreamSpec " + z30Var2);
        K(f(), j() == null ? null : j().r().i(), this.h, z30Var, z30Var2);
        this.d = 1;
        q();
        return z30Var;
    }

    @Override // defpackage.jl9
    public final void z() {
        G();
        qv9 qv9Var = this.v;
        Iterator it = qv9Var.X.iterator();
        while (it.hasNext()) {
            jl9 jl9Var = (jl9) it.next();
            pv9 pv9Var = (pv9) qv9Var.Z.get(jl9Var);
            Objects.requireNonNull(pv9Var);
            jl9Var.D(pv9Var);
        }
    }
}
