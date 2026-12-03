package defpackage;

import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jh2 extends vt8 implements v13 {
    public boolean i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ short k0;
    public final /* synthetic */ File l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public jh2(long j, File file, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = (int) j;
        this.l0 = file;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((jh2) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        jh2 jh2Var = new jh2(this.k0, this.l0, ek1Var);
        jh2Var.j0 = obj;
        return jh2Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) this.j0;
        jm1 jm1Var = jm1.X;
        boolean z = this.i0;
        if (!z) {
            x32.R(obj);
            long j = this.k0;
            if (j > 0) {
                this.j0 = im1Var;
                this.i0 = true;
                if (s38.z0(j, this) == jm1Var) {
                    return jm1Var;
                }
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        if (kh2.g) {
            try {
                t.A(this.l0, kh2.a.c(yg2.Companion.serializer(), kh2.c.getValue()));
            } catch (Throwable unused) {
            }
        }
        return dj9Var;
    }
}
