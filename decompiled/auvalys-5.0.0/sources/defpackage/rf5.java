package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rf5 extends Binder implements ph3 {
    public static final /* synthetic */ int n = 0;
    public final WeakReference g;
    public final aj0 h;
    public final Set i;
    public id7 j;
    public od7 k;
    public int l;
    public qf5 m;

    public rf5(tc5 tc5Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.g = new WeakReference(tc5Var);
        this.h = new aj0(tc5Var);
        this.i = Collections.synchronizedSet(new HashSet());
        this.j = id7.m0;
        this.k = od7.k0;
    }

    public static tk4 J0(tc5 tc5Var, md5 md5Var, int i, pf5 pf5Var, ui1 ui1Var) {
        if (tc5Var.j()) {
            return tl3.Y;
        }
        tk4 tk4Var = (tk4) pf5Var.i(tc5Var, md5Var, i);
        lz7 lz7Var = new lz7();
        tk4Var.a(new qm0((Object) tc5Var, (Object) lz7Var, (Object) ui1Var, (Object) tk4Var, (byte) 12), z22.X);
        return lz7Var;
    }

    public static void O0(tc5 tc5Var, md5 md5Var, int i, uy7 uy7Var) {
        try {
            ld5 ld5Var = md5Var.d;
            ld5Var.getClass();
            ld5Var.j(i, uy7Var);
            tc5Var.c.a(true, true);
        } catch (RemoteException e) {
            r55.q0("MediaSessionStub", "Failed to send result to controller " + md5Var, e);
        }
    }

    public static vl1 P0(ui1 ui1Var) {
        return new vl1((Object) new vl1((Object) ui1Var, (byte) 28), (byte) 27);
    }

    @Override // defpackage.ph3
    public final void A(jh3 jh3Var, int i) {
        md5 md5VarV0;
        if (jh3Var == null || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        N0(md5VarV0, i, 12, P0(new w65((byte) 21)));
    }

    @Override // defpackage.ph3
    public final void A0(jh3 jh3Var, int i, int i2) {
        if (jh3Var == null) {
            return;
        }
        if (i2 == 2 || i2 == 0 || i2 == 1) {
            M0(jh3Var, i, 15, P0(new fu1(i2, (byte) 7)));
        }
    }

    @Override // defpackage.ph3
    public final void B0(jh3 jh3Var, int i, final int i2, final int i3, final int i4) {
        if (jh3Var == null || i2 < 0 || i3 < i2 || i4 < 0) {
            return;
        }
        M0(jh3Var, i, 20, P0(new ui1() { // from class: cf5
            @Override // defpackage.ui1
            public final void accept(Object obj) {
                ((jj6) obj).s0(i2, i3, i4);
            }
        }));
    }

    @Override // defpackage.ph3
    public final void C0(jh3 jh3Var, int i, int i2, int i3) {
        if (jh3Var == null || i2 < 0 || i3 < 0) {
            return;
        }
        M0(jh3Var, i, 20, P0(new sk2(i2, i3, (byte) 5)));
    }

    @Override // defpackage.ph3
    public final void D(jh3 jh3Var, int i, int i2, Bundle bundle) {
        md5 md5VarV0;
        if (jh3Var == null || bundle == null || i2 < 0 || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        try {
            byte b = 1;
            N0(md5VarV0, i, 20, new hf5(new tc((Object) new bf5(fc5.b(md5VarV0.c, bundle), (byte) 0), (Object) new af5(this, i2, b), (byte) 28), b));
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // defpackage.ph3
    public final void D0(jh3 jh3Var, int i, int i2, Bundle bundle) {
        md5 md5VarV0;
        if (jh3Var == null || bundle == null || i2 < 0 || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        try {
            byte b = 1;
            N0(md5VarV0, i, 20, new hf5(new tc((Object) new bf5(fc5.b(md5VarV0.c, bundle), b), (Object) new af5(this, i2, (byte) 2), (byte) 28), b));
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // defpackage.ph3
    public final void E0(jh3 jh3Var, int i, boolean z) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 14, P0(new pk2((byte) 6, z)));
    }

    @Override // defpackage.ph3
    public final void F(jh3 jh3Var, int i, int i2) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 34, P0(new fu1(i2, (byte) 6)));
    }

    @Override // defpackage.ph3
    public final void G(jh3 jh3Var, int i) {
        md5 md5VarV0;
        if (jh3Var == null || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        N0(md5VarV0, i, 11, P0(new w65((byte) 17)));
    }

    public final void H0(jh3 jh3Var, md5 md5Var) {
        if (jh3Var == null) {
            k02.q(jh3Var);
            return;
        }
        tc5 tc5Var = (tc5) this.g.get();
        if (tc5Var == null || tc5Var.j()) {
            k02.q(jh3Var);
        } else {
            this.i.add(md5Var);
            ao9.P(tc5Var.l, new qm0((Object) this, (Object) md5Var, (Object) tc5Var, (Object) jh3Var, (byte) 11));
        }
    }

    @Override // defpackage.ph3
    public final void I(jh3 jh3Var, int i, tg0 tg0Var) {
        K(jh3Var, i, tg0Var, true);
    }

    public final void I0(jh3 jh3Var, final int i, final ey7 ey7Var, final int i2, final pf5 pf5Var) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final tc5 tc5Var = (tc5) this.g.get();
            if (tc5Var != null && !tc5Var.j()) {
                final md5 md5VarV0 = this.h.v0(jh3Var.asBinder());
                if (md5VarV0 == null) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                } else {
                    ao9.P(tc5Var.l, new Runnable() { // from class: ff5
                        @Override // java.lang.Runnable
                        public final void run() {
                            aj0 aj0Var = this.X.h;
                            md5 md5Var = md5VarV0;
                            if (aj0Var.I0(md5Var)) {
                                ey7 ey7Var2 = ey7Var;
                                tc5 tc5Var2 = tc5Var;
                                int i3 = i;
                                if (ey7Var2 != null) {
                                    if (!aj0Var.L0(md5Var, ey7Var2)) {
                                        rf5.O0(tc5Var2, md5Var, i3, new uy7(-4));
                                        return;
                                    }
                                } else if (!aj0Var.K0(md5Var, i2)) {
                                    rf5.O0(tc5Var2, md5Var, i3, new uy7(-4));
                                    return;
                                }
                                pf5Var.i(tc5Var2, md5Var, i3);
                            }
                        }
                    });
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                }
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // defpackage.ph3
    public final void J(jh3 jh3Var, int i, int i2) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 34, P0(new fu1(i2, (byte) 5)));
    }

    @Override // defpackage.ph3
    public final void K(jh3 jh3Var, int i, IBinder iBinder, boolean z) {
        md5 md5VarV0;
        if (jh3Var == null || iBinder == null || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        try {
            fm3 fm3VarA = tg0.a(iBinder);
            cm3 cm3VarJ = fm3.j();
            for (int i2 = 0; i2 < fm3VarA.size(); i2++) {
                Bundle bundle = (Bundle) fm3VarA.get(i2);
                bundle.getClass();
                cm3VarJ.c(fc5.b(md5VarV0.c, bundle));
            }
            N0(md5VarV0, i, 20, new hf5(new tc((Object) new sv1((Object) cm3VarJ.f(), z, (byte) 4), (Object) new df5((byte) 3), (byte) 27), (byte) 1));
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    public final int K0(md5 md5Var, jj6 jj6Var, int i) {
        if (jj6Var.Q0(17)) {
            aj0 aj0Var = this.h;
            if (!aj0Var.J0(md5Var, 17) && aj0Var.J0(md5Var, 16)) {
                return jj6Var.m0() + i;
            }
        }
        return i;
    }

    public final void L0(md5 md5Var, int i) {
        N0(md5Var, i, 1, P0(new tc((Object) this, (Object) md5Var, (byte) 24)));
    }

    @Override // defpackage.ph3
    public final void M(jh3 jh3Var, int i, int i2, int i3) {
        if (jh3Var == null || i2 < 0 || i3 < i2) {
            return;
        }
        M0(jh3Var, i, 20, new vl1((Object) new ze5(this, i2, i3), (byte) 27));
    }

    public final void M0(jh3 jh3Var, int i, int i2, vl1 vl1Var) {
        md5 md5VarV0 = this.h.v0(jh3Var.asBinder());
        if (md5VarV0 != null) {
            N0(md5VarV0, i, i2, vl1Var);
        }
    }

    @Override // defpackage.ph3
    public final void N(jh3 jh3Var, int i, int i2) {
        if (jh3Var == null || i2 < 0) {
            return;
        }
        M0(jh3Var, i, 20, new vl1((Object) new af5(this, i2, (byte) 4), (byte) 27));
    }

    public final void N0(final md5 md5Var, final int i, final int i2, final pf5 pf5Var) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final tc5 tc5Var = (tc5) this.g.get();
            if (tc5Var != null && !tc5Var.j()) {
                ao9.P(tc5Var.l, new Runnable() { // from class: gf5
                    @Override // java.lang.Runnable
                    public final void run() {
                        aj0 aj0Var = this.X.h;
                        final md5 md5Var2 = md5Var;
                        int i3 = i2;
                        boolean zJ0 = aj0Var.J0(md5Var2, i3);
                        final tc5 tc5Var2 = tc5Var;
                        final int i4 = i;
                        if (!zJ0) {
                            rf5.O0(tc5Var2, md5Var2, i4, new uy7(-4));
                            return;
                        }
                        gg6 gg6Var = tc5Var2.e;
                        tc5Var2.C(md5Var2);
                        gg6Var.getClass();
                        final pf5 pf5Var2 = pf5Var;
                        if (i3 != 27) {
                            aj0Var.T(md5Var2, i3, new eh1() { // from class: kf5
                                @Override // defpackage.eh1
                                public final tk4 run() {
                                    return (tk4) pf5Var2.i(tc5Var2, md5Var2, i4);
                                }
                            });
                        } else {
                            pf5Var2.i(tc5Var2, md5Var2, i4);
                            aj0Var.T(md5Var2, i3, new jf5());
                        }
                    }
                });
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // defpackage.ph3
    public final void P(jh3 jh3Var, int i, int i2, int i3, IBinder iBinder) {
        md5 md5VarV0;
        if (jh3Var == null || iBinder == null || i2 < 0 || i3 < i2 || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        try {
            fm3 fm3VarA = tg0.a(iBinder);
            cm3 cm3VarJ = fm3.j();
            for (int i4 = 0; i4 < fm3VarA.size(); i4++) {
                Bundle bundle = (Bundle) fm3VarA.get(i4);
                bundle.getClass();
                cm3VarJ.c(fc5.b(md5VarV0.c, bundle));
            }
            N0(md5VarV0, i, 20, new hf5(new tc((Object) new be5(cm3VarJ.f()), (Object) new ze5(this, i2, i3), (byte) 28), (byte) 1));
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // defpackage.ph3
    public final void Q(jh3 jh3Var, int i, int i2, int i3) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 27, P0(new ze5(this, i2, i3)));
    }

    public final zh6 Q0(zh6 zh6Var) {
        fm3 fm3Var = zh6Var.F.a;
        vl3 vl3Var = new vl3(4);
        yy2 yy2Var = new yy2(4);
        for (int i = 0; i < fm3Var.size(); i++) {
            sc9 sc9Var = ((hd9) fm3Var.get(i)).b;
            String str = sc9Var.b;
            String string = (String) this.j.get(sc9Var);
            if (string == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.l;
                this.l = i2 + 1;
                String str2 = ao9.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                string = sb.toString();
            }
            vl3Var.E(sc9Var, string);
            yy2Var.v(str, string);
        }
        this.j = vl3Var.B();
        this.k = yy2Var.f(false);
        cm3 cm3VarJ = fm3.j();
        for (int i3 = 0; i3 < fm3Var.size(); i3++) {
            hd9 hd9Var = (hd9) fm3Var.get(i3);
            cm3VarJ.c(new hd9(R0(hd9Var.b), hd9Var.c, hd9Var.d, hd9Var.e));
        }
        zh6 zh6VarB = zh6Var.b(new id9(cm3VarJ.f()));
        bd9 bd9Var = zh6VarB.G;
        if (bd9Var.H.isEmpty()) {
            return zh6VarB;
        }
        ad9 ad9VarC = bd9Var.a().c();
        jj9 it = bd9Var.H.values().iterator();
        while (it.hasNext()) {
            xc9 xc9Var = (xc9) it.next();
            ad9VarC.a(new xc9(R0(xc9Var.a), xc9Var.b));
        }
        return zh6VarB.o(ad9VarC.b());
    }

    @Override // defpackage.ph3
    public final void R(jh3 jh3Var, int i) {
        md5 md5VarV0;
        if (jh3Var == null || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        N0(md5VarV0, i, 9, P0(new w65((byte) 22)));
    }

    public final sc9 R0(sc9 sc9Var) {
        int i = sc9Var.a;
        String str = (String) this.j.get(sc9Var);
        if (str == null) {
            str = sc9Var.b;
        }
        int i2 = 0;
        while (true) {
            jx2[] jx2VarArr = sc9Var.d;
            if (i2 >= i) {
                return new sc9(str, jx2VarArr);
            }
            if (jx2VarArr[i2].m != null) {
                jx2[] jx2VarArr2 = new jx2[i];
                for (int i3 = 0; i3 < i; i3++) {
                    jx2 jx2Var = jx2VarArr[i3];
                    String str2 = jx2Var.m;
                    String str3 = str2 != null ? (String) this.k.get(str2) : null;
                    if (str3 != null) {
                        ix2 ix2VarA = jx2Var.a();
                        ix2VarA.l = str3;
                        jx2VarArr2[i3] = new jx2(ix2VarA);
                    } else {
                        jx2VarArr2[i3] = jx2Var;
                    }
                }
                return new sc9(str, jx2VarArr2);
            }
            i2++;
        }
    }

    @Override // defpackage.ph3
    public final void S(jh3 jh3Var, int i, int i2, long j) {
        if (jh3Var == null || i2 < 0) {
            return;
        }
        M0(jh3Var, i, 10, new vl1((Object) new iu1(i2, j, this), (byte) 27));
    }

    @Override // defpackage.ph3
    public final void T(jh3 jh3Var, int i, IBinder iBinder) {
        md5 md5VarV0;
        if (jh3Var == null || iBinder == null || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        try {
            fm3 fm3VarA = tg0.a(iBinder);
            cm3 cm3VarJ = fm3.j();
            for (int i2 = 0; i2 < fm3VarA.size(); i2++) {
                Bundle bundle = (Bundle) fm3VarA.get(i2);
                bundle.getClass();
                cm3VarJ.c(fc5.b(md5VarV0.c, bundle));
            }
            N0(md5VarV0, i, 20, new hf5(new tc((Object) new xk2(cm3VarJ.f(), (byte) 2), (Object) new w65((byte) 25), (byte) 28), (byte) 1));
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // defpackage.ph3
    public final void V(jh3 jh3Var, int i) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 4, P0(new w65((byte) 29)));
    }

    @Override // defpackage.ph3
    public final void X(jh3 jh3Var, int i, int i2, IBinder iBinder) {
        md5 md5VarV0;
        if (jh3Var == null || iBinder == null || i2 < 0 || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        try {
            fm3 fm3VarA = tg0.a(iBinder);
            cm3 cm3VarJ = fm3.j();
            for (int i3 = 0; i3 < fm3VarA.size(); i3++) {
                Bundle bundle = (Bundle) fm3VarA.get(i3);
                bundle.getClass();
                cm3VarJ.c(fc5.b(md5VarV0.c, bundle));
            }
            byte b = 1;
            N0(md5VarV0, i, 20, new hf5(new tc((Object) new xk2(cm3VarJ.f(), b), (Object) new af5(this, i2, (byte) 3), (byte) 28), b));
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // defpackage.ph3
    public final void Y(jh3 jh3Var, int i) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 6, P0(new w65((byte) 19)));
    }

    @Override // defpackage.ph3
    public final void a(jh3 jh3Var, int i, Bundle bundle) {
        fh1 fh1Var;
        if (jh3Var == null || bundle == null) {
            return;
        }
        try {
            uy7 uy7VarA = uy7.a(bundle);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                aj0 aj0Var = this.h;
                IBinder iBinderAsBinder = jh3Var.asBinder();
                synchronized (aj0Var.X) {
                    try {
                        md5 md5VarV0 = aj0Var.v0(iBinderAsBinder);
                        fh1Var = md5VarV0 != null ? (fh1) ((ot) aj0Var.Z).get(md5VarV0) : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ar5 ar5Var = fh1Var != null ? fh1Var.b : null;
                if (ar5Var == null) {
                    return;
                }
                ar5Var.f(i, uy7VarA);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
        }
    }

    @Override // defpackage.ph3
    public final void b0(jh3 jh3Var, int i, long j) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 5, P0(new t00(j)));
    }

    @Override // defpackage.ph3
    public final void c0(jh3 jh3Var, int i) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 2, P0(new df5((byte) 0)));
    }

    @Override // defpackage.ph3
    public final void d0(jh3 jh3Var, int i, int i2) {
        if (jh3Var == null || i2 < 0) {
            return;
        }
        M0(jh3Var, i, 10, new vl1((Object) new af5(this, i2, (byte) 0), (byte) 27));
    }

    @Override // defpackage.ph3
    public final void e0(jh3 jh3Var, int i) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 26, P0(new w65((byte) 24)));
    }

    @Override // defpackage.ph3
    public final void f0(jh3 jh3Var, int i, boolean z) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 1, P0(new pk2((byte) 4, z)));
    }

    @Override // defpackage.ph3
    public final void g(jh3 jh3Var, int i, Bundle bundle, boolean z) {
        if (jh3Var == null || bundle == null) {
            return;
        }
        try {
            M0(jh3Var, i, 35, P0(new sv1((Object) ty.a(bundle), z, (byte) 3)));
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e);
        }
    }

    @Override // defpackage.ph3
    public final void g0(jh3 jh3Var, int i, Bundle bundle) {
        m0(jh3Var, i, bundle, true);
    }

    @Override // defpackage.ph3
    public final void h(jh3 jh3Var, int i) {
        md5 md5VarV0;
        if (jh3Var == null || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        N0(md5VarV0, i, 1, P0(new w65((byte) 14)));
    }

    @Override // defpackage.ph3
    public final void h0(jh3 jh3Var, int i) {
        if (jh3Var == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            tc5 tc5Var = (tc5) this.g.get();
            if (tc5Var != null && !tc5Var.j()) {
                ao9.P(tc5Var.l, new vp2((Object) this, (Object) jh3Var, (byte) 25));
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // defpackage.ph3
    public final void k0(jh3 jh3Var, int i, Surface surface) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 27, P0(new tc((Object) this, (Object) surface, (byte) 25)));
    }

    @Override // defpackage.ph3
    public final void l(jh3 jh3Var, int i) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 24, P0(new w65((byte) 13)));
    }

    @Override // defpackage.ph3
    public final void l0(jh3 jh3Var, int i, Bundle bundle) {
        tc5 tc5Var = (tc5) this.g.get();
        if (jh3Var == null || bundle == null || tc5Var == null) {
            k02.q(jh3Var);
            return;
        }
        try {
            Context context = tc5Var.f;
            mh1 mh1VarA = mh1.a(bundle);
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            String str = mh1VarA.c;
            if (k02.n(context, str, callingUid) == 1) {
                r55.p0("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                k02.q(jh3Var);
                return;
            }
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = mh1VarA.d;
            }
            try {
                te5 te5Var = new te5(str, callingPid, callingUid);
                boolean zF = n85.D(context).F(te5Var);
                int i2 = mh1VarA.a;
                int i3 = mh1VarA.b;
                H0(jh3Var, new md5(te5Var, i2, i3, zF, new mf5(jh3Var, i3), mh1VarA.e));
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e);
        }
    }

    @Override // defpackage.ph3
    public final void m(jh3 jh3Var, int i, Bundle bundle, long j) {
        md5 md5VarV0;
        if (jh3Var == null || bundle == null || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        try {
            N0(md5VarV0, i, 31, new hf5(new tc((Object) new mh0(j, fc5.b(md5VarV0.c, bundle)), (Object) new df5((byte) 3), (byte) 27), (byte) 1));
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // defpackage.ph3
    public final void m0(jh3 jh3Var, int i, Bundle bundle, boolean z) {
        md5 md5VarV0;
        if (jh3Var == null || bundle == null || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        try {
            N0(md5VarV0, i, 31, new hf5(new tc((Object) new sv1((Object) fc5.b(md5VarV0.c, bundle), z, (byte) 2), (Object) new df5((byte) 3), (byte) 27), (byte) 1));
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // defpackage.ph3
    public final void n0(jh3 jh3Var) {
        if (jh3Var == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            tc5 tc5Var = (tc5) this.g.get();
            if (tc5Var != null && !tc5Var.j()) {
                md5 md5VarV0 = this.h.v0(jh3Var.asBinder());
                if (md5VarV0 != null) {
                    ao9.P(tc5Var.l, new vp2((Object) this, (Object) md5VarV0, (byte) 26));
                }
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // defpackage.ph3
    public final void o(jh3 jh3Var, int i) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 24, P0(new w65((byte) 28)));
    }

    @Override // defpackage.ph3
    public final void o0(jh3 jh3Var, int i, int i2) {
        if (jh3Var == null || i2 < 0) {
            return;
        }
        M0(jh3Var, i, 25, P0(new fu1(i2, (byte) 9)));
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        md5 md5VarV0;
        byte b = 1;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        byte b2 = 26;
        switch (i) {
            case 3002:
                w(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3003:
                o0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3004:
                x(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3005:
                e0(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3006:
                y0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3007:
                m0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), (Bundle) kz7.w0(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                m(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), (Bundle) kz7.w0(parcel, Bundle.CREATOR), parcel.readLong());
                return true;
            case 3009:
                m0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), (Bundle) kz7.w0(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                K(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                K(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                t(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt(), parcel.readLong());
                return true;
            case 3013:
                f0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3014:
                a(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), (Bundle) kz7.w0(parcel, Bundle.CREATOR));
                return true;
            case 3015:
                l0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), (Bundle) kz7.w0(parcel, Bundle.CREATOR));
                return true;
            case 3016:
                jh3 jh3VarH0 = mb5.H0(parcel.readStrongBinder());
                int i3 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                r(jh3VarH0, i3, (Bundle) kz7.w0(parcel, creator), (Bundle) kz7.w0(parcel, creator), false);
                return true;
            case 3017:
                A0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3018:
                E0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3019:
                N(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3020:
                M(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3021:
                t0(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3022:
                C0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3023:
                B0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3024:
                p(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3025:
                h(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3026:
                c0(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3027:
                p0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), (Bundle) kz7.w0(parcel, Bundle.CREATOR));
                return true;
            case 3028:
                v(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3029:
                jh3 jh3VarH02 = mb5.H0(parcel.readStrongBinder());
                int i4 = parcel.readInt();
                Bundle bundle = (Bundle) kz7.w0(parcel, Bundle.CREATOR);
                if (jh3VarH02 != null && bundle != null && (md5VarV0 = this.h.v0(jh3VarH02.asBinder())) != null) {
                    try {
                        N0(md5VarV0, i4, 20, new hf5(new tc((Object) new bf5(fc5.b(md5VarV0.c, bundle), (byte) 2), (Object) new w65(b2), (byte) 28), b));
                    } catch (RuntimeException e) {
                        r55.q0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    }
                }
                return true;
            case 3030:
                D(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) kz7.w0(parcel, Bundle.CREATOR));
                return true;
            case 3031:
                T(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3032:
                X(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3033:
                v0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), (Bundle) kz7.w0(parcel, Bundle.CREATOR));
                return true;
            case 3034:
                z0(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3035:
                h0(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3036:
                V(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3037:
                d0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3038:
                b0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readLong());
                return true;
            case 3039:
                S(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readLong());
                return true;
            case 3040:
                G(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3041:
                A(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3042:
                Y(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3043:
                u(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3044:
                k0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), (Surface) kz7.w0(parcel, Surface.CREATOR));
                return true;
            case 3045:
                n0(mb5.H0(parcel.readStrongBinder()));
                return true;
            case 3046:
                x0(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3047:
                R(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3048:
                z(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), (Bundle) kz7.w0(parcel, Bundle.CREATOR));
                return true;
            case 3049:
                jh3 jh3VarH03 = mb5.H0(parcel.readStrongBinder());
                int i5 = parcel.readInt();
                String string = parcel.readString();
                Bundle bundle2 = (Bundle) kz7.w0(parcel, Bundle.CREATOR);
                if (jh3VarH03 != null && string != null && bundle2 != null) {
                    if (TextUtils.isEmpty(string)) {
                        r55.p0("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                    } else {
                        try {
                            I0(jh3VarH03, i5, null, 40010, new hf5(new w65(string, l67.a(bundle2)), b));
                        } catch (RuntimeException e2) {
                            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for Rating", e2);
                        }
                    }
                }
                return true;
            case 3050:
                jh3 jh3VarH04 = mb5.H0(parcel.readStrongBinder());
                int i6 = parcel.readInt();
                Bundle bundle3 = (Bundle) kz7.w0(parcel, Bundle.CREATOR);
                if (jh3VarH04 != null && bundle3 != null) {
                    try {
                        I0(jh3VarH04, i6, null, 40010, new hf5(new df5((Object) l67.a(bundle3), (byte) 4), b));
                    } catch (RuntimeException e3) {
                        r55.q0("MediaSessionStub", "Ignoring malformed Bundle for Rating", e3);
                    }
                }
                return true;
            case 3051:
                s(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3052:
                F(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3053:
                J(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3054:
                u0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0, parcel.readInt());
                return true;
            case 3055:
                D0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) kz7.w0(parcel, Bundle.CREATOR));
                return true;
            case 3056:
                P(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3057:
                g(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), (Bundle) kz7.w0(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3058:
                l(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3059:
                o(mb5.H0(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3060:
                jh3 jh3VarH05 = mb5.H0(parcel.readStrongBinder());
                int i7 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                r(jh3VarH05, i7, (Bundle) kz7.w0(parcel, creator2), (Bundle) kz7.w0(parcel, creator2), parcel.readInt() != 0);
                return true;
            case 3061:
                w0(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), (Surface) kz7.w0(parcel, Surface.CREATOR), parcel.readInt(), parcel.readInt());
                return true;
            case 3062:
                Q(mb5.H0(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            default:
                hc5 hc5VarA = null;
                switch (i) {
                    case 4001:
                        jh3 jh3VarH06 = mb5.H0(parcel.readStrongBinder());
                        int i8 = parcel.readInt();
                        Bundle bundle4 = (Bundle) kz7.w0(parcel, Bundle.CREATOR);
                        if (jh3VarH06 != null) {
                            if (bundle4 == null) {
                                I0(jh3VarH06, i8, null, 50000, new hf5(new vl1(hc5VarA, b2), z ? (byte) 1 : (byte) 0));
                            } else {
                                try {
                                    hc5VarA = hc5.a(bundle4);
                                    I0(jh3VarH06, i8, null, 50000, new hf5(new vl1(hc5VarA, b2), z ? (byte) 1 : (byte) 0));
                                } catch (RuntimeException e4) {
                                    r55.q0("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e4);
                                }
                            }
                        }
                        return true;
                    case 4002:
                        jh3 jh3VarH07 = mb5.H0(parcel.readStrongBinder());
                        int i9 = parcel.readInt();
                        String string2 = parcel.readString();
                        if (jh3VarH07 != null) {
                            if (TextUtils.isEmpty(string2)) {
                                r55.p0("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            I0(jh3VarH07, i9, null, 50004, new hf5(new w65(string2), z ? (byte) 1 : (byte) 0));
                            return true;
                        }
                        return true;
                    case 4003:
                        jh3 jh3VarH08 = mb5.H0(parcel.readStrongBinder());
                        int i10 = parcel.readInt();
                        String string3 = parcel.readString();
                        int i11 = parcel.readInt();
                        int i12 = parcel.readInt();
                        Bundle bundle5 = (Bundle) kz7.w0(parcel, Bundle.CREATOR);
                        if (jh3VarH08 != null) {
                            if (TextUtils.isEmpty(string3)) {
                                r55.p0("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                            } else if (i11 < 0) {
                                r55.p0("MediaSessionStub", "getChildren(): Ignoring negative page");
                            } else if (i12 < 1) {
                                r55.p0("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                            } else if (bundle5 == null) {
                                I0(jh3VarH08, i10, null, 50003, new hf5(new vk2(string3, i11, i12, hc5VarA), z ? (byte) 1 : (byte) 0));
                            } else {
                                try {
                                    hc5VarA = hc5.a(bundle5);
                                    I0(jh3VarH08, i10, null, 50003, new hf5(new vk2(string3, i11, i12, hc5VarA), z ? (byte) 1 : (byte) 0));
                                } catch (RuntimeException e5) {
                                    r55.q0("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e5);
                                }
                            }
                        }
                        return true;
                    case 4004:
                        jh3 jh3VarH09 = mb5.H0(parcel.readStrongBinder());
                        int i13 = parcel.readInt();
                        String string4 = parcel.readString();
                        Bundle bundle6 = (Bundle) kz7.w0(parcel, Bundle.CREATOR);
                        if (jh3VarH09 != null) {
                            if (TextUtils.isEmpty(string4)) {
                                r55.p0("MediaSessionStub", "search(): Ignoring empty query");
                            } else if (bundle6 == null) {
                                I0(jh3VarH09, i13, null, 50005, new hf5(new df5(string4, hc5VarA), z ? (byte) 1 : (byte) 0));
                            } else {
                                try {
                                    hc5VarA = hc5.a(bundle6);
                                    I0(jh3VarH09, i13, null, 50005, new hf5(new df5(string4, hc5VarA), z ? (byte) 1 : (byte) 0));
                                } catch (RuntimeException e6) {
                                    r55.q0("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e6);
                                }
                            }
                        }
                        return true;
                    case 4005:
                        jh3 jh3VarH010 = mb5.H0(parcel.readStrongBinder());
                        int i14 = parcel.readInt();
                        String string5 = parcel.readString();
                        int i15 = parcel.readInt();
                        int i16 = parcel.readInt();
                        Bundle bundle7 = (Bundle) kz7.w0(parcel, Bundle.CREATOR);
                        if (jh3VarH010 != null) {
                            if (TextUtils.isEmpty(string5)) {
                                r55.p0("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                            } else if (i15 < 0) {
                                r55.p0("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                            } else if (i16 < 1) {
                                r55.p0("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                            } else if (bundle7 == null) {
                                I0(jh3VarH010, i14, null, 50006, new hf5(new fu1(string5, i15, i16, hc5VarA), z ? (byte) 1 : (byte) 0));
                            } else {
                                try {
                                    hc5VarA = hc5.a(bundle7);
                                    I0(jh3VarH010, i14, null, 50006, new hf5(new fu1(string5, i15, i16, hc5VarA), z ? (byte) 1 : (byte) 0));
                                } catch (RuntimeException e7) {
                                    r55.q0("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e7);
                                }
                            }
                        }
                        return true;
                    case 4006:
                        jh3 jh3VarH011 = mb5.H0(parcel.readStrongBinder());
                        int i17 = parcel.readInt();
                        String string6 = parcel.readString();
                        Bundle bundle8 = (Bundle) kz7.w0(parcel, Bundle.CREATOR);
                        if (jh3VarH011 != null) {
                            if (TextUtils.isEmpty(string6)) {
                                r55.p0("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                            } else if (bundle8 == null) {
                                I0(jh3VarH011, i17, null, 50001, new hf5(new tc(string6, hc5VarA, b2), z ? (byte) 1 : (byte) 0));
                            } else {
                                try {
                                    hc5VarA = hc5.a(bundle8);
                                    I0(jh3VarH011, i17, null, 50001, new hf5(new tc(string6, hc5VarA, b2), z ? (byte) 1 : (byte) 0));
                                } catch (RuntimeException e8) {
                                    r55.q0("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                }
                            }
                        }
                        return true;
                    case 4007:
                        jh3 jh3VarH012 = mb5.H0(parcel.readStrongBinder());
                        int i18 = parcel.readInt();
                        String string7 = parcel.readString();
                        if (jh3VarH012 != null) {
                            if (TextUtils.isEmpty(string7)) {
                                r55.p0("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            I0(jh3VarH012, i18, null, 50002, new hf5(new vl1((Object) string7, (byte) 25), z ? (byte) 1 : (byte) 0));
                            return true;
                        }
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
        }
    }

    @Override // defpackage.ph3
    public final void p(jh3 jh3Var, int i) {
        md5 md5VarV0;
        if (jh3Var == null || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        L0(md5VarV0, i);
    }

    @Override // defpackage.ph3
    public final void p0(jh3 jh3Var, int i, Bundle bundle) {
        if (jh3Var == null || bundle == null) {
            return;
        }
        try {
            M0(jh3Var, i, 13, P0(new la5(new cg6(bundle.getFloat(cg6.e, 1.0f), bundle.getFloat(cg6.f, 1.0f)), (byte) 2)));
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e);
        }
    }

    @Override // defpackage.ph3
    public final void r(final jh3 jh3Var, final int i, Bundle bundle, Bundle bundle2, boolean z) {
        Bundle bundleK = ao9.k(bundle2);
        if (jh3Var == null || bundle == null || bundleK == null) {
            return;
        }
        try {
            final ey7 ey7VarA = ey7.a(bundle);
            if (!ib1.m(ey7VarA.b)) {
                I0(jh3Var, i, ey7VarA, 0, new hf5(new tc(z, ey7VarA, bundleK), (byte) 1));
                return;
            }
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                final tc5 tc5Var = (tc5) this.g.get();
                if (tc5Var != null && !tc5Var.j()) {
                    final md5 md5VarV0 = this.h.v0(jh3Var.asBinder());
                    if (md5VarV0 == null) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    } else {
                        ao9.P(tc5Var.l, new Runnable() { // from class: if5
                            @Override // java.lang.Runnable
                            public final void run() {
                                ey7 ey7Var = ey7VarA;
                                String str = ey7Var.b;
                                tc5 tc5Var2 = tc5Var;
                                int i2 = i;
                                rf5 rf5Var = this.X;
                                aj0 aj0Var = rf5Var.h;
                                md5 md5Var = md5VarV0;
                                if (aj0Var.I0(md5Var)) {
                                    try {
                                        ib1 ib1VarC = ib1.c(ey7Var);
                                        Object obj = ib1VarC.j;
                                        int i3 = ib1VarC.b;
                                        if (!ib1VarC.a()) {
                                            r55.p0("MediaSessionStub", "Can't execute predefined custom command: " + str);
                                            rf5.O0(tc5Var2, md5Var, i2, new uy7(-6));
                                            return;
                                        }
                                        ey7 ey7Var2 = ib1VarC.a;
                                        boolean z2 = true;
                                        if (ey7Var2 != null) {
                                            w02.L(ey7Var2.a == 40010);
                                            rf5Var.I0(jh3Var, i2, null, 40010, new hf5(new lf5(ib1VarC), (byte) 1));
                                            return;
                                        }
                                        jj6 jj6Var = tc5Var2.t;
                                        if (i3 == 1) {
                                            if (obj != null) {
                                                zBooleanValue = ((Boolean) obj).booleanValue();
                                            } else if (!jj6Var.s()) {
                                                zBooleanValue = true;
                                            }
                                        }
                                        if (zBooleanValue) {
                                            rf5Var.L0(md5Var, i2);
                                        } else if (i3 == 31) {
                                            obj.getClass();
                                            rf5Var.N0(md5Var, i2, 31, new hf5(new tc(new sv1(obj, z2, (byte) 2), new df5((byte) 3), (byte) 27), (byte) 1));
                                        } else {
                                            rf5Var.N0(md5Var, i2, i3, rf5.P0(new lf5(ib1VarC)));
                                        }
                                        aj0Var.s0(md5Var);
                                    } catch (RuntimeException e) {
                                        r55.q0("MediaSessionStub", "Failed to convert predefined custom command: " + str, e);
                                        rf5.O0(tc5Var2, md5Var, i2, new uy7(-3));
                                    }
                                }
                            }
                        });
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                }
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    @Override // defpackage.ph3
    public final void r0(jh3 jh3Var, int i, Bundle bundle, Bundle bundle2) {
        r(jh3Var, i, bundle, bundle2, false);
    }

    @Override // defpackage.ph3
    public final void s(jh3 jh3Var, int i, int i2, int i3) {
        if (jh3Var == null || i2 < 0) {
            return;
        }
        M0(jh3Var, i, 33, P0(new sk2(i2, i3, (byte) 4)));
    }

    @Override // defpackage.ph3
    public final void t(jh3 jh3Var, int i, IBinder iBinder, int i2, long j) {
        md5 md5VarV0;
        if (jh3Var == null || iBinder == null) {
            return;
        }
        if ((i2 == -1 || i2 >= 0) && (md5VarV0 = this.h.v0(jh3Var.asBinder())) != null) {
            try {
                fm3 fm3VarA = tg0.a(iBinder);
                cm3 cm3VarJ = fm3.j();
                for (int i3 = 0; i3 < fm3VarA.size(); i3++) {
                    Bundle bundle = (Bundle) fm3VarA.get(i3);
                    bundle.getClass();
                    cm3VarJ.c(fc5.b(md5VarV0.c, bundle));
                }
                N0(md5VarV0, i, 20, new hf5(new tc((Object) new iu1(i2, j, cm3VarJ.f()), (Object) new df5((byte) 3), (byte) 27), (byte) 1));
            } catch (RuntimeException e) {
                r55.q0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    @Override // defpackage.ph3
    public final void t0(jh3 jh3Var, int i) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 20, P0(new df5((byte) 1)));
    }

    @Override // defpackage.ph3
    public final void u(jh3 jh3Var, int i) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 8, P0(new w65((byte) 15)));
    }

    @Override // defpackage.ph3
    public final void u0(jh3 jh3Var, int i, final boolean z, final int i2) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 34, P0(new ui1() { // from class: ef5
            @Override // defpackage.ui1
            public final void accept(Object obj) {
                ((jj6) obj).F(i2, z);
            }
        }));
    }

    @Override // defpackage.ph3
    public final void v(jh3 jh3Var, int i, float f) {
        if (jh3Var == null || f <= 0.0f) {
            return;
        }
        M0(jh3Var, i, 13, P0(new qk2(f, (byte) 3)));
    }

    @Override // defpackage.ph3
    public final void v0(jh3 jh3Var, int i, Bundle bundle) {
        md5 md5VarV0;
        if (jh3Var == null || bundle == null || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        try {
            N0(md5VarV0, i, 19, P0(new nk2(wc5.b(md5VarV0.c, bundle), (byte) 2)));
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e);
        }
    }

    @Override // defpackage.ph3
    public final void w(jh3 jh3Var, int i, float f) {
        if (jh3Var == null || f < 0.0f || f > 1.0f) {
            return;
        }
        M0(jh3Var, i, 24, P0(new qk2(f, (byte) 4)));
    }

    @Override // defpackage.ph3
    public final void w0(jh3 jh3Var, int i, Surface surface, int i2, int i3) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 27, P0(new ia5((byte) 2, i2, i3, this, surface)));
    }

    @Override // defpackage.ph3
    public final void x(jh3 jh3Var, int i) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 26, P0(new w65((byte) 16)));
    }

    @Override // defpackage.ph3
    public final void x0(jh3 jh3Var, int i) {
        md5 md5VarV0;
        if (jh3Var == null || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        N0(md5VarV0, i, 7, P0(new w65((byte) 18)));
    }

    @Override // defpackage.ph3
    public final void y0(jh3 jh3Var, int i, boolean z) {
        if (jh3Var == null) {
            return;
        }
        M0(jh3Var, i, 26, P0(new pk2((byte) 5, z)));
    }

    @Override // defpackage.ph3
    public final void z(jh3 jh3Var, int i, Bundle bundle) {
        if (jh3Var == null || bundle == null) {
            return;
        }
        try {
            M0(jh3Var, i, 29, P0(new tc((Object) this, (Object) bd9.b(bundle), (byte) 22)));
        } catch (RuntimeException e) {
            r55.q0("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e);
        }
    }

    @Override // defpackage.ph3
    public final void z0(jh3 jh3Var, int i) {
        md5 md5VarV0;
        if (jh3Var == null || (md5VarV0 = this.h.v0(jh3Var.asBinder())) == null) {
            return;
        }
        N0(md5VarV0, i, 3, P0(new w65((byte) 27)));
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
