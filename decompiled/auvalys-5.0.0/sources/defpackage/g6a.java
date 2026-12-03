package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g6a implements ol9 {
    public final c6a X;
    public final zn0 Y;
    public final rt3 Z;
    public final float h0;
    public final float i0;
    public final sw8 j0;
    public final AtomicReference k0;
    public final sw8 l0;
    public boolean m0;
    public final AtomicReference n0;
    public final x4a o0;
    public ul9 p0;
    public ed1 q0;

    public g6a(c6a c6aVar, zn0 zn0Var, rt3 rt3Var, xm0 xm0Var, rm9 rm9Var) {
        rt3Var.getClass();
        this.X = c6aVar;
        this.Y = zn0Var;
        this.Z = rt3Var;
        this.h0 = c6aVar.k();
        this.i0 = c6aVar.b();
        final byte b = 0;
        sw8 sw8Var = new sw8(new f13(this) { // from class: d6a
            public final /* synthetic */ g6a Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b2 = b;
                g6a g6aVar = this.Y;
                switch (b2) {
                    case 0:
                        return new h6a(1.0f, g6aVar.h0, g6aVar.i0, 1.0f, 0);
                    default:
                        return new bq5((h6a) g6aVar.j0.getValue());
                }
            }
        });
        this.j0 = sw8Var;
        this.k0 = new AtomicReference((h6a) sw8Var.getValue());
        final byte b2 = 1;
        this.l0 = new sw8(new f13(this) { // from class: d6a
            public final /* synthetic */ g6a Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b2;
                g6a g6aVar = this.Y;
                switch (b22) {
                    case 0:
                        return new h6a(1.0f, g6aVar.h0, g6aVar.i0, 1.0f, 0);
                    default:
                        return new bq5((h6a) g6aVar.j0.getValue());
                }
            }
        });
        this.n0 = new AtomicReference(null);
        if (xm0Var != null && rm9Var != null) {
            xm0Var.a(new zm0(this, (byte) 3), rm9Var.d);
        }
        this.o0 = new x4a((byte) 12);
    }

    public final tk4 a(final h6a h6aVar, boolean z, boolean z2) {
        h6aVar.getClass();
        ed1 ed1Var = new ed1();
        ed1 ed1Var2 = this.q0;
        if (ed1Var2 != null) {
            if (z) {
                wl1.u(ed1Var2, "Cancelled due to another zoom value being set.");
            } else {
                sg0.h0(ed1Var, ed1Var2);
            }
        }
        this.q0 = ed1Var;
        this.k0.updateAndGet(new UnaryOperator() { // from class: e6a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                h6a h6aVar2 = (h6a) obj;
                h6a h6aVar3 = h6aVar;
                float fB = h6aVar3.b() == 1.0f ? h6aVar2.b() : h6aVar3.b();
                h6a h6aVar4 = h6aVar3 instanceof h6a ? h6aVar3 : null;
                return h6aVar4 != null ? h6a.a(h6aVar4, fB) : new h6a(h6aVar3.e(), h6aVar3.d(), h6aVar3.c(), fB, 0);
            }
        });
        kl8.x(new xx8(this, (byte) 11));
        ul9 ul9Var = this.p0;
        if (ul9Var != null) {
            float fE = h6aVar.e();
            c6a c6aVar = this.X;
            ((g24) (z2 ? c6aVar.F(fE, ul9Var) : c6aVar.B(ul9Var))).n0(new nl0(ed1Var, (byte) 5));
        } else {
            wl1.u(ed1Var, "Camera is not active.");
        }
        qj0 qj0Var = new qj0();
        qj0Var.c = new zf7();
        tj0 tj0Var = new tj0(qj0Var);
        qj0Var.b = tj0Var;
        qj0Var.a = vl1.class;
        try {
            ed1Var.n0(new x41(qj0Var, (byte) 5));
            qj0Var.a = "Job.asListenableFuture";
        } catch (Exception e) {
            tj0Var.b(e);
        }
        return r55.c0(tj0Var);
    }

    @Override // defpackage.ol9
    public final void b(ul9 ul9Var) {
        this.p0 = ul9Var;
        h6a h6aVar = (h6a) this.k0.get();
        boolean z = this.m0 || h6aVar.e() != 1.0f;
        h6aVar.getClass();
        a(h6aVar, false, z);
        this.m0 = true;
    }

    @Override // defpackage.ol9
    public final void reset() {
        this.n0.set(null);
        sw8 sw8Var = this.j0;
        this.k0.set((h6a) sw8Var.getValue());
        a((h6a) sw8Var.getValue(), true, true);
    }
}
