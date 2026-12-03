package defpackage;

import android.graphics.Bitmap;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import android.view.ActionMode;
import android.view.KeyEvent;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class g0 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ g0(pa2 pa2Var, sb2 sb2Var, qj0 qj0Var) {
        this.X = (byte) 10;
        Map map = Collections.EMPTY_MAP;
        this.Y = pa2Var;
        this.Z = sb2Var;
        this.h0 = qj0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        Bitmap bitmap = null;
        byte b2 = 0;
        switch (this.X) {
            case 0:
                Throwable th = (Throwable) this.Y;
                h0 h0Var = (h0) this.Z;
                List list = (List) this.h0;
                if (th != null) {
                    h0Var.b.onError(th);
                    return;
                } else {
                    h0Var.b.m(list);
                    return;
                }
            case 1:
                ml mlVar = (ml) this.Y;
                jl jlVar = (jl) this.Z;
                kl klVar = (kl) this.h0;
                ActionMode actionModeStartActionMode = mlVar.a.startActionMode(new is2(jlVar), 1);
                mlVar.h = actionModeStartActionMode;
                if (actionModeStartActionMode == null) {
                    klVar.close();
                    return;
                }
                return;
            case 2:
                AudioTrack audioTrack = (AudioTrack) this.Y;
                Handler handler = (Handler) this.Z;
                mu2 mu2Var = (mu2) this.h0;
                byte b3 = 8;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new x0(mu2Var, b3));
                    }
                    synchronized (w00.p) {
                        try {
                            int i = w00.r - 1;
                            w00.r = i;
                            if (i == 0) {
                                ScheduledExecutorService scheduledExecutorService = w00.q;
                                scheduledExecutorService.getClass();
                                scheduledExecutorService.shutdown();
                                w00.q = null;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new x0(mu2Var, b3));
                    }
                    synchronized (w00.p) {
                        try {
                            int i2 = w00.r - 1;
                            w00.r = i2;
                            if (i2 == 0) {
                                ScheduledExecutorService scheduledExecutorService2 = w00.q;
                                scheduledExecutorService2.getClass();
                                scheduledExecutorService2.shutdown();
                                w00.q = null;
                            }
                            throw th2;
                        } finally {
                        }
                    }
                }
            case 3:
                ((ym0) this.Y).b(xm0.c((km0) this.Z), (eu0) this.h0);
                return;
            case 4:
                ((ym0) this.Y).c(xm0.c((km0) this.Z), (zh0) this.h0);
                return;
            case 5:
                cp0 cp0Var = (cp0) this.Y;
                fq0 fq0Var = (fq0) this.Z;
                String str = (String) this.h0;
                try {
                    cp0Var.r().d(fq0Var);
                    return;
                } catch (RuntimeException e) {
                    o32.E("CameraPresencePrvdr", "Failed to observe camera state for camera: ".concat(str), e);
                    return;
                }
            case 6:
                yx1 yx1Var = (yx1) this.Y;
                Runnable runnable = (Runnable) this.Z;
                Runnable runnable2 = (Runnable) this.h0;
                if (yx1Var.m0) {
                    runnable.run();
                    return;
                } else {
                    runnable2.run();
                    return;
                }
            case 7:
                yx1 yx1Var2 = (yx1) this.Y;
                sb2 sb2Var = (sb2) this.Z;
                Map map = Collections.EMPTY_MAP;
                qj0 qj0Var = (qj0) this.h0;
                try {
                    yx1Var2.X.e(sb2Var, false);
                    qj0Var.a(null);
                    return;
                } catch (RuntimeException e2) {
                    qj0Var.c(e2);
                    return;
                }
            case 8:
                ea2 ea2Var = (ea2) this.Y;
                ((fa2) this.Z).b(ea2Var.a, ea2Var.b, (Exception) this.h0);
                return;
            case 9:
                ea2 ea2Var2 = (ea2) this.Y;
                ((fa2) this.Z).S(ea2Var2.a, ea2Var2.b, (r24) this.h0);
                return;
            case DictionaryEntry.BASE_FORM /* 10 */:
                pa2 pa2Var = (pa2) this.Y;
                sb2 sb2Var2 = (sb2) this.Z;
                Map map2 = Collections.EMPTY_MAP;
                qj0 qj0Var2 = (qj0) this.h0;
                try {
                    na2 na2Var = pa2Var.X;
                    na2Var.getClass();
                    na2Var.e(sb2Var2, true);
                    na2Var.n = v23.h();
                    na2Var.o = v23.h();
                    qj0Var2.a(null);
                    return;
                } catch (RuntimeException e3) {
                    qj0Var2.c(e3);
                    return;
                }
            case DictionaryEntry.READING /* 11 */:
                pa2 pa2Var2 = (pa2) this.Y;
                Runnable runnable3 = (Runnable) this.Z;
                Runnable runnable4 = (Runnable) this.h0;
                if (pa2Var2.i0) {
                    runnable3.run();
                    return;
                } else {
                    runnable4.run();
                    return;
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ii iiVar = (ii) this.Y;
                v62 v62Var = (v62) this.Z;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.h0;
                try {
                    lw2 lw2VarT = y76.t(iiVar.X);
                    if (lw2VarT == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    kw2 kw2Var = (kw2) lw2VarT.a;
                    synchronized (kw2Var.Z) {
                        kw2Var.i0 = threadPoolExecutor;
                    }
                    lw2VarT.a.a(new sd2(v62Var, threadPoolExecutor));
                    return;
                } catch (Throwable th3) {
                    v62Var.a0(th3);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 13:
                ((kj3) ((or1) this.Y).Y).b((Bitmap) this.Z, (jx2) this.h0);
                return;
            case 14:
                tk4 tk4Var = (tk4) this.Y;
                lz7 lz7Var = (lz7) this.Z;
                fc5 fc5Var = (fc5) this.h0;
                try {
                    bitmap = (Bitmap) w22.u(tk4Var);
                } catch (CancellationException | ExecutionException e4) {
                    r55.K("MLSLegacyStub", "failed to get bitmap", e4);
                }
                lz7Var.k(lc4.a(fc5Var, bitmap));
                return;
            case 15:
                oc5 oc5Var = (oc5) this.Y;
                md5 md5Var = (md5) this.Z;
                v85 v85Var = (v85) this.h0;
                if (!oc5Var.o0.K0(md5Var, 50004)) {
                    v85Var.f(null);
                    return;
                }
                tc5 tc5Var = oc5Var.p0;
                gg6 gg6Var = tc5Var.F;
                tc5Var.C(md5Var);
                gg6Var.getClass();
                tl3 tl3Var = new tl3(de4.b(-6));
                tl3Var.a(new rc5(tc5Var, tl3Var, md5Var, b2), new qc5(tc5Var, b2));
                lz7 lz7VarY = ao9.Y(tl3Var, new kc5(oc5Var, b2));
                lz7VarY.a(new mc5(lz7VarY, v85Var, b2), z22.X);
                return;
            case 16:
                oc5 oc5Var2 = (oc5) this.Y;
                md5 md5Var2 = (md5) this.Z;
                String str2 = (String) this.h0;
                if (oc5Var2.o0.K0(md5Var2, 50002)) {
                    oc5Var2.p0.y(md5Var2, str2);
                    return;
                }
                return;
            case 17:
                ((tc5) this.Y).B((md5) this.Z, (String) this.h0);
                return;
            case 18:
                y95 y95Var = (y95) this.Y;
                String str3 = (String) this.Z;
                Bundle bundle = (Bundle) this.h0;
                y95Var.a1();
                x95 x95Var = y95Var.c;
                jj9 it = (!x95Var.Q0() ? fy7.b : x95Var.M0()).a.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ey7 ey7Var = (ey7) it.next();
                        if (ey7Var.a == 0 && ey7Var.b.equals(str3)) {
                            bitmap = ey7Var;
                        }
                    }
                }
                if (bitmap != null || ib1.m(str3)) {
                    tk4 tk4VarY0 = y95Var.Y0(new ey7(str3, bundle), bundle);
                    tk4VarY0.a(new m23(tk4VarY0, new ln0((byte) 4, str3, false), b2), z22.X);
                    return;
                }
                return;
            case 19:
                jd5 jd5Var = (jd5) this.Y;
                cm3 cm3Var = (cm3) this.Z;
                tf5 tf5Var = (tf5) this.h0;
                ku1 ku1Var = jd5Var.c;
                jd7 jd7VarF = cm3Var.f();
                w30 w30Var = ku1Var.h0;
                nh6 nh6Var = ku1Var.k0;
                nh6Var.getClass();
                w30Var.b = fm3.k(jd7VarF);
                if (!jd7VarF.isEmpty()) {
                    w30Var.e = (tf5) jd7VarF.get(0);
                    tf5Var.getClass();
                    w30Var.f = tf5Var;
                }
                if (((tf5) w30Var.d) == null) {
                    w30Var.d = w30.d(nh6Var, (fm3) w30Var.b, (tf5) w30Var.e, (ia9) w30Var.a);
                }
                w30Var.o(nh6Var.v0());
                return;
            case 20:
                j85 j85Var = (j85) this.Y;
                md5 md5Var3 = (md5) this.Z;
                KeyEvent keyEvent = (KeyEvent) this.h0;
                tc5 tc5Var2 = (tc5) j85Var.c;
                if (tc5Var2.i(md5Var3)) {
                    tc5Var2.a(keyEvent, false, false);
                } else {
                    se5 se5Var = tc5Var2.h;
                    te5 te5Var = md5Var3.a;
                    te5Var.getClass();
                    se5Var.getClass();
                    se5Var.I(1, new fe5(se5Var, b), te5Var, true);
                }
                j85Var.b = null;
                return;
            case 21:
                tc5 tc5Var3 = (tc5) this.Y;
                nd5 nd5Var = (nd5) this.h0;
                if (tc5Var3.j()) {
                    return;
                }
                kg5.f(tc5Var3.t, nd5Var);
                return;
            case 22:
                eg5 eg5Var = (eg5) this.Y;
                Pair pair = (Pair) this.Z;
                eg5Var.Y.h.b(((Integer) pair.first).intValue(), (tf5) pair.second, (Exception) this.h0);
                return;
            case 23:
                eg5 eg5Var2 = (eg5) this.Y;
                Pair pair2 = (Pair) this.Z;
                eg5Var2.Y.h.h(((Integer) pair2.first).intValue(), (tf5) pair2.second, (uc5) this.h0);
                return;
            case 24:
                eg5 eg5Var3 = (eg5) this.Y;
                Pair pair3 = (Pair) this.Z;
                eg5Var3.Y.h.S(((Integer) pair3.first).intValue(), (tf5) pair3.second, (r24) this.h0);
                return;
            case 25:
                an5 an5Var = (an5) this.Y;
                zm5 zm5Var = (zm5) this.Z;
                ym5 ym5Var = (ym5) this.h0;
                if (an5Var.e == zm5Var) {
                    an5Var.b.b(ym5Var);
                    return;
                }
                return;
            case 26:
                eh6 eh6Var = (eh6) this.Y;
                et9 et9Var = (et9) this.Z;
                vq9 vq9Var = (vq9) this.h0;
                jx2 jx2Var = eh6Var.c;
                jx2Var.getClass();
                et9Var.d(new gt9(vq9Var, jx2Var));
                return;
            case 27:
                ((z44) this.Y).r((at8) this.Z, (Map.Entry) this.h0);
                return;
            case 28:
                ce9 ce9Var = (ce9) this.Y;
                cm3 cm3Var2 = (cm3) this.Z;
                gm2 gm2Var = (gm2) this.h0;
                or1 or1Var = ce9Var.e;
                jd7 jd7VarF2 = cm3Var2.f();
                eq eqVar = ce9Var.d;
                String str4 = (String) eqVar.Z;
                String str5 = (String) eqVar.h0;
                zv1 zv1Var = (zv1) or1Var.Y;
                jm2 jm2Var = zv1Var.s;
                k02.U(jm2Var, jd7VarF2, str4, str5);
                tc7 tc7Var = zv1Var.j;
                jm2Var.q = gm2Var;
                tc7Var.E(jm2Var.a(), gm2Var);
                return;
            default:
                tk4 tk4Var2 = (tk4) this.Y;
                lz7 lz7Var2 = (lz7) this.Z;
                try {
                    try {
                        lz7Var2.m(((gx) this.h0).apply(w22.u(tk4Var2)));
                        return;
                    } catch (Throwable th4) {
                        lz7Var2.l(th4);
                        return;
                    }
                } catch (Error e5) {
                    e = e5;
                    lz7Var2.l(e);
                    return;
                } catch (CancellationException unused) {
                    lz7Var2.cancel(false);
                    return;
                } catch (RuntimeException e6) {
                    e = e6;
                    lz7Var2.l(e);
                    return;
                } catch (ExecutionException e7) {
                    e = e7;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    lz7Var2.l(e);
                    return;
                }
        }
    }

    public /* synthetic */ g0(yx1 yx1Var, sb2 sb2Var, qj0 qj0Var) {
        this.X = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.Y = yx1Var;
        this.Z = sb2Var;
        this.h0 = qj0Var;
    }

    public /* synthetic */ g0(ym0 ym0Var, xm0 xm0Var, km0 km0Var, Object obj, byte b) {
        this.X = b;
        this.Y = ym0Var;
        this.Z = km0Var;
        this.h0 = obj;
    }

    public /* synthetic */ g0(oc5 oc5Var, md5 md5Var, v85 v85Var, String str) {
        this.X = (byte) 15;
        this.Y = oc5Var;
        this.Z = md5Var;
        this.h0 = v85Var;
    }

    public /* synthetic */ g0(ed5 ed5Var, y95 y95Var, String str, Bundle bundle) {
        this.X = (byte) 18;
        this.Y = y95Var;
        this.Z = str;
        this.h0 = bundle;
    }

    public /* synthetic */ g0(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }
}
