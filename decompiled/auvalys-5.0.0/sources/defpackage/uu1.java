package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uu1 implements o00 {
    public static final AtomicInteger e0 = new AtomicInteger();
    public boolean A;
    public long B;
    public long C;
    public long D;
    public long E;
    public int F;
    public boolean G;
    public boolean H;
    public long I;
    public float J;
    public ByteBuffer K;
    public int L;
    public ByteBuffer M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public y50 U;
    public AudioDeviceInfo V;
    public int W;
    public boolean X;
    public long Y;
    public boolean Z;
    public final Context a;
    public boolean a0;
    public final eq b;
    public long b0;
    public final boolean c;
    public long c0;
    public final cw0 d;
    public Handler d0;
    public final gg9 e;
    public final eb9 f;
    public final cb9 g;
    public final jd7 h;
    public final ArrayDeque i;
    public final boolean j;
    public int k;
    public qu1 l;
    public final mu1 m;
    public final mu1 n;
    public wh6 o;
    public cj4 p;
    public su1 q;
    public su1 r;
    public yz s;
    public x00 t;
    public pu1 u;
    public w00 v;
    public ty w;
    public tu1 x;
    public tu1 y;
    public cg6 z;

    public uu1(ru1 ru1Var) {
        int deviceId;
        Context context = ru1Var.a;
        this.a = context == null ? null : context.getApplicationContext();
        this.w = ty.i;
        this.b = ru1Var.c;
        this.c = ru1Var.d;
        this.j = ru1Var.e;
        this.k = 0;
        this.t = ru1Var.h;
        cw0 cw0Var = new cw0();
        this.d = cw0Var;
        gg9 gg9Var = new gg9();
        gg9Var.m = ao9.b;
        this.e = gg9Var;
        this.f = new eb9();
        this.g = new cb9();
        this.h = fm3.o(gg9Var, cw0Var);
        this.J = 1.0f;
        this.S = 0;
        this.U = new y50();
        cg6 cg6Var = cg6.d;
        this.y = new tu1(cg6Var, 0L, 0L);
        this.z = cg6Var;
        this.A = false;
        this.i = new ArrayDeque();
        this.m = new mu1();
        this.n = new mu1();
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.W = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int L(int i, ByteBuffer byteBuffer) {
        int i2;
        int i3;
        byte b;
        int i4;
        byte b2;
        int i5;
        int i6;
        int i7;
        int i8;
        if (i == 20) {
            if ((byteBuffer.get(5) & 2) == 0) {
                i2 = 0;
            } else {
                byte b3 = byteBuffer.get(26);
                int i9 = 28;
                int i10 = 28;
                for (int i11 = 0; i11 < b3; i11++) {
                    i10 += byteBuffer.get(i11 + 27);
                }
                byte b4 = byteBuffer.get(i10 + 26);
                for (int i12 = 0; i12 < b4; i12++) {
                    i9 += byteBuffer.get(i10 + 27 + i12);
                }
                i2 = i10 + i9;
            }
            int i13 = byteBuffer.get(i2 + 26) + 27 + i2;
            return (int) ((a52.I(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
        }
        if (i != 30) {
            switch (i) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iPosition = byteBuffer.position();
                    String str = ao9.a;
                    int iReverseBytes = byteBuffer.getInt(iPosition);
                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                        iReverseBytes = Integer.reverseBytes(iReverseBytes);
                    }
                    if ((iReverseBytes & (-2097152)) != -2097152 || (i6 = (iReverseBytes >>> 19) & 3) == 1 || (i7 = (iReverseBytes >>> 17) & 3) == 0) {
                        i5 = -1;
                    } else {
                        int i14 = (iReverseBytes >>> 12) & 15;
                        int i15 = (iReverseBytes >>> 10) & 3;
                        if (i14 != 0 && i14 != 15 && i15 != 3) {
                            i5 = 1152;
                            if (i7 != 1) {
                                if (i7 != 2) {
                                    if (i7 != 3) {
                                        w57.a();
                                        return 0;
                                    }
                                    i5 = 384;
                                }
                            } else if (i6 != 3) {
                                i5 = 576;
                            }
                        }
                    }
                    if (i5 != -1) {
                        return i5;
                    }
                    w57.a();
                    return 0;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    return 1024;
                case DictionaryEntry.READING /* 11 */:
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    return 2048;
                default:
                    switch (i) {
                        case 14:
                            int iPosition2 = byteBuffer.position();
                            int iLimit = byteBuffer.limit() - 10;
                            int i16 = iPosition2;
                            while (true) {
                                if (i16 <= iLimit) {
                                    String str2 = ao9.a;
                                    int iReverseBytes2 = byteBuffer.getInt(i16 + 4);
                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                        iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                    }
                                    if ((iReverseBytes2 & (-2)) == -126718022) {
                                        i8 = i16 - iPosition2;
                                    } else {
                                        i16++;
                                    }
                                } else {
                                    i8 = -1;
                                }
                            }
                            if (i8 == -1) {
                                return 0;
                            }
                            return (40 << ((byteBuffer.get((byteBuffer.position() + i8) + (((byteBuffer.get((byteBuffer.position() + i8) + 7) & 255) == 187 ? (byte) 1 : (byte) 0) != 0 ? 9 : 8)) >> 4) & 7)) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            byte[] bArr = new byte[16];
                            int iPosition3 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(iPosition3);
                            return bi1.F(new bv0(16, bArr)).c;
                        case 18:
                            break;
                        default:
                            qi0.p(u06.k(i, "Unexpected audio encoding: "));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return sg0.a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
            }
            return 1536;
        }
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition4 = byteBuffer.position();
        byte b5 = byteBuffer.get(iPosition4);
        if (b5 != -2) {
            if (b5 == -1) {
                i3 = (byteBuffer.get(iPosition4 + 4) & 7) << 4;
                b2 = byteBuffer.get(iPosition4 + 7);
            } else if (b5 != 31) {
                i3 = (byteBuffer.get(iPosition4 + 4) & 1) << 6;
                b = byteBuffer.get(iPosition4 + 5);
            } else {
                i3 = (byteBuffer.get(iPosition4 + 5) & 7) << 4;
                b2 = byteBuffer.get(iPosition4 + 6);
            }
            i4 = b2 & 60;
            return (((i4 >> 2) | i3) + 1) * 32;
        }
        i3 = (byteBuffer.get(iPosition4 + 5) & 1) << 6;
        b = byteBuffer.get(iPosition4 + 4);
        i4 = b & 252;
        return (((i4 >> 2) | i3) + 1) * 32;
    }

    @Override // defpackage.o00
    public final void A(wh6 wh6Var) {
        this.o = wh6Var;
    }

    @Override // defpackage.o00
    public final void B(x00 x00Var) throws IllegalStateException {
        x00 x00Var2 = this.t;
        if (x00Var != x00Var2) {
            x00Var2.d();
            this.t = x00Var;
            pu1 pu1Var = this.u;
            if (pu1Var != null) {
                x00Var.f();
                mu2 mu2Var = x00Var.e;
                if (mu2Var == null) {
                    mu2Var = new mu2(Thread.currentThread());
                    x00Var.e = mu2Var;
                }
                mu2Var.a(pu1Var);
            }
            R();
        }
    }

    @Override // defpackage.o00
    public final void C() throws IllegalStateException {
        w02.L(this.R);
        if (this.X) {
            return;
        }
        this.X = true;
        R();
    }

    @Override // defpackage.o00
    public final xy D() {
        if (this.t != null) {
            return this.t.g;
        }
        return null;
    }

    @Override // defpackage.o00
    public final void E(y50 y50Var) {
        if (this.U.equals(y50Var)) {
            return;
        }
        if (this.v != null) {
            this.U.getClass();
        }
        this.U = y50Var;
    }

    @Override // defpackage.o00
    public final void F(int i) throws IllegalStateException {
        if (i == 0 || i == -1) {
            i = -1;
        }
        if (this.W == i) {
            return;
        }
        this.W = i;
        R();
    }

    @Override // defpackage.o00
    public final void G(boolean z) {
        this.A = z;
        tu1 tu1Var = new tu1(U() ? cg6.d : this.z, -9223372036854775807L, -9223372036854775807L);
        if (O()) {
            this.x = tu1Var;
        } else {
            this.y = tu1Var;
        }
    }

    @Override // defpackage.o00
    public final void H(zw8 zw8Var) {
        this.t.f = zw8Var;
    }

    @Override // defpackage.o00
    public final void I(cj4 cj4Var) {
        this.p = cj4Var;
    }

    public final boolean J() throws n00 {
        ByteBuffer byteBuffer;
        if (!this.s.f()) {
            i(Long.MIN_VALUE);
            return this.M == null;
        }
        this.s.h();
        Q(Long.MIN_VALUE);
        return this.s.e() && ((byteBuffer = this.M) == null || !byteBuffer.hasRemaining());
    }

    public final tz K(jx2 jx2Var) {
        tz tzVar = new tz(jx2Var);
        tzVar.b = this.w;
        tzVar.d = this.c;
        tzVar.e = this.j;
        tzVar.f = this.k != 0;
        tzVar.c = this.V;
        tzVar.g = this.S;
        tzVar.i = this.X;
        tzVar.h = this.W;
        return new tz(tzVar);
    }

    public final long M() {
        if (!this.r.c()) {
            return this.E;
        }
        long j = this.D;
        long j2 = this.r.b;
        return ((j + j2) - 1) / j2;
    }

    public final boolean N() throws l00 {
        w00 w00VarH;
        ka4 ka4Var;
        mu1 mu1Var = this.m;
        if (((Exception) mu1Var.c) != null && (e0.get() > 0 || SystemClock.elapsedRealtime() < mu1Var.b)) {
            return false;
        }
        try {
            w00VarH = h((xz) this.r.e);
        } catch (l00 e) {
            int i = ((xz) this.r.e).f;
            while (true) {
                su1 su1Var = this.r;
                if (i <= 1000000) {
                    if (!((xz) su1Var.e).e) {
                        throw e;
                    }
                    this.Z = true;
                    throw e;
                }
                int i2 = i / 2;
                int i3 = su1Var.b;
                if (i3 == -1) {
                    i3 = 1;
                }
                int i4 = i2 % i3;
                int i5 = i4 != 0 ? (i3 - i4) + i2 : i2;
                wz wzVarA = ((xz) su1Var.e).a();
                wzVarA.f = i5;
                xz xzVar = new xz(wzVarA);
                try {
                    w00VarH = h(xzVar);
                    su1 su1Var2 = this.r;
                    this.r = new su1((jx2) su1Var2.c, (jx2) su1Var2.d, su1Var2.a, su1Var2.b, xzVar, (yz) su1Var2.f);
                    break;
                } catch (l00 e2) {
                    e.addSuppressed(e2);
                    i = i5;
                }
            }
        }
        this.v = w00VarH;
        qu1 qu1Var = new qu1(this, (xz) this.r.e);
        this.l = qu1Var;
        w00VarH.i.a(qu1Var);
        if (this.v.c()) {
            su1 su1Var3 = this.r;
            if (((xz) su1Var3.e).k) {
                w00 w00Var = this.v;
                jx2 jx2Var = (jx2) su1Var3.c;
                int i6 = jx2Var.J;
                int i7 = jx2Var.K;
                if (Build.VERSION.SDK_INT < 29) {
                    w00Var.getClass();
                } else {
                    w00Var.a.setOffloadDelayPadding(i6, i7);
                }
            }
        }
        wh6 wh6Var = this.o;
        if (wh6Var != null) {
            w00 w00Var2 = this.v;
            w00Var2.getClass();
            if (Build.VERSION.SDK_INT >= 31) {
                LogSessionId logSessionIdA = wh6Var.a();
                LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                if (!logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                    w00Var2.a.setLogSessionId(logSessionIdA);
                }
            }
        }
        if (O()) {
            this.v.a.setVolume(this.J);
        }
        this.U.getClass();
        AudioDeviceInfo audioDeviceInfo = this.V;
        if (audioDeviceInfo != null) {
            this.v.a.setPreferredDevice(audioDeviceInfo);
        }
        this.H = true;
        int audioSessionId = this.v.a.getAudioSessionId();
        boolean z = audioSessionId != this.S;
        this.S = audioSessionId;
        cj4 cj4Var = this.p;
        if (cj4Var != null) {
            xz xzVar2 = (xz) this.r.e;
            j00 j00Var = new j00(xzVar2.a, xzVar2.b);
            yq3 yq3Var = ((c95) cj4Var.X).M1;
            Handler handler = (Handler) yq3Var.Y;
            if (handler != null) {
                handler.post(new fb((Object) yq3Var, (Object) j00Var, (byte) 7));
            }
            if (z) {
                this.T = true;
                su1 su1Var4 = this.r;
                wz wzVarA2 = ((xz) su1Var4.e).a();
                int i8 = this.S;
                wzVarA2.h = i8;
                this.r = new su1((jx2) su1Var4.c, (jx2) su1Var4.d, su1Var4.a, su1Var4.b, new xz(wzVarA2), (yz) su1Var4.f);
                su1 su1Var5 = this.q;
                if (su1Var5 != null) {
                    wz wzVarA3 = ((xz) su1Var5.e).a();
                    i8 = this.S;
                    wzVarA3.h = i8;
                    this.q = new su1((jx2) su1Var5.c, (jx2) su1Var5.d, su1Var5.a, su1Var5.b, new xz(wzVarA3), (yz) su1Var5.f);
                }
                c95 c95Var = (c95) this.p.X;
                if (Build.VERSION.SDK_INT >= 35 && (ka4Var = c95Var.O1) != null) {
                    ka4Var.i0(i8);
                }
                yq3 yq3Var2 = c95Var.M1;
                Handler handler2 = (Handler) yq3Var2.Y;
                if (handler2 != null) {
                    handler2.post(new tl((Object) yq3Var2, i8, (byte) 2));
                }
            }
        }
        return true;
    }

    public final boolean O() {
        return this.v != null;
    }

    public final void P() throws IllegalStateException {
        if (this.O) {
            return;
        }
        this.O = true;
        if (this.v.c()) {
            this.P = false;
        }
        w00 w00Var = this.v;
        if (w00Var.j) {
            return;
        }
        w00Var.j = true;
        y00 y00Var = w00Var.e;
        long jB = w00Var.b();
        y00Var.w = y00Var.a();
        y00Var.b.getClass();
        y00Var.u = ao9.L(SystemClock.elapsedRealtime());
        y00Var.x = jB;
        w00Var.a.stop();
    }

    public final void Q(long j) throws n00 {
        i(j);
        if (this.M != null) {
            return;
        }
        if (!this.s.f()) {
            ByteBuffer byteBuffer = this.K;
            if (byteBuffer != null) {
                T(byteBuffer);
                i(j);
                return;
            }
            return;
        }
        while (!this.s.e()) {
            do {
                ByteBuffer byteBufferD = this.s.d();
                if (byteBufferD.hasRemaining()) {
                    T(byteBufferD);
                    i(j);
                } else {
                    ByteBuffer byteBuffer2 = this.K;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.s.i(this.K);
                    }
                }
            } while (this.M == null);
            return;
        }
    }

    public final void R() throws IllegalStateException {
        su1 su1Var = this.r;
        if (su1Var != null) {
            su1 su1Var2 = this.q;
            if (su1Var2 != null) {
                this.r = su1Var2;
                this.q = null;
                su1Var = su1Var2;
            }
            try {
                xz xzVarC = this.t.c(K((jx2) su1Var.d));
                su1 su1Var3 = this.r;
                this.r = new su1((jx2) su1Var3.c, (jx2) su1Var3.d, su1Var3.a, su1Var3.b, xzVarC, (yz) su1Var3.f);
            } catch (sz e) {
                throw new IllegalStateException(new k00(e, (jx2) this.r.c));
            }
        }
        flush();
    }

    public final void S() {
        if (O()) {
            w00 w00Var = this.v;
            cg6 cg6Var = this.z;
            AudioTrack audioTrack = w00Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(ao9.g(cg6Var.a, 0.1f, 8.0f)).setPitch(ao9.g(cg6Var.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                r55.q0("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            y00 y00Var = w00Var.e;
            y00Var.i = audioTrack.getPlaybackParams().getSpeed();
            y00Var.h.a(0);
            y00Var.k = 0L;
            y00Var.t = 0;
            y00Var.s = 0;
            y00Var.l = 0L;
            y00Var.y = -9223372036854775807L;
            y00Var.z = -9223372036854775807L;
            PlaybackParams playbackParams = this.v.a.getPlaybackParams();
            this.z = new cg6(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x022f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x005b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferOrder;
        int i;
        byte b;
        int i2;
        int i3;
        w02.L(this.M == null);
        if (byteBuffer.hasRemaining()) {
            if (this.r.c()) {
                int iN = (int) ao9.n(((xz) this.r.e).b, ao9.L(20L));
                long jM = M();
                long j = iN;
                if (jM < j) {
                    su1 su1Var = this.r;
                    int i4 = ((xz) su1Var.e).a;
                    int i5 = su1Var.b;
                    int i6 = (int) jM;
                    byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i6 < iN) {
                        if (i4 != 2) {
                            if (i4 == 3) {
                                i3 = (byteBuffer.get() & 255) << 24;
                            } else if (i4 == 4) {
                                float fG = ao9.g(byteBuffer.getFloat(), -1.0f, 1.0f);
                                i3 = (int) (fG < 0.0f ? (-fG) * (-2.1474836E9f) : fG * 2.1474836E9f);
                            } else if (i4 == 21) {
                                i = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b = byteBuffer.get();
                            } else if (i4 != 22) {
                                if (i4 == 268435456) {
                                    i = (byteBuffer.get() & 255) << 24;
                                    i2 = (byteBuffer.get() & 255) << 16;
                                } else if (i4 == 1342177280) {
                                    i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                    i2 = (byteBuffer.get() & 255) << 8;
                                } else if (i4 == 1610612736) {
                                    i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
                                    i2 = byteBuffer.get() & 255;
                                } else if (i4 != 1879048192) {
                                    w57.m();
                                    return;
                                } else {
                                    double dMax = Math.max(-1.0d, Math.min(byteBuffer.getDouble(), 1.0d));
                                    i3 = (int) (dMax < 0.0d ? (-dMax) * (-2.147483648E9d) : dMax * 2.147483647E9d);
                                }
                                i3 = i | i2;
                            } else {
                                i = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b = byteBuffer.get();
                            }
                            int i7 = (int) ((i3 * i6) / j);
                            if (i4 != 2) {
                                byteBufferOrder.put((byte) (i7 >> 16));
                                byteBufferOrder.put((byte) (i7 >> 24));
                            } else if (i4 == 3) {
                                byteBufferOrder.put((byte) (i7 >> 24));
                            } else if (i4 != 4) {
                                if (i4 == 21) {
                                    byteBufferOrder.put((byte) (i7 >> 8));
                                    byteBufferOrder.put((byte) (i7 >> 16));
                                    byteBufferOrder.put((byte) (i7 >> 24));
                                } else if (i4 == 22) {
                                    byteBufferOrder.put((byte) i7);
                                    byteBufferOrder.put((byte) (i7 >> 8));
                                    byteBufferOrder.put((byte) (i7 >> 16));
                                    byteBufferOrder.put((byte) (i7 >> 24));
                                } else if (i4 == 268435456) {
                                    byteBufferOrder.put((byte) (i7 >> 24));
                                    byteBufferOrder.put((byte) (i7 >> 16));
                                } else if (i4 == 1342177280) {
                                    byteBufferOrder.put((byte) (i7 >> 24));
                                    byteBufferOrder.put((byte) (i7 >> 16));
                                    byteBufferOrder.put((byte) (i7 >> 8));
                                } else if (i4 == 1610612736) {
                                    byteBufferOrder.put((byte) (i7 >> 24));
                                    byteBufferOrder.put((byte) (i7 >> 16));
                                    byteBufferOrder.put((byte) (i7 >> 8));
                                    byteBufferOrder.put((byte) i7);
                                } else if (i4 != 1879048192) {
                                    w57.m();
                                    return;
                                } else if (i7 < 0) {
                                    byteBufferOrder.putDouble((-i7) / (-2.147483648E9d));
                                } else {
                                    byteBufferOrder.putDouble(i7 / 2.147483647E9d);
                                }
                            } else if (i7 < 0) {
                                byteBufferOrder.putFloat((-i7) / (-2.1474836E9f));
                            } else {
                                byteBufferOrder.putFloat(i7 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() != iPosition + i5) {
                                i6++;
                                iPosition = byteBuffer.position();
                            }
                        } else {
                            i = (byteBuffer.get() & 255) << 16;
                            b = byteBuffer.get();
                        }
                        i2 = (b & 255) << 24;
                        i3 = i | i2;
                        int i72 = (int) ((i3 * i6) / j);
                        if (i4 != 2) {
                        }
                        if (byteBuffer.position() != iPosition + i5) {
                        }
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                }
            } else {
                byteBufferOrder = byteBuffer;
            }
            this.M = byteBufferOrder;
        }
    }

    public final boolean U() {
        su1 su1Var = this.r;
        return su1Var != null && ((xz) su1Var.e).j;
    }

    @Override // defpackage.o00
    public final void a() {
        this.t.d();
    }

    @Override // defpackage.o00
    public final void b(cg6 cg6Var) {
        if (U()) {
            this.z = cg6Var;
            S();
            return;
        }
        cg6 cg6Var2 = new cg6(ao9.g(cg6Var.a, 0.1f, 8.0f), ao9.g(cg6Var.b, 0.1f, 8.0f));
        this.z = cg6Var2;
        tu1 tu1Var = new tu1(cg6Var2, -9223372036854775807L, -9223372036854775807L);
        if (O()) {
            this.x = tu1Var;
        } else {
            this.y = tu1Var;
        }
    }

    @Override // defpackage.o00
    public final boolean c() {
        if (O()) {
            return this.N && !m();
        }
        return true;
    }

    @Override // defpackage.o00
    public final cg6 d() {
        return this.z;
    }

    @Override // defpackage.o00
    public final void e() throws IllegalStateException {
        this.Q = false;
        if (O()) {
            w00 w00Var = this.v;
            y00 y00Var = w00Var.e;
            y00Var.k = 0L;
            y00Var.t = 0;
            y00Var.s = 0;
            y00Var.l = 0L;
            y00Var.y = -9223372036854775807L;
            y00Var.z = -9223372036854775807L;
            if (y00Var.u == -9223372036854775807L) {
                y00Var.h.a(0);
            }
            y00Var.w = y00Var.a();
            if (!w00Var.j || w00Var.c()) {
                w00Var.a.pause();
            }
        }
    }

    @Override // defpackage.o00
    public final void f(float f) {
        if (this.J != f) {
            this.J = f;
            if (O()) {
                w00 w00Var = this.v;
                w00Var.a.setVolume(this.J);
            }
        }
    }

    @Override // defpackage.o00
    public final void flush() throws IllegalStateException {
        if (O()) {
            this.B = 0L;
            this.C = 0L;
            this.D = 0L;
            this.E = 0L;
            this.a0 = false;
            this.F = 0;
            this.y = new tu1(this.z, 0L, 0L);
            this.I = 0L;
            this.x = null;
            this.i.clear();
            this.K = null;
            this.L = 0;
            this.M = null;
            this.O = false;
            this.N = false;
            this.P = false;
            this.e.o = 0L;
            yz yzVar = (yz) this.r.f;
            this.s = yzVar;
            yzVar.b(a00.b);
            this.l = null;
            su1 su1Var = this.q;
            if (su1Var != null) {
                this.r = su1Var;
                this.q = null;
            }
            e0.incrementAndGet();
            w00 w00Var = this.v;
            if (w00Var.e.d.getPlayState() == 3) {
                w00Var.a.pause();
            }
            if (Build.VERSION.SDK_INT >= 29 && w00Var.c()) {
                eq eqVar = w00Var.h;
                eqVar.getClass();
                ((w00) eqVar.h0).a.unregisterStreamEventCallback((v00) eqVar.Z);
                ((Handler) eqVar.Y).removeCallbacksAndMessages(null);
            }
            aj0 aj0Var = w00Var.d;
            if (aj0Var != null) {
                AudioTrack audioTrack = (AudioTrack) aj0Var.X;
                s00 s00Var = (s00) aj0Var.h0;
                s00Var.getClass();
                audioTrack.removeOnRoutingChangedListener(s00Var);
                aj0Var.h0 = null;
                w00Var.d = null;
            }
            AudioTrack audioTrack2 = w00Var.a;
            mu2 mu2Var = w00Var.i;
            Handler handlerM = ao9.m(null);
            synchronized (w00.p) {
                try {
                    ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = w00.q;
                    byte b = 2;
                    if (scheduledExecutorServiceNewSingleThreadScheduledExecutor == null) {
                        scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new pg1("ExoPlayer:AudioTrackReleaseThread", (byte) 2));
                        w00.q = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                    }
                    w00.r++;
                    scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new g0(audioTrack2, handlerM, mu2Var, b), 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.v = null;
        }
        mu1 mu1Var = this.n;
        mu1Var.c = null;
        mu1Var.a = -9223372036854775807L;
        mu1Var.b = -9223372036854775807L;
        mu1 mu1Var2 = this.m;
        mu1Var2.c = null;
        mu1Var2.a = -9223372036854775807L;
        mu1Var2.b = -9223372036854775807L;
        this.b0 = 0L;
        this.c0 = 0L;
        Handler handler = this.d0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(long j) {
        cg6 cg6Var;
        boolean zU = U();
        boolean z = this.c;
        boolean z2 = false;
        eq eqVar = this.b;
        if (zU) {
            cg6Var = cg6.d;
        } else if (this.X || !this.r.c()) {
            cg6Var = cg6.d;
            this.z = cg6Var;
        } else {
            int i = ((jx2) this.r.c).I;
            if (!z || !ao9.D(i)) {
                cg6Var = this.z;
                rd8 rd8Var = (rd8) eqVar.h0;
                float f = cg6Var.a;
                w02.A(f > 0.0f);
                if (rd8Var.d != f) {
                    rd8Var.d = f;
                    rd8Var.j = true;
                }
                float f2 = cg6Var.b;
                w02.A(f2 > 0.0f);
                if (rd8Var.e != f2) {
                    rd8Var.e = f2;
                    rd8Var.j = true;
                }
            }
            this.z = cg6Var;
        }
        cg6 cg6Var2 = cg6Var;
        if (!this.X && this.r.c()) {
            int i2 = ((jx2) this.r.c).I;
            if (!z || !ao9.D(i2)) {
                z2 = this.A;
                ((t48) eqVar.Z).o = z2;
            }
        }
        this.A = z2;
        this.i.add(new tu1(cg6Var2, Math.max(0L, j), ao9.Q(((xz) this.r.e).b, M())));
        yz yzVar = (yz) this.r.f;
        this.s = yzVar;
        yzVar.b(a00.b);
        cj4 cj4Var = this.p;
        if (cj4Var != null) {
            boolean z3 = this.A;
            yq3 yq3Var = ((c95) cj4Var.X).M1;
            Handler handler = (Handler) yq3Var.Y;
            if (handler != null) {
                handler.post(new mx4(yq3Var, z3));
            }
        }
    }

    public final w00 h(xz xzVar) throws l00 {
        try {
            return this.t.a(xzVar);
        } catch (vz e) {
            l00 l00Var = new l00(xzVar.b, xzVar.c, xzVar.a, xzVar.f, (jx2) this.r.c, xzVar.e, e);
            cj4 cj4Var = this.p;
            if (cj4Var == null) {
                throw l00Var;
            }
            cj4Var.C(l00Var);
            throw l00Var;
        }
    }

    public final void i(long j) throws n00 {
        cj4 cj4Var;
        il2 il2Var;
        if (this.M == null) {
            return;
        }
        mu1 mu1Var = this.n;
        if (((Exception) mu1Var.c) != null && (e0.get() > 0 || SystemClock.elapsedRealtime() < mu1Var.b)) {
            return;
        }
        int iRemaining = this.M.remaining();
        try {
            boolean zD = this.v.d(this.L, j, this.M);
            this.Y = SystemClock.elapsedRealtime();
            mu1Var.c = null;
            mu1Var.a = -9223372036854775807L;
            mu1Var.b = -9223372036854775807L;
            if (this.v.c()) {
                if (this.E > 0) {
                    this.a0 = false;
                }
                if (this.Q && (cj4Var = this.p) != null && !zD && !this.a0 && (il2Var = ((c95) cj4Var.X).N0) != null) {
                    il2Var.a.X0 = true;
                }
            }
            if (this.r.c()) {
                this.D += iRemaining - this.M.remaining();
            }
            if (zD) {
                if (!this.r.c()) {
                    w02.L(this.M == this.K);
                    this.E = (this.F * this.L) + this.E;
                }
                this.M = null;
            }
        } catch (rz e) {
            boolean z = e.Y;
            if (z) {
                if (M() > 0) {
                    z = true;
                } else if (this.v.c()) {
                    if (((xz) this.r.e).e) {
                        this.Z = true;
                    }
                    z = true;
                }
            }
            n00 n00Var = new n00(e.X, (jx2) this.r.c, z);
            cj4 cj4Var2 = this.p;
            if (cj4Var2 != null) {
                cj4Var2.C(n00Var);
            }
            if (z) {
                throw n00Var;
            }
            mu1Var.a(n00Var);
        }
    }

    @Override // defpackage.o00
    public final void j() throws IllegalStateException {
        this.Q = true;
        if (O()) {
            w00 w00Var = this.v;
            y00 y00Var = w00Var.e;
            if (y00Var.u != -9223372036854775807L) {
                y00Var.b.getClass();
                y00Var.u = ao9.L(SystemClock.elapsedRealtime());
            }
            y00Var.j = ao9.Q(y00Var.e, y00Var.a());
            y00Var.h.a(0);
            if (!w00Var.j || w00Var.c()) {
                w00Var.a.play();
            }
        }
    }

    @Override // defpackage.o00
    public final boolean k(jx2 jx2Var) {
        return r(jx2Var) != 0;
    }

    @Override // defpackage.o00
    public final void l() throws IllegalStateException {
        if (!this.N && O() && J()) {
            P();
            this.N = true;
        }
    }

    @Override // defpackage.o00
    public final boolean m() {
        if (!O()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.v.c() && this.P) {
            return false;
        }
        long jM = M();
        long jA = this.v.a();
        w00 w00Var = this.v;
        w00Var.getClass();
        return jM > ao9.n(w00Var.a.getSampleRate(), jA);
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0123, code lost:
    
        if (r5 == 0) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0196  */
    @Override // defpackage.o00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(int i, long j, ByteBuffer byteBuffer) throws IllegalStateException, l00, n00 {
        boolean zO;
        long j2;
        long j3;
        su1 su1Var;
        long j4;
        cj4 cj4Var;
        ByteBuffer byteBuffer2 = this.K;
        w02.A(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.q == null) {
            zO = O();
            mu1 mu1Var = this.m;
            if (zO) {
                try {
                    if (N()) {
                        mu1Var.c = null;
                        mu1Var.a = -9223372036854775807L;
                        mu1Var.b = -9223372036854775807L;
                        if (this.H) {
                            this.I = Math.max(0L, j);
                            this.G = false;
                            this.H = false;
                            if (U()) {
                                S();
                            }
                            g(j);
                            if (this.Q) {
                                j();
                            }
                        }
                        if (this.K == null) {
                            w02.A(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
                            if (byteBuffer.hasRemaining()) {
                                if (!this.r.c() && this.F == 0) {
                                    int iL = L(((xz) this.r.e).a, byteBuffer);
                                    this.F = iL;
                                }
                                if (this.x == null) {
                                    long j5 = this.I;
                                    su1Var = this.r;
                                    if (su1Var.c()) {
                                        j2 = -9223372036854775807L;
                                        j3 = 0;
                                        j4 = this.C;
                                    } else {
                                        j2 = -9223372036854775807L;
                                        j3 = 0;
                                        j4 = this.B / this.r.a;
                                    }
                                    long jQ = ao9.Q(((jx2) su1Var.c).H, j4 - this.e.o) + j5;
                                    if (!this.G && Math.abs(jQ - j) > 200000) {
                                        cj4Var = this.p;
                                        if (cj4Var != null) {
                                            StringBuilder sbM = um2.m(jQ, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                                            sbM.append(j);
                                            cj4Var.C(new m00(sbM.toString()));
                                        }
                                        this.G = true;
                                    }
                                    if (this.G) {
                                        if (J()) {
                                            long j6 = j - jQ;
                                            this.I += j6;
                                            this.G = false;
                                            g(j);
                                            cj4 cj4Var2 = this.p;
                                            if (cj4Var2 != null && j6 != j3) {
                                                ((c95) cj4Var2.X).U1 = true;
                                            }
                                        }
                                    }
                                    if (this.r.c()) {
                                        this.C = (this.F * i) + this.C;
                                    } else {
                                        this.B += byteBuffer.remaining();
                                    }
                                    this.K = byteBuffer;
                                    this.L = i;
                                } else if (J()) {
                                    g(j);
                                    this.x = null;
                                    long j52 = this.I;
                                    su1Var = this.r;
                                    if (su1Var.c()) {
                                    }
                                    long jQ2 = ao9.Q(((jx2) su1Var.c).H, j4 - this.e.o) + j52;
                                    if (!this.G) {
                                        cj4Var = this.p;
                                        if (cj4Var != null) {
                                        }
                                        this.G = true;
                                    }
                                    if (this.G) {
                                    }
                                    if (this.r.c()) {
                                    }
                                    this.K = byteBuffer;
                                    this.L = i;
                                }
                            }
                            return true;
                        }
                        j2 = -9223372036854775807L;
                        j3 = 0;
                        Q(j);
                        if (!this.K.hasRemaining()) {
                            this.K = null;
                            this.L = 0;
                            return true;
                        }
                        w00 w00Var = this.v;
                        y00 y00Var = w00Var.e;
                        long jB = w00Var.b();
                        if (y00Var.v != j2 && jB > j3) {
                            y00Var.b.getClass();
                            if (SystemClock.elapsedRealtime() - y00Var.v >= 200) {
                                r55.p0("DefaultAudioSink", "Resetting stalled audio output");
                                flush();
                                return true;
                            }
                        }
                    }
                } catch (l00 e) {
                    if (e.X) {
                        throw e;
                    }
                    mu1Var.a(e);
                    return false;
                }
            }
        } else if (J()) {
            if (this.v != null) {
                xz xzVar = (xz) this.r.e;
                K((jx2) this.q.d);
                if (((xz) this.q.e).equals(xzVar)) {
                    this.r = this.q;
                    this.q = null;
                    w00 w00Var2 = this.v;
                    if (w00Var2 != null && w00Var2.c() && ((xz) this.r.e).k) {
                        w00 w00Var3 = this.v;
                        AudioTrack audioTrack = w00Var3.a;
                        int i2 = Build.VERSION.SDK_INT;
                        if (i2 >= 29 && audioTrack.getPlayState() == 3) {
                            audioTrack.setOffloadEndOfStream();
                            y00 y00Var2 = w00Var3.e;
                            y00Var2.A = true;
                            y00Var2.h.a.f = true;
                        }
                        w00 w00Var4 = this.v;
                        jx2 jx2Var = (jx2) this.r.c;
                        int i3 = jx2Var.J;
                        int i4 = jx2Var.K;
                        if (i2 < 29) {
                            w00Var4.getClass();
                        } else {
                            w00Var4.a.setOffloadDelayPadding(i3, i4);
                        }
                        this.a0 = true;
                    }
                } else {
                    P();
                    if (!m()) {
                        flush();
                    }
                }
                g(j);
                zO = O();
                mu1 mu1Var2 = this.m;
                if (zO) {
                }
            }
        }
        return false;
    }

    @Override // defpackage.o00
    public final void o(int i) throws IllegalStateException {
        if (this.T) {
            if (this.S != i) {
                return;
            } else {
                this.T = false;
            }
        }
        if (this.S != i) {
            this.S = i;
            this.R = i != 0;
            R();
        }
    }

    @Override // defpackage.o00
    public final long p() {
        if (!O()) {
            return -9223372036854775807L;
        }
        if (this.r.c()) {
            return ao9.Q(((xz) this.r.e).b, this.v.a.getBufferSizeInFrames());
        }
        long bufferSizeInFrames = this.v.a.getBufferSizeInFrames();
        int iJ = d6.J(((xz) this.r.e).a);
        w02.L(iJ != -2147483647);
        return ao9.S(bufferSizeInFrames, 1000000L, iJ, RoundingMode.DOWN);
    }

    @Override // defpackage.o00
    public final void q(int i, int i2) {
        su1 su1Var;
        w00 w00Var = this.v;
        if (w00Var == null || !w00Var.c() || (su1Var = this.r) == null || !((xz) su1Var.e).k) {
            return;
        }
        w00 w00Var2 = this.v;
        if (Build.VERSION.SDK_INT < 29) {
            w00Var2.getClass();
        } else {
            w00Var2.a.setOffloadDelayPadding(i, i2);
        }
    }

    @Override // defpackage.o00
    public final int r(jx2 jx2Var) {
        boolean z;
        int i = jx2Var.I;
        if (ao9.E(i)) {
            boolean z2 = this.c && ao9.D(i);
            if (!z2 || i == 4) {
                z = false;
            } else {
                ix2 ix2VarA = jx2Var.a();
                ix2VarA.H = 4;
                jx2Var = new jx2(ix2VarA);
                z = true;
            }
            if (!z2 && jx2Var.I != 2) {
                ix2 ix2VarA2 = jx2Var.a();
                ix2VarA2.H = 2;
                jx2Var = new jx2(ix2VarA2);
                z = true;
            }
        } else {
            z = false;
        }
        int i2 = this.t.b(K(jx2Var)).d;
        if (i2 != 1) {
            if (i2 != 2) {
                return 0;
            }
            if (!z) {
                return 2;
            }
        }
        return 1;
    }

    @Override // defpackage.o00
    public final void reset() throws IllegalStateException {
        flush();
        xt2 xt2VarListIterator = this.h.listIterator(0);
        while (xt2VarListIterator.hasNext()) {
            ((c00) xt2VarListIterator.next()).reset();
        }
        this.f.reset();
        this.g.reset();
        yz yzVar = this.s;
        if (yzVar != null) {
            yzVar.j();
        }
        this.Q = false;
        this.Z = false;
    }

    @Override // defpackage.o00
    public final qz s(jx2 jx2Var) {
        if (this.Z) {
            return qz.d;
        }
        uz uzVarB = this.t.b(K(jx2Var));
        pz pzVar = new pz();
        pzVar.a = uzVarB.a;
        pzVar.b = uzVarB.b;
        pzVar.c = uzVarB.c;
        return pzVar.a();
    }

    @Override // defpackage.o00
    public final void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.V = audioDeviceInfo;
        w00 w00Var = this.v;
        if (w00Var != null) {
            w00Var.a.setPreferredDevice(audioDeviceInfo);
        }
    }

    @Override // defpackage.o00
    public final void t(int i) {
        w02.L(Build.VERSION.SDK_INT >= 29);
        this.k = i;
    }

    @Override // defpackage.o00
    public final long u(boolean z) {
        ArrayDeque arrayDeque;
        long j;
        if (!O() || this.H) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.v.a(), ao9.Q(((xz) this.r.e).b, M()));
        while (true) {
            arrayDeque = this.i;
            if (arrayDeque.isEmpty() || jMin < ((tu1) arrayDeque.getFirst()).c) {
                break;
            }
            this.y = (tu1) arrayDeque.remove();
        }
        tu1 tu1Var = this.y;
        long jS = jMin - tu1Var.c;
        long jW = ao9.w(jS, tu1Var.a.a);
        boolean zIsEmpty = arrayDeque.isEmpty();
        eq eqVar = this.b;
        if (zIsEmpty) {
            rd8 rd8Var = (rd8) eqVar.h0;
            if (rd8Var.d()) {
                if (rd8Var.o >= 1024) {
                    long j2 = rd8Var.n;
                    rd8Var.k.getClass();
                    long jO = j2 - (r7.i.o() * (r7.j * r7.b));
                    int i = rd8Var.i.a;
                    int i2 = rd8Var.h.a;
                    long j3 = rd8Var.o;
                    jS = i == i2 ? ao9.S(jS, jO, j3, RoundingMode.DOWN) : ao9.S(jS, jO * i, j3 * i2, RoundingMode.DOWN);
                } else {
                    jS = (long) (rd8Var.d * jS);
                }
            }
            tu1 tu1Var2 = this.y;
            j = tu1Var2.b + jS;
            tu1Var2.d = jS - jW;
        } else {
            tu1 tu1Var3 = this.y;
            j = tu1Var3.b + jW + tu1Var3.d;
        }
        long j4 = ((t48) eqVar.Z).q;
        long jQ = ao9.Q(((xz) this.r.e).b, j4) + j;
        long j5 = this.b0;
        if (j4 > j5) {
            long jQ2 = ao9.Q(((xz) this.r.e).b, j4 - j5);
            this.b0 = j4;
            this.c0 += jQ2;
            Handler handler = this.d0;
            if (handler == null) {
                handler = new Handler(Looper.myLooper());
                this.d0 = handler;
            }
            handler.removeCallbacksAndMessages(null);
            this.d0.postDelayed(new x0((Object) this, (byte) 16), 100L);
        }
        return jQ;
    }

    @Override // defpackage.o00
    public final void v() throws IllegalStateException {
        if (this.X) {
            this.X = false;
            R();
        }
    }

    @Override // defpackage.o00
    public final void w(jx2 jx2Var, int[] iArr) throws k00 {
        yz yzVar;
        jx2 jx2Var2;
        int i;
        int iR;
        if (this.u == null && this.a != null) {
            pu1 pu1Var = new pu1(this);
            this.u = pu1Var;
            x00 x00Var = this.t;
            x00Var.f();
            mu2 mu2Var = x00Var.e;
            if (mu2Var == null) {
                mu2Var = new mu2(Thread.currentThread());
                x00Var.e = mu2Var;
            }
            mu2Var.a(pu1Var);
        }
        String str = jx2Var.o;
        int i2 = jx2Var.I;
        if ("audio/raw".equals(str)) {
            w02.A(ao9.E(i2));
            int iR2 = ao9.r(i2) * jx2Var.G;
            cm3 cm3Var = new cm3(4);
            cm3Var.d(this.h);
            if (this.c && ao9.D(i2)) {
                cm3Var.c(this.g);
            } else {
                cm3Var.c(this.f);
                c00[] c00VarArr = (c00[]) this.b.Y;
                int length = c00VarArr.length;
                m52.l(length, c00VarArr);
                cm3Var.e(length);
                System.arraycopy(c00VarArr, 0, cm3Var.a, cm3Var.b, length);
                cm3Var.b += length;
            }
            yzVar = new yz(cm3Var.f());
            if (yzVar.equals(this.s)) {
                yzVar = this.s;
            }
            int i3 = jx2Var.J;
            int i4 = jx2Var.K;
            gg9 gg9Var = this.e;
            gg9Var.i = i3;
            gg9Var.j = i4;
            this.d.i = iArr;
            try {
                zz zzVarA = yzVar.a(new zz(jx2Var));
                int i5 = zzVarA.b;
                int i6 = zzVarA.c;
                ix2 ix2VarA = jx2Var.a();
                ix2VarA.H = i6;
                ix2VarA.G = zzVarA.a;
                ix2VarA.F = i5;
                jx2Var2 = new jx2(ix2VarA);
                i = iR2;
                iR = ao9.r(i6) * i5;
            } catch (b00 e) {
                throw new k00(e, jx2Var);
            }
        } else {
            xt2 xt2Var = fm3.Y;
            yzVar = new yz(jd7.i0);
            jx2Var2 = jx2Var;
            i = -1;
            iR = -1;
        }
        yz yzVar2 = yzVar;
        tz tzVarK = K(jx2Var2);
        jx2 jx2Var3 = tzVarK.a;
        try {
            xz xzVarC = this.t.c(tzVarK);
            boolean z = xzVarC.e;
            if (xzVarC.a == 0) {
                throw new k00(jx2Var3, "Invalid output encoding (isOffload=" + z + ")");
            }
            if (xzVarC.c == 0) {
                throw new k00(jx2Var3, "Invalid output channel config (isOffload=" + z + ")");
            }
            this.Z = false;
            su1 su1Var = new su1(jx2Var, jx2Var2, i, iR, xzVarC, yzVar2);
            if (O()) {
                this.q = su1Var;
            } else {
                this.r = su1Var;
            }
        } catch (sz e2) {
            throw new k00(e2, jx2Var);
        }
    }

    @Override // defpackage.o00
    public final void x(ty tyVar) throws IllegalStateException {
        if (this.w.equals(tyVar)) {
            return;
        }
        this.w = tyVar;
        if (this.X) {
            return;
        }
        R();
    }

    @Override // defpackage.o00
    public final void z() {
        this.G = true;
    }
}
