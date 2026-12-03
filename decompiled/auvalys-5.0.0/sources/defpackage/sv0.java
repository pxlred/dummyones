package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sv0 extends tv0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater j0 = AtomicIntegerFieldUpdater.newUpdater(sv0.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;
    public final rv0 h0;
    public final boolean i0;

    public /* synthetic */ sv0(rv0 rv0Var, boolean z) {
        this(rv0Var, z, de2.X, -3, xf0.X);
    }

    @Override // defpackage.tv0, defpackage.js2
    public final Object a(ks2 ks2Var, ek1 ek1Var) {
        int i = this.Y;
        jm1 jm1Var = jm1.X;
        if (i == -3) {
            boolean z = this.i0;
            if (z && j0.getAndSet(this, 1) == 1) {
                qi0.p("ReceiveChannel.consumeAsFlow can be collected just once");
                return null;
            }
            Object objY = n72.y(ks2Var, this.h0, z, ek1Var);
            if (objY == jm1Var) {
                return objY;
            }
        } else {
            Object objA = super.a(ks2Var, ek1Var);
            if (objA == jm1Var) {
                return objA;
            }
        }
        return dj9.a;
    }

    @Override // defpackage.tv0
    public final String d() {
        return "channel=" + this.h0;
    }

    @Override // defpackage.tv0
    public final Object e(gw6 gw6Var, ek1 ek1Var) {
        Object objY = n72.y(new fx7(gw6Var), this.h0, this.i0, ek1Var);
        return objY == jm1.X ? objY : dj9.a;
    }

    @Override // defpackage.tv0
    public final tv0 f(zl1 zl1Var, int i, xf0 xf0Var) {
        return new sv0(this.h0, this.i0, zl1Var, i, xf0Var);
    }

    @Override // defpackage.tv0
    public final js2 h() {
        return new sv0(this.h0, this.i0);
    }

    @Override // defpackage.tv0
    public final rv0 j(im1 im1Var) {
        if (!this.i0 || j0.getAndSet(this, 1) != 1) {
            return this.Y == -3 ? this.h0 : super.j(im1Var);
        }
        qi0.p("ReceiveChannel.consumeAsFlow can be collected just once");
        return null;
    }

    public sv0(rv0 rv0Var, boolean z, zl1 zl1Var, int i, xf0 xf0Var) {
        super(zl1Var, i, xf0Var);
        this.h0 = rv0Var;
        this.i0 = z;
    }
}
