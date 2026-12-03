package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qd5 {
    public boolean a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;

    public qd5() {
        this.b = new Object();
        this.c = new pd5(this);
        this.d = new WeakReference(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object F(v13 v13Var, fk1 fk1Var) {
        hw5 hw5Var;
        if (fk1Var instanceof hw5) {
            hw5Var = (hw5) fk1Var;
            int i = hw5Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hw5Var.j0 = i - Integer.MIN_VALUE;
            } else {
                hw5Var = new hw5(this, fk1Var);
            }
        }
        Object obj = hw5Var.h0;
        int i2 = hw5Var.j0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            this.a = true;
            vs4 vs4Var = new vs4(this, v13Var, ek1Var, (byte) 10);
            hw5Var.j0 = 1;
            sr8 sr8Var = new sr8(hw5Var, hw5Var.z());
            Object objH = ur8.h(sr8Var, true, sr8Var, vs4Var);
            jm1 jm1Var = jm1.X;
            if (objH == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        this.a = false;
        return dj9.a;
    }

    public void a(sd5 sd5Var, Handler handler) {
        if (this.a) {
            this.a = false;
            handler.removeMessages(1);
            zg6 zg6Var = sd5Var.g;
            long j = zg6Var == null ? 0L : zg6Var.i0;
            boolean z = zg6Var != null && zg6Var.X == 3;
            boolean z2 = (516 & j) != 0;
            boolean z3 = (j & 514) != 0;
            if (z && z3) {
                i();
            } else {
                if (z || !z2) {
                    return;
                }
                j();
            }
        }
    }

    public boolean b(jn6 jn6Var) {
        return jn6Var.f == 6;
    }

    public boolean h(Intent intent) {
        sd5 sd5Var;
        fy fyVar;
        KeyEvent keyEvent;
        if (Build.VERSION.SDK_INT < 27) {
            synchronized (this.b) {
                sd5Var = (sd5) ((WeakReference) this.d).get();
                fyVar = (fy) this.e;
            }
            if (sd5Var != null && fyVar != null && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() == 0) {
                te5 te5VarB = sd5Var.b();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 85) {
                    a(sd5Var, fyVar);
                    return false;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    a(sd5Var, fyVar);
                    return true;
                }
                if (!this.a) {
                    this.a = true;
                    fyVar.sendMessageDelayed(fyVar.obtainMessage(1, te5VarB), ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                fyVar.removeMessages(1);
                this.a = false;
                zg6 zg6Var = sd5Var.g;
                if (((zg6Var == null ? 0L : zg6Var.i0) & 32) != 0) {
                    B();
                }
                return true;
            }
        }
        return false;
    }

    public void n(jn6 jn6Var, kn6 kn6Var, long j) {
        List list = jn6Var.a;
        List list2 = jn6Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((rn6) list.get(i)).c()) {
                return;
            }
        }
        if (b(jn6Var)) {
            if (kn6Var == kn6.X && this.a) {
                u(jn6Var);
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((rn6) list2.get(i2)).a();
                }
            }
            if (kn6Var == kn6.Y && !this.a && u(jn6Var)) {
                int size3 = list2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((rn6) list2.get(i3)).a();
                }
            }
        }
    }

    public abstract boolean u(jn6 jn6Var);

    public qd5(er7 er7Var, v13 v13Var, r02 r02Var) {
        this.b = er7Var;
        this.c = v13Var;
        this.d = r02Var;
        this.e = new yq3((byte) 18);
    }

    public void B() {
    }

    public void C() {
    }

    public void E() {
    }

    public void g() {
    }

    public void i() {
    }

    public void j() {
    }

    public void o() {
    }

    public void t() {
    }

    public void A(int i) {
    }

    public void D(long j) {
    }

    public void c(pb5 pb5Var) {
    }

    public void s(pb5 pb5Var) {
    }

    public void v(long j) {
    }

    public void w(float f) {
    }

    public void x(m67 m67Var) {
    }

    public void y(m67 m67Var) {
    }

    public void z(int i) {
    }

    public void d(pb5 pb5Var, int i) {
    }

    public void f(String str, Bundle bundle) {
    }

    public void k(String str, Bundle bundle) {
    }

    public void l(String str, Bundle bundle) {
    }

    public void m(Uri uri, Bundle bundle) {
    }

    public void p(String str, Bundle bundle) {
    }

    public void q(String str, Bundle bundle) {
    }

    public void r(Uri uri, Bundle bundle) {
    }

    public void e(String str, Bundle bundle, ResultReceiver resultReceiver) {
    }
}
