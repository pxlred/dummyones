package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class or2 implements ol9 {
    public final oj8 X;
    public ul9 Y;
    public volatile int Z;
    public ed1 h0;

    public or2(sp0 sp0Var, oj8 oj8Var, rm9 rm9Var, jc9 jc9Var, tm9 tm9Var) {
        sp0Var.getClass();
        oj8Var.getClass();
        rm9Var.getClass();
        jc9Var.getClass();
        this.X = oj8Var;
        this.Z = 2;
        l6a.b(dj9.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        nr2 nr2Var;
        int i;
        if (fk1Var instanceof nr2) {
            nr2Var = (nr2) fk1Var;
            int i2 = nr2Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nr2Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                nr2Var = new nr2(this, fk1Var);
            }
        }
        Object obj = nr2Var.i0;
        jm1 jm1Var = jm1.X;
        int i3 = nr2Var.k0;
        if (i3 == 0) {
            x32.R(obj);
            if (o32.P(3, "CXCP")) {
                Log.d("CXCP", "FlashControl: Waiting for any ongoing update to be completed");
            }
            int i4 = this.Z;
            ed1 ed1VarB = this.h0;
            if (ed1VarB == null) {
                ed1VarB = l6a.b(dj9.a);
            }
            nr2Var.h0 = i4;
            nr2Var.k0 = 1;
            if (ed1VarB.x0(nr2Var) == jm1Var) {
                return jm1Var;
            }
            i = i4;
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = nr2Var.h0;
            x32.R(obj);
        }
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "awaitFlashModeUpdate: initialFlashMode = " + i);
        }
        return new Integer(i);
    }

    @Override // defpackage.ol9
    public final void b(ul9 ul9Var) {
        this.Y = ul9Var;
        c(this.Z, false);
    }

    public final ed1 c(int i, boolean z) {
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "setFlashAsync: flashMode = " + i + ", requestControl = " + this.Y);
        }
        ed1 ed1Var = new ed1();
        if (this.Y == null) {
            wl1.u(ed1Var, "Camera is not active.");
            return ed1Var;
        }
        this.Z = i;
        ed1 ed1Var2 = this.h0;
        if (z) {
            if (ed1Var2 != null) {
                wl1.u(ed1Var2, "There is a new flash mode being set or camera was closed");
            }
            this.h0 = null;
        } else if (ed1Var2 != null) {
            sg0.h0(ed1Var, ed1Var2);
        }
        this.h0 = ed1Var;
        oj8 oj8Var = this.X;
        synchronized (oj8Var.h0) {
            oj8Var.l0 = i;
        }
        oj8Var.f().n0(new nl0(ed1Var, (byte) 1));
        return ed1Var;
    }

    @Override // defpackage.ol9
    public final void reset() {
        this.Z = 2;
        ed1 ed1Var = this.h0;
        if (ed1Var != null) {
            wl1.u(ed1Var, "There is a new flash mode being set or camera was closed");
        }
        this.h0 = null;
        c(2, true);
    }
}
