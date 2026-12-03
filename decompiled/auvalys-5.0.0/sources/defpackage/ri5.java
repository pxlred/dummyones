package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ri5 extends ha0 implements Handler.Callback {
    public n72 A0;
    public boolean B0;
    public boolean C0;
    public long D0;
    public li5 E0;
    public long F0;
    public final u02 w0;
    public final yk2 x0;
    public final Handler y0;
    public final oi5 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri5(yk2 yk2Var, Looper looper) {
        Handler handler;
        super(5);
        u02 u02Var = u02.H0;
        this.x0 = yk2Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ao9.a;
            handler = new Handler(looper, this);
        }
        this.y0 = handler;
        this.w0 = u02Var;
        this.z0 = new oi5(1);
        this.F0 = -9223372036854775807L;
    }

    @Override // defpackage.ha0
    public final int D(jx2 jx2Var) {
        if (this.w0.x(jx2Var)) {
            return ha0.c(jx2Var.P == 0 ? 4 : 2, 0, 0, 0);
        }
        return ha0.c(0, 0, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(li5 li5Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            ji5[] ji5VarArr = li5Var.a;
            if (i >= ji5VarArr.length) {
                return;
            }
            jx2 jx2VarA = ji5VarArr[i].a();
            if (jx2VarA != null) {
                u02 u02Var = this.w0;
                if (u02Var.x(jx2VarA)) {
                    n72 n72VarK = u02Var.k(jx2VarA);
                    byte[] bArrC = ji5VarArr[i].c();
                    bArrC.getClass();
                    oi5 oi5Var = this.z0;
                    oi5Var.d();
                    oi5Var.g(bArrC.length);
                    ByteBuffer byteBuffer = oi5Var.i0;
                    String str = ao9.a;
                    byteBuffer.put(bArrC);
                    oi5Var.h();
                    li5 li5VarV = n72VarK.v(oi5Var);
                    if (li5VarV != null) {
                        G(li5VarV, arrayList);
                    }
                } else {
                    arrayList.add(ji5VarArr[i]);
                }
            }
            i++;
        }
    }

    public final long H(long j) {
        w02.L(j != -9223372036854775807L);
        w02.L(this.F0 != -9223372036854775807L);
        return j - this.F0;
    }

    public final void I(li5 li5Var) {
        yk2 yk2Var = this.x0;
        el2 el2Var = yk2Var.a;
        wc5 wc5Var = el2Var.n0;
        mu2 mu2Var = el2Var.m;
        vc5 vc5VarA = wc5Var.a();
        int i = 0;
        while (true) {
            ji5[] ji5VarArr = li5Var.a;
            if (i >= ji5VarArr.length) {
                break;
            }
            ji5VarArr[i].b(vc5VarA);
            i++;
        }
        el2Var.n0 = new wc5(vc5VarA);
        wc5 wc5VarV0 = el2Var.V0();
        if (!wc5VarV0.equals(el2Var.Q)) {
            el2Var.Q = wc5VarV0;
            mu2Var.d(14, new vl1(yk2Var, (byte) 13));
        }
        mu2Var.d(28, new vl1(li5Var, (byte) 14));
        mu2Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            I((li5) message.obj);
            return true;
        }
        w57.m();
        return false;
    }

    @Override // defpackage.ha0
    public final String i() {
        return "MetadataRenderer";
    }

    @Override // defpackage.ha0
    public final boolean k() {
        return this.C0;
    }

    @Override // defpackage.ha0
    public final boolean m() {
        return true;
    }

    @Override // defpackage.ha0
    public final void n() {
        this.E0 = null;
        this.A0 = null;
        this.F0 = -9223372036854775807L;
    }

    @Override // defpackage.ha0
    public final void q(long j, boolean z, boolean z2) {
        this.E0 = null;
        this.B0 = false;
        this.C0 = false;
    }

    @Override // defpackage.ha0
    public final void w(jx2[] jx2VarArr, long j, long j2, tf5 tf5Var) {
        this.A0 = this.w0.k(jx2VarArr[0]);
        li5 li5Var = this.E0;
        if (li5Var != null) {
            long j3 = li5Var.b;
            long j4 = (this.F0 + j3) - j2;
            if (j3 != j4) {
                li5Var = new li5(j4, li5Var.a);
            }
            this.E0 = li5Var;
        }
        this.F0 = j2;
    }

    @Override // defpackage.ha0
    public final void z(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.B0 && this.E0 == null) {
                oi5 oi5Var = this.z0;
                oi5Var.d();
                yq3 yq3Var = this.Z;
                yq3Var.O();
                int iY = y(yq3Var, oi5Var, 0);
                if (iY == -4) {
                    if (oi5Var.c(4)) {
                        this.B0 = true;
                    } else if (oi5Var.k0 >= this.p0) {
                        oi5Var.n0 = this.D0;
                        oi5Var.h();
                        n72 n72Var = this.A0;
                        String str = ao9.a;
                        li5 li5VarV = n72Var.v(oi5Var);
                        if (li5VarV != null) {
                            ArrayList arrayList = new ArrayList(li5VarV.a.length);
                            G(li5VarV, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.E0 = new li5(H(oi5Var.k0), (ji5[]) arrayList.toArray(new ji5[0]));
                            }
                        }
                    }
                } else if (iY == -5) {
                    jx2 jx2Var = (jx2) yq3Var.Z;
                    jx2Var.getClass();
                    this.D0 = jx2Var.t;
                }
            }
            li5 li5Var = this.E0;
            if (li5Var == null || li5Var.b > H(j)) {
                z = false;
            } else {
                li5 li5Var2 = this.E0;
                Handler handler = this.y0;
                if (handler != null) {
                    handler.obtainMessage(1, li5Var2).sendToTarget();
                } else {
                    I(li5Var2);
                }
                this.E0 = null;
                z = true;
            }
            if (this.B0 && this.E0 == null) {
                this.C0 = true;
            }
        }
    }
}
