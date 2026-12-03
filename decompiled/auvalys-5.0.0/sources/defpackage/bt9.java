package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import defpackage.cr9;
import defpackage.i58;
import defpackage.qi0;
import defpackage.rr9;
import defpackage.sr9;
import defpackage.v81;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bt9 extends fn7 {
    public final at9 e;
    public final lq9 f;
    public final ut1 g;
    public volatile long h;
    public long i;
    public boolean j;

    public bt9(Context context, jx2 jx2Var, td9 td9Var, n69 n69Var, List list, cr9 cr9Var, x61 x61Var, xr5 xr5Var, dp5 dp5Var, w30 w30Var, qi0 qi0Var, long j, boolean z, fm3 fm3Var, int i, LogSessionId logSessionId) throws gm2 {
        v81 v81Var;
        super(jx2Var, xr5Var);
        boolean z2 = i < 1;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        v81 v81Var2 = jx2Var.E;
        v81Var2.getClass();
        if (Objects.equals(jx2Var.o, "image/jpeg_r") && v81Var2.c == 2) {
            v81Var = new v81(6, 1, 7, null, -1, -1);
        } else {
            int i2 = v81Var2.c;
            v81Var = (i2 == 2 || i2 == 10) ? v81.h : v81Var2;
        }
        ix2 ix2VarA = jx2Var.a();
        ix2VarA.D = v81Var;
        lq9 lq9Var = new lq9(x61Var, new jx2(ix2VarA), fm3Var, xr5Var.b.c(2), td9Var, w30Var, logSessionId);
        this.f = lq9Var;
        this.g = new ut1(0);
        if (lq9Var.h == 2 && v81.h(v81Var2)) {
            v81Var = v81.h;
        }
        try {
            at9 at9Var = new at9(this, context, z ? new kp5(cr9Var) : new qr9(cr9Var) { // from class: androidx.media3.effect.SingleInputVideoGraph$Factory
                public final cr9 a;

                {
                    this.a = cr9Var;
                }

                @Override // defpackage.qr9
                public final sr9 a(Context context2, v81 v81Var3, qi0 qi0Var2, rr9 rr9Var, Executor executor, long j2, boolean z3) {
                    return new i58(qi0Var2, v81Var3, this.a, rr9Var, context2, executor, z3);
                }
            }, v81Var, qi0Var, n69Var, list, dp5Var, j, i, z2);
            this.e = at9Var;
            at9Var.a.e();
        } catch (vq9 e) {
            throw gm2.e(e);
        }
    }

    @Override // defpackage.fn7
    public final z53 i(vc2 vc2Var, jx2 jx2Var, int i) throws gm2 {
        try {
            at9 at9Var = this.e;
            sr9 sr9Var = at9Var.a;
            sr9Var.j(i);
            return new jq9(sr9Var, i, at9Var.e);
        } catch (vq9 e) {
            throw gm2.e(e);
        }
    }

    @Override // defpackage.fn7
    public final ut1 j() {
        ut1 ut1Var = this.g;
        lq9 lq9Var = this.f;
        ut1Var.i0 = lq9Var.k != null ? lq9Var.k.e() : null;
        if (this.g.i0 == null) {
            return null;
        }
        lq9 lq9Var2 = this.f;
        MediaCodec.BufferInfo bufferInfoH = lq9Var2.k != null ? lq9Var2.k.h() : null;
        bufferInfoH.getClass();
        if (bufferInfoH.presentationTimeUs == 0 && this.e.a.o() == this.j && this.h != -9223372036854775807L && bufferInfoH.size > 0) {
            bufferInfoH.presentationTimeUs = this.h;
        }
        ut1 ut1Var2 = this.g;
        long j = bufferInfoH.presentationTimeUs;
        ut1Var2.k0 = j;
        ut1Var2.Y = bufferInfoH.flags;
        this.i = j;
        return ut1Var2;
    }

    @Override // defpackage.fn7
    public final jx2 k() {
        lq9 lq9Var = this.f;
        if (lq9Var.k == null) {
            return null;
        }
        jx2 jx2VarD = lq9Var.k.d();
        if (jx2VarD == null || lq9Var.l == 0) {
            return jx2VarD;
        }
        ix2 ix2VarA = jx2VarD.a();
        ix2VarA.z = lq9Var.l;
        return new jx2(ix2VarA);
    }

    @Override // defpackage.fn7
    public final boolean l() {
        boolean z;
        lq9 lq9Var = this.f;
        if (lq9Var.k == null || !lq9Var.k.c()) {
            at9 at9Var = this.e;
            if (at9Var.d) {
                z = false;
            } else {
                boolean z2 = at9Var.i.h != -9223372036854775807L;
                synchronized (at9Var.b) {
                    z = at9Var.g == 0 && z2;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.fn7
    public final void n() {
        this.e.a.a();
        lq9 lq9Var = this.f;
        if (lq9Var.k != null) {
            lq9Var.k.a();
        }
        lq9Var.m = true;
    }

    @Override // defpackage.fn7
    public final void o() {
        if (this.i == 0) {
            this.j = true;
        }
        lq9 lq9Var = this.f;
        if (lq9Var.k != null) {
            lq9Var.k.k();
        }
        at9 at9Var = this.e;
        if (at9Var.d) {
            return;
        }
        synchronized (at9Var.b) {
            w02.L(at9Var.g > 0);
            at9Var.g--;
        }
        at9Var.d();
    }
}
