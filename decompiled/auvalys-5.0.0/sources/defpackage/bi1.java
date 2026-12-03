package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import android.hardware.camera2.params.OutputConfiguration;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class bi1 {
    public static final ce1 b;
    public static final ce1 c;
    public static final ya4 i;
    public static final xu9 l;
    public static final xu9 m;
    public static final xu9 n;
    public static hl3 p;
    public static hl3 q;
    public static final int[] a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};
    public static final ce1 d = new ce1(-900693158, false, new ke1(12));
    public static final ce1 e = new ce1(-2074497749, false, new me1(16));
    public static final ce1 f = new ce1(1322338452, false, new me1(17));
    public static final zh0 g = new zh0(24);
    public static final w44[] h = new w44[0];
    public static final int[] j = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    public static final xu9 k = new xu9(5);
    public static final xu9 o = new xu9(9);

    static {
        byte b2 = 6;
        b = new ce1(210148896, false, new wa1(b2));
        byte b3 = 7;
        c = new ce1(1723982511, false, new ie1(b3));
        byte b4 = 8;
        i = new ya4(new i07((byte) 15), new gk(b4));
        l = new xu9(b2);
        m = new xu9(b3);
        n = new xu9(b4);
    }

    public static final ll5 A(lf1 lf1Var, ll5 ll5Var) {
        if (ll5Var.a(new aa1((byte) 8))) {
            return ll5Var;
        }
        b33 b33Var = (b33) lf1Var;
        b33Var.W(1219399079, 0, null, null);
        ll5 ll5Var2 = (ll5) ll5Var.b(new w0(b33Var, (byte) 7), il5.b);
        b33Var.q(false);
        return ll5Var2;
    }

    public static final ll5 B(lf1 lf1Var, ll5 ll5Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(439770924);
        ll5 ll5VarA = A(b33Var, ll5Var);
        b33Var.q(false);
        return ll5VarA;
    }

    public static zl1 C(xl1 xl1Var, yl1 yl1Var) {
        yl1Var.getClass();
        return tt3.o0(xl1Var.getKey(), yl1Var) ? de2.X : xl1Var;
    }

    public static void D(ByteBuffer byteBuffer, zz zzVar, ByteBuffer byteBuffer2, zz zzVar2, ew0 ew0Var, int i2, boolean z) {
        int i3 = ew0Var.b;
        boolean z2 = zzVar.c == 2;
        boolean z3 = zzVar2.c == 2;
        int i4 = ew0Var.a;
        float[] fArr = new float[i4];
        float[] fArr2 = new float[i3];
        for (int i5 = 0; i5 < i2; i5++) {
            if (z) {
                int iPosition = byteBuffer2.position();
                for (int i6 = 0; i6 < i3; i6++) {
                    fArr2[i6] = v(byteBuffer2, z3, z3);
                }
                byteBuffer2.position(iPosition);
            }
            for (int i7 = 0; i7 < i4; i7++) {
                fArr[i7] = v(byteBuffer, z2, z3);
            }
            for (int i8 = 0; i8 < i3; i8++) {
                for (int i9 = 0; i9 < i4; i9++) {
                    fArr2[i8] = (ew0Var.c[(i9 * i3) + i8] * fArr[i9]) + fArr2[i8];
                }
                if (z3) {
                    byteBuffer2.putShort((short) ao9.g(fArr2[i8], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(ao9.g(fArr2[i8], -1.0f, 1.0f));
                }
                fArr2[i8] = 0.0f;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052 A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:16:0x003e, B:17:0x004b, B:19:0x0052, B:21:0x006c, B:26:0x007a, B:28:0x007e, B:30:0x0092, B:31:0x0099, B:15:0x003b), top: B:42:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:16:0x003e, B:17:0x004b, B:19:0x0052, B:21:0x006c, B:26:0x007a, B:28:0x007e, B:30:0x0092, B:31:0x0099, B:15:0x003b), top: B:42:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0092 A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:16:0x003e, B:17:0x004b, B:19:0x0052, B:21:0x006c, B:26:0x007a, B:28:0x007e, B:30:0x0092, B:31:0x0099, B:15:0x003b), top: B:42:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a A[EDGE_INSN: B:46:0x007a->B:26:0x007a BREAK  A[LOOP:0: B:17:0x004b->B:49:0x004b], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static cz0 E(Context context, jz0 jz0Var) throws Throwable {
        zy0 zy0Var;
        Iterator it;
        Integer num;
        context.getClass();
        MediaExtractor mediaExtractor = new MediaExtractor();
        zy0 zy0Var2 = null;
        Object obj = null;
        try {
            if (jz0Var instanceof iz0) {
                mediaExtractor.setDataSource(context.getApplicationContext(), ((iz0) jz0Var).a, (Map<String, String>) null);
            } else {
                if (!(jz0Var instanceof hz0)) {
                    if (!(jz0Var instanceof gz0)) {
                        throw new id1();
                    }
                    zy0Var = new zy0(context, ((gz0) jz0Var).a, ((gz0) jz0Var).b);
                    try {
                        mediaExtractor.setDataSource(zy0Var);
                        it = v62.n0(0, mediaExtractor.getTrackCount()).iterator();
                        while (true) {
                            if (!((os3) it).Z) {
                                Object next = ((os3) it).next();
                                String string = mediaExtractor.getTrackFormat(((Number) next).intValue()).getString("mime");
                                if (string != null && zp8.N(string, "audio/", false)) {
                                    obj = next;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        num = (Integer) obj;
                        if (num != null) {
                            throw new IOException("no audio track");
                        }
                        int iIntValue = num.intValue();
                        mediaExtractor.selectTrack(iIntValue);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(iIntValue);
                        trackFormat.getClass();
                        return new cz0(mediaExtractor, zy0Var, trackFormat);
                    } catch (Throwable th) {
                        th = th;
                        zy0Var2 = zy0Var;
                        try {
                            mediaExtractor.release();
                        } catch (Throwable unused) {
                        }
                        if (zy0Var2 == null) {
                            throw th;
                        }
                        try {
                            zy0Var2.close();
                            throw th;
                        } catch (Throwable unused2) {
                            throw th;
                        }
                    }
                }
                mediaExtractor.setDataSource(((hz0) jz0Var).a);
            }
            zy0Var = null;
            it = v62.n0(0, mediaExtractor.getTrackCount()).iterator();
            while (true) {
                if (!((os3) it).Z) {
                }
            }
            num = (Integer) obj;
            if (num != null) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static t3 F(bv0 bv0Var) {
        int i2;
        int i3;
        int iG = bv0Var.g(16);
        int iG2 = bv0Var.g(16);
        if (iG2 == 65535) {
            iG2 = bv0Var.g(24);
            i2 = 7;
        } else {
            i2 = 4;
        }
        int i4 = iG2 + i2;
        if (iG == 44097) {
            i4 += 2;
        }
        if (bv0Var.g(2) == 3) {
            do {
                bv0Var.g(2);
            } while (bv0Var.f());
        }
        int iG3 = bv0Var.g(10);
        if (bv0Var.f() && bv0Var.g(3) > 0) {
            bv0Var.o(2);
        }
        int i5 = bv0Var.f() ? 48000 : 44100;
        int iG4 = bv0Var.g(4);
        int[] iArr = a;
        if (i5 == 44100 && iG4 == 13) {
            i3 = iArr[iG4];
        } else if (i5 != 48000 || iG4 >= 14) {
            i3 = 0;
        } else {
            int i6 = iArr[iG4];
            int i7 = iG3 % 5;
            if (i7 == 1) {
                i3 = (iG4 == 3 || iG4 == 8) ? i6 + 1 : i6;
            } else if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 == 4 && (iG4 == 3 || iG4 == 8 || iG4 == 11)) {
                    }
                }
            } else if (iG4 == 8 || iG4 == 11) {
            }
        }
        return new t3(i5, i4, i3);
    }

    public static void G(bv0 bv0Var, s3 s3Var) throws m86 {
        int iG = bv0Var.g(5);
        bv0Var.o(2);
        if (bv0Var.f()) {
            bv0Var.o(5);
        }
        if (iG >= 7 && iG <= 10) {
            bv0Var.n();
        }
        if (bv0Var.f()) {
            int iG2 = bv0Var.g(3);
            if (s3Var.b == -1 && iG >= 0 && iG <= 15 && (iG2 == 0 || iG2 == 1)) {
                s3Var.b = iG;
            }
            if (bv0Var.f()) {
                K(bv0Var);
            }
        }
    }

    public static void H(bv0 bv0Var, s3 s3Var) throws m86 {
        bv0Var.o(2);
        boolean zF = bv0Var.f();
        int iG = bv0Var.g(8);
        for (int i2 = 0; i2 < iG; i2++) {
            bv0Var.o(2);
            if (bv0Var.f()) {
                bv0Var.o(5);
            }
            if (zF) {
                bv0Var.o(24);
            } else {
                if (bv0Var.f()) {
                    if (!bv0Var.f()) {
                        bv0Var.o(4);
                    }
                    s3Var.c = bv0Var.g(6) + 1;
                }
                bv0Var.o(4);
            }
        }
        if (bv0Var.f()) {
            bv0Var.o(3);
            if (bv0Var.f()) {
                K(bv0Var);
            }
        }
    }

    public static zl1 I(xl1 xl1Var, zl1 zl1Var) {
        zl1Var.getClass();
        return zl1Var == de2.X ? xl1Var : (zl1) zl1Var.E(new ne1((byte) 12), xl1Var);
    }

    public static final long J(long j2, float f2) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j2 >> 32)) - f2);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j2 & 4294967295L)) - f2);
        return (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax2) & 4294967295L);
    }

    public static void K(bv0 bv0Var) throws m86 {
        int iG = bv0Var.g(6);
        if (iG < 2 || iG > 42) {
            throw m86.b(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iG)));
        }
        bv0Var.o(iG * 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static x98 L(en2 en2Var, boolean z, boolean z2) {
        x98 x98Var;
        int i2;
        long j2;
        int i3;
        long jU;
        int i4;
        int i5;
        long j3;
        int i6;
        boolean z3;
        int[] iArr;
        long jF = en2Var.f();
        long j4 = -1;
        int i7 = (jF > (-1L) ? 1 : (jF == (-1L) ? 0 : -1));
        long j5 = 4096;
        if (i7 != 0 && jF <= 4096) {
            j5 = jF;
        }
        int i8 = (int) j5;
        i86 i86Var = new i86(64);
        int i9 = 0;
        int i10 = 0;
        boolean z4 = false;
        while (i10 < i8) {
            i86Var.K(8);
            if (!en2Var.l(i86Var.a, i9, 8, true)) {
                break;
            }
            long jC = i86Var.C();
            int iM = i86Var.m();
            if (jC == 1) {
                j2 = j4;
                en2Var.z(i86Var.a, 8, 8);
                i5 = 16;
                i86Var.M(16);
                i3 = i10;
                jU = i86Var.u();
                i4 = i7;
            } else {
                j2 = j4;
                if (jC == 0) {
                    long jF2 = en2Var.f();
                    if (jF2 != j2) {
                        jC = (jF2 - en2Var.m()) + 8;
                    }
                }
                long j6 = jC;
                i3 = i10;
                jU = j6;
                i4 = i7;
                i5 = 8;
            }
            long j7 = i5;
            if (jU < j7) {
                x98Var = null;
                if (iM != 1718773093 || i5 != 8) {
                    return new jy(jU, iM, i5);
                }
                jU = j7;
            } else {
                x98Var = null;
            }
            int i11 = i3 + i5;
            if (iM == 1836019574 || iM == 1970628964) {
                i8 += (int) jU;
                if (i4 != 0 && i8 > jF) {
                    i8 = (int) jF;
                }
                if (iM == 1836019574) {
                    i10 = i11;
                    i7 = i4;
                    j4 = j2;
                    i9 = 0;
                }
            }
            if (iM != 1953653099 && iM != 1835297121 && iM != 1835626086) {
                if (iM != 1836019558 && iM != 1836475768) {
                    if (iM == 1835295092) {
                        z4 = true;
                    }
                    if (iM != 1937007212 || jU <= 1000000) {
                        j3 = jF;
                        if ((i11 + jU) - j7 < i8) {
                            int i12 = (int) (jU - j7);
                            i10 = i11 + i12;
                            if (iM != 1718909296) {
                                i6 = 0;
                                if (i12 != 0) {
                                    en2Var.n(i12);
                                }
                            } else {
                                if (i12 < 8) {
                                    return new jy(i12, iM, 8);
                                }
                                i86Var.K(i12);
                                i6 = 0;
                                en2Var.z(i86Var.a, 0, i12);
                                int iM2 = i86Var.m();
                                if (y(iM2, z2)) {
                                    z4 = true;
                                }
                                i86Var.O(4);
                                int iA = i86Var.a() / 4;
                                if (!z4 && iA > 0) {
                                    int[] iArr2 = new int[iA];
                                    int i13 = 0;
                                    while (true) {
                                        if (i13 >= iA) {
                                            z3 = z4;
                                            iArr = iArr2;
                                            break;
                                        }
                                        int iM3 = i86Var.m();
                                        iArr2[i13] = iM3;
                                        if (y(iM3, z2)) {
                                            z3 = true;
                                            iArr = iArr2;
                                            break;
                                        }
                                        i13++;
                                    }
                                } else {
                                    z3 = z4;
                                    iArr = x98Var;
                                }
                                if (!z3) {
                                    return new jd1(iM2, iArr);
                                }
                                z4 = z3;
                            }
                        }
                    }
                    i2 = 0;
                    break;
                }
                i2 = 1;
                break;
            }
            j3 = jF;
            i6 = 0;
            i10 = i11;
            i9 = i6;
            i7 = i4;
            j4 = j2;
            jF = j3;
        }
        x98Var = null;
        i2 = i9;
        return !z4 ? js5.h0 : z != i2 ? i2 != 0 ? no3.Z : no3.h0 : x98Var;
    }

    public static boolean M(String str, String str2) {
        str2.getClass();
        String strH = j79.h(j79.b(str));
        String strH2 = j79.h(j79.b(str2));
        if (strH.length() == 0 || strH2.length() == 0) {
            return false;
        }
        return strH.equals(strH2) || j79.f(strH, strH2);
    }

    public static final ll5 N(ll5 ll5Var) {
        return ll5Var.c(new ot3());
    }

    public static final ll5 O(ll5 ll5Var, h13 h13Var) {
        return ll5Var.c(new ex8(h13Var));
    }

    public static final void a(f13 f13Var, h22 h22Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        boolean z;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(826668973);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.i(f13Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(h22Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.i(ce1Var) ? 256 : 128;
        }
        int i4 = i3;
        byte b2 = 0;
        if (b33Var.S(i4 & 1, (i4 & 147) != 146)) {
            View view = (View) b33Var.k(ch.f);
            r02 r02Var = (r02) b33Var.k(jg1.i);
            y64 y64Var = (y64) b33Var.k(jg1.o);
            z23 z23VarL0 = oz.L0(b33Var);
            zq5 zq5VarT = n62.T(ce1Var, b33Var);
            Object[] objArr = new Object[0];
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new w6((byte) 11);
                b33Var.k0(objP);
            }
            UUID uuid = (UUID) f72.T(objArr, (f13) objP, b33Var, 48);
            boolean zE = b33Var.e(h22Var.g) | b33Var.g(view) | b33Var.g(r02Var) | b33Var.g(null);
            Object objP2 = b33Var.P();
            if (zE || objP2 == zh0Var) {
                j22 j22Var = new j22(f13Var, h22Var, view, y64Var, r02Var, uuid);
                z = true;
                ce1 ce1Var2 = new ce1(-1338939603, true, new oh(zq5VarT, b2));
                g22 g22Var = j22Var.l0;
                g22Var.setParentCompositionContext(z23VarL0);
                g22Var.r0.setValue(ce1Var2);
                g22Var.v0 = true;
                g22Var.e();
                b33Var.k0(j22Var);
                objP2 = j22Var;
            } else {
                z = true;
            }
            j22 j22Var2 = (j22) objP2;
            boolean zI = b33Var.i(j22Var2);
            Object objP3 = b33Var.P();
            if (zI || objP3 == zh0Var) {
                objP3 = new ph(j22Var2, b2);
                b33Var.k0(objP3);
            }
            mj7.R(j22Var2, (h13) objP3, b33Var);
            boolean zI2 = b33Var.i(j22Var2) | ((i4 & 14) == 4 ? z : false) | ((i4 & 112) == 32 ? z : false) | b33Var.e(y64Var.ordinal()) | b33Var.g(r02Var);
            Object objP4 = b33Var.P();
            if (zI2 || objP4 == zh0Var) {
                qh qhVar = new qh((Object) j22Var2, (Object) f13Var, (Object) h22Var, (Object) y64Var, (Object) r02Var, (byte) 0);
                b33Var.k0(qhVar);
                objP4 = qhVar;
            }
            mj7.e0((f13) objP4, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) f13Var, (Object) h22Var, (w13) ce1Var, i2, (byte) 0);
        }
    }

    public static final void b(ll5 ll5Var, v13 v13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1090521195);
        int i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2 | (b33Var.i(v13Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = th.b;
                b33Var.k0(objP);
            }
            b85 b85Var = (b85) objP;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = B(b33Var, ll5Var);
            ff1.l.getClass();
            int i4 = (((((i3 << 3) & 112) | (((i3 >> 3) & 14) | 384)) << 6) & 896) | 6;
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85Var);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            v13Var.l(b33Var, Integer.valueOf((i4 >> 6) & 14));
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new i(ll5Var, v13Var, i2, (byte) 8);
        }
    }

    public static final void c(f13 f13Var, h13 h13Var, lf1 lf1Var, int i2) throws Resources.NotFoundException {
        um umVar;
        zq5 zq5Var;
        do3 do3Var;
        k76 k76Var;
        du4 du4Var;
        il5 il5Var;
        nb0 nb0Var;
        boolean z;
        String string;
        f13Var.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(526964054);
        int i3 = (b33Var.i(h13Var) ? 32 : 16) | i2;
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            ei4 ei4VarG = ((bi4) b33Var.k(mv4.a)).g();
            zq5 zq5VarT = n62.T(f13Var, b33Var);
            zq5 zq5VarT2 = n62.T(h13Var, b33Var);
            Object objP = b33Var.P();
            String strConcat = null;
            Object obj = kf1.a;
            if (objP == obj) {
                objP = n62.N(null);
                b33Var.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = fo0.i(0, b33Var);
            }
            b86 b86Var = (b86) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var.k0(objP3);
            }
            zq5 zq5Var3 = (zq5) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == obj) {
                objP4 = rr5.a(0.0f);
                b33Var.k0(objP4);
            }
            um umVar2 = (um) objP4;
            Object objP5 = b33Var.P();
            if (objP5 == obj) {
                objP5 = wl1.i(0.0f, b33Var);
            }
            a86 a86Var = (a86) objP5;
            boolean zI = b33Var.i(ei4VarG) | b33Var.g(zq5VarT);
            Object objP6 = b33Var.P();
            if (zI || objP6 == obj) {
                objP6 = new cj((Object) ei4VarG, (Object) zq5VarT, (Object) zq5Var2, (Object) zq5Var3, (Object) b86Var, (ek1) null, (byte) 9);
                b33Var.k0(objP6);
            }
            mj7.W(b33Var, (v13) objP6, ei4VarG);
            Integer numValueOf = Integer.valueOf(b86Var.h());
            boolean zI2 = b33Var.i(umVar2);
            Object objP7 = b33Var.P();
            if (zI2 || objP7 == obj) {
                o50 o50Var = new o50(a86Var, umVar2, b86Var, zq5Var2, zq5Var3, null);
                umVar = umVar2;
                zq5Var2 = zq5Var2;
                zq5Var = zq5Var3;
                b33Var.k0(o50Var);
                objP7 = o50Var;
            } else {
                umVar = umVar2;
                zq5Var = zq5Var3;
            }
            mj7.W(b33Var, (v13) objP7, numValueOf);
            List list = (List) zq5Var2.getValue();
            if (list == null) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new fv8(f13Var, h13Var, i2, b2);
                    return;
                }
                return;
            }
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            boolean z2 = k76Var2.n;
            fk7 fk7VarB = hk7.b(22.0f);
            au4 au4Var = (au4) i81.R0(list);
            mp2 mp2Var = l68.c;
            nb0 nb0Var2 = t.j0;
            b85 b85VarC = de0.c(nb0Var2, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = B(b33Var, mp2Var);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var2 = p74.W0;
            if (z3) {
                b33Var.l(do3Var2);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf2);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            nb0 nb0Var3 = t.k0;
            pe0 pe0Var = pe0.a;
            il5 il5Var2 = il5.b;
            ll5 ll5VarF = l68.f(l68.q(rr5.g0(O(pe0Var.a(il5Var2, nb0Var3), m), 10.0f, 6.0f), 0.0f, 560.0f, 1), 1.0f);
            boolean zI3 = b33Var.i(umVar);
            Object objP8 = b33Var.P();
            if (zI3 || objP8 == obj) {
                objP8 = new ac4(umVar, a86Var, (byte) 7);
                b33Var.k0(objP8);
            }
            ll5 ll5VarB2 = rr5.B(t32.N(yd5.C(ll5VarF, (h13) objP8), 14.0f, fk7VarB, p81.c(-72057594037927936L, 0.25f), p81.c(-72057594037927936L, 0.25f), 4), fk7VarB);
            long j2 = z2 ? -59624118982541312L : -4294967296L;
            bf3 bf3Var = oz.z;
            ll5 ll5VarJ = j(h(ll5VarB2, j2, bf3Var), n62.I(b33Var), z2 ? -9199635401877225472L : 5565389497983565824L, fk7VarB);
            Object objP9 = b33Var.P();
            if (objP9 == obj) {
                objP9 = new pl1(a86Var, zq5Var, (byte) 1);
                b33Var.k0(objP9);
            }
            ll5 ll5VarB3 = xt8.b(ll5VarJ, dj9.a, (PointerInputEventHandler) objP9);
            Object objP10 = b33Var.P();
            if (objP10 == obj) {
                objP10 = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP10;
            zi7 zi7Var = new zi7(0);
            boolean zG = b33Var.g(zq5VarT2);
            Object objP11 = b33Var.P();
            if (zG || objP11 == obj) {
                objP11 = new q71(zq5Var, zq5VarT2, (byte) 6);
                b33Var.k0(objP11);
            }
            ll5 ll5VarI0 = rr5.i0(eh9.Y(ll5VarB3, aq5Var, null, false, null, zi7Var, (f13) objP11, 12), 12.0f, 12.0f, 16.0f, 12.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB4 = B(b33Var, ll5VarI0);
            b33Var.e0();
            if (b33Var.T) {
                do3Var = do3Var2;
                b33Var.l(do3Var);
            } else {
                do3Var = do3Var2;
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB4);
            ll5 ll5VarM = l68.m(il5Var2, 48.0f);
            b85 b85VarC2 = de0.c(nb0Var2, false);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB5 = B(b33Var, ll5VarM);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB5);
            ll5 ll5VarH = h(rr5.B(l68.m(il5Var2, 44.0f), hk7.b(10.0f)), k76Var2.c, bf3Var);
            b85 b85VarC3 = de0.c(nb0Var2, false);
            int iHashCode4 = Long.hashCode(b33Var.U);
            sb6 sb6VarM4 = b33Var.m();
            ll5 ll5VarB6 = B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC3);
            nl8.B(b33Var, ne1Var2, sb6VarM4);
            fo0.t(iHashCode4, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB6);
            mt4 mt4Var = au4Var.b;
            du4 du4Var2 = au4Var.c;
            if (mt4Var.d != null) {
                b33Var.b0(-1853518028);
                String str = au4Var.b.d;
                k76Var = k76Var2;
                ll5 ll5VarB7 = pe0Var.b();
                il5Var = il5Var2;
                nb0Var = nb0Var2;
                du4Var = du4Var2;
                gf8.D(str, ll5VarB7, 10.0f, null, b33Var, 384, 8);
                z = false;
            } else {
                k76Var = k76Var2;
                du4Var = du4Var2;
                il5Var = il5Var2;
                nb0Var = nb0Var2;
                z = false;
                b33Var.b0(-1624414826);
            }
            b33Var.q(z);
            b33Var.q(true);
            ll5 ll5VarF0 = rr5.f0(h(rr5.B(l68.m(pe0Var.a(il5Var, t.r0), 22.0f), hk7.a), z2 ? -59624118982541312L : -4294967296L, bf3Var), 2.0f);
            b85 b85VarC4 = de0.c(nb0Var, false);
            int iHashCode5 = Long.hashCode(b33Var.U);
            sb6 sb6VarM5 = b33Var.m();
            ll5 ll5VarB8 = B(b33Var, ll5VarF0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC4);
            nl8.B(b33Var, ne1Var2, sb6VarM5);
            fo0.t(iHashCode5, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB8);
            String str2 = du4Var.c;
            String string2 = "";
            if (rp8.e0(str2) && (str2 = du4Var.b) == null) {
                str2 = "";
            }
            String str3 = du4Var.d;
            String str4 = du4Var.a;
            if (rp8.e0(str4)) {
                str4 = null;
            }
            do3 do3Var3 = do3Var;
            vm9.a(str2, str3, 18.0f, null, str4, null, b33Var, 384, 40);
            b33Var.q(true);
            b33Var.q(true);
            d6.j(b33Var, l68.o(il5Var, 12.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode6 = Long.hashCode(b33Var.U);
            sb6 sb6VarM6 = b33Var.m();
            ll5 ll5VarB9 = B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var3);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM6);
            fo0.t(iHashCode6, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB9);
            String strI = un9.i(R.string.live_usulan_title, b33Var);
            rb2 rb2Var = i89.b;
            il5 il5Var3 = il5Var;
            z69.b(strI, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).i, b33Var, 0, 24960, 110586);
            sj8 sj8Var = zp4.a;
            context.getClass();
            if (list.size() > 1) {
                string = context.getResources().getQuantityString(R.plurals.live_b56_notice_many, list.size(), Integer.valueOf(list.size()));
                string.getClass();
            } else {
                au4 au4Var2 = (au4) i81.J0(list);
                du4 du4Var3 = au4Var2.c;
                du4Var3.getClass();
                String string3 = rp8.D0(du4Var3.c).toString();
                if (rp8.e0(string3)) {
                    String str5 = du4Var3.b;
                    if (str5 != null) {
                        if (rp8.e0(str5)) {
                            str5 = null;
                        }
                        if (str5 != null) {
                            strConcat = "@".concat(str5);
                        }
                    }
                    if (strConcat != null) {
                        string2 = strConcat;
                    }
                } else {
                    string2 = string3;
                }
                if (rp8.e0(string2)) {
                    string2 = context.getString(R.string.live_b56_notice_someone);
                    string2.getClass();
                }
                string = context.getString(R.string.live_b56_notice_one, string2, au4Var2.b.b);
                string.getClass();
            }
            z69.b(string, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((dh9) b33Var.k(rb2Var)).e, b33Var, 0, 24960, 110586);
            fo0.w(b33Var, true, il5Var3, 10.0f, b33Var);
            z69.b(un9.i(R.string.live_b56_notice_open, b33Var), null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(rb2Var)).k, b33Var, 0, 24576, 114682);
            b33Var = b33Var;
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            zb7VarU2.d = new fv8(f13Var, h13Var, i2, (byte) 2);
        }
    }

    public static final void d(wp7 wp7Var, lf1 lf1Var, int i2) {
        wp7 wp7Var2;
        Object y40Var;
        pb6 pb6Var;
        pb6 pb6Var2;
        vz5 vz5Var;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        String str;
        x46 x46Var = wp7Var.h;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(634199024);
        int i3 = i2 | (b33Var.i(wp7Var) ? 4 : 2);
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            bq bqVar = wp7Var.a;
            xz6 xz6Var = ch.b;
            Context context = (Context) b33Var.k(xz6Var);
            Object objP = b33Var.P();
            Object obj6 = kf1.a;
            if (objP == obj6) {
                objP = mj7.s0(b33Var);
                b33Var.k0(objP);
            }
            im1 im1Var = (im1) objP;
            zf2 zf2Var = wp7Var.g;
            boolean zI = b33Var.i(bqVar);
            Object objP2 = b33Var.P();
            byte b2 = 5;
            if (zI || objP2 == obj6) {
                objP2 = new t40(bqVar, b2);
                b33Var.k0(objP2);
            }
            vz5 vz5Var2 = (vz5) zf2Var.a((h13) objP2, "local_on_device");
            wb4 wb4Var = vz5Var2.a;
            boolean zI2 = b33Var.i(context) | b33Var.i(bqVar);
            Object objP3 = b33Var.P();
            if (zI2 || objP3 == obj6) {
                objP3 = new b20(context, bqVar, b2);
                b33Var.k0(objP3);
            }
            Object obj7 = (f13) objP3;
            bqVar.getClass();
            aj0 aj0Var = bqVar.e;
            obj7.getClass();
            Context context2 = (Context) b33Var.k(xz6Var);
            Object objP4 = b33Var.P();
            if (objP4 == obj6) {
                context2.getClass();
                objP4 = new pb6(st3.m(context2, Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0);
                b33Var.k0(objP4);
            }
            pb6 pb6Var3 = (pb6) objP4;
            q9 q9Var = new q9((byte) 4);
            boolean zI3 = b33Var.i(bqVar) | b33Var.g(obj7) | b33Var.i(context2);
            Object objP5 = b33Var.P();
            if (zI3 || objP5 == obj6) {
                Object kbVar = new kb((Object) bqVar, (Object) pb6Var3, obj7, context2, (byte) 17);
                b33Var.k0(kbVar);
                objP5 = kbVar;
            }
            u55 u55VarI0 = k75.i0(q9Var, (h13) objP5, b33Var, 0);
            nh4 nh4Var = nh4.ON_RESUME;
            boolean zI4 = b33Var.i(context2) | b33Var.g(obj7) | b33Var.i(bqVar);
            Object objP6 = b33Var.P();
            if (zI4 || objP6 == obj6) {
                y40Var = new y40((Object) context2, (Object) pb6Var3, obj7, (Object) bqVar, (byte) 23);
                pb6Var = pb6Var3;
                bqVar = bqVar;
                b33Var.k0(y40Var);
            } else {
                y40Var = objP6;
                pb6Var = pb6Var3;
            }
            f72.d(nh4Var, null, (f13) y40Var, b33Var, 6);
            boolean zI5 = b33Var.i(u55VarI0);
            Object objP7 = b33Var.P();
            if (zI5 || objP7 == obj6) {
                objP7 = new p71(u55VarI0, (byte) 1);
                b33Var.k0(objP7);
            }
            f13 f13Var = (f13) objP7;
            Boolean bool = (Boolean) pb6Var.a.getValue();
            bool.getClass();
            boolean zI6 = b33Var.i(pb6Var) | b33Var.i(vz5Var2) | b33Var.i(context) | b33Var.i(bqVar);
            Object objP8 = b33Var.P();
            if (zI6 || objP8 == obj6) {
                bq bqVar2 = bqVar;
                pb6 pb6Var4 = pb6Var;
                Object h71Var = new h71(pb6Var4, vz5Var2, context, bqVar2, null, (byte) 7);
                pb6Var2 = pb6Var4;
                vz5Var = vz5Var2;
                bqVar = bqVar2;
                b33Var.k0(h71Var);
                objP8 = h71Var;
            } else {
                pb6Var2 = pb6Var;
                vz5Var = vz5Var2;
            }
            mj7.W(b33Var, (v13) objP8, bool);
            y67 y67Var = vz5Var.c;
            zq5 zq5VarM = m52.m(y67Var, y67Var.getValue(), b33Var, 0, 0);
            zq5 zq5VarN = m52.n(sw4.f, b33Var);
            pj8 pj8VarV1 = aj0Var.v1(gw4.b, b33Var, 0);
            Object obj8 = vz5Var;
            pj8 pj8VarV12 = aj0Var.v1(gw4.c, b33Var, 0);
            List list = (List) zq5VarM.getValue();
            if (list == null) {
                list = ge2.X;
            }
            boolean zG = b33Var.g(list);
            Object objP9 = b33Var.P();
            Object obj9 = objP9;
            if (zG || objP9 == obj6) {
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                    arrayList.add(n72.d0((xb8) it.next()));
                }
                b33Var.k0(arrayList);
                obj9 = arrayList;
            }
            List list2 = (List) obj9;
            boolean zG2 = b33Var.g(list);
            Object objP10 = b33Var.P();
            if (zG2 || objP10 == obj6) {
                HashSet hashSet = new HashSet();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    hashSet.add(((xb8) it2.next()).a);
                    obj6 = obj6;
                }
                obj = obj6;
                b33Var.k0(hashSet);
                obj2 = hashSet;
            } else {
                obj = obj6;
                obj2 = objP10;
            }
            HashSet hashSet2 = (HashSet) obj2;
            String strI = un9.i(R.string.local_title, b33Var);
            th6 th6Var = wp7Var.b;
            fc5 fc5VarC = th6Var.c();
            boolean z = (fc5VarC == null || (str = fc5VarC.a) == null || !hashSet2.contains(str)) ? false : true;
            float fA = ((r02) b33Var.k(jg1.i)).a();
            mp2 mp2Var = l68.c;
            b85 b85VarC = de0.c(t.j0, false);
            bq bqVar3 = bqVar;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = B(b33Var, mp2Var);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            f13 f13Var2 = p74.W0;
            if (z2) {
                b33Var.l(f13Var2);
            } else {
                b33Var.n0();
            }
            String str2 = strI;
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            if (((Boolean) pb6Var2.a.getValue()).booleanValue()) {
                b33Var.b0(1878474058);
                z46 z46VarR = sp8.r(x46Var, b33Var, 2);
                boolean z3 = z;
                boolean zI7 = b33Var.i(list) | b33Var.g(zq5VarN) | b33Var.h(z) | b33Var.i(th6Var) | b33Var.i(context) | b33Var.i(im1Var) | b33Var.i(list2) | b33Var.g(str2) | b33Var.i(bqVar3) | b33Var.g(pj8VarV1) | b33Var.g(pj8VarV12) | b33Var.g(zq5VarM);
                Object objP11 = b33Var.P();
                if (zI7) {
                    obj3 = obj;
                } else {
                    obj3 = obj;
                    if (objP11 != obj3) {
                        str2 = str2;
                    }
                    h13 h13Var = (h13) objP11;
                    obj4 = obj8;
                    obj5 = obj3;
                    e32.b(mp2Var, wb4Var, z46VarR, false, null, null, null, false, null, h13Var, b33Var, 6, 504);
                    o42.i(wb4Var, sp8.y(b33Var), x46Var.a(), b33Var, 6, 0);
                    b33Var.q(false);
                }
                str2 = str2;
                Object hk5Var = new hk5(list, zq5VarN, z3, th6Var, context, im1Var, list2, str2, bqVar3, pj8VarV12, pj8VarV1, zq5VarM);
                b33Var.k0(hk5Var);
                objP11 = hk5Var;
                h13 h13Var2 = (h13) objP11;
                obj4 = obj8;
                obj5 = obj3;
                e32.b(mp2Var, wb4Var, z46VarR, false, null, null, null, false, null, h13Var2, b33Var, 6, 504);
                o42.i(wb4Var, sp8.y(b33Var), x46Var.a(), b33Var, 6, 0);
                b33Var.q(false);
            } else {
                b33Var.b0(1878184084);
                ll5 ll5VarE0 = rr5.e0(mp2Var, sp8.r(x46Var, b33Var, 2));
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = B(b33Var, ll5VarE0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(f13Var2);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, ka1VarA);
                nl8.B(b33Var, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB2);
                kz7.u(pb6Var2, f13Var, b33Var, 0);
                b33Var.q(true);
                b33Var.q(false);
                obj4 = obj8;
                obj5 = obj;
            }
            wp7Var2 = wp7Var;
            yq yqVar = wp7Var2.f;
            boolean zI8 = b33Var.i(obj4) | b33Var.d(fA);
            Object objP12 = b33Var.P();
            if (zI8 || objP12 == obj5) {
                objP12 = new qz2(obj4, fA, (byte) 2);
                b33Var.k0(objP12);
            }
            sp8.e(str2, yqVar, (f13) objP12, null, null, null, false, false, null, null, b33Var, 6, 0, 1016);
            b33Var.q(true);
        } else {
            wp7Var2 = wp7Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wv4(wp7Var2, i2, (byte) 4);
        }
    }

    public static final ll5 e(ll5 ll5Var, v13 v13Var) {
        return ll5Var.c(new pa(v13Var));
    }

    public static boolean f(String str, String str2) {
        str2.getClass();
        String strH = j79.h(str);
        String strH2 = j79.h(str2);
        if (strH.length() == 0 || strH2.length() == 0) {
            return false;
        }
        return j79.c(strH, strH2) || j79.c(strH2, strH);
    }

    public static ll5 g(ll5 ll5Var, ej4 ej4Var) {
        return ll5Var.c(new k80(0L, ej4Var, oz.z, 1));
    }

    public static final ll5 h(ll5 ll5Var, long j2, p08 p08Var) {
        return ll5Var.c(new k80(j2, null, p08Var, 2));
    }

    public static ll5 i(long j2, ll5 ll5Var) {
        return h(ll5Var, j2, oz.z);
    }

    public static final ll5 j(ll5 ll5Var, float f2, long j2, p08 p08Var) {
        return ll5Var.c(new qd0(f2, new nb8(j2), p08Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final d36 k(jo0 jo0Var, sn8 sn8Var, Map map) {
        LinkedHashMap linkedHashMap;
        d36 d36Var;
        Object obj;
        hr0 hr0Var;
        ok3 ok3Var;
        ir0 ir0VarD;
        String str = jo0Var.a;
        LinkedHashMap linkedHashMap2 = sn8Var.i0;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        Iterator it = ((b65) sn8Var.j0.entrySet()).iterator();
        do {
            int i2 = 1;
            d36 d36Var2 = null;
            if (!it.hasNext()) {
                ArrayList arrayList2 = sn8Var.l0;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    d36 d36Var3 = d36Var2;
                    ir0 ir0Var = (ir0) obj2;
                    ArrayList arrayList3 = ir0Var.b;
                    int i4 = ir0Var.a;
                    ArrayList arrayList4 = arrayList2;
                    if (arrayList3.size() == i2) {
                        Surface surface = (Surface) map.get(new tn8(i4));
                        if (surface != null) {
                            linkedHashMap4.put(new h36(((rn8) i81.i1(arrayList3)).a), surface);
                        }
                        d36Var2 = d36Var3;
                        arrayList2 = arrayList4;
                    } else {
                        int size2 = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj3 = arrayList3.get(i5);
                            i5++;
                            int i6 = size2;
                            rn8 rn8Var = (rn8) obj3;
                            Object obj4 = linkedHashMap2.get(rn8Var);
                            if (obj4 == null) {
                                qi0.p("Required value was null.");
                                return d36Var3;
                            }
                            LinkedHashMap linkedHashMap6 = linkedHashMap2;
                            OutputConfiguration outputConfiguration = (OutputConfiguration) linkedHashMap5.get((qn8) obj4);
                            Surface surface2 = outputConfiguration != null ? outputConfiguration.getSurface() : (Surface) map.get(new tn8(i4));
                            if (surface2 != null) {
                                linkedHashMap4.put(new h36(rn8Var.a), surface2);
                                size = size;
                            }
                            size2 = i6;
                            linkedHashMap2 = linkedHashMap6;
                        }
                        d36Var2 = d36Var3;
                        arrayList2 = arrayList4;
                        i2 = 1;
                    }
                }
                d36 d36Var4 = d36Var2;
                Iterator it2 = sn8Var.h0.iterator();
                d36 d36Var5 = d36Var4;
                while (it2.hasNext()) {
                    qn8 qn8Var = (qn8) it2.next();
                    ArrayList arrayList5 = qn8Var.m;
                    ArrayList arrayList6 = qn8Var.m;
                    js5 js5Var = qn8Var.f;
                    Integer num = qn8Var.e;
                    String str2 = qn8Var.d;
                    Iterator it3 = it2;
                    ArrayList arrayList7 = new ArrayList();
                    int size3 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Object obj5 = arrayList5.get(i7);
                        int i8 = i7 + 1;
                        int i9 = size3;
                        Surface surface3 = (Surface) map.get(new tn8(((ir0) obj5).a));
                        if (surface3 != null) {
                            arrayList7.add(surface3);
                        }
                        i7 = i8;
                        size3 = i9;
                    }
                    OutputConfiguration outputConfiguration2 = (OutputConfiguration) linkedHashMap5.get(qn8Var);
                    LinkedHashMap linkedHashMap7 = linkedHashMap5;
                    if (outputConfiguration2 == null) {
                        linkedHashMap = linkedHashMap4;
                        if (js5Var != null) {
                            d36Var = d36Var5;
                            obj = "! Missing surfaces for ";
                            if (arrayList7.size() != arrayList5.size()) {
                                Size size4 = qn8Var.b;
                                js5Var.getClass();
                                jj jjVarM = n69.m(null, null, js5Var, qn8Var.g, qn8Var.h, qn8Var.i, qn8Var.j, qn8Var.l, size4, arrayList6.size() > 1, num != null ? num.intValue() : -1, !tt3.o0(str2, str) ? str2 : d36Var4, 2);
                                if (jjVarM == null) {
                                    Log.w("CXCP", "Failed to create AndroidOutputConfiguration for " + qn8Var);
                                } else {
                                    arrayList.add(jjVarM);
                                    int size5 = arrayList5.size();
                                    int i10 = 0;
                                    while (i10 < size5) {
                                        Object obj6 = arrayList5.get(i10);
                                        i10++;
                                        linkedHashMap3.put(new tn8(((ir0) obj6).a), jjVarM);
                                    }
                                }
                            }
                        } else {
                            obj = "! Missing surfaces for ";
                            d36Var = d36Var5;
                        }
                        if (arrayList7.size() != arrayList5.size()) {
                            ArrayList arrayList8 = new ArrayList();
                            int size6 = arrayList5.size();
                            int i11 = 0;
                            while (i11 < size6) {
                                Object obj7 = arrayList5.get(i11);
                                i11++;
                                if (!map.containsKey(new tn8(((ir0) obj7).a))) {
                                    arrayList8.add(obj7);
                                }
                            }
                            df5.o("Surfaces are not yet available for ", qn8Var, obj, arrayList8, "!");
                            return d36Var4;
                        }
                        jj jjVarM2 = n69.m((Surface) i81.J0(arrayList7), null, null, qn8Var.g, qn8Var.h, qn8Var.i, qn8Var.j, qn8Var.l, qn8Var.b, arrayList6.size() > 1, num != null ? num.intValue() : -1, !tt3.o0(str2, str) ? str2 : d36Var4, 6);
                        if (jjVarM2 == 0) {
                            Log.w("CXCP", "Failed to create AndroidOutputConfiguration for " + qn8Var);
                        } else {
                            try {
                                for (Surface surface4 : i81.F0(arrayList7, 1)) {
                                    surface4.getClass();
                                    jjVarM2.X.addSurface(surface4);
                                }
                                hr0Var = jo0Var.e;
                            } catch (IllegalArgumentException e2) {
                                Log.e("CXCP", "Failed to add Surfaces to " + jjVarM2, e2);
                            }
                            if (hr0Var != null) {
                                ir0 ir0Var2 = (ir0) sn8Var.Z.get(hr0Var);
                                if (ir0Var2 == null) {
                                    qi0.p("Postview Stream in StreamGraph cannot be null for reprocessing request");
                                    return d36Var4;
                                }
                                if (d36Var == null && arrayList5.contains(ir0Var2)) {
                                    d36Var5 = jjVarM2;
                                    it2 = it3;
                                    linkedHashMap5 = linkedHashMap7;
                                    linkedHashMap4 = linkedHashMap;
                                } else {
                                    arrayList.add(jjVarM2);
                                }
                            } else {
                                arrayList.add(jjVarM2);
                            }
                            it2 = it3;
                            linkedHashMap5 = linkedHashMap7;
                            linkedHashMap4 = linkedHashMap;
                            d36Var5 = d36Var;
                        }
                    } else {
                        if (arrayList7.size() != arrayList5.size()) {
                            ArrayList arrayList9 = new ArrayList();
                            int size7 = arrayList5.size();
                            int i12 = 0;
                            while (i12 < size7) {
                                Object obj8 = arrayList5.get(i12);
                                i12++;
                                if (!map.containsKey(new tn8(((ir0) obj8).a))) {
                                    arrayList9.add(obj8);
                                }
                            }
                            df5.o("Surfaces are not yet available for ", qn8Var, "! Missing surfaces for ", arrayList9, "!");
                            return d36Var4;
                        }
                        arrayList.add(new jj(outputConfiguration2));
                        linkedHashMap = linkedHashMap4;
                        d36Var = d36Var5;
                    }
                    it2 = it3;
                    linkedHashMap5 = linkedHashMap7;
                    linkedHashMap4 = linkedHashMap;
                    d36Var5 = d36Var;
                }
                return new d36(arrayList, linkedHashMap3, d36Var5, linkedHashMap4);
            }
            Map.Entry entry = (Map.Entry) it.next();
            int i13 = ((tn8) entry.getKey()).a;
            ok3Var = (ok3) entry.getValue();
            ir0VarD = sn8Var.d(i13);
            if (ir0VarD == null) {
                qi0.p("Required value was null.");
                return null;
            }
        } while (ir0VarD.b.size() == 1);
        if (Build.VERSION.SDK_INT < 31) {
            qi0.n("Cannot configure multiple outputs pre-S!");
            return null;
        }
        Object objE = ok3Var.e(gj.class);
        if (objE == null) {
            qi0.p("Required value was null.");
            return null;
        }
        throw null;
    }

    public static boolean l(zz zzVar) {
        if (zzVar.a == -1 || zzVar.b == -1) {
            return false;
        }
        int i2 = zzVar.c;
        return i2 == 2 || i2 == 4;
    }

    public static void m(as1 as1Var) {
        if (as1Var != null) {
            try {
                as1Var.close();
            } catch (IOException unused) {
            }
        }
    }

    public static ll5 n(ll5 ll5Var, x13 x13Var) {
        return ll5Var.c(new jf1(x13Var));
    }

    public static final ll5 o(ll5 ll5Var, kv2 kv2Var) {
        return ll5Var.c(new lv2(kv2Var));
    }

    public static zj0 p(int i2) {
        cy2 cy2Var = cy2.k;
        float fA0 = rr5.a0((i2 >> 16) & 255);
        float fA02 = rr5.a0((i2 >> 8) & 255);
        float fA03 = rr5.a0(i2 & 255);
        double[][] dArr = rr5.l;
        double d2 = fA0;
        double[] dArr2 = dArr[0];
        double d3 = fA02;
        double d4 = fA03;
        double d5 = (dArr2[2] * d4) + (dArr2[1] * d3) + (dArr2[0] * d2);
        double[] dArr3 = dArr[1];
        double d6 = (dArr3[2] * d4) + (dArr3[1] * d3) + (dArr3[0] * d2);
        double[] dArr4 = dArr[2];
        float[] fArr = {(float) d5, (float) d6, (float) ((d4 * dArr4[2]) + (d3 * dArr4[1]) + (d2 * dArr4[0]))};
        float[][] fArr2 = rr5.i;
        float f2 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f3 = fArr3[0] * f2;
        float f4 = fArr[1];
        float f5 = (fArr3[1] * f4) + f3;
        float f6 = fArr[2];
        float f7 = (fArr3[2] * f6) + f5;
        float[] fArr4 = fArr2[1];
        float f8 = (fArr4[2] * f6) + (fArr4[1] * f4) + (fArr4[0] * f2);
        float[] fArr5 = fArr2[2];
        float f9 = (f6 * fArr5[2]) + (f4 * fArr5[1]) + (f2 * fArr5[0]);
        float[] fArr6 = cy2Var.g;
        float f10 = cy2Var.e;
        float f11 = cy2Var.b;
        float f12 = fArr6[0] * f7;
        float f13 = fArr6[1] * f8;
        float f14 = fArr6[2] * f9;
        float f15 = cy2Var.h;
        float fPow = (float) Math.pow((Math.abs(f12) * f15) / 100.0f, 0.41999998688697815d);
        float fPow2 = (float) Math.pow((Math.abs(f13) * f15) / 100.0f, 0.41999998688697815d);
        float fPow3 = (float) Math.pow((Math.abs(f14) * f15) / 100.0f, 0.41999998688697815d);
        float fSignum = ((Math.signum(f12) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f13) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f14) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        float f16 = ((((-12.0f) * fSignum2) + (fSignum * 11.0f)) + fSignum3) / 11.0f;
        float fC = wl1.C(fSignum3, 2.0f, fSignum + fSignum2, 9.0f);
        float f17 = fSignum2 * 20.0f;
        float f18 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f17)) / 20.0f;
        float f19 = (((fSignum * 40.0f) + f17) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(fC, f16)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f20 = fAtan2;
        float f21 = (f20 * 3.1415927f) / 180.0f;
        float fPow4 = ((float) Math.pow((f19 * cy2Var.c) / f11, cy2Var.j * f10)) * 100.0f;
        float fPow5 = ((float) Math.pow(((((((((float) Math.cos((((((double) f20) < 20.14d ? 360.0f + f20 : f20) * 3.1415927f) / 180.0f) + 2.0f)) + 3.8f) * 0.25f) * 3846.1538f) * cy2Var.f) * cy2Var.d) * ((float) Math.sqrt((fC * fC) + (f16 * f16)))) / (f18 + 0.305f), 0.8999999761581421d)) * ((float) Math.pow(1.64f - ((float) Math.pow(0.28999999165534973d, cy2Var.a)), 0.7300000190734863d)) * ((float) Math.sqrt(fPow4 / 100.0f));
        float f22 = cy2Var.i * fPow5;
        Math.sqrt((r3 * f10) / (f11 + 4.0f));
        float f23 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f22 * 0.0228f) + 1.0f)) * 43.85965f;
        double d7 = f21;
        return new zj0(f20, fPow5, fPow4, f23, fLog * ((float) Math.cos(d7)), fLog * ((float) Math.sin(d7)));
    }

    public static zj0 q(float f2, float f3, float f4) {
        float f5 = cy2.k.i * f3;
        Math.sqrt(((f3 / ((float) Math.sqrt(f2 / 100.0d))) * r0.e) / (r0.b + 4.0f));
        float f6 = (1.7f * f2) / ((0.007f * f2) + 1.0f);
        float fLog = ((float) Math.log((f5 * 0.0228d) + 1.0d)) * 43.85965f;
        double d2 = (3.1415927f * f4) / 180.0f;
        return new zj0(f4, f3, f2, f6, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public static xl1 r(xl1 xl1Var, yl1 yl1Var) {
        yl1Var.getClass();
        if (tt3.o0(xl1Var.getKey(), yl1Var)) {
            return xl1Var;
        }
        return null;
    }

    public static void s(int i2, i86 i86Var) {
        i86Var.K(7);
        byte[] bArr = i86Var.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i2 >> 16) & 255);
        bArr[5] = (byte) ((i2 >> 8) & 255);
        bArr[6] = (byte) (i2 & 255);
    }

    public static final hl3 t() {
        hl3 hl3Var = p;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Backup", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(19.0f, 11.0f);
        w86VarD.e(0.0f, -3.87f, -3.13f, -7.0f, -7.0f, -7.0f);
        w86VarD.d(8.78f, 4.0f, 6.07f, 6.18f, 5.26f, 9.15f);
        w86VarD.d(2.82f, 9.71f, 1.0f, 11.89f, 1.0f, 14.5f);
        w86VarD.d(1.0f, 17.54f, 3.46f, 20.0f, 6.5f, 20.0f);
        w86VarD.e(1.76f, 0.0f, 10.25f, 0.0f, 12.0f, 0.0f);
        w86VarD.i(0.0f, 0.0f);
        w86VarD.e(2.49f, -0.01f, 4.5f, -2.03f, 4.5f, -4.52f);
        w86VarD.d(23.0f, 13.15f, 21.25f, 11.26f, 19.0f, 11.0f);
        w86VarD.c();
        w86VarD.j(13.0f, 13.0f);
        w86VarD.n(2.0f);
        w86VarD.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86VarD.g(0.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86VarD.n(-2.0f);
        w86VarD.f(9.21f);
        w86VarD.e(-0.45f, 0.0f, -0.67f, -0.54f, -0.35f, -0.85f);
        w86VarD.i(2.79f, -2.79f);
        w86VarD.e(0.2f, -0.2f, 0.51f, -0.2f, 0.71f, 0.0f);
        w86VarD.i(2.79f, 2.79f);
        w86VarD.e(0.31f, 0.31f, 0.09f, 0.85f, -0.35f, 0.85f);
        w86VarD.f(13.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        p = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 u() {
        hl3 hl3Var = q;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Coffee", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(18.5f, 3.0f);
        w86Var.f(6.0f);
        w86Var.d(4.9f, 3.0f, 4.0f, 3.9f, 4.0f, 5.0f);
        w86Var.n(5.71f);
        w86Var.e(0.0f, 3.83f, 2.95f, 7.18f, 6.78f, 7.29f);
        w86Var.e(3.96f, 0.12f, 7.22f, -3.06f, 7.22f, -7.0f);
        w86Var.n(-1.0f);
        w86Var.g(0.5f);
        w86Var.e(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        w86Var.k(20.43f, 3.0f, 18.5f, 3.0f);
        w86Var.c();
        w86Var.j(16.0f, 5.0f);
        w86Var.n(3.0f);
        w86Var.f(6.0f);
        w86Var.m(5.0f);
        w86Var.f(16.0f);
        w86Var.c();
        w86Var.j(18.5f, 8.0f);
        w86Var.f(18.0f);
        w86Var.m(5.0f);
        w86Var.g(0.5f);
        w86Var.d(19.33f, 5.0f, 20.0f, 5.67f, 20.0f, 6.5f);
        w86Var.k(19.33f, 8.0f, 18.5f, 8.0f);
        um2.x(w86Var, 5.0f, 19.0f, 14.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86Var.n(0.0f);
        w86Var.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86Var.f(5.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86Var.n(0.0f);
        w86Var.d(4.0f, 19.45f, 4.45f, 19.0f, 5.0f, 19.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        q = hl3VarD;
        return hl3VarD;
    }

    public static float v(ByteBuffer byteBuffer, boolean z, boolean z2) {
        if (z2) {
            if (z) {
                return byteBuffer.getShort();
            }
            float f2 = byteBuffer.getFloat();
            return ao9.g(f2 * (f2 < 0.0f ? 32768 : 32767), -32768.0f, 32767.0f);
        }
        if (!z) {
            return byteBuffer.getFloat();
        }
        short s = byteBuffer.getShort();
        return s / (s < 0 ? 32768 : 32767);
    }

    public static final ll5 w(ll5 ll5Var, mt3 mt3Var) {
        return ll5Var.c(new it3(mt3Var));
    }

    public static final ArrayList x(h34 h34Var) {
        List listR = ym8.r(h34Var);
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            h34 h34VarF = ym8.f((h34) it.next(), "musicShelfRenderer");
            nb3 nb3Var = null;
            if (h34VarF != null) {
                String strY = ym8.y(ym8.f(h34VarF, "title"));
                if (strY == null) {
                    strY = "";
                }
                List listR2 = ym8.r(ym8.f(h34VarF, "contents"));
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = listR2.iterator();
                while (it2.hasNext()) {
                    sp5 sp5VarA = c14.a((h34) it2.next());
                    oc9 oc9Var = sp5VarA instanceof oc9 ? (oc9) sp5VarA : null;
                    if (oc9Var != null) {
                        arrayList2.add(oc9Var);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    nb3Var = new nb3(strY, arrayList2);
                }
            }
            if (nb3Var != null) {
                arrayList.add(nb3Var);
            }
        }
        return arrayList;
    }

    public static boolean y(int i2, boolean z) {
        if ((i2 >>> 8) == 3368816) {
            return true;
        }
        if (i2 == 1751476579 && z) {
            return true;
        }
        for (int i3 = 0; i3 < 29; i3++) {
            if (j[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    public static Long z(String str) {
        Object tg7Var;
        Object tg7Var2;
        Object tg7Var3;
        String strA;
        List listR0 = rp8.r0(str, new char[]{'.'});
        if (listR0.size() == 3) {
            try {
                byte[] bArrDecode = Base64.getUrlDecoder().decode(rp8.j0((String) listR0.get(1), ((((String) listR0.get(1)).length() + 3) / 4) * 4, '='));
                bArrDecode.getClass();
                tg7Var = new String(bArrDecode, cx0.a);
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            String str2 = (String) tg7Var;
            if (str2 != null) {
                try {
                    Object objD = ls.b.d(str2);
                    tg7Var2 = objD instanceof x34 ? (x34) objD : null;
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (tg7Var2 instanceof tg7) {
                    tg7Var2 = null;
                }
                x34 x34Var = (x34) tg7Var2;
                if (x34Var != null) {
                    try {
                        h34 h34Var = (h34) x34Var.get("exp");
                        tg7Var3 = (h34Var == null || (strA = i34.g(h34Var).a()) == null) ? null : zp8.Q(strA);
                    } catch (Throwable th3) {
                        tg7Var3 = new tg7(th3);
                    }
                    if (tg7Var3 instanceof tg7) {
                        tg7Var3 = null;
                    }
                    Long l2 = (Long) tg7Var3;
                    if (l2 != null) {
                        return Long.valueOf(l2.longValue() * 1000);
                    }
                }
            }
        }
        return null;
    }
}
