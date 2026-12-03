package defpackage;

import android.util.Log;
import java.util.LinkedList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nm8 implements ol9 {
    public final or2 X;
    public final rm9 Y;
    public final or5 Z;
    public ul9 h0;
    public final LinkedList i0;

    public nm8(or2 or2Var, rm9 rm9Var) {
        or2Var.getClass();
        rm9Var.getClass();
        this.X = or2Var;
        this.Y = rm9Var;
        this.Z = new or5();
        this.i0 = new LinkedList();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(lm8 lm8Var, ul9 ul9Var, fk1 fk1Var) {
        mm8 mm8Var;
        if (fk1Var instanceof mm8) {
            mm8Var = (mm8) fk1Var;
            int i = mm8Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                mm8Var.j0 = i - Integer.MIN_VALUE;
            } else {
                mm8Var = new mm8(this, fk1Var);
            }
        }
        Object objA = mm8Var.h0;
        int i2 = mm8Var.j0;
        if (i2 == 0) {
            x32.R(objA);
            if (o32.P(3, "CXCP")) {
                Log.d("CXCP", "StillCaptureRequestControl: submitting " + lm8Var + " at " + ul9Var);
            }
            mm8Var.j0 = 1;
            objA = this.X.a(mm8Var);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA);
        }
        ((Number) objA).intValue();
        if (!o32.P(3, "CXCP")) {
            throw null;
        }
        Log.d("CXCP", "StillCaptureRequestControl: Issuing single capture");
        throw null;
    }

    @Override // defpackage.ol9
    public final void b(ul9 ul9Var) {
        this.h0 = ul9Var;
        rr5.Y(this.Y.e, null, null, new bn(this, null), 3);
    }

    @Override // defpackage.ol9
    public final void reset() {
        rr5.Y(this.Y.e, null, null, new ys5((Object) this, (ek1) null, (byte) 29), 3);
    }
}
