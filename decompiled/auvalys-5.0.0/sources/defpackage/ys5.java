package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.playback.PlaybackService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ys5 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public Object k0;
    public Object l0;
    public /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys5(bq bqVar, fk6 fk6Var, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 9;
        this.l0 = bqVar;
        this.m0 = fk6Var;
        this.k0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((ys5) o((ek1) obj2, (List) obj)).q(dj9Var);
            case 6:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((ys5) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 9:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 17:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 18:
                return ((ys5) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 19:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 20:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 21:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 22:
                return ((ys5) o((ek1) obj2, (cr7) obj)).q(dj9Var);
            case 23:
                return ((ys5) o((ek1) obj2, (kq7) obj)).q(dj9Var);
            case 24:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 25:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 26:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 27:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 28:
                return ((ys5) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            default:
                return ((ys5) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new ys5((zq5) this.k0, (um) this.l0, (zt5) this.m0, ek1Var, (byte) 0);
            case 1:
                return new ys5((fj6) this.k0, (boolean[]) this.l0, (b86) this.m0, ek1Var, (byte) 1);
            case 2:
                ys5 ys5Var = new ys5(this.l0, this.m0, ek1Var, (byte) 2);
                ys5Var.k0 = obj;
                return ys5Var;
            case 3:
                return new ys5((bq) this.k0, (bb6) this.l0, (za6) this.m0, ek1Var, (byte) 3);
            case 4:
                return new ys5((bq) this.k0, (bb6) this.l0, (vy2) this.m0, ek1Var, (byte) 4);
            case 5:
                ys5 ys5Var2 = new ys5(this.l0, this.m0, ek1Var, (byte) 5);
                ys5Var2.k0 = obj;
                return ys5Var2;
            case 6:
                ys5 ys5Var3 = new ys5(this.l0, this.m0, ek1Var, (byte) 6);
                ys5Var3.k0 = obj;
                return ys5Var3;
            case 7:
                return new ys5((aj0) this.k0, (PlaybackService) this.l0, (ad7) this.m0, ek1Var, (byte) 7);
            case 8:
                ys5 ys5Var4 = new ys5((zq5) this.k0, ek1Var);
                ys5Var4.m0 = obj;
                return ys5Var4;
            case 9:
                return new ys5((bq) this.l0, (fk6) this.m0, (zq5) this.k0, ek1Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                ys5 ys5Var5 = new ys5(this.l0, this.m0, ek1Var, (byte) 10);
                ys5Var5.k0 = obj;
                return ys5Var5;
            case DictionaryEntry.READING /* 11 */:
                return new ys5(this.l0, this.m0, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ys5 ys5Var6 = new ys5(this.l0, this.m0, ek1Var, (byte) 12);
                ys5Var6.k0 = obj;
                return ys5Var6;
            case 13:
                return new ys5((aj0) this.k0, (du6) this.l0, this.m0, ek1Var, (byte) 13);
            case 14:
                return new ys5((w30) this.k0, this.l0, (ed1) this.m0, ek1Var, (byte) 14);
            case 15:
                ys5 ys5Var7 = new ys5(this.l0, this.m0, ek1Var, (byte) 15);
                ys5Var7.k0 = obj;
                return ys5Var7;
            case 16:
                ys5 ys5Var8 = new ys5(this.l0, this.m0, ek1Var, (byte) 16);
                ys5Var8.k0 = obj;
                return ys5Var8;
            case 17:
                ys5 ys5Var9 = new ys5(this.l0, this.m0, ek1Var, (byte) 17);
                ys5Var9.k0 = obj;
                return ys5Var9;
            case 18:
                ys5 ys5Var10 = new ys5(this.m0, ek1Var, (byte) 18);
                ys5Var10.l0 = obj;
                return ys5Var10;
            case 19:
                ys5 ys5Var11 = new ys5(this.m0, ek1Var, (byte) 19);
                ys5Var11.l0 = obj;
                return ys5Var11;
            case 20:
                ys5 ys5Var12 = new ys5(this.l0, this.m0, ek1Var, (byte) 20);
                ys5Var12.k0 = obj;
                return ys5Var12;
            case 21:
                ys5 ys5Var13 = new ys5(this.l0, this.m0, ek1Var, (byte) 21);
                ys5Var13.k0 = obj;
                return ys5Var13;
            case 22:
                ys5 ys5Var14 = new ys5(this.l0, this.m0, ek1Var, (byte) 22);
                ys5Var14.k0 = obj;
                return ys5Var14;
            case 23:
                ys5 ys5Var15 = new ys5(this.l0, this.m0, ek1Var, (byte) 23);
                ys5Var15.k0 = obj;
                return ys5Var15;
            case 24:
                ys5 ys5Var16 = new ys5(this.l0, this.m0, ek1Var, (byte) 24);
                ys5Var16.k0 = obj;
                return ys5Var16;
            case 25:
                ys5 ys5Var17 = new ys5((pj8) this.m0, (um) this.l0, ek1Var);
                ys5Var17.k0 = obj;
                return ys5Var17;
            case 26:
                return new ys5((bq) this.k0, (String) this.l0, (List) this.m0, ek1Var, (byte) 26);
            case 27:
                ys5 ys5Var18 = new ys5(this.l0, this.m0, ek1Var, (byte) 27);
                ys5Var18.k0 = obj;
                return ys5Var18;
            case 28:
                ys5 ys5Var19 = new ys5(this.m0, ek1Var, (byte) 28);
                ys5Var19.l0 = obj;
                return ys5Var19;
            default:
                return new ys5(this.m0, ek1Var, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02fc  */
    /* JADX WARN: Type inference failed for: r10v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v91, types: [t14] */
    /* JADX WARN: Type inference failed for: r1v92 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Object tg7Var;
        Object objX0;
        e78 e78Var;
        long jElapsedRealtime;
        Object tg7Var2;
        Object objA1;
        Object objA;
        ad7 ad7Var;
        Object tg7Var3;
        Object objA2;
        Object objX02;
        Object objX03;
        yi8 yi8Var;
        Object objB;
        ed1 ed1Var;
        ed1 ed1Var2;
        Object objL;
        Throwable thA;
        Object tg7Var4;
        Object objO1;
        Object tg7Var5;
        Object objK;
        Object objX04;
        nm8 nm8Var;
        or5 or5Var;
        ?? r1 = 28;
        char c = 28;
        char c2 = 28;
        byte b = 4;
        byte b2 = 2;
        byte b3 = 10;
        int i = 0;
        boolean z = false;
        byte b4 = 3;
        byte b5 = 1;
        yt ytVar = null;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    zq5 zq5Var = (zq5) this.k0;
                    List list = ot5.a;
                    if (!((Boolean) zq5Var.getValue()).booleanValue()) {
                        ll llVar = new ll((um) this.l0, (zt5) this.m0, , (byte) 9);
                        this.j0 = true;
                        if (k02.u(this, llVar) == jm1Var) {
                            return jm1Var;
                        }
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 1:
                jm1 jm1Var2 = jm1.X;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    m6 m6VarO = m52.O(new an((fj6) this.k0, (byte) 3));
                    s6 s6Var = new s6(this.l0, this.m0, (ek1) , (byte) 13);
                    this.j0 = true;
                    if (k02.p(m6VarO, s6Var, this) == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 2:
                jm1 jm1Var3 = jm1.X;
                boolean z4 = this.j0;
                try {
                    if (!z4) {
                        x32.R(obj);
                        bq bqVar = (bq) this.l0;
                        z66 z66Var = (z66) this.m0;
                        aj0 aj0Var = bqVar.e;
                        this.k0 = null;
                        this.j0 = true;
                        if (aj0Var.B1(z66Var, this) == jm1Var3) {
                            return jm1Var3;
                        }
                    } else {
                        if (!z4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                } catch (Throwable unused) {
                }
                return dj9.a;
            case 3:
                jm1 jm1Var4 = jm1.X;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    aj0 aj0Var2 = ((bq) this.k0).e;
                    z66 z66Var2 = new z66((bb6) this.l0, (za6) this.m0, b4);
                    this.j0 = true;
                    if (aj0Var2.B1(z66Var2, this) == jm1Var4) {
                        return jm1Var4;
                    }
                } else {
                    if (!z5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 4:
                jm1 jm1Var5 = jm1.X;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    aj0 aj0Var3 = ((bq) this.k0).e;
                    z66 z66Var3 = new z66((bb6) this.l0, (vy2) this.m0, b);
                    this.j0 = true;
                    if (aj0Var3.B1(z66Var3, this) == jm1Var5) {
                        return jm1Var5;
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 5:
                vc7 vc7Var = (vc7) this.m0;
                hb2 hb2Var = (hb2) this.l0;
                List list2 = (List) this.k0;
                jm1 jm1Var6 = jm1.X;
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    Log.d("PipePresenceSrc", "Flow emitted new camera set: ".concat(i81.Q0(list2, null, null, null, null, 63)));
                    if (!((AtomicBoolean) hb2Var.h).get()) {
                        tt3.q0(Log.d("PipePresenceSrc", "Ignoring camera update because monitoring is stopped."));
                    } else if (vc7Var.X) {
                        Log.i("PipePresenceSrc", "Handling first camera set, triggering fresh query.");
                        tk4 tk4VarC = hb2Var.c();
                        this.k0 = null;
                        this.j0 = true;
                        if (t32.n(tk4VarC, this) == jm1Var6) {
                            return jm1Var6;
                        }
                    } else {
                        hb2Var.g(list2, null);
                    }
                    return dj9.a;
                }
                if (!z7) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                vc7Var.X = false;
                return dj9.a;
            case 6:
                jm1 jm1Var7 = jm1.X;
                boolean z8 = this.j0;
                try {
                    if (!z8) {
                        x32.R(obj);
                        j27 j27Var = ((PlaybackService) this.m0).B0;
                        if (j27Var == null) {
                            tt3.N0("queue");
                            throw null;
                        }
                        this.k0 = null;
                        this.j0 = true;
                        px1 px1Var = w32.a;
                        objX0 = rr5.x0(mw1.Z, new g27(j27Var, , b5), this);
                        if (objX0 == jm1Var7) {
                            return jm1Var7;
                        }
                    } else {
                        if (!z8) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objX0 = obj;
                    }
                    tg7Var = (hg9) objX0;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                hg9 hg9Var = (hg9) (tg7Var instanceof tg7 ? 0 : tg7Var);
                lz7 lz7Var = (lz7) this.l0;
                if (hg9Var == null) {
                    lz7Var.l(new UnsupportedOperationException("nothing to resume"));
                } else {
                    lz7Var.k(new nd5((List) hg9Var.X, ((Number) hg9Var.Y).intValue(), ((Number) hg9Var.Z).longValue()));
                }
                return dj9.a;
            case 7:
                dj9 dj9Var = dj9.a;
                aj0 aj0Var4 = (aj0) this.k0;
                jm1 jm1Var8 = jm1.X;
                boolean z9 = this.j0;
                if (!z9) {
                    x32.R(obj);
                    js2 js2VarQ0 = aj0Var4.q0(dg6.b);
                    js2 js2VarQ02 = aj0Var4.q0(dg6.c);
                    js2 js2VarQ03 = aj0Var4.q0(dg6.e);
                    js2 js2VarQ04 = aj0Var4.q0(dg6.f);
                    mg6 mg6Var = new mg6(5, null);
                    js2[] js2VarArr = {js2VarQ0, js2VarQ02, js2VarQ03, js2VarQ04};
                    ng6 ng6Var = new ng6((PlaybackService) this.l0, (ad7) this.m0, z ? 1 : 0);
                    this.j0 = true;
                    Object objS = y76.s(this, new dk0(new yc7(), ng6Var, b4), i40.i0, new ct2((ek1) , mg6Var, b2), js2VarArr);
                    if (objS != jm1Var8) {
                        objS = dj9Var;
                    }
                    if (objS != jm1Var8) {
                        objS = dj9Var;
                    }
                    if (objS == jm1Var8) {
                        return jm1Var8;
                    }
                } else {
                    if (!z9) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var;
            case 8:
                fw6 fw6Var = (fw6) this.m0;
                jm1 jm1Var9 = jm1.X;
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    e78Var = (e78) ((zq5) this.k0).getValue();
                    if (!(e78Var instanceof b78)) {
                        fw6Var.setValue(null);
                        return dj9.a;
                    }
                } else {
                    if (!z10) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e78Var = (e78) this.l0;
                    x32.R(obj);
                }
                do {
                    long jElapsedRealtime2 = ((b78) e78Var).a - SystemClock.elapsedRealtime();
                    if (jElapsedRealtime2 < 0) {
                        jElapsedRealtime2 = 0;
                    }
                    fw6Var.setValue(new Long(jElapsedRealtime2));
                    jElapsedRealtime = 1000 - (SystemClock.elapsedRealtime() % 1000);
                    this.m0 = fw6Var;
                    this.l0 = e78Var;
                    this.j0 = true;
                } while (s38.z0(jElapsedRealtime, this) != jm1Var9);
                return jm1Var9;
            case 9:
                jm1 jm1Var10 = jm1.X;
                boolean z11 = this.j0;
                if (!z11) {
                    x32.R(obj);
                    il6 il6Var = il6.a;
                    bq bqVar2 = (bq) this.l0;
                    String str = ((fk6) this.m0).a;
                    String str2 = (String) ((zq5) this.k0).getValue();
                    this.j0 = true;
                    if (il6Var.p(bqVar2, str, str2, this) == jm1Var10) {
                        return jm1Var10;
                    }
                } else {
                    if (!z11) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                fn6 fn6Var = (fn6) this.l0;
                r98 r98Var = fn6Var.e;
                jm1 jm1Var11 = jm1.X;
                boolean z12 = this.j0;
                try {
                    if (!z12) {
                        x32.R(obj);
                        String str3 = (String) this.m0;
                        aj0 aj0Var5 = fn6Var.b.f;
                        this.k0 = null;
                        this.j0 = true;
                        objA1 = aj0Var5.a1(str3, this);
                        if (objA1 == jm1Var11) {
                            return jm1Var11;
                        }
                    } else {
                        if (!z12) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objA1 = obj;
                    }
                    tg7Var2 = (g76) objA1;
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                boolean z13 = tg7Var2 instanceof tg7;
                Object obj2 = tg7Var2;
                if (z13) {
                    obj2 = null;
                }
                g76 g76Var = (g76) obj2;
                if (g76Var != null) {
                    ArrayList arrayList = new ArrayList(j81.r0(r98Var, 10));
                    ListIterator listIterator = r98Var.listIterator();
                    while (true) {
                        uj8 uj8Var = (uj8) listIterator;
                        if (uj8Var.hasNext()) {
                            arrayList.add(((oc9) uj8Var.next()).a);
                        } else {
                            HashSet hashSetQ1 = i81.q1(arrayList);
                            Iterable iterable = (Iterable) g76Var.X;
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : iterable) {
                                if (!hashSetQ1.contains(((oc9) obj3).a)) {
                                    arrayList2.add(obj3);
                                }
                            }
                            n81.v0(r98Var, arrayList2);
                        }
                    }
                }
                fn6Var.g = g76Var != null ? (String) g76Var.Y : null;
                fn6Var.h.setValue(Boolean.FALSE);
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                jm1 jm1Var12 = jm1.X;
                boolean z14 = this.j0;
                if (!z14) {
                    x32.R(obj);
                    ad7 ad7Var2 = (ad7) this.l0;
                    eo6 eo6Var = (eo6) this.m0;
                    this.k0 = ad7Var2;
                    this.j0 = true;
                    objA = eo6Var.a(this);
                    if (objA == jm1Var12) {
                        return jm1Var12;
                    }
                    ad7Var = ad7Var2;
                } else {
                    if (!z14) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ad7Var = (ad7) this.k0;
                    x32.R(obj);
                    objA = obj;
                }
                ad7Var.X = objA;
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                im1 im1Var = (im1) this.k0;
                jm1 jm1Var13 = jm1.X;
                boolean z15 = this.j0;
                if (z15) {
                    if (z15) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                List list3 = (List) this.l0;
                it6 it6Var = (it6) this.m0;
                ArrayList arrayList3 = new ArrayList(j81.r0(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList3.add(rr5.v(im1Var, null, new qd6((tr6) it.next(), it6Var, , b), 3));
                }
                this.k0 = null;
                this.j0 = true;
                Object objY = oz.Y(arrayList3, this);
                return objY == jm1Var13 ? jm1Var13 : objY;
            case 13:
                jm1 jm1Var14 = jm1.X;
                boolean z16 = this.j0;
                if (!z16) {
                    x32.R(obj);
                    aj0 aj0Var6 = (aj0) this.k0;
                    du6 du6Var = (du6) this.l0;
                    Object obj4 = this.m0;
                    this.j0 = true;
                    if (aj0Var6.q1(du6Var, obj4, this) == jm1Var14) {
                        return jm1Var14;
                    }
                } else {
                    if (!z16) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 14:
                Object obj5 = this.l0;
                jm1 jm1Var15 = jm1.X;
                boolean z17 = this.j0;
                if (!z17) {
                    x32.R(obj);
                    Log.d("CXCP", "PruningProcessingQueue: Processing " + obj5);
                    ag0 ag0Var = (ag0) ((w30) this.k0).c;
                    ed1 ed1Var3 = (ed1) this.m0;
                    this.j0 = true;
                    if (ag0Var.d(obj5, ed1Var3, this) == jm1Var15) {
                        return jm1Var15;
                    }
                } else {
                    if (!z17) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 15:
                jm1 jm1Var16 = jm1.X;
                boolean z18 = this.j0;
                try {
                    if (!z18) {
                        x32.R(obj);
                        r17 r17Var = (r17) this.l0;
                        lu1 lu1Var = (lu1) this.m0;
                        this.k0 = null;
                        this.j0 = true;
                        objA2 = r17Var.a(lu1Var, this);
                        if (objA2 == jm1Var16) {
                            return jm1Var16;
                        }
                    } else {
                        if (!z18) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objA2 = obj;
                    }
                    tg7Var3 = (ax5) objA2;
                } catch (Throwable th3) {
                    tg7Var3 = new tg7(th3);
                }
                if (tg7Var3 instanceof tg7) {
                    return null;
                }
                return tg7Var3;
            case 16:
                yk3 yk3Var = (yk3) this.m0;
                p77 p77Var = (p77) this.l0;
                im1 im1Var2 = (im1) this.k0;
                jm1 jm1Var17 = jm1.X;
                boolean z19 = this.j0;
                if (z19) {
                    if (z19) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                pz1 pz1VarK = k02.x(yk3Var, rr5.v(im1Var2, (zl1) p77Var.a.c.getValue(), new n77(p77Var, yk3Var, , b5), 2)).k();
                this.k0 = null;
                this.j0 = true;
                Object objH0 = pz1VarK.h0(this);
                return objH0 == jm1Var17 ? jm1Var17 : objH0;
            case 17:
                jm1 jm1Var18 = jm1.X;
                boolean z20 = this.j0;
                try {
                    if (!z20) {
                        x32.R(obj);
                        bq bqVar3 = (bq) this.l0;
                        ArrayList arrayList4 = (ArrayList) this.m0;
                        this.k0 = null;
                        this.j0 = true;
                        px1 px1Var2 = w32.a;
                        objX02 = rr5.x0(mw1.Z, new jk8(bqVar3, null, arrayList4), this);
                        if (objX02 == jm1Var18) {
                            return jm1Var18;
                        }
                    } else {
                        if (!z20) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objX02 = obj;
                    }
                    ((Boolean) objX02).getClass();
                } catch (Throwable unused2) {
                }
                return dj9.a;
            case 18:
                fw6 fw6Var2 = (fw6) this.l0;
                jm1 jm1Var19 = jm1.X;
                boolean z21 = this.j0;
                if (!z21) {
                    x32.R(obj);
                    px1 px1Var3 = w32.a;
                    mw1 mw1Var = mw1.Z;
                    vs4 vs4Var = new vs4((wp7) this.m0, , (byte) 26);
                    this.l0 = null;
                    this.k0 = fw6Var2;
                    this.j0 = true;
                    objX03 = rr5.x0(mw1Var, vs4Var, this);
                    if (objX03 == jm1Var19) {
                        return jm1Var19;
                    }
                } else {
                    if (!z21) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fw6Var2 = (fw6) this.k0;
                    x32.R(obj);
                    objX03 = obj;
                }
                fw6Var2.setValue(objX03);
                return dj9.a;
            case 19:
                xa7 xa7Var = (xa7) this.m0;
                im1 im1Var3 = (im1) this.l0;
                jm1 jm1Var20 = jm1.X;
                boolean z22 = this.j0;
                try {
                    if (!z22) {
                        ad7 ad7VarE = yf9.e(obj);
                        yi8 yi8VarY = rr5.Y(im1Var3, null, null, new vs4(ad7VarE, xa7Var, , c), 3);
                        try {
                            s57 s57Var = s57.Z;
                            Context context = xa7Var.a;
                            bq bqVar4 = xa7Var.b;
                            eg egVar = new eg(ad7VarE, (byte) 6);
                            vy5 vy5Var = new vy5(xa7Var, (byte) 14);
                            this.l0 = null;
                            this.k0 = yi8VarY;
                            this.j0 = true;
                            objB = s57Var.B(context, bqVar4, egVar, vy5Var, this);
                            if (objB == jm1Var20) {
                                return jm1Var20;
                            }
                            yi8Var = yi8VarY;
                        } catch (cb7 e) {
                            e = e;
                            yi8Var = yi8VarY;
                            xa7Var.b(new kb7(e.X));
                            yi8Var.j(null);
                            return dj9.a;
                        } catch (CancellationException e2) {
                            throw e2;
                        } catch (Exception unused3) {
                            yi8Var = yi8VarY;
                            xa7Var.b(new kb7(db7.j0));
                            yi8Var.j(null);
                            return dj9.a;
                        } catch (Throwable th4) {
                            th = th4;
                            r1 = yi8VarY;
                            r1.j(null);
                            throw th;
                        }
                    } else {
                        if (!z22) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yi8Var = (yi8) this.k0;
                        try {
                            x32.R(obj);
                            objB = obj;
                        } catch (cb7 e3) {
                            e = e3;
                            xa7Var.b(new kb7(e.X));
                            yi8Var.j(null);
                            return dj9.a;
                        } catch (CancellationException e4) {
                            throw e4;
                        } catch (Exception unused4) {
                            xa7Var.b(new kb7(db7.j0));
                            yi8Var.j(null);
                            return dj9.a;
                        }
                    }
                    za7 za7Var = (za7) objB;
                    xa7Var.b(za7Var != null ? new pb7(za7Var) : mb7.a);
                    yi8Var.j(null);
                    return dj9.a;
                } catch (Throwable th5) {
                    th = th5;
                }
            case 20:
                jm1 jm1Var21 = jm1.X;
                boolean z23 = this.j0;
                if (z23) {
                    if (z23) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                im1 im1Var4 = (im1) this.k0;
                ec7 ec7Var = (ec7) this.l0;
                ql5 ql5Var = (ql5) this.m0;
                this.j0 = true;
                ec7Var.d(im1Var4, ql5Var, this);
                return jm1Var21;
            case 21:
                jm1 jm1Var22 = jm1.X;
                boolean z24 = this.j0;
                if (!z24) {
                    x32.R(obj);
                    im1 im1Var5 = (im1) this.k0;
                    ed1Var = (ed1) this.l0;
                    v13 v13Var = (v13) this.m0;
                    try {
                        this.k0 = ed1Var;
                        this.j0 = true;
                        objL = v13Var.l(im1Var5, this);
                        if (objL == jm1Var22) {
                            return jm1Var22;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        ed1Var2 = ed1Var;
                        ed1Var = ed1Var2;
                        objL = new tg7(th);
                        thA = ug7.a(objL);
                        if (thA == null) {
                        }
                        return dj9.a;
                    }
                } else {
                    if (!z24) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ed1Var2 = (ed1) this.k0;
                    try {
                        x32.R(obj);
                        ed1Var = ed1Var2;
                        objL = obj;
                    } catch (Throwable th7) {
                        th = th7;
                        ed1Var = ed1Var2;
                        objL = new tg7(th);
                        thA = ug7.a(objL);
                        if (thA == null) {
                        }
                        return dj9.a;
                    }
                }
                thA = ug7.a(objL);
                if (thA == null) {
                    ed1Var.X(objL);
                } else {
                    ed1Var.q0(thA);
                }
                return dj9.a;
            case 22:
                jm1 jm1Var23 = jm1.X;
                boolean z25 = this.j0;
                if (!z25) {
                    x32.R(obj);
                    cr7 cr7Var = (cr7) this.k0;
                    yb ybVar = (yb) this.l0;
                    y97 y97Var = new y97(cr7Var, (er7) this.m0, b3);
                    this.j0 = true;
                    if (ybVar.l(y97Var, this) == jm1Var23) {
                        return jm1Var23;
                    }
                } else {
                    if (!z25) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 23:
                jm1 jm1Var24 = jm1.X;
                boolean z26 = this.j0;
                if (!z26) {
                    x32.R(obj);
                    kq7 kq7Var = (kq7) this.k0;
                    er7 er7Var = (er7) this.l0;
                    er7Var.k = kq7Var;
                    v13 v13Var2 = (v13) this.m0;
                    cr7 cr7Var2 = er7Var.l;
                    this.j0 = true;
                    if (v13Var2.l(cr7Var2, this) == jm1Var24) {
                        return jm1Var24;
                    }
                } else {
                    if (!z26) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 24:
                fv fvVar = (fv) this.m0;
                String str4 = fvVar.a;
                jm1 jm1Var25 = jm1.X;
                boolean z27 = this.j0;
                try {
                    if (!z27) {
                        x32.R(obj);
                        aj0 aj0Var7 = ((tr7) this.l0).c;
                        mr7 mr7Var = mr7.ARTISTS;
                        this.k0 = null;
                        this.j0 = true;
                        objO1 = aj0Var7.o1(str4, mr7Var, false, this);
                        if (objO1 == jm1Var25) {
                            return jm1Var25;
                        }
                    } else {
                        if (!z27) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objO1 = obj;
                    }
                    tg7Var4 = (ur7) objO1;
                } catch (Throwable th8) {
                    tg7Var4 = new tg7(th8);
                }
                boolean z28 = tg7Var4 instanceof tg7;
                Object obj6 = tg7Var4;
                if (z28) {
                    obj6 = null;
                }
                ur7 ur7Var = (ur7) obj6;
                if (ur7Var == null) {
                    return null;
                }
                ArrayList arrayList5 = ur7Var.b;
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList5.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj7 = arrayList5.get(i2);
                    i2++;
                    n81.v0(arrayList6, ((m38) obj7).b);
                }
                ArrayList arrayList7 = new ArrayList();
                int size2 = arrayList6.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj8 = arrayList6.get(i3);
                    i3++;
                    if (obj8 instanceof yt) {
                        arrayList7.add(obj8);
                    }
                }
                int size3 = arrayList7.size();
                while (i < size3) {
                    ?? r4 = arrayList7.get(i);
                    i++;
                    yt ytVar2 = (yt) r4;
                    if (!tt3.o0(ytVar2.a, fvVar.b)) {
                        pr7 pr7Var = tr7.p;
                        if (tt3.o0(pr7.g(ytVar2.b), pr7.g(str4))) {
                        }
                    }
                    ytVar = r4;
                    return ytVar;
                }
                return ytVar;
            case 25:
                jm1 jm1Var26 = jm1.X;
                boolean z29 = this.j0;
                if (!z29) {
                    x32.R(obj);
                    im1 im1Var6 = (im1) this.k0;
                    m6 m6VarO2 = m52.O(new hq((pj8) this.m0, (byte) 8));
                    zv3 zv3Var = new zv3((um) this.l0, im1Var6);
                    this.j0 = true;
                    if (m6VarO2.a(zv3Var, this) == jm1Var26) {
                        return jm1Var26;
                    }
                } else {
                    if (!z29) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 26:
                jm1 jm1Var27 = jm1.X;
                boolean z30 = this.j0;
                if (!z30) {
                    x32.R(obj);
                    il6 il6Var2 = il6.a;
                    bq bqVar5 = (bq) this.k0;
                    String str5 = (String) this.l0;
                    List list4 = (List) this.m0;
                    this.j0 = true;
                    if (il6Var2.o(bqVar5, str5, list4, this) == jm1Var27) {
                        return jm1Var27;
                    }
                } else {
                    if (!z30) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 27:
                dj9 dj9Var2 = dj9.a;
                jm1 jm1Var28 = jm1.X;
                boolean z31 = this.j0;
                try {
                    if (!z31) {
                        x32.R(obj);
                        ig8 ig8Var = (ig8) this.l0;
                        x34 x34Var = new x34(he2.X);
                        tb8 tb8Var = new tb8(c2);
                        this.k0 = null;
                        this.j0 = true;
                        objK = ig8.k(ig8Var, "profileAttributes", x34Var, tb8Var, this, 4);
                        if (objK == jm1Var28) {
                            return jm1Var28;
                        }
                    } else {
                        if (!z31) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objK = obj;
                    }
                    tg7Var5 = (th8) objK;
                } catch (Throwable th9) {
                    tg7Var5 = new tg7(th9);
                }
                if (tt3.o0(((ig8) this.l0).a.g, (String) this.m0)) {
                    ig8 ig8Var2 = (ig8) this.l0;
                    String str6 = (String) this.m0;
                    if (!(tg7Var5 instanceof tg7)) {
                        ig8Var2.v = str6;
                        ig8Var2.t.m((th8) tg7Var5);
                    }
                    ig8 ig8Var3 = (ig8) this.l0;
                    String str7 = (String) this.m0;
                    Throwable thA2 = ug7.a(tg7Var5);
                    if (thA2 != null) {
                        if (thA2 instanceof CancellationException) {
                            throw thA2;
                        }
                        ig8Var3.w = new g76(str7, new Long(System.currentTimeMillis()));
                    }
                }
                return dj9Var2;
            case 28:
                fw6 fw6Var3 = (fw6) this.l0;
                jm1 jm1Var29 = jm1.X;
                boolean z32 = this.j0;
                if (!z32) {
                    x32.R(obj);
                    px1 px1Var4 = w32.a;
                    mw1 mw1Var2 = mw1.Z;
                    w50 w50Var = new w50((bq) this.m0, , (byte) 7);
                    this.l0 = null;
                    this.k0 = fw6Var3;
                    this.j0 = true;
                    objX04 = rr5.x0(mw1Var2, w50Var, this);
                    if (objX04 == jm1Var29) {
                        return jm1Var29;
                    }
                } else {
                    if (!z32) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fw6Var3 = (fw6) this.k0;
                    x32.R(obj);
                    objX04 = obj;
                }
                fw6Var3.setValue(objX04);
                return dj9.a;
            default:
                jm1 jm1Var30 = jm1.X;
                boolean z33 = this.j0;
                if (!z33) {
                    x32.R(obj);
                    nm8 nm8Var2 = (nm8) this.m0;
                    or5 or5Var2 = nm8Var2.Z;
                    this.k0 = or5Var2;
                    this.l0 = nm8Var2;
                    this.j0 = true;
                    if (or5Var2.d(this) == jm1Var30) {
                        return jm1Var30;
                    }
                    nm8Var = nm8Var2;
                    or5Var = or5Var2;
                } else {
                    if (!z33) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    nm8Var = (nm8) this.l0;
                    or5Var = (or5) this.k0;
                    x32.R(obj);
                }
                while (!nm8Var.i0.isEmpty()) {
                    try {
                    } catch (Throwable th10) {
                        or5Var.j(null);
                        throw th10;
                    }
                }
                or5Var.j(null);
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys5(zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 8;
        this.k0 = zq5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys5(pj8 pj8Var, um umVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 25;
        this.m0 = pj8Var;
        this.l0 = umVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ys5(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ys5(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ys5(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
        this.m0 = obj3;
    }
}
