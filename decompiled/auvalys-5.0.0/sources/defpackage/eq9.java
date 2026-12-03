package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eq9 implements Runnable {
    public final /* synthetic */ gq9 X;
    public final /* synthetic */ Uri Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long h0;
    public final /* synthetic */ Context i0;
    public final /* synthetic */ HandlerThread j0;
    public final /* synthetic */ fq9 k0;
    public final /* synthetic */ ad7 l0;
    public final /* synthetic */ dq9 m0;
    public final /* synthetic */ AtomicBoolean n0;
    public final /* synthetic */ Handler o0;
    public final /* synthetic */ dt0 p0;

    public eq9(gq9 gq9Var, Uri uri, long j, long j2, Context context, HandlerThread handlerThread, fq9 fq9Var, ad7 ad7Var, dq9 dq9Var, AtomicBoolean atomicBoolean, Handler handler, dt0 dt0Var) {
        this.X = gq9Var;
        this.Y = uri;
        this.Z = j;
        this.h0 = j2;
        this.i0 = context;
        this.j0 = handlerThread;
        this.k0 = fq9Var;
        this.l0 = ad7Var;
        this.m0 = dq9Var;
        this.n0 = atomicBoolean;
        this.o0 = handler;
        this.p0 = dt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        zb5 zb5Var;
        ub5 ub5Var;
        boolean z;
        bc5 bc5Var;
        ad7 ad7Var = this.l0;
        HandlerThread handlerThread = this.j0;
        Context context2 = this.i0;
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new hy2(30.0f));
            arrayList.add(new th0(this.X));
            arrayList.add(av6.f(64, 64, 0));
            xb5 xb5Var = new xb5();
            List list = Collections.EMPTY_LIST;
            xt2 xt2Var = fm3.Y;
            jd7 jd7Var = jd7.i0;
            zb5 zb5Var2 = new zb5();
            cc5 cc5Var = cc5.d;
            Uri uri = this.Y;
            ub5 ub5Var2 = new ub5();
            long j = this.Z;
            if (j < 0) {
                j = 0;
            }
            ub5Var2.c(j);
            ub5Var2.a(this.h0);
            ub5 ub5VarA = new vb5(ub5Var2).a();
            w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
            if (uri != null) {
                yb5 yb5Var = ((UUID) xb5Var.d) != null ? new yb5(xb5Var) : null;
                zb5Var = zb5Var2;
                context = context2;
                ub5Var = ub5VarA;
                z = true;
                bc5Var = new bc5(uri, null, yb5Var, null, list, null, jd7Var, -9223372036854775807L);
            } else {
                context = context2;
                zb5Var = zb5Var2;
                ub5Var = ub5VarA;
                z = true;
                bc5Var = null;
            }
            uc2 uc2Var = new uc2(new fc5("", new wb5(ub5Var), bc5Var, new ac5(zb5Var), wc5.L, cc5Var));
            uc2Var.b = z;
            uc2Var.f = new gd2(ge2.X, arrayList);
            yf1 yf1Var = new yf1(r55.Y(wc2.c(r55.Y(new vc2(uc2Var)))));
            yf1Var.f = (byte) 2;
            yf1 yf1VarA = yf1Var.a();
            xd9 xd9Var = new xd9(context.getApplicationContext());
            Looper looper = handlerThread.getLooper();
            xd9Var.q = looper;
            mu2 mu2Var = xd9Var.k;
            zw8 zw8Var = (zw8) mu2Var.c;
            cl4 cl4Var = (cl4) mu2Var.f;
            if (zw8Var == null && cl4Var != null) {
                z = false;
            }
            w02.L(z);
            mu2 mu2Var2 = new mu2((CopyOnWriteArraySet) mu2Var.g, looper, looper.getThread(), zw8Var, cl4Var, mu2Var.b);
            xd9Var.k = mu2Var2;
            mu2Var2.a(this.k0);
            zd9 zd9VarX = v62.x(context.getApplicationContext(), xd9Var.a());
            ad7Var.X = zd9VarX;
            zd9VarX.e(yf1VarA, new File(this.m0.e, "read.tmp").getAbsolutePath());
        } catch (Throwable th) {
            Log.w("AuvalysCutout", "video cut-out: reading could not start", th);
            iq9.b(this.n0, this.o0, this.p0, ad7Var, handlerThread, th);
        }
    }
}
