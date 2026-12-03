package defpackage;

import android.util.Log;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ls0 extends vt8 implements x13 {
    public final /* synthetic */ byte i0 = 0;
    public /* synthetic */ Serializable j0;
    public /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls0(hb2 hb2Var, ek1 ek1Var) {
        super(3, ek1Var);
        this.k0 = hb2Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ls0 ls0Var = new ls0(3, (ek1) obj3);
                ls0Var.j0 = (sm3) obj;
                ls0Var.k0 = (d40) obj2;
                return ls0Var.q(dj9Var);
            default:
                ls0 ls0Var2 = new ls0((hb2) this.k0, (ek1) obj3);
                ls0Var2.j0 = (Throwable) obj2;
                ls0Var2.q(dj9Var);
                return dj9Var;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                sm3 sm3Var = (sm3) this.j0;
                d40 d40Var = (d40) this.k0;
                x32.R(obj);
                return new g76(sm3Var, d40Var);
            default:
                Throwable th = (Throwable) this.j0;
                x32.R(obj);
                Log.e("PipePresenceSrc", "Error in camera ID flow collection.", th);
                hb2 hb2Var = (hb2) this.k0;
                if (((AtomicBoolean) hb2Var.h).get()) {
                    hb2Var.g(null, th);
                } else {
                    tt3.q0(Log.d("PipePresenceSrc", "Ignoring error because monitoring is stopped."));
                }
                return dj9.a;
        }
    }

    public /* synthetic */ ls0(int i, ek1 ek1Var) {
        super(i, ek1Var);
    }
}
