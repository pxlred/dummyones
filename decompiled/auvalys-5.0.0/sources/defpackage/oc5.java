package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oc5 extends Service {
    public r81 X;
    public final cj4 Y = new cj4(this);
    public final q85 Z = new q85(this, "android.media.session.MediaController", -1, -1, null);
    public final ArrayList h0 = new ArrayList();
    public final ot i0 = new ot();
    public q85 j0;
    public final fy k0;
    public wd5 l0;
    public final n85 m0;
    public final tc5 n0;
    public final aj0 o0;
    public final tc5 p0;

    public oc5(tc5 tc5Var) {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        fy fyVar = new fy(looperMyLooper);
        fyVar.b = this;
        this.k0 = fyVar;
        this.m0 = n85.D(tc5Var.f);
        this.n0 = tc5Var;
        this.o0 = new aj0(tc5Var);
        this.p0 = tc5Var;
    }

    public final md5 a() {
        r81 r81Var = this.X;
        r81Var.getClass();
        return this.o0.v0(r81Var.u());
    }

    public final void b(wd5 wd5Var) {
        attachBaseContext(this.n0.f);
        onCreate();
        if (wd5Var == null) {
            qi0.n("Session token may not be null");
            return;
        }
        if (this.l0 != null) {
            qi0.p("The session token has already been set");
            return;
        }
        this.l0 = wd5Var;
        r81 r81Var = this.X;
        r81Var.getClass();
        ((oc5) r81Var.h0).k0.b(new n23(r81Var, wd5Var, false, (byte) 2));
    }

    public final void c(String str, v85 v85Var, Bundle bundle) {
        md5 md5VarA = a();
        if (md5VarA == null) {
            v85Var.f(null);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            v85Var.a();
            ao9.P(this.p0.l, new dh1((Object) this, (Object) md5VarA, (Object) v85Var, (Object) bundle, (Object) str, (byte) 4));
        } else {
            r55.p0("MLSLegacyStub", "onLoadChildren(): Ignoring empty parentId from " + md5VarA);
            v85Var.f(null);
        }
    }

    public final void d(String str, v85 v85Var) {
        md5 md5VarA = a();
        if (md5VarA == null) {
            v85Var.f(null);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            v85Var.a();
            ao9.P(this.p0.l, new g0(this, md5VarA, v85Var, str));
        } else {
            r55.p0("MLSLegacyStub", "Ignoring empty itemId from " + md5VarA);
            v85Var.f(null);
        }
    }

    public final void e(String str) {
        md5 md5VarA = a();
        if (md5VarA == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            ao9.P(this.p0.l, new g0((Object) this, (Object) md5VarA, (Object) str, (byte) 16));
            return;
        }
        r55.p0("MLSLegacyStub", "onUnsubscribe(): Ignoring empty id from " + md5VarA);
    }

    public final void f(String str, q85 q85Var, Bundle bundle, Bundle bundle2) {
        o85 o85Var = new o85(this, str, q85Var, str, bundle, bundle2);
        this.j0 = q85Var;
        if (bundle == null) {
            c(str, o85Var, null);
        } else {
            c(str, o85Var, bundle);
        }
        this.j0 = null;
        if (o85Var.b()) {
            return;
        }
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + q85Var.a + " id=" + str);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        r81 r81Var = this.X;
        r81Var.getClass();
        t85 t85Var = (t85) r81Var.X;
        t85Var.getClass();
        return t85Var.onBind(intent);
    }

    @Override // android.app.Service
    public final void onCreate() {
        r81 r81Var;
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 28) {
            r81Var = new u85(this);
            this.X = r81Var;
        } else {
            r81Var = new r81(this);
            this.X = r81Var;
        }
        t85 t85Var = new t85(r81Var, (oc5) r81Var.i0);
        r81Var.X = t85Var;
        t85Var.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.k0.b = null;
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
