package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s79 extends ha0 implements Handler.Callback {
    public boolean A0;
    public byte B0;
    public br8 C0;
    public gr8 D0;
    public ev0 E0;
    public ev0 F0;
    public int G0;
    public final Handler H0;
    public final yk2 I0;
    public final yq3 J0;
    public boolean K0;
    public boolean L0;
    public jx2 M0;
    public long N0;
    public long O0;
    public final zh0 w0;
    public final ut1 x0;
    public mq1 y0;
    public final dr8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s79(yk2 yk2Var, Looper looper) {
        Handler handler;
        super(3);
        tc7 tc7Var = dr8.I;
        this.I0 = yk2Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ao9.a;
            handler = new Handler(looper, this);
        }
        this.H0 = handler;
        this.z0 = tc7Var;
        this.w0 = new zh0((byte) 21);
        this.x0 = new ut1(1);
        this.J0 = new yq3((byte) 24, false);
        this.O0 = -9223372036854775807L;
        this.N0 = -9223372036854775807L;
    }

    @Override // defpackage.ha0
    public final int D(jx2 jx2Var) {
        boolean zEquals = Objects.equals(jx2Var.o, "application/x-media3-cues");
        String str = jx2Var.o;
        if (!zEquals) {
            tc7 tc7Var = (tc7) this.z0;
            tc7Var.getClass();
            if (!((ww1) tc7Var.Y).k(jx2Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return tj5.i(str) ? ha0.c(1, 0, 0, 0) : ha0.c(0, 0, 0, 0);
            }
        }
        return ha0.c(jx2Var.P == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void G() {
        boolean z = Objects.equals(this.M0.o, "application/cea-608") || Objects.equals(this.M0.o, "application/x-mp4-cea-608") || Objects.equals(this.M0.o, "application/cea-708");
        String str = this.M0.o;
        if (z) {
            return;
        }
        qi0.p(qp8.g("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void H() {
        xt2 xt2Var = fm3.Y;
        lq1 lq1Var = new lq1(jd7.i0, J(this.N0));
        Handler handler = this.H0;
        if (handler != null) {
            handler.obtainMessage(1, lq1Var).sendToTarget();
        } else {
            L(lq1Var);
        }
    }

    public final long I() {
        if (this.G0 == -1) {
            return Long.MAX_VALUE;
        }
        this.E0.getClass();
        if (this.G0 >= this.E0.q()) {
            return Long.MAX_VALUE;
        }
        return this.E0.k(this.G0);
    }

    public final long J(long j) {
        w02.L(j != -9223372036854775807L);
        return j - this.o0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K() {
        br8 f02Var;
        char c = 1;
        this.A0 = true;
        jx2 jx2Var = this.M0;
        jx2Var.getClass();
        ww1 ww1Var = (ww1) ((tc7) this.z0).Y;
        String str = jx2Var.o;
        int i = jx2Var.L;
        if (str != null) {
            switch (str.hashCode()) {
                case 930165504:
                    if (!str.equals("application/x-mp4-cea-608")) {
                        c = 65535;
                        break;
                    } else {
                        c = 0;
                        break;
                    }
                case 1566015601:
                    if (!str.equals("application/cea-608")) {
                    }
                    break;
                case 1566016562:
                    if (str.equals("application/cea-708")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                    f02Var = new yu0(str, i);
                    break;
                case 2:
                    f02Var = new cv0(i, jx2Var.r);
                    break;
                default:
                    if (!ww1Var.k(jx2Var)) {
                        qi0.n(u06.m("Attempted to create decoder for unsupported MIME type: ", str));
                        return;
                    }
                    jr8 jr8VarW = ww1Var.w(jx2Var);
                    jr8VarW.getClass().getSimpleName().concat("Decoder");
                    f02Var = new f02(jr8VarW);
                    break;
            }
        }
        this.C0 = f02Var;
        f02Var.b(this.p0);
    }

    public final void L(lq1 lq1Var) {
        jd7 jd7Var = lq1Var.a;
        yk2 yk2Var = this.I0;
        yk2Var.a.m.g(27, new xk2(jd7Var, (byte) 0));
        el2 el2Var = yk2Var.a;
        el2Var.d0 = lq1Var;
        el2Var.m.g(27, new vl1(lq1Var, (byte) 12));
    }

    public final void M() {
        this.D0 = null;
        this.G0 = -1;
        ev0 ev0Var = this.E0;
        if (ev0Var != null) {
            ev0Var.e();
            this.E0 = null;
        }
        ev0 ev0Var2 = this.F0;
        if (ev0Var2 != null) {
            ev0Var2.e();
            this.F0 = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            L((lq1) message.obj);
            return true;
        }
        w57.m();
        return false;
    }

    @Override // defpackage.ha0
    public final String i() {
        return "TextRenderer";
    }

    @Override // defpackage.ha0
    public final boolean k() {
        return this.L0;
    }

    @Override // defpackage.ha0
    public final boolean m() {
        jx2 jx2Var = this.M0;
        if (jx2Var != null) {
            if (Objects.equals(jx2Var.o, "application/x-media3-cues")) {
                mq1 mq1Var = this.y0;
                mq1Var.getClass();
                if (mq1Var.b(this.N0) == Long.MIN_VALUE) {
                    try {
                        in7 in7Var = this.m0;
                        in7Var.getClass();
                        in7Var.i();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else {
                if (this.L0) {
                    return false;
                }
                if (this.K0) {
                    ev0 ev0Var = this.E0;
                    long j = this.N0;
                    if (ev0Var == null || ev0Var.q() <= 0 || ev0Var.k(ev0Var.q() - 1) <= j) {
                        ev0 ev0Var2 = this.F0;
                        long j2 = this.N0;
                        if ((ev0Var2 == null || ev0Var2.q() <= 0 || ev0Var2.k(ev0Var2.q() - 1) <= j2) && this.D0 != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // defpackage.ha0
    public final void n() {
        this.M0 = null;
        this.O0 = -9223372036854775807L;
        H();
        this.N0 = -9223372036854775807L;
        if (this.C0 != null) {
            M();
            br8 br8Var = this.C0;
            br8Var.getClass();
            br8Var.a();
            this.C0 = null;
            this.B0 = (byte) 0;
        }
    }

    @Override // defpackage.ha0
    public final void q(long j, boolean z, boolean z2) {
        this.N0 = j;
        mq1 mq1Var = this.y0;
        if (mq1Var != null) {
            mq1Var.clear();
        }
        H();
        this.K0 = false;
        this.L0 = false;
        this.O0 = -9223372036854775807L;
        jx2 jx2Var = this.M0;
        if (jx2Var == null || Objects.equals(jx2Var.o, "application/x-media3-cues")) {
            return;
        }
        if (this.B0 == 0) {
            M();
            br8 br8Var = this.C0;
            br8Var.getClass();
            br8Var.flush();
            br8Var.b(this.p0);
            return;
        }
        M();
        br8 br8Var2 = this.C0;
        br8Var2.getClass();
        br8Var2.a();
        this.C0 = null;
        this.B0 = (byte) 0;
        K();
    }

    @Override // defpackage.ha0
    public final void w(jx2[] jx2VarArr, long j, long j2, tf5 tf5Var) {
        jx2 jx2Var = jx2VarArr[0];
        this.M0 = jx2Var;
        if (Objects.equals(jx2Var.o, "application/x-media3-cues")) {
            this.y0 = this.M0.M == 1 ? new xh5() : new tl2((byte) 4);
            return;
        }
        G();
        if (this.C0 != null) {
            this.B0 = (byte) 1;
        } else {
            K();
        }
    }

    @Override // defpackage.ha0
    public final void z(long j, long j2) {
        boolean z;
        yq3 yq3Var;
        boolean z2;
        boolean z3;
        long jK;
        if (this.r0) {
            long j3 = this.O0;
            if (j3 != -9223372036854775807L && j >= j3) {
                M();
                this.L0 = true;
            }
        }
        if (this.L0) {
            return;
        }
        jx2 jx2Var = this.M0;
        jx2Var.getClass();
        boolean zEquals = Objects.equals(jx2Var.o, "application/x-media3-cues");
        Handler handler = this.H0;
        yq3 yq3Var2 = this.J0;
        boolean zC = false;
        zC = false;
        zC = false;
        if (zEquals) {
            this.y0.getClass();
            if (!this.K0) {
                ut1 ut1Var = this.x0;
                if (y(yq3Var2, ut1Var, 0) == -4) {
                    if (ut1Var.c(4)) {
                        this.K0 = true;
                    } else {
                        ut1Var.h();
                        ByteBuffer byteBuffer = ut1Var.i0;
                        byteBuffer.getClass();
                        long j4 = ut1Var.k0;
                        byte[] bArrArray = byteBuffer.array();
                        int iArrayOffset = byteBuffer.arrayOffset();
                        int iLimit = byteBuffer.limit();
                        this.w0.getClass();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.unmarshall(bArrArray, iArrayOffset, iLimit);
                        parcelObtain.setDataPosition(0);
                        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                        parcelObtain.recycle();
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
                        parcelableArrayList.getClass();
                        cm3 cm3VarJ = fm3.j();
                        for (int i = 0; i < parcelableArrayList.size(); i++) {
                            Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                            bundle2.getClass();
                            cm3VarJ.c(kq1.a(bundle2));
                        }
                        nq1 nq1Var = new nq1(j4, bundle.getLong("d"), cm3VarJ.f());
                        ut1Var.d();
                        zC = this.y0.c(nq1Var, j);
                    }
                }
            }
            long jB = this.y0.b(this.N0);
            if (jB == Long.MIN_VALUE && this.K0 && !zC) {
                this.L0 = true;
            }
            if (jB != Long.MIN_VALUE && jB <= j) {
                zC = true;
            }
            if (zC) {
                fm3 fm3VarD = this.y0.d(j);
                long jE = this.y0.e(j);
                lq1 lq1Var = new lq1(fm3VarD, J(jE));
                if (handler != null) {
                    handler.obtainMessage(1, lq1Var).sendToTarget();
                } else {
                    L(lq1Var);
                }
                this.y0.f(jE);
            }
            this.N0 = j;
            return;
        }
        G();
        this.N0 = j;
        if (this.F0 == null) {
            br8 br8Var = this.C0;
            br8Var.getClass();
            br8Var.c(j);
            try {
                br8 br8Var2 = this.C0;
                br8Var2.getClass();
                this.F0 = (ev0) br8Var2.d();
            } catch (cr8 e) {
                r55.N("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.M0, e);
                H();
                M();
                br8 br8Var3 = this.C0;
                br8Var3.getClass();
                br8Var3.a();
                this.C0 = null;
                this.B0 = (byte) 0;
                K();
                return;
            }
        }
        if (this.l0 != 2) {
            return;
        }
        if (this.E0 != null) {
            long jI = I();
            z = false;
            while (jI <= j) {
                this.G0++;
                jI = I();
                z = true;
            }
        } else {
            z = false;
        }
        ev0 ev0Var = this.F0;
        if (ev0Var == null) {
            yq3Var = yq3Var2;
            z2 = z;
        } else if (ev0Var.c(4)) {
            if (!z && I() == Long.MAX_VALUE) {
                if (this.B0 == 2) {
                    M();
                    br8 br8Var4 = this.C0;
                    br8Var4.getClass();
                    br8Var4.a();
                    this.C0 = null;
                    this.B0 = (byte) 0;
                    K();
                } else {
                    M();
                    this.L0 = true;
                }
            }
            yq3Var = yq3Var2;
            z2 = z;
        } else {
            yq3Var = yq3Var2;
            z2 = z;
            if (ev0Var.Z <= j) {
                ev0 ev0Var2 = this.E0;
                if (ev0Var2 != null) {
                    ev0Var2.e();
                }
                this.G0 = ev0Var.f(j);
                this.E0 = ev0Var;
                this.F0 = null;
                z2 = true;
            }
        }
        if (z2) {
            this.E0.getClass();
            int iF = this.E0.f(j);
            if (iF == 0 || this.E0.q() == 0) {
                jK = this.E0.Z;
            } else {
                ev0 ev0Var3 = this.E0;
                jK = iF == -1 ? ev0Var3.k(ev0Var3.q() - 1) : ev0Var3.k(iF - 1);
            }
            lq1 lq1Var2 = new lq1(this.E0.l(j), J(jK));
            if (handler != null) {
                handler.obtainMessage(1, lq1Var2).sendToTarget();
            } else {
                L(lq1Var2);
            }
        }
        if (this.B0 == 2) {
            return;
        }
        while (!this.K0) {
            try {
                gr8 gr8Var = this.D0;
                if (gr8Var == null) {
                    br8 br8Var5 = this.C0;
                    br8Var5.getClass();
                    gr8Var = (gr8) br8Var5.e();
                    if (gr8Var == null) {
                        return;
                    } else {
                        this.D0 = gr8Var;
                    }
                }
                if (this.B0 == 1) {
                    gr8Var.Y = 4;
                    br8 br8Var6 = this.C0;
                    br8Var6.getClass();
                    br8Var6.f(gr8Var);
                    this.D0 = null;
                    this.B0 = (byte) 2;
                    return;
                }
                int iY = y(yq3Var, gr8Var, 0);
                if (iY == -4) {
                    if (gr8Var.c(4)) {
                        this.K0 = true;
                        this.A0 = false;
                        z3 = false;
                    } else {
                        jx2 jx2Var2 = (jx2) yq3Var.Z;
                        if (jx2Var2 == null) {
                            return;
                        }
                        gr8Var.n0 = jx2Var2.t;
                        gr8Var.h();
                        z3 = this.A0 & (!gr8Var.c(1));
                        this.A0 = z3;
                    }
                    if (!z3) {
                        br8 br8Var7 = this.C0;
                        br8Var7.getClass();
                        br8Var7.f(gr8Var);
                        this.D0 = null;
                    }
                } else if (iY == -3) {
                    return;
                }
            } catch (cr8 e2) {
                r55.N("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.M0, e2);
                H();
                M();
                br8 br8Var8 = this.C0;
                br8Var8.getClass();
                br8Var8.a();
                this.C0 = null;
                this.B0 = (byte) 0;
                K();
                return;
            }
        }
    }
}
