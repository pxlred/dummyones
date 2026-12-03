package defpackage;

import ai.onnxruntime.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class m52 {
    public static hl3 a;
    public static hl3 b;
    public static hl3 c;
    public static volatile ce1 d;
    public static hl3 e;

    public static final hl3 A() {
        hl3 hl3Var = e;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Radio", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(3.24f, 6.15f);
        w86VarD.d(2.51f, 6.43f, 2.0f, 7.17f, 2.0f, 8.0f);
        w86VarD.n(12.0f);
        w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.g(16.0f);
        w86VarD.e(1.11f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.h(22.0f, 8.0f);
        w86VarD.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.h(8.3f, 6.0f);
        w86VarD.i(7.43f, -3.0f);
        w86VarD.e(0.46f, -0.19f, 0.68f, -0.71f, 0.49f, -1.17f);
        w86VarD.e(-0.19f, -0.46f, -0.71f, -0.68f, -1.17f, -0.49f);
        w86VarD.h(3.24f, 6.15f);
        w86VarD.c();
        w86VarD.j(7.0f, 20.0f);
        w86VarD.e(-1.66f, 0.0f, -3.0f, -1.34f, -3.0f, -3.0f);
        w86VarD.l(1.34f, -3.0f, 3.0f, -3.0f);
        w86VarD.l(3.0f, 1.34f, 3.0f, 3.0f);
        w86VarD.l(-1.34f, 3.0f, -3.0f, 3.0f);
        w86VarD.c();
        w86VarD.j(20.0f, 12.0f);
        w86VarD.g(-2.0f);
        w86VarD.n(-1.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.n(1.0f);
        w86VarD.h(4.0f, 12.0f);
        w86VarD.h(4.0f, 9.0f);
        w86VarD.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarD.g(14.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.n(3.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        e = hl3VarD;
        return hl3VarD;
    }

    public static final kz4 B(kz4 kz4Var) {
        p74 p74Var = kz4Var.y0.y0;
        while (true) {
            p74 p74VarU = p74Var.u();
            p74 p74Var2 = null;
            if ((p74VarU != null ? p74VarU.l0 : null) == null) {
                kz4 kz4VarY1 = ((yv5) p74Var.J0.e).y1();
                kz4VarY1.getClass();
                return kz4VarY1;
            }
            p74 p74VarU2 = p74Var.u();
            if (p74VarU2 != null) {
                p74Var2 = p74VarU2.l0;
            }
            p74Var2.getClass();
            p74 p74VarU3 = p74Var.u();
            p74VarU3.getClass();
            p74Var = p74VarU3.l0;
            p74Var.getClass();
        }
    }

    public static final String C(fc5 fc5Var) {
        fc5Var.getClass();
        CharSequence charSequence = fc5Var.d.a;
        String string = charSequence != null ? charSequence.toString() : null;
        return string == null ? "" : string;
    }

    public static final boolean D(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[9];
        float f11 = fArr[10];
        float f12 = fArr[11];
        float f13 = fArr[12];
        float f14 = fArr[13];
        float f15 = fArr[14];
        float f16 = fArr[15];
        float f17 = (f * f6) - (f2 * f5);
        float f18 = (f * f7) - (f3 * f5);
        float f19 = (f * f8) - (f4 * f5);
        float f20 = (f2 * f7) - (f3 * f6);
        float f21 = (f2 * f8) - (f4 * f6);
        float f22 = (f3 * f8) - (f4 * f7);
        float f23 = (f9 * f14) - (f10 * f13);
        float f24 = (f9 * f15) - (f11 * f13);
        float f25 = (f9 * f16) - (f12 * f13);
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f11 * f16) - (f12 * f15);
        float f29 = (f22 * f23) + (((f20 * f25) + ((f19 * f26) + ((f17 * f28) - (f18 * f27)))) - (f21 * f24));
        if (f29 != 0.0f) {
            float f30 = 1.0f / f29;
            fArr2[0] = yf9.a(f8, f26, (f6 * f28) - (f7 * f27), f30);
            fArr2[1] = yf9.i(f4, f26, (f3 * f27) + ((-f2) * f28), f30);
            fArr2[2] = yf9.a(f16, f20, (f14 * f22) - (f15 * f21), f30);
            fArr2[3] = yf9.i(f12, f20, (f11 * f21) + ((-f10) * f22), f30);
            float f31 = -f5;
            fArr2[4] = yf9.i(f8, f24, (f7 * f25) + (f31 * f28), f30);
            fArr2[5] = yf9.a(f4, f24, (f28 * f) - (f3 * f25), f30);
            float f32 = -f13;
            fArr2[6] = yf9.i(f16, f18, (f15 * f19) + (f32 * f22), f30);
            fArr2[7] = yf9.a(f12, f18, (f9 * f22) - (f11 * f19), f30);
            fArr2[8] = yf9.a(f8, f23, (f5 * f27) - (f6 * f25), f30);
            fArr2[9] = yf9.i(f4, f23, (f25 * f2) + ((-f) * f27), f30);
            fArr2[10] = yf9.a(f16, f17, (f13 * f21) - (f14 * f19), f30);
            fArr2[11] = yf9.i(f12, f17, (f19 * f10) + ((-f9) * f21), f30);
            fArr2[12] = yf9.i(f7, f23, (f6 * f24) + (f31 * f26), f30);
            fArr2[13] = yf9.a(f3, f23, (f * f26) - (f2 * f24), f30);
            fArr2[14] = yf9.i(f15, f17, (f14 * f18) + (f32 * f20), f30);
            fArr2[15] = yf9.a(f11, f17, (f9 * f20) - (f10 * f18), f30);
        }
        return !(f29 == 0.0f);
    }

    public static final boolean E(p74 p74Var) {
        int iOrdinal = p74Var.K0.d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            k91.d();
                            return false;
                        }
                        p74 p74VarU = p74Var.u();
                        if (p74VarU != null) {
                            return E(p74VarU);
                        }
                        qi0.n("no parent for idle node");
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean F(fc5 fc5Var) {
        fc5Var.getClass();
        String str = fc5Var.a;
        str.getClass();
        return zp8.N(str, "local:", false);
    }

    public static final boolean G(dk7 dk7Var) {
        long j = dk7Var.e;
        return (j >>> 32) == (4294967295L & j) && j == dk7Var.f && j == dk7Var.g && j == dk7Var.h;
    }

    public static kx7 H(v13 v13Var) {
        kx7 kx7Var = new kx7();
        kx7Var.Z = a52.u(kx7Var, kx7Var, v13Var);
        return kx7Var;
    }

    public static dm5 I(ExecutorService executorService) {
        return executorService instanceof dm5 ? (dm5) executorService : executorService instanceof ScheduledExecutorService ? new gm5((ScheduledExecutorService) executorService) : new dm5(executorService);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c22 J(nd6 nd6Var) {
        String str;
        sp5 ytVar;
        nd6Var.getClass();
        String str2 = nd6Var.c;
        String str3 = nd6Var.e;
        List listD = xk1.d(nd6Var.f);
        String str4 = nd6Var.b;
        int iHashCode = str4.hashCode();
        if (iHashCode != -1409097913) {
            if (iHashCode != 3536149) {
                if (iHashCode == 92896879 && str4.equals("album")) {
                    ytVar = new bc(nd6Var.c, nd6Var.d, r55.a0(str3 != null ? new fv(str3, null) : null), null, listD, null, 232);
                    str = null;
                }
                str = null;
            } else {
                if (str4.equals("song")) {
                    ytVar = new oc9(nd6Var.c, nd6Var.d, r55.a0(str3 != null ? new fv(str3, null) : null), null, null, listD, nd6Var.g, false, null, null, false, null, null, 130968);
                    str = null;
                }
                str = null;
            }
            ytVar = new nj6(nd6Var.c, nd6Var.d, str3 == null ? new fv(str3, str) : str, listD, (String) null, zp8.N(str2, "MPSP", false), (Integer) null, 80);
        } else {
            str = null;
            if (str4.equals("artist")) {
                ytVar = new yt(nd6Var.c, nd6Var.d, listD, (String) null, false, 24);
            } else {
                ytVar = new nj6(nd6Var.c, nd6Var.d, str3 == null ? new fv(str3, str) : str, listD, (String) null, zp8.N(str2, "MPSP", false), (Integer) null, 80);
            }
        }
        String str5 = nd6Var.a;
        if (!str4.equals("local_playlist")) {
            str2 = str;
        }
        return new c22(str5, ytVar, true, str2);
    }

    public static final void K(th6 th6Var) {
        th6Var.getClass();
        y95 y95VarB = th6Var.b();
        if (y95VarB == null) {
            return;
        }
        if (y95VarB.i() != 4) {
            th6Var.u();
            return;
        }
        la9 la9VarV0 = y95VarB.v0();
        if (la9VarV0.p()) {
            la9VarV0 = null;
        }
        y95VarB.p(la9VarV0 != null ? la9VarV0.a(y95VarB.B0()) : 0, 0L);
        y95VarB.j();
    }

    public static xd5 L(i86 i86Var) {
        i86Var.O(1);
        int iD = i86Var.D();
        long j = i86Var.b + iD;
        int i = iD / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long jU = i86Var.u();
            if (jU == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jU;
            jArrCopyOf2[i2] = i86Var.u();
            i86Var.O(2);
            i2++;
        }
        i86Var.O((int) (j - i86Var.b));
        return new xd5((Object) jArrCopyOf, (Object) jArrCopyOf2, (byte) 23);
    }

    public static final boolean M(bq bqVar, fc5 fc5Var, lf1 lf1Var) {
        String str = fc5Var != null ? fc5Var.a : null;
        b33 b33Var = (b33) lf1Var;
        boolean zG = b33Var.g(str);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = str == null ? new m6(l, (byte) 4) : bqVar.a().A().g(str);
            b33Var.k0(objP);
        }
        xb8 xb8Var = (xb8) m((js2) objP, null, b33Var, 48, 6).getValue();
        return (xb8Var != null ? xb8Var.k : null) != null;
    }

    public static final c86 N(th6 th6Var, pj8 pj8Var, lf1 lf1Var, int i, int i2) {
        th6Var.getClass();
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = new c86(th6Var.m());
            b33Var.k0(objP);
        }
        c86 c86Var = (c86) objP;
        fc5 fc5VarC = th6Var.c();
        Object[] objArr = {fc5VarC != null ? fc5VarC.a : null, Boolean.valueOf(th6Var.e()), th6Var.b(), pj8Var};
        boolean z = true;
        boolean z2 = ((((i & 14) ^ 6) > 4 && b33Var.i(th6Var)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && b33Var.f(100L)) || (i & 48) == 32);
        if ((((i & 896) ^ 384) <= 256 || !b33Var.g(pj8Var)) && (i & 384) != 256) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objP2 = b33Var.P();
        if (z3 || objP2 == zh0Var) {
            objP2 = new n0(c86Var, th6Var, 100L, pj8Var, (ek1) null);
            b33Var.k0(objP2);
        }
        mj7.Z(objArr, (v13) objP2, b33Var);
        return c86Var;
    }

    public static final m6 O(f13 f13Var) {
        return new m6(new o50((Object) f13Var, (ek1) null, (byte) 16), (byte) 8);
    }

    public static final Rect P(qs3 qs3Var) {
        return new Rect(qs3Var.a, qs3Var.b, qs3Var.c, qs3Var.d);
    }

    public static final RectF Q(qc7 qc7Var) {
        return new RectF(qc7Var.a, qc7Var.b, qc7Var.c, qc7Var.d);
    }

    public static final qc7 R(RectF rectF) {
        return new qc7(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static final sj S(List list, sj sjVar) {
        Path path;
        Path path2;
        int i;
        float f;
        int i2;
        r96 r96Var;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        List list2 = list;
        sj sjVar2 = sjVar;
        Path path3 = sjVar2.a;
        int i3 = path3.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
        sjVar2.k();
        sjVar2.l(i3);
        r96 r96Var2 = list2.isEmpty() ? z86.c : (r96) list2.get(0);
        int size = list2.size();
        float f13 = 0.0f;
        int i4 = 0;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        while (i4 < size) {
            r96 r96Var3 = (r96) list2.get(i4);
            if (r96Var3 instanceof z86) {
                sjVar2.d();
                path2 = path3;
                i = size;
                f = f13;
                i2 = i4;
                r96Var = r96Var3;
                f14 = f18;
                f16 = f14;
                f15 = f19;
                f17 = f15;
            } else {
                if (r96Var3 instanceof l96) {
                    l96 l96Var = (l96) r96Var3;
                    float f20 = l96Var.c;
                    f16 += f20;
                    float f21 = l96Var.d;
                    f17 += f21;
                    path3.rMoveTo(f20, f21);
                    path2 = path3;
                    i = size;
                    f = f13;
                    i2 = i4;
                    f18 = f16;
                    f19 = f17;
                } else {
                    if (r96Var3 instanceof d96) {
                        d96 d96Var = (d96) r96Var3;
                        float f22 = d96Var.c;
                        float f23 = d96Var.d;
                        sjVar2.h(f22, f23);
                        path2 = path3;
                        f17 = f23;
                        f19 = f17;
                        f16 = f22;
                        f18 = f16;
                    } else {
                        if (r96Var3 instanceof k96) {
                            k96 k96Var = (k96) r96Var3;
                            float f24 = k96Var.d;
                            float f25 = k96Var.c;
                            path3.rLineTo(f25, f24);
                            f16 += f25;
                            f17 += f24;
                        } else if (r96Var3 instanceof c96) {
                            c96 c96Var = (c96) r96Var3;
                            float f26 = c96Var.d;
                            float f27 = c96Var.c;
                            sjVar2.g(f27, f26);
                            path2 = path3;
                            f16 = f27;
                            f17 = f26;
                        } else if (r96Var3 instanceof j96) {
                            float f28 = ((j96) r96Var3).c;
                            path3.rLineTo(f28, f13);
                            f16 += f28;
                        } else if (r96Var3 instanceof b96) {
                            float f29 = ((b96) r96Var3).c;
                            sjVar2.g(f29, f17);
                            path2 = path3;
                            f16 = f29;
                        } else if (r96Var3 instanceof p96) {
                            float f30 = ((p96) r96Var3).c;
                            path3.rLineTo(f13, f30);
                            f17 += f30;
                        } else if (r96Var3 instanceof q96) {
                            float f31 = ((q96) r96Var3).c;
                            sjVar2.g(f16, f31);
                            path2 = path3;
                            f17 = f31;
                        } else {
                            if (r96Var3 instanceof i96) {
                                i96 i96Var = (i96) r96Var3;
                                path3.rCubicTo(i96Var.c, i96Var.d, i96Var.e, i96Var.f, i96Var.g, i96Var.h);
                                path = path3;
                                float f32 = i96Var.e + f16;
                                float f33 = i96Var.f + f17;
                                f16 += i96Var.g;
                                f17 += i96Var.h;
                                f14 = f32;
                                f15 = f33;
                            } else {
                                path = path3;
                                if (r96Var3 instanceof a96) {
                                    a96 a96Var = (a96) r96Var3;
                                    sjVar2.e(a96Var.c, a96Var.d, a96Var.e, a96Var.f, a96Var.g, a96Var.h);
                                    f7 = a96Var.e;
                                    f8 = a96Var.f;
                                    f9 = a96Var.g;
                                    f10 = a96Var.h;
                                } else {
                                    if (r96Var3 instanceof n96) {
                                        if (r96Var2.a) {
                                            f12 = f17 - f15;
                                            f11 = f16 - f14;
                                        } else {
                                            f11 = f13;
                                            f12 = f11;
                                        }
                                        n96 n96Var = (n96) r96Var3;
                                        path.rCubicTo(f11, f12, n96Var.c, n96Var.d, n96Var.e, n96Var.f);
                                        f4 = n96Var.c + f16;
                                        f5 = n96Var.d + f17;
                                        f16 += n96Var.e;
                                        f17 += n96Var.f;
                                    } else if (r96Var3 instanceof f96) {
                                        if (r96Var2.a) {
                                            f16 = (f16 * 2.0f) - f14;
                                            f17 = (2.0f * f17) - f15;
                                        }
                                        f96 f96Var = (f96) r96Var3;
                                        sjVar.e(f16, f17, f96Var.c, f96Var.d, f96Var.e, f96Var.f);
                                        f7 = f96Var.c;
                                        f8 = f96Var.d;
                                        f9 = f96Var.e;
                                        f10 = f96Var.f;
                                    } else {
                                        if (r96Var3 instanceof m96) {
                                            m96 m96Var = (m96) r96Var3;
                                            float f34 = m96Var.f;
                                            float f35 = m96Var.e;
                                            float f36 = m96Var.d;
                                            float f37 = m96Var.c;
                                            path.rQuadTo(f37, f36, f35, f34);
                                            f7 = f37 + f16;
                                            f6 = f36 + f17;
                                            f16 += f35;
                                            f17 += f34;
                                        } else if (r96Var3 instanceof e96) {
                                            e96 e96Var = (e96) r96Var3;
                                            float f38 = e96Var.f;
                                            float f39 = e96Var.e;
                                            f6 = e96Var.d;
                                            f7 = e96Var.c;
                                            path.quadTo(f7, f6, f39, f38);
                                            f17 = f38;
                                            f16 = f39;
                                        } else if (r96Var3 instanceof o96) {
                                            if (r96Var2.b) {
                                                f2 = f16 - f14;
                                                f3 = f17 - f15;
                                            } else {
                                                f2 = f13;
                                                f3 = f2;
                                            }
                                            o96 o96Var = (o96) r96Var3;
                                            float f40 = o96Var.d;
                                            float f41 = o96Var.c;
                                            path.rQuadTo(f2, f3, f41, f40);
                                            f4 = f2 + f16;
                                            f5 = f3 + f17;
                                            f16 += f41;
                                            f17 += f40;
                                        } else if (r96Var3 instanceof g96) {
                                            if (r96Var2.b) {
                                                f16 = (f16 * 2.0f) - f14;
                                                f17 = (2.0f * f17) - f15;
                                            }
                                            g96 g96Var = (g96) r96Var3;
                                            float f42 = g96Var.d;
                                            float f43 = g96Var.c;
                                            path.quadTo(f16, f17, f43, f42);
                                            path2 = path;
                                            i = size;
                                            f = f13;
                                            i2 = i4;
                                            f14 = f16;
                                            f15 = f17;
                                            r96Var = r96Var3;
                                            f16 = f43;
                                            f17 = f42;
                                        } else if (r96Var3 instanceof h96) {
                                            h96 h96Var = (h96) r96Var3;
                                            float f44 = h96Var.h + f16;
                                            float f45 = h96Var.i + f17;
                                            i2 = i4;
                                            path2 = path;
                                            f = 0.0f;
                                            i = size;
                                            p(sjVar, f16, f17, f44, f45, h96Var.c, h96Var.d, h96Var.e, h96Var.f, h96Var.g);
                                            f14 = f44;
                                            f16 = f14;
                                            f15 = f45;
                                            f17 = f15;
                                            r96Var = r96Var3;
                                        } else {
                                            path2 = path;
                                            i = size;
                                            f = f13;
                                            i2 = i4;
                                            if (!(r96Var3 instanceof y86)) {
                                                k91.d();
                                                return null;
                                            }
                                            y86 y86Var = (y86) r96Var3;
                                            float f46 = y86Var.i;
                                            float f47 = y86Var.h;
                                            r96Var = r96Var3;
                                            p(sjVar, f16, f17, f47, f46, y86Var.c, y86Var.d, y86Var.e, y86Var.f, y86Var.g);
                                            f15 = f46;
                                            f17 = f15;
                                            f14 = f47;
                                            f16 = f14;
                                        }
                                        f15 = f6;
                                        path2 = path;
                                        i = size;
                                        f = f13;
                                        i2 = i4;
                                        r96Var = r96Var3;
                                        f14 = f7;
                                    }
                                    f14 = f4;
                                    f15 = f5;
                                }
                                f15 = f8;
                                f16 = f9;
                                f17 = f10;
                                path2 = path;
                                i = size;
                                f = f13;
                                i2 = i4;
                                r96Var = r96Var3;
                                f14 = f7;
                            }
                            path2 = path;
                        }
                        path2 = path3;
                    }
                    i = size;
                    f = f13;
                    i2 = i4;
                }
                r96Var = r96Var3;
            }
            i4 = i2 + 1;
            list2 = list;
            sjVar2 = sjVar;
            path3 = path2;
            size = i;
            r96Var2 = r96Var;
            f13 = f;
        }
        return sjVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final oc9 T(fc5 fc5Var) {
        Integer numValueOf;
        String string;
        String string2;
        fc5Var.getClass();
        wc5 wc5Var = fc5Var.d;
        wc5Var.getClass();
        Bundle bundle = wc5Var.J;
        e99 e99Var = null;
        String string3 = bundle != null ? bundle.getString("artist_id") : null;
        CharSequence charSequence = wc5Var.b;
        String string4 = charSequence != null ? charSequence.toString() : null;
        if (string4 == null) {
            string4 = "";
        }
        List listS0 = rp8.s0(string4, new String[]{", "}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS0) {
            if (!rp8.e0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                r55.l0();
                throw null;
            }
            arrayList2.add(new fv((String) obj2, i == 0 ? string3 : null));
            i = i3;
        }
        CharSequence charSequence2 = wc5Var.c;
        ad adVar = (charSequence2 == null || (string2 = charSequence2.toString()) == null) ? null : new ad(string2, bundle != null ? bundle.getString("album_id") : null);
        String str = fc5Var.a;
        str.getClass();
        CharSequence charSequence3 = wc5Var.a;
        String string5 = charSequence3 != null ? charSequence3.toString() : null;
        String str2 = string5 == null ? "" : string5;
        if (bundle != null) {
            int i4 = bundle.getInt("duration_sec");
            numValueOf = i4 > 0 ? Integer.valueOf(i4) : null;
        }
        Uri uri = wc5Var.n;
        if (uri != null && (string = uri.toString()) != null) {
            e99Var = new e99(string, 720, 720);
        }
        return new oc9(str, str2, arrayList2, adVar, numValueOf, r55.a0(e99Var), false, false, null, null, false, null, null, 131008);
    }

    public static final void U(bq bqVar, fc5 fc5Var, boolean z) {
        bqVar.getClass();
        fc5Var.getClass();
        String str = fc5Var.a;
        str.getClass();
        rr5.Y(bqVar.b, null, null, new gj6(bqVar, z, str, fc5Var, null), 3);
    }

    public static ah9 V(float f, float f2, int i) {
        if (f2 <= 0.0f) {
            return ah9.d;
        }
        double d2 = f;
        float fCos = (float) (0.5d - (Math.cos(((((Integer.MAX_VALUE & i) % 3) + 1) * 6.283185307179586d) * d2) * 0.5d));
        float fY = Y(d2, 1, (i % 7) * 0.9d);
        return new ah9(1.0f - ((fCos * 0.45f) * f2), (0.14f * fY * f2) + 1.0f, fY * 7.0f * f2);
    }

    public static final long W(long j, long j2) {
        int iD;
        int iF = q79.f(j);
        int iE = q79.e(j);
        if ((q79.f(j2) < q79.e(j)) && (q79.f(j) < q79.e(j2))) {
            if ((q79.f(j2) <= q79.f(j)) && (q79.e(j) <= q79.e(j2))) {
                iF = q79.f(j2);
                iE = iF;
            } else {
                if ((q79.f(j) <= q79.f(j2)) && (q79.e(j2) <= q79.e(j))) {
                    iD = q79.d(j2);
                } else {
                    int iF2 = q79.f(j2);
                    if (iF >= q79.e(j2) || iF2 > iF) {
                        iE = q79.f(j2);
                    } else {
                        iF = q79.f(j2);
                        iD = q79.d(j2);
                    }
                }
                iE -= iD;
            }
        } else if (iE > q79.f(j2)) {
            iF -= q79.d(j2);
            iD = q79.d(j2);
            iE -= iD;
        }
        return or8.a(iF, iE);
    }

    public static final void X(qw7 qw7Var, int i, zp7 zp7Var) {
        qw7 qw7Var2;
        dr5 dr5Var = new dr5(new qw7[16]);
        List listI = qw7Var.i(false, false);
        while (true) {
            dr5Var.d(dr5Var.Z, listI);
            while (true) {
                int i2 = dr5Var.Z;
                if (i2 == 0) {
                    return;
                }
                qw7Var2 = (qw7) dr5Var.k(i2 - 1);
                boolean zV = rr5.V(qw7Var2);
                lw7 lw7Var = qw7Var2.d;
                tq5 tq5Var = lw7Var.X;
                if (!zV && !tq5Var.c(tw7.j)) {
                    yv5 yv5VarD = qw7Var2.d();
                    if (yv5VarD == null) {
                        throw wl1.e("Expected semantics node to have a coordinator.");
                    }
                    qs3 qs3VarM = x32.M(w02.v(yv5VarD, true));
                    if (qs3VarM.a < qs3VarM.c && qs3VarM.b < qs3VarM.d) {
                        Object objG = lw7Var.X.g(kw7.e);
                        if (objG == null) {
                            objG = null;
                        }
                        v13 v13Var = (v13) objG;
                        Object objG2 = tq5Var.g(tw7.x);
                        yp7 yp7Var = (yp7) (objG2 != null ? objG2 : null);
                        if (v13Var == null || yp7Var == null || ((Number) yp7Var.b.a()).floatValue() <= 0.0f) {
                            break;
                        }
                        int i3 = 1 + i;
                        zp7Var.b(new bq7(qw7Var2, i3, qs3VarM, yv5VarD));
                        X(qw7Var2, i3, zp7Var);
                    }
                }
            }
            listI = qw7Var2.i(false, false);
        }
    }

    public static float Y(double d2, int i, double d3) {
        double dSin = Math.sin(d3);
        return (float) ((Math.sin(((i * 6.283185307179586d) * d2) + d3) - dSin) / (Math.abs(dSin) + 1.0d));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c1 A[EDGE_INSN: B:39:0x00c1->B:25:0x0086 BREAK  A[LOOP:3: B:32:0x00a0->B:59:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList Z(List list, bj1 bj1Var) {
        int size;
        int size2;
        rs7 rs7Var;
        rs7 rs7Var2;
        list.getClass();
        bj1Var.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            l5a l5aVar = (l5a) it.next();
            m38 m38Var = l5aVar.b;
            String str = l5aVar.a;
            List listA = bj1Var.a(m38Var.b);
            if (listA.isEmpty()) {
                rs7Var2 = null;
            } else {
                m38 m38VarA = m38.a(l5aVar.b, listA);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listA) {
                    if (obj instanceof oc9) {
                        arrayList2.add(obj);
                    }
                }
                if (arrayList2.size() != listA.size()) {
                    size = arrayList2.size();
                    size2 = listA.size();
                    int i = 0;
                    ss7 ss7Var = ss7.n0;
                    if (size != size2) {
                        rs7Var = new rs7(str, ss7Var, listA, arrayList2, null, null, null, null, m38VarA, false, null, 3824);
                        rs7Var2 = rs7Var;
                    } else {
                        if (!arrayList2.isEmpty()) {
                            int size3 = arrayList2.size();
                            while (i < size3) {
                                Object obj2 = arrayList2.get(i);
                                i++;
                                oc9 oc9Var = (oc9) obj2;
                                if (!oc9Var.h || oc9Var.k) {
                                    rs7Var = new rs7(str, ss7Var, listA, arrayList2, null, null, null, null, m38VarA, false, null, 3824);
                                    break;
                                }
                            }
                        }
                        rs7Var = new rs7(str, ss7Var, listA, arrayList2, null, null, null, null, m38VarA, false, null, 2800);
                        rs7Var2 = rs7Var;
                    }
                } else {
                    if (!arrayList2.isEmpty()) {
                        int size4 = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size4) {
                            Object obj3 = arrayList2.get(i2);
                            i2++;
                            if (((oc9) obj3).h) {
                                size = arrayList2.size();
                                size2 = listA.size();
                                int i3 = 0;
                                ss7 ss7Var2 = ss7.n0;
                                if (size != size2) {
                                }
                            }
                        }
                    }
                    rs7Var = new rs7(str, ss7.m0, listA, arrayList2, null, null, null, null, m38VarA, false, null, 3824);
                    rs7Var2 = rs7Var;
                }
            }
            if (rs7Var2 != null) {
                arrayList.add(rs7Var2);
            }
        }
        return arrayList;
    }

    public static eg7 a(int i, ax2 ax2Var, int i2) {
        if ((i2 & 2) != 0) {
            ax2Var = ax2.i0;
        }
        List listAsList = Arrays.asList(new yw2[0]);
        listAsList.getClass();
        return new eg7(i, ax2Var, new zw2(listAsList));
    }

    public static final void b(l0 l0Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-505779919);
        int i2 = i | (b33Var.i(l0Var) ? 32 : 16);
        byte b2 = 0;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Object[] objArr = new Object[0];
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = new do3(b2);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) f72.T(objArr, (f13) objP, b33Var, 48);
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(null, "link");
            boolean zG = b33Var.g(zq5Var);
            Object objP2 = b33Var.P();
            if (zG || objP2 == obj) {
                objP2 = new yh2(zq5Var, (byte) 17);
                b33Var.k0(objP2);
            }
            am7.a(R.string.imports_from_spotify, null, hl3VarF, false, null, null, (f13) objP2, b33Var, 3072, 242);
            hl3 hl3VarF2 = wl1.f(null, "link");
            boolean zG2 = b33Var.g(zq5Var);
            Object objP3 = b33Var.P();
            if (zG2 || objP3 == obj) {
                objP3 = new yh2(zq5Var, (byte) 18);
                b33Var.k0(objP3);
            }
            am7.a(R.string.imports_from_apple, null, hl3VarF2, false, null, null, (f13) objP3, b33Var, 3072, 242);
            String str = (String) zq5Var.getValue();
            if (str == null) {
                b33Var.b0(-943837201);
                b33Var.q(false);
            } else {
                b33Var.b0(-943837200);
                qn3 qn3VarValueOf = qn3.valueOf(str);
                boolean zG3 = b33Var.g(zq5Var);
                Object objP4 = b33Var.P();
                if (zG3 || objP4 == obj) {
                    objP4 = new yh2(zq5Var, (byte) 19);
                    b33Var.k0(objP4);
                }
                a52.f(qn3VarValueOf, l0Var, (f13) objP4, b33Var, i2 & 112);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new eo3(l0Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cf A[PHI: r5
      0x00cf: PHI (r5v28 java.lang.String) = (r5v22 java.lang.String), (r5v33 java.lang.String) binds: [B:56:0x00db, B:49:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d1  */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(th6 th6Var, iq4 iq4Var, boolean z, Map map, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        String string;
        String str;
        du4 du4VarU;
        String string2;
        il5 il5Var;
        ne1 ne1Var;
        do3 do3Var;
        ne1 ne1Var2;
        float f;
        ?? r5;
        b33 b33Var2;
        il5 il5Var2;
        b33 b33Var3;
        String string3;
        String string4;
        b33 b33Var4 = (b33) lf1Var;
        b33Var4.c0(-2038655097);
        int i2 = i | (b33Var4.i(th6Var) ? 4 : 2) | (b33Var4.g(iq4Var) ? 32 : 16) | (b33Var4.h(z) ? 256 : 128) | (b33Var4.g(map) ? 2048 : 1024) | (b33Var4.i(f13Var) ? 16384 : 8192);
        if (b33Var4.S(i2 & 1, (i2 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var4.k(i89.a);
            fc5 fc5VarC = th6Var.c();
            if (!z || fc5VarC == null) {
                b33Var4.b0(1559207239);
                mt4 mt4Var = iq4Var != null ? iq4Var.a : null;
                String strH = mt4Var != null ? mt4Var.b : null;
                if (strH == null) {
                    strH = um2.h(b33Var4, -642437999, R.string.live_room_waiting, b33Var4, false);
                } else {
                    b33Var4.b0(-642438371);
                    b33Var4.q(false);
                }
                string = strH;
                String strN = mt4Var != null ? y76.N(mt4Var.c) : null;
                str = strN != null ? strN : "";
                String str2 = mt4Var != null ? mt4Var.d : null;
                du4VarU = mt4Var != null ? mt4Var.f : null;
                b33Var4.q(false);
                string2 = str2;
            } else {
                b33Var4.b0(1558863170);
                b33Var4.q(false);
                wc5 wc5Var = fc5VarC.d;
                wc5Var.getClass();
                CharSequence charSequence = wc5Var.a;
                string = charSequence != null ? charSequence.toString() : null;
                if (string == null) {
                    string = "";
                }
                Bundle bundle = wc5Var.J;
                if (bundle == null || (string4 = bundle.getString("artist_names")) == null) {
                    CharSequence charSequence2 = wc5Var.b;
                    string3 = charSequence2 != null ? charSequence2.toString() : null;
                    str = string3 != null ? string3 : "";
                    Uri uri = wc5Var.n;
                    string2 = uri != null ? uri.toString() : null;
                    du4VarU = i52.U(fc5VarC);
                    if (du4VarU == null) {
                        du4VarU = (du4) map.get(fc5VarC.a);
                    }
                } else {
                    List listR0 = rp8.r0(string4, new char[]{31});
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listR0) {
                        if (!rp8.e0((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    string3 = y76.N(arrayList);
                    if (string3 == null) {
                    }
                }
            }
            String str3 = str;
            du4 du4Var = du4VarU;
            String str4 = string;
            il5 il5Var3 = il5.b;
            ll5 ll5VarH0 = rr5.h0(l68.f(il5Var3, 1.0f), 20.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var4, 48);
            int iHashCode = Long.hashCode(b33Var4.U);
            sb6 sb6VarM = b33Var4.m();
            ll5 ll5VarB = bi1.B(b33Var4, ll5VarH0);
            ff1.l.getClass();
            b33Var4.e0();
            boolean z2 = b33Var4.T;
            do3 do3Var2 = p74.W0;
            if (z2) {
                b33Var4.l(do3Var2);
            } else {
                b33Var4.n0();
            }
            ne1 ne1Var3 = t.O0;
            nl8.B(b33Var4, ne1Var3, el7VarA);
            ne1 ne1Var4 = t.N0;
            nl8.B(b33Var4, ne1Var4, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var5 = t.P0;
            nl8.B(b33Var4, ne1Var5, numValueOf);
            nl8.y(b33Var4);
            ne1 ne1Var6 = t.M0;
            nl8.B(b33Var4, ne1Var6, ll5VarB);
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var3, 52.0f), hk7.b(10.0f)), k76Var.c, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var4.U);
            sb6 sb6VarM2 = b33Var4.m();
            ll5 ll5VarB2 = bi1.B(b33Var4, ll5VarH);
            b33Var4.e0();
            if (b33Var4.T) {
                b33Var4.l(do3Var2);
            } else {
                b33Var4.n0();
            }
            nl8.B(b33Var4, ne1Var3, b85VarC);
            nl8.B(b33Var4, ne1Var4, sb6VarM2);
            fo0.t(iHashCode2, b33Var4, ne1Var5, b33Var4);
            nl8.B(b33Var4, ne1Var6, ll5VarB2);
            if (string2 != null) {
                b33Var4.b0(771705721);
                ne1Var2 = ne1Var3;
                ne1Var = ne1Var4;
                do3Var = do3Var2;
                il5Var = il5Var3;
                f = 1.0f;
                gf8.D(string2, pe0.a.b(), 10.0f, null, b33Var4, 384, 8);
                r5 = 0;
            } else {
                il5Var = il5Var3;
                ne1Var = ne1Var4;
                do3Var = do3Var2;
                ne1Var2 = ne1Var3;
                f = 1.0f;
                r5 = 0;
                b33Var4.b0(-1846868763);
            }
            b33Var4.q(r5);
            b33Var4.q(true);
            d6.j(b33Var4, l68.o(il5Var, 12.0f));
            e84 e84Var = new e84(f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var4, r5);
            int iHashCode3 = Long.hashCode(b33Var4.U);
            sb6 sb6VarM3 = b33Var4.m();
            ll5 ll5VarB3 = bi1.B(b33Var4, e84Var);
            b33Var4.e0();
            if (b33Var4.T) {
                b33Var4.l(do3Var);
            } else {
                b33Var4.n0();
            }
            nl8.B(b33Var4, ne1Var2, ka1VarA);
            nl8.B(b33Var4, ne1Var, sb6VarM3);
            fo0.t(iHashCode3, b33Var4, ne1Var5, b33Var4);
            nl8.B(b33Var4, ne1Var6, ll5VarB3);
            String strI = un9.i(R.string.live_queue_now, b33Var4);
            rb2 rb2Var = i89.b;
            il5 il5Var4 = il5Var;
            boolean z3 = r5;
            z69.b(strI, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var4.k(rb2Var)).j, b33Var4, 0, 24576, 114682);
            z69.b(str4, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var4.k(rb2Var)).c, b33Var4, 0, 24960, 110586);
            b33 b33Var5 = b33Var4;
            if (rp8.e0(str3)) {
                b33Var5.b0(-1203540939);
                b33Var2 = b33Var5;
            } else {
                b33Var5.b0(-1203637039);
                z69.b(str3, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var5.k(rb2Var)).e, b33Var5, 0, 24960, 110586);
                b33Var2 = b33Var5;
            }
            b33Var2.q(z3);
            if (du4Var != null) {
                b33Var2.b0(-1839938244);
                il5Var2 = il5Var4;
                ju4.c(du4Var, rr5.j0(il5Var4, 0.0f, 2.0f, 0.0f, 0.0f, 13), b33Var2, 48);
            } else {
                il5Var2 = il5Var4;
                b33Var2.b0(-1203465547);
            }
            b33Var2.q(z3);
            b33Var2.q(true);
            if (z) {
                fo0.s(8.0f, 1945823600, b33Var2, b33Var2, il5Var2);
                String strI2 = un9.i(R.string.look_skip, b33Var2);
                e86 e86Var = di3.a;
                b33 b33Var6 = b33Var2;
                n62.e(strI2, null, wl1.f(null, "skip_next"), 36.0f, f13Var, b33Var6, ((i2 << 3) & 458752) | 24576, 10);
                b33 b33Var7 = b33Var6;
                b33Var7.q(z3);
                b33Var3 = b33Var7;
            } else {
                b33Var2.b0(1945991775);
                b33Var2.q(z3);
                b33Var3 = b33Var2;
            }
            b33Var3.q(true);
            b33Var = b33Var3;
        } else {
            b33Var4.V();
            b33Var = b33Var4;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new b60((Object) th6Var, (Object) iq4Var, z, (Object) map, f13Var, i, (byte) 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0294 A[PHI: r2 r22
      0x0294: PHI (r2v43 java.lang.String) = (r2v38 java.lang.String), (r2v47 java.lang.String) binds: [B:111:0x02a4, B:103:0x0291] A[DONT_GENERATE, DONT_INLINE]
      0x0294: PHI (r22v9 java.util.List) = (r22v7 java.util.List), (r22v10 java.util.List) binds: [B:111:0x02a4, B:103:0x0291] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final th6 th6Var, final js4 js4Var, final iq4 iq4Var, final List list, final boolean z, final String str, final h13 h13Var, final h13 h13Var2, final f13 f13Var, final f13 f13Var2, lf1 lf1Var, final int i) {
        b33 b33Var;
        th6 th6Var2;
        int i2;
        g76 g76Var;
        List list2;
        Object obj;
        boolean zI;
        Object objP;
        Object objP2;
        ?? arrayList;
        int i3;
        HashMap map;
        List list3;
        String string;
        String str2;
        du4 du4VarU;
        String string2;
        th6Var.getClass();
        f13Var2.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-565188548);
        int i4 = i | (b33Var2.i(th6Var) ? 4 : 2) | (b33Var2.i(js4Var) ? 32 : 16) | (b33Var2.g(iq4Var) ? 256 : 128) | (b33Var2.g(list) ? 2048 : 1024) | (b33Var2.h(z) ? 16384 : 8192) | (b33Var2.g(str) ? 131072 : 65536) | (b33Var2.i(h13Var2) ? 8388608 : 4194304);
        if (b33Var2.S(i4 & 1, (306783379 & i4) != 306783378)) {
            final k76 k76Var = (k76) b33Var2.k(i89.a);
            final z83 z83Var = (z83) b33Var2.k(jg1.m);
            Object objP3 = b33Var2.P();
            Object obj2 = kf1.a;
            if (objP3 == obj2) {
                objP3 = mj7.s0(b33Var2);
                b33Var2.k0(objP3);
            }
            final im1 im1Var = (im1) objP3;
            gs4 gs4Var = gs4.a;
            final boolean zB = gs4.b(js4Var);
            List listD = th6Var.d();
            List list4 = (List) th6Var.o.getValue();
            int i5 = 1;
            int iH = th6Var.l.h();
            int i6 = ((kp4) n(ln4.m, b33Var2).getValue()).a;
            int i7 = i4 & 896;
            boolean z2 = i7 == 256;
            Object objP4 = b33Var2.P();
            ge2 ge2Var = ge2.X;
            ek1 ek1Var = null;
            if (z2 || objP4 == obj2) {
                List listA0 = r55.a0(iq4Var != null ? iq4Var.a : null);
                List list5 = iq4Var != null ? iq4Var.d : null;
                if (list5 == null) {
                    list5 = ge2Var;
                }
                ArrayList arrayListB1 = i81.b1(listA0, list5);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayListB1.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj3 = arrayListB1.get(i8);
                    int i9 = i8 + 1;
                    ArrayList arrayList3 = arrayListB1;
                    mt4 mt4Var = (mt4) obj3;
                    int i10 = size;
                    du4 du4Var = mt4Var.f;
                    if (du4Var != null) {
                        i2 = i9;
                        g76Var = new g76(mt4Var.a, du4Var);
                    } else {
                        i2 = i9;
                        g76Var = null;
                    }
                    if (g76Var != null) {
                        arrayList2.add(g76Var);
                    }
                    size = i10;
                    arrayListB1 = arrayList3;
                    i8 = i2;
                }
                objP4 = q65.m0(arrayList2);
                b33Var2.k0(objP4);
            }
            final Map map2 = (Map) objP4;
            if (zB) {
                b33Var2.b0(-1259221275);
                boolean zG = b33Var2.g(listD) | b33Var2.g(list4) | b33Var2.e(iH) | b33Var2.g(map2) | b33Var2.e(i6);
                Object objP5 = b33Var2.P();
                Object obj4 = objP5;
                if (zG || objP5 == obj2) {
                    ArrayList arrayList4 = new ArrayList(j81.r0(listD, 10));
                    Iterator it = listD.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(((fc5) it.next()).a);
                    }
                    list4.getClass();
                    int iIndexOf = list4.indexOf(Integer.valueOf(iH));
                    if (iIndexOf >= 0) {
                        HashMap map3 = new HashMap();
                        arrayList = new ArrayList();
                        int i11 = iIndexOf + 1;
                        int size2 = list4.size();
                        while (i11 < size2) {
                            int i12 = size2;
                            if (arrayList.size() >= i6) {
                                break;
                            }
                            int iIntValue = ((Number) list4.get(i11)).intValue();
                            ArrayList arrayList5 = arrayList4;
                            String str3 = (String) i81.M0(iIntValue, arrayList4);
                            if (str3 == null) {
                                i3 = i6;
                            } else {
                                i3 = i6;
                                if (fq4.a.d(str3)) {
                                    Object orDefault = map3.getOrDefault(str3, 0);
                                    orDefault.getClass();
                                    int iIntValue2 = ((Number) orDefault).intValue();
                                    map3.put(str3, Integer.valueOf(iIntValue2 + 1));
                                    map = map3;
                                    arrayList.add(new ir4(iIntValue, i11, str3, str3 + "#" + iIntValue2));
                                }
                                i11++;
                                size2 = i12;
                                map3 = map;
                                arrayList4 = arrayList5;
                                i6 = i3;
                            }
                            map = map3;
                            i11++;
                            size2 = i12;
                            map3 = map;
                            arrayList4 = arrayList5;
                            i6 = i3;
                        }
                    } else {
                        arrayList = ge2Var;
                    }
                    ArrayList arrayList6 = new ArrayList(j81.r0(arrayList, 10));
                    for (ir4 ir4Var : arrayList) {
                        int i13 = ir4Var.a;
                        String str4 = ir4Var.c;
                        fc5 fc5Var = (fc5) listD.get(i13);
                        wc5 wc5Var = fc5Var.d;
                        wc5Var.getClass();
                        Bundle bundle = wc5Var.J;
                        if (bundle == null || (string2 = bundle.getString("artist_names")) == null) {
                            list3 = listD;
                        } else {
                            list3 = listD;
                            char[] cArr = new char[i5];
                            cArr[0] = 31;
                            List listR0 = rp8.r0(string2, cArr);
                            ArrayList arrayList7 = new ArrayList();
                            for (Object obj5 : listR0) {
                                if (!rp8.e0((String) obj5)) {
                                    arrayList7.add(obj5);
                                }
                            }
                            string = y76.N(arrayList7);
                            if (string != null) {
                                str2 = string;
                            }
                            String str5 = ir4Var.d;
                            CharSequence charSequence = wc5Var.a;
                            String string3 = charSequence == null ? charSequence.toString() : null;
                            String str6 = string3 != null ? string3 : "";
                            String str7 = !rp8.e0(str6) ? str4 : str6;
                            Uri uri = wc5Var.n;
                            String string4 = uri == null ? uri.toString() : null;
                            int i14 = ir4Var.a;
                            int i15 = ir4Var.b;
                            du4VarU = i52.U(fc5Var);
                            if (du4VarU != null) {
                                du4VarU = (du4) map2.get(str4);
                            }
                            arrayList6.add(new o27(str5, str7, str2, string4, i14, i15, du4VarU, str4));
                            listD = list3;
                            i5 = 1;
                        }
                        CharSequence charSequence2 = wc5Var.b;
                        string = charSequence2 != null ? charSequence2.toString() : null;
                        if (string == null) {
                            str2 = "";
                        }
                        String str52 = ir4Var.d;
                        CharSequence charSequence3 = wc5Var.a;
                        if (charSequence3 == null) {
                        }
                        if (string3 != null) {
                        }
                        if (!rp8.e0(str6)) {
                        }
                        Uri uri2 = wc5Var.n;
                        if (uri2 == null) {
                        }
                        int i142 = ir4Var.a;
                        int i152 = ir4Var.b;
                        du4VarU = i52.U(fc5Var);
                        if (du4VarU != null) {
                        }
                        arrayList6.add(new o27(str52, str7, str2, string4, i142, i152, du4VarU, str4));
                        listD = list3;
                        i5 = 1;
                    }
                    b33Var2.k0(arrayList6);
                    obj4 = arrayList6;
                }
                list2 = (List) obj4;
                b33Var2.q(false);
            } else {
                b33Var2.b0(-1258593959);
                boolean z3 = i7 == 256;
                Object objP6 = b33Var2.P();
                Object obj6 = objP6;
                if (z3 || objP6 == obj2) {
                    List list6 = iq4Var != null ? iq4Var.d : null;
                    if (list6 == null) {
                        list6 = ge2Var;
                    }
                    ArrayList arrayList8 = new ArrayList(j81.r0(list6, 10));
                    int i16 = 0;
                    for (Object obj7 : list6) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            r55.l0();
                            throw null;
                        }
                        mt4 mt4Var2 = (mt4) obj7;
                        arrayList8.add(new o27(i16 + ":" + mt4Var2.a, mt4Var2.b, y76.N(mt4Var2.c), mt4Var2.d, -1, -1, mt4Var2.f, mt4Var2.a));
                        i16 = i17;
                    }
                    b33Var2.k0(arrayList8);
                    obj6 = arrayList8;
                }
                list2 = (List) obj6;
                b33Var2.q(false);
            }
            Object objP7 = b33Var2.P();
            Object obj8 = objP7;
            if (objP7 == obj2) {
                r98 r98Var = new r98();
                r98Var.addAll(list2);
                b33Var2.k0(r98Var);
                obj8 = r98Var;
            }
            final r98 r98Var2 = (r98) obj8;
            Object objP8 = b33Var2.P();
            if (objP8 == obj2) {
                objP8 = new m27();
                b33Var2.k0(objP8);
            }
            final m27 m27Var = (m27) objP8;
            Object objP9 = b33Var2.P();
            if (objP9 == obj2) {
                objP9 = fo0.i(0, b33Var2);
            }
            final b86 b86Var = (b86) objP9;
            Object objP10 = b33Var2.P();
            if (objP10 == obj2) {
                objP10 = n62.N(null);
                b33Var2.k0(objP10);
            }
            final zq5 zq5Var = (zq5) objP10;
            zq5 zq5VarT = n62.T(list2, b33Var2);
            boolean zI2 = b33Var2.i(list2);
            Object objP11 = b33Var2.P();
            if (zI2 || objP11 == obj2) {
                objP11 = new as(m27Var, r98Var2, list2, ek1Var, (byte) 16);
                b33Var2.k0(objP11);
            }
            mj7.W(b33Var2, (v13) objP11, list2);
            Integer numValueOf = Integer.valueOf(b86Var.h());
            boolean zG2 = b33Var2.g(zq5VarT);
            Object objP12 = b33Var2.P();
            if (zG2 || objP12 == obj2) {
                objP12 = new yb((Object) m27Var, (Object) r98Var2, (Object) b86Var, (Object) zq5VarT, (ek1) null, (byte) 18);
                b33Var2.k0(objP12);
            }
            mj7.W(b33Var2, (v13) objP12, numValueOf);
            final wb4 wb4VarA = yb4.a(0, 3, b33Var2);
            long j = k76Var.n ? -59624118982541312L : -4294967296L;
            boolean z4 = !r98Var2.isEmpty();
            final long j2 = j;
            boolean z5 = true;
            x13 x13Var = new x13() { // from class: vq4
                @Override // defpackage.x13
                public final Object d(Object obj9, Object obj10, Object obj11) {
                    boolean z6;
                    long j3;
                    float f;
                    boolean z7;
                    wb4 wb4Var;
                    b33 b33Var3;
                    bf3 bf3Var = oz.z;
                    k76 k76Var2 = k76Var;
                    long j4 = k76Var2.d;
                    la1 la1Var = (la1) obj9;
                    lf1 lf1Var2 = (lf1) obj10;
                    int iIntValue3 = ((Integer) obj11).intValue();
                    la1Var.getClass();
                    if ((iIntValue3 & 6) == 0) {
                        iIntValue3 |= ((b33) lf1Var2).g(la1Var) ? 4 : 2;
                    }
                    b33 b33Var4 = (b33) lf1Var2;
                    if (b33Var4.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                        il5 il5Var = il5.b;
                        ll5 ll5VarF = l68.f(il5Var, 1.0f);
                        r98 r98Var3 = r98Var2;
                        ll5 ll5VarJ0 = rr5.j0(ll5VarF.c(!r98Var3.isEmpty() ? la1Var.a(il5Var, 1.0f, true) : il5Var), 0.0f, 4.0f, 0.0f, 0.0f, 13);
                        ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var4, 0);
                        int iHashCode = Long.hashCode(b33Var4.U);
                        sb6 sb6VarM = b33Var4.m();
                        ll5 ll5VarB = bi1.B(b33Var4, ll5VarJ0);
                        ff1.l.getClass();
                        b33Var4.e0();
                        boolean z8 = b33Var4.T;
                        f13 f13Var3 = p74.W0;
                        if (z8) {
                            b33Var4.l(f13Var3);
                        } else {
                            b33Var4.n0();
                        }
                        ne1 ne1Var = t.O0;
                        nl8.B(b33Var4, ne1Var, ka1VarA);
                        ne1 ne1Var2 = t.N0;
                        nl8.B(b33Var4, ne1Var2, sb6VarM);
                        Integer numValueOf2 = Integer.valueOf(iHashCode);
                        ne1 ne1Var3 = t.P0;
                        nl8.B(b33Var4, ne1Var3, numValueOf2);
                        nl8.y(b33Var4);
                        ne1 ne1Var4 = t.M0;
                        nl8.B(b33Var4, ne1Var4, ll5VarB);
                        ll5 ll5VarH0 = rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2);
                        el7 el7VarA = cl7.a(rw.c, t.t0, b33Var4, 48);
                        int iHashCode2 = Long.hashCode(b33Var4.U);
                        sb6 sb6VarM2 = b33Var4.m();
                        ll5 ll5VarB2 = bi1.B(b33Var4, ll5VarH0);
                        b33Var4.e0();
                        if (b33Var4.T) {
                            b33Var4.l(f13Var3);
                        } else {
                            b33Var4.n0();
                        }
                        nl8.B(b33Var4, ne1Var, el7VarA);
                        nl8.B(b33Var4, ne1Var2, sb6VarM2);
                        fo0.t(iHashCode2, b33Var4, ne1Var3, b33Var4);
                        nl8.B(b33Var4, ne1Var4, ll5VarB2);
                        String strI = un9.i(R.string.live_next, b33Var4);
                        xz6 xz6Var = i89.b;
                        z69.b(strI, new e84(1.0f, true), k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var4.k(xz6Var)).b, b33Var4, 0, 0, 131064);
                        if (r98Var3.isEmpty()) {
                            z6 = false;
                            b33Var4.b0(789221974);
                        } else {
                            b33Var4.b0(789109537);
                            z69.b(un9.h(R.plurals.live_queue_count, r98Var3.size(), new Object[]{Integer.valueOf(r98Var3.size())}, b33Var4), null, k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var4.k(xz6Var)).e, b33Var4, 0, 0, 131066);
                            z6 = false;
                        }
                        b33Var4.q(z6);
                        wl1.v(b33Var4, true, il5Var, 10.0f, b33Var4);
                        String str8 = str;
                        List list7 = list;
                        boolean z9 = z;
                        if (ju4.i(str8, list7, z9).isEmpty()) {
                            j3 = j4;
                            f = 4.0f;
                            b33Var4.b0(-2017019086);
                            b33Var4.q(false);
                        } else {
                            b33Var4.b0(-2017292971);
                            ju4.e(list7, z9, str8, f13Var, h13Var, h13Var2, null, b33Var4, 3072);
                            f = 4.0f;
                            j3 = j4;
                            de0.a(bi1.h(l68.h(rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 4.0f, 0.0f, 10.0f, 5), 0.7f), j3, bf3Var), b33Var4, 0);
                            b33Var4.q(false);
                        }
                        th6 th6Var3 = th6Var;
                        boolean zI3 = b33Var4.i(th6Var3);
                        Object objP13 = b33Var4.P();
                        Object obj12 = kf1.a;
                        if (zI3 || objP13 == obj12) {
                            objP13 = new gr(th6Var3, (byte) 7);
                            b33Var4.k0(objP13);
                        }
                        f13 f13Var4 = (f13) objP13;
                        hq4 hq4Var = iq4.Companion;
                        iq4 iq4Var2 = iq4Var;
                        boolean z10 = zB;
                        m52.c(th6Var3, iq4Var2, z10, map2, f13Var4, b33Var4, 8);
                        de0.a(bi1.h(l68.h(rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13), 0.7f), j3, bf3Var), b33Var4, 0);
                        if (r98Var3.isEmpty()) {
                            b33Var4.b0(-2016747526);
                            z69.b(un9.i(R.string.live_next_empty, b33Var4), rr5.g0(il5Var, 20.0f, 20.0f), k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var4.k(xz6Var)).e, b33Var4, 48, 0, 131064);
                            b33Var4.q(false);
                            b33Var3 = b33Var4;
                        } else {
                            b33Var4.b0(-2016336528);
                            ll5 ll5VarC = l68.f(il5Var, 1.0f).c(new e84(1.0f, true));
                            z46 z46VarJ = rr5.j(0.0f, f, 0.0f, 16.0f, 5);
                            wb4 wb4Var2 = wb4VarA;
                            boolean zG3 = b33Var4.g(wb4Var2);
                            long j5 = j2;
                            boolean zF = zG3 | b33Var4.f(j5) | b33Var4.h(z10) | b33Var4.g(k76Var2);
                            z83 z83Var2 = z83Var;
                            boolean zI4 = zF | b33Var4.i(z83Var2) | b33Var4.i(th6Var3);
                            im1 im1Var2 = im1Var;
                            boolean zI5 = zI4 | b33Var4.i(im1Var2);
                            Object objP14 = b33Var4.P();
                            if (zI5 || objP14 == obj12) {
                                z7 = false;
                                Object xq4Var = new xq4(r98Var3, m27Var, wb4Var2, j5, z10, th6Var3, z83Var2, im1Var2, zq5Var, k76Var2, b86Var);
                                wb4Var = wb4Var2;
                                b33Var4.k0(xq4Var);
                                objP14 = xq4Var;
                            } else {
                                z7 = false;
                                wb4Var = wb4Var2;
                            }
                            e32.b(ll5VarC, wb4Var, z46VarJ, false, null, null, null, false, null, (h13) objP14, b33Var4, 384, 504);
                            b33Var3 = b33Var4;
                            b33Var3.q(z7);
                        }
                        b33Var3.q(true);
                    } else {
                        b33Var4.V();
                    }
                    return dj9.a;
                }
            };
            th6Var2 = th6Var;
            b33Var = b33Var2;
            w02.d(f13Var2, false, z4, false, 0.0f, 0.0f, false, rw.Y(1769529798, x13Var, b33Var), b33Var, 12582966, 120);
            o27 o27Var = (o27) zq5Var.getValue();
            if (o27Var == null) {
                b33Var.b0(-1247935695);
                b33Var.q(false);
            } else {
                b33Var.b0(-1247935694);
                String str8 = o27Var.b;
                String strI = un9.i(R.string.live_queue_play_now, b33Var);
                byte b2 = 14;
                int i18 = i4 & 14;
                boolean zI3 = (i18 == 4 || b33Var.i(th6Var2)) | b33Var.i(o27Var);
                Object objP13 = b33Var.P();
                if (zI3) {
                    obj = obj2;
                } else {
                    obj = obj2;
                    if (objP13 == obj) {
                    }
                    h38 h38Var = new h38(strI, null, false, null, (f13) objP13, 62);
                    String strI2 = un9.i(R.string.look_queue_remove, b33Var);
                    if (i18 != 4 && !b33Var.i(th6Var2)) {
                        z5 = false;
                    }
                    zI = z5 | b33Var.i(o27Var);
                    objP = b33Var.P();
                    if (!zI || objP == obj) {
                        objP = new wz3(o27Var, r98Var2, th6Var2, b2);
                        b33Var.k0(objP);
                    }
                    List listZ = r55.Z(h38Var, new h38(strI2, null, false, null, (f13) objP, 58));
                    objP2 = b33Var.P();
                    if (objP2 == obj) {
                        objP2 = new aq4(zq5Var, (byte) 3);
                        b33Var.k0(objP2);
                    }
                    n62.c(str8, listZ, (f13) objP2, null, b33Var, 3072, 18);
                    b33Var.q(false);
                }
                objP13 = new ra4(o27Var, th6Var2, (byte) 15);
                b33Var.k0(objP13);
                h38 h38Var2 = new h38(strI, null, false, null, (f13) objP13, 62);
                String strI22 = un9.i(R.string.look_queue_remove, b33Var);
                if (i18 != 4) {
                    z5 = false;
                }
                zI = z5 | b33Var.i(o27Var);
                objP = b33Var.P();
                if (!zI) {
                    objP = new wz3(o27Var, r98Var2, th6Var2, b2);
                    b33Var.k0(objP);
                    List listZ2 = r55.Z(h38Var2, new h38(strI22, null, false, null, (f13) objP, 58));
                    objP2 = b33Var.P();
                    if (objP2 == obj) {
                    }
                    n62.c(str8, listZ2, (f13) objP2, null, b33Var, 3072, 18);
                    b33Var.q(false);
                }
            }
        } else {
            b33Var = b33Var2;
            th6Var2 = th6Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final th6 th6Var3 = th6Var2;
            zb7VarU.d = new v13(js4Var, iq4Var, list, z, str, h13Var, h13Var2, f13Var, f13Var2, i) { // from class: wq4
                public final /* synthetic */ js4 Y;
                public final /* synthetic */ iq4 Z;
                public final /* synthetic */ List h0;
                public final /* synthetic */ boolean i0;
                public final /* synthetic */ String j0;
                public final /* synthetic */ h13 k0;
                public final /* synthetic */ h13 l0;
                public final /* synthetic */ f13 m0;
                public final /* synthetic */ f13 n0;

                @Override // defpackage.v13
                public final Object l(Object obj9, Object obj10) {
                    ((Integer) obj10).getClass();
                    int iT0 = o42.t0(907542601);
                    m52.d(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, (lf1) obj9, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void e(m27 m27Var, th6 th6Var, b86 b86Var) {
        int i = m27Var.b;
        int i2 = m27Var.c;
        List list = m27Var.d;
        m27Var.a.setValue(null);
        if (i < 0 || i2 < 0 || i == i2 || i >= list.size() || i2 >= list.size()) {
            return;
        }
        th6Var.f(((o27) list.get(i)).f, ((o27) list.get(i2)).f);
        lq4.s();
        b86Var.i(b86Var.h() + 1);
    }

    public static final void f(th6 th6Var, o27 o27Var) {
        int i = o27Var.e;
        if (i < 0) {
            return;
        }
        bq bqVar = lq4.a;
        String str = o27Var.h;
        str.getClass();
        sj8 sj8Var = yf6.a;
        cj4 cj4Var = yf6.z;
        if (cj4Var == null) {
            int i2 = o27Var.e;
            th6Var.getClass();
            th6Var.v(4000L, new hg(i2, (byte) 9));
        } else {
            lq4.h = SystemClock.elapsedRealtime() + 3000;
            cj4Var.u(new jq4((byte) 0, i, str));
            lq4.l();
        }
        lq4.s();
    }

    public static final dk7 g(float f, float f2, float f3, float f4, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(fIntBitsToFloat2));
        return new dk7(f, f2, f3, f4, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    public static final void h(sh8 sh8Var, f13 f13Var, ll5 ll5Var, lf1 lf1Var, int i) {
        ll5 ll5Var2;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1922950251);
        int i2 = i | (b33Var.e(sh8Var.ordinal()) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16) | 384;
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            il5 il5Var = il5.b;
            ll5 ll5VarF0 = rr5.f0(l68.f(il5Var, 1.0f), 32.0f);
            ka1 ka1VarA = ia1.a(rw.g, t.w0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            hl3 hl3Var = ah1.d;
            rb2 rb2Var = i89.a;
            fi3.a(hl3Var, null, l68.m(il5Var, 36.0f), ((k76) b33Var.k(rb2Var)).f, b33Var, 432, 0);
            d6.j(b33Var, l68.h(il5Var, 12.0f));
            z69.b(un9.i(sh8Var.X, b33Var), null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).b, b33Var, 0, 0, 130042);
            b33Var = b33Var;
            d6.j(b33Var, l68.h(il5Var, 18.0f));
            i(un9.i(sh8Var.Y, b33Var), l68.o(il5Var, 220.0f), false, false, null, null, f13Var, b33Var, ((i2 << 21) & 234881024) | 48, 252);
            b33Var.q(true);
            ll5Var2 = il5Var;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oc8((byte) 2, i, sh8Var, f13Var, ll5Var2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(final String str, final ll5 ll5Var, boolean z, boolean z2, p81 p81Var, p81 p81Var2, final f13 f13Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        p81 p81Var3;
        int i4;
        final p81 p81Var4;
        int i5;
        f13 f13Var2;
        final boolean z3;
        final boolean z4;
        zb7 zb7VarU;
        long j;
        long j2;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(805554800);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        int i6 = i3 | 3456;
        int i7 = i2 & 16;
        if (i7 != 0) {
            i6 = i3 | 28032;
        } else {
            if ((i & 24576) == 0) {
                p81Var3 = p81Var;
                i6 |= b33Var.g(p81Var3) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    p81Var4 = p81Var2;
                    i6 |= b33Var.g(p81Var4) ? 131072 : 65536;
                }
                i5 = i6 | 14155776;
                if ((100663296 & i) == 0) {
                    f13Var2 = f13Var;
                    i5 |= b33Var.i(f13Var2) ? 67108864 : 33554432;
                } else {
                    f13Var2 = f13Var;
                }
                if (b33Var.S(i5 & 1, (38347923 & i5) != 38347922)) {
                    if (i7 != 0) {
                        p81Var3 = null;
                    }
                    if (i4 != 0) {
                        p81Var4 = null;
                    }
                    if (p81Var3 != null) {
                        j = p81Var3.a;
                    } else {
                        b33Var.b0(1044060214);
                        j = ((k76) b33Var.k(i89.a)).h;
                        b33Var.q(false);
                    }
                    if (p81Var4 != null) {
                        j2 = p81Var4.a;
                    } else {
                        b33Var.b0(1044062776);
                        j2 = ((k76) b33Var.k(i89.a)).j;
                        b33Var.q(false);
                    }
                    long j3 = j2;
                    ll5 ll5VarG0 = rr5.g0(eh9.Z(mj7.k0(bi1.h(rr5.B(l68.b(ll5Var, 52.0f, 1), hk7.b(16.0f)), j, oz.z), 1.0f), true, null, null, f13Var2, 14), 18.0f, 12.0f);
                    el7 el7VarA = cl7.a(rw.g, t.t0, b33Var, 54);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, el7VarA);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    b33Var.b0(-325989874);
                    b33Var.q(false);
                    z69.b(str, null, j3, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).c, b33Var, i5 & 14, 0, 130042);
                    b33Var.q(true);
                    z3 = true;
                    z4 = true;
                } else {
                    b33Var.V();
                    z3 = z;
                    z4 = z2;
                }
                final p81 p81Var5 = p81Var3;
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13() { // from class: fi8
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            m52.i(str, ll5Var, z3, z4, p81Var5, p81Var4, f13Var, (lf1) obj, o42.t0(i | 1), i2);
                            return dj9.a;
                        }
                    };
                    return;
                }
                return;
            }
            i6 |= 196608;
            p81Var4 = p81Var2;
            i5 = i6 | 14155776;
            if ((100663296 & i) == 0) {
            }
            if (b33Var.S(i5 & 1, (38347923 & i5) != 38347922)) {
            }
            final p81 p81Var52 = p81Var3;
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        p81Var3 = p81Var;
        i4 = i2 & 32;
        if (i4 != 0) {
        }
        p81Var4 = p81Var2;
        i5 = i6 | 14155776;
        if ((100663296 & i) == 0) {
        }
        if (b33Var.S(i5 & 1, (38347923 & i5) != 38347922)) {
        }
        final p81 p81Var522 = p81Var3;
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final Object j(e77 e77Var, fk1 fk1Var) {
        dt0 dt0Var = new dt0(1, a52.N(fk1Var));
        dt0Var.q();
        dt0Var.s(new vj0(e77Var, (byte) 2));
        e77Var.d(new xj0(dt0Var, (byte) 1));
        return dt0Var.o();
    }

    public static final double k(boolean z, d2a d2aVar, ss7 ss7Var, int i, int i2) {
        if (z) {
            return i != 1 ? i != 2 ? (d2aVar.b() * 100.0d) + 50.0d : (d2aVar.b() * 500.0d) + 200.0d : (d2aVar.b() * 600.0d) + 300.0d;
        }
        ss7Var.getClass();
        switch (ss7Var.ordinal()) {
            case 0:
                return 80.0d;
            case 1:
                return 90.0d;
            case 2:
                return 47.5d;
            case 3:
                return 60.0d;
            case 4:
                return 100.0d;
            case 5:
                return 70.0d;
            case 6:
                return 65.0d;
            case 7:
                return 50.0d - i2;
            case 8:
            case 9:
                return 20.0d - i2;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return 10.0d;
            default:
                k91.d();
            case DictionaryEntry.READING /* 11 */:
            case DictionaryEntry.PRONUNCIATION /* 12 */:
            case 13:
                return 0.0d;
        }
    }

    public static void l(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                w57.e(u06.k(i2, "at index "));
                return;
            }
        }
    }

    public static final zq5 m(js2 js2Var, Object obj, lf1 lf1Var, int i, int i2) {
        s57 s57Var = s57.J0;
        b33 b33Var = (b33) lf1Var;
        de2 de2Var = de2.X;
        boolean zI = b33Var.i(de2Var) | b33Var.i(js2Var);
        Object objP = b33Var.P();
        ek1 ek1Var = null;
        zh0 zh0Var = kf1.a;
        if (zI || objP == zh0Var) {
            objP = new gb((Object) de2Var, (Object) js2Var, ek1Var, (byte) 26);
            b33Var.k0(objP);
        }
        v13 v13Var = (v13) objP;
        Object objP2 = b33Var.P();
        if (objP2 == zh0Var) {
            objP2 = new e86(obj, s57Var);
            b33Var.k0(objP2);
        }
        zq5 zq5Var = (zq5) objP2;
        boolean zI2 = b33Var.i(v13Var);
        Object objP3 = b33Var.P();
        if (zI2 || objP3 == zh0Var) {
            objP3 = new p98(v13Var, zq5Var, ek1Var, (byte) 2);
            b33Var.k0(objP3);
        }
        mj7.X(js2Var, de2Var, (v13) objP3, b33Var);
        return zq5Var;
    }

    public static final zq5 n(qj8 qj8Var, lf1 lf1Var) {
        return m(qj8Var, qj8Var.getValue(), lf1Var, 0, 0);
    }

    public static final void o(Context context, String str, String str2) {
        context.getClass();
        Object systemService = context.getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager == null) {
            return;
        }
        try {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(str, str2));
        } catch (Throwable unused) {
        }
    }

    public static final void p(sj sjVar, double d2, double d3, double d4, double d5, double d6, double d7, double d8, boolean z, boolean z2) {
        double d9;
        double d10;
        double d11 = d6;
        double d12 = (d8 / 180.0d) * 3.141592653589793d;
        double dCos = Math.cos(d12);
        double dSin = Math.sin(d12);
        double d13 = ((d3 * dSin) + (d2 * dCos)) / d11;
        double d14 = ((d3 * dCos) + ((-d2) * dSin)) / d7;
        double d15 = ((d5 * dSin) + (d4 * dCos)) / d11;
        double d16 = ((d5 * dCos) + ((-d4) * dSin)) / d7;
        double d17 = d13 - d15;
        double d18 = d14 - d16;
        double d19 = (d13 + d15) / 2.0d;
        double d20 = (d14 + d16) / 2.0d;
        double d21 = (d18 * d18) + (d17 * d17);
        if (d21 == 0.0d) {
            return;
        }
        double d22 = (1.0d / d21) - 0.25d;
        if (d22 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d21) / 1.99999d);
            p(sjVar, d2, d3, d4, d5, d11 * dSqrt, d7 * dSqrt, d8, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d22);
        double d23 = d17 * dSqrt2;
        double d24 = dSqrt2 * d18;
        if (z == z2) {
            d9 = d19 - d24;
            d10 = d20 + d23;
        } else {
            d9 = d19 + d24;
            d10 = d20 - d23;
        }
        double dAtan2 = Math.atan2(d14 - d10, d13 - d9);
        double dAtan22 = Math.atan2(d16 - d10, d15 - d9) - dAtan2;
        if (z2 != (dAtan22 >= 0.0d)) {
            dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
        }
        double d25 = d9 * d11;
        double d26 = d10 * d7;
        double d27 = (d25 * dCos) - (d26 * dSin);
        double d28 = (d26 * dCos) + (d25 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan22 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(d12);
        double dSin2 = Math.sin(d12);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d29 = -d11;
        double d30 = d29 * dCos2;
        double d31 = d7 * dSin2;
        double d32 = (d30 * dSin3) - (d31 * dCos3);
        double d33 = d29 * dSin2;
        double d34 = d7 * dCos2;
        double d35 = (dCos3 * d34) + (dSin3 * d33);
        double d36 = dAtan22 / iCeil;
        double d37 = dAtan2;
        double d38 = d32;
        int i = 0;
        double d39 = d35;
        double d40 = d3;
        while (i < iCeil) {
            double d41 = d37 + d36;
            double dSin4 = Math.sin(d41);
            double dCos4 = Math.cos(d41);
            int i2 = iCeil;
            double d42 = (((d11 * dCos2) * dCos4) + d27) - (d31 * dSin4);
            double d43 = (d34 * dSin4) + (d11 * dSin2 * dCos4) + d28;
            double d44 = (d30 * dSin4) - (d31 * dCos4);
            double d45 = (dCos4 * d34) + (dSin4 * d33);
            double d46 = d41 - d37;
            double dTan = Math.tan(d46 / 2.0d);
            double dSqrt3 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d46)) / 3.0d;
            sjVar.e((float) ((d38 * dSqrt3) + d2), (float) ((d39 * dSqrt3) + d40), (float) (d42 - (dSqrt3 * d44)), (float) (d43 - (dSqrt3 * d45)), (float) d42, (float) d43);
            d36 = d36;
            d2 = d42;
            i++;
            d33 = d33;
            dSin2 = dSin2;
            d27 = d27;
            d37 = d41;
            d39 = d45;
            d38 = d44;
            iCeil = i2;
            d40 = d43;
            d11 = d6;
        }
    }

    public static Map q(p73 p73Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itG = p73Var.g();
        while (itG.hasNext()) {
            String strA = p73Var.a(itG.next());
            Object yc7Var = linkedHashMap.get(strA);
            if (yc7Var == null && !linkedHashMap.containsKey(strA)) {
                yc7Var = new yc7();
            }
            yc7 yc7Var2 = (yc7) yc7Var;
            yc7Var2.X++;
            linkedHashMap.put(strA, yc7Var2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            entry.getClass();
            if ((entry instanceof o44) && !(entry instanceof q44)) {
                eh9.F0("kotlin.collections.MutableMap.MutableEntry", entry);
                throw null;
            }
            entry.setValue(Integer.valueOf(((yc7) entry.getValue()).X));
        }
        return eh9.T(linkedHashMap);
    }

    public static final String r(fc5 fc5Var) {
        fc5Var.getClass();
        CharSequence charSequence = fc5Var.d.b;
        String string = charSequence != null ? charSequence.toString() : null;
        return string == null ? "" : string;
    }

    public static final ArrayList t(kt3 kt3Var) {
        kt3Var.getClass();
        p74 p74VarF1 = ((iz4) kt3Var).f1();
        boolean zE = E(p74VarF1);
        jq5 jq5Var = (jq5) p74VarF1.o();
        dr5 dr5Var = (dr5) jq5Var.Y;
        ArrayList arrayList = new ArrayList(dr5Var.Z);
        int i = dr5Var.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var = (p74) jq5Var.get(i2);
            arrayList.add(zE ? p74Var.l() : p74Var.m());
        }
        return arrayList;
    }

    public static final hl3 v() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.ExpandMore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(15.88f, 9.29f, 12.0f, 13.17f);
        w86VarG.h(8.12f, 9.29f);
        w86VarG.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86VarG.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarG.i(4.59f, 4.59f);
        w86VarG.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarG.i(4.59f, -4.59f);
        w86VarG.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86VarG.e(-0.39f, -0.38f, -1.03f, -0.39f, -1.42f, 0.0f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 x() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Key", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(20.59f, 10.0f);
        w86Var.g(-7.94f);
        w86Var.d(11.7f, 7.31f, 8.89f, 5.5f, 5.77f, 6.12f);
        w86Var.e(-2.29f, 0.46f, -4.15f, 2.3f, -4.63f, 4.58f);
        w86Var.d(0.32f, 14.58f, 3.26f, 18.0f, 7.0f, 18.0f);
        w86Var.e(2.61f, 0.0f, 4.83f, -1.67f, 5.65f, -4.0f);
        w86Var.f(13.0f);
        w86Var.i(1.29f, 1.29f);
        w86Var.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86Var.h(17.0f, 14.0f);
        w86Var.i(1.29f, 1.29f);
        w86Var.e(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
        w86Var.i(2.59f, -2.61f);
        w86Var.e(0.39f, -0.39f, 0.39f, -1.03f, -0.01f, -1.42f);
        w86Var.i(-0.99f, -0.97f);
        w86Var.d(21.1f, 10.1f, 20.85f, 10.0f, 20.59f, 10.0f);
        w86Var.c();
        w86Var.j(7.0f, 15.0f);
        w86Var.e(-1.65f, 0.0f, -3.0f, -1.35f, -3.0f, -3.0f);
        w86Var.e(0.0f, -1.65f, 1.35f, -3.0f, 3.0f, -3.0f);
        w86Var.l(3.0f, 1.35f, 3.0f, 3.0f);
        w86Var.d(10.0f, 13.65f, 8.65f, 15.0f, 7.0f, 15.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static final int z(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                qi0.n("Step is zero.");
                return 0;
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    public abstract qc7 s();

    public Object u(int i) {
        ht3 ht3VarK = w().k(i);
        return ht3VarK.c.getType().b(Integer.valueOf(i - ht3VarK.a));
    }

    public abstract yy2 w();

    public Object y(int i) {
        Object objB;
        ht3 ht3VarK = w().k(i);
        int i2 = i - ht3VarK.a;
        h13 key = ht3VarK.c.getKey();
        return (key == null || (objB = key.b(Integer.valueOf(i2))) == null) ? new ow1(i) : objB;
    }
}
