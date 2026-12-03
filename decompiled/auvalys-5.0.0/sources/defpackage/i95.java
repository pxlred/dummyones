package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class i95 extends ha0 {
    public static final byte[] K1 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public final float A0;
    public rt1 A1;
    public final ut1 B0;
    public h95 B1;
    public final ut1 C0;
    public long C1;
    public final ut1 D0;
    public boolean D1;
    public final fb0 E0;
    public boolean E1;
    public final MediaCodec.BufferInfo F0;
    public boolean F1;
    public final ArrayDeque G0;
    public long G1;
    public final my5 H0;
    public z61 H1;
    public final AtomicInteger I0;
    public z61 I1;
    public jx2 J0;
    public qm3 J1;
    public jx2 K0;
    public ba2 L0;
    public ba2 M0;
    public il2 N0;
    public MediaCrypto O0;
    public float P0;
    public float Q0;
    public b95 R0;
    public jx2 S0;
    public MediaFormat T0;
    public boolean U0;
    public float V0;
    public ArrayDeque W0;
    public g95 X0;
    public f95 Y0;
    public boolean Z0;
    public boolean a1;
    public boolean b1;
    public boolean c1;
    public long d1;
    public boolean e1;
    public long f1;
    public int g1;
    public int h1;
    public ByteBuffer i1;
    public boolean j1;
    public boolean k1;
    public boolean l1;
    public boolean m1;
    public boolean n1;
    public byte o1;
    public byte p1;
    public byte q1;
    public boolean r1;
    public boolean s1;
    public boolean t1;
    public long u1;
    public boolean v1;
    public final Context w0;
    public boolean w1;
    public final a95 x0;
    public boolean x1;
    public final j95 y0;
    public boolean y1;
    public final boolean z0;
    public hk2 z1;

    public i95(Context context, int i, a95 a95Var, j95 j95Var, boolean z, float f) {
        super(i);
        this.w0 = context.getApplicationContext();
        this.x0 = a95Var;
        this.y0 = j95Var;
        this.z0 = z;
        this.A0 = f;
        this.I0 = new AtomicInteger();
        this.B0 = new ut1(0);
        this.C0 = new ut1(0);
        this.D0 = new ut1(2);
        fb0 fb0Var = new fb0(2);
        fb0Var.p0 = (byte) 32;
        this.E0 = fb0Var;
        this.F0 = new MediaCodec.BufferInfo();
        this.P0 = 1.0f;
        this.Q0 = 1.0f;
        this.G0 = new ArrayDeque();
        this.B1 = h95.g;
        fb0Var.g(0);
        fb0Var.i0.order(ByteOrder.nativeOrder());
        my5 my5Var = new my5((byte) 0);
        my5Var.h0 = c00.a;
        my5Var.Z = 0;
        my5Var.Y = 2;
        this.H0 = my5Var;
        this.V0 = -1.0f;
        this.o1 = (byte) 0;
        this.g1 = -1;
        this.h1 = -1;
        this.f1 = -9223372036854775807L;
        this.u1 = -9223372036854775807L;
        this.C1 = -9223372036854775807L;
        this.d1 = -9223372036854775807L;
        this.p1 = (byte) 0;
        this.q1 = (byte) 0;
        this.A1 = new rt1();
        this.F1 = false;
        this.G1 = 0L;
        int i2 = qm3.Z;
        this.J1 = qd7.n0;
        z61 z61Var = z61.b;
        this.H1 = z61Var;
        this.I1 = z61Var;
    }

    public abstract int A0(j95 j95Var, jx2 jx2Var);

    public final boolean B0(jx2 jx2Var) throws hk2 {
        if (this.R0 != null && this.q1 != 3 && this.l0 != 0) {
            float f = this.Q0;
            jx2Var.getClass();
            jx2[] jx2VarArr = this.n0;
            jx2VarArr.getClass();
            float fQ = Q(f, jx2Var, jx2VarArr);
            float f2 = this.V0;
            if (f2 != fQ) {
                if (fQ == -1.0f) {
                    if (this.r1) {
                        this.p1 = (byte) 1;
                        this.q1 = (byte) 3;
                        return false;
                    }
                    o0();
                    Y();
                    return false;
                }
                if (f2 != -1.0f || fQ > this.A0) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fQ);
                    b95 b95Var = this.R0;
                    b95Var.getClass();
                    b95Var.f(bundle);
                    this.V0 = fQ;
                }
            }
        }
        return true;
    }

    @Override // defpackage.ha0
    public void C(float f, float f2) throws hk2 {
        this.P0 = f;
        this.Q0 = f2;
        B0(this.S0);
    }

    public final void C0() throws MediaCryptoException, hk2 {
        ba2 ba2Var = this.M0;
        ba2Var.getClass();
        wy2 wy2VarH = ba2Var.h();
        if (wy2VarH != null) {
            try {
                MediaCrypto mediaCrypto = this.O0;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(wy2VarH.b);
            } catch (MediaCryptoException e) {
                throw e(e, this.J0, false, 6006);
            }
        }
        t0(this.M0);
        this.p1 = (byte) 0;
        this.q1 = (byte) 0;
    }

    @Override // defpackage.ha0
    public final int D(jx2 jx2Var) throws hk2 {
        try {
            return A0(this.y0, jx2Var);
        } catch (m95 e) {
            throw this.e(e, jx2Var, false, 4002);
        }
    }

    public final void D0(long j) {
        jx2 jx2Var = (jx2) this.B1.d.n(j);
        if (jx2Var == null && this.D1 && this.T0 != null) {
            jx2Var = (jx2) this.B1.d.m();
        }
        if (jx2Var != null) {
            this.K0 = jx2Var;
        } else if (!this.U0 || (jx2Var = this.K0) == null) {
            return;
        }
        g0(jx2Var, this.T0);
        this.U0 = false;
        this.D1 = false;
    }

    @Override // defpackage.ha0
    public final int E() {
        return 8;
    }

    public final void G(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Map.Entry entry : this.H1.a.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    mediaFormat.setString(str, null);
                } else if (value instanceof Integer) {
                    mediaFormat.setInteger(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    mediaFormat.setLong(str, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    mediaFormat.setFloat(str, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    mediaFormat.setString(str, (String) value);
                } else if (value instanceof ByteBuffer) {
                    mediaFormat.setByteBuffer(str, (ByteBuffer) value);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H(long j, long j2) throws MediaCryptoException, hk2 {
        fb0 fb0Var;
        fb0 fb0Var2;
        int length;
        ByteBuffer byteBuffer;
        w02.L(!this.w1);
        fb0 fb0Var3 = this.E0;
        if (fb0Var3.j()) {
            ByteBuffer byteBuffer2 = fb0Var3.i0;
            int i = this.h1;
            int i2 = fb0Var3.o0;
            long j3 = fb0Var3.k0;
            boolean zX = X(this.p0, fb0Var3.n0);
            boolean zC = fb0Var3.c(4);
            jx2 jx2Var = this.K0;
            jx2Var.getClass();
            fb0Var = fb0Var3;
            if (!m0(j, j2, null, byteBuffer2, i, 0, i2, j3, zX, zC, jx2Var)) {
                return false;
            }
            i0(fb0Var.n0);
            fb0Var.d();
        } else {
            fb0Var = fb0Var3;
        }
        if (this.v1) {
            this.w1 = true;
            return false;
        }
        boolean z = this.l1;
        ut1 ut1Var = this.D0;
        if (z) {
            w02.L(fb0Var.i(ut1Var));
            this.l1 = false;
        }
        if (this.m1) {
            if (fb0Var.j()) {
                return true;
            }
            this.k1 = false;
            q0();
            this.m1 = false;
            Y();
            if (!this.k1) {
                return false;
            }
        }
        w02.L(!this.v1);
        yq3 yq3Var = this.Z;
        yq3Var.O();
        ut1Var.d();
        do {
            ut1Var.d();
            int iY = y(yq3Var, ut1Var, 0);
            if (iY == -5) {
                f0(yq3Var);
                break;
            }
            if (iY != -4) {
                if (iY != -3) {
                    w57.m();
                    return false;
                }
                if (j()) {
                    T().f = this.u1;
                }
            } else {
                if (ut1Var.c(4)) {
                    this.v1 = true;
                    T().f = this.u1;
                    break;
                }
                this.u1 = Math.max(this.u1, ut1Var.k0);
                if (j() || this.C0.c(536870912)) {
                    T().f = this.u1;
                }
                byte[] bArr = null;
                if (this.x1) {
                    jx2 jx2Var2 = this.J0;
                    jx2Var2.getClass();
                    this.K0 = jx2Var2;
                    if (Objects.equals(jx2Var2.o, "audio/opus") && !this.K0.r.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.K0.r.get(0);
                        int i3 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                        ix2 ix2VarA = this.K0.a();
                        ix2VarA.I = i3;
                        this.K0 = new jx2(ix2VarA);
                    }
                    g0(this.K0, null);
                    this.x1 = false;
                }
                ut1Var.h();
                jx2 jx2Var3 = this.K0;
                if (jx2Var3 == null || !Objects.equals(jx2Var3.o, "audio/opus")) {
                    fb0Var2 = fb0Var;
                    if (!fb0Var2.j()) {
                        long j4 = this.p0;
                        fb0Var = fb0Var2;
                        if (X(j4, fb0Var.n0) != X(j4, ut1Var.k0)) {
                            break;
                        }
                    } else {
                        fb0Var = fb0Var2;
                    }
                } else {
                    if (ut1Var.c(268435456)) {
                        ut1Var.Z = this.K0;
                        V(ut1Var);
                    }
                    if (this.p0 - ut1Var.k0 <= 80000) {
                        List list = this.K0.r;
                        ut1Var.i0.getClass();
                        if (ut1Var.i0.limit() - ut1Var.i0.position() != 0) {
                            my5 my5Var = this.H0;
                            if (my5Var.Y == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(0);
                            }
                            ByteBuffer byteBuffer3 = ut1Var.i0;
                            int iPosition = byteBuffer3.position();
                            int iLimit = byteBuffer3.limit();
                            int i4 = iLimit - iPosition;
                            int i5 = (i4 + 255) / 255;
                            int i6 = i5 + 27 + i4;
                            if (my5Var.Y == 2) {
                                length = bArr != null ? bArr.length + 28 : 47;
                                i6 = length + 44 + i6;
                            } else {
                                length = 0;
                            }
                            if (((ByteBuffer) my5Var.h0).capacity() < i6) {
                                my5Var.h0 = ByteBuffer.allocate(i6).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                ((ByteBuffer) my5Var.h0).clear();
                            }
                            ByteBuffer byteBuffer4 = (ByteBuffer) my5Var.h0;
                            if (my5Var.Y == 2) {
                                if (bArr != null) {
                                    my5.s(byteBuffer4, 0L, 0, 1, true);
                                    byteBuffer = byteBuffer4;
                                    fb0Var2 = fb0Var;
                                    byteBuffer.put(ut8.h(bArr.length));
                                    byteBuffer.put(bArr);
                                    byteBuffer.putInt(22, ao9.l(byteBuffer.arrayOffset(), bArr.length + 28, 0, byteBuffer.array()));
                                    byteBuffer.position(bArr.length + 28);
                                } else {
                                    fb0Var2 = fb0Var;
                                    byteBuffer = byteBuffer4;
                                    byteBuffer.put(my5.i0);
                                }
                                byteBuffer.put(my5.j0);
                            } else {
                                fb0Var2 = fb0Var;
                                byteBuffer = byteBuffer4;
                            }
                            int I = my5Var.Z + ((int) ((a52.I(byteBuffer3.get(0), byteBuffer3.limit() > 1 ? byteBuffer3.get(1) : (byte) 0) * 48000) / 1000000));
                            my5Var.Z = I;
                            my5.s(byteBuffer, I, my5Var.Y, i5, false);
                            for (int i7 = 0; i7 < i5; i7++) {
                                if (i4 >= 255) {
                                    byteBuffer.put((byte) -1);
                                    i4 -= 255;
                                } else {
                                    byteBuffer.put((byte) i4);
                                    i4 = 0;
                                }
                            }
                            while (iPosition < iLimit) {
                                byteBuffer.put(byteBuffer3.get(iPosition));
                                iPosition++;
                            }
                            byteBuffer3.position(byteBuffer3.limit());
                            byteBuffer.flip();
                            if (my5Var.Y == 2) {
                                byteBuffer.putInt(length + 66, ao9.l(byteBuffer.arrayOffset() + length + 44, byteBuffer.limit() - byteBuffer.position(), 0, byteBuffer.array()));
                            } else {
                                byteBuffer.putInt(22, ao9.l(byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position(), 0, byteBuffer.array()));
                            }
                            my5Var.Y++;
                            my5Var.h0 = byteBuffer;
                            ut1Var.d();
                            ut1Var.g(((ByteBuffer) my5Var.h0).remaining());
                            ut1Var.i0.put((ByteBuffer) my5Var.h0);
                            ut1Var.h();
                        }
                        if (!fb0Var2.j()) {
                        }
                    }
                }
            }
        } while (fb0Var.i(ut1Var));
        this.l1 = true;
        if (fb0Var.j()) {
            fb0Var.h();
        }
        return fb0Var.j() || this.v1 || this.m1;
    }

    public abstract xt1 I(f95 f95Var, jx2 jx2Var, jx2 jx2Var2, boolean z);

    public e95 J(IllegalStateException illegalStateException, f95 f95Var) {
        return new e95(illegalStateException, f95Var);
    }

    public final boolean K() throws MediaCryptoException, hk2 {
        if (!this.r1) {
            C0();
            return true;
        }
        this.p1 = (byte) 1;
        this.q1 = (byte) 2;
        return true;
    }

    public final boolean L(long j, long j2) throws MediaCryptoException, hk2 {
        b95 b95Var = this.R0;
        b95Var.getClass();
        int i = this.h1;
        MediaCodec.BufferInfo bufferInfo = this.F0;
        if (i < 0) {
            int iR = b95Var.r(bufferInfo);
            if (iR < 0) {
                if (iR != -2) {
                    if (this.c1 && (this.v1 || this.p1 == 2)) {
                        l0();
                    }
                    long j3 = this.d1;
                    if (j3 != -9223372036854775807L) {
                        long j4 = j3 + 100;
                        this.k0.getClass();
                        if (j4 < System.currentTimeMillis()) {
                            l0();
                            return false;
                        }
                    }
                    return false;
                }
                this.t1 = true;
                b95 b95Var2 = this.R0;
                b95Var2.getClass();
                MediaFormat mediaFormatD = b95Var2.d();
                if (Build.VERSION.SDK_INT >= 29 && !this.J1.isEmpty()) {
                    qm3<String> qm3Var = this.J1;
                    z61 z61Var = z61.b;
                    HashMap map = new HashMap();
                    for (String str : qm3Var) {
                        if (mediaFormatD.containsKey(str)) {
                            int valueTypeForKey = mediaFormatD.getValueTypeForKey(str);
                            if (valueTypeForKey == 1) {
                                map.put(str, Integer.valueOf(mediaFormatD.getInteger(str)));
                            } else if (valueTypeForKey == 2) {
                                map.put(str, Long.valueOf(mediaFormatD.getLong(str)));
                            } else if (valueTypeForKey == 3) {
                                map.put(str, Float.valueOf(mediaFormatD.getFloat(str)));
                            } else if (valueTypeForKey == 4) {
                                map.put(str, mediaFormatD.getString(str));
                            } else if (valueTypeForKey == 5) {
                                ByteBuffer byteBuffer = mediaFormatD.getByteBuffer(str);
                                if (byteBuffer == null) {
                                    map.put(str, null);
                                } else {
                                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
                                    byteBufferAllocate.put(byteBuffer.duplicate());
                                    byteBufferAllocate.flip();
                                    map.put(str, byteBufferAllocate);
                                }
                            }
                        }
                    }
                    z61 z61Var2 = new z61(map);
                    if (!z61Var2.equals(this.I1)) {
                        this.I1 = z61Var2;
                        d0(z61Var2);
                    }
                }
                this.T0 = mediaFormatD;
                this.U0 = true;
                return true;
            }
            bufferInfo.presentationTimeUs -= this.G1;
            if (this.b1) {
                this.b1 = false;
                b95Var.j(iR);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                l0();
                return false;
            }
            this.h1 = iR;
            ByteBuffer byteBufferX = b95Var.x(iR);
            this.i1 = byteBufferX;
            if (byteBufferX != null) {
                byteBufferX.position(bufferInfo.offset);
                this.i1.limit(bufferInfo.offset + bufferInfo.size);
            }
            D0(bufferInfo.presentationTimeUs);
        }
        boolean z = this.F1 || bufferInfo.presentationTimeUs < this.p0;
        long j5 = this.B1.f;
        boolean z2 = j5 != -9223372036854775807L && j5 <= bufferInfo.presentationTimeUs;
        this.j1 = z2;
        ByteBuffer byteBuffer2 = this.i1;
        int i2 = this.h1;
        int i3 = bufferInfo.flags;
        long j6 = bufferInfo.presentationTimeUs;
        jx2 jx2Var = this.K0;
        jx2Var.getClass();
        if (!m0(j, j2, b95Var, byteBuffer2, i2, i3, 1, j6, z, z2, jx2Var)) {
            return false;
        }
        i0(bufferInfo.presentationTimeUs);
        boolean z3 = (bufferInfo.flags & 4) != 0;
        if (!z3 && this.s1 && this.j1) {
            this.k0.getClass();
            this.d1 = System.currentTimeMillis();
        }
        this.h1 = -1;
        this.i1 = null;
        if (!z3) {
            return true;
        }
        l0();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M() throws MediaCryptoException, p32, hk2 {
        ut1 ut1Var = this.C0;
        eq1 eq1Var = ut1Var.h0;
        b95 b95Var = this.R0;
        if (b95Var != null && this.p1 != 2 && !this.v1) {
            if (this.g1 < 0) {
                int iP = b95Var.p();
                this.g1 = iP;
                if (iP >= 0) {
                    ut1Var.i0 = b95Var.v(iP);
                    ut1Var.d();
                    if (this.p1 != 1) {
                        if (!this.c1) {
                            this.s1 = true;
                            b95Var.h(this.g1, 0, 4, 0L);
                            this.g1 = -1;
                            ut1Var.i0 = null;
                        }
                        this.p1 = (byte) 2;
                        return false;
                    }
                    if (this.a1) {
                        this.a1 = false;
                        ByteBuffer byteBuffer = ut1Var.i0;
                        byteBuffer.getClass();
                        byteBuffer.put(K1);
                        b95Var.h(this.g1, 38, 0, 0L);
                        this.g1 = -1;
                        ut1Var.i0 = null;
                        this.r1 = true;
                        return true;
                    }
                    if (this.o1 == 1) {
                        int i = 0;
                        while (true) {
                            jx2 jx2Var = this.S0;
                            jx2Var.getClass();
                            if (i >= jx2Var.r.size()) {
                                break;
                            }
                            byte[] bArr = (byte[]) this.S0.r.get(i);
                            ByteBuffer byteBuffer2 = ut1Var.i0;
                            byteBuffer2.getClass();
                            byteBuffer2.put(bArr);
                            i++;
                        }
                        this.o1 = (byte) 2;
                    }
                    ByteBuffer byteBuffer3 = ut1Var.i0;
                    byteBuffer3.getClass();
                    int iPosition = byteBuffer3.position();
                    yq3 yq3Var = this.Z;
                    yq3Var.O();
                    try {
                        b95Var.l(new vp2((Object) this, (Object) yq3Var, (byte) 9));
                        int i2 = this.I0.get();
                        if (i2 == -3) {
                            if (j()) {
                                T().f = this.u1;
                                return false;
                            }
                        } else {
                            if (i2 == -5) {
                                if (this.o1 == 2) {
                                    ut1Var.d();
                                    this.o1 = (byte) 1;
                                }
                                f0(yq3Var);
                                return true;
                            }
                            if (!ut1Var.c(4)) {
                                if (this.r1 || ut1Var.c(1)) {
                                    long j = ut1Var.k0;
                                    if (!v0(ut1Var)) {
                                        boolean zC = ut1Var.c(1073741824);
                                        if (zC && iPosition != 0) {
                                            int[] iArr = eq1Var.d;
                                            if (iArr == null) {
                                                iArr = new int[1];
                                                eq1Var.d = iArr;
                                                eq1Var.i.numBytesOfClearData = iArr;
                                            }
                                            iArr[0] = iArr[0] + iPosition;
                                        }
                                        if (this.x1) {
                                            h95 h95VarT = T();
                                            n86 n86Var = h95VarT.d;
                                            jx2 jx2Var2 = this.J0;
                                            jx2Var2.getClass();
                                            n86Var.a(j, jx2Var2);
                                            h95VarT.e = true;
                                            this.x1 = false;
                                        }
                                        this.u1 = Math.max(this.u1, j);
                                        if (j() || ut1Var.c(536870912)) {
                                            T().f = this.u1;
                                        }
                                        ut1Var.h();
                                        if (ut1Var.c(268435456)) {
                                            V(ut1Var);
                                        }
                                        if (this.F1) {
                                            long j2 = this.u1;
                                            if (j <= j2) {
                                                this.G1 = (j2 - j) + 1 + this.G1;
                                            }
                                            this.u1 = j;
                                            this.F1 = false;
                                        }
                                        k0(ut1Var);
                                        int iP2 = P(ut1Var);
                                        long j3 = this.G1 + j;
                                        int i3 = this.g1;
                                        if (zC) {
                                            b95Var.g(i3, eq1Var, j3, iP2);
                                        } else {
                                            ByteBuffer byteBuffer4 = ut1Var.i0;
                                            byteBuffer4.getClass();
                                            b95Var.h(i3, byteBuffer4.limit(), iP2, j3);
                                        }
                                        this.g1 = -1;
                                        ut1Var.i0 = null;
                                        this.r1 = true;
                                        this.o1 = (byte) 0;
                                        this.A1.c++;
                                        return true;
                                    }
                                } else {
                                    ut1Var.d();
                                    if (this.o1 == 2) {
                                        this.o1 = (byte) 1;
                                        return true;
                                    }
                                }
                                return true;
                            }
                            T().f = this.u1;
                            if (this.o1 == 2) {
                                ut1Var.d();
                                this.o1 = (byte) 1;
                            }
                            this.v1 = true;
                            if (!this.r1) {
                                l0();
                                return false;
                            }
                            if (!this.c1) {
                                this.s1 = true;
                                b95Var.h(this.g1, 0, 4, 0L);
                                this.g1 = -1;
                                ut1Var.i0 = null;
                                return false;
                            }
                        }
                    } catch (tt1 e) {
                        b0(e);
                        n0(0);
                        N();
                        return true;
                    }
                }
            } else if (this.p1 != 1) {
            }
        }
        return false;
    }

    public final void N() {
        try {
            b95 b95Var = this.R0;
            b95Var.getClass();
            b95Var.flush();
        } finally {
            r0();
        }
    }

    public final List O(boolean z) {
        jx2 jx2Var = this.J0;
        jx2Var.getClass();
        j95 j95Var = this.y0;
        ArrayList arrayListR = R(j95Var, jx2Var, z);
        if (!arrayListR.isEmpty() || !z) {
            return arrayListR;
        }
        ArrayList arrayListR2 = R(j95Var, jx2Var, false);
        if (!arrayListR2.isEmpty()) {
            r55.p0("MediaCodecRenderer", "Drm session requires secure decoder for " + jx2Var.o + ", but no secure decoder available. Trying to proceed with " + arrayListR2 + ".");
        }
        return arrayListR2;
    }

    public int P(ut1 ut1Var) {
        return 0;
    }

    public float Q(float f, jx2 jx2Var, jx2[] jx2VarArr) {
        int iMax = -1;
        for (jx2 jx2Var2 : jx2VarArr) {
            int i = jx2Var2.H;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    public abstract ArrayList R(j95 j95Var, jx2 jx2Var, boolean z);

    public long S(long j, long j2, boolean z) {
        return super.g(j, j2);
    }

    public final h95 T() {
        ArrayDeque arrayDeque = this.G0;
        return !arrayDeque.isEmpty() ? (h95) arrayDeque.getLast() : this.B1;
    }

    public abstract w30 U(f95 f95Var, jx2 jx2Var, MediaCrypto mediaCrypto, float f);

    public abstract void V(ut1 ut1Var);

    public final void W(f95 f95Var, MediaCrypto mediaCrypto) {
        this.Y0 = f95Var;
        jx2 jx2Var = this.J0;
        jx2Var.getClass();
        String str = f95Var.a;
        float f = this.Q0;
        jx2[] jx2VarArr = this.n0;
        jx2VarArr.getClass();
        float fQ = Q(f, jx2Var, jx2VarArr);
        if (fQ <= this.A0) {
            fQ = -1.0f;
        }
        this.k0.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        w30 w30VarU = U(f95Var, jx2Var, mediaCrypto, fQ);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            wh6 wh6Var = this.j0;
            wh6Var.getClass();
            LogSessionId logSessionIdA = wh6Var.a();
            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
            if (!logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                ((MediaFormat) w30VarU.b).setString("log-session-id", logSessionIdA.getStringId());
            }
        }
        try {
            Trace.beginSection("createCodec:" + str);
            b95 b95VarD = this.x0.d(w30VarU);
            this.R0 = b95VarD;
            this.e1 = b95VarD.k(new cj4(this));
            Trace.endSection();
            this.k0.getClass();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!f95Var.e(this.w0, jx2Var)) {
                String strD = jx2.d(jx2Var);
                Locale locale = Locale.US;
                r55.p0("MediaCodecRenderer", u06.o("Format exceeds selected codec's capabilities [", strD, ", ", str, "]"));
            }
            this.V0 = fQ;
            this.S0 = jx2Var;
            boolean z = false;
            this.Z0 = i == 29 && "c2.android.aac.decoder".equals(str);
            String str2 = f95Var.a;
            if ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str2) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str2) || "OMX.bcm.vdec.avc.tunnel".equals(str2) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str2) || "OMX.bcm.vdec.hevc.tunnel".equals(str2) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str2))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && f95Var.f)) {
                z = true;
            }
            this.c1 = z;
            this.R0.getClass();
            if (this.l0 == 2) {
                this.k0.getClass();
                this.f1 = SystemClock.elapsedRealtime() + 1000;
            }
            this.A1.a++;
            long j = jElapsedRealtime2 - jElapsedRealtime;
            if (i >= 31 && !this.J1.isEmpty()) {
                b95 b95Var = this.R0;
                b95Var.getClass();
                b95Var.A(new ArrayList(this.J1));
            }
            c0(jElapsedRealtime2, j, str);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean X(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        jx2 jx2Var = this.K0;
        return jx2Var == null || !Objects.equals(jx2Var.o, "audio/opus") || j - j2 > 80000;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y() throws hk2 {
        jx2 jx2Var;
        ba2 ba2Var;
        if (this.R0 != null || this.k1 || (jx2Var = this.J0) == null) {
            return;
        }
        String str = jx2Var.o;
        boolean z = true;
        if (this.M0 == null && z0(jx2Var)) {
            this.k1 = false;
            q0();
            boolean zEquals = "audio/mp4a-latm".equals(str);
            fb0 fb0Var = this.E0;
            if (zEquals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                fb0Var.p0 = (byte) 32;
            } else {
                fb0Var.p0 = (byte) 1;
            }
            this.k1 = true;
            return;
        }
        t0(this.M0);
        if (this.L0 == null) {
            try {
                ba2Var = this.L0;
                if (ba2Var == null && (ba2Var.e() == 3 || this.L0.e() == 4)) {
                    ba2 ba2Var2 = this.L0;
                    str.getClass();
                    if (ba2Var2.f(str)) {
                    }
                    Z(this.O0, z);
                } else {
                    z = false;
                    Z(this.O0, z);
                }
            } catch (g95 e) {
                throw e(e, jx2Var, false, 4001);
            }
        } else {
            w02.L(this.O0 == null);
            ba2 ba2Var3 = this.L0;
            wy2 wy2VarH = ba2Var3.h();
            if (!wy2.c || wy2VarH == null) {
                if (wy2VarH != null) {
                    try {
                        this.O0 = new MediaCrypto(wy2VarH.a, wy2VarH.b);
                    } catch (MediaCryptoException e2) {
                        throw e(e2, this.J0, false, 6006);
                    }
                } else if (ba2Var3.g() != null) {
                }
                ba2Var = this.L0;
                if (ba2Var == null) {
                    z = false;
                    Z(this.O0, z);
                }
            } else {
                int iE = ba2Var3.e();
                if (iE == 1) {
                    aa2 aa2VarG = ba2Var3.g();
                    aa2VarG.getClass();
                    throw e(aa2VarG, this.J0, false, aa2VarG.X);
                }
                if (iE == 4) {
                }
            }
        }
        MediaCrypto mediaCrypto = this.O0;
        if (mediaCrypto == null || this.R0 != null) {
            return;
        }
        mediaCrypto.release();
        this.O0 = null;
    }

    public final void Z(MediaCrypto mediaCrypto, boolean z) throws g95 {
        jx2 jx2Var = this.J0;
        jx2Var.getClass();
        if (this.W0 == null) {
            try {
                List listO = O(z);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.W0 = arrayDeque;
                if (this.z0) {
                    arrayDeque.addAll(listO);
                } else {
                    ArrayList arrayList = (ArrayList) listO;
                    if (!arrayList.isEmpty()) {
                        this.W0.add((f95) arrayList.get(0));
                    }
                }
                this.X0 = null;
            } catch (m95 e) {
                throw new g95(jx2Var, e, z, -49998);
            }
        }
        if (this.W0.isEmpty()) {
            throw new g95(jx2Var, null, z, -49999);
        }
        ArrayDeque arrayDeque2 = this.W0;
        arrayDeque2.getClass();
        while (this.R0 == null) {
            f95 f95Var = (f95) arrayDeque2.peekFirst();
            f95Var.getClass();
            if (!a0(jx2Var) || !x0(f95Var)) {
                return;
            }
            try {
                W(f95Var, mediaCrypto);
            } catch (Exception e2) {
                r55.q0("MediaCodecRenderer", "Failed to initialize decoder: " + f95Var, e2);
                arrayDeque2.removeFirst();
                g95 g95Var = new g95("Decoder init failed: " + f95Var.a + ", " + jx2Var, e2, jx2Var.o, z, f95Var, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                b0(g95Var);
                g95 g95Var2 = this.X0;
                if (g95Var2 == null) {
                    this.X0 = g95Var;
                } else {
                    this.X0 = new g95(g95Var2.getMessage(), g95Var2.getCause(), g95Var2.X, g95Var2.Y, g95Var2.Z, g95Var2.h0);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.X0;
                }
            }
        }
        this.W0 = null;
    }

    @Override // defpackage.ha0, defpackage.mi6
    public void a(int i, Object obj) {
        int i2;
        if (i == 11) {
            il2 il2Var = (il2) obj;
            il2Var.getClass();
            this.N0 = il2Var;
            return;
        }
        if (i != 21) {
            if (i == 22 && (i2 = Build.VERSION.SDK_INT) >= 29) {
                obj.getClass();
                qm3 qm3Var = (qm3) obj;
                if (this.J1.equals(qm3Var)) {
                    return;
                }
                if (i2 >= 31) {
                    HashSet hashSet = new HashSet(qm3Var);
                    HashSet hashSet2 = new HashSet();
                    jj9 it = this.J1.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (!hashSet.remove(str)) {
                            hashSet2.add(str);
                        }
                    }
                    b95 b95Var = this.R0;
                    if (b95Var != null) {
                        if (!hashSet2.isEmpty()) {
                            b95Var.D(new ArrayList(hashSet2));
                        }
                        if (!hashSet.isEmpty()) {
                            b95Var.A(new ArrayList(hashSet));
                        }
                    }
                }
                this.J1 = qm3Var;
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            z61 z61Var = (z61) obj;
            this.H1 = z61Var;
            b95 b95Var2 = this.R0;
            if (b95Var2 != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry entry : z61Var.a.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        if (value instanceof Integer) {
                            bundle.putInt(str2, ((Integer) value).intValue());
                        } else if (value instanceof Long) {
                            bundle.putLong(str2, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            bundle.putFloat(str2, ((Float) value).floatValue());
                        } else if (value instanceof String) {
                            bundle.putString(str2, (String) value);
                        } else if (value instanceof ByteBuffer) {
                            ByteBuffer byteBuffer = (ByteBuffer) value;
                            byte[] bArr = new byte[byteBuffer.remaining()];
                            byteBuffer.duplicate().get(bArr);
                            bundle.putByteArray(str2, bArr);
                        }
                    }
                }
                b95Var2.f(bundle);
            }
        }
    }

    public boolean a0(jx2 jx2Var) {
        return true;
    }

    public abstract void b0(Exception exc);

    public abstract void c0(long j, long j2, String str);

    public abstract void d0(z61 z61Var);

    public abstract void e0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:82:0x011b, code lost:
    
        if (r4.f(r2) != false) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xt1 f0(yq3 yq3Var) throws MediaCryptoException, hk2 {
        jx2 jx2Var;
        int i;
        Pair pairB;
        this.x1 = true;
        jx2 jx2Var2 = (jx2) yq3Var.Z;
        jx2Var2.getClass();
        String str = jx2Var2.o;
        if (str == null) {
            throw e(new IllegalArgumentException("Sample MIME type is null."), jx2Var2, false, 4005);
        }
        if (!str.equals("video/av01") && !str.equals("video/x-vnd.on2.vp9")) {
            if (str.equals("video/dolby-vision")) {
                byte[] bArr = a71.a;
                if (str.equals("video/dolby-vision") && (pairB = a71.b(jx2Var2)) != null) {
                    int iIntValue = ((Integer) pairB.first).intValue();
                    String str2 = (iIntValue == 16 || iIntValue == 32 || iIntValue == 256) ? "video/hevc" : iIntValue != 512 ? iIntValue != 1024 ? null : "video/av01" : "video/avc";
                    if (Objects.equals(str2, "video/av01")) {
                    }
                }
            }
            jx2Var = jx2Var2;
        } else if (jx2Var2.r.isEmpty()) {
            jx2Var = jx2Var2;
        } else {
            ix2 ix2VarA = jx2Var2.a();
            ix2VarA.q = null;
            jx2Var = new jx2(ix2VarA);
        }
        ba2 ba2Var = (ba2) yq3Var.Y;
        ba2 ba2Var2 = this.M0;
        if (ba2Var2 != ba2Var) {
            if (ba2Var != null) {
                ba2Var.d(null);
            }
            if (ba2Var2 != null) {
                ba2Var2.c(null);
            }
        }
        this.M0 = ba2Var;
        this.J0 = jx2Var;
        if (this.k1) {
            this.m1 = true;
            return null;
        }
        b95 b95Var = this.R0;
        if (b95Var == null) {
            this.W0 = null;
            Y();
            return null;
        }
        f95 f95Var = this.Y0;
        f95Var.getClass();
        jx2 jx2Var3 = this.S0;
        jx2Var3.getClass();
        ba2 ba2Var3 = this.L0;
        ba2 ba2Var4 = this.M0;
        if (ba2Var3 != ba2Var4) {
            if (ba2Var4 != null && ba2Var3 != null && ba2Var4.h() != null && ba2Var3.h() != null && wy2.class.equals(wy2.class) && ba2Var4.a().equals(ba2Var3.a())) {
                UUID uuid = di0.f;
                if (!uuid.equals(ba2Var3.a()) && !uuid.equals(ba2Var4.a())) {
                    if (!f95Var.f) {
                        if (ba2Var4.e() != 2) {
                            if (ba2Var4.e() == 3 || ba2Var4.e() == 4) {
                                String str3 = jx2Var.o;
                                str3.getClass();
                            }
                        }
                    }
                }
            }
            if (this.r1) {
                this.p1 = (byte) 1;
                this.q1 = (byte) 3;
            } else {
                o0();
                Y();
            }
            return new xt1(f95Var.a, jx2Var3, jx2Var, 0, 128);
        }
        boolean z = this.M0 != this.L0;
        xt1 xt1VarI = I(f95Var, jx2Var3, jx2Var, T().e);
        int i2 = xt1VarI.d;
        if (i2 != 0) {
            if (i2 == 1) {
                if (B0(jx2Var)) {
                    this.S0 = jx2Var;
                    if (z) {
                        K();
                    } else if (this.r1) {
                        this.p1 = (byte) 1;
                        this.q1 = (byte) 1;
                    }
                }
                i = 16;
            } else if (i2 == 2) {
                if (B0(jx2Var)) {
                    this.n1 = true;
                    this.o1 = (byte) 1;
                    this.a1 = false;
                    this.S0 = jx2Var;
                    if (z) {
                        K();
                    }
                }
                i = 16;
            } else {
                if (i2 != 3) {
                    w57.m();
                    return null;
                }
                if (B0(jx2Var)) {
                    this.S0 = jx2Var;
                    if (z) {
                        K();
                    }
                }
                i = 16;
            }
            return (i2 != 0 || (this.R0 == b95Var && this.q1 != 3)) ? xt1VarI : new xt1(f95Var.a, jx2Var3, jx2Var, 0, i);
        }
        if (this.r1) {
            this.p1 = (byte) 1;
            this.q1 = (byte) 3;
        } else {
            o0();
            Y();
        }
        i = 0;
        if (i2 != 0) {
        }
    }

    @Override // defpackage.ha0
    public final long g(long j, long j2) {
        return S(j, j2, this.e1);
    }

    public abstract void g0(jx2 jx2Var, MediaFormat mediaFormat);

    public void i0(long j) {
        this.C1 = j;
        while (true) {
            ArrayDeque arrayDeque = this.G0;
            if (arrayDeque.isEmpty() || j < ((h95) arrayDeque.peek()).a) {
                return;
            }
            h95 h95Var = (h95) arrayDeque.poll();
            h95Var.getClass();
            u0(h95Var);
            j0();
        }
    }

    public abstract void j0();

    public final void l0() throws MediaCryptoException, hk2 {
        byte b = this.q1;
        if (b == 1) {
            N();
            return;
        }
        if (b == 2) {
            N();
            C0();
        } else if (b != 3) {
            this.w1 = true;
            p0();
        } else {
            o0();
            Y();
        }
    }

    public abstract boolean m0(long j, long j2, b95 b95Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, jx2 jx2Var);

    @Override // defpackage.ha0
    public void n() {
        this.J0 = null;
        u0(h95.g);
        this.G0.clear();
        if (this.k1) {
            this.k1 = false;
            q0();
        } else {
            if (this.R0 == null) {
                return;
            }
            if (y0()) {
                o0();
            } else if (w0()) {
                N();
            } else {
                this.F1 = true;
            }
        }
    }

    public final boolean n0(int i) throws MediaCryptoException, hk2 {
        yq3 yq3Var = this.Z;
        yq3Var.O();
        ut1 ut1Var = this.B0;
        ut1Var.d();
        int iY = y(yq3Var, ut1Var, i | 4);
        if (iY == -5) {
            f0(yq3Var);
            return true;
        }
        if (iY != -4 || !ut1Var.c(4)) {
            return false;
        }
        this.v1 = true;
        l0();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0() {
        try {
            b95 b95Var = this.R0;
            if (b95Var != null) {
                b95Var.a();
                this.A1.b++;
                f95 f95Var = this.Y0;
                f95Var.getClass();
                e0(f95Var.a);
            }
            this.R0 = null;
            try {
                MediaCrypto mediaCrypto = this.O0;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.R0 = null;
            try {
                MediaCrypto mediaCrypto2 = this.O0;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    public abstract void p0();

    @Override // defpackage.ha0
    public void q(long j, boolean z, boolean z2) throws hk2 {
        ArrayDeque arrayDeque = this.G0;
        if (!arrayDeque.isEmpty()) {
            this.B1 = (h95) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z2) {
            this.v1 = false;
            this.w1 = false;
            this.y1 = false;
            if (this.k1) {
                q0();
            } else if (this.R0 != null) {
                if (y0()) {
                    o0();
                    Y();
                } else if (w0()) {
                    N();
                } else {
                    this.F1 = true;
                }
            }
            if (this.B1.d.t() > 0) {
                this.x1 = true;
            }
            n86 n86Var = this.B1.d;
            synchronized (n86Var) {
                n86Var.b = 0;
                n86Var.c = 0;
                Arrays.fill((Object[]) n86Var.e, (Object) null);
            }
            this.B1.e = false;
        }
    }

    public final void q0() {
        this.u1 = -9223372036854775807L;
        T().f = -9223372036854775807L;
        this.C1 = -9223372036854775807L;
        this.m1 = false;
        this.E0.d();
        this.D0.d();
        this.l1 = false;
        ByteBuffer byteBuffer = c00.a;
        my5 my5Var = this.H0;
        my5Var.h0 = byteBuffer;
        my5Var.Z = 0;
        my5Var.Y = 2;
    }

    public void r0() {
        this.g1 = -1;
        this.C0.i0 = null;
        this.h1 = -1;
        this.i1 = null;
        this.u1 = -9223372036854775807L;
        T().f = -9223372036854775807L;
        this.C1 = -9223372036854775807L;
        this.f1 = -9223372036854775807L;
        this.s1 = false;
        this.d1 = -9223372036854775807L;
        this.r1 = false;
        this.a1 = false;
        this.b1 = false;
        this.j1 = false;
        this.p1 = (byte) 0;
        this.q1 = (byte) 0;
        this.o1 = this.n1 ? (byte) 1 : (byte) 0;
        this.F1 = false;
        this.G1 = 0L;
    }

    public final void s0() {
        r0();
        this.z1 = null;
        this.W0 = null;
        this.Y0 = null;
        this.S0 = null;
        this.T0 = null;
        this.U0 = false;
        this.t1 = false;
        this.V0 = -1.0f;
        this.Z0 = false;
        this.c1 = false;
        this.e1 = false;
        this.n1 = false;
        this.o1 = (byte) 0;
    }

    public final void t0(ba2 ba2Var) {
        ba2 ba2Var2 = this.L0;
        if (ba2Var2 != ba2Var) {
            if (ba2Var != null) {
                ba2Var.d(null);
            }
            if (ba2Var2 != null) {
                ba2Var2.c(null);
            }
        }
        this.L0 = ba2Var;
    }

    public final void u0(h95 h95Var) {
        this.B1 = h95Var;
        long j = h95Var.c;
        if (j != -9223372036854775807L) {
            this.D1 = true;
            h0(j);
        }
    }

    public boolean v0(ut1 ut1Var) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // defpackage.ha0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void w(jx2[] jx2VarArr, long j, long j2, tf5 tf5Var) {
        if (this.B1.c == -9223372036854775807L) {
            u0(new h95(-9223372036854775807L, j, j2));
            if (this.E1) {
                j0();
                return;
            }
            return;
        }
        ArrayDeque arrayDeque = this.G0;
        if (arrayDeque.isEmpty()) {
            long j3 = this.u1;
            if (j3 != -9223372036854775807L) {
                long j4 = this.C1;
                if (j4 != -9223372036854775807L) {
                }
            }
            u0(new h95(-9223372036854775807L, j, j2));
            if (this.B1.c != -9223372036854775807L) {
                j0();
                return;
            }
            return;
        }
        arrayDeque.add(new h95(this.u1, j, j2));
    }

    public boolean w0() {
        return true;
    }

    public boolean x0(f95 f95Var) {
        return true;
    }

    public boolean y0() throws MediaCryptoException {
        byte b = this.q1;
        if (b == 3 || (this.Z0 && !this.t1)) {
            return true;
        }
        if (b != 2) {
            return false;
        }
        try {
            C0();
            return false;
        } catch (hk2 e) {
            r55.q0("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    @Override // defpackage.ha0
    public void z(long j, long j2) throws MediaCryptoException, hk2 {
        boolean z = false;
        if (this.y1) {
            this.y1 = false;
            l0();
        }
        hk2 hk2Var = this.z1;
        if (hk2Var != null) {
            this.z1 = null;
            throw hk2Var;
        }
        try {
            if (this.w1) {
                p0();
                return;
            }
            if (this.J0 != null || n0(2)) {
                Y();
                if (this.k1) {
                    Trace.beginSection("bypassRender");
                    while (H(j, j2)) {
                    }
                    Trace.endSection();
                } else if (this.R0 != null) {
                    this.k0.getClass();
                    SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (L(j, j2)) {
                    }
                    while (M()) {
                    }
                    Trace.endSection();
                } else {
                    rt1 rt1Var = this.A1;
                    int i = rt1Var.d;
                    in7 in7Var = this.m0;
                    in7Var.getClass();
                    rt1Var.d = i + in7Var.m(j - this.o0);
                    n0(1);
                }
                synchronized (this.A1) {
                }
            }
        } catch (MediaCodec.CryptoException e) {
            throw e(e, this.J0, false, ao9.u(e.getErrorCode()));
        } catch (IllegalStateException e2) {
            boolean z2 = e2 instanceof MediaCodec.CodecException;
            if (!z2) {
                StackTraceElement[] stackTrace = e2.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e2;
                }
            }
            b0(e2);
            if (z2 && ((MediaCodec.CodecException) e2).isRecoverable()) {
                z = true;
            }
            if (z) {
                o0();
            }
            e95 e95VarJ = J(e2, this.Y0);
            throw e(e95VarJ, this.J0, z, e95VarJ.X == 1101 ? 4006 : 4003);
        }
    }

    public boolean z0(jx2 jx2Var) {
        return false;
    }

    public void h0(long j) {
    }

    public void k0(ut1 ut1Var) {
    }
}
