package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p2a extends vt8 implements h13 {
    public boolean i0;
    public final /* synthetic */ v2a j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ zc8 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2a(v2a v2aVar, String str, boolean z, zc8 zc8Var, ek1 ek1Var) {
        super(1, ek1Var);
        this.j0 = v2aVar;
        this.k0 = str;
        this.l0 = z;
        this.m0 = zc8Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        boolean z = this.l0;
        zc8 zc8Var = this.m0;
        return new p2a(this.j0, this.k0, z, zc8Var, (ek1) obj).q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws v4a {
        boolean z = this.i0;
        if (z) {
            if (z) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        Map map = v2a.c;
        aj0 aj0Var = this.j0.a.f;
        zc8 zc8Var = this.m0;
        String str = zc8Var != null ? zc8Var.h : null;
        this.i0 = true;
        Object objR1 = aj0Var.r1(this, this.k0, str, this.l0);
        jm1 jm1Var = jm1.X;
        return objR1 == jm1Var ? jm1Var : objR1;
    }
}
