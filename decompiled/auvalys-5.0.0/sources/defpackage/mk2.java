package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mk2 implements ax {
    public int a;
    public long b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;

    public mk2(Context context, vc2 vc2Var, sf5 sf5Var, ii iiVar, int i, Looper looper, zw zwVar, zw8 zw8Var, hy1 hy1Var, LogSessionId logSessionId, pu4 pu4Var) {
        this.c = context;
        this.d = vc2Var;
        eq eqVar = new eq(iiVar, (byte) 12);
        this.e = eqVar;
        this.g = sf5Var;
        oy1 oy1Var = hy1Var.X;
        ty1 ty1Var = new ty1(context);
        ty1Var.o(oy1Var);
        ik2 ik2Var = new ik2(context, new lk2(vc2Var, eqVar, i, zwVar, logSessionId));
        ik2Var.c(sf5Var);
        w02.L(!ik2Var.D);
        ik2Var.e = new ax1(ty1Var, (byte) 2);
        ik2Var.b(pu4Var);
        w02.L(!ik2Var.D);
        looper.getClass();
        ik2Var.i = looper;
        w02.L(!ik2Var.D);
        ik2Var.y = Integer.MAX_VALUE;
        w02.L(!ik2Var.D);
        ik2Var.z = Integer.MAX_VALUE;
        w02.L(!ik2Var.D);
        ik2Var.A = Integer.MAX_VALUE;
        w02.L(!ik2Var.D);
        ik2Var.C = false;
        w02.L(!ik2Var.D);
        if (zw8Var != zw8.a) {
            w02.L(!ik2Var.D);
            ik2Var.b = zw8Var;
        }
        el2 el2VarA = ik2Var.a();
        this.f = el2VarA;
        el2VarA.m.a(new kk2(this, zwVar));
        this.a = 0;
        this.b = -9223372036854775807L;
    }

    public static ie0 d(ie0 ie0Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= ie0Var.Y) {
            ie0Var = (ie0) ie0Var.h0;
        }
        while (i > 0) {
            int iMin = Math.min(i, (int) (ie0Var.Y - j));
            ae aeVar = (ae) ie0Var.Z;
            byteBuffer.put(aeVar.a, ((int) (j - ie0Var.X)) + aeVar.b, iMin);
            i -= iMin;
            j += iMin;
            if (j == ie0Var.Y) {
                ie0Var = (ie0) ie0Var.h0;
            }
        }
        return ie0Var;
    }

    public static ie0 g(ie0 ie0Var, long j, byte[] bArr, int i) {
        while (j >= ie0Var.Y) {
            ie0Var = (ie0) ie0Var.h0;
        }
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (ie0Var.Y - j));
            ae aeVar = (ae) ie0Var.Z;
            System.arraycopy(aeVar.a, ((int) (j - ie0Var.X)) + aeVar.b, bArr, i - i2, iMin);
            i2 -= iMin;
            j += iMin;
            if (j == ie0Var.Y) {
                ie0Var = (ie0) ie0Var.h0;
            }
        }
        return ie0Var;
    }

    public static ie0 h(ie0 ie0Var, ut1 ut1Var, s41 s41Var, i86 i86Var) {
        if (ut1Var.c(1073741824)) {
            long j = s41Var.b;
            int iH = 1;
            i86Var.K(1);
            ie0 ie0VarG = g(ie0Var, j, i86Var.a, 1);
            long j2 = j + 1;
            byte b = i86Var.a[0];
            boolean z = (b & 128) != 0;
            int i = b & 127;
            eq1 eq1Var = ut1Var.h0;
            byte[] bArr = eq1Var.a;
            if (bArr == null) {
                eq1Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            ie0Var = g(ie0VarG, j2, eq1Var.a, i);
            long j3 = j2 + i;
            if (z) {
                i86Var.K(2);
                ie0Var = g(ie0Var, j3, i86Var.a, 2);
                j3 += 2;
                iH = i86Var.H();
            }
            int[] iArr = eq1Var.d;
            if (iArr == null || iArr.length < iH) {
                iArr = new int[iH];
            }
            int[] iArr2 = eq1Var.e;
            if (iArr2 == null || iArr2.length < iH) {
                iArr2 = new int[iH];
            }
            if (z) {
                int i2 = iH * 6;
                i86Var.K(i2);
                ie0Var = g(ie0Var, j3, i86Var.a, i2);
                j3 += i2;
                i86Var.N(0);
                for (int i3 = 0; i3 < iH; i3++) {
                    iArr[i3] = i86Var.H();
                    iArr2[i3] = i86Var.E();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = s41Var.a - ((int) (j3 - s41Var.b));
            }
            uc9 uc9Var = (uc9) s41Var.c;
            String str = ao9.a;
            byte[] bArr2 = uc9Var.b;
            byte[] bArr3 = eq1Var.a;
            int i4 = uc9Var.a;
            int i5 = uc9Var.c;
            int i6 = uc9Var.d;
            eq1Var.f = iH;
            eq1Var.d = iArr;
            eq1Var.e = iArr2;
            eq1Var.b = bArr2;
            eq1Var.a = bArr3;
            eq1Var.c = i4;
            eq1Var.g = i5;
            eq1Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = eq1Var.i;
            cryptoInfo.numSubSamples = iH;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i4;
            xd5 xd5Var = eq1Var.j;
            MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) xd5Var.Z;
            pattern.set(i5, i6);
            ((MediaCodec.CryptoInfo) xd5Var.Y).setPattern(pattern);
            long j4 = s41Var.b;
            int i7 = (int) (j3 - j4);
            s41Var.b = j4 + i7;
            s41Var.a -= i7;
        }
        if (!ut1Var.c(268435456)) {
            ut1Var.g(s41Var.a);
            return d(ie0Var, s41Var.b, ut1Var.i0, s41Var.a);
        }
        i86Var.K(4);
        ie0 ie0VarG2 = g(ie0Var, s41Var.b, i86Var.a, 4);
        int iE = i86Var.E();
        s41Var.b += 4;
        s41Var.a -= 4;
        ut1Var.g(iE);
        ie0 ie0VarD = d(ie0VarG2, s41Var.b, ut1Var.i0, iE);
        s41Var.b += iE;
        int i8 = s41Var.a - iE;
        s41Var.a = i8;
        ByteBuffer byteBuffer = ut1Var.l0;
        if (byteBuffer == null || byteBuffer.capacity() < i8) {
            ut1Var.l0 = ByteBuffer.allocate(i8);
        } else {
            ut1Var.l0.clear();
        }
        return d(ie0VarD, s41Var.b, ut1Var.l0, s41Var.a);
    }

    @Override // defpackage.ax
    public void a() {
        ((el2) this.f).i1();
        this.a = 0;
    }

    public void b(long j) {
        ie0 ie0Var;
        if (j == -1) {
            return;
        }
        while (true) {
            ie0Var = (ie0) this.e;
            if (j < ie0Var.Y) {
                break;
            }
            ((be) this.c).c((ae) ie0Var.Z);
            ie0 ie0Var2 = (ie0) this.e;
            ie0Var2.Z = null;
            ie0 ie0Var3 = (ie0) ie0Var2.h0;
            ie0Var2.h0 = null;
            this.e = ie0Var3;
        }
        if (((ie0) this.f).X < ie0Var.X) {
            this.f = ie0Var;
        }
    }

    public int c(int i) {
        ie0 ie0Var = (ie0) this.g;
        if (((ae) ie0Var.Z) == null) {
            ae aeVarG = ((be) this.c).g();
            ie0 ie0Var2 = new ie0(((ie0) this.g).Y, this.a);
            ie0Var.Z = aeVarG;
            ie0Var.h0 = ie0Var2;
        }
        return Math.min(i, (int) (((ie0) this.g).Y - this.b));
    }

    @Override // defpackage.ax
    public im3 e() {
        yy2 yy2Var = new yy2(4);
        eq eqVar = (eq) this.e;
        String str = (String) eqVar.Z;
        if (str != null) {
            yy2Var.v(1, str);
        }
        String str2 = (String) eqVar.h0;
        if (str2 != null) {
            yy2Var.v(2, str2);
        }
        return yy2Var.f(true);
    }

    @Override // defpackage.ax
    public int f(bz bzVar) {
        if (this.a == 2) {
            long j = this.b / 1000;
            bzVar.a = ao9.O(Math.min(((el2) this.f).K0(), j), j);
        }
        return this.a;
    }

    @Override // defpackage.ax
    public void start() {
        el2 el2Var = (el2) this.f;
        sf5 sf5Var = (sf5) this.g;
        vc2 vc2Var = (vc2) this.d;
        ga0 ga0VarC = sf5Var.c(vc2Var.a);
        s57 s57Var = vc2Var.g;
        if (s57Var != s57.D0) {
            ga0VarC = new lf8(ga0VarC, s57Var, vc2Var.a.e);
        }
        el2Var.B1();
        List listSingletonList = Collections.singletonList(ga0VarC);
        el2Var.B1();
        el2Var.B1();
        el2Var.p1(listSingletonList, -1, -9223372036854775807L, true);
        el2Var.c();
        this.a = 1;
    }

    public mk2(be beVar) {
        this.c = beVar;
        int i = beVar.i();
        this.a = i;
        this.d = new i86(32);
        ie0 ie0Var = new ie0(0L, i);
        this.e = ie0Var;
        this.f = ie0Var;
        this.g = ie0Var;
    }
}
