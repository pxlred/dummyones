package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class kz4 extends iz4 implements x75 {
    public LinkedHashMap A0;
    public c85 C0;
    public final hq5 D0;
    public final yv5 y0;
    public long z0 = 0;
    public final lz4 B0 = new lz4(this);

    public kz4(yv5 yv5Var) {
        this.y0 = yv5Var;
        hq5 hq5Var = jx5.a;
        this.D0 = new hq5();
    }

    @Override // defpackage.ud6
    public final void G0(long j, float f, h13 h13Var) {
        q1(j);
        if (this.r0) {
            return;
        }
        p1();
    }

    @Override // defpackage.ud6, defpackage.x75
    public final Object Z() {
        return this.y0.Z();
    }

    @Override // defpackage.iz4
    public final iz4 Z0() {
        yv5 yv5Var = this.y0.z0;
        if (yv5Var != null) {
            return yv5Var.y1();
        }
        return null;
    }

    @Override // defpackage.r02
    public final float a() {
        return this.y0.a();
    }

    @Override // defpackage.iz4
    public final x64 a1() {
        return this.B0;
    }

    @Override // defpackage.iz4
    public final boolean e1() {
        return this.C0 != null;
    }

    @Override // defpackage.iz4
    public final p74 f1() {
        return this.y0.y0;
    }

    @Override // defpackage.iz4
    public final c85 g1() {
        c85 c85Var = this.C0;
        if (c85Var != null) {
            return c85Var;
        }
        throw wl1.e("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // defpackage.kt3
    public final y64 getLayoutDirection() {
        return this.y0.y0.D0;
    }

    @Override // defpackage.iz4
    public final iz4 h1() {
        yv5 yv5Var = this.y0.A0;
        if (yv5Var != null) {
            return yv5Var.y1();
        }
        return null;
    }

    @Override // defpackage.iz4
    public final long i1() {
        return this.z0;
    }

    @Override // defpackage.iz4
    public final void m1() {
        G0(this.z0, 0.0f, null);
    }

    public void p1() {
        g1().c();
    }

    public final void q1(long j) {
        if (!ms3.b(this.z0, j)) {
            this.z0 = j;
            yv5 yv5Var = this.y0;
            oz4 oz4Var = yv5Var.y0.K0.q;
            if (oz4Var != null) {
                oz4Var.Y0();
            }
            iz4.k1(yv5Var);
        }
        if (this.s0) {
            return;
        }
        Y0(g1());
    }

    public final long r1(kz4 kz4Var, boolean z) {
        long jD = 0;
        while (!this.equals(kz4Var)) {
            if (!this.p0 || !z) {
                jD = ms3.d(jD, this.z0);
            }
            yv5 yv5Var = this.y0.A0;
            yv5Var.getClass();
            this = yv5Var.y1();
            this.getClass();
        }
        return jD;
    }

    public final void s1(c85 c85Var) {
        LinkedHashMap linkedHashMap;
        if (c85Var != null) {
            K0((c85Var.a() & 4294967295L) | (c85Var.b() << 32));
        } else {
            K0(0L);
        }
        if (!tt3.o0(this.C0, c85Var) && c85Var != null && ((((linkedHashMap = this.A0) != null && !linkedHashMap.isEmpty()) || !c85Var.d().isEmpty()) && !tt3.o0(c85Var.d(), this.A0))) {
            oz4 oz4Var = this.y0.y0.K0.q;
            oz4Var.getClass();
            oz4Var.w0.f();
            LinkedHashMap linkedHashMap2 = this.A0;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.A0 = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(c85Var.d());
        }
        this.C0 = c85Var;
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.y0.w0();
    }

    @Override // defpackage.iz4, defpackage.kt3
    public final boolean y0() {
        return true;
    }
}
