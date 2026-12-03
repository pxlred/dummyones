package defpackage;

import android.content.Context;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uz0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public boolean j0;
    public final /* synthetic */ long k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz0(Context context, bq bqVar, rb8 rb8Var, long j, gs0 gs0Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = context;
        this.m0 = bqVar;
        this.n0 = rb8Var;
        this.k0 = j;
        this.o0 = gs0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((uz0) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        Object obj4 = this.m0;
        switch (b) {
            case 0:
                return new uz0((Context) this.l0, (bq) obj4, (rb8) obj3, this.k0, (gs0) obj2, ek1Var);
            case 1:
                uz0 uz0Var = new uz0((dj1) obj4, (yj9) obj3, (hf0) obj2, this.k0, ek1Var);
                uz0Var.l0 = obj;
                return uz0Var;
            default:
                return new uz0((v2a) this.l0, (String) obj4, this.k0, (f13) obj3, (h13) obj2, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws v4a, NoSuchAlgorithmException {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        Object obj4 = this.m0;
        jm1 jm1Var = jm1.X;
        CancellationException cancellationException = null;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                vz0 vz0Var = vz0.a;
                Context applicationContext = ((Context) this.l0).getApplicationContext();
                applicationContext.getClass();
                this.j0 = true;
                return vz0Var.c(applicationContext, (bq) obj4, (rb8) obj3, this.k0, (gs0) obj2, true, this) == jm1Var ? jm1Var : dj9Var;
            case 1:
                dj1 dj1Var = (dj1) obj4;
                ye0 ye0Var = dj1Var.x0;
                boolean z2 = this.j0;
                try {
                    try {
                        if (!z2) {
                            x32.R(obj);
                            t14 t14VarZ = y12.Z(((im1) this.l0).H());
                            dj1Var.A0 = true;
                            er7 er7Var = dj1Var.t0;
                            fr5 fr5Var = fr5.X;
                            g81 g81Var = new g81((yj9) obj3, dj1Var, (hf0) obj2, this.k0, t14VarZ, null);
                            this.j0 = true;
                            if (er7Var.g(fr5Var, g81Var, this) == jm1Var) {
                                return jm1Var;
                            }
                        } else {
                            if (!z2) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x32.R(obj);
                        }
                        ye0Var.b();
                        return dj9Var;
                    } catch (CancellationException e) {
                        cancellationException = e;
                        throw cancellationException;
                    }
                } finally {
                    dj1Var.A0 = false;
                    ye0Var.a(cancellationException);
                    dj1Var.y0 = false;
                }
            default:
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                v2a v2aVar = (v2a) this.l0;
                Map map = v2a.c;
                aj0 aj0Var = v2aVar.a.f;
                this.j0 = true;
                Object objE = ((wq3) aj0Var.X).e((String) obj4, this.k0, (f13) obj3, (h13) obj2, this);
                return objE == jm1Var ? jm1Var : objE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz0(v2a v2aVar, String str, long j, f13 f13Var, h13 h13Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = v2aVar;
        this.m0 = str;
        this.k0 = j;
        this.n0 = f13Var;
        this.o0 = h13Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz0(dj1 dj1Var, yj9 yj9Var, hf0 hf0Var, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = dj1Var;
        this.n0 = yj9Var;
        this.o0 = hf0Var;
        this.k0 = j;
    }
}
