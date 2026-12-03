package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.media3.session.MediaSessionService;
import com.auvalys.music.playback.PlaybackService;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tc5 {
    public static final uy7 J = new uy7(1);
    public static final vr8 K = yr8.f(new bs1((byte) 4));
    public boolean A;
    public final fm3 B;
    public fm3 C;
    public final Bundle D;
    public final jc5 E;
    public final gg6 F;
    public final e93 G;
    public final e93 H;
    public final byte I;
    public final Object a = new Object();
    public final Uri b;
    public final ce5 c;
    public final j85 d;
    public final gg6 e;
    public final Context f;
    public final rf5 g;
    public final se5 h;
    public final String i;
    public final zy7 j;
    public final jc5 k;
    public final Handler l;
    public final kc0 m;
    public final zd5 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final fm3 r;
    public zh6 s;
    public jj6 t;
    public final PendingIntent u;
    public de5 v;
    public du1 w;
    public oc5 x;
    public boolean y;
    public final short z;

    /* JADX WARN: Multi-variable type inference failed */
    public tc5(jc5 jc5Var, Context context, String str, nh6 nh6Var, PendingIntent pendingIntent, fm3 fm3Var, fm3 fm3Var2, fm3 fm3Var3, gg6 gg6Var, Bundle bundle, Bundle bundle2, kc0 kc0Var, boolean z, boolean z2, int i) {
        r55.V("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + ao9.a + "]");
        this.k = jc5Var;
        this.f = context;
        this.i = str;
        this.u = pendingIntent;
        this.B = fm3Var;
        this.C = fm3Var2;
        this.r = fm3Var3;
        this.e = gg6Var;
        this.D = bundle2;
        this.m = kc0Var;
        this.p = z;
        this.q = z2;
        rf5 rf5Var = new rf5(this);
        this.g = rf5Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper looperS0 = nh6Var.S0();
        Handler handler = new Handler(looperS0);
        this.l = handler;
        this.s = zh6.H;
        this.c = new ce5(this, looperS0);
        this.d = new j85(this, looperS0);
        Uri uriB = b(str);
        this.b = uriB;
        se5 se5Var = new se5(this, uriB, handler, bundle, z, fm3Var, fm3Var2, kd5.e, kd5.f, bundle2);
        this.h = se5Var;
        this.j = new zy7(Process.myUid(), 1010001300, 9, context.getPackageName(), rf5Var, bundle, ((sd5) se5Var.m.Y).c.Y);
        jj6 jj6Var = new jj6(nh6Var);
        this.t = jj6Var;
        ao9.P(handler, new vp2((Object) this, (Object) jj6Var, (byte) 19));
        this.z = (short) 3000;
        this.n = new zd5(this, (byte) 2);
        ao9.P(handler, new zd5(this, (byte) 3));
        this.E = jc5Var;
        this.F = gg6Var;
        this.I = i;
        this.G = new e93();
        this.H = new e93();
    }

    public static Object F(tk4 tk4Var) {
        w02.L(tk4Var.isDone());
        try {
            return tk4Var.get();
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            r55.q0("MediaSessionImpl", "Library operation failed", e);
            return null;
        }
    }

    public static void H(int i, de4 de4Var) {
        if (de4Var.a == 0) {
            fm3 fm3Var = (fm3) de4Var.c;
            fm3Var.getClass();
            if (fm3Var.size() <= i) {
                return;
            }
            throw new IllegalStateException("Invalid size=" + fm3Var.size() + ", pageSize=" + i);
        }
    }

    public static Uri b(String str) {
        Uri.Builder builderAuthority = new Uri.Builder().scheme("androidx").authority("media3.session");
        if (str == null) {
            str = "";
        }
        return builderAuthority.appendPath(str).build();
    }

    public static boolean k(md5 md5Var) {
        return md5Var != null && Objects.equals(md5Var.a.a.a, "com.android.systemui");
    }

    public static de4 l(hc5 hc5Var, nd5 nd5Var) {
        fm3 fm3Var = nd5Var.a;
        return fm3Var.isEmpty() ? new de4(-2, SystemClock.elapsedRealtime(), hc5Var, new py7("no error message provided", -2, Bundle.EMPTY), null, 4) : de4.c(fm3.n((fc5) fm3Var.get(Math.max(0, Math.min(nd5Var.b, fm3Var.size() - 1)))), hc5Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A() throws NoSuchFieldException, SecurityException {
        r55.V("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.10.1] [" + ao9.a + "] [" + gc5.b() + "]");
        synchronized (this.a) {
            try {
                if (this.y) {
                    return;
                }
                this.y = true;
                j85 j85Var = this.d;
                g0 g0Var = (g0) j85Var.b;
                if (g0Var != null) {
                    j85Var.removeCallbacks(g0Var);
                    j85Var.b = null;
                }
                this.l.removeCallbacksAndMessages(null);
                int i = 0;
                try {
                    ao9.P(this.l, new zd5(this, 0 == true ? 1 : 0));
                } catch (Exception e) {
                    r55.q0("MediaSessionImpl", "Exception thrown while closing", e);
                }
                se5 se5Var = this.h;
                ComponentName componentName = se5Var.o;
                tc5 tc5Var = se5Var.g;
                xd5 xd5Var = se5Var.m;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 31) {
                    if (componentName == null) {
                        ((sd5) xd5Var.Y).a.setMediaButtonReceiver(null);
                    } else {
                        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", tc5Var.b);
                        intent.setComponent(componentName);
                        ((sd5) xd5Var.Y).a.setMediaButtonReceiver(PendingIntent.getBroadcast(tc5Var.f, 0, intent, se5.A));
                    }
                }
                jf jfVar = se5Var.n;
                if (jfVar != null) {
                    tc5Var.f.unregisterReceiver(jfVar);
                }
                kf kfVar = se5Var.l;
                if (kfVar != null && !kfVar.f.getAndSet(true)) {
                    kfVar.c.execute(new hf(kfVar, (byte) 0));
                }
                sd5 sd5Var = (sd5) xd5Var.Y;
                MediaSession mediaSession = sd5Var.a;
                sd5Var.f.kill();
                if (i2 == 27) {
                    try {
                        Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                        declaredField.setAccessible(true);
                        Handler handler = (Handler) declaredField.get(mediaSession);
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    } catch (Exception e2) {
                        r55.q0("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e2);
                    }
                }
                mediaSession.setCallback(null);
                sd5Var.b.g.clear();
                mediaSession.release();
                rf5 rf5Var = this.g;
                Set set = rf5Var.i;
                aj0 aj0Var = rf5Var.h;
                fm3 fm3VarU0 = aj0Var.u0();
                int size = fm3VarU0.size();
                while (i < size) {
                    Object obj = fm3VarU0.get(i);
                    i++;
                    md5 md5Var = (md5) obj;
                    aj0Var.k1(md5Var);
                    ld5 ld5Var = md5Var.d;
                    if (ld5Var != null) {
                        ld5Var.b();
                    }
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ld5 ld5Var2 = ((md5) it.next()).d;
                    if (ld5Var2 != null) {
                        ld5Var2.b();
                    }
                }
                set.clear();
                rf5Var.g.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void B(md5 md5Var, String str) {
        ld5 ld5Var = md5Var.d;
        ld5Var.getClass();
        this.G.l(str, md5Var);
        this.H.l(ld5Var, str);
    }

    public final md5 C(md5 md5Var) {
        md5 md5VarE;
        return (this.A && k(md5Var) && (md5VarE = e()) != null) ? md5VarE : md5Var;
    }

    public final void D() {
        long j = this.z;
        Handler handler = this.l;
        zd5 zd5Var = this.n;
        handler.removeCallbacks(zd5Var);
        if (!this.q || j <= 0) {
            return;
        }
        if (this.t.h0() || this.t.h()) {
            handler.postDelayed(zd5Var, j);
        }
    }

    public final void E(jj6 jj6Var, jj6 jj6Var2) {
        se5 se5Var = this.h;
        this.t = jj6Var2;
        if (jj6Var != null) {
            de5 de5Var = this.v;
            de5Var.getClass();
            jj6Var.p0(de5Var);
        }
        de5 de5Var2 = new de5(this, jj6Var2);
        jj6Var2.x(de5Var2);
        this.v = de5Var2;
        try {
            se5Var.i.p(0, jj6Var, jj6Var2);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
        if (jj6Var == null) {
            ((sd5) se5Var.m.Y).a.setActive(true);
        }
        this.s = new zh6(jj6Var2.U(), 0, jj6Var2.V0(), jj6Var2.U0(), jj6Var2.U0(), 0, jj6Var2.d(), jj6Var2.k(), jj6Var2.B0(), jj6Var2.A(), jj6Var2.X0(), 0, jj6Var2.Q0(18) ? jj6Var2.g0() : wc5.L, jj6Var2.Q0(22) ? jj6Var2.C() : 1.0f, 1.0f, jj6Var2.Q0(21) ? jj6Var2.E() : ty.i, 0, jj6Var2.Q0(28) ? jj6Var2.i0() : lq1.d, jj6Var2.G(), jj6Var2.Q0(23) ? jj6Var2.l() : 0, jj6Var2.Z0(), jj6Var2.s(), 1, jj6Var2.t0(), jj6Var2.i(), jj6Var2.h0(), jj6Var2.h(), jj6Var2.Y0(), jj6Var2.L0(), jj6Var2.X(), jj6Var2.w(), jj6Var2.Q0(30) ? jj6Var2.e0() : id9.b, jj6Var2.C0());
        f(jj6Var2.q());
    }

    public final void G() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        qi0.p("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(KeyEvent keyEvent, boolean z, boolean z2) {
        ch1 ch1Var;
        md5 md5VarE = this.k.a.e();
        if (md5VarE == null) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 85 || keyCode == 79) && z) {
            keyCode = 87;
        }
        byte b = 1;
        if (keyCode == 79) {
            ch1Var = this.t.s() ? new ch1(this, md5VarE, (byte) 4) : new ch1(this, md5VarE, (byte) 5);
        } else if (keyCode == 126) {
            ch1Var = new ch1(this, md5VarE, (byte) 6);
        } else if (keyCode == 127) {
            ch1Var = new ch1(this, md5VarE, (byte) 7);
        } else if (keyCode == 272) {
            ch1Var = new ch1(this, md5VarE, (byte) 8);
        } else if (keyCode != 273) {
            switch (keyCode) {
                case 85:
                    break;
                case 86:
                    ch1Var = new ch1(this, md5VarE, (byte) 3);
                    break;
                case 87:
                    break;
                case 88:
                    ch1Var = new ch1(this, md5VarE, (byte) 9);
                    break;
                case 89:
                    ch1Var = new ch1(this, md5VarE, (byte) 2);
                    break;
                case 90:
                    ch1Var = new ch1(this, md5VarE, b);
                    break;
                default:
                    return false;
            }
        }
        ao9.P(this.l, new nn1(this, z2, md5VarE, ch1Var, (byte) 2));
        return true;
    }

    public final void c(md5 md5Var, ee5 ee5Var) {
        int iD;
        rf5 rf5Var = this.g;
        try {
            ar5 ar5VarY0 = rf5Var.h.y0(md5Var);
            if (ar5VarY0 != null) {
                iD = ar5VarY0.d();
            } else if (!h(md5Var)) {
                return;
            } else {
                iD = 0;
            }
            ld5 ld5Var = md5Var.d;
            if (ld5Var != null) {
                ee5Var.d(ld5Var, iD);
            }
        } catch (DeadObjectException unused) {
            rf5Var.h.k1(md5Var);
        } catch (RemoteException e) {
            r55.q0("MediaSessionImpl", "Exception in " + md5Var, e);
        }
    }

    public final void d(ee5 ee5Var) {
        fm3 fm3VarU0 = this.g.h.u0();
        for (int i = 0; i < fm3VarU0.size(); i++) {
            c((md5) fm3VarU0.get(i), ee5Var);
        }
        try {
            ee5Var.d(this.h.i, 0);
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final md5 e() {
        fm3 fm3VarU0 = this.g.h.u0();
        for (int i = 0; i < fm3VarU0.size(); i++) {
            md5 md5Var = (md5) fm3VarU0.get(i);
            if (i(md5Var)) {
                return md5Var;
            }
        }
        return null;
    }

    public final void f(jh6 jh6Var) {
        this.c.a(false, false);
        d(new kb5(jh6Var));
        try {
            qe5 qe5Var = this.h.i;
            q12 q12Var = this.s.s;
            qe5Var.n();
        } catch (RemoteException e) {
            r55.N("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void g(md5 md5Var, boolean z) {
        if (t()) {
            byte b = 0;
            boolean z2 = this.t.Q0(16) && this.t.a() != null;
            boolean z3 = this.t.Q0(31) || this.t.Q0(20);
            md5 md5VarC = C(md5Var);
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            w02.L(!false);
            sparseBooleanArray.append(1, true);
            w02.L(true);
            jh6 jh6Var = new jh6(new wq2(sparseBooleanArray));
            if (!z2 && z3) {
                lz7 lz7VarA = this.e.a(this.k, md5VarC);
                lz7VarA.a(new m23(lz7VarA, new xi(this, md5VarC, z, jh6Var), b), new qc5(this, (byte) 2));
            } else {
                if (!z2) {
                    r55.p0("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                }
                ao9.B(this.t);
                if (z) {
                    u(md5VarC);
                }
            }
        }
    }

    public final boolean h(md5 md5Var) {
        oc5 oc5Var;
        if (this.g.h.I0(md5Var) || this.h.f.I0(md5Var)) {
            return true;
        }
        synchronized (this.a) {
            oc5Var = this.x;
        }
        return oc5Var != null && oc5Var.o0.I0(md5Var);
    }

    public final boolean i(md5 md5Var) {
        return Objects.equals(md5Var.a.a.a, this.f.getPackageName()) && md5Var.b != 0 && new Bundle(md5Var.e).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean j() {
        boolean z;
        synchronized (this.a) {
            z = this.y;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(md5 md5Var, de4 de4Var) {
        byte b = this.I;
        if (b == 0 || md5Var.b != 0) {
            return;
        }
        int i = de4Var.a;
        se5 se5Var = this.h;
        if (i == -102 || i == -105) {
            boolean z = b == 1;
            se5Var.getClass();
            hc5 hc5Var = de4Var.e;
            py7 py7Var = de4Var.f;
            int iG = lc4.g(i);
            ke0 ke0Var = se5Var.u;
            if (ke0Var == null || ke0Var.a != iG) {
                String str = py7Var != null ? py7Var.b : "no error message provided";
                Bundle bundle = Bundle.EMPTY;
                if (hc5Var != null) {
                    Bundle bundle2 = hc5Var.a;
                    if (bundle2.containsKey("android.media.extras.ERROR_RESOLUTION_ACTION_INTENT")) {
                        bundle = bundle2;
                    } else if (py7Var != null) {
                        bundle = py7Var.c;
                    }
                    se5Var.u = new ke0(z, iG, str, bundle);
                    se5Var.P(se5Var.g.t);
                }
            }
        }
        if (i != 0 || se5Var.u == null) {
            return;
        }
        se5Var.u = null;
        se5Var.P(se5Var.g.t);
    }

    public final tk4 n(md5 md5Var, List list) {
        md5 md5VarC = C(md5Var);
        this.e.getClass();
        this.k.getClass();
        md5VarC.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = ((fc5) obj).a;
            str.getClass();
            if (str.length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() && !list.isEmpty()) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("no song id");
            ql3 ql3Var = new ql3();
            ql3Var.l(unsupportedOperationException);
            return ql3Var;
        }
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(n72.O((fc5) obj2));
        }
        return new tl3(arrayList2);
    }

    public final kd5 o(md5 md5Var) {
        kd5 kd5Var;
        fm3 fm3VarK;
        boolean z = this.A;
        fm3 fm3VarK2 = null;
        se5 se5Var = this.h;
        if (z && k(md5Var)) {
            se5Var.getClass();
            fy7 fy7Var = kd5.e;
            fy7 fy7Var2 = se5Var.y;
            fy7Var2.getClass();
            jh6 jh6Var = se5Var.z;
            jh6Var.getClass();
            if (se5Var.x.isEmpty()) {
                fm3 fm3Var = se5Var.w;
                fm3VarK2 = fm3Var == null ? null : fm3.k(fm3Var);
                fm3VarK = null;
            } else {
                fm3 fm3Var2 = se5Var.x;
                fm3VarK = fm3Var2 == null ? null : fm3.k(fm3Var2);
            }
            return new kd5(fy7Var2, jh6Var, fm3VarK2, fm3VarK);
        }
        gg6 gg6Var = this.e;
        gg6Var.getClass();
        jc5 jc5Var = this.k;
        jc5Var.getClass();
        tc5 tc5Var = jc5Var.a;
        PlaybackService playbackService = gg6Var.a;
        if (PlaybackService.z(jc5Var, md5Var) != kk1.h0) {
            fy7 fy7Var3 = kd5.e;
            fy7Var3.getClass();
            HashSet hashSet = new HashSet(fy7Var3.a);
            Iterator it = w61.a.iterator();
            while (it.hasNext()) {
                hashSet.add(new ey7((String) it.next(), Bundle.EMPTY));
            }
            kd5Var = new kd5(new fy7(hashSet), kd5.f, null, fm3.k(playbackService.t()));
        } else {
            jh6 jh6Var2 = kd5.f;
            fy7 fy7Var4 = kd5.e;
            fy7Var4.getClass();
            kd5Var = new kd5(fy7Var4, jh6Var2, null, null);
        }
        if (i(md5Var)) {
            this.A = true;
            fm3 fm3Var3 = kd5Var.d;
            if (fm3Var3 == null) {
                fm3Var3 = tc5Var.C;
            }
            if (fm3Var3.isEmpty()) {
                fm3 fm3Var4 = kd5Var.c;
                if (fm3Var4 == null) {
                    fm3Var4 = tc5Var.B;
                }
                se5Var.w = fm3Var4;
            } else {
                se5Var.x = fm3Var3;
                se5Var.O();
            }
            boolean zA = se5Var.z.a(17);
            jh6 jh6Var3 = kd5Var.b;
            byte b = 0;
            boolean z2 = zA != jh6Var3.a(17);
            se5Var.y = kd5Var.a;
            se5Var.z = jh6Var3;
            if (!se5Var.x.isEmpty()) {
                se5Var.O();
            }
            tc5 tc5Var2 = se5Var.g;
            if (z2) {
                ao9.P(tc5Var2.l, new he5(se5Var, tc5Var2.t, b));
                return kd5Var;
            }
            se5Var.P(tc5Var2.t);
        }
        return kd5Var;
    }

    public final tl3 p(md5 md5Var, ey7 ey7Var, Bundle bundle) {
        Object tg7Var;
        md5 md5VarC = C(md5Var);
        gg6 gg6Var = this.e;
        gg6Var.getClass();
        jc5 jc5Var = this.k;
        jc5Var.getClass();
        md5VarC.getClass();
        String str = ey7Var.b;
        bundle.getClass();
        PlaybackService playbackService = gg6Var.a;
        if (PlaybackService.z(jc5Var, md5VarC) == kk1.h0) {
            Log.w("AuvalysPlayback", "custom command " + str + " refused for a controller that is not the app, its notification or the car");
            return new tl3(new uy7(-4));
        }
        try {
            str.getClass();
            tg7Var = playbackService.w(str, bundle);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            wl1.A("command ", str, " failed", "AuvalysPlayback", thA);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        Bundle bundle2 = (Bundle) tg7Var;
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new tl3(new uy7(0, bundle2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final tk4 q(md5 md5Var, String str, int i, final hc5 hc5Var) {
        md5 md5VarE;
        boolean zEquals = Objects.equals(str, "androidx.media3.session.recent.root");
        Object[] objArr = 0;
        jc5 jc5Var = this.E;
        gg6 gg6Var = this.F;
        if (!zEquals) {
            md5 md5VarC = C(md5Var);
            gg6Var.getClass();
            jc5Var.getClass();
            md5VarC.getClass();
            str.getClass();
            xt2 xt2Var = fm3.Y;
            tl3 tl3Var = new tl3(de4.c(jd7.i0, hc5Var));
            tl3Var.a(new pc5(this, tl3Var, md5Var, i, (byte) 0), new qc5(this, (byte) 0));
            return tl3Var;
        }
        if (this.h.o == null) {
            return new tl3(de4.b(-6));
        }
        final byte b = 1;
        if (this.t.i() == 1) {
            if (this.A && (md5VarE = e()) != null) {
                md5Var = md5VarE;
            }
            lz7 lz7VarA = gg6Var.a(jc5Var, md5Var);
            final Object[] objArr2 = objArr == true ? 1 : 0;
            o3 o3VarO = o3.o(lz7VarA, new r13() { // from class: sc5
                @Override // defpackage.r13
                public final Object apply(Object obj) {
                    switch (objArr2) {
                        case 0:
                            return tc5.l(hc5Var, (nd5) obj);
                        default:
                            r55.N("MediaSessionImpl", "Failed fetching recent media item at boot time.", (Throwable) obj);
                            return new de4(-1, SystemClock.elapsedRealtime(), hc5Var, new py7("no error message provided", -1, Bundle.EMPTY), null, 4);
                    }
                }
            });
            r13 r13Var = new r13() { // from class: sc5
                @Override // defpackage.r13
                public final Object apply(Object obj) {
                    switch (b) {
                        case 0:
                            return tc5.l(hc5Var, (nd5) obj);
                        default:
                            r55.N("MediaSessionImpl", "Failed fetching recent media item at boot time.", (Throwable) obj);
                            return new de4(-1, SystemClock.elapsedRealtime(), hc5Var, new py7("no error message provided", -1, Bundle.EMPTY), null, 4);
                    }
                }
            };
            i0 i0Var = new i0();
            i0Var.l0 = o3VarO;
            i0Var.m0 = Throwable.class;
            i0Var.n0 = r13Var;
            o3VarO.a(i0Var, z22.X);
            return i0Var;
        }
        ub5 ub5Var = new ub5();
        xb5 xb5Var = new xb5();
        List list = Collections.EMPTY_LIST;
        xt2 xt2Var2 = fm3.Y;
        jd7 jd7Var = jd7.i0;
        zb5 zb5Var = new zb5();
        cc5 cc5Var = cc5.d;
        vc5 vc5Var = new vc5();
        vc5Var.r = Boolean.FALSE;
        vc5Var.s = Boolean.TRUE;
        wc5 wc5Var = new wc5(vc5Var);
        w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
        return new tl3(de4.c(fm3.n(new fc5("androidx.media3.session.recent.item", new wb5(ub5Var), null, new ac5(zb5Var), wc5Var, cc5Var)), hc5Var));
    }

    public final tl3 r(md5 md5Var, hc5 hc5Var) {
        boolean z = true;
        if (hc5Var != null && hc5Var.b && k(md5Var)) {
            if (this.h.o == null) {
                return new tl3(de4.b(-6));
            }
            ub5 ub5Var = new ub5();
            xb5 xb5Var = new xb5();
            List list = Collections.EMPTY_LIST;
            xt2 xt2Var = fm3.Y;
            jd7 jd7Var = jd7.i0;
            zb5 zb5Var = new zb5();
            cc5 cc5Var = cc5.d;
            vc5 vc5Var = new vc5();
            vc5Var.r = Boolean.TRUE;
            vc5Var.s = Boolean.FALSE;
            wc5 wc5Var = new wc5(vc5Var);
            if (((Uri) xb5Var.e) != null && ((UUID) xb5Var.d) == null) {
                z = false;
            }
            w02.L(z);
            fc5 fc5Var = new fc5("androidx.media3.session.recent.root", new wb5(ub5Var), null, new ac5(zb5Var), wc5Var, cc5Var);
            de4.d(fc5Var);
            return new tl3(new de4(0, SystemClock.elapsedRealtime(), hc5Var, null, fc5Var, 2));
        }
        md5 md5VarC = C(md5Var);
        this.F.getClass();
        this.E.getClass();
        md5VarC.getClass();
        ub5 ub5Var2 = new ub5();
        xb5 xb5Var2 = new xb5();
        List list2 = Collections.EMPTY_LIST;
        xt2 xt2Var2 = fm3.Y;
        jd7 jd7Var2 = jd7.i0;
        zb5 zb5Var2 = new zb5();
        cc5 cc5Var2 = cc5.d;
        vc5 vc5Var2 = new vc5();
        vc5Var2.r = Boolean.TRUE;
        vc5Var2.s = Boolean.FALSE;
        wc5 wc5Var2 = new wc5(vc5Var2);
        if (((Uri) xb5Var2.e) != null && ((UUID) xb5Var2.d) == null) {
            z = false;
        }
        w02.L(z);
        fc5 fc5Var2 = new fc5("root", new wb5(ub5Var2), null, new ac5(zb5Var2), wc5Var2, cc5Var2);
        de4.d(fc5Var2);
        return new tl3(new de4(0, SystemClock.elapsedRealtime(), hc5Var, null, fc5Var2, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(md5 md5Var, Intent intent) {
        boolean z;
        int i = md5Var.b;
        Bundle extras = intent.getExtras();
        g0 g0Var = null;
        KeyEvent keyEvent = (extras == null || !extras.containsKey("android.intent.extra.KEY_EVENT")) ? null : (KeyEvent) extras.getParcelable("android.intent.extra.KEY_EVENT");
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON")) {
            Context context = this.f;
            if ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && keyEvent != null) {
                G();
                this.e.getClass();
                if (keyEvent.getAction() != 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 272 && keyCode != 273) {
                        switch (keyCode) {
                        }
                        return true;
                    }
                    return true;
                }
                int keyCode2 = keyEvent.getKeyCode();
                boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.software.leanback");
                j85 j85Var = this.d;
                if (keyCode2 != 79 && keyCode2 != 85) {
                    g0 g0Var2 = (g0) j85Var.b;
                    if (g0Var2 != null) {
                        j85Var.removeCallbacks(g0Var2);
                        g0 g0Var3 = (g0) j85Var.b;
                        j85Var.b = null;
                        g0Var = g0Var3;
                    }
                    if (g0Var != null) {
                        ao9.P(j85Var, g0Var);
                    }
                } else if (!zHasSystemFeature && i == 0 && keyEvent.getRepeatCount() == 0) {
                    g0 g0Var4 = (g0) j85Var.b;
                    if (g0Var4 == null) {
                        g0 g0Var5 = new g0((Object) j85Var, (Object) md5Var, (Object) keyEvent, (byte) 20);
                        j85Var.b = g0Var5;
                        j85Var.postDelayed(g0Var5, ViewConfiguration.getDoubleTapTimeout());
                        return true;
                    }
                    if (g0Var4 != null) {
                        j85Var.removeCallbacks(g0Var4);
                        j85Var.b = null;
                    }
                    z = true;
                    if (this.A) {
                        se5 se5Var = this.h;
                        if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                            se5Var.B();
                            return true;
                        }
                        if (i != 0) {
                            ((ca5) ((ka4) se5Var.m.Z).Y).a.dispatchMediaButtonEvent(keyEvent);
                            return true;
                        }
                    } else {
                        boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                        if (keyEvent.getRepeatCount() > 0 || a(keyEvent, z, booleanExtra)) {
                            return true;
                        }
                    }
                } else {
                    g0 g0Var6 = (g0) j85Var.b;
                    if (g0Var6 != null) {
                        j85Var.removeCallbacks(g0Var6);
                        g0 g0Var7 = (g0) j85Var.b;
                        j85Var.b = null;
                        g0Var = g0Var7;
                    }
                    if (g0Var != null) {
                        ao9.P(j85Var, g0Var);
                    }
                }
                z = false;
                if (this.A) {
                }
            }
        }
        return false;
    }

    public final boolean t() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            du1 du1Var = this.w;
            if (du1Var != null) {
                MediaSessionService mediaSessionService = du1Var.a;
                int i = Build.VERSION.SDK_INT;
                if (i >= 31 && i < 33) {
                    int i2 = MediaSessionService.n0;
                    if (!mediaSessionService.d(null).p0) {
                        mediaSessionService.m(this.k, true);
                    }
                }
            }
            return true;
        }
        try {
            try {
                qj0 qj0Var = new qj0();
                qj0Var.c = new zf7();
                tj0 tj0Var = new tj0(qj0Var);
                qj0Var.b = tj0Var;
                qj0Var.a = wl1.class;
                try {
                    this.o.post(new vp2((Object) this, (Object) qj0Var, (byte) 21));
                    qj0Var.a = "onPlayRequested";
                } catch (Exception e) {
                    tj0Var.b(e);
                }
                return ((Boolean) tj0Var.Y.get()).booleanValue();
            } catch (ExecutionException e2) {
                e = e2;
                throw new IllegalStateException(e);
            }
        } catch (InterruptedException | ExecutionException e3) {
            e = e3;
            throw new IllegalStateException(e);
        }
    }

    public final void u(md5 md5Var) {
        C(md5Var);
        this.e.getClass();
    }

    public final tl3 v(md5 md5Var) {
        C(md5Var);
        this.F.getClass();
        tl3 tl3Var = new tl3(de4.b(-6));
        tl3Var.a(new rc5(this, tl3Var, md5Var, (byte) 1), new qc5(this, (byte) 0));
        return tl3Var;
    }

    public final tk4 w(md5 md5Var, List list, int i, long j) {
        gg6 gg6Var = this.e;
        jc5 jc5Var = this.k;
        md5 md5VarC = C(md5Var);
        gg6Var.getClass();
        jc5Var.getClass();
        md5VarC.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = ((fc5) obj).a;
            str.getClass();
            if (str.length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() && !list.isEmpty()) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("no song id");
            ql3 ql3Var = new ql3();
            ql3Var.l(unsupportedOperationException);
            return ql3Var;
        }
        j27 j27Var = gg6Var.a.B0;
        if (j27Var == null) {
            tt3.N0("queue");
            throw null;
        }
        j27Var.p = true;
        boolean z = arrayList.size() == list.size();
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(n72.O((fc5) obj2));
        }
        if (!z) {
            i = 0;
        }
        if (!z) {
            j = -9223372036854775807L;
        }
        return new tl3(new nd5(arrayList2, i, j));
    }

    public final lz7 x(md5 md5Var, String str, hc5 hc5Var) throws Throwable {
        ld5 ld5Var = md5Var.d;
        ld5Var.getClass();
        synchronized (this) {
            try {
                this.H.o(ld5Var, str);
                this.G.o(str, md5Var);
            } catch (Throwable th) {
                th = th;
                while (true) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
        gg6 gg6Var = this.F;
        jc5 jc5Var = this.E;
        md5 md5VarC = C(md5Var);
        gg6Var.getClass();
        lz7 lz7VarY = ao9.Y(new tl3(de4.b(-6)), new iy1(md5VarC, jc5Var, str, hc5Var));
        lz7VarY.a(new qm0((Object) this, (Object) lz7VarY, (Object) md5Var, (Object) str, (byte) 6), new qc5(this, (byte) 1));
        return lz7VarY;
    }

    public final tl3 y(md5 md5Var, String str) {
        C(md5Var);
        this.F.getClass();
        tl3 tl3Var = new tl3(new de4(0, SystemClock.elapsedRealtime(), null, null, null, 1));
        tl3Var.a(new g0((Object) this, (Object) md5Var, (Object) str, (byte) 17), new qc5(this, (byte) 0));
        return tl3Var;
    }

    public final void z(Runnable runnable) {
        ao9.P(this.l, runnable);
    }
}
