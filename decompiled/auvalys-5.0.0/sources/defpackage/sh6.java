package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sh6 extends vt8 implements v13 {
    public long i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ short l0;
    public final /* synthetic */ th6 m0;
    public final /* synthetic */ h13 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public sh6(long j, th6 th6Var, h13 h13Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = (int) j;
        this.m0 = th6Var;
        this.n0 = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((sh6) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        sh6 sh6Var = new sh6(this.l0, this.m0, this.n0, ek1Var);
        sh6Var.k0 = obj;
        return sh6Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        long jCurrentTimeMillis;
        Object objZ0;
        jm1 jm1Var;
        long j = this.l0;
        im1 im1Var = (im1) this.k0;
        boolean z = this.j0;
        if (!z) {
            x32.R(obj);
            jCurrentTimeMillis = System.currentTimeMillis() + j;
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jCurrentTimeMillis = this.i0;
            x32.R(obj);
        }
        do {
            th6 th6Var = this.m0;
            if (th6Var.b() != null || System.currentTimeMillis() >= jCurrentTimeMillis) {
                y95 y95VarB = th6Var.b();
                if (y95VarB == null) {
                    sj8 sj8Var = yf6.a;
                    String string = th6Var.a.getString(j <= 4000 ? R.string.playback_msg_still_starting : R.string.playback_msg_not_ready);
                    string.getClass();
                    yf6.e.i(string);
                } else {
                    try {
                        this.n0.b(y95VarB);
                    } catch (Throwable unused) {
                    }
                }
                return dj9.a;
            }
            this.k0 = im1Var;
            this.i0 = jCurrentTimeMillis;
            this.j0 = true;
            objZ0 = s38.z0(100L, this);
            jm1Var = jm1.X;
        } while (objZ0 != jm1Var);
        return jm1Var;
    }
}
