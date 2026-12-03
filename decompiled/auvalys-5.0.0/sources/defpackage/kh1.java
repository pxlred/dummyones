package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.AuvalysApp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kh1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh1(xz1 xz1Var, ek1 ek1Var, List list) {
        super(2, ek1Var);
        this.i0 = (byte) 11;
        this.k0 = xz1Var;
        this.l0 = list;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((kh1) o((ek1) obj2, (ms1) obj)).q(dj9Var);
            case 8:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                return ((kh1) o((ek1) obj2, (ci5) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((kh1) o((ek1) obj2, (gw6) obj)).q(dj9Var);
            case 15:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                return ((kh1) o((ek1) obj2, (js2) obj)).q(dj9Var);
            case 17:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 18:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 19:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 20:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 21:
                return ((kh1) o((ek1) obj2, (kq7) obj)).q(dj9Var);
            case 22:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 23:
                ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1Var;
            case 24:
                ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1Var;
            case 25:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 26:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 27:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 28:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((kh1) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        switch (b) {
            case 0:
                return new kh1((v13) this.k0, (mo6) obj2, ek1Var, (byte) 0);
            case 1:
                return new kh1((v13) this.k0, (ad7) obj2, ek1Var, (byte) 1);
            case 2:
                return new kh1((b69) this.k0, (bf0) obj2, ek1Var, (byte) 2);
            case 3:
                return new kh1((vn6) this.k0, (b69) obj2, ek1Var, (byte) 3);
            case 4:
                return new kh1((AuvalysApp) this.k0, (bq) obj2, ek1Var, (byte) 4);
            case 5:
                return new kh1((zq5) this.k0, (lq7) obj2, ek1Var, (byte) 5);
            case 6:
                kh1 kh1Var = new kh1(obj2, ek1Var, (byte) 6);
                kh1Var.k0 = obj;
                return kh1Var;
            case 7:
                kh1 kh1Var2 = new kh1(obj2, ek1Var, (byte) 7);
                kh1Var2.k0 = obj;
                return kh1Var2;
            case 8:
                return new kh1((v13) this.k0, (sr1) obj2, ek1Var, (byte) 8);
            case 9:
                kh1 kh1Var3 = new kh1(obj2, ek1Var, (byte) 9);
                kh1Var3.k0 = obj;
                return kh1Var3;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new kh1((gv1) this.k0, (yb) obj2, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                return new kh1((xz1) this.k0, ek1Var, (List) obj2);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new kh1((eq) this.k0, (y53) obj2, ek1Var, (byte) 12);
            case 13:
                return new kh1((xq2) this.k0, (pj8) obj2, ek1Var, (byte) 13);
            case 14:
                kh1 kh1Var4 = new kh1(obj2, ek1Var, (byte) 14);
                kh1Var4.k0 = obj;
                return kh1Var4;
            case 15:
                return new kh1((v66) this.k0, (th6) obj2, ek1Var, (byte) 15);
            case 16:
                kh1 kh1Var5 = new kh1(obj2, ek1Var, (byte) 16);
                kh1Var5.k0 = obj;
                return kh1Var5;
            case 17:
                return new kh1((r81) this.k0, (xb8) obj2, ek1Var, (byte) 17);
            case 18:
                return new kh1((Context) this.k0, (Uri) obj2, ek1Var, (byte) 18);
            case 19:
                return new kh1((aj0) this.k0, (bv6) obj2, ek1Var, (byte) 19);
            case 20:
                return new kh1((ew3) this.k0, (zq5) obj2, ek1Var, (byte) 20);
            case 21:
                kh1 kh1Var6 = new kh1(obj2, ek1Var, (byte) 21);
                kh1Var6.k0 = obj;
                return kh1Var6;
            case 22:
                return new kh1((vn6) this.k0, (v66) obj2, ek1Var, (byte) 22);
            case 23:
                return new kh1((jc4) this.k0, (yb) obj2, ek1Var, (byte) 23);
            case 24:
                return new kh1((fh4) this.k0, (zq5) obj2, ek1Var, (byte) 24);
            case 25:
                return new kh1((fw0) this.k0, (Context) obj2, ek1Var, (byte) 25);
            case 26:
                return new kh1((Context) this.k0, (vl4) obj2, ek1Var, (byte) 26);
            case 27:
                return new kh1((h13) this.k0, (Context) obj2, ek1Var, (byte) 27);
            case 28:
                return new kh1((c86) this.k0, (zq5) obj2, ek1Var, (byte) 28);
            default:
                return new kh1((wp7) this.k0, (Context) obj2, ek1Var, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x009f -> B:29:0x00a3). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        bk0 bk0Var;
        Object objA;
        Object objH0;
        Object objX0;
        Object objI;
        Object objB;
        Object objE;
        byte b = 7;
        int i = 10;
        byte b2 = 2;
        int i2 = 0;
        byte b3 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                v13 v13Var = (v13) this.k0;
                mo6 mo6Var = (mo6) this.l0;
                this.j0 = true;
                Object objL = v13Var.l(mo6Var, this);
                return objL == jm1Var ? jm1Var : objL;
            case 1:
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                v13 v13Var2 = (v13) this.k0;
                Object obj2 = ((ad7) this.l0).X;
                this.j0 = true;
                Object objL2 = v13Var2.l(obj2, this);
                return objL2 == jm1Var2 ? jm1Var2 : objL2;
            case 2:
                jm1 jm1Var3 = jm1.X;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    b69 b69Var = (b69) this.k0;
                    gy5 gy5Var = b69Var.b;
                    long j = b69Var.l().b;
                    int i3 = q79.c;
                    int iN = gy5Var.n((int) (j >> 32));
                    rc4 rc4Var = b69Var.d;
                    d79 d79VarD = rc4Var != null ? rc4Var.d() : null;
                    d79VarD.getClass();
                    c79 c79Var = d79VarD.a;
                    qc7 qc7VarC = c79Var.c(v62.B(iN, 0, c79Var.a.a.Y.length()));
                    bf0 bf0Var = (bf0) this.l0;
                    this.j0 = true;
                    if (bf0Var.a(qc7VarC, this) == jm1Var3) {
                        return jm1Var3;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 3:
                jm1 jm1Var4 = jm1.X;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    vn6 vn6Var = (vn6) this.k0;
                    ll1 ll1Var = new ll1((b69) this.l0, b3);
                    this.j0 = true;
                    if (ly8.e(vn6Var, null, null, null, ll1Var, this, 7) == jm1Var4) {
                        return jm1Var4;
                    }
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 4:
                jm1 jm1Var5 = jm1.X;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(3000L, this) == jm1Var5) {
                        return jm1Var5;
                    }
                } else {
                    if (!z5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                po1 po1Var = po1.a;
                po1.f((bq) this.l0, (AuvalysApp) this.k0);
                return dj9.a;
            case 5:
                jm1 jm1Var6 = jm1.X;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    if (((Boolean) ((zq5) this.k0).getValue()).booleanValue()) {
                        j9 j9Var = new j9((lq7) this.l0, objArr == true ? 1 : 0, (byte) 8);
                        this.j0 = true;
                        if (c0a.x(700L, j9Var, this) == jm1Var6) {
                            return jm1Var6;
                        }
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 6:
                dq1 dq1Var = (dq1) this.l0;
                im1 im1Var = (im1) this.k0;
                jm1 jm1Var7 = jm1.X;
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    js2 js2VarQ0 = dq1Var.a.q0(dg6.g);
                    s6 s6Var = new s6((Object) dq1Var, (Object) im1Var, (ek1) (objArr2 == true ? 1 : 0), (byte) 6);
                    this.k0 = null;
                    this.j0 = true;
                    if (k02.p(js2VarQ0, s6Var, this) == jm1Var7) {
                        return jm1Var7;
                    }
                } else {
                    if (!z7) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 7:
                jm1 jm1Var8 = jm1.X;
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    ms1 ms1Var = (ms1) this.k0;
                    zh0 zh0Var = bi1.g;
                    List list = (List) this.l0;
                    this.j0 = true;
                    if (zh0Var.v(list, ms1Var, this) == jm1Var8) {
                        return jm1Var8;
                    }
                } else {
                    if (!z8) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 8:
                jm1 jm1Var9 = jm1.X;
                boolean z9 = this.j0;
                if (z9) {
                    if (z9) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                v13 v13Var3 = (v13) this.k0;
                Object obj3 = ((sr1) this.l0).b;
                this.j0 = true;
                Object objL3 = v13Var3.l(obj3, this);
                return objL3 == jm1Var9 ? jm1Var9 : objL3;
            case 9:
                jm1 jm1Var10 = jm1.X;
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    ci5 ci5Var = (ci5) this.k0;
                    xs1 xs1Var = (xs1) this.l0;
                    this.j0 = true;
                    if (xs1Var.c(ci5Var, this) == jm1Var10) {
                        return jm1Var10;
                    }
                } else {
                    if (!z10) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                jm1 jm1Var11 = jm1.X;
                boolean z11 = this.j0;
                if (!z11) {
                    x32.R(obj);
                    gv1 gv1Var = (gv1) this.k0;
                    kr5 kr5Var = gv1Var.c;
                    fv1 fv1Var = gv1Var.b;
                    fr5 fr5Var = fr5.Y;
                    yb ybVar = (yb) this.l0;
                    this.j0 = true;
                    kr5Var.getClass();
                    if (r55.G(new v20(fr5Var, kr5Var, ybVar, fv1Var, null), this) == jm1Var11) {
                        return jm1Var11;
                    }
                } else {
                    if (!z11) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                jm1 jm1Var12 = jm1.X;
                boolean z12 = this.j0;
                if (z12) {
                    if (z12) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                pz1 pz1VarE = ((xz1) this.k0).j().e((List) this.l0);
                this.j0 = true;
                Object objG = ((ed1) pz1VarE).g(this);
                return objG == jm1Var12 ? jm1Var12 : objG;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                jm1 jm1Var13 = jm1.X;
                boolean z13 = this.j0;
                if (!z13) {
                    x32.R(obj);
                    tp0 tp0Var = (tp0) ((eq) this.k0).Z;
                    jo0 jo0Var = ((y53) this.l0).a;
                    this.j0 = true;
                    synchronized (tp0Var.c) {
                        if (tp0Var.d) {
                            throw new IllegalStateException("Check failed.");
                        }
                        bk0Var = ((pm0) tp0Var.a.x.get()).d;
                    }
                    if (bk0Var == null) {
                        qi0.p("Required value was null.");
                        return null;
                    }
                    objA = bk0Var.a(jo0Var, this);
                    if (objA == jm1Var13) {
                        return jm1Var13;
                    }
                } else {
                    if (!z13) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objA = obj;
                }
                y53 y53Var = (y53) this.l0;
                xg1 xg1Var = (xg1) objA;
                int i4 = xg1Var.a;
                if (o32.P(3, "CXCP")) {
                    List list2 = y53Var.a.b;
                    ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        List<q36> list3 = ((hr0) it.next()).a;
                        ArrayList arrayList2 = new ArrayList(j81.r0(list3, i));
                        for (q36 q36Var : list3) {
                            arrayList2.add("size=" + q36Var.a + ", format=" + nn8.a(q36Var.b) + ", dynamicRangeProfile" + q36Var.f);
                        }
                        arrayList.add(arrayList2);
                        i = 10;
                    }
                    String str = i4 == 1 ? "SUPPORTED" : i4 == 2 ? "UNSUPPORTED" : "UNKNOWN";
                    Log.d("CXCP", "FeatureCombinationQueryImpl#isSupported: result = " + str + " for sessionParameters = " + y53Var.a.g + " and streams = " + arrayList);
                }
                return Boolean.valueOf(xg1Var.a == 1);
            case 13:
                xq2 xq2Var = (xq2) this.k0;
                jm1 jm1Var14 = jm1.X;
                boolean z14 = this.j0;
                if (!z14) {
                    x32.R(obj);
                    m6 m6VarO = m52.O(new by1(xq2Var, (pj8) this.l0, b));
                    s6 s6Var2 = new s6(xq2Var, (ek1) null);
                    this.j0 = true;
                    if (k02.p(m6VarO, s6Var2, this) == jm1Var14) {
                        return jm1Var14;
                    }
                } else {
                    if (!z14) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 14:
                gw6 gw6Var = (gw6) this.k0;
                jm1 jm1Var15 = jm1.X;
                boolean z15 = this.j0;
                if (z15) {
                    if (z15) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                sj8 sj8Var = (sj8) this.l0;
                os2 os2Var = new os2(gw6Var, z ? (byte) 1 : (byte) 0);
                this.k0 = null;
                this.j0 = true;
                sj8Var.a(os2Var, this);
                return jm1Var15;
            case 15:
                jm1 jm1Var16 = jm1.X;
                boolean z16 = this.j0;
                if (!z16) {
                    x32.R(obj);
                    js2 js2VarF = l80.F(m52.O(new v03((v66) this.k0, z ? (byte) 1 : (byte) 0)));
                    bj bjVar = new bj((th6) this.l0, b);
                    this.j0 = true;
                    if (js2VarF.a(bjVar, this) == jm1Var16) {
                        return jm1Var16;
                    }
                } else {
                    if (!z16) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 16:
                ej6 ej6Var = (ej6) this.l0;
                js2 js2Var = (js2) this.k0;
                jm1 jm1Var17 = jm1.X;
                boolean z17 = this.j0;
                try {
                    if (!z17) {
                        x32.R(obj);
                        b13 b13Var = new b13(ej6Var, v62.A(((Number) ej6Var.b.e()).floatValue(), 0.0f, 1.0f), z ? (byte) 1 : (byte) 0);
                        this.k0 = null;
                        this.j0 = true;
                        if (js2Var.a(b13Var, this) == jm1Var17) {
                            return jm1Var17;
                        }
                    } else {
                        if (!z17) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    ej6Var.b();
                    return dj9.a;
                } catch (CancellationException e) {
                    ej6.a(ej6Var, 1.0f, ej6Var.u, 0.0f, 12);
                    throw e;
                }
            case 17:
                xb8 xb8Var = (xb8) this.l0;
                jm1 jm1Var18 = jm1.X;
                boolean z18 = this.j0;
                if (!z18) {
                    x32.R(obj);
                    pz1 pz1VarJ = ((r81) this.k0).J(xb8Var.a);
                    this.j0 = true;
                    objH0 = pz1VarJ.h0(this);
                    if (objH0 == jm1Var18) {
                        return jm1Var18;
                    }
                } else {
                    if (!z18) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objH0 = obj;
                }
                List list4 = (List) objH0;
                if (list4 == null) {
                    return null;
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    n81.v0(arrayList3, ((m38) it2.next()).b);
                }
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                int size = arrayList3.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj4 = arrayList3.get(i5);
                    i5++;
                    if (obj4 instanceof oc9) {
                        arrayList5.add(obj4);
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj5 = arrayList5.get(i6);
                    i6++;
                    oc9 oc9Var = (oc9) obj5;
                    if (!oc9Var.k && !tt3.o0(oc9Var.a, xb8Var.a)) {
                        arrayList6.add(obj5);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int size3 = arrayList6.size();
                int i7 = 0;
                while (i7 < size3) {
                    Object obj6 = arrayList6.get(i7);
                    i7++;
                    if (hashSet.add(((oc9) obj6).a)) {
                        arrayList7.add(obj6);
                    }
                }
                arrayList4.addAll(i81.m1(arrayList7, 10));
                ArrayList arrayList8 = new ArrayList();
                int size4 = arrayList3.size();
                int i8 = 0;
                while (i8 < size4) {
                    Object obj7 = arrayList3.get(i8);
                    i8++;
                    if (obj7 instanceof bc) {
                        arrayList8.add(obj7);
                    }
                }
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList9 = new ArrayList();
                int size5 = arrayList8.size();
                int i9 = 0;
                while (i9 < size5) {
                    Object obj8 = arrayList8.get(i9);
                    i9++;
                    if (hashSet2.add(((bc) obj8).a)) {
                        arrayList9.add(obj8);
                    }
                }
                arrayList4.addAll(i81.m1(arrayList9, 5));
                ArrayList arrayList10 = new ArrayList();
                int size6 = arrayList3.size();
                int i10 = 0;
                while (i10 < size6) {
                    Object obj9 = arrayList3.get(i10);
                    i10++;
                    if (obj9 instanceof yt) {
                        arrayList10.add(obj9);
                    }
                }
                HashSet hashSet3 = new HashSet();
                ArrayList arrayList11 = new ArrayList();
                int size7 = arrayList10.size();
                int i11 = 0;
                while (i11 < size7) {
                    Object obj10 = arrayList10.get(i11);
                    i11++;
                    if (hashSet3.add(((yt) obj10).a)) {
                        arrayList11.add(obj10);
                    }
                }
                arrayList4.addAll(i81.m1(arrayList11, 3));
                ArrayList arrayList12 = new ArrayList();
                int size8 = arrayList3.size();
                int i12 = 0;
                while (i12 < size8) {
                    Object obj11 = arrayList3.get(i12);
                    i12++;
                    if (obj11 instanceof nj6) {
                        arrayList12.add(obj11);
                    }
                }
                ArrayList arrayList13 = new ArrayList();
                int size9 = arrayList12.size();
                int i13 = 0;
                while (i13 < size9) {
                    Object obj12 = arrayList12.get(i13);
                    i13++;
                    if (!((nj6) obj12).f) {
                        arrayList13.add(obj12);
                    }
                }
                HashSet hashSet4 = new HashSet();
                ArrayList arrayList14 = new ArrayList();
                int size10 = arrayList13.size();
                while (i2 < size10) {
                    Object obj13 = arrayList13.get(i2);
                    i2++;
                    if (hashSet4.add(((nj6) obj13).a)) {
                        arrayList14.add(obj13);
                    }
                }
                arrayList4.addAll(i81.m1(arrayList14, 3));
                Collections.shuffle(arrayList4);
                return new hm5(u06.m("more:song:", xb8Var.a), xk1.k(xb8Var), arrayList4);
            case 18:
                Context context = (Context) this.k0;
                dj9 dj9Var = dj9.a;
                un3 un3Var = un3.a;
                jm1 jm1Var19 = jm1.X;
                boolean z19 = this.j0;
                try {
                    if (!z19) {
                        x32.R(obj);
                        e86 e86Var = bo3.a;
                        Uri uri = (Uri) this.l0;
                        this.j0 = true;
                        px1 px1Var = w32.a;
                        objX0 = rr5.x0(mw1.Z, new c70(context, uri, objArr3 == true ? 1 : 0, b2), this);
                        if (objX0 == jm1Var19) {
                            return jm1Var19;
                        }
                    } else {
                        if (!z19) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objX0 = obj;
                    }
                    hq1 hq1VarI = ah.I((String) objX0);
                    if (hq1VarI.b.isEmpty() || hq1VarI.a == 0) {
                        Handler handler = io5.a;
                        io5.a(context, R.string.backup_csv_empty, new Object[0], false);
                        bo3.b(un3Var);
                    } else {
                        e86 e86Var2 = bo3.a;
                        bo3.b(new vn3(hq1VarI, fq1.a(hq1VarI)));
                    }
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception e3) {
                    Log.w("AuvalysImport", "reading CSV failed", e3);
                    Handler handler2 = io5.a;
                    io5.a(context, R.string.backup_file_unreadable, new Object[0], false);
                    bo3.b(un3Var);
                }
                return dj9Var;
            case 19:
                jm1 jm1Var20 = jm1.X;
                boolean z20 = this.j0;
                if (!z20) {
                    x32.R(obj);
                    aj0 aj0Var = (aj0) this.k0;
                    ew3 ew3VarQ = ky3.q((bv6) this.l0, k02.O(aj0Var));
                    this.j0 = true;
                    if (ky3.p(aj0Var, ew3VarQ, this) == jm1Var20) {
                        return jm1Var20;
                    }
                } else {
                    if (!z20) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 20:
                zq5 zq5Var = (zq5) this.l0;
                jm1 jm1Var21 = jm1.X;
                boolean z21 = this.j0;
                if (!z21) {
                    x32.R(obj);
                    ArrayList arrayList15 = ky3.a;
                    if (((Boolean) zq5Var.getValue()).booleanValue()) {
                        long j2 = (long) ((((ew3) this.k0).K + 2.0f) * 1000.0f);
                        this.j0 = true;
                        if (s38.z0(j2, this) == jm1Var21) {
                            return jm1Var21;
                        }
                    }
                    return dj9.a;
                }
                if (!z21) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                ArrayList arrayList16 = ky3.a;
                zq5Var.setValue(Boolean.FALSE);
                return dj9.a;
            case 21:
                k94 k94Var = (k94) this.l0;
                e86 e86Var3 = k94Var.d;
                jm1 jm1Var22 = jm1.X;
                boolean z22 = this.j0;
                if (!z22) {
                    x32.R(obj);
                    c94 c94Var = new c94((kq7) this.k0, k94Var, z ? (byte) 1 : (byte) 0);
                    ya4 ya4Var = k94.u;
                    int i14 = ((x84) e86Var3.getValue()).j * 100;
                    r02 r02Var = ((x84) e86Var3.getValue()).i;
                    this.j0 = true;
                    if (w02.r(c94Var, 0, i14, r02Var, this) == jm1Var22) {
                        return jm1Var22;
                    }
                } else {
                    if (!z22) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 22:
                jm1 jm1Var23 = jm1.X;
                boolean z23 = this.j0;
                if (!z23) {
                    x32.R(obj);
                    vn6 vn6Var2 = (vn6) this.k0;
                    sa4 sa4Var = new sa4((v66) this.l0, objArr4 == true ? 1 : 0, z ? (byte) 1 : (byte) 0);
                    this.j0 = true;
                    if (n72.k(vn6Var2, sa4Var, this) == jm1Var23) {
                        return jm1Var23;
                    }
                } else {
                    if (!z23) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 23:
                jm1 jm1Var24 = jm1.X;
                boolean z24 = this.j0;
                if (z24) {
                    if (z24) {
                        throw wl1.d(obj);
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                jc4 jc4Var = (jc4) this.k0;
                yb ybVar2 = (yb) this.l0;
                this.j0 = true;
                ze6.a(jc4Var, ybVar2, this);
                return jm1Var24;
            case 24:
                jm1 jm1Var25 = jm1.X;
                boolean z25 = this.j0;
                if (z25) {
                    if (z25) {
                        throw wl1.d(obj);
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                f28 f28Var = ag4.a;
                dk0 dk0Var = new dk0((fh4) this.k0, (zq5) this.l0, (byte) 9);
                this.j0 = true;
                f28Var.a(dk0Var, this);
                return jm1Var25;
            case 25:
                jm1 jm1Var26 = jm1.X;
                boolean z26 = this.j0;
                if (!z26) {
                    x32.R(obj);
                    fw0 fw0Var = (fw0) this.k0;
                    this.j0 = true;
                    fw0Var.getClass();
                    objI = sl4.a.i(this);
                    if (objI == jm1Var26) {
                        return jm1Var26;
                    }
                } else {
                    if (!z26) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objI = obj;
                }
                vr4 vr4Var = (vr4) objI;
                if (vr4Var instanceof ur4) {
                    e86 e86Var4 = jb9.a;
                    Context context2 = (Context) this.l0;
                    ur4 ur4Var = (ur4) vr4Var;
                    String str2 = ur4Var.a;
                    Long l = ur4Var.b;
                    str2.getClass();
                    wl1.x(context2, (str2.equals("bad_request") || str2.equals("not_in_room")) ? R.string.live_chat_invite_failed : a52.p(str2, l, true), null);
                }
                return dj9.a;
            case 26:
                vl4 vl4Var = (vl4) this.l0;
                Context context3 = (Context) this.k0;
                jm1 jm1Var27 = jm1.X;
                boolean z27 = this.j0;
                if (!z27) {
                    x32.R(obj);
                    sl4 sl4Var = sl4.a;
                    this.j0 = true;
                    if (sl4Var.b(context3, vl4Var, this) == jm1Var27) {
                        return jm1Var27;
                    }
                } else {
                    if (!z27) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                e86 e86Var5 = jb9.a;
                String str3 = vl4Var.b;
                if (str3 == null) {
                    str3 = vl4Var.c;
                }
                String string = context3.getString(R.string.live_blocked, str3);
                string.getClass();
                jb9.b(string, null);
                return dj9.a;
            case 27:
                Context context4 = (Context) this.l0;
                jm1 jm1Var28 = jm1.X;
                boolean z28 = this.j0;
                if (!z28) {
                    x32.R(obj);
                    h13 h13Var = (h13) this.k0;
                    this.j0 = true;
                    objB = h13Var.b(this);
                    if (objB == jm1Var28) {
                        return jm1Var28;
                    }
                } else {
                    if (!z28) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objB = obj;
                }
                vr4 vr4Var2 = (vr4) objB;
                if (vr4Var2 instanceof tr4) {
                    e86 e86Var6 = jb9.a;
                    wl1.x(context4, R.string.live_mod_done, null);
                } else {
                    k02.H(context4, vr4Var2);
                }
                return dj9.a;
            case 28:
                zq5 zq5Var2 = (zq5) this.l0;
                c86 c86Var = (c86) this.k0;
                jm1 jm1Var29 = jm1.X;
                boolean z29 = this.j0;
                if (!z29) {
                    x32.R(obj);
                    rr4 rr4Var = rr4.a;
                    c86Var.i(SystemClock.elapsedRealtime());
                    if (c86Var.h() < ((Number) zq5Var2.getValue()).longValue()) {
                    }
                } else {
                    if (!z29) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    rr4 rr4Var2 = rr4.a;
                    c86Var.i(SystemClock.elapsedRealtime());
                    if (c86Var.h() < ((Number) zq5Var2.getValue()).longValue()) {
                        long jMin = Math.min(250L, ((Number) zq5Var2.getValue()).longValue() - c86Var.h());
                        this.j0 = true;
                        if (s38.z0(jMin, this) == jm1Var29) {
                            return jm1Var29;
                        }
                        rr4 rr4Var22 = rr4.a;
                        c86Var.i(SystemClock.elapsedRealtime());
                        if (c86Var.h() < ((Number) zq5Var2.getValue()).longValue()) {
                            return dj9.a;
                        }
                    }
                }
            default:
                jm1 jm1Var30 = jm1.X;
                boolean z30 = this.j0;
                if (!z30) {
                    x32.R(obj);
                    gs4 gs4Var = gs4.a;
                    this.j0 = true;
                    objE = gs4Var.e(this);
                    if (objE == jm1Var30) {
                        return jm1Var30;
                    }
                } else {
                    if (!z30) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objE = obj;
                }
                vr4 vr4Var3 = (vr4) objE;
                if (vr4Var3 instanceof tr4) {
                    ((wp7) this.k0).f.a();
                } else {
                    k02.H((Context) this.l0, vr4Var3);
                }
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kh1(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kh1(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
    }
}
