package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rm extends vt8 implements h13 {
    public ro i0;
    public vc7 j0;
    public boolean k0;
    public final /* synthetic */ um l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ sy8 n0;
    public final /* synthetic */ long o0;
    public final /* synthetic */ h13 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rm(um umVar, Object obj, sy8 sy8Var, long j, h13 h13Var, ek1 ek1Var) {
        super(1, ek1Var);
        this.l0 = umVar;
        this.m0 = obj;
        this.n0 = sy8Var;
        this.o0 = j;
        this.p0 = h13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        long j = this.o0;
        h13 h13Var = this.p0;
        return new rm(this.l0, this.m0, this.n0, j, h13Var, (ek1) obj).q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        um umVar;
        ro roVarG0;
        vc7 vc7Var;
        long j;
        kb kbVar;
        ro roVar;
        vc7 vc7Var2;
        CancellationException cancellationException;
        sy8 sy8Var = this.n0;
        um umVar2 = this.l0;
        ro roVar2 = umVar2.d;
        boolean z = this.k0;
        if (!z) {
            x32.R(obj);
            try {
                roVar2.Z = (wo) umVar2.a.a.b(this.m0);
                umVar2.f.setValue(sy8Var.c);
                umVar2.e.setValue(Boolean.TRUE);
                roVarG0 = oz.g0(roVar2, null, 23);
                vc7Var = new vc7();
                j = this.o0;
                kbVar = new kb((Object) umVar2, (Object) roVarG0, (Object) this.p0, (Object) vc7Var, (byte) 2);
                umVar = umVar2;
            } catch (CancellationException e) {
                e = e;
                umVar = umVar2;
                cancellationException = e;
                umVar.d();
                throw cancellationException;
            }
            try {
                this.i0 = roVarG0;
                this.j0 = vc7Var;
                this.k0 = true;
                Object objC = ut8.c(roVarG0, sy8Var, j, kbVar, this);
                jm1 jm1Var = jm1.X;
                if (objC == jm1Var) {
                    return jm1Var;
                }
                roVar = roVarG0;
                vc7Var2 = vc7Var;
            } catch (CancellationException e2) {
                e = e2;
                cancellationException = e;
                umVar.d();
                throw cancellationException;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vc7Var2 = this.j0;
            roVar = this.i0;
            try {
                x32.R(obj);
                umVar = umVar2;
            } catch (CancellationException e3) {
                cancellationException = e3;
                umVar = umVar2;
                umVar.d();
                throw cancellationException;
            }
        }
        mo moVar = vc7Var2.X ? mo.X : mo.Y;
        umVar.d();
        return new oo(roVar, moVar);
    }
}
