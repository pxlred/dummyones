package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import android.text.SpannableStringBuilder;
import android.util.DisplayMetrics;
import android.util.Log;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.function.DoubleUnaryOperator;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class y12 {
    public static hl3 a;
    public static hl3 b;
    public static hl3 c;
    public static hl3 d;

    public static final void A(long j, long j2, h13 h13Var, f13 f13Var, lf1 lf1Var, int i) {
        final h13 h13Var2;
        int i2;
        il5 il5Var;
        do3 do3Var;
        ne1 ne1Var;
        ne1 ne1Var2;
        do3 do3Var2;
        final long j3;
        boolean z;
        final long j4;
        final long j5 = j;
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1328540920);
        int i3 = i | (b33Var.f(j5) ? 4 : 2) | (b33Var.f(j2) ? 32 : 16) | (b33Var.i(h13Var) ? 256 : 128) | (b33Var.i(f13Var) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            il5 il5Var2 = il5.b;
            ll5 ll5VarG0 = rr5.g0(bi1.h(rr5.B(rr5.h0(l68.f(il5Var2, 1.0f), 12.0f, 0.0f, 2), hk7.b(24.0f)), k76Var.c, oz.z), 16.0f, 12.0f);
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var3 = p74.W0;
            if (z2) {
                b33Var.l(do3Var3);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var3 = t.O0;
            nl8.B(b33Var, ne1Var3, ka1VarA);
            ne1 ne1Var4 = t.N0;
            nl8.B(b33Var, ne1Var4, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var5 = t.P0;
            nl8.B(b33Var, ne1Var5, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var6 = t.M0;
            nl8.B(b33Var, ne1Var6, ll5VarB);
            ll5 ll5VarF = l68.f(il5Var2, 1.0f);
            mb0 mb0Var = t.t0;
            us usVar = rw.c;
            el7 el7VarA = cl7.a(usVar, mb0Var, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarF);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var3);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var3, el7VarA);
            nl8.B(b33Var, ne1Var4, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var5, b33Var);
            nl8.B(b33Var, ne1Var6, ll5VarB2);
            gl7 gl7Var = gl7.a;
            ll5 ll5VarA = gl7Var.a(il5Var2, 1.0f, true);
            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarA);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var3);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var3, ka1VarA2);
            nl8.B(b33Var, ne1Var4, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var5, b33Var);
            nl8.B(b33Var, ne1Var6, ll5VarB3);
            String strI = un9.i(R.string.lyrics_timing, b33Var);
            rb2 rb2Var = i89.b;
            z69.b(strI, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).k, b33Var, 0, 0, 131066);
            int i4 = i3 & 14;
            int i5 = (i3 << 3) & 896;
            z69.b(n0(j, b33Var), null, j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(rb2Var)).c, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, i5, 0, 131066);
            b33Var.q(true);
            zh0 zh0Var = kf1.a;
            if (j != 0) {
                b33Var.b0(-1990079849);
                String strI2 = un9.i(R.string.lyrics_reset, b33Var);
                i2 = i3;
                boolean z3 = (i2 & 896) == 256;
                Object objP = b33Var.P();
                if (z3 || objP == zh0Var) {
                    objP = new ep1(h13Var, (byte) 13);
                    b33Var.k0(objP);
                }
                C(strI2, false, j2, (f13) objP, b33Var, i5 | 48);
                il5Var = il5Var2;
                d6.j(b33Var, l68.o(il5Var, 8.0f));
                b33Var.q(false);
            } else {
                i2 = i3;
                il5Var = il5Var2;
                b33Var.b0(-1989917440);
                b33Var.q(false);
            }
            il5 il5Var3 = il5Var;
            C(un9.i(R.string.lyrics_done, b33Var), true, j2, f13Var, b33Var, i5 | 48 | (i2 & 7168));
            wl1.v(b33Var, true, il5Var3, 12.0f, b33Var);
            ll5 ll5VarF2 = l68.f(il5Var3, 1.0f);
            ys ysVar = new ys(8.0f, true, new qi0((byte) 6));
            mb0 mb0Var2 = t.s0;
            el7 el7VarA2 = cl7.a(ysVar, mb0Var2, b33Var, 6);
            int iHashCode4 = Long.hashCode(b33Var.U);
            sb6 sb6VarM4 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, ll5VarF2);
            b33Var.e0();
            if (b33Var.T) {
                do3Var = do3Var3;
                b33Var.l(do3Var);
            } else {
                do3Var = do3Var3;
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var3, el7VarA2);
            nl8.B(b33Var, ne1Var4, sb6VarM4);
            fo0.t(iHashCode4, b33Var, ne1Var5, b33Var);
            nl8.B(b33Var, ne1Var6, ll5VarB4);
            String strConcat = "« ".concat(Q(0.5d));
            ll5 ll5VarA2 = gl7Var.a(il5Var3, 1.0f, true);
            int i6 = i2 & 896;
            boolean z4 = (i4 == 4) | (i6 == 256);
            Object objP2 = b33Var.P();
            if (z4 || objP2 == zh0Var) {
                h13Var2 = h13Var;
                ne1Var = ne1Var6;
                ne1Var2 = ne1Var5;
                do3Var2 = do3Var;
                final byte b2 = 0;
                j3 = j;
                objP2 = new f13() { // from class: e45
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b3 = b2;
                        dj9 dj9Var = dj9.a;
                        long j6 = j3;
                        h13 h13Var3 = h13Var2;
                        switch (b3) {
                            case 0:
                                y12.B(h13Var3, j6, 500L);
                                break;
                            case 1:
                                y12.B(h13Var3, j6, 100L);
                                break;
                            case 2:
                                y12.B(h13Var3, j6, -100L);
                                break;
                            default:
                                y12.B(h13Var3, j6, -500L);
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP2);
            } else {
                h13Var2 = h13Var;
                ne1Var = ne1Var6;
                ne1Var2 = ne1Var5;
                do3Var2 = do3Var;
                j3 = j;
            }
            int i7 = i2 & 112;
            do3 do3Var4 = do3Var2;
            x(strConcat, j2, ll5VarA2, (f13) objP2, b33Var, i7);
            String strConcat2 = "‹ ".concat(Q(0.1d));
            ll5 ll5VarA3 = gl7Var.a(il5Var3, 1.0f, true);
            boolean z5 = (i6 == 256) | (i4 == 4);
            Object objP3 = b33Var.P();
            if (z5 || objP3 == zh0Var) {
                z = true;
                final char c2 = 1 == true ? 1 : 0;
                objP3 = new f13() { // from class: e45
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b3 = c2;
                        dj9 dj9Var = dj9.a;
                        long j6 = j3;
                        h13 h13Var3 = h13Var2;
                        switch (b3) {
                            case 0:
                                y12.B(h13Var3, j6, 500L);
                                break;
                            case 1:
                                y12.B(h13Var3, j6, 100L);
                                break;
                            case 2:
                                y12.B(h13Var3, j6, -100L);
                                break;
                            default:
                                y12.B(h13Var3, j6, -500L);
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP3);
            } else {
                z = true;
            }
            x(strConcat2, j2, ll5VarA3, (f13) objP3, b33Var, i7);
            String strConcat3 = Q(0.1d).concat(" ›");
            ll5 ll5VarA4 = gl7Var.a(il5Var3, 1.0f, z);
            boolean z6 = (i6 == 256) | (i4 == 4);
            Object objP4 = b33Var.P();
            if (z6 || objP4 == zh0Var) {
                final byte b3 = 2;
                j4 = j;
                objP4 = new f13() { // from class: e45
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b32 = b3;
                        dj9 dj9Var = dj9.a;
                        long j6 = j4;
                        h13 h13Var3 = h13Var2;
                        switch (b32) {
                            case 0:
                                y12.B(h13Var3, j6, 500L);
                                break;
                            case 1:
                                y12.B(h13Var3, j6, 100L);
                                break;
                            case 2:
                                y12.B(h13Var3, j6, -100L);
                                break;
                            default:
                                y12.B(h13Var3, j6, -500L);
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP4);
            } else {
                j4 = j;
            }
            j5 = j4;
            x(strConcat3, j2, ll5VarA4, (f13) objP4, b33Var, i7);
            String strConcat4 = Q(0.5d).concat(" »");
            ll5 ll5VarA5 = gl7Var.a(il5Var3, 1.0f, true);
            boolean z7 = (i6 == 256) | (i4 == 4);
            Object objP5 = b33Var.P();
            if (z7 || objP5 == zh0Var) {
                final byte b4 = 3;
                objP5 = new f13() { // from class: e45
                    @Override // defpackage.f13
                    public final Object a() {
                        byte b32 = b4;
                        dj9 dj9Var = dj9.a;
                        long j6 = j5;
                        h13 h13Var3 = h13Var2;
                        switch (b32) {
                            case 0:
                                y12.B(h13Var3, j6, 500L);
                                break;
                            case 1:
                                y12.B(h13Var3, j6, 100L);
                                break;
                            case 2:
                                y12.B(h13Var3, j6, -100L);
                                break;
                            default:
                                y12.B(h13Var3, j6, -500L);
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP5);
            }
            x(strConcat4, j2, ll5VarA5, (f13) objP5, b33Var, i7);
            wl1.v(b33Var, true, il5Var3, 4.0f, b33Var);
            ll5 ll5VarF3 = l68.f(il5Var3, 1.0f);
            el7 el7VarA3 = cl7.a(usVar, mb0Var2, b33Var, 0);
            int iHashCode5 = Long.hashCode(b33Var.U);
            sb6 sb6VarM5 = b33Var.m();
            ll5 ll5VarB5 = bi1.B(b33Var, ll5VarF3);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var4);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var3, el7VarA3);
            nl8.B(b33Var, ne1Var4, sb6VarM5);
            fo0.t(iHashCode5, b33Var, ne1Var2, b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB5);
            z69.b(un9.i(R.string.lyrics_earlier, b33Var), gl7Var.a(il5Var3, 1.0f, true), k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).l, b33Var, 0, 0, 131064);
            z69.b(un9.i(R.string.lyrics_later, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).l, b33Var, 0, 0, 131066);
            wl1.v(b33Var, true, il5Var3, 6.0f, b33Var);
            z69.b(un9.i(R.string.lyrics_timing_hint, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).j, b33Var, 0, 0, 131066);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            h13Var2 = h13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new k01(j5, j2, h13Var2, f13Var, i);
        }
    }

    public static final void B(h13 h13Var, long j, long j2) {
        h13Var.b(Long.valueOf(v62.C(j + j2, -15000L, 15000L)));
    }

    public static final void C(final String str, final boolean z, final long j, final f13 f13Var, lf1 lf1Var, final int i) {
        String str2;
        int i2;
        b33 b33Var;
        long j2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-496870150);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (b33Var2.g(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.f(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var2.i(f13Var) ? 2048 : 1024;
        }
        if (b33Var2.S(i2 & 1, (i2 & 1171) != 1170)) {
            ll5 ll5VarH0 = rr5.h0(eh9.Z(bi1.h(rr5.B(l68.j(il5.b, 36.0f, 0.0f, 2), hk7.a(50)), z ? j : p81.c(j, 0.08f), oz.z), false, null, null, f13Var, 15), 14.0f, 0.0f, 2);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarH0);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, b85VarC);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            b89 b89Var = ((dh9) b33Var2.k(i89.b)).k;
            if (z) {
                b33Var2.b0(987959966);
                long j3 = ((k76) b33Var2.k(i89.a)).a;
                b33Var2.q(false);
                j2 = j3;
            } else {
                b33Var2.b0(987960471);
                b33Var2.q(false);
                j2 = j;
            }
            z69.b(str2, null, j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var2, i2 & 14, 0, 131066);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: g45
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    y12.C(str, z, j, f13Var, (lf1) obj, o42.t0(i | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static void D(SpannableStringBuilder spannableStringBuilder, Object obj, int i, int i2) {
        for (Object obj2 : spannableStringBuilder.getSpans(i, i2, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i && spannableStringBuilder.getSpanEnd(obj2) == i2 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i, i2, 33);
    }

    public static final nu7 E(kv7 kv7Var, s57 s57Var) {
        boolean z = kv7Var.j() == vp1.X;
        return new nu7(F(kv7Var.k(), z, true, kv7Var.l(), s57Var), F(kv7Var.i(), z, false, kv7Var.h(), s57Var), z);
    }

    public static final fu7 F(zt7 zt7Var, boolean z, boolean z2, int i, s57 s57Var) {
        long jA;
        long j;
        int i2 = z2 ? zt7Var.c : zt7Var.d;
        if (i != zt7Var.b) {
            return zt7Var.a(i2);
        }
        switch (s57Var.X) {
            case 13:
                String str = zt7Var.f.a.a.Y;
                jA = or8.a(jp8.d(str, i2), jp8.c(str, i2));
                break;
            default:
                jA = zt7Var.f.l(i2);
                break;
        }
        if (z ^ z2) {
            int i3 = q79.c;
            j = jA >> 32;
        } else {
            int i4 = q79.c;
            j = 4294967295L & jA;
        }
        return zt7Var.a((int) j);
    }

    public static Map G(List list, r26 r26Var) {
        r26Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            s33 s33VarI = I((String) it.next(), r26Var);
            if (s33VarI != null) {
                Float f = (Float) linkedHashMap.get(s33VarI);
                linkedHashMap.put(s33VarI, Float.valueOf((f != null ? f.floatValue() : 0.0f) + 1.0f));
            }
        }
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        float fL1 = i81.l1(collectionValues);
        if (fL1 <= 0.0f) {
            return he2.X;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(r65.g0(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), Float.valueOf(((Number) entry.getValue()).floatValue() / fL1));
        }
        return linkedHashMap2;
    }

    public static s33 I(String str, r26 r26Var) {
        str.getClass();
        r26Var.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        Pattern patternCompile = Pattern.compile("[^a-z0-9&]+");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(lowerCase).replaceAll(" ");
        strReplaceAll.getClass();
        String strN = u06.n(" ", rp8.D0(strReplaceAll).toString(), " ");
        if (J(new String[]{"koplo", "dangdut", "jaranan"}, strN)) {
            return s33.Z;
        }
        if (J(new String[]{"campursari"}, strN)) {
            return s33.h0;
        }
        if (J(new String[]{"keroncong", "kroncong"}, strN)) {
            return s33.i0;
        }
        if (J(new String[]{"java pop", "javanese", "pop jawa", "pop sunda", "sundanese"}, strN)) {
            return s33.Y;
        }
        boolean zJ = J(new String[]{" k pop", " kpop", "korean", " k indie", " k rock"}, strN);
        s33 s33Var = s33.j0;
        if (zJ) {
            return s33Var;
        }
        boolean zJ2 = J(new String[]{" j pop", " jpop", "japanese", "anime", "city pop", " j rock"}, strN);
        s33 s33Var2 = s33.k0;
        if (zJ2) {
            return s33Var2;
        }
        boolean zJ3 = J(new String[]{"indonesian pop", "pop indonesia", " indo pop", "pop indo"}, strN);
        s33 s33Var3 = s33.X;
        if (zJ3) {
            return s33Var3;
        }
        if (J(new String[]{"nasheed", "nasyid", "sholawat", "shalawat", "qasidah", "islamic", "gospel", "worship", "christian", "religious", "devotional"}, strN)) {
            return s33.w0;
        }
        if (J(new String[]{" lo fi", " lofi", "chillhop"}, strN)) {
            return s33.C0;
        }
        if (J(new String[]{"indie", "bedroom pop", "dream pop", "shoegaze", "math rock", "jangle"}, strN)) {
            return s33.m0;
        }
        boolean zJ4 = J(new String[]{"post punk", "britpop", "garage rock", "new wave"}, strN);
        s33 s33Var4 = s33.n0;
        if (zJ4) {
            return s33Var4;
        }
        if (J(new String[]{"metal", "deathcore", "grindcore"}, strN)) {
            return s33.o0;
        }
        if (J(new String[]{"punk", " emo ", "screamo", "hardcore"}, strN) && !J(new String[]{"happy hardcore"}, strN)) {
            return s33.p0;
        }
        if (J(new String[]{"hip hop", "hiphop", " rap ", " rap", " trap ", " drill ", " grime ", "boom bap"}, strN)) {
            return s33.q0;
        }
        if (J(new String[]{"r&b", " rnb ", "rhythm and blues", " soul ", "neo soul", " funk ", "motown", "new jack swing", "quiet storm"}, strN)) {
            return s33.r0;
        }
        if (J(new String[]{"funkot", "breakbeat", "jedag", "jungle dutch", "dj remix"}, strN)) {
            return s33.t0;
        }
        if (J(new String[]{"edm", "electronic", "electronica", " house", "techno", "trance", "dubstep", "drum and bass", "dance music", "future bass", "hardstyle", "uk garage", "happy hardcore"}, strN)) {
            return s33.s0;
        }
        if (J(new String[]{"jazz", " swing ", "bossa nova", "bebop"}, strN)) {
            return s33.u0;
        }
        if (J(new String[]{"blues"}, strN)) {
            return s33.B0;
        }
        if (J(new String[]{"reggae", " ska ", "dancehall", " dub "}, strN) && !J(new String[]{"reggaeton"}, strN)) {
            return s33.y0;
        }
        if (J(new String[]{"reggaeton", "latin", "salsa", "bachata", "cumbia"}, strN)) {
            return s33.z0;
        }
        if (J(new String[]{"country", "bluegrass", "americana"}, strN)) {
            return s33.A0;
        }
        if (J(new String[]{"classical", "orchestral", " opera", "baroque", "chamber music", "symphon"}, strN)) {
            return s33.x0;
        }
        if (J(new String[]{"folk", "acoustic", "singer songwriter"}, strN)) {
            return s33.v0;
        }
        if (J(new String[]{"rock", "grunge"}, strN)) {
            return s33Var4;
        }
        if (!J(new String[]{"pop", "ballad", " teen ", "boy band", "girl group", " idol", " dance "}, strN)) {
            return null;
        }
        int iOrdinal = r26Var.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? s33.l0 : s33Var2 : s33Var : s33Var3;
    }

    public static final boolean J(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (rp8.R(str, str2, false)) {
                return true;
            }
        }
        return false;
    }

    public static final void K(zl1 zl1Var, CancellationException cancellationException) {
        t14 t14Var = (t14) zl1Var.k0(u02.t0);
        if (t14Var != null) {
            t14Var.j(cancellationException);
        }
    }

    public static final Object L(t14 t14Var, fk1 fk1Var) {
        t14Var.j(null);
        Object objX0 = t14Var.x0(fk1Var);
        return objX0 == jm1.X ? objX0 : dj9.a;
    }

    public static final fu7 M(fu7 fu7Var, zt7 zt7Var, int i) {
        return new fu7(zt7Var.f.a(i), i, fu7Var.c);
    }

    public static final int N(rm7 rm7Var, String str) {
        rm7Var.getClass();
        int columnCount = rm7Var.getColumnCount();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= columnCount) {
                i2 = -1;
                break;
            }
            if (str.equals(rm7Var.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        String strF = yf9.f('`', "`", str);
        int columnCount2 = rm7Var.getColumnCount();
        while (true) {
            if (i >= columnCount2) {
                i = -1;
                break;
            }
            if (strF.equals(rm7Var.getColumnName(i))) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return i;
        }
        return -1;
    }

    public static n87 O(ArrayList arrayList, long j) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        long j2 = 0;
        long j3 = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g76 g76Var = (g76) obj;
            long jLongValue = ((Number) g76Var.X).longValue();
            Map map = (Map) g76Var.Y;
            if (map.isEmpty() || jLongValue <= j2) {
                j2 = j2;
            } else {
                j3 += jLongValue;
                for (Map.Entry entry : map.entrySet()) {
                    s33 s33Var = (s33) entry.getKey();
                    float fFloatValue = ((Number) entry.getValue()).floatValue();
                    Double d2 = (Double) linkedHashMap.get(s33Var);
                    linkedHashMap.put(s33Var, Double.valueOf((d2 != null ? d2.doubleValue() : 0.0d) + (jLongValue * fFloatValue)));
                    j2 = j2;
                }
            }
        }
        long j4 = j2;
        if (j <= j4 || j3 <= j4) {
            return n87.c;
        }
        float f = (float) (j3 / j);
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f < 0.3f) {
            return new n87(-1, ge2.X);
        }
        Set setEntrySet = linkedHashMap.entrySet();
        setEntrySet.getClass();
        List listK1 = i81.k1(setEntrySet, new iu(new sg5((byte) 25), (byte) 14));
        int size2 = listK1.size();
        long[] jArr = new long[size2];
        for (int i2 = 0; i2 < size2; i2++) {
            Object value = ((Map.Entry) listK1.get(i2)).getValue();
            value.getClass();
            jArr[i2] = Math.round(((Number) value).doubleValue());
        }
        int[] iArrU = d6.U(jArr);
        ArrayList arrayList2 = new ArrayList();
        int size3 = listK1.size();
        for (int i3 = 0; i3 < size3 && arrayList2.size() < 3 && (i3 <= 0 || iArrU[i3] >= 10); i3++) {
            Object key = ((Map.Entry) listK1.get(i3)).getKey();
            key.getClass();
            arrayList2.add(new t33((s33) key, iArrU[i3]));
        }
        int i4 = 0;
        for (int i5 : iArrU) {
            if (i5 >= 12) {
                i4++;
            }
        }
        return new n87(i4, arrayList2);
    }

    public static final String Q(double d2) {
        return String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
    }

    public static final char R(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        Locale locale = ((Configuration) b33Var.k(ch.a)).getLocales().get(0);
        boolean zG = b33Var.g(locale);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = Character.valueOf(DecimalFormatSymbols.getInstance(locale).getDecimalSeparator());
            b33Var.k0(objP);
        }
        return ((Character) objP).charValue();
    }

    public static double S(double[] dArr, double[] dArr2) {
        double d2 = dArr[0] - dArr2[0];
        double d3 = dArr[1] - dArr2[1];
        double d4 = dArr[2] - dArr2[2];
        return (d4 * d4) + (d3 * d3) + (d2 * d2);
    }

    public static final void T(zl1 zl1Var) {
        t14 t14Var = (t14) zl1Var.k0(u02.t0);
        if (t14Var != null && !t14Var.d()) {
            throw t14Var.B();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object U(js2 js2Var, ek1 ek1Var) {
        ft2 ft2Var;
        ad7 ad7VarE;
        g e;
        bj bjVar;
        Object obj;
        ln0 ln0Var = sd0.k;
        if (ek1Var instanceof ft2) {
            ft2Var = (ft2) ek1Var;
            int i = ft2Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ft2Var.k0 = i - Integer.MIN_VALUE;
            } else {
                ft2Var = new ft2(ek1Var);
            }
        }
        Object obj2 = ft2Var.j0;
        int i2 = ft2Var.k0;
        if (i2 == 0) {
            ad7VarE = yf9.e(obj2);
            ad7VarE.X = ln0Var;
            bj bjVar2 = new bj((Object) ad7VarE, (byte) 6);
            try {
                ft2Var.h0 = ad7VarE;
                ft2Var.i0 = bjVar2;
                ft2Var.k0 = 1;
                Object objA = js2Var.a(bjVar2, ft2Var);
                Object obj3 = jm1.X;
                if (objA == obj3) {
                    return obj3;
                }
            } catch (g e2) {
                e = e2;
                bjVar = bjVar2;
                if (e.X == bjVar) {
                }
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bjVar = ft2Var.i0;
            ad7VarE = ft2Var.h0;
            try {
                x32.R(obj2);
            } catch (g e3) {
                e = e3;
                if (e.X == bjVar) {
                    throw e;
                }
                zl1 zl1Var = ft2Var.Y;
                zl1Var.getClass();
                T(zl1Var);
                obj = ad7VarE.X;
                if (obj == ln0Var) {
                }
            }
        }
        obj = ad7VarE.X;
        if (obj == ln0Var) {
            return obj;
        }
        w57.n("Expected at least one element");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object V(js2 js2Var, v13 v13Var, ek1 ek1Var) {
        gt2 gt2Var;
        ad7 ad7Var;
        g e;
        dk0 dk0Var;
        Object obj;
        ln0 ln0Var = sd0.k;
        if (ek1Var instanceof gt2) {
            gt2Var = (gt2) ek1Var;
            int i = gt2Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                gt2Var.k0 = i - Integer.MIN_VALUE;
            } else {
                gt2Var = new gt2(ek1Var);
            }
        }
        Object obj2 = gt2Var.j0;
        int i2 = gt2Var.k0;
        if (i2 == 0) {
            ad7 ad7VarE = yf9.e(obj2);
            ad7VarE.X = ln0Var;
            dk0 dk0Var2 = new dk0(v13Var, ad7VarE, (byte) 5);
            try {
                gt2Var.h0 = ad7VarE;
                gt2Var.i0 = dk0Var2;
                gt2Var.k0 = 1;
                Object objA = js2Var.a(dk0Var2, gt2Var);
                Object obj3 = jm1.X;
                if (objA == obj3) {
                    return obj3;
                }
                ad7Var = ad7VarE;
            } catch (g e2) {
                ad7Var = ad7VarE;
                e = e2;
                dk0Var = dk0Var2;
                if (e.X == dk0Var) {
                }
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dk0Var = gt2Var.i0;
            ad7Var = gt2Var.h0;
            try {
                x32.R(obj2);
            } catch (g e3) {
                e = e3;
                if (e.X == dk0Var) {
                    throw e;
                }
                zl1 zl1Var = gt2Var.Y;
                zl1Var.getClass();
                T(zl1Var);
                obj = ad7Var.X;
                if (obj == ln0Var) {
                }
            }
        }
        obj = ad7Var.X;
        if (obj == ln0Var) {
            return obj;
        }
        w57.n("Expected at least one element matching the predicate");
        return null;
    }

    public static final Object W(yk3 yk3Var, o4 o4Var) {
        Object obj = yk3Var.r.a.get(o4Var);
        if (obj != null) {
            return obj;
        }
        Object obj2 = yk3Var.t.n.a.get(o4Var);
        return obj2 == null ? o4Var.b : obj2;
    }

    public static final Object X(j26 j26Var, o4 o4Var) {
        Object obj = j26Var.j.a.get(o4Var);
        return obj == null ? o4Var.b : obj;
    }

    public static final hl3 Y() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.FullscreenExit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(6.0f, 16.0f);
        w86Var.g(2.0f);
        w86Var.n(2.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.n(-3.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.h(6.0f, 14.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.l(0.45f, 1.0f, 1.0f, 1.0f);
        u06.y(w86Var, 8.0f, 8.0f, 6.0f, 8.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(3.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.h(10.0f, 6.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(2.0f);
        w86Var.c();
        w86Var.j(15.0f, 19.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.n(-2.0f);
        w86Var.g(2.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.g(-3.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(3.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        u06.y(w86Var, 16.0f, 8.0f, 16.0f, 6.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(3.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(3.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.g(-2.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final t14 Z(zl1 zl1Var) {
        t14 t14Var = (t14) zl1Var.k0(u02.t0);
        if (t14Var != null) {
            return t14Var;
        }
        ju1.n("Current context doesn't contain Job in it: ", zl1Var);
        return null;
    }

    public static final void a(final zf2 zf2Var, final ik7 ik7Var, final aj0 aj0Var, final ny3 ny3Var, final h13 h13Var, final h13 h13Var2, final f13 f13Var, final z46 z46Var, final String str, final wp7 wp7Var, lf1 lf1Var, final int i) {
        int i2;
        ik7Var.getClass();
        aj0Var.getClass();
        ny3Var.getClass();
        h13Var.getClass();
        h13Var2.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-973220659);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(zf2Var) : b33Var.i(zf2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var.g(ik7Var) : b33Var.i(ik7Var) ? 32 : 16;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? b33Var.g(ny3Var) : b33Var.i(ny3Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var.i(h13Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var.i(h13Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= b33Var.i(f13Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= b33Var.g(z46Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= b33Var.g(str) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= (1073741824 & i) == 0 ? b33Var.g(wp7Var) : b33Var.i(wp7Var) ? 536870912 : 268435456;
        }
        if (!b33Var.S(i2 & 1, (306783251 & i2) != 306783250)) {
            b33Var.V();
        } else if (zp8.N(ik7Var.a, "MPSP", false)) {
            b33Var.b0(2107852693);
            int i3 = i2;
            int i4 = i3 >> 6;
            dt1.x(zf2Var, ik7Var.a, ny3Var, h13Var2, f13Var, z46Var, wp7Var, b33Var, ((i3 >> 9) & 3670016) | 8 | (i3 & 14) | ((i3 >> 3) & 896) | (i4 & 7168) | (i4 & 57344) | (i4 & 458752) | 2097152);
            b33Var.q(false);
        } else {
            int i5 = i2;
            b33Var.b0(2107954528);
            int i6 = i5 >> 3;
            st3.a(zf2Var, ik7Var.a, ny3Var, h13Var, h13Var2, f13Var, z46Var, str, wp7Var, b33Var, 8 | (i5 & 14) | (i6 & 896) | (i6 & 7168) | (i6 & 57344) | (i6 & 458752) | (i6 & 3670016) | (29360128 & i6) | 134217728 | (i6 & 234881024));
            b33Var = b33Var;
            b33Var.q(false);
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: c66
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    y12.a(zf2Var, ik7Var, aj0Var, ny3Var, h13Var, h13Var2, f13Var, z46Var, str, wp7Var, (lf1) obj, o42.t0(i | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final hl3 a0() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Link", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(17.0f, 7.0f);
        w86Var.g(-3.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(3.0f);
        w86Var.e(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
        w86Var.l(-1.35f, 3.0f, -3.0f, 3.0f);
        w86Var.g(-3.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(3.0f);
        w86Var.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        w86Var.k(19.76f, 7.0f, 17.0f, 7.0f);
        w86Var.c();
        w86Var.j(8.0f, 12.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(6.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.f(9.0f);
        w86Var.d(8.45f, 11.0f, 8.0f, 11.45f, 8.0f, 12.0f);
        w86Var.c();
        w86Var.j(10.0f, 15.0f);
        w86Var.f(7.0f);
        w86Var.e(-1.65f, 0.0f, -3.0f, -1.35f, -3.0f, -3.0f);
        w86Var.l(1.35f, -3.0f, 3.0f, -3.0f);
        w86Var.g(3.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.f(7.0f);
        w86Var.e(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        w86Var.l(2.24f, 5.0f, 5.0f, 5.0f);
        w86Var.g(3.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.d(11.0f, 15.45f, 10.55f, 15.0f, 10.0f, 15.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static final void b(zf2 zf2Var, jk7 jk7Var, aj0 aj0Var, ny3 ny3Var, h13 h13Var, h13 h13Var2, f13 f13Var, z46 z46Var, wp7 wp7Var, lf1 lf1Var, int i) {
        int i2;
        jk7Var.getClass();
        aj0Var.getClass();
        ny3Var.getClass();
        h13Var.getClass();
        h13Var2.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1478459936);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(zf2Var) : b33Var.i(zf2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var.g(jk7Var) : b33Var.i(jk7Var) ? 32 : 16;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? b33Var.g(ny3Var) : b33Var.i(ny3Var) ? 2048 : 1024;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var.i(h13Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= b33Var.i(f13Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= b33Var.g(z46Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= (134217728 & i) == 0 ? b33Var.g(wp7Var) : b33Var.i(wp7Var) ? 67108864 : 33554432;
        }
        if (b33Var.S(i2 & 1, (38339603 & i2) != 38339602)) {
            int i3 = (i2 & 14) | 8 | ((i2 >> 3) & 896);
            int i4 = i2 >> 6;
            y76.d(zf2Var, jk7Var.a, ny3Var, h13Var2, f13Var, z46Var, wp7Var, b33Var, i3 | (i4 & 7168) | (57344 & i4) | (458752 & i4) | 2097152 | (i4 & 3670016));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new uc(zf2Var, jk7Var, aj0Var, ny3Var, h13Var, h13Var2, f13Var, z46Var, wp7Var, i, (byte) 1);
        }
    }

    public static final hl3 b0() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.LocationOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 2.0f);
        w86VarD.e(-4.2f, 0.0f, -8.0f, 3.22f, -8.0f, 8.2f);
        w86VarD.e(0.0f, 3.18f, 2.45f, 6.92f, 7.34f, 11.23f);
        w86VarD.e(0.38f, 0.33f, 0.95f, 0.33f, 1.33f, 0.0f);
        w86VarD.d(17.55f, 17.12f, 20.0f, 13.38f, 20.0f, 10.2f);
        w86VarD.d(20.0f, 5.22f, 16.2f, 2.0f, 12.0f, 2.0f);
        w86VarD.c();
        w86VarD.j(12.0f, 12.0f);
        w86VarD.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        w86VarD.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        w86VarD.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        w86VarD.d(14.0f, 11.1f, 13.1f, 12.0f, 12.0f, 12.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static final void c(rc8 rc8Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        zq5 zq5Var;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1643013736);
        int i2 = (b33Var2.i(rc8Var) ? 4 : 2) | i;
        byte b2 = 18;
        boolean z = true;
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) b33Var2.k(ch.b);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = k35.i.w(y76.D(context));
                b33Var2.k0(objP);
            }
            k35 k35Var = (k35) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = mj7.s0(b33Var2);
                b33Var2.k0(objP2);
            }
            im1 im1Var = (im1) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
                objP3 = n62.N(rc8Var.k);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var2 = (zq5) objP3;
            String strI = un9.i(R.string.lyrics_edit_title, b33Var2);
            String strI2 = un9.i(R.string.lyrics_cancel, b33Var2);
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var) {
                objP4 = new bv4(b2);
                b33Var2.k0(objP4);
            }
            oo6 oo6Var = new oo6(strI2, false, true, false, (f13) objP4, 54);
            String strI3 = un9.i(R.string.lyrics_save, b33Var2);
            boolean zI = b33Var2.i(im1Var);
            if ((i2 & 14) != 4 && !b33Var2.i(rc8Var)) {
                z = false;
            }
            boolean zI2 = zI | z | b33Var2.i(k35Var);
            Object objP5 = b33Var2.P();
            if (zI2 || objP5 == zh0Var) {
                zq5Var = zq5Var2;
                qh qhVar = new qh((Object) im1Var, (Object) rc8Var, (Object) k35Var, f13Var, (Object) zq5Var, (byte) 19);
                b33Var2.k0(qhVar);
                objP5 = qhVar;
            } else {
                zq5Var = zq5Var2;
            }
            b33Var = b33Var2;
            n62.j(strI, null, r55.Z(oo6Var, new oo6(strI3, true, false, false, (f13) objP5, 28)), f13Var, null, false, false, rw.Y(-1802928443, new o71(zq5Var, (byte) 7), b33Var2), b33Var, 12586032, 112);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bo4(rc8Var, f13Var, i, (byte) 13);
        }
    }

    public static final hl3 c0() {
        hl3 hl3Var = d;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Settings", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(19.5f, 12.0f);
        w86VarD.e(0.0f, -0.23f, -0.01f, -0.45f, -0.03f, -0.68f);
        w86VarD.i(1.86f, -1.41f);
        w86VarD.e(0.4f, -0.3f, 0.51f, -0.86f, 0.26f, -1.3f);
        w86VarD.i(-1.87f, -3.23f);
        w86VarD.e(-0.25f, -0.44f, -0.79f, -0.62f, -1.25f, -0.42f);
        w86VarD.i(-2.15f, 0.91f);
        w86VarD.e(-0.37f, -0.26f, -0.76f, -0.49f, -1.17f, -0.68f);
        w86VarD.i(-0.29f, -2.31f);
        w86VarD.d(14.8f, 2.38f, 14.37f, 2.0f, 13.87f, 2.0f);
        w86VarD.g(-3.73f);
        w86VarD.d(9.63f, 2.0f, 9.2f, 2.38f, 9.14f, 2.88f);
        w86VarD.h(8.85f, 5.19f);
        w86VarD.e(-0.41f, 0.19f, -0.8f, 0.42f, -1.17f, 0.68f);
        w86VarD.h(5.53f, 4.96f);
        w86VarD.e(-0.46f, -0.2f, -1.0f, -0.02f, -1.25f, 0.42f);
        w86VarD.h(2.41f, 8.62f);
        w86VarD.e(-0.25f, 0.44f, -0.14f, 0.99f, 0.26f, 1.3f);
        w86VarD.i(1.86f, 1.41f);
        w86VarD.d(4.51f, 11.55f, 4.5f, 11.77f, 4.5f, 12.0f);
        w86VarD.l(0.01f, 0.45f, 0.03f, 0.68f);
        w86VarD.i(-1.86f, 1.41f);
        w86VarD.e(-0.4f, 0.3f, -0.51f, 0.86f, -0.26f, 1.3f);
        w86VarD.i(1.87f, 3.23f);
        w86VarD.e(0.25f, 0.44f, 0.79f, 0.62f, 1.25f, 0.42f);
        w86VarD.i(2.15f, -0.91f);
        w86VarD.e(0.37f, 0.26f, 0.76f, 0.49f, 1.17f, 0.68f);
        w86VarD.i(0.29f, 2.31f);
        w86VarD.d(9.2f, 21.62f, 9.63f, 22.0f, 10.13f, 22.0f);
        w86VarD.g(3.73f);
        w86VarD.e(0.5f, 0.0f, 0.93f, -0.38f, 0.99f, -0.88f);
        w86VarD.i(0.29f, -2.31f);
        w86VarD.e(0.41f, -0.19f, 0.8f, -0.42f, 1.17f, -0.68f);
        w86VarD.i(2.15f, 0.91f);
        w86VarD.e(0.46f, 0.2f, 1.0f, 0.02f, 1.25f, -0.42f);
        w86VarD.i(1.87f, -3.23f);
        w86VarD.e(0.25f, -0.44f, 0.14f, -0.99f, -0.26f, -1.3f);
        w86VarD.i(-1.86f, -1.41f);
        w86VarD.d(19.49f, 12.45f, 19.5f, 12.23f, 19.5f, 12.0f);
        w86VarD.c();
        w86VarD.j(12.04f, 15.5f);
        w86VarD.e(-1.93f, 0.0f, -3.5f, -1.57f, -3.5f, -3.5f);
        w86VarD.l(1.57f, -3.5f, 3.5f, -3.5f);
        w86VarD.l(3.5f, 1.57f, 3.5f, 3.5f);
        w86VarD.k(13.97f, 15.5f, 12.04f, 15.5f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        d = hl3VarD;
        return hl3VarD;
    }

    public static final void d(int i, lf1 lf1Var, h13 h13Var, String str, String str2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(781933982);
        int i2 = (b33Var.g(str) ? 4 : 2) | i | (b33Var.g(str2) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            s22.b(str, h13Var, null, str2, null, false, 0, null, false, null, b33Var, (i2 & 126) | ((i2 << 3) & 7168), 4084);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fi2(str, h13Var, str2, i, (byte) 1);
        }
    }

    public static final String d0(int i) {
        return String.format(Locale.ROOT, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf((i / 60) % 24), Integer.valueOf(i % 60)}, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ti e(int i, int i2, int i3) {
        ColorSpace rgb;
        ColorSpace.Rgb rgb2;
        ColorSpace colorSpace;
        di7 di7Var = l91.e;
        tt3.O0(i3);
        Bitmap.Config configO0 = tt3.O0(i3);
        if (tt3.o0(di7Var, di7Var)) {
            rgb = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (tt3.o0(di7Var, l91.q)) {
            rgb = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (tt3.o0(di7Var, l91.r)) {
            rgb = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (tt3.o0(di7Var, l91.o)) {
            rgb = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (tt3.o0(di7Var, l91.j)) {
            rgb = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (tt3.o0(di7Var, l91.i)) {
            rgb = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (tt3.o0(di7Var, l91.t)) {
            rgb = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (tt3.o0(di7Var, l91.s)) {
            rgb = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (tt3.o0(di7Var, l91.k)) {
            rgb = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (tt3.o0(di7Var, l91.l)) {
            rgb = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (tt3.o0(di7Var, l91.g)) {
            rgb = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (tt3.o0(di7Var, l91.h)) {
            rgb = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (tt3.o0(di7Var, l91.f)) {
            rgb = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (tt3.o0(di7Var, l91.m)) {
            rgb = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (tt3.o0(di7Var, l91.p)) {
            rgb = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else {
            if (!tt3.o0(di7Var, l91.n)) {
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 34) {
                    ColorSpace colorSpace2 = tt3.o0(di7Var, l91.v) ? ColorSpace.get(ColorSpace.Named.BT2020_HLG) : tt3.o0(di7Var, l91.w) ? ColorSpace.get(ColorSpace.Named.BT2020_PQ) : null;
                    if (colorSpace2 != null) {
                        colorSpace = colorSpace2;
                    }
                } else if (i4 >= 36) {
                    ColorSpace colorSpace3 = tt3.o0(di7Var, l91.x) ? ColorSpace.get(ColorSpace.Named.OK_LAB) : null;
                    if (colorSpace3 != null) {
                        colorSpace = colorSpace3;
                    }
                } else if (di7Var != null) {
                    String str = di7Var.a;
                    float[] fArrA = di7Var.d.a();
                    nd9 nd9Var = di7Var.g;
                    ColorSpace.Rgb.TransferParameters transferParameters = nd9Var != null ? new ColorSpace.Rgb.TransferParameters(nd9Var.b, nd9Var.c, nd9Var.d, nd9Var.e, nd9Var.f, nd9Var.g, nd9Var.a) : null;
                    float[] fArr = di7Var.i;
                    final byte b2 = 0;
                    if (transferParameters != null) {
                        rgb2 = new ColorSpace.Rgb(str, di7Var.h, fArrA, transferParameters);
                        if (!Float.isNaN(fArr[0]) && !Arrays.equals(rgb2.getTransform(), fArr)) {
                            rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                        }
                    } else {
                        float[] fArr2 = di7Var.h;
                        final zh7 zh7Var = di7Var.l;
                        DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: j91
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d2) {
                                byte b3 = b2;
                                h13 h13Var = zh7Var;
                                switch (b3) {
                                }
                                return ((Number) h13Var.b(Double.valueOf(d2))).doubleValue();
                            }
                        };
                        final zh7 zh7Var2 = di7Var.o;
                        final byte b3 = 1;
                        rgb2 = new ColorSpace.Rgb(str, fArr2, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: j91
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d2) {
                                byte b32 = b3;
                                h13 h13Var = zh7Var2;
                                switch (b32) {
                                }
                                return ((Number) h13Var.b(Double.valueOf(d2))).doubleValue();
                            }
                        }, di7Var.e, di7Var.f);
                    }
                    colorSpace = rgb2;
                } else {
                    rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                }
                return new ti(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configO0, true, colorSpace));
            }
            rgb = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        colorSpace = rgb;
        return new ti(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configO0, true, colorSpace));
    }

    public static final void f(yp3 yp3Var, lf1 lf1Var, int i) {
        k76 k76Var;
        rb2 rb2Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1462299211);
        int i2 = i | (b33Var.g(yp3Var) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(l68.j(l68.f(il5Var, 1.0f), 48.0f, 0.0f, 2), 16.0f, 10.0f);
            el7 el7VarA = cl7.a(rw.i, t.t0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            String str = yp3Var.a;
            rb2 rb2Var2 = i89.b;
            z69.b(str, null, k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var2)).d, b33Var, 0, 0, 131066);
            b33 b33Var2 = b33Var;
            String str2 = yp3Var.c;
            if (str2 == null) {
                b33Var2.b0(1253270274);
                b33Var2.q(false);
                k76Var = k76Var2;
                rb2Var = rb2Var2;
            } else {
                b33Var2.b0(1253270275);
                k76Var = k76Var2;
                rb2Var = rb2Var2;
                z69.b(str2, null, k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var2)).j, b33Var2, 0, 0, 131066);
                b33Var2 = b33Var2;
                b33Var2.q(false);
            }
            fo0.w(b33Var2, true, il5Var, 12.0f, b33Var2);
            b33 b33Var3 = b33Var2;
            z69.b(yp3Var.b, l68.q(il5Var, 0.0f, 200.0f, 1), k76Var.f, 0L, null, 0L, new k39(6), 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).d, b33Var3, 48, 0, 130040);
            b33Var = b33Var3;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gk5(yp3Var, i, (byte) 9);
        }
    }

    public static final void g(final fc5 fc5Var, final rc8 rc8Var, final long j, final f13 f13Var, final f13 f13Var2, final f13 f13Var3, final f13 f13Var4, final f13 f13Var5, lf1 lf1Var, int i) {
        f13Var.getClass();
        f13Var2.getClass();
        f13Var3.getClass();
        f13Var4.getClass();
        f13Var5.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(991142850);
        int i2 = i | (b33Var.i(fc5Var) ? 4 : 2) | (b33Var.i(rc8Var) ? 32 : 16) | (b33Var.f(j) ? 256 : 128) | (b33Var.i(f13Var5) ? 8388608 : 4194304);
        if (b33Var.S(i2 & 1, (4793491 & i2) != 4793490)) {
            final Context context = (Context) b33Var.k(ch.b);
            final bq bqVarD = y76.D(context);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = k35.i.w(bqVarD);
                b33Var.k0(objP);
            }
            final k35 k35Var = (k35) objP;
            final aj0 aj0Var = bqVarD.e;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = mj7.s0(b33Var);
                b33Var.k0(objP2);
            }
            final im1 im1Var = (im1) objP2;
            qv3.d(f13Var, null, 0.0f, false, null, null, null, rw.Y(1827994103, new x13() { // from class: c45
                /* JADX WARN: Removed duplicated region for block: B:36:0x0177  */
                @Override // defpackage.x13
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object d(Object obj, Object obj2, Object obj3) {
                    bq bqVar;
                    k35 k35Var2;
                    Context context2;
                    Object obj4;
                    rc8 rc8Var2;
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((la1) obj).getClass();
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                        hl3 hl3Var = o15.a;
                        String strI = un9.i(R.string.lyrics_edit, b33Var2);
                        f13 f13Var6 = f13Var;
                        boolean zG = b33Var2.g(f13Var6);
                        f13 f13Var7 = f13Var2;
                        boolean zG2 = zG | b33Var2.g(f13Var7);
                        Object objP3 = b33Var2.P();
                        Object obj5 = kf1.a;
                        if (zG2 || objP3 == obj5) {
                            objP3 = new az3(f13Var6, f13Var7, (byte) 1);
                            b33Var2.k0(objP3);
                        }
                        l76 l76Var = new l76(hl3Var, strI, false, (f13) objP3, 12);
                        hl3 hl3Var2 = o15.b;
                        String strI2 = un9.i(R.string.lyrics_refetch, b33Var2);
                        boolean zG3 = b33Var2.g(f13Var6);
                        bq bqVar2 = bqVarD;
                        boolean zI = zG3 | b33Var2.i(bqVar2);
                        k35 k35Var3 = k35Var;
                        boolean zI2 = zI | b33Var2.i(k35Var3);
                        Object obj6 = fc5Var;
                        boolean zI3 = zI2 | b33Var2.i(obj6);
                        Context context3 = context;
                        boolean zI4 = zI3 | b33Var2.i(context3);
                        Object objP4 = b33Var2.P();
                        if (zI4 || objP4 == obj5) {
                            Object qhVar = new qh(f13Var6, (Object) bqVar2, (Object) k35Var3, obj6, (Object) context3, (byte) 18);
                            bqVar = bqVar2;
                            k35Var2 = k35Var3;
                            context2 = context3;
                            b33Var2.k0(qhVar);
                            objP4 = qhVar;
                        } else {
                            bqVar = bqVar2;
                            k35Var2 = k35Var3;
                            context2 = context3;
                        }
                        l76 l76Var2 = new l76(hl3Var2, strI2, false, (f13) objP4, 12);
                        hl3 hl3Var3 = o15.c;
                        String strI3 = un9.i(R.string.lyrics_search, b33Var2);
                        boolean zG4 = b33Var2.g(f13Var6);
                        f13 f13Var8 = f13Var3;
                        boolean zG5 = zG4 | b33Var2.g(f13Var8);
                        Object objP5 = b33Var2.P();
                        byte b2 = 2;
                        if (zG5 || objP5 == obj5) {
                            objP5 = new az3(f13Var6, f13Var8, (byte) 2);
                            b33Var2.k0(objP5);
                        }
                        l76 l76Var3 = new l76(hl3Var3, strI3, false, (f13) objP5, 12);
                        hl3 hl3Var4 = o15.d;
                        String strI4 = un9.i(R.string.lyrics_copy, b33Var2);
                        boolean zI5 = b33Var2.i(context2);
                        rc8 rc8Var3 = rc8Var;
                        boolean zI6 = zI5 | b33Var2.i(rc8Var3) | b33Var2.g(f13Var6);
                        Object objP6 = b33Var2.P();
                        if (zI6 || objP6 == obj5) {
                            objP6 = new wz3(context2, rc8Var3, f13Var6, (byte) 22);
                            b33Var2.k0(objP6);
                        }
                        qv3.c(r55.Z(l76Var, l76Var2, l76Var3, new l76(hl3Var4, strI4, false, (f13) objP6, 12)), 4, b33Var2, 48, 0);
                        ye9 ye9VarQ = u02.q(bqVar);
                        xe9 xe9Var = ye9VarQ.i0;
                        xe9 xe9Var2 = xe9.X;
                        im1 im1Var2 = im1Var;
                        if (xe9Var != xe9Var2) {
                            Context context4 = bqVar.a;
                            context4.getClass();
                            String string = context4.getApplicationContext().getSharedPreferences("lyrics_secrets", 0).getString("key_".concat(ye9VarQ.X), "");
                            if (rp8.e0(string != null ? string : "")) {
                                b33Var2.b0(1883932715);
                                b33Var2.q(false);
                                obj4 = obj5;
                                rc8Var2 = rc8Var3;
                            } else {
                                b33Var2.b0(1883211965);
                                kf9 kf9VarY = u02.y(bqVar);
                                boolean z = rc8Var3.h != null && tt3.o0(rc8Var3.i, kf9VarY.a) && tt3.o0(rc8Var3.j, kf9VarY.b);
                                if9 if9Var = (if9) jf9.a.getValue();
                                boolean z2 = if9Var != null && tt3.o0(if9Var.a, rc8Var3.a) && if9Var.b == hf9.X;
                                hl3 hl3Var5 = o15.g;
                                String strI5 = un9.i(R.string.lyrics_translate_switch, b33Var2);
                                boolean z3 = z || z2;
                                boolean zI7 = b33Var2.i(context2) | b33Var2.i(rc8Var3) | b33Var2.i(im1Var2) | b33Var2.i(k35Var2);
                                Object objP7 = b33Var2.P();
                                if (zI7 || objP7 == obj5) {
                                    objP7 = new kb(context2, rc8Var3, im1Var2, k35Var2);
                                    b33Var2.k0(objP7);
                                }
                                h13 h13Var = (h13) objP7;
                                obj4 = obj5;
                                rc8Var2 = rc8Var3;
                                y12.i(hl3Var5, strI5, z3, h13Var, b33Var2, 384);
                                b33Var2.q(false);
                            }
                            du6 du6Var = p25.h;
                            aj0 aj0Var2 = aj0Var;
                            pj8 pj8VarV1 = aj0Var2.v1(du6Var, b33Var2, 0);
                            hl3 hl3Var6 = o15.h;
                            String strI6 = un9.i(R.string.lyrics_agent_positions, b33Var2);
                            boolean zBooleanValue = ((Boolean) pj8VarV1.getValue()).booleanValue();
                            boolean zI8 = b33Var2.i(aj0Var2);
                            Object objP8 = b33Var2.P();
                            if (zI8 || objP8 == obj4) {
                                objP8 = new sf4(aj0Var2, b2);
                                b33Var2.k0(objP8);
                            }
                            y12.i(hl3Var6, strI6, zBooleanValue, (h13) objP8, b33Var2, 384);
                            pj8 pj8VarV12 = aj0Var2.v1(p25.i, b33Var2, 0);
                            hl3 hl3Var7 = o15.i;
                            String strI7 = un9.i(R.string.lyrics_interval_dots, b33Var2);
                            boolean zBooleanValue2 = ((Boolean) pj8VarV12.getValue()).booleanValue();
                            boolean zI9 = b33Var2.i(aj0Var2);
                            Object objP9 = b33Var2.P();
                            byte b3 = 3;
                            if (zI9 || objP9 == obj4) {
                                objP9 = new sf4(aj0Var2, b3);
                                b33Var2.k0(objP9);
                            }
                            y12.i(hl3Var7, strI7, zBooleanValue2, (h13) objP9, b33Var2, 384);
                            hl3 hl3Var8 = o15.j;
                            String strI8 = un9.i(R.string.lyrics_romanize_track, b33Var2);
                            boolean z4 = rc8Var2.g;
                            boolean zI10 = b33Var2.i(im1Var2) | b33Var2.i(k35Var2) | b33Var2.i(rc8Var2);
                            Object objP10 = b33Var2.P();
                            if (zI10 || objP10 == obj4) {
                                objP10 = new ox3(im1Var2, k35Var2, rc8Var2, (byte) 12);
                                b33Var2.k0(objP10);
                            }
                            y12.i(hl3Var8, strI8, z4, (h13) objP10, b33Var2, 384);
                            qv3.g(0, b33Var2);
                            hl3 hl3Var9 = o15.n;
                            String strI9 = un9.i(R.string.lyrics_source, b33Var2);
                            String strQ0 = rr5.q0(rc8Var2.d, b33Var2);
                            if (strQ0 == null) {
                                strQ0 = um2.h(b33Var2, 60796381, R.string.lyrics_manual, b33Var2, false);
                            } else {
                                b33Var2.b0(60795482);
                                b33Var2.q(false);
                            }
                            String str = strQ0;
                            boolean zG6 = b33Var2.g(f13Var6);
                            f13 f13Var9 = f13Var4;
                            boolean zG7 = zG6 | b33Var2.g(f13Var9);
                            Object objP11 = b33Var2.P();
                            if (zG7 || objP11 == obj4) {
                                objP11 = new az3(f13Var6, f13Var9, (byte) 3);
                                b33Var2.k0(objP11);
                            }
                            y12.h(0, b33Var2, (f13) objP11, hl3Var9, strI9, str);
                            hl3 hl3Var10 = o15.f;
                            String strI10 = un9.i(R.string.lyrics_timing, b33Var2);
                            String strN0 = y12.n0(j, b33Var2);
                            boolean zG8 = b33Var2.g(f13Var6);
                            f13 f13Var10 = f13Var5;
                            boolean zG9 = zG8 | b33Var2.g(f13Var10);
                            Object objP12 = b33Var2.P();
                            if (zG9 || objP12 == obj4) {
                                objP12 = new az3(f13Var6, f13Var10, (byte) 4);
                                b33Var2.k0(objP12);
                            }
                            y12.h(0, b33Var2, (f13) objP12, hl3Var10, strI10, strN0);
                        }
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, 12582918, 126);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new d45(fc5Var, rc8Var, j, f13Var, f13Var2, f13Var3, f13Var4, f13Var5, i);
        }
    }

    public static final void h(int i, lf1 lf1Var, f13 f13Var, hl3 hl3Var, String str, String str2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(204529650);
        int i2 = i | (b33Var.g(hl3Var) ? 4 : 2) | (b33Var.g(str) ? 32 : 16) | (b33Var.g(str2) ? 256 : 128) | (b33Var.i(f13Var) ? 2048 : 1024);
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            qv3.a(str, f13Var, hl3Var, str2, null, false, false, false, 0L, null, null, null, b33Var, ((i2 >> 3) & 14) | ((i2 >> 6) & 112) | ((i2 << 6) & 896) | ((i2 << 3) & 7168), 0, 4080);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gh4((byte) 23, i, hl3Var, str, str2, f13Var);
        }
    }

    public static final void i(hl3 hl3Var, String str, boolean z, h13 h13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(879827553);
        int i2 = i | (b33Var2.g(hl3Var) ? 4 : 2) | (b33Var2.g(str) ? 32 : 16) | (b33Var2.h(z) ? 2048 : 1024) | (b33Var2.i(h13Var) ? 16384 : 8192);
        if (b33Var2.S(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z2 = ((i2 & 57344) == 16384) | ((i2 & 7168) == 2048);
            Object objP = b33Var2.P();
            if (z2 || objP == kf1.a) {
                objP = new z10(h13Var, z, (byte) 2);
                b33Var2.k0(objP);
            }
            b33Var = b33Var2;
            qv3.a(str, (f13) objP, hl3Var, null, Boolean.valueOf(z), false, false, false, 0L, null, null, null, b33Var, ((i2 >> 3) & 14) | 196608 | ((i2 << 6) & 896) | 3072 | ((i2 << 3) & 57344), 0, 4032);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zo1(hl3Var, str, z, h13Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i0(m92 m92Var) {
        if (((kl5) m92Var).X.r0) {
            eh9.x0(m92Var, 1).I1();
        }
    }

    public static final void j(String str, boolean z, h13 h13Var, ce1 ce1Var, lf1 lf1Var, int i) {
        ce1 ce1Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1226570639);
        int i2 = (b33Var.g(str) ? 4 : 2) | i | (b33Var.h(z) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= b33Var.i(h13Var) ? 256 : 128;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarF2 = l68.f(il5Var, 1.0f);
            int i3 = i2 & 112;
            boolean z3 = (i3 == 32) | ((i2 & 896) == 256);
            Object objP = b33Var.P();
            int i4 = i2;
            if (z3 || objP == kf1.a) {
                objP = new z10(h13Var, z, (byte) 3);
                b33Var.k0(objP);
            }
            ll5 ll5VarH0 = rr5.h0(eh9.Z(ll5VarF2, false, null, null, (f13) objP, 15), 0.0f, 4.0f, 1);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            z69.b(str, new e84(1.0f, true), ((k76) b33Var.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, i4 & 14, 0, 131064);
            ll5 ll5VarD = yd5.D(il5Var, 0.85f, 0.85f, 0.0f, 0.0f, 0.0f, null, false, 1048572);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarD);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            rw.c(z, h13Var, false, null, b33Var, (i4 >> 3) & 126, 12);
            b33Var.q(true);
            b33Var.q(true);
            ce1Var2 = ce1Var;
            mj7.I(z, null, qf2.c(null, 0.0f, 3).a(qf2.b(rw.f0(0.75f, 500.0f, null, 4), 14)), qf2.d(null, 0.0f, 3).a(qf2.g(null, 15)), null, rw.Y(-1474431615, new ib3(ce1Var2, (byte) 7), b33Var), b33Var, 1600518 | i3);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            ce1Var2 = ce1Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x68(str, z, h13Var, ce1Var2, i, (byte) 0);
        }
    }

    public static final m42 j0(t14 t14Var, boolean z, x14 x14Var) {
        if (t14Var instanceof g24) {
            return ((g24) t14Var).U(z, x14Var);
        }
        return t14Var.y(x14Var.m(), z, new w14(1, x14Var, x14.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, (byte) 0));
    }

    public static id6 k(u9 u9Var) {
        int i = Build.VERSION.SDK_INT;
        int pickImagesMaxLimit = (i < 33 && (i < 30 || SdkExtensions.getExtensionVersion(30) < 2)) ? Integer.MAX_VALUE : MediaStore.getPickImagesMaxLimit();
        t tVar = t.h0;
        if (i >= 33 || (i >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
            MediaStore.getPickImagesMaxLimit();
        }
        id6 id6Var = new id6();
        id6Var.a = r9.a;
        if (i >= 33 || (i >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
            MediaStore.getPickImagesMaxLimit();
        }
        id6Var.a = u9Var;
        id6Var.b = pickImagesMaxLimit;
        id6Var.c = tVar;
        return id6Var;
    }

    public static final boolean k0(zl1 zl1Var) {
        t14 t14Var = (t14) zl1Var.k0(u02.t0);
        if (t14Var != null) {
            return t14Var.d();
        }
        return true;
    }

    public static final void l(final String str, final String str2, final boolean z, final boolean z2, final boolean z3, v13 v13Var, final f13 f13Var, lf1 lf1Var, final int i, final int i2) {
        v13 v13Var2;
        int i3;
        rb2 rb2Var;
        v13 v13Var3;
        boolean z4;
        il5 il5Var;
        rb2 rb2Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1541620064);
        int i4 = (b33Var.g(str) ? 4 : 2) | i | (b33Var.g(str2) ? 32 : 16) | (b33Var.h(z) ? 256 : 128);
        if ((i & 3072) == 0) {
            i4 |= b33Var.h(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= b33Var.h(z3) ? 16384 : 8192;
        }
        int i5 = i2 & 32;
        if (i5 != 0) {
            i3 = i4 | 196608;
            v13Var2 = v13Var;
        } else {
            v13Var2 = v13Var;
            i3 = i4 | (b33Var.i(v13Var2) ? 131072 : 65536);
        }
        int i6 = i3 | (b33Var.i(f13Var) ? 1048576 : 524288);
        if (b33Var.S(i6 & 1, (i6 & 599187) != 599186)) {
            v13 v13Var4 = i5 != 0 ? null : v13Var2;
            il5 il5Var2 = il5.b;
            ll5 ll5VarK0 = mj7.k0(rr5.g0(eh9.Z(l68.f(il5Var2, 1.0f), false, null, null, f13Var, 15), 20.0f, 11.0f), z2 ? 0.45f : 1.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarK0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z5 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z5) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            rb2 rb2Var3 = i89.b;
            b89 b89VarA = b89.a(((dh9) b33Var.k(rb2Var3)).c, 0L, 0L, z ? ax2.l0 : ax2.j0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
            rb2 rb2Var4 = i89.a;
            v13 v13Var5 = v13Var4;
            z69.b(str, null, ((k76) b33Var.k(rb2Var4)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var, i6 & 14, 0, 131066);
            b33Var = b33Var;
            if (str2 != null) {
                b33Var.b0(1107273086);
                v13Var3 = v13Var5;
                rb2Var = rb2Var4;
                z69.b(str2, null, ((k76) b33Var.k(rb2Var4)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var3)).e, b33Var, (i6 >> 3) & 14, 0, 131066);
                b33Var = b33Var;
                z4 = false;
            } else {
                rb2Var = rb2Var4;
                v13Var3 = v13Var5;
                z4 = false;
                b33Var.b0(1107332668);
            }
            b33Var.q(z4);
            b33Var.q(true);
            if (z3) {
                b33Var.b0(-581701238);
                il5Var = il5Var2;
                rb2Var2 = rb2Var;
                dz6.a(l68.m(il5Var, 18.0f), ((k76) b33Var.k(rb2Var2)).f, 2.0f, 0, 0.0f, b33Var, 390, 56);
            } else {
                il5Var = il5Var2;
                rb2Var2 = rb2Var;
                b33Var.b0(-581612826);
            }
            b33Var.q(z4);
            v13 v13Var6 = v13Var3;
            if (v13Var6 == null) {
                b33Var.b0(-581593731);
            } else {
                b33Var.b0(119786244);
                v13Var6.l(b33Var, Integer.valueOf((i6 >> 15) & 14));
            }
            b33Var.q(z4);
            if (z) {
                fo0.s(8.0f, -581558514, b33Var, b33Var, il5Var);
                b33 b33Var2 = b33Var;
                fi3.a(o15.e, null, l68.m(il5Var, 20.0f), ((k76) b33Var.k(rb2Var2)).h, b33Var2, 432, 0);
                b33Var = b33Var2;
                b33Var.q(z4);
            } else {
                b33Var.b0(-581412442);
                b33Var.q(z4);
            }
            b33Var.q(true);
            v13Var2 = v13Var6;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final v13 v13Var7 = v13Var2;
            zb7VarU.d = new v13() { // from class: h45
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    y12.l(str, str2, z, z2, z3, v13Var7, f13Var, (lf1) obj, o42.t0(i | 1), i2);
                    return dj9.a;
                }
            };
        }
    }

    public static boolean l0(int i) {
        if (i == 8 || i == 7) {
            return true;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 31 || !(i == 26 || i == 27)) {
            return i2 >= 33 && i == 30;
        }
        return true;
    }

    public static final void m(zf2 zf2Var, nk7 nk7Var, aj0 aj0Var, ny3 ny3Var, h13 h13Var, f13 f13Var, z46 z46Var, String str, wp7 wp7Var, lf1 lf1Var, int i) {
        int i2;
        nk7Var.getClass();
        aj0Var.getClass();
        ny3Var.getClass();
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2127817910);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(zf2Var) : b33Var.i(zf2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var.g(nk7Var) : b33Var.i(nk7Var) ? 32 : 16;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? b33Var.g(ny3Var) : b33Var.i(ny3Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var.i(h13Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var.i(f13Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= b33Var.g(z46Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= b33Var.g(str) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= (i & 134217728) == 0 ? b33Var.g(wp7Var) : b33Var.i(wp7Var) ? 67108864 : 33554432;
        }
        boolean z = true;
        if (b33Var.S(i2 & 1, (38347795 & i2) != 38347794)) {
            String strM0 = rp8.m0(nk7Var.a, "VL");
            if (zp8.N(strM0, "MPSP", false)) {
                b33Var.b0(-428568218);
                if ((234881024 & i2) != 67108864 && ((i2 & 134217728) == 0 || !b33Var.i(wp7Var))) {
                    z = false;
                }
                Object objP = b33Var.P();
                if (z || objP == kf1.a) {
                    objP = new hw(wp7Var, (byte) 5);
                    b33Var.k0(objP);
                }
                int i3 = i2 >> 3;
                dt1.x(zf2Var, strM0, ny3Var, (h13) objP, f13Var, z46Var, wp7Var, b33Var, ((i2 >> 6) & 3670016) | (i3 & 896) | 8 | (i2 & 14) | (i3 & 57344) | (i3 & 458752) | 2097152);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                int i4 = i2;
                if (strM0.equals("RDPN") || strM0.equals("SE")) {
                    b33Var.b0(-428564055);
                    int i5 = i4 >> 6;
                    dt1.j(zf2Var, strM0, ny3Var, f13Var, z46Var, wp7Var, b33Var, 8 | (i4 & 14) | ((i4 >> 3) & 896) | (i5 & 7168) | (i5 & 57344) | 262144 | ((i4 >> 9) & 458752));
                    b33Var.q(false);
                } else {
                    b33Var.b0(-428561466);
                    int i6 = 8 | (i4 & 14);
                    int i7 = i4 >> 3;
                    r55.m(zf2Var, strM0, ny3Var, h13Var, f13Var, z46Var, str, wp7Var, b33Var, (i7 & 29360128) | i6 | (i7 & 896) | (i7 & 7168) | (i7 & 57344) | (i7 & 458752) | (i7 & 3670016) | 16777216);
                    b33Var = b33Var;
                    b33Var.q(false);
                }
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new uc(zf2Var, nk7Var, aj0Var, ny3Var, h13Var, f13Var, z46Var, str, wp7Var, i);
        }
    }

    public static final boolean m0(p74 p74Var) {
        if (p74Var.l0 == null) {
            return false;
        }
        p74 p74VarU = p74Var.u();
        return (p74VarU != null ? p74VarU.l0 : null) == null || p74Var.K0.b;
    }

    public static final void n(boolean z, v13 v13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-642000585);
        int i2 = (b33Var.h(z) ? 4 : 2) | i | (b33Var.i(v13Var) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Object objA = nv4.a(b33Var);
            if (objA == null) {
                b33Var.b0(1512740606);
                objA = ov4.a(b33Var);
            } else {
                b33Var.b0(1512737723);
            }
            b33Var.q(false);
            if (objA == null) {
                qi0.p("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean zG = b33Var.g(objA);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                st5 st5Var = objA instanceof st5 ? (st5) objA : null;
                aj0 aj0VarA = st5Var != null ? st5Var.a() : null;
                tz5 tz5Var = objA instanceof tz5 ? (tz5) objA : null;
                objP = new b80(aj0VarA, tz5Var != null ? tz5Var.b() : null);
                b33Var.k0(objP);
            }
            b80 b80Var = (b80) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = mj7.s0(b33Var);
                b33Var.k0(objP2);
            }
            im1 im1Var = (im1) objP2;
            long j = b33Var.U;
            boolean zG2 = b33Var.g(b80Var) | b33Var.f(j);
            Object objP3 = b33Var.P();
            if (zG2 || objP3 == zh0Var) {
                objP3 = new we1(im1Var, new au6(j, objA));
                b33Var.k0(objP3);
            }
            we1 we1Var = (we1) objP3;
            b33Var.b0(-348514256);
            boolean zI = b33Var.i(we1Var) | b33Var.i(v13Var);
            Object objP4 = b33Var.P();
            if (zI || objP4 == zh0Var) {
                objP4 = new sf6(we1Var, v13Var, (byte) 11);
                b33Var.k0(objP4);
            }
            mj7.e0((f13) objP4, b33Var);
            Boolean boolValueOf = Boolean.valueOf(z);
            int i3 = i2 & 14;
            boolean zI2 = b33Var.i(we1Var) | (i3 == 4);
            Object objP5 = b33Var.P();
            if (zI2 || objP5 == zh0Var) {
                objP5 = new e60((Object) we1Var, z, (byte) 12);
                b33Var.k0(objP5);
            }
            f72.g(boolValueOf, we1Var, null, (h13) objP5, b33Var, i3);
            boolean zI3 = b33Var.i(b80Var) | b33Var.i(we1Var);
            Object objP6 = b33Var.P();
            if (zI3 || objP6 == zh0Var) {
                objP6 = new z66(b80Var, we1Var, (byte) 23);
                b33Var.k0(objP6);
            }
            mj7.S(b80Var, we1Var, (h13) objP6, b33Var);
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new lh(z, v13Var, i);
        }
    }

    public static final String n0(long j, lf1 lf1Var) {
        String strJ;
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(1977471581);
        if (j == 0) {
            strJ = um2.h(b33Var, 1084492755, R.string.lyrics_timing_none, b33Var, false);
        } else {
            b33Var.b0(1084540805);
            b33Var.q(false);
            long jAbs = Math.abs(j);
            strJ = un9.j(j > 0 ? R.string.lyrics_timing_earlier : R.string.lyrics_timing_later, new Object[]{jAbs % 100 == 0 ? String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(jAbs / 1000.0d)}, 1)) : String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(jAbs / 1000.0d)}, 1))}, b33Var);
        }
        b33Var.q(false);
        return strJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(final th6 th6Var, final long j, final b89 b89Var, final long j2, final long j3, final ll5 ll5Var, lf1 lf1Var, final int i) {
        th6 th6Var2;
        ll5 ll5Var2;
        b33 b33Var;
        zb7 zb7VarU;
        v13 v13Var;
        boolean z;
        String str;
        char c2;
        String strN;
        String strN2;
        Integer num;
        String strO;
        String strValueOf;
        Object obj;
        String str2;
        int i2;
        hq2 hq2VarH0;
        String str3;
        int i3;
        int i4;
        th6Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(663744734);
        int i5 = (i & 6) == 0 ? ((i & 8) == 0 ? b33Var2.g(th6Var) : b33Var2.i(th6Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i5 |= b33Var2.f(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= b33Var2.g(b89Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= b33Var2.f(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i5 |= b33Var2.f(j3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i5 |= b33Var2.g(ll5Var) ? 131072 : 65536;
        }
        if (b33Var2.S(i5 & 1, (74899 & i5) != 74898)) {
            zq5 zq5VarN = m52.n(yf6.q, b33Var2);
            ax5 ax5Var = (ax5) zq5VarN.getValue();
            if (ax5Var != null) {
                String str4 = ax5Var.a;
                fc5 fc5VarC = th6Var.c();
                if (!tt3.o0(str4, fc5VarC != null ? fc5VarC.a : null)) {
                    ax5Var = null;
                }
                char cR = R(b33Var2);
                boolean zG = b33Var2.g(ax5Var);
                Object objH = b33Var2.H();
                if ((objH instanceof Character) && cR == ((Character) objH).charValue()) {
                    z = false;
                } else {
                    b33Var2.l0(Character.valueOf(cR));
                    z = true;
                }
                boolean z2 = zG | z;
                Object objP = b33Var2.P();
                zh0 zh0Var = kf1.a;
                if (!z2 && objP != zh0Var) {
                    c2 = '0';
                    obj = objP;
                } else if (ax5Var == null) {
                    str = null;
                    c2 = '0';
                    b33Var2.k0(str);
                    obj = str;
                } else {
                    String str5 = ax5Var.c;
                    boolean zE0 = rp8.e0(str5);
                    str = str5;
                    if (zE0) {
                        str = null;
                    }
                    if (str != null) {
                        if (ax5Var.j != mg1.X) {
                            Integer num2 = ax5Var.g;
                            if (num2 == null) {
                                c2 = '0';
                                strN2 = null;
                                num = ax5Var.i;
                                if (num == null) {
                                    strO = null;
                                    if (strO == null && strN2 != null) {
                                        strN = u06.o(str, " · ", strO, "/", strN2);
                                    } else if (strN2 == null) {
                                        strN = u06.n(str, " · ", strN2);
                                    } else if (strO != null) {
                                        strN = u06.n(str, " · ", strO);
                                    }
                                    str = strN;
                                } else {
                                    if (num.intValue() <= 0) {
                                        num = null;
                                    }
                                    if (num != null) {
                                        strO = fo0.o(num.intValue(), "-bit");
                                    }
                                    if (strO == null) {
                                        if (strN2 == null) {
                                        }
                                        str = strN;
                                    }
                                }
                            } else {
                                if (num2.intValue() <= 0) {
                                    num2 = null;
                                }
                                if (num2 != null) {
                                    int iIntValue = num2.intValue();
                                    int i6 = iIntValue / 1000;
                                    int i7 = iIntValue % 1000;
                                    if (i7 == 0) {
                                        strValueOf = String.valueOf(i6);
                                        c2 = '0';
                                    } else {
                                        c2 = '0';
                                        strValueOf = i6 + cR + rp8.G0(rp8.k0(String.valueOf(i7), 3, '0'), '0');
                                    }
                                    strN2 = wl1.n(strValueOf, " kHz");
                                }
                                num = ax5Var.i;
                                if (num == null) {
                                }
                            }
                        } else {
                            c2 = '0';
                            Integer num3 = ax5Var.e;
                            if (num3 != null) {
                                if (num3.intValue() <= 0) {
                                    num3 = null;
                                }
                                if (num3 != null) {
                                    strN = str + " · " + ((num3.intValue() + 500) / 1000) + " kbps";
                                    str = strN;
                                }
                            }
                        }
                    }
                    b33Var2.k0(str);
                    obj = str;
                }
                String str6 = (String) obj;
                boolean zG2 = b33Var2.g(ax5Var);
                Object objP2 = b33Var2.P();
                if (zG2 || objP2 == zh0Var) {
                    objP2 = (ax5Var == null || (str2 = ax5Var.c) == null || rp8.e0(str2)) ? null : str2;
                    b33Var2.k0(objP2);
                }
                String str7 = (String) objP2;
                Object objP3 = b33Var2.P();
                if (objP3 == zh0Var) {
                    objP3 = new String[2];
                    b33Var2.k0(objP3);
                }
                String[] strArr = (String[]) objP3;
                if (str6 != null) {
                    strArr[0] = str6;
                    strArr[1] = str7;
                }
                e86 e86Var = hb6.a;
                boolean z3 = hb6.a().e;
                float f = str6 != null ? 1.0f : 0.0f;
                if (z3) {
                    i2 = 0;
                    hq2VarH0 = rw.h0(str6 != null ? 220 : 120, 0, null, 6);
                } else {
                    hq2VarH0 = rw.e0();
                    i2 = 0;
                }
                ax5 ax5Var2 = ax5Var;
                int i8 = i2;
                vm vmVarB = wm.b(f, hq2VarH0, "quality", b33Var2, 3072, 20);
                Object objP4 = b33Var2.P();
                if (objP4 == zh0Var) {
                    objP4 = n62.N(Boolean.FALSE);
                    b33Var2.k0(objP4);
                }
                zq5 zq5Var = (zq5) objP4;
                String str8 = strArr[i8];
                if (str8 == null) {
                    zb7VarU = b33Var2.u();
                    if (zb7VarU == null) {
                        return;
                    }
                    final byte b2 = 0;
                    v13Var = new v13() { // from class: h17
                        @Override // defpackage.v13
                        public final Object l(Object obj2, Object obj3) {
                            byte b3 = b2;
                            dj9 dj9Var = dj9.a;
                            int i9 = i;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int iT0 = o42.t0(i9 | 1);
                                    y12.o(th6Var, j, b89Var, j2, j3, ll5Var, (lf1) obj2, iT0);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int iT02 = o42.t0(i9 | 1);
                                    y12.o(th6Var, j, b89Var, j2, j3, ll5Var, (lf1) obj2, iT02);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                } else {
                    th6Var2 = th6Var;
                    ll5Var2 = ll5Var;
                    String str9 = strArr[1];
                    if (str9 == null) {
                        str3 = str8;
                        i4 = 2;
                        i3 = 6;
                    } else {
                        str3 = str9;
                        i3 = 6;
                        i4 = 2;
                    }
                    l79 l79VarH = qp8.h(i4, i3, i8, b33Var2);
                    int i9 = ((i5 & 112) == 32 ? 1 : i8) | ((i5 & 896) == 256 ? 1 : i8);
                    Object objP5 = b33Var2.P();
                    if (i9 != 0 || objP5 == zh0Var) {
                        String strY0 = tt3.y0(j);
                        ArrayList arrayList = new ArrayList(strY0.length());
                        for (int i10 = i8; i10 < strY0.length(); i10++) {
                            char cCharAt = strY0.charAt(i10);
                            if (Character.isDigit(cCharAt)) {
                                cCharAt = c2;
                            }
                            arrayList.add(Character.valueOf(cCharAt));
                        }
                        objP5 = Integer.valueOf((int) (l79.a(l79VarH, "-".concat(i81.Q0(arrayList, "", null, null, null, 62)), b89Var, 0L, 1020).c >> 32));
                        b33Var2.k0(objP5);
                    }
                    int iIntValue2 = ((Number) objP5).intValue();
                    Object objP6 = b33Var2.P();
                    if (objP6 == zh0Var) {
                        objP6 = fo0.h(b33Var2);
                    }
                    aq5 aq5Var = (aq5) objP6;
                    zq5 zq5VarO = w22.o(aq5Var, b33Var2, 6);
                    String strI = un9.i(R.string.quality_open, b33Var2);
                    boolean zG3 = b33Var2.g(vmVarB) | b33Var2.g(zq5VarO);
                    int i11 = i5;
                    Object objP7 = b33Var2.P();
                    if (zG3 || objP7 == zh0Var) {
                        objP7 = new bp1(vmVarB, zq5VarO, (byte) 3);
                        b33Var2.k0(objP7);
                    }
                    ll5 ll5VarC = yd5.C(ll5Var2, (h13) objP7);
                    boolean zE = b33Var2.e(iIntValue2) | b33Var2.g(vmVarB);
                    Object objP8 = b33Var2.P();
                    if (zE || objP8 == zh0Var) {
                        objP8 = new k17(iIntValue2, vmVarB);
                        b33Var2.k0(objP8);
                    }
                    b85 b85Var = (b85) objP8;
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5VarC);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(p74.W0);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, b85Var);
                    nl8.B(b33Var2, t.N0, sb6VarM);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB);
                    p(aq5Var, str6, strI, j3, zq5Var, j2, b89Var, str8, b33Var2);
                    p(aq5Var, str6, strI, j3, zq5Var, j2, b89Var, str3, b33Var2);
                    b33 b33Var3 = b33Var2;
                    b33Var3.q(true);
                    if (((Boolean) zq5Var.getValue()).booleanValue()) {
                        b33Var3.b0(-407151303);
                        ax5 ax5Var3 = ax5Var2 == null ? (ax5) zq5VarN.getValue() : ax5Var2;
                        if (ax5Var3 == null) {
                            b33Var3.b0(-2091342166);
                            b33Var3.q(false);
                            zq5Var.setValue(Boolean.FALSE);
                        } else {
                            b33Var3.b0(-2091341545);
                            Object objP9 = b33Var3.P();
                            if (objP9 == zh0Var) {
                                objP9 = new o56(zq5Var, (byte) 26);
                                b33Var3.k0(objP9);
                            }
                            q(th6Var2, ax5Var3, (f13) objP9, b33Var3, (i11 & 14) | 392);
                            b33Var3.q(false);
                        }
                        b33Var3.q(false);
                        b33Var = b33Var3;
                    } else {
                        b33Var3.b0(-407017724);
                        b33Var3.q(false);
                        b33Var = b33Var3;
                    }
                }
            }
            zb7VarU.d = v13Var;
        }
        th6Var2 = th6Var;
        ll5Var2 = ll5Var;
        b33Var2.V();
        b33Var = b33Var2;
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b3 = 1;
            final th6 th6Var3 = th6Var2;
            final ll5 ll5Var3 = ll5Var2;
            v13Var = new v13() { // from class: h17
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    byte b32 = b3;
                    dj9 dj9Var = dj9.a;
                    int i92 = i;
                    switch (b32) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iT0 = o42.t0(i92 | 1);
                            y12.o(th6Var3, j, b89Var, j2, j3, ll5Var3, (lf1) obj2, iT0);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iT02 = o42.t0(i92 | 1);
                            y12.o(th6Var3, j, b89Var, j2, j3, ll5Var3, (lf1) obj2, iT02);
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o0(xt7 xt7Var, long j, h13 h13Var) {
        f06 f06Var = new f06(j);
        e06 e06Var = e06.l0;
        eh9.U(3, e06Var);
        vt7 vt7Var = new vt7(xt7Var, f06Var, e06Var, wj0.Z, s55.s, (vt8) h13Var, null);
        int i = xt7.k0;
        xt7Var.i(vt7Var, false);
    }

    public static final void p(aq5 aq5Var, String str, String str2, long j, zq5 zq5Var, long j2, b89 b89Var, String str3, lf1 lf1Var) {
        boolean z = str != null;
        zi7 zi7Var = new zi7(0);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        if (objP == kf1.a) {
            objP = new o56(zq5Var, (byte) 27);
            b33Var.k0(objP);
        }
        ll5 ll5VarJ0 = rr5.j0(eh9.X(il5.b, aq5Var, null, z, str2, zi7Var, (f13) objP), 10.0f, 0.0f, 10.0f, 12.0f, 2);
        d72 d72Var = new d72(n62.I(b33Var));
        d72 d72Var2 = new d72(0.75f);
        if (d72Var.compareTo(d72Var2) < 0) {
            d72Var = d72Var2;
        }
        ll5 ll5VarG0 = rr5.g0(bi1.j(ll5VarJ0, d72Var.X, j, hk7.a), 7.0f, 2.0f);
        b85 b85VarC = de0.c(t.j0, false);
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
        nl8.B(b33Var, t.O0, b85VarC);
        nl8.B(b33Var, t.N0, sb6VarM);
        nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
        nl8.y(b33Var);
        nl8.B(b33Var, t.M0, ll5VarB);
        z69.b(str3, null, j2, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89Var, b33Var, 0, 27648, 106490);
        b33Var.q(true);
    }

    public static final g76 p0(k36 k36Var, char c2, b33 b33Var) {
        String strValueOf;
        int i;
        int i2;
        int i3;
        int i4 = k36Var.a;
        String strH = null;
        String str = i4 != 2 ? i4 != 3 ? i4 != 4 ? i4 != 21 ? i4 != 22 ? null : "32-bit" : "24-bit" : "32-bit float" : "8-bit" : "16-bit";
        int i5 = k36Var.b;
        int i6 = i5 / 1000;
        int i7 = i5 % 1000;
        if (i7 == 0) {
            strValueOf = String.valueOf(i6);
        } else {
            strValueOf = i6 + c2 + rp8.G0(rp8.k0(String.valueOf(i7), 3, '0'), '0');
        }
        String strQ0 = i81.Q0(rt.J0(new String[]{str, wl1.n(strValueOf, " kHz")}), " · ", null, null, null, 62);
        int iOrdinal = k36Var.c.ordinal();
        if (iOrdinal == 0) {
            i = R.string.output_route_speaker;
        } else if (iOrdinal == 1) {
            i = R.string.output_route_wired;
        } else if (iOrdinal == 2) {
            i = R.string.output_route_usb;
        } else if (iOrdinal == 3) {
            i = R.string.output_route_bluetooth;
        } else {
            if (iOrdinal != 4) {
                k91.d();
                return null;
            }
            i = R.string.output_route_other;
        }
        String strI = un9.i(i, b33Var);
        String str2 = k36Var.d;
        if (str2 != null) {
            strI = um2.j(strI, " · ", str2);
        }
        cs2 cs2Var = k36Var.f;
        int i8 = cs2Var == null ? -1 : l17.b[cs2Var.ordinal()];
        if (i8 != -1) {
            if (i8 == 1) {
                i2 = -1486098396;
                i3 = R.string.output_fallback_speaker;
            } else {
                if (i8 != 2) {
                    throw yf9.c(b33Var, -1486100854, false);
                }
                i2 = -1486094813;
                i3 = R.string.output_fallback_device;
            }
            strH = um2.h(b33Var, i2, i3, b33Var, false);
        } else {
            b33Var.b0(1175767177);
            b33Var.q(false);
        }
        return new g76(strQ0, i81.Q0(rt.J0(new String[]{strI, strH}), " · ", null, null, null, 62));
    }

    public static final void q(th6 th6Var, ax5 ax5Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        f13 f13Var2;
        th6Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-537546643);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(th6Var) : b33Var.i(th6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(ax5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            f13Var2 = f13Var;
            i2 |= b33Var.i(f13Var2) ? 256 : 128;
        } else {
            f13Var2 = f13Var;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            zq5 zq5VarN = m52.n(yf6.q, b33Var);
            Object objP = b33Var.P();
            Object obj = objP;
            if (objP == kf1.a) {
                ax5[] ax5VarArr = {ax5Var};
                b33Var.k0(ax5VarArr);
                obj = ax5VarArr;
            }
            ax5[] ax5VarArr2 = (ax5[]) obj;
            ax5 ax5Var2 = (ax5) zq5VarN.getValue();
            if (ax5Var2 != null) {
                ax5VarArr2[0] = ax5Var2;
            }
            final ax5 ax5Var3 = ax5VarArr2[0];
            final k76 k76Var = (k76) b33Var.k(i89.a);
            final char cR = R(b33Var);
            w02.d(f13Var2, false, false, false, 0.0f, 0.0f, false, rw.Y(512006179, new x13() { // from class: i17
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:173:0x0581  */
                /* JADX WARN: Removed duplicated region for block: B:190:0x05af  */
                /* JADX WARN: Removed duplicated region for block: B:192:0x05bc  */
                /* JADX WARN: Type inference failed for: r11v17 */
                /* JADX WARN: Type inference failed for: r11v18, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r11v21 */
                /* JADX WARN: Type inference failed for: r13v5, types: [b33, lf1] */
                /* JADX WARN: Type inference failed for: r18v1, types: [java.lang.Object, java.lang.Throwable] */
                /* JADX WARN: Type inference failed for: r5v48 */
                /* JADX WARN: Type inference failed for: r5v49, types: [int] */
                /* JADX WARN: Type inference failed for: r5v64 */
                @Override // defpackage.x13
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object d(Object obj2, Object obj3, Object obj4) {
                    String strH;
                    boolean z;
                    boolean z2;
                    boolean z3;
                    int i3;
                    int i4;
                    mg1 mg1Var;
                    String strValueOf;
                    boolean z4;
                    int i5;
                    int i6;
                    String strH2;
                    String str;
                    int i7;
                    boolean z5;
                    String strI;
                    vs vsVar;
                    String strH3;
                    String str2;
                    int i8;
                    boolean z6;
                    ?? r5;
                    g17 g17Var;
                    int i9;
                    b33 b33Var2;
                    int i10;
                    yp3 yp3Var;
                    mg1 mg1Var2;
                    ?? r11;
                    float f;
                    n17 n17Var;
                    il5 il5Var;
                    m17 m17Var;
                    int i11;
                    String strH4;
                    int i12;
                    int i13;
                    lf1 lf1Var2 = (lf1) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((la1) obj2).getClass();
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                        il5 il5Var2 = il5.b;
                        ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var2, 1.0f), 0.0f, 4.0f, 0.0f, 20.0f, 5);
                        vs vsVar2 = rw.e;
                        lb0 lb0Var = t.v0;
                        ka1 ka1VarA = ia1.a(vsVar2, lb0Var, b33Var3, 0);
                        int iHashCode = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM = b33Var3.m();
                        ll5 ll5VarB = bi1.B(b33Var3, ll5VarJ0);
                        ff1.l.getClass();
                        b33Var3.e0();
                        boolean z7 = b33Var3.T;
                        do3 do3Var = p74.W0;
                        if (z7) {
                            b33Var3.l(do3Var);
                        } else {
                            b33Var3.n0();
                        }
                        ne1 ne1Var = t.O0;
                        nl8.B(b33Var3, ne1Var, ka1VarA);
                        ne1 ne1Var2 = t.N0;
                        nl8.B(b33Var3, ne1Var2, sb6VarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        ne1 ne1Var3 = t.P0;
                        nl8.B(b33Var3, ne1Var3, numValueOf);
                        nl8.y(b33Var3);
                        ne1 ne1Var4 = t.M0;
                        nl8.B(b33Var3, ne1Var4, ll5VarB);
                        String strI2 = un9.i(R.string.quality_title, b33Var3);
                        b89 b89Var = ((dh9) b33Var3.k(i89.b)).b;
                        k76 k76Var2 = k76Var;
                        z69.b(strI2, rr5.h0(il5Var2, 20.0f, 0.0f, 2), k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var3, 48, 0, 131064);
                        ?? r13 = b33Var3;
                        d6.j(r13, l68.h(il5Var2, 14.0f));
                        ArrayList arrayList = new ArrayList(8);
                        String strI3 = un9.i(R.string.menus_d_format, r13);
                        ax5 ax5Var4 = ax5Var3;
                        String str3 = ax5Var4.d;
                        m17 m17Var2 = ax5Var4.m;
                        boolean z8 = ax5Var4.o;
                        mg1 mg1Var3 = ax5Var4.j;
                        n17 n17Var2 = ax5Var4.b;
                        String str4 = ax5Var4.c;
                        if (str3 != null) {
                            str4 = str4 + " (" + str3 + ")";
                        }
                        arrayList.add(new yp3(strI3, str4, null));
                        Integer num = ax5Var4.e;
                        if (num == null) {
                            r13.b0(1057938970);
                            z2 = false;
                            r13.q(false);
                            z = z8;
                        } else {
                            r13.b0(1057938971);
                            int iIntValue2 = num.intValue();
                            rc0 rc0Var = ax5Var4.f;
                            int i14 = rc0Var == null ? -1 : l17.a[rc0Var.ordinal()];
                            if (i14 != -1) {
                                if (i14 == 1) {
                                    z3 = false;
                                    i3 = 386879552;
                                    i4 = R.string.quality_bitrate_average;
                                } else if (i14 == 2) {
                                    z3 = false;
                                    i3 = 386882335;
                                    i4 = R.string.quality_bitrate_header;
                                } else {
                                    if (i14 != 3) {
                                        throw yf9.c(r13, 386877849, false);
                                    }
                                    i3 = 386885153;
                                    i4 = R.string.quality_bitrate_declared;
                                    z3 = false;
                                }
                                strH = um2.h(r13, i3, i4, r13, z3);
                            } else {
                                r13.b0(-891390131);
                                r13.q(false);
                                strH = null;
                            }
                            z = z8;
                            arrayList.add(new yp3(un9.i(R.string.menus_d_bitrate, r13), fo0.o((iIntValue2 + 500) / 1000, " kbps"), strH));
                            z2 = false;
                            r13.q(false);
                        }
                        Integer num2 = ax5Var4.g;
                        char c2 = cR;
                        if (num2 == null) {
                            r13.b0(1058423190);
                            r13.q(z2);
                            mg1Var = mg1Var3;
                        } else {
                            r13.b0(-520046645);
                            int iIntValue3 = num2.intValue();
                            String strI4 = un9.i(R.string.menus_d_sample_rate, r13);
                            int i15 = iIntValue3 / 1000;
                            int i16 = iIntValue3 % 1000;
                            if (i16 == 0) {
                                strValueOf = String.valueOf(i15);
                                mg1Var = mg1Var3;
                            } else {
                                mg1Var = mg1Var3;
                                strValueOf = i15 + c2 + rp8.G0(rp8.k0(String.valueOf(i16), 3, '0'), '0');
                            }
                            arrayList.add(new yp3(strI4, wl1.n(strValueOf, " kHz"), null));
                            z2 = false;
                            r13.q(false);
                        }
                        Integer num3 = ax5Var4.i;
                        if (num3 == null) {
                            r13.b0(1058540432);
                        } else {
                            r13.b0(-520042863);
                            arrayList.add(new yp3(un9.i(R.string.menus_d_bit_depth, r13), un9.j(R.string.menus_d_bits, new Object[]{Integer.valueOf(num3.intValue())}, r13), null));
                            z2 = false;
                        }
                        r13.q(z2);
                        Integer num4 = ax5Var4.h;
                        if (num4 == null) {
                            r13.b0(1058670353);
                            r13.q(z2);
                        } else {
                            r13.b0(1058670354);
                            int iIntValue4 = num4.intValue();
                            if (iIntValue4 == 1) {
                                z4 = false;
                                i5 = 1432688942;
                                i6 = R.string.menus_d_mono;
                            } else if (iIntValue4 != 2) {
                                r13.b0(1432692888);
                                strH2 = un9.j(R.string.menus_d_channels_n, new Object[]{Integer.valueOf(iIntValue4)}, r13);
                                z4 = false;
                                r13.q(false);
                                arrayList.add(new yp3(un9.i(R.string.menus_d_channels, r13), strH2, null));
                                r13.q(z4);
                            } else {
                                z4 = false;
                                i5 = 1432690832;
                                i6 = R.string.menus_d_stereo;
                            }
                            strH2 = um2.h(r13, i5, i6, r13, z4);
                            arrayList.add(new yp3(un9.i(R.string.menus_d_channels, r13), strH2, null));
                            r13.q(z4);
                        }
                        String strI5 = un9.i(R.string.quality_compression, r13);
                        int iOrdinal = mg1Var.ordinal();
                        if (iOrdinal == 0) {
                            str = null;
                            i7 = R.string.quality_lossy;
                        } else if (iOrdinal == 1) {
                            str = null;
                            i7 = R.string.quality_lossless;
                        } else {
                            if (iOrdinal != 2) {
                                k91.d();
                                return null;
                            }
                            i7 = R.string.quality_uncompressed;
                            str = null;
                        }
                        arrayList.add(new yp3(strI5, un9.i(i7, r13), str));
                        String strI6 = un9.i(R.string.quality_source, r13);
                        int iOrdinal2 = n17Var2.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 == 1) {
                                z5 = false;
                                i12 = -520005962;
                                i13 = R.string.quality_source_download;
                            } else if (iOrdinal2 == 2) {
                                z5 = false;
                                i12 = -520003149;
                                i13 = R.string.quality_source_phone;
                            } else {
                                if (iOrdinal2 != 3) {
                                    throw yf9.c(r13, -520012284, false);
                                }
                                i12 = -520000363;
                                i13 = R.string.quality_source_auvalys;
                                z5 = false;
                            }
                            strI = um2.h(r13, i12, i13, r13, z5);
                        } else {
                            z5 = false;
                            r13.b0(-520010734);
                            strI = un9.i(ax5Var4.n ? R.string.quality_source_other_upload : R.string.quality_source_youtube, r13);
                            r13.q(false);
                        }
                        n17 n17Var3 = n17.X;
                        if (n17Var2 == n17Var3 && z) {
                            vsVar = vsVar2;
                            strH3 = um2.h(r13, -519996237, R.string.quality_source_cache, r13, z5);
                        } else {
                            vsVar = vsVar2;
                            r13.b0(1060035159);
                            r13.q(z5);
                            strH3 = null;
                        }
                        arrayList.add(new yp3(strI6, strI, strH3));
                        if (n17Var2 == n17Var3) {
                            r13.b0(-519991430);
                            if (m17Var2 == null) {
                                r13.b0(1060134855);
                                r13.q(z5);
                            } else {
                                r13.b0(1060134856);
                                String strI7 = un9.i(m17Var2.a ? R.string.playback_quality_mobile : R.string.playback_quality_wifi, r13);
                                int iOrdinal3 = m17Var2.b.ordinal();
                                if (iOrdinal3 == 0) {
                                    i11 = R.string.playback_quality_high;
                                } else if (iOrdinal3 == 1) {
                                    i11 = R.string.playback_quality_medium;
                                } else {
                                    if (iOrdinal3 != 2) {
                                        k91.d();
                                        return null;
                                    }
                                    i11 = R.string.playback_quality_low;
                                }
                                String strI8 = un9.i(i11, r13);
                                if (m17Var2.c) {
                                    z5 = false;
                                    strH4 = um2.h(r13, -310076532, R.string.quality_saver_on, r13, false);
                                } else {
                                    z5 = false;
                                    r13.b0(-1022392422);
                                    r13.q(false);
                                    strH4 = null;
                                }
                                arrayList.add(new yp3(strI7, strI8, strH4));
                                r13.q(z5);
                            }
                            r13.q(z5);
                        } else {
                            r13.b0(1060775068);
                            r13.q(z5);
                        }
                        fa3 fa3Var = ax5Var4.p;
                        if (fa3Var == null) {
                            r13.b0(1060859139);
                            r13.q(z5);
                            z6 = z5;
                            str2 = null;
                        } else {
                            r13.b0(-519968066);
                            String strI9 = un9.i(R.string.hifi_tier_row, r13);
                            int iOrdinal4 = fa3Var.ordinal();
                            if (iOrdinal4 == 0) {
                                str2 = null;
                                i8 = R.string.hifi_very_high;
                            } else if (iOrdinal4 == 1) {
                                str2 = null;
                                i8 = R.string.hifi_lossless;
                            } else {
                                if (iOrdinal4 != 2) {
                                    k91.d();
                                    return null;
                                }
                                i8 = R.string.hifi_hires;
                                str2 = null;
                            }
                            arrayList.add(new yp3(strI9, un9.i(i8, r13), str2));
                            z6 = false;
                            r13.q(false);
                        }
                        k36 k36Var = (k36) m52.n(yf6.p, r13).getValue();
                        if (k36Var == null) {
                            r13.b0(1061488532);
                            r13.q(z6);
                            r5 = z6;
                        } else {
                            r13.b0(1061488533);
                            g76 g76VarP0 = y12.p0(k36Var, c2, r13);
                            arrayList.add(new yp3(un9.i(R.string.output_row, r13), (String) g76VarP0.X, (String) g76VarP0.Y));
                            r5 = 0;
                            r13.q(false);
                        }
                        ?? r18 = str2;
                        float f2 = 16.0f;
                        ll5 ll5VarH = bi1.h(l68.f(rr5.h0(il5Var2, 16.0f, 0.0f, 2), 1.0f), k76Var2.t, hk7.b(12.0f));
                        ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, r13, r5);
                        int iHashCode2 = Long.hashCode(r13.U);
                        sb6 sb6VarM2 = r13.m();
                        ll5 ll5VarB2 = bi1.B(r13, ll5VarH);
                        r13.e0();
                        if (r13.T) {
                            r13.l(do3Var);
                        } else {
                            r13.n0();
                        }
                        nl8.B(r13, ne1Var, ka1VarA2);
                        nl8.B(r13, ne1Var2, sb6VarM2);
                        fo0.t(iHashCode2, r13, ne1Var3, r13);
                        nl8.B(r13, ne1Var4, ll5VarB2);
                        long j = k76Var2.n ? -9199635401877225472L : 5565389497983565824L;
                        float fI = n62.I(r13);
                        r13.b0(1091013384);
                        int size = arrayList.size();
                        int i17 = 0;
                        int i18 = 0;
                        while (i18 < size) {
                            Object obj5 = arrayList.get(i18);
                            int i19 = i18 + 1;
                            int i20 = i17 + 1;
                            if (i17 < 0) {
                                r55.l0();
                                throw r18;
                            }
                            yp3 yp3Var2 = (yp3) obj5;
                            if (i17 > 0) {
                                r13.b0(-772281881);
                                il5 il5Var3 = il5Var2;
                                m17Var = m17Var2;
                                mg1 mg1Var4 = mg1Var;
                                n17Var = n17Var2;
                                mg1Var2 = mg1Var4;
                                i10 = size;
                                yp3Var = yp3Var2;
                                ll5 ll5VarJ02 = rr5.j0(il5Var3, f2, 0.0f, 0.0f, 0.0f, 14);
                                f = f2;
                                il5Var = il5Var3;
                                r11 = 0;
                                de0.a(bi1.h(l68.h(l68.f(ll5VarJ02, 1.0f), fI), j, oz.z), r13, 0);
                            } else {
                                i10 = size;
                                yp3Var = yp3Var2;
                                mg1Var2 = mg1Var;
                                r11 = 0;
                                f = f2;
                                n17Var = n17Var2;
                                il5Var = il5Var2;
                                m17Var = m17Var2;
                                r13.b0(1829141386);
                            }
                            r13.q(r11);
                            y12.f(yp3Var, r13, r11);
                            size = i10;
                            m17Var2 = m17Var;
                            il5Var2 = il5Var;
                            f2 = f;
                            i18 = i19;
                            n17Var2 = n17Var;
                            mg1Var = mg1Var2;
                            i17 = i20;
                        }
                        il5 il5Var4 = il5Var2;
                        m17 m17Var3 = m17Var2;
                        mg1 mg1Var5 = mg1Var;
                        r13.q(false);
                        r13.q(true);
                        Boolean bool = ax5Var4.l;
                        int iOrdinal5 = n17Var2.ordinal();
                        if (iOrdinal5 == 0) {
                            if (z) {
                                g17Var = g17.Z;
                            } else if (tt3.o0(bool, Boolean.TRUE)) {
                                g17Var = g17.X;
                            } else if (tt3.o0(bool, Boolean.FALSE) && m17Var3 != null && m17Var3.b != xn8.X) {
                                g17Var = g17.Y;
                            }
                            if (g17Var == null) {
                            }
                            b33Var2.q(true);
                        } else if (iOrdinal5 != 1) {
                            g17Var = g17.h0;
                            mg1 mg1Var6 = mg1.X;
                            if (iOrdinal5 == 2) {
                                if (mg1Var5 == mg1Var6) {
                                }
                                if (g17Var == null) {
                                }
                                b33Var2.q(true);
                            } else {
                                if (iOrdinal5 != 3) {
                                    k91.d();
                                    return r18;
                                }
                                if (mg1Var5 == mg1Var6) {
                                    g17Var = r18;
                                }
                                if (g17Var == null) {
                                    r13.b0(-1722245785);
                                    r13.q(false);
                                    b33Var2 = r13;
                                } else {
                                    r13.b0(-1722245784);
                                    int iOrdinal6 = g17Var.ordinal();
                                    if (iOrdinal6 == 0) {
                                        i9 = R.string.quality_hint_best;
                                    } else if (iOrdinal6 == 1) {
                                        i9 = R.string.quality_hint_higher;
                                    } else if (iOrdinal6 == 2) {
                                        i9 = R.string.quality_hint_cache;
                                    } else {
                                        if (iOrdinal6 != 3) {
                                            k91.d();
                                            return r18;
                                        }
                                        i9 = R.string.quality_hint_lossless;
                                    }
                                    z69.b(un9.i(i9, r13), rr5.j0(il5Var4, 32.0f, 10.0f, 32.0f, 0.0f, 8), k76Var2.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) r13.k(i89.b)).e, r13, 0, 0, 131064);
                                    b33 b33Var4 = r13;
                                    b33Var4.q(false);
                                    b33Var2 = b33Var4;
                                }
                                b33Var2.q(true);
                            }
                        }
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, ((i2 >> 6) & 14) | 12582912, 126);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) th6Var, (Object) ax5Var, f13Var, i, (byte) 18);
        }
    }

    public static final Object q0(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void r(fc5 fc5Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        String strH;
        Object f45Var;
        zq5 zq5Var;
        fc5 fc5Var2 = fc5Var;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(76678772);
        int i2 = (b33Var2.i(fc5Var2) ? 4 : 2) | i;
        byte b2 = 1;
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) b33Var2.k(ch.b);
            bq bqVarD = y76.D(context);
            Object objP = b33Var2.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = k35.i.w(bqVarD);
                b33Var2.k0(objP);
            }
            k35 k35Var = (k35) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == obj) {
                objP2 = mj7.s0(b33Var2);
                b33Var2.k0(objP2);
            }
            im1 im1Var = (im1) objP2;
            wc5 wc5Var = fc5Var2.d;
            wc5Var.getClass();
            Object objP3 = b33Var2.P();
            if (objP3 == obj) {
                CharSequence charSequence = wc5Var.a;
                String string = charSequence != null ? charSequence.toString() : null;
                if (string == null) {
                    string = "";
                }
                objP3 = n62.N(string);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var2 = (zq5) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == obj) {
                CharSequence charSequence2 = wc5Var.b;
                String string2 = charSequence2 != null ? charSequence2.toString() : null;
                objP4 = n62.N(string2 != null ? string2 : "");
                b33Var2.k0(objP4);
            }
            zq5 zq5Var3 = (zq5) objP4;
            Object objP5 = b33Var2.P();
            if (objP5 == obj) {
                objP5 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP5);
            }
            zq5 zq5Var4 = (zq5) objP5;
            Object objP6 = b33Var2.P();
            if (objP6 == obj) {
                objP6 = n62.N(null);
                b33Var2.k0(objP6);
            }
            zq5 zq5Var5 = (zq5) objP6;
            zq5 zq5VarN = m52.n(k35Var.d, b33Var2);
            String strI = un9.i(R.string.lyrics_search_title, b33Var2);
            if (((Boolean) zq5VarN.getValue()).booleanValue()) {
                b33Var2.b0(-583968471);
                b33Var2.q(false);
                strH = null;
            } else {
                strH = um2.h(b33Var2, 673897346, R.string.lyrics_search_offline, b33Var2, false);
            }
            String strI2 = un9.i(R.string.lyrics_search, b33Var2);
            boolean z = (((Boolean) zq5Var4.getValue()).booleanValue() || rp8.e0((String) zq5Var2.getValue())) ? false : true;
            boolean zI = b33Var2.i(im1Var) | b33Var2.i(k35Var) | b33Var2.i(fc5Var2) | b33Var2.i(bqVarD);
            Object objP7 = b33Var2.P();
            if (zI || objP7 == obj) {
                f45Var = new f45(im1Var, zq5Var4, k35Var, fc5Var2, bqVarD, zq5Var2, zq5Var3, zq5Var5);
                zq5Var = zq5Var4;
                k35Var = k35Var;
                b33Var2.k0(f45Var);
            } else {
                zq5Var = zq5Var4;
                f45Var = objP7;
            }
            oo6 oo6Var = new oo6(strI2, true, false, z, (f13) f45Var, 12);
            String strI3 = un9.i(R.string.lyrics_search_online, b33Var2);
            boolean zI2 = b33Var2.i(context);
            Object objP8 = b33Var2.P();
            if (zI2 || objP8 == obj) {
                objP8 = new um3(context, zq5Var3, zq5Var2, b2);
                b33Var2.k0(objP8);
            }
            oo6 oo6Var2 = new oo6(strI3, false, false, false, (f13) objP8, 30);
            String strI4 = un9.i(R.string.lyrics_cancel, b33Var2);
            Object objP9 = b33Var2.P();
            if (objP9 == obj) {
                objP9 = new bv4((byte) 17);
                b33Var2.k0(objP9);
            }
            fc5Var2 = fc5Var;
            b33Var = b33Var2;
            n62.j(strI, strH, r55.Z(oo6Var, oo6Var2, new oo6(strI4, false, true, false, (f13) objP9, 54)), f13Var, null, false, false, rw.Y(-585709849, new ys4(im1Var, k35Var, fc5Var2, context, f13Var, zq5Var2, zq5Var3, zq5Var, zq5Var5), b33Var2), b33Var, 12585984, 112);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bo4(fc5Var2, f13Var, i, (byte) 15);
        }
    }

    public static qi5 r0(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i = byteBufferDuplicate.getShort() & 65535;
        if (i > 100) {
            ju1.q("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = byteBufferDuplicate.getInt() & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - byteBufferDuplicate.position())));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j2 = byteBufferDuplicate.getInt() & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = byteBufferDuplicate.getInt();
                long j3 = byteBufferDuplicate.getInt() & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    byteBufferDuplicate.position((int) (j3 + j));
                    qi5 qi5Var = new qi5();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    qi5Var.h0 = byteBufferDuplicate;
                    qi5Var.X = iPosition;
                    int i6 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    qi5Var.Y = i6;
                    qi5Var.Z = ((ByteBuffer) qi5Var.h0).getShort(i6);
                    return qi5Var;
                }
            }
        }
        ju1.q("Cannot read metadata.");
        return null;
    }

    public static final void s(k67 k67Var, f13 f13Var, lf1 lf1Var, int i) {
        float f;
        boolean z;
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1311641926);
        int i3 = (b33Var.i(k67Var) ? 4 : 2) | i | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            il5 il5Var = il5.b;
            ll5 ll5VarB = rr5.B(rr5.h0(l68.f(il5Var, 1.0f), 0.0f, 4.0f, 1), hk7.b(14.0f));
            rb2 rb2Var = i89.a;
            ll5 ll5VarF0 = rr5.f0(eh9.Z(bi1.h(ll5VarB, ((k76) b33Var.k(rb2Var)).c, oz.z), false, null, null, f13Var, 15), 12.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, il5Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            ht0 ht0Var = k67Var.a;
            String strP0 = rr5.p0(ht0Var.a, b33Var);
            rb2 rb2Var2 = i89.b;
            z69.b(strP0, null, ((k76) b33Var.k(rb2Var)).h, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var2)).f, b33Var, 0, 0, 131066);
            b33 b33Var2 = b33Var;
            if (ht0Var.b.b()) {
                fo0.s(6.0f, -120891618, b33Var2, b33Var2, il5Var);
                f = 6.0f;
                fi3.a(o15.n, null, l68.m(il5Var, 14.0f), ((k76) b33Var2.k(rb2Var)).f, b33Var2, 432, 0);
                b33Var2.q(false);
            } else {
                f = 6.0f;
                b33Var2.b0(-120734014);
                b33Var2.q(false);
            }
            String strQ0 = i81.Q0(rt.J0(new String[]{ht0Var.c, ht0Var.d, ht0Var.h}), " · ", null, null, null, 62);
            if (strQ0.length() > 0) {
                fo0.s(f, -120576534, b33Var2, b33Var2, il5Var);
                b89 b89Var = ((dh9) b33Var2.k(rb2Var2)).e;
                long j = ((k76) b33Var2.k(rb2Var)).f;
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                z = true;
                z69.b(strQ0, new e84(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), j, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var2, 0, 24960, 110584);
                b33Var2 = b33Var2;
                b33Var2.q(false);
                i2 = 0;
            } else {
                z = true;
                b33Var2.b0(-120361177);
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                d6.j(b33Var2, new e84(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true));
                i2 = 0;
                b33Var2.q(false);
            }
            hl3 hl3Var = ((Boolean) zq5Var.getValue()).booleanValue() ? o15.m : o15.l;
            long j2 = ((k76) b33Var2.k(rb2Var)).f;
            ll5 ll5VarB4 = rr5.B(l68.m(il5Var, 20.0f), hk7.a(50));
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = new yv4(zq5Var, (byte) 28);
                b33Var2.k0(objP2);
            }
            fi3.a(hl3Var, null, eh9.Z(ll5VarB4, false, null, null, (f13) objP2, 15), j2, b33Var2, 48, 0);
            b33Var2.q(z);
            List list = ht0Var.b.a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                k05 k05Var = (k05) obj;
                if (!k05Var.f && !rp8.e0(k05Var.a)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
            int size = arrayList.size();
            int i4 = i2;
            while (i4 < size) {
                Object obj2 = arrayList.get(i4);
                i4++;
                arrayList2.add(((k05) obj2).a);
            }
            b33 b33Var3 = b33Var2;
            z69.b(i81.Q0(i81.m1(arrayList2, ((Boolean) zq5Var.getValue()).booleanValue() ? 40 : 2), "\n", null, null, null, 62), null, ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 2, false, ((Boolean) zq5Var.getValue()).booleanValue() ? 40 : 2, 0, ((dh9) b33Var2.k(i89.b)).d, b33Var3, 0, 384, 110586);
            b33Var = b33Var3;
            b33Var.q(z);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bo4(k67Var, f13Var, i, (byte) 14);
        }
    }

    public static int s0(bv0 bv0Var, int i, int i2, int i3) {
        w02.A(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        o32.t(o32.t(i4, i5), 1 << i3);
        if (bv0Var.b() < i) {
            return -1;
        }
        int iG = bv0Var.g(i);
        if (iG == i4) {
            if (bv0Var.b() < i2) {
                return -1;
            }
            int iG2 = bv0Var.g(i2);
            iG += iG2;
            if (iG2 == i5) {
                if (bv0Var.b() < i3) {
                    return -1;
                }
                return bv0Var.g(i3) + iG;
            }
        }
        return iG;
    }

    public static final void t(List list, int i, h13 h13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1125082599);
        int i3 = i2 | (b33Var.g(list) ? 4 : 2) | (b33Var.e(i) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            cv3.b(i81.s1(r55.Q(list)), Integer.valueOf(i), h13Var, null, false, new ew(list, (byte) 6), b33Var, i3 & 1008, 24);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r((byte) 25, i, i2, (Object) list, (Object) h13Var);
        }
    }

    public static void t0(bv0 bv0Var) {
        bv0Var.o(3);
        bv0Var.o(8);
        boolean zF = bv0Var.f();
        boolean zF2 = bv0Var.f();
        if (zF) {
            bv0Var.o(5);
        }
        if (zF2) {
            bv0Var.o(6);
        }
    }

    public static final void u(f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        zq5 zq5Var;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-767748737);
        byte b2 = 2;
        byte b3 = 0;
        if (b33Var2.S(i & 1, (i & 3) != 2)) {
            aj0 aj0Var = y76.D((Context) b33Var2.k(ch.b)).e;
            pj8 pj8VarV1 = aj0Var.v1(dg6.k, b33Var2, 0);
            Object objP = b33Var2.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = n62.N(u68.Companion.a((String) pj8VarV1.getValue()));
                b33Var2.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == obj) {
                objP2 = n62.N(null);
                b33Var2.k0(objP2);
            }
            zq5 zq5Var3 = (zq5) objP2;
            Locale locale = ((Configuration) b33Var2.k(ch.a)).getLocales().get(0);
            if (locale == null) {
                locale = Locale.getDefault();
            }
            Locale locale2 = locale;
            k76 k76Var = (k76) b33Var2.k(i89.a);
            String strI = un9.i(R.string.playback_sleep_title, b33Var2);
            String strI2 = un9.i(R.string.playback_sleep_schedule_cancel, b33Var2);
            Object objP3 = b33Var2.P();
            if (objP3 == obj) {
                objP3 = new su7((byte) 22);
                b33Var2.k0(objP3);
            }
            oo6 oo6Var = new oo6(strI2, false, true, false, (f13) objP3, 54);
            String strI3 = un9.i(R.string.playback_ok, b33Var2);
            boolean zI = b33Var2.i(aj0Var);
            Object objP4 = b33Var2.P();
            if (zI || objP4 == obj) {
                objP4 = new w68(aj0Var, zq5Var2, b3);
                b33Var2.k0(objP4);
            }
            n62.j(strI, null, r55.Z(oo6Var, new oo6(strI3, true, false, false, (f13) objP4, 60)), f13Var, null, false, false, rw.Y(-1430137358, new la4(zq5Var2, (Object) k76Var, (Object) locale2, zq5Var3, (byte) 27), b33Var2), b33Var2, 12586032, 112);
            b33 b33Var3 = b33Var2;
            g76 g76Var = (g76) zq5Var3.getValue();
            if (g76Var == null) {
                b33Var3.b0(-1296692269);
                b33Var3.q(false);
                b33Var = b33Var3;
            } else {
                b33Var3.b0(-1296692268);
                z0a z0aVar = (z0a) g76Var.X;
                boolean zBooleanValue = ((Boolean) g76Var.Y).booleanValue();
                h78 h78VarV = v(zq5Var2, z0aVar);
                String strI4 = un9.i(zBooleanValue ? R.string.playback_sleep_schedule_start : R.string.playback_sleep_schedule_end, b33Var3);
                int i2 = zBooleanValue ? h78VarV.a : h78VarV.b;
                Object objP5 = b33Var3.P();
                if (objP5 == obj) {
                    zq5Var = zq5Var3;
                    objP5 = new y68(zq5Var, b2);
                    b33Var3.k0(objP5);
                } else {
                    zq5Var = zq5Var3;
                }
                f13 f13Var2 = (f13) objP5;
                boolean zI2 = b33Var3.i(z0aVar) | b33Var3.h(zBooleanValue) | b33Var3.g(h78VarV);
                Object objP6 = b33Var3.P();
                if (zI2 || objP6 == obj) {
                    objP6 = new zl2(z0aVar, zBooleanValue, h78VarV, zq5Var2, zq5Var);
                    b33Var3.k0(objP6);
                }
                ym8.d(strI4, i2, f13Var2, (h13) objP6, b33Var3, 384);
                b33Var3.q(false);
                b33Var = b33Var3;
            }
        } else {
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var, i, (byte) 11);
        }
    }

    public static void u0(bv0 bv0Var) {
        int iG;
        int iG2 = bv0Var.g(2);
        if (iG2 == 0) {
            bv0Var.o(6);
            return;
        }
        int iS0 = s0(bv0Var, 5, 8, 16) + 1;
        if (iG2 == 1) {
            bv0Var.o(iS0 * 7);
            return;
        }
        if (iG2 == 2) {
            boolean zF = bv0Var.f();
            int i = zF ? 1 : 5;
            int i2 = zF ? 7 : 5;
            int i3 = zF ? 8 : 6;
            int i4 = 0;
            while (i4 < iS0) {
                if (bv0Var.f()) {
                    bv0Var.o(7);
                    iG = 0;
                } else {
                    if (bv0Var.g(2) == 3 && bv0Var.g(i2) * i != 0) {
                        bv0Var.n();
                    }
                    iG = bv0Var.g(i3) * i;
                    if (iG != 0 && iG != 180) {
                        bv0Var.n();
                    }
                    bv0Var.n();
                }
                if (iG != 0 && iG != 180 && bv0Var.f()) {
                    i4++;
                }
                i4++;
            }
        }
    }

    public static final h78 v(zq5 zq5Var, z0a z0aVar) {
        if (tt3.o0(z0aVar, w0a.a)) {
            return ((u68) zq5Var.getValue()).b;
        }
        if (tt3.o0(z0aVar, x0a.a)) {
            return ((u68) zq5Var.getValue()).c;
        }
        if (tt3.o0(z0aVar, y0a.a)) {
            return ((u68) zq5Var.getValue()).d;
        }
        if (z0aVar instanceof v0a) {
            h78 h78Var = (h78) ((u68) zq5Var.getValue()).f.get(Integer.valueOf(((v0a) z0aVar).a));
            return h78Var == null ? new h78() : h78Var;
        }
        k91.d();
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean v0(aw1 aw1Var, boolean z) throws EOFException, InterruptedIOException {
        int i;
        i86 i86Var = new i86(16);
        boolean z2 = true;
        while (true) {
            i86Var.K(8);
            if (!aw1Var.l(i86Var.a, 0, 8, true)) {
                break;
            }
            long jC = i86Var.C();
            int iM = i86Var.m();
            if (jC != 1) {
                i = 8;
            } else {
                if (!aw1Var.l(i86Var.a, 8, 8, true)) {
                    break;
                }
                jC = i86Var.G();
                i = 16;
            }
            long j = i;
            if (jC < j) {
                break;
            }
            int i2 = (int) (jC - j);
            if (z2) {
                if (iM != 1718909296 || i2 < 8) {
                    break;
                }
                i86Var.K(4);
                aw1Var.l(i86Var.a, 0, 4, false);
                if (i86Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                aw1Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (iM == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    aw1Var.a(i2, false);
                }
            }
        }
        return true;
    }

    public static final void w(final fc5 fc5Var, final rc8 rc8Var, final f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        Object i45Var;
        yc8 yc8Var;
        t98 t98Var;
        Context context;
        final im1 im1Var;
        final k35 k35Var;
        String str = fc5Var.a;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1477518042);
        byte b2 = 2;
        int i2 = i | (b33Var2.i(fc5Var) ? 4 : 2) | (b33Var2.i(rc8Var) ? 32 : 16);
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            Context context2 = (Context) b33Var2.k(ch.b);
            bq bqVarD = y76.D(context2);
            Object objP = b33Var2.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = k35.i.w(bqVarD);
                b33Var2.k0(objP);
            }
            k35 k35Var2 = (k35) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == obj) {
                objP2 = mj7.s0(b33Var2);
                b33Var2.k0(objP2);
            }
            im1 im1Var2 = (im1) objP2;
            boolean zI = b33Var2.i(k35Var2) | b33Var2.i(fc5Var);
            Object objP3 = b33Var2.P();
            ek1 ek1Var = null;
            if (zI || objP3 == obj) {
                objP3 = new yb((Object) k35Var2, (Object) fc5Var, ek1Var, (byte) 25);
                b33Var2.k0(objP3);
            }
            final zq5 zq5VarP = i52.P(null, str, (v13) objP3, b33Var2, 6);
            Object objP4 = b33Var2.P();
            if (objP4 == obj) {
                du6 du6Var = p25.a;
                objP4 = p25.a(bqVarD.e);
                b33Var2.k0(objP4);
            }
            final fq2 fq2Var = (fq2) objP4;
            Object objP5 = b33Var2.P();
            if (objP5 == obj) {
                objP5 = new t98();
                b33Var2.k0(objP5);
            }
            t98 t98Var2 = (t98) objP5;
            boolean zG = b33Var2.g(str);
            Object objP6 = b33Var2.P();
            if (zG || objP6 == obj) {
                str.getClass();
                k35Var2.getClass();
                a15 a15VarB = k35Var2.b();
                a15VarB.getClass();
                objP6 = new id(t32.r(a15VarB.a, new String[]{"lyrics_pick"}, new y05(str, b2)), (byte) 8);
                b33Var2.k0(objP6);
            }
            final zq5 zq5VarM = m52.m((js2) objP6, null, b33Var2, 48, 6);
            boolean zG2 = b33Var2.g(str);
            Object objP7 = b33Var2.P();
            if (zG2 || objP7 == obj) {
                str.getClass();
                k35Var2.getClass();
                a15 a15VarB2 = k35Var2.b();
                a15VarB2.getClass();
                objP7 = t32.r(a15VarB2.a, new String[]{"lyrics_previous"}, new y05(str, (byte) 1));
                b33Var2.k0(objP7);
            }
            final zq5 zq5VarM2 = m52.m((js2) objP7, null, b33Var2, 48, 6);
            Object objP8 = b33Var2.P();
            if (objP8 == obj) {
                objP8 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP8);
            }
            final zq5 zq5Var = (zq5) objP8;
            yc8 yc8Var2 = (yc8) zq5VarP.getValue();
            boolean zG3 = b33Var2.g(zq5VarP) | b33Var2.i(k35Var2) | b33Var2.i(fq2Var) | b33Var2.i(im1Var2) | b33Var2.i(context2) | b33Var2.i(fc5Var);
            Object objP9 = b33Var2.P();
            if (zG3 || objP9 == obj) {
                yc8Var = yc8Var2;
                t98Var = t98Var2;
                context = context2;
                i45Var = new i45(k35Var2, fq2Var, t98Var, zq5VarP, im1Var2, context, fc5Var, f13Var, null, (byte) 0);
                zq5VarP = zq5VarP;
                im1Var = im1Var2;
                k35Var = k35Var2;
                b33Var2.k0(i45Var);
            } else {
                k35Var = k35Var2;
                im1Var = im1Var2;
                t98Var = t98Var2;
                yc8Var = yc8Var2;
                i45Var = objP9;
                context = context2;
            }
            mj7.W(b33Var2, (v13) i45Var, yc8Var);
            final Context context3 = context;
            final t98 t98Var3 = t98Var;
            b33Var = b33Var2;
            w02.d(f13Var, false, false, false, 0.0f, 0.0f, false, rw.Y(2103458396, new x13() { // from class: b45
                @Override // defpackage.x13
                public final Object d(Object obj2, Object obj3, Object obj4) {
                    lf1 lf1Var2 = (lf1) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((la1) obj2).getClass();
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                        fc5 fc5Var2 = fc5Var;
                        wc5 wc5Var = fc5Var2.d;
                        wc5Var.getClass();
                        il5 il5Var = il5.b;
                        ll5 ll5VarH0 = rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2);
                        ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, 0);
                        int iHashCode = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM = b33Var3.m();
                        ll5 ll5VarB = bi1.B(b33Var3, ll5VarH0);
                        ff1.l.getClass();
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(p74.W0);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, t.O0, ka1VarA);
                        nl8.B(b33Var3, t.N0, sb6VarM);
                        nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var3);
                        nl8.B(b33Var3, t.M0, ll5VarB);
                        String strI = un9.i(R.string.lyrics_source, b33Var3);
                        rb2 rb2Var = i89.b;
                        b89 b89Var = ((dh9) b33Var3.k(rb2Var)).b;
                        rb2 rb2Var2 = i89.a;
                        z69.b(strI, null, ((k76) b33Var3.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var3, 0, 0, 131066);
                        CharSequence charSequence = wc5Var.a;
                        String string = charSequence != null ? charSequence.toString() : null;
                        if (string == null) {
                            string = "";
                        }
                        CharSequence charSequence2 = wc5Var.b;
                        String string2 = charSequence2 != null ? charSequence2.toString() : null;
                        z69.b(un9.j(R.string.lyrics_song_line, new Object[]{string, string2 != null ? string2 : ""}, b33Var3), null, ((k76) b33Var3.k(rb2Var2)).f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var3.k(rb2Var)).e, b33Var3, 0, 24960, 110586);
                        u06.x(il5Var, 8.0f, b33Var3, true);
                        ll5 ll5VarF = l68.f(il5Var, 1.0f);
                        z46 z46VarJ = rr5.j(0.0f, 0.0f, 0.0f, 16.0f, 7);
                        rc8 rc8Var2 = rc8Var;
                        boolean zI2 = b33Var3.i(rc8Var2);
                        pj8 pj8Var = zq5VarM;
                        boolean zG4 = zI2 | b33Var3.g(pj8Var);
                        im1 im1Var3 = im1Var;
                        boolean zI3 = zG4 | b33Var3.i(im1Var3);
                        k35 k35Var3 = k35Var;
                        boolean zI4 = zI3 | b33Var3.i(k35Var3) | b33Var3.i(fc5Var2);
                        f13 f13Var2 = f13Var;
                        boolean zG5 = zI4 | b33Var3.g(f13Var2);
                        Context context4 = context3;
                        boolean zI5 = zG5 | b33Var3.i(context4);
                        pj8 pj8Var2 = zq5VarM2;
                        boolean zG6 = zI5 | b33Var3.g(pj8Var2);
                        fq2 fq2Var2 = fq2Var;
                        boolean zI6 = zG6 | b33Var3.i(fq2Var2);
                        zq5 zq5Var2 = zq5VarP;
                        boolean zG7 = zI6 | b33Var3.g(zq5Var2);
                        Object objP10 = b33Var3.P();
                        if (zG7 || objP10 == kf1.a) {
                            ge3 ge3Var = new ge3(fq2Var2, rc8Var2, im1Var3, k35Var3, fc5Var2, f13Var2, context4, pj8Var, zq5Var, pj8Var2, t98Var3, zq5Var2);
                            b33Var3.k0(ge3Var);
                            objP10 = ge3Var;
                        }
                        e32.b(ll5VarF, null, z46VarJ, false, null, null, null, false, null, (h13) objP10, b33Var3, 390, 506);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            }, b33Var2), b33Var, 12582966, 124);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((Object) fc5Var, (Object) rc8Var, f13Var, i, (byte) 2);
        }
    }

    public static final fu7 w0(final kv7 kv7Var, final zt7 zt7Var, fu7 fu7Var) {
        final int i = kv7Var.a() ? zt7Var.c : zt7Var.d;
        int iL = kv7Var.a() ? kv7Var.l() : kv7Var.h();
        int i2 = zt7Var.b;
        c79 c79Var = zt7Var.f;
        int i3 = zt7Var.e;
        if (iL != i2) {
            return zt7Var.a(i);
        }
        t62 t62Var = new t62((Object) zt7Var, i, (byte) 5);
        fc4 fc4Var = fc4.Y;
        final g84 g84VarI = q42.I(fc4Var, t62Var);
        final int i4 = kv7Var.a() ? zt7Var.d : zt7Var.c;
        g84 g84VarI2 = q42.I(fc4Var, new f13() { // from class: pu7
            @Override // defpackage.f13
            public final Object a() {
                int iIntValue = ((Number) g84VarI.getValue()).intValue();
                kv7 kv7Var2 = kv7Var;
                boolean zA = kv7Var2.a();
                boolean z = kv7Var2.j() == vp1.X;
                zt7 zt7Var2 = zt7Var;
                c79 c79Var2 = zt7Var2.f;
                int i5 = i;
                long jL = c79Var2.l(i5);
                c79 c79Var3 = zt7Var2.f;
                oo5 oo5Var = c79Var3.b;
                int i6 = q79.c;
                int i7 = (int) (jL >> 32);
                int i8 = oo5Var.f;
                if (oo5Var.d(i7) != iIntValue) {
                    i7 = iIntValue >= i8 ? c79Var3.i(i8 - 1) : c79Var3.i(iIntValue);
                }
                int iC = (int) (jL & 4294967295L);
                if (oo5Var.d(iC) != iIntValue) {
                    iC = iIntValue >= i8 ? oo5Var.c(i8 - 1, false) : oo5Var.c(iIntValue, false);
                }
                int i9 = i4;
                if (i7 == i9) {
                    return zt7Var2.a(iC);
                }
                if (iC == i9) {
                    return zt7Var2.a(i7);
                }
                if (!(zA ^ z) ? i5 >= i7 : i5 > iC) {
                    i7 = iC;
                }
                return zt7Var2.a(i7);
            }
        });
        if (zt7Var.a != fu7Var.c) {
            return (fu7) g84VarI2.getValue();
        }
        if (i == i3) {
            return fu7Var;
        }
        if (((Number) g84VarI.getValue()).intValue() != c79Var.b.d(i3)) {
            return (fu7) g84VarI2.getValue();
        }
        int i5 = fu7Var.b;
        long jL = c79Var.l(i5);
        boolean zA = kv7Var.a();
        if (i3 != -1) {
            if (i != i3) {
                if (!(zA ^ (zt7Var.b() == vp1.X))) {
                }
            }
            return zt7Var.a(i);
        }
        int i6 = q79.c;
        return (i5 == ((int) (jL >> 32)) || i5 == ((int) (jL & 4294967295L))) ? (fu7) g84VarI2.getValue() : zt7Var.a(i);
    }

    public static final void x(String str, long j, ll5 ll5Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1236214122);
        int i2 = i | (b33Var2.g(str) ? 4 : 2) | (b33Var2.f(j) ? 32 : 16) | (b33Var2.g(ll5Var) ? 256 : 128) | (b33Var2.i(f13Var) ? 2048 : 1024);
        if (b33Var2.S(i2 & 1, (i2 & 1171) != 1170)) {
            ll5 ll5VarZ = eh9.Z(bi1.h(rr5.B(l68.j(ll5Var, 44.0f, 0.0f, 2), hk7.b(14.0f)), p81.c(j, 0.08f), oz.z), false, null, null, f13Var, 15);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarZ);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, b85VarC);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            z69.b(str, null, j, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var2.k(i89.b)).k, b33Var2, (i2 & 14) | ((i2 << 3) & 896), 24576, 114682);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new e25(str, j, ll5Var, f13Var, i, (byte) 1);
        }
    }

    public static final int x0(qb4 qb4Var) {
        List list = qb4Var.l;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((rb4) list.get(i2)).q;
        }
        return (i / list.size()) + qb4Var.s;
    }

    public static final void y(String str, String str2, ll5 ll5Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        String str3;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-430083067);
        if ((i & 6) == 0) {
            i2 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str3 = str2;
            i2 |= b33Var2.g(str3) ? 32 : 16;
        } else {
            str3 = str2;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.g(ll5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var2.i(f13Var) ? 2048 : 1024;
        }
        if (b33Var2.S(i2 & 1, (i2 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            ll5 ll5VarG0 = rr5.g0(eh9.Z(bi1.h(rr5.B(ll5Var, hk7.b(8.0f)), k76Var.h, oz.z), false, null, null, f13Var, 15), 12.0f, 8.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarG0);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, ka1VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            rb2 rb2Var = i89.b;
            z69.b(str, null, p81.c(k76Var.j, 0.8f), 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).j, b33Var2, i2 & 14, 0, 131066);
            z69.b(str3, null, k76Var.j, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).k, b33Var2, (i2 >> 3) & 14, 0, 131066);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ae1((byte) 8, i, str, str2, ll5Var, f13Var);
        }
    }

    public static final void y0(CaptureRequest.Builder builder, Object obj, Object obj2) {
        if (obj == null || !(obj instanceof CaptureRequest.Key)) {
            return;
        }
        try {
            builder.set((CaptureRequest.Key) obj, obj2);
        } catch (IllegalArgumentException e) {
            Log.w("CXCP", "Failed to set [" + ((CaptureRequest.Key) obj).getName() + ": " + obj2 + "] on CaptureRequest.Builder", e);
        }
    }

    public static final void z(h78 h78Var, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i) {
        f13 f13Var3;
        f13 f13Var4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-737690652);
        int i2 = (b33Var.g(h78Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            f13Var3 = f13Var;
            i2 |= b33Var.i(f13Var3) ? 32 : 16;
        } else {
            f13Var3 = f13Var;
        }
        if ((i & 384) == 0) {
            f13Var4 = f13Var2;
            i2 |= b33Var.i(f13Var4) ? 256 : 128;
        } else {
            f13Var4 = f13Var2;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            ll5 ll5VarF = l68.f(il5.b, 1.0f);
            el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.s0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF);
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
            String strI = un9.i(R.string.playback_sleep_schedule_start, b33Var);
            String strD0 = d0(h78Var.a);
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            y(strI, strD0, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), f13Var3, b33Var, (i2 << 6) & 7168);
            String strI2 = un9.i(R.string.playback_sleep_schedule_end, b33Var);
            String strD02 = d0(h78Var.b);
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            y(strI2, strD02, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), f13Var4, b33Var, (i2 << 3) & 7168);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new yb3(h78Var, f13Var, f13Var2, i, (byte) 2);
        }
    }

    public static final void z0(CaptureRequest.Builder builder, Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            y0(builder, entry.getKey(), entry.getValue());
        }
    }

    public abstract void H(rm7 rm7Var, Object obj);

    public abstract String P();

    public void e0(pm7 pm7Var, Iterable iterable) {
        pm7Var.getClass();
        if (iterable == null) {
            return;
        }
        rm7 rm7VarZ0 = pm7Var.z0(P());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    H(rm7VarZ0, obj);
                    rm7VarZ0.u0();
                    rm7VarZ0.reset();
                }
            }
            r55.D(rm7VarZ0, null);
        } finally {
        }
    }

    public void f0(pm7 pm7Var, Object obj) {
        pm7Var.getClass();
        if (obj == null) {
            return;
        }
        rm7 rm7VarZ0 = pm7Var.z0(P());
        try {
            H(rm7VarZ0, obj);
            rm7VarZ0.u0();
            r55.D(rm7VarZ0, null);
        } finally {
        }
    }

    public long g0(pm7 pm7Var, Object obj) {
        pm7Var.getClass();
        if (obj == null) {
            return -1L;
        }
        rm7 rm7VarZ0 = pm7Var.z0(P());
        try {
            H(rm7VarZ0, obj);
            rm7VarZ0.u0();
            r55.D(rm7VarZ0, null);
            return kz7.b0(pm7Var);
        } finally {
        }
    }

    public List h0(pm7 pm7Var, Collection collection) {
        if (collection == null) {
            return ge2.X;
        }
        jk4 jk4VarI = r55.I();
        rm7 rm7VarZ0 = pm7Var.z0(P());
        try {
            for (Object obj : collection) {
                if (obj != null) {
                    H(rm7VarZ0, obj);
                    rm7VarZ0.u0();
                    rm7VarZ0.reset();
                    jk4VarI.add(Long.valueOf(kz7.b0(pm7Var)));
                } else {
                    jk4VarI.add(-1L);
                }
            }
            r55.D(rm7VarZ0, null);
            return r55.A(jk4VarI);
        } finally {
        }
    }
}
