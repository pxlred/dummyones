package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cx1 implements sf5 {
    public static final /* synthetic */ int k = 0;
    public final w30 a;
    public final yr1 b;
    public ww1 c;
    public ww1 d;
    public final long e;
    public final long f;
    public final long g;
    public final float h;
    public final float i;
    public boolean j;

    public cx1(yr1 yr1Var, bw1 bw1Var) {
        ww1 ww1Var = new ww1();
        this.b = yr1Var;
        this.c = ww1Var;
        w30 w30Var = new w30();
        w30Var.a = bw1Var;
        w30Var.e = ww1Var;
        w30Var.b = new HashMap();
        w30Var.c = new HashMap();
        this.a = w30Var;
        if (yr1Var != ((yr1) w30Var.d)) {
            w30Var.d = yr1Var;
            ((HashMap) w30Var.b).clear();
            ((HashMap) w30Var.c).clear();
        }
        this.e = -9223372036854775807L;
        this.f = -9223372036854775807L;
        this.g = -9223372036854775807L;
        this.h = -3.4028235E38f;
        this.i = -3.4028235E38f;
        this.j = true;
    }

    public static sf5 f(Class cls, yr1 yr1Var) {
        try {
            return (sf5) cls.getConstructor(yr1.class).newInstance(yr1Var);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // defpackage.sf5
    public final void a() {
        this.j = true;
        w30 w30Var = this.a;
        w30Var.getClass();
        synchronized (((bw1) w30Var.a)) {
        }
        Iterator it = ((HashMap) w30Var.c).values().iterator();
        while (it.hasNext()) {
            ((sf5) it.next()).a();
        }
    }

    @Override // defpackage.sf5
    public final void b() {
        w30 w30Var = this.a;
        w30Var.getClass();
        synchronized (((bw1) w30Var.a)) {
        }
    }

    @Override // defpackage.sf5
    public final ga0 c(fc5 fc5Var) {
        fc5 fc5VarA = fc5Var;
        fc5VarA.b.getClass();
        String scheme = fc5VarA.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean zEquals = Objects.equals(fc5VarA.b.b, "application/x-image-uri");
        bc5 bc5Var = fc5VarA.b;
        if (zEquals) {
            long j = bc5Var.h;
            String str = ao9.a;
            throw null;
        }
        int iC = ao9.C(bc5Var.a, bc5Var.b);
        if (fc5VarA.b.h != -9223372036854775807L) {
            bw1 bw1Var = (bw1) this.a.a;
            synchronized (bw1Var) {
                bw1Var.Z = true;
            }
            bw1 bw1Var2 = (bw1) this.a.a;
            synchronized (bw1Var2) {
                bw1Var2.h0 = true;
            }
        }
        try {
            sf5 sf5VarF = this.a.f(iC);
            zb5 zb5VarA = fc5VarA.c.a();
            ac5 ac5Var = fc5VarA.c;
            if (ac5Var.a == -9223372036854775807L) {
                zb5VarA.a = this.e;
            }
            if (ac5Var.d == -3.4028235E38f) {
                zb5VarA.d = this.h;
            }
            if (ac5Var.e == -3.4028235E38f) {
                zb5VarA.e = this.i;
            }
            if (ac5Var.b == -9223372036854775807L) {
                zb5VarA.b = this.f;
            }
            if (ac5Var.c == -9223372036854775807L) {
                zb5VarA.c = this.g;
            }
            ac5 ac5Var2 = new ac5(zb5VarA);
            if (!ac5Var2.equals(fc5VarA.c)) {
                tb5 tb5VarA = fc5VarA.a();
                tb5VarA.l = ac5Var2.a();
                fc5VarA = tb5VarA.a();
            }
            ga0 ga0VarC = sf5VarF.c(fc5VarA);
            fm3 fm3Var = fc5VarA.b.g;
            if (!fm3Var.isEmpty()) {
                ga0[] ga0VarArr = new ga0[fm3Var.size() + 1];
                ga0VarArr[0] = ga0VarC;
                for (int i = 0; i < fm3Var.size(); i++) {
                    if (this.j) {
                        ix2 ix2Var = new ix2();
                        ix2Var.n = tj5.k(((ec5) fm3Var.get(i)).b);
                        ix2Var.d = ((ec5) fm3Var.get(i)).c;
                        ix2Var.e = ((ec5) fm3Var.get(i)).d;
                        ix2Var.f = ((ec5) fm3Var.get(i)).e;
                        ix2Var.b = ((ec5) fm3Var.get(i)).f;
                        ix2Var.a = ((ec5) fm3Var.get(i)).g;
                        jx2 jx2Var = new jx2(ix2Var);
                        nz6 nz6Var = new nz6(this.b, new tc((Object) this, (Object) jx2Var, (byte) 8));
                        if (this.c.k(jx2Var)) {
                            ix2 ix2VarA = jx2Var.a();
                            ix2VarA.n = tj5.k("application/x-media3-cues");
                            ix2VarA.j = jx2Var.o;
                            ix2VarA.L = this.c.J(jx2Var);
                            jx2Var = new jx2(ix2VarA);
                        }
                        nz6Var.e = jx2Var;
                        ww1 ww1Var = this.d;
                        if (ww1Var != null) {
                            nz6Var.d = ww1Var;
                        }
                        int i2 = i + 1;
                        String string = ((ec5) fm3Var.get(i)).a.toString();
                        ub5 ub5Var = new ub5();
                        xb5 xb5Var = new xb5();
                        List list = Collections.EMPTY_LIST;
                        xt2 xt2Var = fm3.Y;
                        jd7 jd7Var = jd7.i0;
                        zb5 zb5Var = new zb5();
                        cc5 cc5Var = cc5.d;
                        Uri uri = string == null ? null : Uri.parse(string);
                        w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
                        ga0VarArr[i2] = nz6Var.c(new fc5("", new wb5(ub5Var), uri != null ? new bc5(uri, null, ((UUID) xb5Var.d) != null ? new yb5(xb5Var) : null, null, list, null, jd7Var, -9223372036854775807L) : null, new ac5(zb5Var), wc5.L, cc5Var));
                    } else {
                        yr1 yr1Var = this.b;
                        yr1Var.getClass();
                        ww1 ww1Var2 = new ww1();
                        ww1 ww1Var3 = this.d;
                        if (ww1Var3 != null) {
                            ww1Var2 = ww1Var3;
                        }
                        ga0VarArr[i + 1] = new s58((ec5) fm3Var.get(i), yr1Var, ww1Var2);
                    }
                }
                ga0VarC = new bi5(ga0VarArr);
            }
            wb5 wb5Var = fc5VarA.e;
            if (wb5Var.b != 0 || wb5Var.d != Long.MIN_VALUE || wb5Var.f) {
                i31 i31Var = new i31(ga0VarC);
                long j2 = wb5Var.b;
                w02.A(j2 >= 0);
                w02.L(!i31Var.h);
                i31Var.b = j2;
                long j3 = wb5Var.d;
                w02.L(!i31Var.h);
                i31Var.c = j3;
                boolean z = !wb5Var.g;
                w02.L(!i31Var.h);
                i31Var.d = z;
                boolean z2 = wb5Var.e;
                w02.L(!i31Var.h);
                i31Var.e = z2;
                boolean z3 = wb5Var.f;
                w02.L(!i31Var.h);
                i31Var.f = z3;
                boolean z4 = wb5Var.h;
                w02.L(!i31Var.h);
                i31Var.g = z4;
                w02.L(!i31Var.h);
                i31Var.h = true;
                ga0VarC = new l31(i31Var);
            }
            fc5VarA.b.getClass();
            if (fc5VarA.b.d == null) {
                return ga0VarC;
            }
            r55.p0("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return ga0VarC;
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // defpackage.sf5
    public final void d(ww1 ww1Var) {
        this.c = ww1Var;
        w30 w30Var = this.a;
        w30Var.e = ww1Var;
        bw1 bw1Var = (bw1) w30Var.a;
        synchronized (bw1Var) {
            bw1Var.Y = ww1Var;
        }
        Iterator it = ((HashMap) w30Var.c).values().iterator();
        while (it.hasNext()) {
            ((sf5) it.next()).d(ww1Var);
        }
    }

    @Override // defpackage.sf5
    public final /* bridge */ /* synthetic */ sf5 e(ww1 ww1Var) {
        g(ww1Var);
        return this;
    }

    public final cx1 g(ww1 ww1Var) {
        w02.F("MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.", ww1Var);
        this.d = ww1Var;
        w30 w30Var = this.a;
        w30Var.f = ww1Var;
        Iterator it = ((HashMap) w30Var.c).values().iterator();
        while (it.hasNext()) {
            ((sf5) it.next()).e(ww1Var);
        }
        return this;
    }

    public cx1(yr1 yr1Var) {
        this(yr1Var, new bw1());
    }

    public cx1(Context context, bw1 bw1Var) {
        this(new bv1(context), bw1Var);
    }
}
