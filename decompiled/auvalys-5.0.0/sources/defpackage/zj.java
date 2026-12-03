package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zj implements im1 {
    public final View X;
    public final q69 Y;
    public final im1 Z;
    public final AtomicReference h0 = new AtomicReference(null);

    public zj(View view, q69 q69Var, im1 im1Var) {
        this.X = view;
        this.Y = q69Var;
        this.Z = im1Var;
    }

    @Override // defpackage.im1
    public final zl1 H() {
        return this.Z.H();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(tc4 tc4Var, fk1 fk1Var) {
        yj yjVar;
        if (fk1Var instanceof yj) {
            yjVar = (yj) fk1Var;
            int i = yjVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                yjVar.j0 = i - Integer.MIN_VALUE;
            } else {
                yjVar = new yj(this, fk1Var);
            }
        }
        Object obj = yjVar.h0;
        int i2 = yjVar.j0;
        if (i2 == 0) {
            x32.R(obj);
            y yVar = new y(tc4Var, this, (byte) 15);
            ek1 ek1Var = null;
            k0 k0Var = new k0((Object) this, ek1Var, (byte) 3);
            yjVar.j0 = 1;
            if (r55.G(new re((Object) yVar, (Object) this.h0, (Object) k0Var, ek1Var, (byte) 19), yjVar) == jm1.X) {
                return;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            x32.R(obj);
        }
        ju1.j();
    }
}
