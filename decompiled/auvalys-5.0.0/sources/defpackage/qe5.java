package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qe5 implements j23, ld5 {
    public wc5 X;
    public String Y;
    public Uri Z;
    public long h0;
    public final /* synthetic */ Object i0;

    public qe5(se5 se5Var) {
        this.i0 = se5Var;
        this.X = wc5.L;
        this.Y = "";
        this.h0 = -9223372036854775807L;
    }

    @Override // defpackage.ld5
    public void a(int i, ey7 ey7Var) {
        Bundle bundle = Bundle.EMPTY;
        boolean zIsEmpty = bundle.isEmpty();
        Bundle bundle2 = ey7Var.c;
        if (zIsEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        xd5 xd5Var = ((se5) this.i0).m;
        String str = ey7Var.b;
        xd5Var.getClass();
        if (TextUtils.isEmpty(str)) {
            qi0.n("event cannot be null or empty");
        } else {
            ((sd5) xd5Var.Y).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // defpackage.j23
    public void e(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        se5 se5Var = (se5) ((qe5) this.i0).i0;
        if (this != se5Var.s) {
            return;
        }
        se5Var.m.K(lc4.n(this.X, this.Y, this.Z, this.h0, bitmap));
        tc5 tc5Var = se5Var.g;
        ao9.P(tc5Var.o, new zd5(tc5Var, (byte) 1));
    }

    @Override // defpackage.ld5
    public void f(int i, List list) {
        se5 se5Var = (se5) this.i0;
        se5Var.P(se5Var.g.t);
    }

    @Override // defpackage.ld5
    public void h(int i, jh6 jh6Var) {
        se5 se5Var = (se5) this.i0;
        jj6 jj6Var = se5Var.g.t;
        int i2 = jj6Var.Q0(20) ? 4 : 0;
        if (se5Var.t != i2) {
            se5Var.t = i2;
            ((sd5) se5Var.m.Y).a.setFlags(i2 | 3);
        }
        se5Var.P(jj6Var);
    }

    @Override // defpackage.j23
    public void i(Throwable th) {
        if (this != ((se5) ((qe5) this.i0).i0).s) {
            return;
        }
        r55.p0("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override // defpackage.ld5
    public void m(int i, sy7 sy7Var, boolean z, boolean z2, int i2) {
        se5 se5Var = (se5) this.i0;
        se5Var.P(se5Var.g.t);
    }

    public void n() {
        int i;
        oe5 oe5Var;
        se5 se5Var = (se5) this.i0;
        jj6 jj6Var = se5Var.g.t;
        if (jj6Var.G().a == 0) {
            oe5Var = null;
        } else {
            jh6 jh6VarQ = jj6Var.q();
            if (jh6VarQ.a.a(26, 34)) {
                i = jh6VarQ.a.a(25, 33) ? 2 : 1;
            } else {
                i = 0;
            }
            Handler handler = new Handler(jj6Var.a.S0());
            int iL = jj6Var.Q0(23) ? jj6Var.l() : 0;
            q12 q12VarG = jj6Var.G();
            oe5Var = new oe5(i, q12VarG.c, iL, q12VarG.d, handler, jj6Var);
        }
        se5Var.p = oe5Var;
        xd5 xd5Var = se5Var.m;
        if (oe5Var == null) {
            ((sd5) xd5Var.Y).a.setPlaybackToLocal((jj6Var.Q0(21) ? jj6Var.E() : ty.i).c());
        } else {
            ((sd5) xd5Var.Y).a.setPlaybackToRemote(oe5Var.a());
        }
    }

    public void o(fc5 fc5Var) {
        u();
        se5 se5Var = (se5) this.i0;
        xd5 xd5Var = se5Var.m;
        if (fc5Var == null) {
            ((sd5) xd5Var.Y).a.setRatingType(0);
        } else {
            ((sd5) xd5Var.Y).a.setRatingType(lc4.w(fc5Var.d.i));
        }
        se5Var.P(se5Var.g.t);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void p(int i, jj6 jj6Var, jj6 jj6Var2) {
        se5 se5Var = (se5) this.i0;
        la9 la9VarX0 = jj6Var2.X0();
        if (jj6Var == null || !Objects.equals(jj6Var.X0(), la9VarX0)) {
            t(la9VarX0);
        }
        wc5 wc5VarG0 = jj6Var2.Q0(18) ? jj6Var2.g0() : wc5.L;
        if (jj6Var == null) {
            q(wc5VarG0);
        } else {
            if (!Objects.equals(jj6Var.Q0(18) ? jj6Var.g0() : wc5.L, wc5VarG0)) {
            }
        }
        wc5 wc5VarY0 = jj6Var2.Y0();
        if (jj6Var == null || !Objects.equals(jj6Var.Y0(), wc5VarY0)) {
            u();
        }
        if (jj6Var == null || jj6Var.B0() != jj6Var2.B0()) {
            s(jj6Var2.B0());
        }
        if (jj6Var == null || jj6Var.k() != jj6Var2.k()) {
            r(jj6Var2.k());
        }
        jj6Var2.G();
        n();
        int i2 = jj6Var2.Q0(20) ? 4 : 0;
        if (se5Var.t != i2) {
            se5Var.t = i2;
            ((sd5) se5Var.m.Y).a.setFlags(i2 | 3);
        }
        fc5 fc5VarW0 = jj6Var2.W0();
        if (jj6Var == null || !Objects.equals(jj6Var.W0(), fc5VarW0)) {
            o(fc5VarW0);
        } else {
            se5Var.P(jj6Var2);
        }
    }

    public void q(wc5 wc5Var) {
        se5 se5Var = (se5) this.i0;
        xd5 xd5Var = se5Var.m;
        CharSequence queueTitle = ((ca5) ((ka4) xd5Var.Z).Y).a.getQueueTitle();
        CharSequence charSequence = wc5Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        jj6 jj6Var = se5Var.g.t;
        if (!se5Var.z.a(17) || !jj6Var.q().a(17)) {
            charSequence = null;
        }
        ((sd5) xd5Var.Y).a.setQueueTitle(charSequence);
    }

    public void r(int i) {
        xd5 xd5Var = ((se5) this.i0).m;
        int iP = lc4.p(i);
        sd5 sd5Var = (sd5) xd5Var.Y;
        if (sd5Var.j != iP) {
            sd5Var.j = iP;
            synchronized (sd5Var.d) {
                int iBeginBroadcast = sd5Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = sd5Var.f;
                    if (iBeginBroadcast >= 0) {
                        try {
                            ((lh3) remoteCallbackList.getBroadcastItem(iBeginBroadcast)).e(iP);
                        } catch (RemoteException | SecurityException e) {
                            r55.N("MediaSessionCompat", "Dead object in setRepeatMode.", e);
                        }
                        iBeginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public void s(boolean z) {
        xd5 xd5Var = ((se5) this.i0).m;
        qm3 qm3Var = lc4.a;
        sd5 sd5Var = (sd5) xd5Var.Y;
        if (sd5Var.k != z) {
            sd5Var.k = z ? 1 : 0;
            synchronized (sd5Var.d) {
                int iBeginBroadcast = sd5Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = sd5Var.f;
                    if (iBeginBroadcast >= 0) {
                        try {
                            ((lh3) remoteCallbackList.getBroadcastItem(iBeginBroadcast)).a0(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            r55.N("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        iBeginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public void t(la9 la9Var) {
        v(la9Var);
        u();
    }

    public void u() {
        long j;
        Uri uri;
        wc5 wc5Var;
        Uri uri2;
        se5 se5Var = (se5) this.i0;
        tc5 tc5Var = se5Var.g;
        jj6 jj6Var = tc5Var.t;
        fc5 fc5VarW0 = jj6Var.W0();
        wc5 wc5VarY0 = jj6Var.Y0();
        long duration = -9223372036854775807L;
        if ((!jj6Var.Q0(16) || !jj6Var.T0()) && jj6Var.Q0(16)) {
            duration = jj6Var.getDuration();
        }
        String str = fc5VarW0 != null ? fc5VarW0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (fc5VarW0 == null || (uri2 = fc5VarW0.f.a) == null) ? null : uri2;
        if (Objects.equals(this.X, wc5VarY0) && Objects.equals(this.Y, str) && Objects.equals(this.Z, uri3) && this.h0 == duration) {
            return;
        }
        this.Y = str;
        this.Z = uri3;
        this.X = wc5VarY0;
        this.h0 = duration;
        tk4 tk4VarA = tc5Var.m.A(wc5VarY0);
        if (tk4VarA != null) {
            se5Var.s = null;
            if (tk4VarA.isDone()) {
                try {
                    bitmap = (Bitmap) w22.u(tk4VarA);
                } catch (CancellationException | ExecutionException e) {
                    r55.p0("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
                j = duration;
                uri = uri3;
                wc5Var = wc5VarY0;
            } else {
                j = duration;
                uri = uri3;
                wc5Var = wc5VarY0;
                qe5 qe5Var = new qe5(this, wc5Var, str, uri, j);
                str = str;
                se5Var.s = qe5Var;
                Handler handler = tc5Var.l;
                Objects.requireNonNull(handler);
                tk4VarA.a(new m23(tk4VarA, qe5Var, (byte) 0), new u00(handler, (byte) 1));
            }
        } else {
            j = duration;
            uri = uri3;
            wc5Var = wc5VarY0;
        }
        se5Var.m.K(lc4.n(wc5Var, str, uri, j, bitmap));
    }

    public void v(la9 la9Var) {
        se5 se5Var = (se5) this.i0;
        tc5 tc5Var = se5Var.g;
        jj6 jj6Var = tc5Var.t;
        if (!se5Var.z.a(17) || !jj6Var.q().a(17) || la9Var.p()) {
            se5Var.m.N(null);
            return;
        }
        qm3 qm3Var = lc4.a;
        ArrayList arrayList = new ArrayList();
        ka9 ka9Var = new ka9();
        for (int i = 0; i < la9Var.o(); i++) {
            arrayList.add(la9Var.m(i, ka9Var, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        qm0 qm0Var = new qm0((Object) this, (Object) new AtomicInteger(0), (Object) arrayList, (Object) arrayList2, (byte) 9);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            byte[] bArr = ((fc5) arrayList.get(i2)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                qm0Var.run();
            } else {
                tk4 tk4VarH = tc5Var.m.H(bArr);
                arrayList2.add(tk4VarH);
                Handler handler = tc5Var.l;
                Objects.requireNonNull(handler);
                tk4VarH.a(qm0Var, new u00(handler, (byte) 1));
            }
        }
    }

    public qe5(qe5 qe5Var, wc5 wc5Var, String str, Uri uri, long j) {
        this.i0 = qe5Var;
        this.X = wc5Var;
        this.Y = str;
        this.Z = uri;
        this.h0 = j;
    }

    @Override // defpackage.ld5
    public void b() {
    }
}
