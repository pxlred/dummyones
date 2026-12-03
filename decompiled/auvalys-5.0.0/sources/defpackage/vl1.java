package defpackage;

import android.app.PendingIntent;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.RemoteException;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vl1 implements rj0, zs, bl4, yq9, rb0, ue7, vi3, hx, e23, lb5, pf5, nf5, qk3 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ vl1(int i, PendingIntent pendingIntent) {
        this.X = (byte) 23;
        this.Y = pendingIntent;
    }

    @Override // defpackage.yq9
    public void a(vq9 vq9Var) {
        lp5 lp5Var = ((ip5) this.Y).Y;
        lp5Var.f.execute(new vl5((Object) lp5Var, (Object) vq9Var, (byte) 1));
    }

    @Override // defpackage.hx
    /* renamed from: apply, reason: collision with other method in class */
    public tk4 mo73apply(Object obj) {
        return (tk4) ((g94) this.Y).b(obj);
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        byte b = this.X;
        Object obj2 = this.Y;
        switch (b) {
            case 8:
                ((ze) obj).f((rt1) obj2);
                break;
            case 9:
                ((ze) obj).e((uc5) obj2);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((ze) obj).getClass();
                break;
            case DictionaryEntry.READING /* 11 */:
            default:
                ((lh6) obj).m((li5) obj2);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((lh6) obj).w((lq1) obj2);
                break;
            case 13:
                ((lh6) obj).E(((yk2) obj2).a.Q);
                break;
        }
    }

    @Override // defpackage.lb5
    public void c(db5 db5Var) throws RemoteException {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 21:
                sh1 sh1Var = (sh1) obj;
                ph3 ph3Var = sh1Var.c;
                zy7 zy7Var = db5Var.e;
                y95 y95Var = db5Var.a;
                if (db5Var.D != null) {
                    r55.M("MCImplBase", "Cannot be notified about the connection result many times. Probably a bug or malicious app.");
                    y95Var.V0();
                    break;
                } else {
                    fm3 fm3Var = sh1Var.n;
                    Bundle bundle = sh1Var.i;
                    db5Var.D = ph3Var;
                    db5Var.q = sh1Var.j;
                    db5Var.r = sh1Var.d;
                    db5Var.w = sh1Var.e;
                    jh6 jh6Var = sh1Var.f;
                    db5Var.x = jh6Var;
                    jh6 jh6Var2 = sh1Var.g;
                    db5Var.y = jh6Var2;
                    jh6 jh6VarW0 = db5Var.W0(jh6Var, jh6Var2);
                    db5Var.z = jh6VarW0;
                    fm3 fm3Var2 = sh1Var.k;
                    db5Var.s = fm3Var2;
                    fm3 fm3Var3 = sh1Var.l;
                    db5Var.t = fm3Var3;
                    jd7 jd7VarU1 = db5.u1(fm3Var3, fm3Var2, db5Var.w, jh6VarW0, bundle);
                    db5Var.u = jd7VarU1;
                    db5Var.v = db5.t1(jd7VarU1, db5Var.s, sh1Var.i, db5Var.w, db5Var.z, sh1Var.b);
                    yy2 yy2Var = new yy2(4);
                    for (int i = 0; i < fm3Var.size(); i++) {
                        ib1 ib1Var = (ib1) fm3Var.get(i);
                        ey7 ey7Var = ib1Var.a;
                        if (ey7Var != null && ey7Var.a == 0) {
                            yy2Var.v(ey7Var.b, ib1Var);
                        }
                    }
                    yy2Var.f(true);
                    MediaSession.Token tokenI = sh1Var.m;
                    if (tokenI == null) {
                        tokenI = zy7Var.a.i();
                    }
                    if (tokenI != null) {
                        db5Var.E = new MediaController(db5Var.d, tokenI);
                    }
                    try {
                        ph3Var.asBinder().linkToDeath(db5Var.g, 0);
                        db5Var.n = new zy7(zy7Var.a.a(), sh1Var.a, sh1Var.b, zy7Var.a.g(), sh1Var.c, sh1Var.h, tokenI);
                        db5Var.I = bundle;
                        y95Var.U0();
                        break;
                    } catch (RemoteException unused) {
                        y95Var.V0();
                        return;
                    }
                }
                break;
            case 22:
                sy7 sy7Var = (sy7) obj;
                if (db5Var.Q0() && db5Var.k.isEmpty()) {
                    sy7 sy7Var2 = db5Var.q.c;
                    if (sy7Var2.c < sy7Var.c && kg5.a(sy7Var, sy7Var2)) {
                        db5Var.q = db5Var.q.j(sy7Var);
                        break;
                    }
                }
                break;
            case 23:
                PendingIntent pendingIntent = (PendingIntent) obj;
                if (db5Var.Q0() && !Objects.equals(db5Var.r, pendingIntent)) {
                    db5Var.r = pendingIntent;
                    y95 y95Var2 = db5Var.a;
                    y95Var2.getClass();
                    w02.L(Looper.myLooper() == y95Var2.e.getLooper());
                    y95Var2.d.getClass();
                    break;
                }
                break;
            default:
                y95 y95Var3 = db5Var.a;
                Bundle bundle2 = (Bundle) obj;
                if (db5Var.Q0()) {
                    jd7 jd7Var = db5Var.u;
                    jd7 jd7Var2 = db5Var.v;
                    db5Var.I = bundle2;
                    jd7 jd7VarU12 = db5.u1(db5Var.t, db5Var.s, db5Var.w, db5Var.z, bundle2);
                    db5Var.u = jd7VarU12;
                    db5Var.v = db5.t1(jd7VarU12, db5Var.s, db5Var.I, db5Var.w, db5Var.z, db5Var.g1());
                    boolean zEquals = db5Var.u.equals(jd7Var);
                    db5Var.v.equals(jd7Var2);
                    y95Var3.getClass();
                    w02.L(Looper.myLooper() == y95Var3.e.getLooper());
                    w95 w95Var = y95Var3.d;
                    w95Var.getClass();
                    if (!zEquals) {
                        w95Var.q();
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.zs
    public int d(int i, y64 y64Var) {
        return ((lb0) this.Y).a(0, i, y64Var);
    }

    @Override // defpackage.nf5
    public void e(jj6 jj6Var, md5 md5Var) {
        ((ui1) this.Y).accept(jj6Var);
    }

    @Override // defpackage.rb0
    public long f(long j) {
        return ao9.i((j * r8.e) / 1000000, 0L, ((vq2) this.Y).j - 1);
    }

    @Override // defpackage.qk3
    public void g(rk3 rk3Var) {
        ni5 ni5Var = (ni5) this.Y;
        synchronized (ni5Var.X) {
            ni5Var.Z++;
        }
        ni5Var.i(rk3Var);
    }

    @Override // defpackage.ue7
    public void h(long j, i86 i86Var) {
        tt3.u0(j, i86Var, ((by2) this.Y).I);
    }

    @Override // defpackage.pf5
    public Object i(tc5 tc5Var, md5 md5Var, int i) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 25:
                return tc5Var.y(md5Var, (String) obj);
            case 26:
                return tc5Var.r(md5Var, (hc5) obj);
            default:
                tl3 tl3Var = tl3.Y;
                nf5 nf5Var = (nf5) obj;
                if (!tc5Var.j()) {
                    nf5Var.e(tc5Var.t, md5Var);
                    rf5.O0(tc5Var, md5Var, i, new uy7(0));
                }
                return tl3Var;
        }
    }

    @Override // defpackage.vi3
    public void k(lk3 lk3Var) {
        ((cd9) this.Y).k(lk3Var);
    }

    @Override // defpackage.rj0
    public Object o(qj0 qj0Var) {
        tk4 tk4VarT;
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                ((g24) obj).n0(new x41((Object) qj0Var, (byte) 5));
                return "Job.asListenableFuture";
            case 3:
                mq0 mq0Var = (mq0) obj;
                synchronized (mq0Var.a) {
                    mq0Var.e = qj0Var;
                }
                return "CameraRepository-deinit";
            default:
                cs0 cs0Var = (cs0) obj;
                cs0Var.n.f();
                if (cs0Var.o.a()) {
                    ck7 ck7Var = (ck7) cs0Var.o.getValue();
                    synchronized (ck7Var.a) {
                        try {
                            ck7Var.f = true;
                            Iterator it = ck7Var.d.values().iterator();
                            while (it.hasNext()) {
                                ((ak7) it.next()).c.set(false);
                            }
                            ck7Var.d.clear();
                            HandlerThread handlerThread = ck7Var.g;
                            bk7 bk7Var = ck7Var.c;
                            Handler handler = ck7Var.h;
                            if (handler != null) {
                                handler.post(new zj7(bk7Var, handlerThread, (byte) 0));
                            }
                            ck7Var.g = null;
                            ck7Var.h = null;
                            ck7Var.c = null;
                            ck7Var.e = -1;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                mq0 mq0Var2 = cs0Var.a;
                synchronized (mq0Var2.a) {
                    try {
                        boolean zIsEmpty = mq0Var2.b.isEmpty();
                        tk4VarT = mq0Var2.d;
                        if (!zIsEmpty) {
                            if (tk4VarT == null) {
                                tk4VarT = sg0.T(new vl1((Object) mq0Var2, (byte) 3));
                                mq0Var2.d = tk4VarT;
                            }
                            mq0Var2.c.addAll(mq0Var2.b.values());
                            for (ep0 ep0Var : mq0Var2.b.values()) {
                                ep0Var.a().a(new fb((Object) mq0Var2, (Object) ep0Var, (byte) 14), a32.a());
                            }
                            mq0Var2.b.clear();
                        } else if (tk4VarT == null) {
                            tk4VarT = sl3.Z;
                        }
                    } finally {
                    }
                }
                tk4VarT.a(new fb((Object) cs0Var, (Object) qj0Var, (byte) 17), cs0Var.d);
                return "CameraX shutdownInternal";
        }
    }

    public /* synthetic */ vl1(ye yeVar, rt1 rt1Var) {
        this.X = (byte) 8;
        this.Y = rt1Var;
    }

    public /* synthetic */ vl1(ye yeVar, qu4 qu4Var, uc5 uc5Var, IOException iOException, boolean z) {
        this.X = (byte) 9;
        this.Y = uc5Var;
    }

    @Override // defpackage.e23
    public Object apply(Object obj) {
        return (Void) ((ox3) this.Y).b(obj);
    }

    public /* synthetic */ vl1(ye yeVar, Object obj, long j) {
        this.X = (byte) 10;
        this.Y = obj;
    }

    public /* synthetic */ vl1(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
