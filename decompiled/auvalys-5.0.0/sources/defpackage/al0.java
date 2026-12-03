package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class al0 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ al0(Object obj, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = obj;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new al0((zk0) obj2, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new al0((f10) obj2, ek1Var, (byte) 1).q(dj9Var);
            case 2:
                return new al0((wb4) obj2, ek1Var, (byte) 2).q(dj9Var);
            case 3:
                return new al0((um) obj2, ek1Var, (byte) 3).q(dj9Var);
            case 4:
                return new al0((h13) obj2, ek1Var, (byte) 4).q(dj9Var);
            case 5:
                return new al0((kv2) obj2, ek1Var, (byte) 5).q(dj9Var);
            case 6:
                return new al0((pv7) obj2, ek1Var, (byte) 6).q(dj9Var);
            default:
                return new al0((am9) obj2, ek1Var, (byte) 7).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object objJ;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.k0;
        jm1 jm1Var = jm1.X;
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
                this.j0 = true;
                Object objG = ((zk0) obj2).l.g(this);
                if (objG != jm1Var) {
                    objG = dj9Var;
                }
                return objG == jm1Var ? jm1Var : dj9Var;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objB = ((f10) obj2).b(this);
                    return objB == jm1Var ? jm1Var : objB;
                }
                if (z2) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    this.j0 = true;
                    ya4 ya4Var = wb4.y;
                    return ((wb4) obj2).f(0, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z3) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.j0;
                if (z4) {
                    if (z4) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Float f = new Float(515.0f);
                zg9 zg9VarH0 = rw.h0(515, 0, ec2.c, 2);
                this.j0 = true;
                Object objB2 = um.b((um) obj2, f, zg9VarH0, null, null, this, 12);
                return objB2 == jm1Var ? jm1Var : objB2;
            case 4:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objB3 = ((h13) obj2).b(this);
                    return objB3 == jm1Var ? jm1Var : objB3;
                }
                if (z5) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(150L, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                try {
                    kv2.a((kv2) obj2);
                    return dj9Var;
                } catch (Throwable unused) {
                    return dj9Var;
                }
            case 6:
                pv7 pv7Var = (pv7) obj2;
                boolean z7 = this.j0;
                if (z7) {
                    if (z7) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                g76 g76VarE = pv7Var.e();
                if (g76VarE == null) {
                    return dj9Var;
                }
                cp cpVar = (cp) g76VarE.X;
                long j = ((q79) g76VarE.Y).a;
                qe6 qe6Var = pv7Var.y0;
                if (qe6Var == null) {
                    return dj9Var;
                }
                this.j0 = true;
                Object objD = ((ue6) qe6Var).d(cpVar, j, this);
                if (objD != jm1Var) {
                    objD = dj9Var;
                }
                return objD == jm1Var ? jm1Var : dj9Var;
            default:
                boolean z8 = this.j0;
                try {
                    if (!z8) {
                        x32.R(obj);
                        if (o32.P(3, "CXCP")) {
                            Log.d("CXCP", "UseCaseCameraRequestControlImpl#setTorchOnAsync");
                        }
                        qo0 qo0VarA = ((am9) obj2).c.a();
                        this.j0 = true;
                        objJ = qo0VarA.j(this);
                        if (objJ == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z8) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objJ = obj;
                    }
                    AutoCloseable autoCloseable = (AutoCloseable) objJ;
                    try {
                        ed1 ed1VarJ = ((to0) autoCloseable).j();
                        r55.D(autoCloseable, null);
                        return ed1VarJ;
                    } finally {
                    }
                } catch (CancellationException e) {
                    if (o32.P(3, "CXCP")) {
                        Log.d("CXCP", "Cannot acquire the CameraGraph.Session", e);
                    }
                    return am9.l;
                }
        }
    }
}
