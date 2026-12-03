package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import android.webkit.CookieManager;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.Collator;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class dt1 {
    public static final byte[] a = {0, 1, 1, 1, 2, 3, 3, 3, 2, 3, 3, 3, 2, 3, 3, 3};
    public static final short[] b = {0, 3, 12, 15, 48, 51, 60, 63, 192, 195, 204, 207, 240, 243, 252, 255};
    public static final ce1 c = new ce1(-1131826196, false, new wa1(7));
    public static final ce1 d = new ce1(2070933066, false, new ie1(8));
    public static final ce1 e;
    public static final ce1 f;
    public static final ce1 g;
    public static final ce1 h;
    public static final char[] i;
    public static final ln0 j;
    public static final ln0 k;
    public static final ln0 l;
    public static final ln0 m;
    public static final ln0 n;
    public static final ae2 o;
    public static final ae2 p;
    public static final ya4 q;
    public static final ya4 r;
    public static final ya4 s;
    public static final ya4 t;
    public static final ya4 u;
    public static final w57 v;
    public static final w57 w;
    public static hl3 x;
    public static hl3 y;
    public static hl3 z;

    static {
        boolean z2 = false;
        new ce1(-200170409, false, new ie1((byte) 9));
        byte b2 = 13;
        e = new ce1(-1611465145, false, new ke1(b2));
        byte b3 = 18;
        f = new ce1(802423648, false, new me1(b3));
        byte b4 = 19;
        g = new ce1(-1472980227, false, new me1(b4));
        byte b5 = 20;
        h = new ce1(-162601434, false, new me1(b5));
        i = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', ' ', '$', '%', '*', '+', '-', '.', '/', ':'};
        byte b6 = 6;
        j = new ln0(b6, "COMPLETING_ALREADY", z2);
        k = new ln0(b6, "COMPLETING_WAITING_CHILDREN", z2);
        l = new ln0(b6, "COMPLETING_RETRY", z2);
        m = new ln0(b6, "TOO_LATE_TO_CANCEL", z2);
        n = new ln0(b6, "SEALED", z2);
        o = new ae2(false);
        p = new ae2(true);
        q = new ya4(new uo7(b3), new vo7((byte) 12));
        r = new ya4(new uo7(b4), new vo7(b2));
        s = new ya4(new uo7(b5), new vo7((byte) 14));
        t = new ya4(new uo7((byte) 21), new vo7((byte) 15));
        byte b7 = 22;
        u = new ya4(new uo7(b7), new vo7((byte) 16));
        v = new w57(b7);
        w = new w57((byte) 23);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A(bq bqVar, Context context, zq5 zq5Var, zq5 zq5Var2, fk1 fk1Var) {
        ct4 ct4Var;
        va8 e2;
        zq5 zq5Var3;
        if (fk1Var instanceof ct4) {
            ct4Var = (ct4) fk1Var;
            int i2 = ct4Var.m0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ct4Var.m0 = i2 - Integer.MIN_VALUE;
            } else {
                ct4Var = new ct4(fk1Var);
            }
        }
        Object objV = ct4Var.l0;
        int i3 = ct4Var.m0;
        if (i3 == 0) {
            x32.R(objV);
            try {
                u02 u02Var = u02.B0;
                ct4Var.h0 = context;
                ct4Var.i0 = zq5Var;
                ct4Var.j0 = zq5Var2;
                ct4Var.k0 = zq5Var;
                ct4Var.m0 = 1;
                objV = u02Var.v(bqVar, ct4Var);
                jm1 jm1Var = jm1.X;
                if (objV == jm1Var) {
                    return jm1Var;
                }
                zq5Var3 = zq5Var;
            } catch (va8 e3) {
                e2 = e3;
                zq5Var3 = zq5Var;
                zq5Var2.setValue(Boolean.TRUE);
                if (((List) zq5Var3.getValue()) != null) {
                }
                return dj9.a;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zq5Var = ct4Var.k0;
            zq5Var2 = ct4Var.j0;
            zq5Var3 = ct4Var.i0;
            context = ct4Var.h0;
            try {
                x32.R(objV);
            } catch (va8 e4) {
                e2 = e4;
                zq5Var2.setValue(Boolean.TRUE);
                if (((List) zq5Var3.getValue()) != null) {
                    context.getClass();
                    e86 e86Var = jb9.a;
                    p34 p34Var = ua8.a;
                    String string = context.getString(ua8.b(e2.X));
                    string.getClass();
                    jb9.b(string, null);
                }
                return dj9.a;
            }
        }
        zq5Var.setValue((List) objV);
        zq5Var2.setValue(Boolean.FALSE);
        return dj9.a;
    }

    public static final void B(int i2, lf1 lf1Var) {
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-866472962);
        if (b33Var.S(i2 & 1, i2 != 0)) {
            il5 il5Var = il5.b;
            ll5 ll5VarF0 = rr5.f0(il5Var, 16.0f);
            byte b2 = 6;
            ka1 ka1VarA = ia1.a(new ys(14.0f, true, new qi0(b2)), t.v0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, ka1VarA);
            nl8.B(b33Var, ne1Var3, sb6VarM);
            nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB);
            b33Var.b0(607021863);
            int i3 = 0;
            while (i3 < 4) {
                el7 el7VarA = cl7.a(new ys(12.0f, true, new qi0(b2)), t.s0, b33Var, b2);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, il5Var);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, el7VarA);
                nl8.B(b33Var, ne1Var3, sb6VarM2);
                nl8.B(b33Var, ne1Var2, Integer.valueOf(iHashCode2));
                nl8.y(b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB2);
                b33Var.b0(285693352);
                for (int i4 = 0; i4 < 2; i4++) {
                    r55.r(null, 0.0f, b33Var, 54);
                }
                b33Var.q(false);
                b33Var.q(true);
                i3++;
                b2 = 6;
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new n(i2, (byte) 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019f  */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r7v64 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void C(final wp7 wp7Var, final String str, final List list, final String str2, final String str3, jv7 jv7Var, String str4, h13 h13Var, final ce1 ce1Var, x13 x13Var, boolean z2, h13 h13Var2, v13 v13Var, h13 h13Var3, h13 h13Var4, wb4 wb4Var, ku7 ku7Var, h13 h13Var5, z13 z13Var, boolean z3, boolean z4, boolean z5, boolean z6, y13 y13Var, lf1 lf1Var, final int i2, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        h13 h13Var6;
        x13 x13Var2;
        boolean z7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        final jv7 jv7Var2;
        final v13 v13Var2;
        final h13 h13Var7;
        final wb4 wb4Var2;
        final ku7 ku7Var2;
        final h13 h13Var8;
        final z13 z13Var2;
        final boolean z8;
        final boolean z9;
        final boolean z10;
        final boolean z11;
        final y13 y13Var2;
        final h13 h13Var9;
        final x13 x13Var3;
        final boolean z12;
        b33 b33Var;
        final String str5;
        final h13 h13Var10;
        final h13 h13Var11;
        jv7 jv7Var3;
        h13 h13Var12;
        h13 h13Var13;
        v13 v13Var3;
        h13 h13Var14;
        h13 h13Var15;
        int i13;
        ku7 ku7Var3;
        final ku7 ku7Var4;
        h13 h13Var16;
        x13 x13Var4;
        String str6;
        z13 z13Var3;
        boolean z13;
        final boolean z14;
        final boolean z15;
        int i14;
        final wb4 wb4Var3;
        y13 y13Var3;
        final boolean z16;
        final boolean z17;
        List list2;
        h13 h13Var17;
        x13 x13Var5;
        Object obj;
        Object obj2;
        final r98 r98Var;
        boolean z18;
        Object obj3;
        a86 a86Var;
        Object obj4;
        h13 h13Var18;
        h13 h13Var19;
        h13 h13Var20;
        h13 h13Var21;
        v13 v13Var4;
        x13 x13Var6;
        Object obj5;
        final ?? r7;
        List list3;
        int i15;
        zq5 zq5Var;
        String str7;
        zq5 zq5Var2;
        Object obj6;
        boolean z19;
        Object obj7;
        str.getClass();
        str2.getClass();
        str3.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-438861431);
        int i16 = i2 | (b33Var2.i(wp7Var) ? 4 : 2) | (b33Var2.g(str) ? 32 : 16) | (b33Var2.g(list) ? 256 : 128) | (b33Var2.g(str2) ? 2048 : 1024) | (b33Var2.g(str3) ? 16384 : 8192);
        int i17 = i5 & 32;
        if (i17 != 0) {
            i16 |= 196608;
        } else if ((i2 & 196608) == 0) {
            i16 |= b33Var2.e(jv7Var == null ? -1 : jv7Var.ordinal()) ? 131072 : 65536;
        }
        int i18 = i5 & 64;
        if (i18 != 0) {
            i7 = i16 | 1572864;
            i6 = 1048576;
        } else {
            i6 = 1048576;
            i7 = i16 | (b33Var2.g(str4) ? 1048576 : 524288);
        }
        int i19 = i5 & 128;
        if (i19 != 0) {
            i7 |= 12582912;
            h13Var6 = h13Var;
        } else {
            h13Var6 = h13Var;
            if ((i2 & 12582912) == 0) {
                i7 |= b33Var2.i(h13Var6) ? 8388608 : 4194304;
            }
        }
        int i20 = i5 & 512;
        if (i20 != 0) {
            i7 |= 805306368;
            x13Var2 = x13Var;
        } else {
            x13Var2 = x13Var;
            if ((i2 & 805306368) == 0) {
                i7 |= b33Var2.i(x13Var2) ? 536870912 : 268435456;
            }
        }
        int i21 = i7;
        int i22 = i5 & 1024;
        if (i22 != 0) {
            z7 = z2;
            i8 = i3 | 6;
        } else {
            z7 = z2;
            i8 = (i3 & 6) == 0 ? i3 | (b33Var2.h(z7) ? 4 : 2) : i3;
        }
        int i23 = i5 & 2048;
        int i24 = i23 != 0 ? i8 | 48 : i8 | (b33Var2.i(h13Var2) ? 32 : 16);
        int i25 = i5 & 4096;
        int i26 = i25 != 0 ? i24 | 384 : i24 | (b33Var2.i(v13Var) ? 256 : 128);
        int i27 = i5 & 8192;
        int i28 = i27 != 0 ? i26 | 3072 : i26 | (b33Var2.i(h13Var3) ? 2048 : 1024);
        int i29 = i5 & 16384;
        int i30 = (i29 != 0 ? i28 | 24576 : i28 | (b33Var2.g(h13Var4) ? 16384 : 8192)) | 65536;
        if ((i5 & 65536) != 0) {
            i9 = 524288;
        } else if ((i3 & 2097152) == 0 ? b33Var2.g(ku7Var) : b33Var2.i(ku7Var)) {
            i9 = i6;
        }
        int i31 = i30 | i9;
        int i32 = i5 & 131072;
        int i33 = i32 != 0 ? i31 | 12582912 : i31 | (b33Var2.i(h13Var5) ? 8388608 : 4194304);
        int i34 = i5 & 262144;
        if (i34 != 0) {
            i33 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            i33 |= b33Var2.i(z13Var) ? 67108864 : 33554432;
        }
        int i35 = i5 & 524288;
        if (i35 != 0) {
            i33 |= 805306368;
        } else if ((i3 & 805306368) == 0) {
            i33 |= b33Var2.h(z3) ? 536870912 : 268435456;
        }
        int i36 = i5 & i6;
        if (i36 != 0) {
            i10 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i10 = i4 | (b33Var2.h(z4) ? 4 : 2);
        } else {
            i10 = i4;
        }
        int i37 = i5 & 2097152;
        if (i37 != 0) {
            i10 |= 48;
        } else if ((i4 & 48) == 0) {
            i10 |= b33Var2.h(z5) ? 32 : 16;
        }
        int i38 = i10;
        int i39 = i5 & 4194304;
        if (i39 != 0) {
            i11 = i38 | 384;
        } else {
            int i40 = i38;
            if ((i4 & 384) == 0) {
                i40 |= b33Var2.h(z6) ? 256 : 128;
            }
            i11 = i40;
        }
        int i41 = i5 & 8388608;
        if (i41 != 0) {
            i12 = i11 | 3072;
        } else {
            int i42 = i11;
            i12 = (i4 & 3072) == 0 ? i42 | (b33Var2.i(y13Var) ? 2048 : 1024) : i42;
        }
        if (b33Var2.S(i21 & 1, ((i21 & 306783379) == 306783378 && (i33 & 306783379) == 306783378 && (i12 & 1171) == 1170) ? false : true)) {
            b33Var2.X();
            int i43 = i2 & 1;
            Object obj8 = kf1.a;
            String strH = null;
            if (i43 == 0 || b33Var2.B()) {
                jv7Var3 = i17 != 0 ? jv7.X : jv7Var;
                String str8 = i18 != 0 ? null : str4;
                if (i19 != 0) {
                    Object objP = b33Var2.P();
                    Object obj9 = objP;
                    if (objP == obj8) {
                        Object tb8Var = new tb8((byte) 12);
                        b33Var2.k0(tb8Var);
                        obj9 = tb8Var;
                    }
                    h13Var12 = (h13) obj9;
                } else {
                    h13Var12 = h13Var6;
                }
                if (i20 != 0) {
                    x13Var2 = null;
                }
                if (i22 != 0) {
                    z7 = false;
                }
                if (i23 != 0) {
                    Object objP2 = b33Var2.P();
                    Object obj10 = objP2;
                    if (objP2 == obj8) {
                        Object tb8Var2 = new tb8((byte) 13);
                        b33Var2.k0(tb8Var2);
                        obj10 = tb8Var2;
                    }
                    h13Var13 = (h13) obj10;
                } else {
                    h13Var13 = h13Var2;
                }
                v13Var3 = i25 != 0 ? null : v13Var;
                h13Var14 = i27 != 0 ? null : h13Var3;
                h13Var15 = i29 != 0 ? null : h13Var4;
                i13 = i12;
                wb4 wb4VarA = yb4.a(0, 3, b33Var2);
                int i44 = i33 & (-458753);
                if ((i5 & 65536) != 0) {
                    Object objP3 = b33Var2.P();
                    Object obj11 = objP3;
                    if (objP3 == obj8) {
                        Object ku7Var5 = new ku7();
                        b33Var2.k0(ku7Var5);
                        obj11 = ku7Var5;
                    }
                    ku7Var3 = (ku7) obj11;
                    i44 = i33 & (-4128769);
                } else {
                    ku7Var3 = ku7Var;
                }
                h13 h13Var22 = i32 != 0 ? null : h13Var5;
                z13 z13Var4 = i34 != 0 ? null : z13Var;
                boolean z20 = i35 != 0 ? false : z3;
                boolean z21 = i36 != 0 ? true : z4;
                boolean z22 = i37 != 0 ? true : z5;
                boolean z23 = i39 != 0 ? true : z6;
                if (i41 != 0) {
                    h13 h13Var23 = h13Var22;
                    ku7Var4 = ku7Var3;
                    h13Var16 = h13Var23;
                    x13Var4 = x13Var2;
                    str6 = str8;
                    z13Var3 = z13Var4;
                    z13 = z21;
                    y13Var3 = rw.q;
                    z15 = z22;
                    i14 = i44;
                    wb4Var3 = wb4VarA;
                    z16 = z7;
                    z17 = z20;
                    z14 = z23;
                } else {
                    h13 h13Var24 = h13Var22;
                    ku7Var4 = ku7Var3;
                    h13Var16 = h13Var24;
                    x13Var4 = x13Var2;
                    str6 = str8;
                    z13Var3 = z13Var4;
                    z13 = z21;
                    z14 = z23;
                    z15 = z22;
                    i14 = i44;
                    wb4Var3 = wb4VarA;
                    y13Var3 = y13Var;
                    z16 = z7;
                    z17 = z20;
                }
            } else {
                b33Var2.V();
                int i45 = i33 & (-458753);
                if ((i5 & 65536) != 0) {
                    i45 = i33 & (-4128769);
                }
                str6 = str4;
                v13Var3 = v13Var;
                h13Var14 = h13Var3;
                h13Var15 = h13Var4;
                wb4Var3 = wb4Var;
                ku7Var4 = ku7Var;
                z13Var3 = z13Var;
                z17 = z3;
                z13 = z4;
                z15 = z5;
                z14 = z6;
                i13 = i12;
                i14 = i45;
                h13Var12 = h13Var6;
                x13Var4 = x13Var2;
                z16 = z7;
                jv7Var3 = jv7Var;
                h13Var13 = h13Var2;
                h13Var16 = h13Var5;
                y13Var3 = y13Var;
            }
            b33Var2.r();
            final Context context = (Context) b33Var2.k(ch.b);
            Object objP4 = b33Var2.P();
            Object obj12 = objP4;
            if (objP4 == obj8) {
                Object objS0 = mj7.s0(b33Var2);
                b33Var2.k0(objS0);
                obj12 = objS0;
            }
            final im1 im1Var = (im1) obj12;
            final h13 h13Var25 = h13Var16;
            Object objP5 = b33Var2.P();
            Object obj13 = objP5;
            if (objP5 == obj8) {
                Object objN = n62.N(Boolean.FALSE);
                b33Var2.k0(objN);
                obj13 = objN;
            }
            zq5 zq5Var3 = (zq5) obj13;
            Object objP6 = b33Var2.P();
            Object obj14 = objP6;
            if (objP6 == obj8) {
                Object objN2 = n62.N(Boolean.FALSE);
                b33Var2.k0(objN2);
                obj14 = objN2;
            }
            final zq5 zq5Var4 = (zq5) obj14;
            final jv7 jv7Var4 = jv7Var3;
            Object objP7 = b33Var2.P();
            Object obj15 = objP7;
            if (objP7 == obj8) {
                Object objN3 = n62.N("");
                b33Var2.k0(objN3);
                obj15 = objN3;
            }
            final zq5 zq5Var5 = (zq5) obj15;
            final pj8 pj8VarO0 = o42.o0(wp7Var.a, b33Var2);
            fc5 fc5VarC = wp7Var.b.c();
            final String str9 = fc5VarC != null ? fc5VarC.a : null;
            final boolean zE = wp7Var.b.e();
            final float fA = ((r02) b33Var2.k(jg1.i)).a();
            ge2 ge2Var = ge2.X;
            List list4 = list == null ? ge2Var : list;
            h13 h13Var26 = h13Var15;
            final h13 h13Var27 = h13Var12;
            boolean zG = b33Var2.g(list4) | b33Var2.g((String) zq5Var5.getValue()) | b33Var2.h(((Boolean) zq5Var4.getValue()).booleanValue());
            Object objP8 = b33Var2.P();
            if (zG || objP8 == obj8) {
                if (!((Boolean) zq5Var4.getValue()).booleanValue() || rp8.e0((String) zq5Var5.getValue())) {
                    list2 = list4;
                    h13Var17 = h13Var13;
                    x13Var5 = x13Var4;
                    obj = list2;
                } else {
                    Collator collator = j39.a;
                    String strA = j39.a(rp8.D0((String) zq5Var5.getValue()).toString());
                    ArrayList arrayList = new ArrayList();
                    for (Object obj16 : list4) {
                        List list5 = list4;
                        h13 h13Var28 = h13Var13;
                        rk4 rk4Var = (rk4) obj16;
                        Collator collator2 = j39.a;
                        x13 x13Var7 = x13Var4;
                        if (j39.b(rk4Var.b.b, strA) || j39.b(rk4Var.b.c, strA)) {
                            arrayList.add(obj16);
                        }
                        h13Var13 = h13Var28;
                        x13Var4 = x13Var7;
                        list4 = list5;
                    }
                    list2 = list4;
                    h13Var17 = h13Var13;
                    x13Var5 = x13Var4;
                    obj = arrayList;
                }
                b33Var2.k0(obj);
                obj2 = obj;
            } else {
                list2 = list4;
                h13Var17 = h13Var13;
                x13Var5 = x13Var4;
                obj2 = objP8;
            }
            List list6 = (List) obj2;
            Object objP9 = b33Var2.P();
            Object obj17 = objP9;
            if (objP9 == obj8) {
                Object r98Var2 = new r98();
                b33Var2.k0(r98Var2);
                obj17 = r98Var2;
            }
            r98 r98Var3 = (r98) obj17;
            Object objP10 = b33Var2.P();
            Object obj18 = objP10;
            if (objP10 == obj8) {
                Object objN4 = n62.N(null);
                b33Var2.k0(objN4);
                obj18 = objN4;
            }
            final zq5 zq5Var6 = (zq5) obj18;
            Object objP11 = b33Var2.P();
            Object objI = objP11;
            if (objP11 == obj8) {
                objI = wl1.i(0.0f, b33Var2);
            }
            a86 a86Var2 = (a86) objI;
            Object objP12 = b33Var2.P();
            Object obj19 = objP12;
            if (objP12 == obj8) {
                Object objN5 = n62.N(-1);
                b33Var2.k0(objN5);
                obj19 = objN5;
            }
            final zq5 zq5Var7 = (zq5) obj19;
            boolean zI = b33Var2.i(list6);
            Object objP13 = b33Var2.P();
            if (zI || objP13 == obj8) {
                Object ht6Var = new ht6(r98Var3, list6, zq5Var6, false ? 1 : 0, (byte) 9, false);
                r98Var = r98Var3;
                z18 = false;
                b33Var2.k0(ht6Var);
                obj3 = ht6Var;
            } else {
                r98Var = r98Var3;
                z18 = false;
                obj3 = objP13;
            }
            mj7.W(b33Var2, (v13) obj3, list6);
            final boolean z24 = (v13Var3 == null || ((Boolean) zq5Var4.getValue()).booleanValue() || ku7Var4.b()) ? z18 : true;
            if (r98Var.size() == list6.size()) {
                list6 = r98Var;
            }
            boolean zG2 = b33Var2.g(i81.s1(list6));
            Object objP14 = b33Var2.P();
            if (zG2 || objP14 == obj8) {
                a86Var = a86Var2;
                ArrayList arrayList2 = new ArrayList(j81.r0(list6, 10));
                Iterator it = list6.iterator();
                while (it.hasNext()) {
                    arrayList2.add(n72.d0(((rk4) it.next()).b));
                }
                b33Var2.k0(arrayList2);
                obj4 = arrayList2;
            } else {
                a86Var = a86Var2;
                obj4 = objP14;
            }
            final List list7 = (List) obj4;
            final boolean z25 = (list == null || !list2.isEmpty() || ((Boolean) zq5Var4.getValue()).booleanValue()) ? z18 : true;
            final boolean z26 = (((Boolean) zq5Var4.getValue()).booleanValue() || z25) ? z18 : true;
            boolean zH = b33Var2.h(z26) | b33Var2.g(wb4Var3) | b33Var2.d(fA);
            Object objP15 = b33Var2.P();
            Object obj20 = objP15;
            if (zH || objP15 == obj8) {
                Object obj21 = new f13() { // from class: ac8
                    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
                    @Override // defpackage.f13
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object a() {
                        float fA2 = 1.0f;
                        if (!((Boolean) zq5Var4.getValue()).booleanValue()) {
                            if (z26) {
                                wb4 wb4Var4 = wb4Var3;
                                wb4Var4.getClass();
                                if (wb4Var4.h() <= 0) {
                                    if (wb4Var4.h() >= 0) {
                                        float fI = wb4Var4.i();
                                        float f2 = fA;
                                        fA2 = v62.A((fI - (180.0f * f2)) / (f2 * 110.0f), 0.0f, 1.0f);
                                    }
                                }
                            } else {
                                fA2 = 0.0f;
                            }
                        }
                        return Float.valueOf(fA2);
                    }
                };
                b33Var2.k0(obj21);
                obj20 = obj21;
            }
            f13 f13Var = (f13) obj20;
            mp2 mp2Var = l68.c;
            final boolean z27 = z26;
            ll5 ll5VarH = bi1.h(mp2Var, ((k76) b33Var2.k(i89.a)).a, oz.z);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, z18);
            final List list8 = list6;
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarH);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z28 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z28) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            final v13 v13Var5 = v13Var3;
            y13 y13Var4 = y13Var3;
            final h13 h13Var29 = h13Var14;
            int i46 = i13;
            final a86 a86Var3 = a86Var;
            final h13 h13Var30 = h13Var17;
            final x13 x13Var8 = x13Var5;
            v13 v13Var6 = new v13() { // from class: bc8
                @Override // defpackage.v13
                public final Object l(Object obj22, Object obj23) {
                    float fY;
                    lf1 lf1Var2 = (lf1) obj22;
                    int iIntValue = ((Integer) obj23).intValue();
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        final boolean z29 = z27;
                        if (z29) {
                            b33Var3.b0(-1292918556);
                            b33Var3.q(false);
                            fY = 0.0f;
                        } else {
                            b33Var3.b0(-1292917269);
                            fY = sp8.y(b33Var3);
                            b33Var3.q(false);
                        }
                        final wp7 wp7Var2 = wp7Var;
                        z46 z46VarJ = rr5.j(0.0f, fY, 0.0f, wp7Var2.h.a(), 5);
                        mp2 mp2Var2 = l68.c;
                        boolean zH2 = b33Var3.h(z29);
                        final ce1 ce1Var2 = ce1Var;
                        boolean zG3 = zH2 | b33Var3.g(ce1Var2);
                        final x13 x13Var9 = x13Var8;
                        boolean zG4 = zG3 | b33Var3.g(x13Var9);
                        final boolean z30 = z25;
                        boolean zH3 = zG4 | b33Var3.h(z30);
                        final boolean z31 = z14;
                        boolean zH4 = zH3 | b33Var3.h(z31);
                        final String str10 = str3;
                        boolean zG5 = zH4 | b33Var3.g(str10);
                        final List list9 = list8;
                        boolean zI2 = zG5 | b33Var3.i(list9);
                        final jv7 jv7Var5 = jv7Var4;
                        boolean zE2 = zI2 | b33Var3.e(jv7Var5.ordinal());
                        final h13 h13Var31 = h13Var25;
                        boolean zG6 = zE2 | b33Var3.g(h13Var31);
                        final h13 h13Var32 = h13Var27;
                        boolean zG7 = zG6 | b33Var3.g(h13Var32);
                        final String str11 = str9;
                        boolean zG8 = zG7 | b33Var3.g(str11);
                        final pj8 pj8Var = pj8VarO0;
                        boolean zG9 = zG8 | b33Var3.g(pj8Var);
                        final boolean z32 = z16;
                        boolean zH5 = zG9 | b33Var3.h(z32);
                        final ku7 ku7Var6 = ku7Var4;
                        boolean zI3 = zH5 | b33Var3.i(ku7Var6);
                        final h13 h13Var33 = h13Var30;
                        boolean zG10 = zI3 | b33Var3.g(h13Var33);
                        final boolean z33 = z24;
                        boolean zH6 = zG10 | b33Var3.h(z33);
                        final v13 v13Var7 = v13Var5;
                        boolean zG11 = zH6 | b33Var3.g(v13Var7);
                        final wb4 wb4Var4 = wb4Var3;
                        boolean zG12 = zG11 | b33Var3.g(wb4Var4);
                        final boolean z34 = zE;
                        boolean zH7 = zG12 | b33Var3.h(z34);
                        final boolean z35 = z15;
                        boolean zH8 = zH7 | b33Var3.h(z35);
                        final boolean z36 = z17;
                        boolean zH9 = zH8 | b33Var3.h(z36);
                        final Context context2 = context;
                        boolean zI4 = zH9 | b33Var3.i(context2);
                        final im1 im1Var2 = im1Var;
                        boolean zI5 = zI4 | b33Var3.i(im1Var2) | b33Var3.i(wp7Var2);
                        final List list10 = list7;
                        boolean zI6 = zI5 | b33Var3.i(list10);
                        final String str12 = str2;
                        boolean zG13 = zI6 | b33Var3.g(str12);
                        final h13 h13Var34 = h13Var29;
                        boolean zG14 = zG13 | b33Var3.g(h13Var34);
                        Object objP16 = b33Var3.P();
                        if (zG14 || objP16 == kf1.a) {
                            final zq5 zq5Var8 = zq5Var4;
                            final zq5 zq5Var9 = zq5Var5;
                            final zq5 zq5Var10 = zq5Var6;
                            final zq5 zq5Var11 = zq5Var7;
                            final a86 a86Var4 = a86Var3;
                            final r98 r98Var4 = r98Var;
                            h13 h13Var35 = new h13() { // from class: gc8
                                @Override // defpackage.h13
                                public final Object b(Object obj24) {
                                    lb4 lb4Var = (lb4) obj24;
                                    lb4Var.getClass();
                                    byte b2 = 1;
                                    if (z29) {
                                        lb4.b0(lb4Var, "header", new ce1(1902387634, true, new ib3(ce1Var2, (byte) 9)), 2);
                                    }
                                    x13 x13Var10 = x13Var9;
                                    boolean z37 = z30;
                                    if (x13Var10 != null && !z37) {
                                        lb4.b0(lb4Var, "bar", new ce1(1744172251, true, new ec8(x13Var10, b2)), 2);
                                    }
                                    List list11 = list9;
                                    if (z37) {
                                        lb4.b0(lb4Var, "empty", new ce1(-2054613446, true, new hc8(z31, str10)), 2);
                                    } else if (((Boolean) zq5Var8.getValue()).booleanValue() && list11.isEmpty() && !rp8.e0((String) zq5Var9.getValue())) {
                                        if (jv7Var5 == jv7.Y) {
                                            lb4.b0(lb4Var, "none", rw.r, 2);
                                        }
                                    }
                                    lb4Var.c0(list11.size(), new ls7(new hs7((byte) 27), list11, (byte) 16), new vv4(list11, (byte) 22), new ce1(2039820996, true, new nc8(list11, h13Var34, z33, zq5Var10, a86Var4, h13Var32, h13Var31, str11, z32, ku7Var6, h13Var33, z34, z35, z36, context2, im1Var2, wp7Var2, list10, str12, list11, pj8Var, wb4Var4, v13Var7, r98Var4, zq5Var11)));
                                    return dj9.a;
                                }
                            };
                            b33Var3.k0(h13Var35);
                            objP16 = h13Var35;
                        }
                        e32.b(mp2Var2, wb4Var4, z46VarJ, false, null, null, null, false, null, (h13) objP16, b33Var3, 6, 504);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            };
            final ku7 ku7Var6 = ku7Var4;
            ce1 ce1VarY = rw.Y(16531682, v13Var6, b33Var2);
            byte b2 = 6;
            if (h13Var26 != null) {
                h13Var18 = h13Var27;
                b33Var2.b0(433357886);
                Object objP16 = b33Var2.P();
                h13Var19 = h13Var30;
                obj5 = obj8;
                Object obj22 = objP16;
                if (objP16 == obj5) {
                    Object objN6 = n62.N(Boolean.FALSE);
                    b33Var2.k0(objN6);
                    obj22 = objN6;
                }
                zq5 zq5Var8 = (zq5) obj22;
                h13Var20 = h13Var25;
                b17 b17VarQ = k02.Q(b33Var2);
                h13Var21 = h13Var29;
                float fY = sp8.y(b33Var2);
                boolean zBooleanValue = ((Boolean) zq5Var8.getValue()).booleanValue();
                v13Var4 = v13Var5;
                x13Var6 = x13Var8;
                boolean zI2 = b33Var2.i(im1Var) | ((i14 & 57344) == 16384);
                Object objP17 = b33Var2.P();
                if (zI2 || objP17 == obj5) {
                    Object mf4Var = new mf4(im1Var, zq5Var8, h13Var26, (byte) 1);
                    b33Var2.k0(mf4Var);
                    obj7 = mf4Var;
                } else {
                    obj7 = objP17;
                }
                r7 = 0;
                k02.g(zBooleanValue, (f13) obj7, mp2Var, b17VarQ, null, rw.Y(1324527439, new cc8(b17VarQ, fY, zq5Var8, false ? 1 : 0), b33Var2), false, 0.0f, rw.Y(1303258348, new ib3(ce1VarY, (byte) 8), b33Var2), b33Var2, 100860288, 208);
                b33Var2.q(false);
            } else {
                h13Var18 = h13Var27;
                h13Var19 = h13Var30;
                h13Var20 = h13Var25;
                h13Var21 = h13Var29;
                v13Var4 = v13Var5;
                x13Var6 = x13Var8;
                obj5 = obj8;
                r7 = 0;
                b33Var2.b0(434197118);
                b85 b85VarC2 = de0.c(nb0Var, false);
                int iHashCode2 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM2 = b33Var2.m();
                ll5 ll5VarB2 = bi1.B(b33Var2, mp2Var);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, b85VarC2);
                nl8.B(b33Var2, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB2);
                ce1VarY.l(b33Var2, 6);
                b33Var2.q(true);
                b33Var2.q(false);
            }
            o42.i(wb4Var3, sp8.y(b33Var2), wp7Var.h.a(), b33Var2, 6, 0);
            byte b3 = 3;
            y13Var4.j(pe0.a, wb4Var3, b33Var2, Integer.valueOf(6 | ((i46 >> 3) & 896)));
            if (ku7Var6.b()) {
                b33Var2.b0(434506777);
                ArrayList arrayList3 = new ArrayList(j81.r0(list8, 10));
                Iterator it2 = list8.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((rk4) it2.next()).a);
                }
                int i47 = (i14 & 3670016) ^ 1572864;
                boolean z29 = ((i47 <= 1048576 || !b33Var2.i(ku7Var6)) && (i14 & 1572864) != 1048576) ? r7 : true;
                i15 = 3670016;
                Object objP18 = b33Var2.P();
                Object obj23 = objP18;
                if (z29 || objP18 == obj5) {
                    Object obj24 = new f13() { // from class: dc8
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b4 = r7;
                            dj9 dj9Var = dj9.a;
                            ku7 ku7Var7 = ku7Var6;
                            switch (b4) {
                                case 0:
                                    ku7Var7.a();
                                    break;
                                case 1:
                                    ku7Var7.a();
                                    break;
                                case 2:
                                    ku7Var7.a();
                                    break;
                                default:
                                    ku7Var7.a();
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var2.k0(obj24);
                    obj23 = obj24;
                }
                sd0.a(r7, (f13) obj23, b33Var2, r7, 1);
                int size = ku7Var6.c().size();
                boolean z30 = (arrayList3.isEmpty() || ku7Var6.c().size() != arrayList3.size()) ? r7 : true;
                boolean z31 = ((i47 <= 1048576 || !b33Var2.i(ku7Var6)) && (i14 & 1572864) != 1048576) ? r7 : true;
                Object objP19 = b33Var2.P();
                Object obj25 = objP19;
                if (z31 || objP19 == obj5) {
                    final byte b4 = 1;
                    Object obj26 = new f13() { // from class: dc8
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b42 = b4;
                            dj9 dj9Var = dj9.a;
                            ku7 ku7Var7 = ku7Var6;
                            switch (b42) {
                                case 0:
                                    ku7Var7.a();
                                    break;
                                case 1:
                                    ku7Var7.a();
                                    break;
                                case 2:
                                    ku7Var7.a();
                                    break;
                                default:
                                    ku7Var7.a();
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var2.k0(obj26);
                    obj25 = obj26;
                }
                f13 f13Var2 = (f13) obj25;
                boolean zI3 = ((i47 > 1048576 && b33Var2.i(ku7Var6)) || (i14 & 1572864) == 1048576) | b33Var2.i(arrayList3);
                Object objP20 = b33Var2.P();
                Object obj27 = objP20;
                if (zI3 || objP20 == obj5) {
                    Object w78Var = new w78(ku7Var6, arrayList3, b3);
                    b33Var2.k0(w78Var);
                    obj27 = w78Var;
                }
                f13 f13Var3 = (f13) obj27;
                Object objP21 = b33Var2.P();
                if (objP21 == obj5) {
                    zq5Var2 = zq5Var3;
                    Object y68Var = new y68(zq5Var2, (byte) 4);
                    b33Var2.k0(y68Var);
                    obj6 = y68Var;
                } else {
                    zq5Var2 = zq5Var3;
                    obj6 = objP21;
                }
                f13 f13Var4 = (f13) obj6;
                if (z13) {
                    b33Var2.b0(1538053756);
                    list3 = list8;
                    strH = un9.h(R.plurals.library_n_songs, ku7Var6.c().size(), new Object[]{Integer.valueOf(ku7Var6.c().size())}, b33Var2);
                    z19 = false;
                } else {
                    list3 = list8;
                    z19 = false;
                    b33Var2.b0(435117786);
                }
                b33Var2.q(z19);
                o42.C(size, z30, f13Var2, f13Var3, f13Var4, strH, f13Var, b33Var2, 24576);
                b33Var2.q(z19);
                zq5Var = zq5Var2;
            } else {
                list3 = list8;
                i15 = 3670016;
                zq5Var = zq5Var3;
                if (((Boolean) zq5Var4.getValue()).booleanValue()) {
                    b33Var2.b0(1538061604);
                    String str10 = (String) zq5Var5.getValue();
                    Object objP22 = b33Var2.P();
                    Object obj28 = objP22;
                    if (objP22 == obj5) {
                        Object xq7Var = new xq7(zq5Var5, (byte) 17);
                        b33Var2.k0(xq7Var);
                        obj28 = xq7Var;
                    }
                    h13 h13Var31 = (h13) obj28;
                    Object objP23 = b33Var2.P();
                    Object obj29 = objP23;
                    if (objP23 == obj5) {
                        Object q71Var = new q71(zq5Var4, zq5Var5, (byte) 21);
                        b33Var2.k0(q71Var);
                        obj29 = q71Var;
                    }
                    a66.j(str10, h13Var31, "", (f13) obj29, b33Var2, 3504);
                    b33Var2.q(false);
                } else {
                    b33Var2.b0(1538068142);
                    a66.g(z25 ? "" : str, f13Var, wp7Var.f, rw.Y(1891231743, new o71(zq5Var4, (byte) 10), b33Var2), b33Var2, 3072, 0);
                    b33Var2.q(false);
                }
            }
            boolean z32 = true;
            b33Var2.q(true);
            if (!((Boolean) zq5Var.getValue()).booleanValue() || z13Var3 == null) {
                z13Var2 = z13Var3;
                if (((Boolean) zq5Var.getValue()).booleanValue()) {
                    b33Var2.b0(-228326351);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj30 : list3) {
                        if (ku7Var6.c().contains(((rk4) obj30).a)) {
                            arrayList4.add(obj30);
                        }
                    }
                    ArrayList arrayList5 = new ArrayList(j81.r0(arrayList4, 10));
                    int size2 = arrayList4.size();
                    int i48 = 0;
                    while (i48 < size2) {
                        Object obj31 = arrayList4.get(i48);
                        i48++;
                        arrayList5.add(((rk4) obj31).b);
                    }
                    if (str6 != null) {
                        ArrayList arrayList6 = new ArrayList(j81.r0(arrayList4, 10));
                        int size3 = arrayList4.size();
                        int i49 = 0;
                        while (i49 < size3) {
                            Object obj32 = arrayList4.get(i49);
                            i49++;
                            arrayList6.add(Integer.valueOf(((rk4) obj32).c));
                        }
                        ArrayList arrayList7 = new ArrayList();
                        int size4 = arrayList6.size();
                        int i50 = 0;
                        while (i50 < size4) {
                            Object obj33 = arrayList6.get(i50);
                            i50++;
                            if (((Number) obj33).intValue() >= 0) {
                                arrayList7.add(obj33);
                            }
                        }
                        ge2Var = arrayList7;
                    }
                    Object objP24 = b33Var2.P();
                    Object obj34 = objP24;
                    if (objP24 == obj5) {
                        Object y68Var2 = new y68(zq5Var, (byte) 7);
                        b33Var2.k0(y68Var2);
                        obj34 = y68Var2;
                    }
                    f13 f13Var5 = (f13) obj34;
                    if ((((i14 & i15) ^ 1572864) <= 1048576 || !b33Var2.i(ku7Var6)) && (i14 & 1572864) != 1048576) {
                        z32 = false;
                    }
                    Object objP25 = b33Var2.P();
                    Object obj35 = objP25;
                    if (z32 || objP25 == obj5) {
                        final byte b5 = 3;
                        Object obj36 = new f13() { // from class: dc8
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b42 = b5;
                                dj9 dj9Var = dj9.a;
                                ku7 ku7Var7 = ku7Var6;
                                switch (b42) {
                                    case 0:
                                        ku7Var7.a();
                                        break;
                                    case 1:
                                        ku7Var7.a();
                                        break;
                                    case 2:
                                        ku7Var7.a();
                                        break;
                                    default:
                                        ku7Var7.a();
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        b33Var2.k0(obj36);
                        obj35 = obj36;
                    }
                    int i51 = i21 >> 9;
                    String str11 = str6;
                    t32.d(wp7Var, arrayList5, jv7Var4, str11, ge2Var, null, f13Var5, (f13) obj35, b33Var2, (i21 & 14) | 1572872 | (i51 & 896) | (i51 & 7168), 32);
                    str7 = str11;
                    b33Var2.q(false);
                } else {
                    str7 = str6;
                    b33Var2.b0(-227888135);
                    b33Var2.q(false);
                }
            } else {
                b33Var2.b0(-228489256);
                ArrayList arrayList8 = new ArrayList();
                for (Object obj37 : list3) {
                    if (ku7Var6.c().contains(((rk4) obj37).a)) {
                        arrayList8.add(obj37);
                    }
                }
                Object objP26 = b33Var2.P();
                Object obj38 = objP26;
                if (objP26 == obj5) {
                    Object y68Var3 = new y68(zq5Var, b2);
                    b33Var2.k0(y68Var3);
                    obj38 = y68Var3;
                }
                f13 f13Var6 = (f13) obj38;
                if ((((i14 & i15) ^ 1572864) <= 1048576 || !b33Var2.i(ku7Var6)) && (i14 & 1572864) != 1048576) {
                    z32 = false;
                }
                Object objP27 = b33Var2.P();
                Object obj39 = objP27;
                if (z32 || objP27 == obj5) {
                    final byte b6 = 2;
                    Object obj40 = new f13() { // from class: dc8
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b42 = b6;
                            dj9 dj9Var = dj9.a;
                            ku7 ku7Var7 = ku7Var6;
                            switch (b42) {
                                case 0:
                                    ku7Var7.a();
                                    break;
                                case 1:
                                    ku7Var7.a();
                                    break;
                                case 2:
                                    ku7Var7.a();
                                    break;
                                default:
                                    ku7Var7.a();
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var2.k0(obj40);
                    obj39 = obj40;
                }
                z13 z13Var5 = z13Var3;
                z13Var5.m(arrayList8, f13Var6, (f13) obj39, b33Var2, Integer.valueOf(((i14 >> 15) & 7168) | 48));
                z13Var2 = z13Var5;
                b33Var2.q(false);
                str7 = str6;
            }
            h13Var9 = h13Var18;
            h13Var10 = h13Var19;
            x13Var3 = x13Var6;
            y13Var2 = y13Var4;
            wb4Var2 = wb4Var3;
            h13Var7 = h13Var26;
            b33Var = b33Var2;
            jv7Var2 = jv7Var4;
            str5 = str7;
            z11 = z14;
            z12 = z16;
            z10 = z15;
            z8 = z17;
            z9 = z13;
            h13Var8 = h13Var20;
            h13Var11 = h13Var21;
            v13Var2 = v13Var4;
            ku7Var2 = ku7Var6;
        } else {
            b33Var2.V();
            jv7Var2 = jv7Var;
            v13Var2 = v13Var;
            h13Var7 = h13Var4;
            wb4Var2 = wb4Var;
            ku7Var2 = ku7Var;
            h13Var8 = h13Var5;
            z13Var2 = z13Var;
            z8 = z3;
            z9 = z4;
            z10 = z5;
            z11 = z6;
            y13Var2 = y13Var;
            h13Var9 = h13Var6;
            x13Var3 = x13Var2;
            z12 = z7;
            b33Var = b33Var2;
            str5 = str4;
            h13Var10 = h13Var2;
            h13Var11 = h13Var3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: ic8
                @Override // defpackage.v13
                public final Object l(Object obj41, Object obj42) {
                    ((Integer) obj42).getClass();
                    int iT0 = o42.t0(i2 | 1);
                    int iT02 = o42.t0(i3);
                    int iT03 = o42.t0(i4);
                    dt1.C(wp7Var, str, list, str2, str3, jv7Var2, str5, h13Var9, ce1Var, x13Var3, z12, h13Var10, v13Var2, h13Var11, h13Var7, wb4Var2, ku7Var2, h13Var8, z13Var2, z8, z9, z10, z11, y13Var2, (lf1) obj41, iT0, iT02, iT03, i5);
                    return dj9.a;
                }
            };
        }
    }

    public static final void D(ll5 ll5Var, f13 f13Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        v13 v13Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1054016297);
        int i3 = i2 | (b33Var.g(ll5Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = rr5.a(0.0f);
                b33Var.k0(objP);
            }
            um umVar = (um) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = wl1.i(1.0f, b33Var);
            }
            a86 a86Var = (a86) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = mj7.s0(b33Var);
                b33Var.k0(objP3);
            }
            im1 im1Var = (im1) objP3;
            ll5 ll5VarF = l68.f(ll5Var, 1.0f);
            Object objP4 = b33Var.P();
            if (objP4 == zh0Var) {
                objP4 = new m22(a86Var, (byte) 10);
                b33Var.k0(objP4);
            }
            ll5 ll5VarF0 = tt3.F0(ll5VarF, (h13) objP4);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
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
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            boolean zI = b33Var.i(umVar);
            Object objP5 = b33Var.P();
            if (zI || objP5 == zh0Var) {
                objP5 = new cc1(umVar, (byte) 16);
                b33Var.k0(objP5);
            }
            ll5 ll5VarA0 = sg0.a0(il5.b, (h13) objP5);
            boolean zI2 = ((i3 & 112) == 32) | b33Var.i(im1Var) | b33Var.i(umVar);
            Object objP6 = b33Var.P();
            if (zI2 || objP6 == zh0Var) {
                objP6 = new tk1(im1Var, umVar, f13Var, a86Var);
                b33Var.k0(objP6);
            }
            ll5 ll5VarB2 = xt8.b(ll5VarA0, dj9.a, (PointerInputEventHandler) objP6);
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarB2);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            v13Var = ce1Var;
            v13Var.l(b33Var, 6);
            b33Var.q(true);
            b33Var.q(true);
        } else {
            v13Var = ce1Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((byte) 29, i2, (Object) ll5Var, (Object) f13Var, (Object) v13Var);
        }
    }

    public static final void E(ll5 ll5Var, lf1 lf1Var, int i2) {
        int i3;
        ll5 ll5Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(655629611);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            ll5Var2 = ll5Var;
            ll5 ll5VarD = yd5.D(ll5Var2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 983039);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new a6((byte) 13);
                b33Var.k0(objP);
            }
            l80.a(ll5VarD, (h13) objP, b33Var, 48);
        } else {
            ll5Var2 = ll5Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new m8(ll5Var2, i2, b2);
        }
    }

    public static int F(int i2) {
        int i3 = ((i2 * i2) + 4096) >> 13;
        sd0.s(i3 <= 32767);
        int iK = sd0.k(i3, sd0.k(i3, sd0.k(-626, i3) + 8277) - 7651) + (32767 - i3);
        sd0.s(iK <= 32766);
        return iK + 1;
    }

    public static final float H(wp7 wp7Var) {
        d72 d72Var = new d72((wp7Var.h.a() - 80.0f) + 0.0f);
        d72 d72Var2 = new d72(0.0f);
        if (d72Var.compareTo(d72Var2) < 0) {
            d72Var = d72Var2;
        }
        return d72Var.X;
    }

    public static void I(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    public static void J(int i2, String str) {
        if (i2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void K(h90 h90Var, i90 i90Var, int[] iArr, int i2, int[] iArr2, int i3, int i4, bz bzVar, int i5, int i6, int i7, int i8, bz bzVar2) {
        int i9;
        int iH;
        int iA;
        int iF;
        i90 i90Var2;
        int i10;
        int iG;
        int i11;
        int i12;
        iv0 iv0Var = h90Var.a;
        int i13 = h90Var.b;
        int i14 = h90Var.c;
        yf2 yf2Var = h90Var.f;
        int i15 = (i7 * 8) + iv0Var.j[i13];
        int i16 = (i15 >> 1) - ((i8 == 0 || i4 != 2) ? 4 : 16);
        int i17 = bzVar.a;
        short[] sArr = {16384, 17866, 19483, 21247, 23170, 25267, 27554, 30048};
        int i18 = i4 * 2;
        int i19 = i18 - 1;
        if (i8 != 0 && i4 == 2) {
            i19 = i18 - 2;
        }
        int i20 = (i16 * i19) + i17;
        sd0.s(i19 > 0);
        int i21 = i20 / i19;
        int i22 = (i17 - i15) - 32;
        if (i22 < i21) {
            i21 = i22;
        }
        if (64 < i21) {
            i21 = 64;
        }
        int i23 = i21 < 4 ? 1 : (((sArr[i21 & 7] >> (14 - (i21 >> 3))) + 1) >> 1) << 1;
        sd0.s(i23 <= 256);
        if (i8 != 0 && i13 >= i14) {
            i23 = 1;
        }
        int iK = yf2Var.k();
        int iK2 = 16384;
        if (i23 != 1) {
            if (i8 != 0 && i4 > 2) {
                int i24 = i23 / 2;
                int i25 = i24 + 1;
                int i26 = i25 * 3;
                long j2 = i26 + i24;
                int i27 = (int) yf2Var.i(j2);
                iG = i27 < i26 ? i27 / 3 : (i27 - i26) + i25;
                yf2Var.h(iG <= i24 ? iG * 3 : ((iG - 1) - i24) + i26, iG <= i24 ? (iG + 1) * 3 : (iG - i24) + i26, j2);
                i10 = 1;
            } else if (i6 > 1 || i8 != 0) {
                i10 = 1;
                iG = (int) yf2Var.g(i23 + 1);
            } else {
                int i28 = i23 >> 1;
                int i29 = i28 + 1;
                int i30 = i29 * i29;
                long j3 = i30;
                if (((int) yf2Var.i(j3)) < ((i28 * i29) >> 1)) {
                    int iR = (sd0.R((r9 * 8) + 1) - 1) >> 1;
                    i11 = iR + 1;
                    i12 = (iR * i11) >> 1;
                    i10 = 1;
                    iG = iR;
                } else {
                    int i31 = i23 + 1;
                    i10 = 1;
                    int iR2 = ((i31 * 2) - sd0.R((((i30 - r9) - 1) * 8) + 1)) >> 1;
                    i11 = i31 - iR2;
                    i12 = i30 - ((((i23 + 2) - iR2) * i11) >> 1);
                    iG = iR2;
                }
                yf2Var.h(i12, i12 + i11, j3);
            }
            sd0.s(iG >= 0 ? i10 : 0);
            iH = sd0.H(iG * 16384, i23);
            i9 = i10;
            iA = 0;
        } else {
            i9 = 1;
            if (i8 != 0) {
                iA = (bzVar.a <= 16 || h90Var.g <= 16) ? 0 : yf2Var.a(2L);
                iH = 0;
            } else {
                iH = 0;
                iA = 0;
            }
        }
        int iK3 = yf2Var.k() - iK;
        bzVar.a -= iK3;
        int iF2 = 32767;
        if (iH == 0) {
            bzVar2.a &= (i9 << i5) - i9;
            iK2 = -16384;
            i90Var2 = i90Var;
            iF = 0;
        } else if (iH == 16384) {
            bzVar2.a = (((i9 << i5) - i9) << i5) & bzVar2.a;
            i90Var2 = i90Var;
            iF = 32767;
            iF2 = 0;
        } else {
            iF2 = F((short) iH);
            iF = F((short) (16384 - iH));
            int iJ = sd0.j(iF2);
            int iJ2 = sd0.j(iF);
            int i32 = iF2 << (15 - iJ);
            int i33 = iF << (15 - iJ2);
            iK2 = sd0.k((i4 - 1) << 7, (sd0.k(i33, sd0.k(i33, -2597) + 7932) + ((iJ2 - iJ) * 2048)) - sd0.k(i32, sd0.k(i32, -2597) + 7932));
            i90Var2 = i90Var;
        }
        i90Var2.a = iA;
        i90Var2.b = iF2;
        i90Var2.c = iF;
        i90Var2.d = iK2;
        i90Var2.e = iH;
        i90Var2.f = iK3;
    }

    public static ByteBuffer L(ByteBuffer... byteBufferArr) {
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : byteBufferArr) {
            iRemaining += byteBuffer.remaining();
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iRemaining);
        for (ByteBuffer byteBuffer2 : byteBufferArr) {
            byteBufferAllocate.put(byteBuffer2);
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object M(gg1 gg1Var, xz6 xz6Var) {
        if (!((kl5) gg1Var).X.r0) {
            gq3.b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        sb6 sb6Var = (sb6) eh9.A0(gg1Var).F0;
        sb6Var.getClass();
        return tt3.H0(sb6Var, xz6Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void N(bc0 bc0Var, StringBuilder sb, int i2, boolean z2) throws mx2 {
        while (i2 > 1) {
            if (bc0Var.a() < 11) {
                throw mx2.a();
            }
            int iB = bc0Var.b(11);
            sb.append(n0(iB / 45));
            sb.append(n0(iB % 45));
            i2 -= 2;
        }
        if (i2 == 1) {
            if (bc0Var.a() < 6) {
                throw mx2.a();
            }
            sb.append(n0(bc0Var.b(6)));
        }
        if (z2) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i3 = length + 1;
                        if (sb.charAt(i3) == '%') {
                            sb.deleteCharAt(i3);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ef A[PHI: r17
      0x00ef: PHI (r17v2 int) = (r17v1 int), (r17v1 int), (r17v4 int), (r17v1 int) binds: [B:66:0x00d3, B:72:0x00df, B:79:0x00ed, B:78:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0107 A[PHI: r28
      0x0107: PHI (r28v6 boolean) = (r28v5 boolean), (r28v5 boolean), (r28v5 boolean), (r28v7 boolean), (r28v7 boolean), (r28v7 boolean) binds: [B:93:0x010d, B:95:0x0111, B:97:0x0115, B:84:0x00f9, B:86:0x00fd, B:88:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void O(bc0 bc0Var, StringBuilder sb, int i2, ax0 ax0Var, ArrayList arrayList, Map map) throws mx2 {
        Charset charsetForName;
        boolean z2;
        boolean z3;
        boolean z4;
        byte b2;
        if (i2 * 8 > bc0Var.a()) {
            throw mx2.a();
        }
        byte[] bArr = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) bc0Var.b(8);
        }
        if (ax0Var == null) {
            Charset charset = pp8.b;
            mt1 mt1Var = mt1.h0;
            if (map.containsKey(mt1Var)) {
                charsetForName = Charset.forName(map.get(mt1Var).toString());
            } else {
                boolean z5 = true;
                if (i2 <= 2 || !(((b2 = bArr[0]) == -2 && bArr[1] == -1) || (b2 == -1 && bArr[1] == -2))) {
                    boolean z6 = charset != null;
                    boolean z7 = i2 > 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65;
                    int i5 = 0;
                    int i6 = 0;
                    int i7 = 0;
                    int i8 = 0;
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    int i13 = 0;
                    int i14 = 0;
                    int i15 = 0;
                    boolean z8 = z6;
                    boolean z9 = true;
                    while (i7 < i2 && (z5 || z8 || z9)) {
                        boolean z10 = z5;
                        byte b3 = bArr[i7];
                        Charset charset2 = charset;
                        int i16 = b3 & 255;
                        if (z9) {
                            if (i8 > 0) {
                                if ((b3 & 128) != 0) {
                                    i8--;
                                }
                                if (!z10) {
                                    z3 = z10;
                                } else if (i16 <= 127 || i16 >= 160) {
                                    if (i16 > 159 && (i16 < 192 || i16 == 215 || i16 == 247)) {
                                        i13++;
                                    }
                                    z3 = z10;
                                } else {
                                    z3 = false;
                                }
                                if (!z8) {
                                    z4 = z3;
                                } else if (i9 > 0) {
                                    z4 = z3;
                                    if (i16 < 64 || i16 == 127 || i16 > 252) {
                                        z8 = false;
                                    } else {
                                        i9--;
                                    }
                                } else {
                                    z4 = z3;
                                    if (i16 != 128 && i16 != 160 && i16 <= 239) {
                                        if (i16 <= 160 || i16 >= 224) {
                                            if (i16 > 127) {
                                                i9++;
                                                int i17 = i14 + 1;
                                                if (i17 > i5) {
                                                    i5 = i17;
                                                    i14 = i5;
                                                } else {
                                                    i14 = i17;
                                                }
                                            } else {
                                                i14 = 0;
                                            }
                                            i15 = 0;
                                        } else {
                                            i6++;
                                            int i18 = i15 + 1;
                                            if (i18 > i3) {
                                                i3 = i18;
                                                i15 = i3;
                                            } else {
                                                i15 = i18;
                                            }
                                            i14 = 0;
                                        }
                                    }
                                }
                                i7++;
                                z5 = z4;
                                charset = charset2;
                            } else {
                                z2 = z9;
                                if ((b3 & 128) != 0) {
                                    if ((b3 & 64) != 0) {
                                        int i19 = i8 + 1;
                                        if ((b3 & 32) == 0) {
                                            i10++;
                                        } else {
                                            i19 = i8 + 2;
                                            if ((b3 & 16) == 0) {
                                                i11++;
                                            } else {
                                                i8 += 3;
                                                if ((b3 & 8) == 0) {
                                                    i12++;
                                                }
                                            }
                                        }
                                        i8 = i19;
                                    }
                                }
                            }
                            z9 = false;
                            if (!z10) {
                            }
                            if (!z8) {
                            }
                            i7++;
                            z5 = z4;
                            charset = charset2;
                        } else {
                            z2 = z9;
                        }
                        z9 = z2;
                        if (!z10) {
                        }
                        if (!z8) {
                        }
                        i7++;
                        z5 = z4;
                        charset = charset2;
                    }
                    boolean z11 = z5;
                    Charset charset3 = charset;
                    boolean z12 = z9;
                    boolean z13 = (!z12 || i8 <= 0) ? z12 : false;
                    boolean z14 = (!z8 || i9 <= 0) ? z8 : false;
                    if (z13 && (z7 || i10 + i11 + i12 > 0)) {
                        charsetForName = StandardCharsets.UTF_8;
                    } else if (!z14 || (!pp8.d && i3 < 3 && i5 < 3)) {
                        if (!z11 || !z14) {
                            charsetForName = z11 ? StandardCharsets.ISO_8859_1 : z14 ? charset3 : z13 ? StandardCharsets.UTF_8 : pp8.a;
                        } else if ((i3 != 2 || i6 != 2) && i13 * 10 < i2) {
                            charsetForName = StandardCharsets.ISO_8859_1;
                        }
                    }
                } else {
                    charsetForName = StandardCharsets.UTF_16;
                }
            }
        } else {
            charsetForName = Charset.forName(ax0Var.name());
        }
        sb.append(new String(bArr, charsetForName));
        arrayList.add(bArr);
    }

    public static void P(bc0 bc0Var, StringBuilder sb, int i2) throws mx2 {
        if (pp8.c == null) {
            throw mx2.a();
        }
        if (i2 * 13 > bc0Var.a()) {
            throw mx2.a();
        }
        byte[] bArr = new byte[i2 * 2];
        int i3 = 0;
        while (i2 > 0) {
            int iB = bc0Var.b(13);
            int i4 = (iB % 96) | ((iB / 96) << 8);
            int i5 = i4 + (i4 < 2560 ? 41377 : 42657);
            bArr[i3] = (byte) ((i5 >> 8) & 255);
            bArr[i3 + 1] = (byte) (i5 & 255);
            i3 += 2;
            i2--;
        }
        sb.append(new String(bArr, pp8.c));
    }

    public static void Q(bc0 bc0Var, StringBuilder sb, int i2) throws mx2 {
        if (pp8.b == null) {
            throw mx2.a();
        }
        if (i2 * 13 > bc0Var.a()) {
            throw mx2.a();
        }
        byte[] bArr = new byte[i2 * 2];
        int i3 = 0;
        while (i2 > 0) {
            int iB = bc0Var.b(13);
            int i4 = (iB % 192) | ((iB / 192) << 8);
            int i5 = i4 + (i4 < 7936 ? 33088 : 49472);
            bArr[i3] = (byte) (i5 >> 8);
            bArr[i3 + 1] = (byte) i5;
            i3 += 2;
            i2--;
        }
        sb.append(new String(bArr, pp8.b));
    }

    public static void R(bc0 bc0Var, StringBuilder sb, int i2) throws mx2 {
        while (i2 >= 3) {
            if (bc0Var.a() < 10) {
                throw mx2.a();
            }
            int iB = bc0Var.b(10);
            if (iB >= 1000) {
                throw mx2.a();
            }
            sb.append(n0(iB / 100));
            sb.append(n0((iB / 10) % 10));
            sb.append(n0(iB % 10));
            i2 -= 3;
        }
        if (i2 == 2) {
            if (bc0Var.a() < 7) {
                throw mx2.a();
            }
            int iB2 = bc0Var.b(7);
            if (iB2 >= 100) {
                throw mx2.a();
            }
            sb.append(n0(iB2 / 10));
            sb.append(n0(iB2 % 10));
            return;
        }
        if (i2 == 1) {
            if (bc0Var.a() < 4) {
                throw mx2.a();
            }
            int iB3 = bc0Var.b(4);
            if (iB3 >= 10) {
                throw mx2.a();
            }
            sb.append(n0(iB3));
        }
    }

    public static void S(iv0 iv0Var, int[] iArr, int[] iArr2, int i2, int[] iArr3, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int iB;
        boolean z2;
        int i12;
        short[] sArr = iv0Var.e;
        int i13 = iv0Var.g * i6;
        int i14 = sArr[i5] * i6;
        boolean z3 = true;
        if (i7 != 1 && i14 >= (i12 = i13 / i7)) {
            i14 = i12;
        }
        if (i8 != 0) {
            i11 = 0;
            i9 = 0;
            i10 = 0;
        } else {
            i9 = i5;
            i10 = i14;
            i11 = i4;
        }
        int i15 = sArr[i11] * i6;
        int i16 = i2;
        int i17 = 0;
        while (i17 < sArr[i11] * i6) {
            iArr2[i16] = 0;
            i17++;
            i16++;
        }
        int i18 = i11;
        while (i18 < i9) {
            int i19 = sArr[i18] * i6;
            int i20 = i18 + 1;
            int i21 = sArr[i20] * i6;
            int i22 = ((short) ((jv0.a[i18] & 65535) << 6)) + iArr3[i3 + i18];
            int i23 = 16 - (i22 >> 10);
            if (i23 > 31) {
                iB = 0;
                i23 = 0;
            } else {
                iB = sd0.B(i22 & 1023);
            }
            if (i23 < 0) {
                if (i23 < -2) {
                    iB = 32767;
                    i23 = -2;
                }
                while (true) {
                    z2 = z3;
                    iArr2[i16] = (iArr[i15] * iB) >> (-i23);
                    i19++;
                    if (i19 >= i21) {
                        break;
                    } else {
                        z3 = z2;
                    }
                }
            } else {
                z2 = z3;
                do {
                    iArr2[i16] = (iArr[i15] * iB) >> i23;
                    i19++;
                    i16++;
                    i15++;
                } while (i19 < i21);
            }
            z3 = z2;
            i18 = i20;
        }
        sd0.s(i11 <= i9 ? z3 : false);
        int i24 = i2 + i10;
        Arrays.fill(iArr2, i24, (i13 - i10) + i24, 0);
    }

    public static final ll5 T(ll5 ll5Var) {
        return ll5Var.c(gu2.b);
    }

    public static final ll5 U(ll5 ll5Var, boolean z2, aq5 aq5Var) {
        return ll5Var.c(z2 ? new wv2(aq5Var) : il5.b);
    }

    public static final zl1 V(zl1 zl1Var, zl1 zl1Var2, boolean z2) {
        Boolean bool = Boolean.FALSE;
        byte b2 = 13;
        boolean zBooleanValue = ((Boolean) zl1Var.E(new ne1(b2), bool)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) zl1Var2.E(new ne1(b2), bool)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return zl1Var.f0(zl1Var2);
        }
        ne1 ne1Var = new ne1((byte) 14);
        de2 de2Var = de2.X;
        zl1 zl1Var3 = (zl1) zl1Var.E(ne1Var, de2Var);
        Object objE = zl1Var2;
        if (zBooleanValue2) {
            objE = zl1Var2.E(new ne1((byte) 15), de2Var);
        }
        return zl1Var3.f0((zl1) objE);
    }

    public static yj0 W(int i2) {
        double d2;
        int i3;
        mv9 mv9Var = mv9.k;
        mv9Var.getClass();
        double dP = rw.P((16711680 & i2) >> 16);
        double dP2 = rw.P((65280 & i2) >> 8);
        double dP3 = rw.P(i2 & 255);
        double d3 = (0.18051042d * dP3) + (0.35762064d * dP2) + (0.41233895d * dP);
        double d4 = (0.0722d * dP3) + (0.7152d * dP2) + (0.2126d * dP);
        double d5 = (dP3 * 0.95034478d) + (dP2 * 0.11916382d) + (dP * 0.01932141d);
        double d6 = mv9Var.i;
        double d7 = mv9Var.e;
        double d8 = mv9Var.b;
        double[][] dArr = yj0.f;
        double[] dArr2 = dArr[0];
        double d9 = (dArr2[2] * d5) + (dArr2[1] * d4) + (dArr2[0] * d3);
        double[] dArr3 = dArr[1];
        double d10 = (dArr3[2] * d5) + (dArr3[1] * d4) + (dArr3[0] * d3);
        double[] dArr4 = dArr[2];
        double d11 = (d5 * dArr4[2]) + (d4 * dArr4[1]) + (d3 * dArr4[0]);
        double[] dArr5 = mv9Var.g;
        double d12 = dArr5[0] * d9;
        double d13 = dArr5[1] * d10;
        double d14 = dArr5[2] * d11;
        double d15 = mv9Var.h;
        double dPow = Math.pow((Math.abs(d12) * d15) / 100.0d, 0.42d);
        double dPow2 = Math.pow((Math.abs(d13) * d15) / 100.0d, 0.42d);
        double dPow3 = Math.pow((Math.abs(d14) * d15) / 100.0d, 0.42d);
        if (d12 < 0.0d) {
            d2 = 0.0d;
            i3 = -1;
        } else if (d12 == 0.0d) {
            d2 = 0.0d;
            i3 = 0;
        } else {
            d2 = 0.0d;
            i3 = 1;
        }
        double d16 = ((i3 * 400.0d) * dPow) / (dPow + 27.13d);
        double d17 = (((d13 < d2 ? -1 : d13 == d2 ? 0 : 1) * 400.0d) * dPow2) / (dPow2 + 27.13d);
        double d18 = (((d14 < d2 ? -1 : d14 == d2 ? 0 : 1) * 400.0d) * dPow3) / (dPow3 + 27.13d);
        double d19 = ((((-12.0d) * d17) + (d16 * 11.0d)) + d18) / 11.0d;
        double dC = fo0.c(d18, 2.0d, d16 + d17, 9.0d);
        double d20 = d17 * 20.0d;
        double d21 = ((21.0d * d18) + ((d16 * 20.0d) + d20)) / 20.0d;
        double d22 = (((d16 * 40.0d) + d20) + d18) / 20.0d;
        double dAtan2 = (Math.atan2(dC, d19) * 57.29577951308232d) % 360.0d;
        if (dAtan2 < d2) {
            dAtan2 += 360.0d;
        }
        double d23 = dAtan2;
        double d24 = d23 * 0.017453292519943295d;
        double dPow4 = Math.pow((d22 * mv9Var.c) / d8, mv9Var.j * d7) * 100.0d;
        double d25 = dPow4 / 100.0d;
        Math.sqrt(d25);
        double d26 = d8 + 4.0d;
        double dPow5 = Math.pow((Math.hypot(d19, dC) * (((((Math.cos(((d23 < 20.14d ? d23 + 360.0d : d23) * 0.017453292519943295d) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * mv9Var.f) * mv9Var.d)) / (d21 + 0.305d), 0.9d) * Math.pow(1.64d - Math.pow(0.29d, mv9Var.a), 0.73d);
        double dSqrt = Math.sqrt(d25) * dPow5;
        Math.sqrt((dPow5 * d7) / d26);
        double dLog1p = Math.log1p(dSqrt * d6 * 0.0228d) * 43.859649122807014d;
        return new yj0(d23, dSqrt, dPow4, (1.7000000000000002d * dPow4) / ((0.007d * dPow4) + 1.0d), Math.cos(d24) * dLog1p, Math.sin(d24) * dLog1p);
    }

    public static final hl3 X() {
        hl3 hl3Var = x;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Apps", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(4.0f, 8.0f);
        w86Var.g(4.0f);
        w86Var.h(8.0f, 4.0f);
        w86Var.h(4.0f, 4.0f);
        w86Var.n(4.0f);
        w86Var.c();
        w86Var.j(10.0f, 20.0f);
        w86Var.g(4.0f);
        w86Var.n(-4.0f);
        w86Var.g(-4.0f);
        w86Var.n(4.0f);
        w86Var.c();
        w86Var.j(4.0f, 20.0f);
        w86Var.g(4.0f);
        w86Var.n(-4.0f);
        w86Var.h(4.0f, 16.0f);
        w86Var.n(4.0f);
        w86Var.c();
        w86Var.j(4.0f, 14.0f);
        w86Var.g(4.0f);
        w86Var.n(-4.0f);
        w86Var.h(4.0f, 10.0f);
        w86Var.n(4.0f);
        w86Var.c();
        w86Var.j(10.0f, 14.0f);
        w86Var.g(4.0f);
        w86Var.n(-4.0f);
        w86Var.g(-4.0f);
        w86Var.n(4.0f);
        w86Var.c();
        w86Var.j(16.0f, 4.0f);
        w86Var.n(4.0f);
        w86Var.g(4.0f);
        w86Var.h(20.0f, 4.0f);
        w86Var.g(-4.0f);
        w86Var.c();
        w86Var.j(10.0f, 8.0f);
        w86Var.g(4.0f);
        w86Var.h(14.0f, 4.0f);
        w86Var.g(-4.0f);
        w86Var.n(4.0f);
        w86Var.c();
        w86Var.j(16.0f, 14.0f);
        w86Var.g(4.0f);
        w86Var.n(-4.0f);
        w86Var.g(-4.0f);
        w86Var.n(4.0f);
        w86Var.c();
        w86Var.j(16.0f, 20.0f);
        w86Var.g(4.0f);
        w86Var.n(-4.0f);
        w86Var.g(-4.0f);
        w86Var.n(4.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        x = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 Y() {
        hl3 hl3Var = y;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.CastConnected", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(19.0f, 16.0f, 19.0f, 8.0f);
        w86VarG.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarG.h(6.0f, 7.0f);
        w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarG.n(0.63f);
        w86VarG.e(3.96f, 1.28f, 7.09f, 4.41f, 8.37f, 8.37f);
        w86VarG.h(18.0f, 17.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        u06.y(w86VarG, 21.0f, 3.0f, 3.0f, 3.0f);
        w86VarG.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarG.n(2.0f);
        w86VarG.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarG.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86VarG.h(3.0f, 6.0f);
        w86VarG.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarG.g(16.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarG.n(12.0f);
        w86VarG.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86VarG.g(-5.0f);
        w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarG.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarG.g(6.0f);
        w86VarG.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarG.h(23.0f, 5.0f);
        w86VarG.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarG.c();
        w86VarG.j(1.0f, 18.0f);
        w86VarG.n(3.0f);
        w86VarG.g(3.0f);
        w86VarG.e(0.0f, -0.62f, -0.19f, -1.2f, -0.51f, -1.68f);
        w86VarG.d(2.95f, 18.52f, 2.04f, 18.0f, 1.0f, 18.0f);
        w86VarG.c();
        w86VarG.j(2.14f, 14.09f);
        w86VarG.e(-0.6f, -0.1f, -1.14f, 0.39f, -1.14f, 1.0f);
        w86VarG.e(0.0f, 0.49f, 0.36f, 0.9f, 0.85f, 0.98f);
        w86VarG.e(2.08f, 0.36f, 3.72f, 2.0f, 4.08f, 4.08f);
        w86VarG.e(0.08f, 0.49f, 0.49f, 0.85f, 0.98f, 0.85f);
        w86VarG.e(0.61f, 0.0f, 1.09f, -0.54f, 1.0f, -1.14f);
        w86VarG.e(-0.48f, -2.96f, -2.82f, -5.29f, -5.77f, -5.77f);
        w86VarG.c();
        w86VarG.j(2.1f, 10.05f);
        w86VarG.e(-0.59f, -0.05f, -1.1f, 0.41f, -1.1f, 1.0f);
        w86VarG.e(0.0f, 0.51f, 0.38f, 0.94f, 0.88f, 0.99f);
        w86VarG.e(4.27f, 0.41f, 7.67f, 3.81f, 8.08f, 8.08f);
        w86VarG.e(0.05f, 0.5f, 0.48f, 0.87f, 0.99f, 0.87f);
        w86VarG.e(0.6f, 0.0f, 1.06f, -0.52f, 1.0f, -1.11f);
        w86VarG.e(-0.53f, -5.19f, -4.66f, -9.31f, -9.85f, -9.83f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        y = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 Z() {
        hl3 hl3Var = z;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Dataset", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(19.0f, 3.0f);
        w86Var.f(5.0f);
        w86Var.d(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        w86Var.n(14.0f);
        w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86Var.g(14.0f);
        w86Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86Var.m(5.0f);
        w86Var.d(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        w86Var.c();
        w86Var.j(11.0f, 17.0f);
        w86Var.f(7.0f);
        w86Var.n(-4.0f);
        w86Var.g(4.0f);
        w86Var.m(17.0f);
        w86Var.c();
        w86Var.j(11.0f, 11.0f);
        w86Var.f(7.0f);
        w86Var.m(7.0f);
        w86Var.g(4.0f);
        w86Var.m(11.0f);
        w86Var.c();
        w86Var.j(17.0f, 17.0f);
        w86Var.g(-4.0f);
        w86Var.n(-4.0f);
        w86Var.g(4.0f);
        w86Var.m(17.0f);
        w86Var.c();
        w86Var.j(17.0f, 11.0f);
        w86Var.g(-4.0f);
        w86Var.m(7.0f);
        w86Var.g(4.0f);
        w86Var.m(11.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        z = hl3VarD;
        return hl3VarD;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(wp7 wp7Var, ll5 ll5Var, v13 v13Var, lf1 lf1Var, int i2, int i3) {
        v13 v13Var2;
        ll5 ll5Var2;
        b33 b33Var;
        v13 v13Var3;
        zb7 zb7VarU;
        boolean z2;
        Object obj;
        String strJ;
        boolean z3;
        zq5 zq5Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(416763033);
        int i4 = (b33Var2.i(wp7Var) ? 4 : 2) | i2;
        int i5 = i4 | 48;
        int i6 = i3 & 4;
        if (i6 == 0) {
            if ((i2 & 384) == 0) {
                v13 v13Var4 = v13Var;
                i5 |= b33Var2.i(v13Var4) ? 256 : 128;
                v13Var2 = v13Var4;
            }
            v13 v13Var5 = v13Var2;
            if (b33Var2.S(i5 & 1, (i5 & 147) == 146)) {
                b33Var2.V();
                ll5Var2 = ll5Var;
                v13Var3 = v13Var2;
                b33Var = b33Var2;
            } else {
                if (i6 != 0) {
                    v13Var5 = l80.e;
                }
                zq5 zq5VarN = m52.n(k5a.c, b33Var2);
                Object objP = b33Var2.P();
                zh0 zh0Var = kf1.a;
                Object obj2 = objP;
                if (objP == zh0Var) {
                    e86 e86VarN = n62.N(Boolean.FALSE);
                    b33Var2.k0(e86VarN);
                    obj2 = e86VarN;
                }
                zq5 zq5Var2 = (zq5) obj2;
                boolean z4 = eo2.d("spotify") != null;
                il5 il5Var = il5.b;
                ll5 ll5VarF = l68.f(il5Var, 1.0f);
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
                int iHashCode = Long.hashCode(b33Var2.U);
                sb6 sb6VarM = b33Var2.m();
                ll5 ll5VarB = bi1.B(b33Var2, ll5VarF);
                ff1.l.getClass();
                b33Var2.e0();
                boolean z5 = b33Var2.T;
                do3 do3Var = p74.W0;
                if (z5) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                ne1 ne1Var = t.O0;
                nl8.B(b33Var2, ne1Var, ka1VarA);
                ne1 ne1Var2 = t.N0;
                nl8.B(b33Var2, ne1Var2, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var3 = t.P0;
                nl8.B(b33Var2, ne1Var3, numValueOf);
                nl8.y(b33Var2);
                ne1 ne1Var4 = t.M0;
                nl8.B(b33Var2, ne1Var4, ll5VarB);
                int i7 = i5;
                ll5 ll5VarW = bi1.w(rr5.h0(l68.f(il5Var, 1.0f), 16.0f, 0.0f, 2), mt3.Y);
                el7 el7VarA = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.s0, b33Var2, 6);
                int iHashCode2 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM2 = b33Var2.m();
                ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarW);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, el7VarA);
                nl8.B(b33Var2, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB2);
                j5a j5aVar = (j5a) zq5VarN.getValue();
                int i8 = i7 & 14;
                boolean zG = (i8 == 4 || b33Var2.i(wp7Var)) | b33Var2.g(zq5VarN);
                Object objP2 = b33Var2.P();
                if (zG || objP2 == zh0Var) {
                    z2 = false;
                    u8 u8Var = new u8(wp7Var, zq5VarN, false ? 1 : 0);
                    b33Var2.k0(u8Var);
                    obj = u8Var;
                } else {
                    z2 = false;
                    obj = objP2;
                }
                f13 f13Var = (f13) obj;
                String strI = un9.i(R.string.account_youtube_music, b33Var2);
                if (j5aVar == null) {
                    strJ = um2.h(b33Var2, 1563386309, R.string.account_pitch, b33Var2, z2);
                } else {
                    b33Var2.b0(1220401045);
                    String str = j5aVar.e;
                    if (str == null) {
                        b33Var2.b0(1220407337);
                        b33Var2.q(z2);
                        strJ = null;
                    } else {
                        b33Var2.b0(1220407338);
                        strJ = un9.j(R.string.account_connected_as, new Object[]{str}, b33Var2);
                        b33Var2.q(z2);
                    }
                    if (strJ == null) {
                        strJ = um2.h(b33Var2, 1563390568, R.string.polish_connected, b33Var2, z2);
                    } else {
                        b33Var2.b0(1563388429);
                        b33Var2.q(z2);
                    }
                    b33Var2.q(z2);
                }
                String strI2 = un9.i(j5aVar == null ? R.string.account_sign_in : R.string.polish_manage, b33Var2);
                String str2 = strJ;
                boolean z6 = j5aVar == null;
                boolean z7 = j5aVar != null;
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                byte b2 = 0;
                c(-281474976710656L, strI, str2, strI2, z6, z7, l68.c(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), 0L, rw.Y(760020407, new v8(j5aVar, b2), b33Var2), f13Var, b33Var2, 100663302);
                b33 b33Var3 = b33Var2;
                if (z4) {
                    b33Var3.b0(1221082890);
                    boolean z8 = i8 == 4 || b33Var3.i(wp7Var);
                    Object objP3 = b33Var3.P();
                    Object obj3 = objP3;
                    if (z8 || objP3 == zh0Var) {
                        i8 i8Var = new i8(wp7Var, b2);
                        b33Var3.k0(i8Var);
                        obj3 = i8Var;
                    }
                    f13 f13Var2 = (f13) obj3;
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    z3 = true;
                    tt3.W(f13Var2, l68.c(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), b33Var3, 0);
                    b33Var3.q(false);
                } else {
                    z3 = true;
                    b33Var3.b0(1221260675);
                    b33Var3.q(false);
                }
                b33Var3.q(z3);
                v13Var5.l(b33Var3, Integer.valueOf((i7 >> 6) & 14));
                if (((j5a) zq5VarN.getValue()) != null) {
                    b33Var3.b0(-1901199893);
                    zq5Var = zq5Var2;
                    am7.k(un9.i(R.string.parity_group_youtube_music, b33Var3), 0.0f, rw.Y(1049653555, new i(wp7Var, zq5Var), b33Var3), b33Var3, 384, 2);
                    b33Var3.q(false);
                } else {
                    zq5Var = zq5Var2;
                    b33Var3.b0(-1900842401);
                    b33Var3.q(false);
                }
                b33Var3.q(true);
                if (((Boolean) zq5Var.getValue()).booleanValue()) {
                    b33Var3.b0(1077391237);
                    bq bqVar = wp7Var.a;
                    Object objP4 = b33Var3.P();
                    Object obj4 = objP4;
                    if (objP4 == zh0Var) {
                        p pVar = new p(zq5Var, (byte) 2);
                        b33Var3.k0(pVar);
                        obj4 = pVar;
                    }
                    s(bqVar, (f13) obj4, b33Var3, 56);
                } else {
                    b33Var3.b0(-960567735);
                }
                b33Var3.q(false);
                ll5Var2 = il5Var;
                v13Var3 = v13Var5;
                b33Var = b33Var3;
            }
            v13 v13Var6 = v13Var3;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new j8(wp7Var, ll5Var2, v13Var6, i2, i3, (byte) 0);
                return;
            }
            return;
        }
        i5 = i4 | 432;
        v13Var2 = v13Var;
        v13 v13Var52 = v13Var2;
        if (b33Var2.S(i5 & 1, (i5 & 147) == 146)) {
        }
        v13 v13Var62 = v13Var3;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final String a0(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final void b(wp7 wp7Var, lf1 lf1Var, int i2) {
        byte b2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-58223297);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        byte b3 = 0;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            n72.e(0, b33Var);
            bq bqVar = wp7Var.a;
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = n62.N(u5.X);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = n62.N(0);
                b33Var.k0(objP2);
            }
            zq5 zq5Var2 = (zq5) objP2;
            boolean z2 = bqVar.e.v1(ce4.t, b33Var, 0).getValue() == j73.X;
            bj1 bj1VarU = yd5.u(bqVar.e, b33Var);
            boolean zE = b33Var.e(((u5) zq5Var.getValue()).ordinal());
            Object objP3 = b33Var.P();
            if (zE || objP3 == obj) {
                objP3 = new f5a(wp7Var.g.c, new d9(bqVar, zq5Var, zq5Var2, (ek1) null));
                b33Var.k0(objP3);
            }
            f5a f5aVar = (f5a) objP3;
            m52.n(k5a.c, b33Var);
            ll5 ll5VarH = bi1.h(l68.c, ((k76) b33Var.k(i89.a)).a, oz.z);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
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
            r55.n(un9.i(R.string.account_page_title, b33Var), wp7Var.f, false, null, null, b33Var, 0);
            z46 z46Var = new z46(16.0f, 6.0f, 16.0f, 6.0f);
            ys ysVar = new ys(8.0f, true, new qi0((byte) 6));
            Object objP4 = b33Var.P();
            if (objP4 == obj) {
                objP4 = new q8(zq5Var, b3);
                b33Var.k0(objP4);
            }
            e32.c(null, null, z46Var, ysVar, null, null, false, null, (h13) objP4, b33Var, 805331328, 491);
            b33Var = b33Var;
            e5a e5aVarA = f5aVar.a();
            boolean zI = b33Var.i(f5aVar);
            Object objP5 = b33Var.P();
            if (zI || objP5 == obj) {
                objP5 = new r8(f5aVar, b3);
                b33Var.k0(objP5);
            }
            b2 = 1;
            r55.v(e5aVarA, (f13) objP5, l80.g, rw.Y(-572817233, new s8(bj1VarU, wp7Var, z2, zq5Var, zq5Var2), b33Var), b33Var, 3456, 0);
            b33Var.q(true);
        } else {
            b2 = 1;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var, i2, b2);
        }
    }

    public static void b0(int[] iArr, int i2, int i3, int i4) {
        int i5 = i3 >> 1;
        for (int i6 = 0; i6 < i4; i6++) {
            for (int i7 = 0; i7 < i5; i7++) {
                int i8 = (i4 * 2 * i7) + i2 + i6;
                int i9 = iArr[i8] * 23170;
                int i10 = i8 + i4;
                int i11 = 23170 * iArr[i10];
                iArr[i8] = (short) sd0.t(i9 + i11, 15);
                iArr[i10] = (short) sd0.t(i9 - i11, 15);
            }
        }
    }

    public static final void c(long j2, final String str, final String str2, final String str3, final boolean z2, final boolean z3, final ll5 ll5Var, long j3, final ce1 ce1Var, final f13 f13Var, lf1 lf1Var, final int i2) {
        int i3;
        long j4;
        long jD;
        k76 k76Var;
        long jC;
        boolean z4;
        str.getClass();
        str3.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(287073526);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.g(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.g(str3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= b33Var.h(z3) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= b33Var.g(ll5Var) ? 1048576 : 524288;
        }
        if ((100663296 & i2) == 0) {
            i3 |= b33Var.i(ce1Var) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i3 |= b33Var.i(f13Var) ? 536870912 : 268435456;
        }
        if (b33Var.S(i3 & 1, (302589075 & i3) != 302589074)) {
            jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            ll5 ll5VarB = rr5.B(ll5Var, hk7.b(16.0f));
            int i4 = i3;
            long j5 = k76Var2.b;
            long j6 = k76Var2.e;
            bf3 bf3Var = oz.z;
            ll5 ll5VarG = bi1.g(bi1.h(ll5VarB, j5, bf3Var), n69.F(r55.Z(new p81(p81.c(j2, k76Var2.n ? 0.1f : 0.07f)), new p81(0L)), 0.0f, 0.0f, 14));
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            ll5 ll5VarY = eh9.Y(ll5VarG, (aq5) objP, li7.a(false, 0.0f, k76Var2.e, null, 251), false, null, null, f13Var, 28);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarY);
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
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            il5 il5Var = il5.b;
            ll5 ll5VarF0 = rr5.f0(l68.c(il5Var, 1.0f), 16.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarF0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            ll5 ll5VarM = l68.m(il5Var, 44.0f);
            nb0 nb0Var = t.n0;
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, ll5VarM);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB4);
            um2.p((i4 >> 24) & 14, ce1Var, b33Var, true);
            d6.j(b33Var, l68.h(il5Var, 16.0f));
            rb2 rb2Var = i89.b;
            z69.b(str, null, k76Var2.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).c, b33Var, (i4 >> 3) & 14, 24960, 110586);
            d6.j(b33Var, l68.h(il5Var, 4.0f));
            z69.b(str2 == null ? "" : str2, null, k76Var2.f, 0L, null, 0L, null, 0L, 2, false, 2, 2, ((dh9) b33Var.k(rb2Var)).j, b33Var, 0, 221568, 77818);
            d6.j(b33Var, new e84(1.0f, true));
            d6.j(b33Var, l68.h(il5Var, 12.0f));
            ll5 ll5VarB5 = rr5.B(l68.j(l68.f(il5Var, 1.0f), 44.0f, 0.0f, 2), hk7.b(12.0f));
            if (z2) {
                k76Var = k76Var2;
                jC = j6;
            } else {
                k76Var = k76Var2;
                jC = p81.c(j6, 0.08f);
            }
            ll5 ll5VarH0 = rr5.h0(bi1.h(ll5VarB5, jC, bf3Var), 16.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.g, t.t0, b33Var, 54);
            int iHashCode4 = Long.hashCode(b33Var.U);
            sb6 sb6VarM4 = b33Var.m();
            ll5 ll5VarB6 = bi1.B(b33Var, ll5VarH0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM4);
            fo0.t(iHashCode4, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB6);
            k76 k76Var3 = k76Var;
            z69.b(str3, null, z2 ? k76Var3.a : j6, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(rb2Var)).k, b33Var, (i4 >> 9) & 14, 24576, 114682);
            if (z2) {
                b33Var.b0(-356124756);
                b33Var.q(false);
            } else {
                fo0.s(4.0f, -356287165, b33Var, b33Var, il5Var);
                e86 e86Var = di3.a;
                fi3.a(wl1.f(null, "chevron_right"), null, l68.m(il5Var, 18.0f), k76Var3.e, b33Var, 432, 0);
                b33Var.q(false);
            }
            b33Var.q(true);
            b33Var.q(true);
            if (z3) {
                b33Var.b0(-1096101361);
                j4 = j2;
                ll5 ll5VarH = bi1.h(rr5.B(l68.m(rr5.f0(pe0.a.a(il5Var, t.l0), 16.0f), 20.0f), hk7.a), j4, bf3Var);
                b85 b85VarC3 = de0.c(nb0Var, false);
                int iHashCode5 = Long.hashCode(b33Var.U);
                sb6 sb6VarM5 = b33Var.m();
                ll5 ll5VarB7 = bi1.B(b33Var, ll5VarH);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, b85VarC3);
                nl8.B(b33Var, ne1Var2, sb6VarM5);
                fo0.t(iHashCode5, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB7);
                e86 e86Var2 = di3.a;
                fi3.a(wl1.f(null, "check"), null, l68.m(il5Var, 14.0f), -4294967296L, b33Var, 3504, 0);
                z4 = true;
                b33Var.q(true);
                b33Var.q(false);
            } else {
                z4 = true;
                j4 = j2;
                b33Var.b0(-1095821710);
                b33Var.q(false);
            }
            b33Var.q(z4);
        } else {
            j4 = j2;
            b33Var.V();
            jD = j3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final long j7 = j4;
            final long j8 = jD;
            zb7VarU.d = new v13() { // from class: h8
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i2 | 1);
                    dt1.c(j7, str, str2, str3, z2, z3, ll5Var, j8, ce1Var, f13Var, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c0(bq bqVar, boolean z2, fk1 fk1Var) {
        e9 e9Var;
        if (fk1Var instanceof e9) {
            e9Var = (e9) fk1Var;
            int i2 = e9Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e9Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                e9Var = new e9(fk1Var);
            }
        }
        Object obj = e9Var.i0;
        int i3 = e9Var.j0;
        if (i3 == 0) {
            x32.R(obj);
            p34 p34Var = k5a.a;
            Context context = bqVar.a;
            context.getClass();
            context.getSharedPreferences("yt_session", 0).edit().clear().apply();
            k5a.b.m(null);
            k5a.a(bqVar, null);
            try {
                CookieManager.getInstance().removeAllCookies(null);
                CookieManager.getInstance().flush();
            } catch (Throwable unused) {
            }
            fb3 fb3Var = fb3.a;
            aj0 aj0Var = bqVar.e;
            aj0Var.c1(vh5.a, 0L);
            aj0Var.c1(vh5.b, 0L);
            aj0Var.c1(vh5.c, 0);
            aj0Var.c1(vh5.d, "");
            aj0Var.c1(vh5.e, -1L);
            sj8 sj8Var = fb3.b;
            sj8Var.getClass();
            sj8Var.n(null, ya3.a);
            mw1 mw1Var = mw1.Z;
            s6 s6Var = new s6(bqVar, null, z2);
            e9Var.h0 = bqVar;
            e9Var.j0 = 1;
            Object objX0 = rr5.x0(mw1Var, s6Var, e9Var);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bqVar = e9Var.h0;
            x32.R(obj);
        }
        x32.P(bqVar.a, R.string.account_logged_out, new Object[0]);
        return dj9.a;
    }

    public static final void d(bq bqVar, lf1 lf1Var, int i2) {
        b33 b33Var;
        int i3;
        bqVar.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1586895118);
        byte b2 = 2;
        int i4 = (b33Var2.i(bqVar) ? 4 : 2) | i2;
        byte b3 = 1;
        byte b4 = 0;
        if (b33Var2.S(i4 & 1, (i4 & 3) != 2)) {
            Context context = (Context) b33Var2.k(ch.b);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            Object obj = objP;
            if (objP == zh0Var) {
                w10 w10Var = new w10(b4);
                b33Var2.k0(w10Var);
                obj = w10Var;
            }
            mj7.R(dj9.a, (h13) obj, b33Var2);
            t10 t10VarC = v10.c();
            if (tt3.o0(t10VarC, p10.a)) {
                b33Var2.b0(-487036402);
                b33Var2.q(false);
                b33Var = b33Var2;
            } else if (tt3.o0(t10VarC, n10.a)) {
                b33Var2.b0(-292804170);
                v62.o(un9.i(R.string.backup_checking, b33Var2), null, null, null, null, b33Var2, 432, 24);
                b33Var2.q(false);
                b33Var = b33Var2;
            } else if (tt3.o0(t10VarC, q10.a)) {
                b33Var2.b0(-292800774);
                String strI = un9.i(R.string.migrate_reading, b33Var2);
                Object objP2 = b33Var2.P();
                Object obj2 = objP2;
                if (objP2 == zh0Var) {
                    w6 w6Var = new w6((byte) 22);
                    b33Var2.k0(w6Var);
                    obj2 = w6Var;
                }
                v62.o(strI, null, null, (f13) obj2, null, b33Var2, 3504, 16);
                b33Var2.q(false);
                b33Var = b33Var2;
            } else {
                byte b5 = 24;
                if (t10VarC instanceof r10) {
                    b33Var2.b0(-292795720);
                    r10 r10Var = (r10) t10VarC;
                    Object objP3 = b33Var2.P();
                    Object obj3 = objP3;
                    if (objP3 == zh0Var) {
                        n nVar = new n(b5);
                        b33Var2.k0(nVar);
                        obj3 = nVar;
                    }
                    v13 v13Var = (v13) obj3;
                    boolean zI = b33Var2.i(context);
                    if ((i4 & 14) != 4 && !b33Var2.i(bqVar)) {
                        b3 = 0;
                    }
                    int i5 = (zI ? 1 : 0) | b3;
                    Object objP4 = b33Var2.P();
                    Object obj4 = objP4;
                    if (i5 != 0 || objP4 == zh0Var) {
                        b20 b20Var = new b20(context, bqVar, b4);
                        b33Var2.k0(b20Var);
                        obj4 = b20Var;
                    }
                    f13 f13Var = (f13) obj4;
                    Object objP5 = b33Var2.P();
                    Object obj5 = objP5;
                    if (objP5 == zh0Var) {
                        w6 w6Var2 = new w6((byte) 23);
                        b33Var2.k0(w6Var2);
                        obj5 = w6Var2;
                    }
                    w(r10Var, v13Var, f13Var, (f13) obj5, b33Var2, 3120);
                    b33 b33Var3 = b33Var2;
                    b33Var3.q(false);
                    b33Var = b33Var3;
                } else if (t10VarC instanceof s10) {
                    b33Var2.b0(-292786787);
                    String strI2 = un9.i(R.string.migrate_running, b33Var2);
                    s10 s10Var = (s10) t10VarC;
                    switch (s10Var.a.ordinal()) {
                        case 0:
                            i3 = R.string.migrate_step_preparing;
                            break;
                        case 1:
                            i3 = R.string.migrate_step_songs;
                            break;
                        case 2:
                            i3 = R.string.migrate_step_playlists;
                            break;
                        case 3:
                            i3 = R.string.migrate_step_saved;
                            break;
                        case 4:
                            i3 = R.string.migrate_step_history;
                            break;
                        case 5:
                            i3 = R.string.migrate_step_lyrics;
                            break;
                        case 6:
                            i3 = R.string.migrate_step_searches;
                            break;
                        case 7:
                            i3 = R.string.migrate_step_recognized;
                            break;
                        default:
                            k91.d();
                            return;
                    }
                    String strI3 = un9.i(i3, b33Var2);
                    Float fValueOf = Float.valueOf(s10Var.b);
                    Object objP6 = b33Var2.P();
                    Object obj6 = objP6;
                    if (objP6 == zh0Var) {
                        w6 w6Var3 = new w6(b5);
                        b33Var2.k0(w6Var3);
                        obj6 = w6Var3;
                    }
                    v62.o(strI2, strI3, fValueOf, (f13) obj6, null, b33Var2, 3072, 16);
                    b33Var2.q(false);
                    b33Var = b33Var2;
                } else {
                    if (!(t10VarC instanceof o10)) {
                        throw yf9.c(b33Var2, -292806718, false);
                    }
                    b33Var2.b0(-292781180);
                    kj5 kj5Var = ((o10) t10VarC).a;
                    boolean zI2 = ((i4 & 14) == 4 || b33Var2.i(bqVar)) | b33Var2.i(context);
                    Object objP7 = b33Var2.P();
                    Object obj7 = objP7;
                    if (zI2 || objP7 == zh0Var) {
                        b20 b20Var2 = new b20(context, bqVar, b3);
                        b33Var2.k0(b20Var2);
                        obj7 = b20Var2;
                    }
                    f13 f13Var2 = (f13) obj7;
                    Object objP8 = b33Var2.P();
                    Object obj8 = objP8;
                    if (objP8 == zh0Var) {
                        w6 w6Var4 = new w6((byte) 25);
                        b33Var2.k0(w6Var4);
                        obj8 = w6Var4;
                    }
                    v(kj5Var, f13Var2, (f13) obj8, b33Var2, 392);
                    b33Var2.q(false);
                    b33Var = b33Var2;
                }
            }
        } else {
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y6(bqVar, i2, b2);
        }
    }

    public static final zl1 d0(im1 im1Var, zl1 zl1Var) {
        zl1 zl1VarV = V(im1Var.H(), zl1Var, true);
        px1 px1Var = w32.a;
        return (zl1VarV == px1Var || zl1VarV.k0(t.U0) != null) ? zl1VarV : zl1VarV.f0(px1Var);
    }

    public static final void e(String str, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        str.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(49427623);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2) | (b33Var2.i(f13Var) ? 256 : 128);
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            ll5 ll5VarZ = il5.b;
            ll5 ll5VarJ0 = rr5.j0(ll5VarZ, 0.0f, 6.0f, 0.0f, 0.0f, 13);
            if (f13Var != null) {
                ll5VarZ = eh9.Z(ll5VarZ, false, null, null, f13Var, 15);
            }
            ll5 ll5VarC = ll5VarJ0.c(ll5VarZ);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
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
            nl8.B(b33Var2, t.O0, el7VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            b33Var2.b0(-1640571649);
            b33Var2.q(false);
            z69.b(str, null, ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(i89.b)).i, b33Var2, i3 & 14, 24960, 110586);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q40(str, f13Var, i2, (byte) 2);
        }
    }

    public static final void f(String str, String str2, ce1 ce1Var, lf1 lf1Var, int i2) {
        x13 x13Var;
        boolean z2;
        ne1 ne1Var;
        ne1 ne1Var2;
        ne1 ne1Var3;
        do3 do3Var;
        bf3 bf3Var;
        fk7 fk7Var;
        nb0 nb0Var;
        k76 k76Var;
        ne1 ne1Var4;
        boolean z3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1507672908);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.g(str2) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarM = l68.m(il5Var, 44.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarM);
            ff1.l.getClass();
            b33Var.e0();
            boolean z4 = b33Var.T;
            do3 do3Var2 = p74.W0;
            if (z4) {
                b33Var.l(do3Var2);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var5 = t.O0;
            nl8.B(b33Var, ne1Var5, b85VarC);
            ne1 ne1Var6 = t.N0;
            nl8.B(b33Var, ne1Var6, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var7 = t.P0;
            nl8.B(b33Var, ne1Var7, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var8 = t.M0;
            nl8.B(b33Var, ne1Var8, ll5VarB);
            ll5 ll5VarM2 = l68.m(il5Var, 44.0f);
            fk7 fk7Var2 = hk7.a;
            ll5 ll5VarB2 = rr5.B(ll5VarM2, fk7Var2);
            long j2 = k76Var2.k;
            bf3 bf3Var2 = oz.z;
            ll5 ll5VarH = bi1.h(ll5VarB2, j2, bf3Var2);
            nb0 nb0Var2 = t.n0;
            b85 b85VarC2 = de0.c(nb0Var2, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var2);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var5, b85VarC2);
            nl8.B(b33Var, ne1Var6, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var7, b33Var);
            nl8.B(b33Var, ne1Var8, ll5VarB3);
            if (str != null) {
                b33Var.b0(1577724706);
                k02.a(str, l68.m(il5Var, 44.0f), kj1.a, b33Var, (i3 & 14) | 1573296);
                b33Var.q(false);
                z2 = false;
                ne1Var = ne1Var6;
                ne1Var2 = ne1Var8;
                ne1Var3 = ne1Var7;
                do3Var = do3Var2;
                bf3Var = bf3Var2;
                fk7Var = fk7Var2;
                nb0Var = nb0Var2;
                k76Var = k76Var2;
                z3 = true;
                ne1Var4 = ne1Var5;
            } else {
                if (str2 == null || rp8.e0(str2)) {
                    z2 = false;
                    ne1Var = ne1Var6;
                    ne1Var2 = ne1Var8;
                    ne1Var3 = ne1Var7;
                    do3Var = do3Var2;
                    bf3Var = bf3Var2;
                    fk7Var = fk7Var2;
                    nb0Var = nb0Var2;
                    k76Var = k76Var2;
                    ne1Var4 = ne1Var5;
                    b33Var.b0(1577986129);
                    e86 e86Var = di3.a;
                    fi3.a(wl1.f(null, "user"), null, l68.m(il5Var, 22.0f), k76Var.f, b33Var, 432, 0);
                    b33Var.q(false);
                } else {
                    b33Var.b0(1577878900);
                    String upperCase = rp8.A0(1, str2).toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    b89 b89Var = ((dh9) b33Var.k(i89.b)).c;
                    long j3 = k76Var2.e;
                    ne1Var = ne1Var6;
                    nb0Var = nb0Var2;
                    ne1Var3 = ne1Var7;
                    k76Var = k76Var2;
                    ne1Var4 = ne1Var5;
                    do3Var = do3Var2;
                    bf3Var = bf3Var2;
                    z2 = false;
                    fk7Var = fk7Var2;
                    ne1Var2 = ne1Var8;
                    z69.b(upperCase, null, j3, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, 0, 0, 131066);
                    b33Var = b33Var;
                    b33Var.q(false);
                }
                z3 = true;
            }
            b33Var.q(z3);
            ll5 ll5VarH2 = bi1.h(rr5.B(l68.m(sg0.b0(pe0.a.a(il5Var, t.r0), 3.0f, 3.0f), 24.0f), fk7Var), k76Var.b, bf3Var);
            b85 b85VarC3 = de0.c(nb0Var, z2);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, ll5VarH2);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, b85VarC3);
            nl8.B(b33Var, ne1Var, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var2, ll5VarB4);
            x13Var = ce1Var;
            x13Var.d(l68.m(il5Var, 20.0f), b33Var, 54);
            b33Var.q(true);
            b33Var.q(true);
        } else {
            x13Var = ce1Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 1, i2, (Object) str, (Object) str2, (Object) x13Var);
        }
    }

    public static final ll5 f0(ll5 ll5Var, h13 h13Var) {
        return ll5Var.c(new wz5(h13Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01f6 A[LOOP:3: B:105:0x01f4->B:106:0x01f6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0267 A[LOOP:5: B:134:0x0265->B:135:0x0267, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0253 A[EDGE_INSN: B:179:0x0253->B:133:0x0253 BREAK  A[LOOP:4: B:127:0x0235->B:132:0x0250], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(py0 py0Var, long j2, long j3, ll5 ll5Var, lf1 lf1Var, int i2) {
        int i3;
        int i4;
        g76 g76VarA;
        y73 y73Var;
        int i5;
        int i6;
        int[] iArrCopyOf;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        Iterator it;
        os3 os3Var;
        ArrayList arrayList;
        int size;
        int i10;
        int i11;
        Integer num;
        int i12;
        py0Var.getClass();
        ll5Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1809663530);
        int i13 = (b33Var.i(py0Var) ? 4 : 2) | i2 | (b33Var.f(j2) ? 32 : 16) | (b33Var.f(j3) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i13 |= b33Var.g(ll5Var) ? 2048 : 1024;
        }
        if (b33Var.S(i13 & 1, (i13 & 1171) != 1170)) {
            boolean zG = b33Var.g(py0Var);
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                int[] iArr2 = z73.a;
                int i14 = py0Var.c;
                int i15 = py0Var.a;
                f17 f17Var = py0Var.b;
                f17Var.getClass();
                int[] iArr3 = (int[]) z73.b.get(new g76(Integer.valueOf(i15), f17Var));
                y73 y73Var2 = null;
                if (iArr3 != null) {
                    i3 = 3;
                    y73Var = new y73(Arrays.copyOf(iArr3, iArr3.length), 0, -1, -1);
                    i4 = -1;
                } else {
                    i3 = 3;
                    int[] iArr4 = (int[]) z73.c.get(f17Var);
                    if (iArr4 != null) {
                        i4 = -1;
                        g76VarA = z73.a(np5.d(i15 - iArr2[0]), 0, iArr4);
                    } else {
                        i4 = -1;
                        g76VarA = null;
                    }
                    int[] iArr5 = (int[]) z73.d.get(f17Var);
                    g76 g76VarA2 = iArr5 != null ? z73.a(np5.d(i15 - iArr2[1]), 1, iArr5) : null;
                    g76 g76VarA3 = z73.a(np5.d(i15 - iArr2[2]), 2, (int[]) q65.h0(f17Var, z73.e));
                    if (g76VarA == null) {
                        g76VarA2.getClass();
                    } else {
                        if (g76VarA2 != null && ((Number) g76VarA.Y).intValue() > ((Number) g76VarA2.Y).intValue()) {
                        }
                        y73Var = (y73) (((Number) g76VarA3.Y).intValue() + 3 > ((Number) g76VarA.Y).intValue() ? g76VarA3.X : g76VarA.X);
                    }
                    g76VarA = g76VarA2;
                    y73Var = (y73) (((Number) g76VarA3.Y).intValue() + 3 > ((Number) g76VarA.Y).intValue() ? g76VarA3.X : g76VarA.X);
                }
                if (i14 < 0 || i14 == i15) {
                    objP = y73Var;
                    b33Var.k0(objP);
                } else {
                    int[] iArr6 = y73Var.a;
                    ps3 ps3VarM0 = rt.M0(iArr6);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = ps3VarM0.iterator();
                    while (true) {
                        os3 os3Var2 = (os3) it2;
                        Iterator it3 = it2;
                        if (!os3Var2.Z) {
                            break;
                        }
                        Object next = os3Var2.next();
                        if (iArr6[((Number) next).intValue()] >= 0) {
                            arrayList2.add(next);
                        }
                        it2 = it3;
                    }
                    Integer num2 = (Integer) i81.L0(arrayList2);
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        ArrayList arrayList3 = new ArrayList();
                        int length = iArr6.length;
                        int i16 = 0;
                        while (i16 < length) {
                            int i17 = iArr6[i16];
                            if (i17 > 0) {
                                i12 = i16;
                                arrayList3.add(Integer.valueOf(i17));
                            } else {
                                i12 = i16;
                            }
                            i16 = i12 + 1;
                        }
                        Integer num3 = (Integer) i81.W0(arrayList3);
                        int iIntValue2 = num3 != null ? num3.intValue() : 0;
                        Integer num4 = (Integer) i81.T0(arrayList3);
                        int iIntValue3 = num4 != null ? num4.intValue() : 0;
                        int i18 = 0;
                        while (true) {
                            if (i18 >= 2 || i18 > iIntValue + 1) {
                                break;
                            }
                            int iD = np5.d(i14 - iArr2[i18]);
                            if (iD != 0) {
                                i6 = i15;
                                if (iD < 1 || iD > 5) {
                                    i5 = iIntValue2;
                                } else if (arrayList3.isEmpty()) {
                                    i5 = iIntValue2;
                                } else {
                                    i5 = iIntValue2;
                                    if (Math.max(iIntValue3, iD) - Math.min(iIntValue2, iD) <= i3) {
                                        iArrCopyOf = Arrays.copyOf(iArr6, iArr6.length);
                                        for (i7 = 0; i7 < i18; i7++) {
                                            iArrCopyOf[i7] = i4;
                                        }
                                        iArrCopyOf[i18] = iD;
                                        if (i18 == 0 && iIntValue > 1) {
                                            iArrCopyOf[1] = i4;
                                        }
                                        i8 = y73Var.b;
                                        iArr = iArr6;
                                        int i19 = y73Var.c;
                                        i9 = iIntValue;
                                        int i20 = y73Var.d;
                                        if (i8 > 0 && i18 >= i19 && iD != i8 && (i19 = i18 + 1) > i20) {
                                            i8 = 0;
                                        }
                                        if (i8 <= 0) {
                                            i19 = i4;
                                        }
                                        if (i8 <= 0) {
                                            i20 = i4;
                                        }
                                        y73 y73Var3 = new y73(iArrCopyOf, i8, i19, i20);
                                        ps3 ps3VarM02 = rt.M0(iArrCopyOf);
                                        ArrayList arrayList4 = new ArrayList();
                                        it = ps3VarM02.iterator();
                                        while (true) {
                                            os3Var = (os3) it;
                                            Iterator it4 = it;
                                            if (os3Var.Z) {
                                                break;
                                            }
                                            Object next2 = os3Var.next();
                                            if (iArrCopyOf[((Number) next2).intValue()] >= 0) {
                                                arrayList4.add(next2);
                                            }
                                            it = it4;
                                        }
                                        arrayList = new ArrayList(j81.r0(arrayList4, 10));
                                        size = arrayList4.size();
                                        i10 = i18;
                                        i11 = 0;
                                        while (i11 < size) {
                                            Object obj = arrayList4.get(i11);
                                            i11++;
                                            int iIntValue4 = ((Number) obj).intValue();
                                            arrayList.add(Integer.valueOf(np5.d(iArr2[iIntValue4] + iArrCopyOf[iIntValue4])));
                                            arrayList4 = arrayList4;
                                        }
                                        num = (Integer) i81.L0(arrayList);
                                        if (num == null && num.intValue() == i14) {
                                            LinkedHashSet linkedHashSetT0 = kz7.t0(rt.h1(py0Var.a()), Integer.valueOf(i14));
                                            if (!arrayList.isEmpty()) {
                                                if (!arrayList.contains(Integer.valueOf(i6))) {
                                                    y73Var2 = y73Var3;
                                                    break;
                                                }
                                            } else {
                                                int size2 = arrayList.size();
                                                int i21 = 0;
                                                while (i21 < size2) {
                                                    Object obj2 = arrayList.get(i21);
                                                    i21++;
                                                    if (!linkedHashSetT0.contains(Integer.valueOf(((Number) obj2).intValue()))) {
                                                        break;
                                                    }
                                                }
                                                if (!arrayList.contains(Integer.valueOf(i6))) {
                                                }
                                            }
                                        }
                                    }
                                    i18 = i10 + 1;
                                    i15 = i6;
                                    iIntValue2 = i5;
                                    iArr6 = iArr;
                                    iIntValue = i9;
                                    i3 = 3;
                                }
                                iArr = iArr6;
                                i9 = iIntValue;
                                i10 = i18;
                                i18 = i10 + 1;
                                i15 = i6;
                                iIntValue2 = i5;
                                iArr6 = iArr;
                                iIntValue = i9;
                                i3 = 3;
                            } else {
                                i5 = iIntValue2;
                                i6 = i15;
                            }
                            iArrCopyOf = Arrays.copyOf(iArr6, iArr6.length);
                            while (i7 < i18) {
                            }
                            iArrCopyOf[i18] = iD;
                            if (i18 == 0) {
                                iArrCopyOf[1] = i4;
                            }
                            i8 = y73Var.b;
                            iArr = iArr6;
                            int i192 = y73Var.c;
                            i9 = iIntValue;
                            int i202 = y73Var.d;
                            if (i8 > 0) {
                                i8 = 0;
                            }
                            if (i8 <= 0) {
                            }
                            if (i8 <= 0) {
                            }
                            y73 y73Var32 = new y73(iArrCopyOf, i8, i192, i202);
                            ps3 ps3VarM022 = rt.M0(iArrCopyOf);
                            ArrayList arrayList42 = new ArrayList();
                            it = ps3VarM022.iterator();
                            while (true) {
                                os3Var = (os3) it;
                                Iterator it42 = it;
                                if (os3Var.Z) {
                                }
                                it = it42;
                            }
                            arrayList = new ArrayList(j81.r0(arrayList42, 10));
                            size = arrayList42.size();
                            i10 = i18;
                            i11 = 0;
                            while (i11 < size) {
                            }
                            num = (Integer) i81.L0(arrayList);
                            if (num == null) {
                                continue;
                            } else {
                                LinkedHashSet linkedHashSetT02 = kz7.t0(rt.h1(py0Var.a()), Integer.valueOf(i14));
                                if (!arrayList.isEmpty()) {
                                }
                            }
                            i18 = i10 + 1;
                            i15 = i6;
                            iIntValue2 = i5;
                            iArr6 = iArr;
                            iIntValue = i9;
                            i3 = 3;
                        }
                    }
                    if (y73Var2 != null) {
                        objP = y73Var2;
                    }
                    b33Var.k0(objP);
                }
            }
            h((y73) objP, j2, j3, ll5Var, b33Var, i13 & 8176);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nz0(py0Var, j2, j3, ll5Var, i2, (byte) 0);
        }
    }

    public static void g0(iv0 iv0Var, int i2, int i3, int[] iArr, int[] iArr2, short[] sArr, int[] iArr3, int i4, int i5, int i6, int i7, int[] iArr4, int i8, int i9, yf2 yf2Var, int i10, int i11, bz bzVar) {
        int i12;
        int[] iArr5;
        int i13;
        int[] iArr6;
        int[] iArr7;
        long j2;
        int i14;
        short[] sArr2;
        long j3;
        int i15;
        int[] iArr8;
        short[] sArr3;
        int[] iArr9;
        int i16;
        int i17;
        long jH0;
        long jH02;
        long jH03;
        int i18;
        int[] iArr10;
        int i19;
        int[] iArr11;
        int i20;
        int iH0;
        int i21;
        int i22;
        int i23;
        int[] iArr12;
        int[] iArr13;
        int i24;
        long j4;
        iv0 iv0Var2 = iv0Var;
        int i25 = i2;
        int i26 = i3;
        int i27 = i5;
        int i28 = i7;
        short[] sArr4 = iv0Var2.e;
        int i29 = iArr2 != null ? 2 : 1;
        h90 h90Var = new h90();
        int i30 = 1 << i10;
        int i31 = i4 != 0 ? i30 : 1;
        int i32 = i30 * sArr4[i25];
        short s2 = sArr4[iv0Var2.b - 1];
        int[] iArr14 = new int[((i30 * s2) - i32) * i29];
        int i33 = (i30 * s2) - i32;
        int i34 = i30 * s2;
        yf2 yf2Var2 = yf2Var;
        h90Var.f = yf2Var2;
        h90Var.c = i28;
        h90Var.a = iv0Var2;
        h90Var.h = bzVar.a;
        h90Var.d = i27;
        int[] iArr15 = iArr;
        int i35 = i6;
        int i36 = i9;
        int i37 = i25;
        boolean z2 = true;
        int i38 = 0;
        while (i37 < i26) {
            h90Var.b = i37;
            int i39 = i26 - 1;
            boolean z3 = i37 == i39;
            int i40 = sArr4[i37] * i30;
            if (iArr2 != null) {
                iArr5 = iArr2;
                i12 = i40;
            } else {
                i12 = 0;
                iArr5 = null;
            }
            int i41 = i37 + 1;
            int i42 = (sArr4[i41] * i30) - i40;
            int iK = yf2Var2.k();
            if (i37 != i25) {
                i36 -= iK;
            }
            int i43 = i36;
            int i44 = i8 - iK;
            h90Var.g = i44 - 1;
            if (i37 <= i11 - 1) {
                int i45 = i11 - i37;
                if (3 < i45) {
                    i45 = 3;
                }
                sd0.s(i45 > 0);
                int i46 = iArr3[i37] + (i43 / i45);
                if (i44 >= i46) {
                    i44 = i46;
                }
                if (16383 < i44) {
                    i44 = 16383;
                }
                if (i44 < 0) {
                    i44 = 0;
                }
                i13 = i44;
            } else {
                i13 = 0;
            }
            int i47 = ((sArr4[i37] * i30) - i42 < i30 * sArr4[i2] || !(z2 || i38 == 0)) ? i38 : i37;
            int i48 = iArr4[i37];
            h90Var.e = i48;
            int i49 = i47;
            if (i37 >= iv0Var2.c) {
                if (iArr2 != null) {
                    iArr5 = iArr14;
                    i12 = 0;
                }
                iArr6 = iArr14;
                i40 = 0;
                iArr15 = null;
            } else {
                iArr6 = iArr;
            }
            int[] iArr16 = iArr5;
            int i50 = i12;
            if (i37 == i39) {
                iArr15 = null;
            }
            if (i49 == 0 || (i27 == 3 && i31 <= 1 && i48 >= 0)) {
                iArr7 = iArr16;
                j2 = (1 << i31) - 1;
                i14 = -1;
                sArr2 = sArr4;
                j3 = j2;
            } else {
                i14 = ((sArr4[i49] * i30) - i32) - i42;
                if (i14 < 0) {
                    i14 = 0;
                }
                int i51 = i49;
                while (true) {
                    i51--;
                    iArr7 = iArr16;
                    i24 = i14 + i32;
                    if (i30 * sArr4[i51] <= i24) {
                        break;
                    } else {
                        iArr16 = iArr7;
                    }
                }
                int i52 = i49 - 1;
                while (true) {
                    i52++;
                    int i53 = i24;
                    if (i30 * sArr4[i52] >= i53 + i42) {
                        break;
                    } else {
                        i24 = i53;
                    }
                }
                long j5 = 0;
                long j6 = 0;
                while (true) {
                    int i54 = i51 * i29;
                    j4 = j5 | sArr[i54];
                    j6 |= sArr[(i54 + i29) - 1];
                    i51++;
                    if (i51 >= i52) {
                        break;
                    } else {
                        j5 = j4;
                    }
                }
                sArr2 = sArr4;
                j3 = j6;
                j2 = j4;
            }
            if (i35 == 0 || i37 != i28) {
                i15 = i35;
            } else {
                for (int i55 = 0; i55 < (sArr2[i37] * i30) - i32; i55++) {
                    iArr14[i55] = (iArr14[i55] + iArr14[i33 + i55]) >> 1;
                }
                i15 = 0;
            }
            if (i15 != 0) {
                int i56 = i13 / 2;
                int[] iArr17 = i14 != -1 ? iArr14 : null;
                int i57 = i14;
                iArr8 = iArr14;
                i16 = i42;
                iArr9 = iArr15;
                jH02 = h0(h90Var, iArr6, i40, i16, i56, i31, iArr17, i57, i10, z3 ? null : iArr14, (sArr2[i37] * i30) - i32, 32767, iArr9, i34, (int) j2);
                jH03 = h0(h90Var, iArr7, i50, i16, i56, i31, i57 != -1 ? iArr8 : null, i33 + i57, i10, z3 ? null : iArr8, ((sArr2[i37] * i30) - i32) + i33, 32767, iArr9, i34, (int) j3);
                sArr3 = sArr2;
                i17 = i13;
            } else {
                int[] iArr18 = iArr7;
                int[] iArr19 = iArr6;
                int[] iArr20 = iArr15;
                int i58 = i14;
                iArr8 = iArr14;
                int i59 = i31;
                if (iArr18 != null) {
                    sArr3 = sArr2;
                    int[] iArr21 = i58 != -1 ? iArr8 : null;
                    int[] iArr22 = z3 ? null : iArr8;
                    int i60 = (sArr3[i37] * i30) - i32;
                    int i61 = (int) (j2 | j3);
                    i90 i90Var = new i90();
                    yf2 yf2Var3 = h90Var.f;
                    if (i42 == 1) {
                        i0(h90Var, iArr19, i40, iArr18, i50, iArr22, i60);
                        i18 = i13;
                        i31 = i59;
                        i16 = i42;
                        iArr9 = iArr20;
                        i22 = 1;
                    } else {
                        int[] iArr23 = iArr22;
                        int i62 = i40;
                        bz bzVar2 = new bz(i13);
                        int[] iArr24 = iArr21;
                        bz bzVar3 = new bz(i61);
                        K(h90Var, i90Var, iArr19, i62, iArr18, i50, i42, bzVar2, i59, i59, i10, 1, bzVar3);
                        i16 = i42;
                        i31 = i59;
                        int i63 = bzVar2.a;
                        int i64 = bzVar3.a;
                        int i65 = i90Var.a;
                        int i66 = i90Var.b;
                        i18 = i13;
                        int i67 = i90Var.c;
                        int i68 = i90Var.d;
                        int i69 = i90Var.e;
                        int i70 = i90Var.f;
                        if (i16 == 2) {
                            int i71 = (i69 == 0 || i69 == 16384) ? 0 : 8;
                            int i72 = i63 - i71;
                            boolean z4 = i69 > 8192;
                            h90Var.g -= i70 + i71;
                            if (z4) {
                                i23 = i50;
                                iArr13 = iArr19;
                                iArr12 = iArr18;
                            } else {
                                i23 = i62;
                                iArr12 = iArr19;
                                iArr13 = iArr18;
                            }
                            int iB = 1 - ((i71 != 0 ? yf2Var3.b(1) : 0) * 2);
                            iArr9 = iArr20;
                            int iH02 = h0(h90Var, iArr12, i23, i16, i72, i31, iArr24, i58, i10, iArr23, i60, 32767, iArr9, i34, i61);
                            iArr13[i50] = (0 - iB) * iArr12[i23 + 1];
                            int i73 = i50 + 1;
                            iArr13[i73] = iB * iArr12[i23];
                            iArr19[i62] = sd0.n(i66, iArr19[i62]);
                            int i74 = i62 + 1;
                            iArr19[i74] = sd0.n(i66, iArr19[i74]);
                            iArr18[i50] = sd0.n(i67, iArr18[i50]);
                            iArr18[i73] = sd0.n(i67, iArr18[i73]);
                            int i75 = iArr19[i62];
                            iArr19[i62] = i75 - iArr18[i50];
                            iArr18[i50] = i75 + iArr18[i50];
                            int i76 = iArr19[i74];
                            iArr19[i74] = i76 - iArr18[i73];
                            iArr18[i73] = i76 + iArr18[i73];
                            iH0 = iH02;
                            i20 = i62;
                            i19 = i50;
                            iArr11 = iArr19;
                            iArr10 = iArr18;
                        } else {
                            int i77 = (i63 - i68) / 2;
                            if (i63 < i77) {
                                i77 = i63;
                            }
                            if (i77 < 0) {
                                i77 = 0;
                            }
                            int i78 = i63 - i77;
                            int i79 = h90Var.g - i70;
                            h90Var.g = i79;
                            if (i77 >= i78) {
                                int i80 = i77;
                                int iH03 = h0(h90Var, iArr19, i62, i16, i80, i31, iArr24, i58, i10, iArr23, i60, 32767, iArr20, i34, i64);
                                int i81 = i34;
                                int i82 = i80 - (i79 - h90Var.g);
                                if (i82 > 24 && i69 != 0) {
                                    i78 += i82 - 24;
                                }
                                iH0 = iH03 | h0(h90Var, iArr18, i50, i16, i78, i31, null, 0, i10, null, 0, i67, null, 0, i64 >> i31);
                                i19 = i50;
                                iArr10 = iArr18;
                                i34 = i81;
                                iArr11 = iArr19;
                                i20 = i62;
                                iArr9 = iArr20;
                            } else {
                                int i83 = i77;
                                int i84 = i34;
                                int iH04 = h0(h90Var, iArr18, i50, i16, i78, i31, null, 0, i10, null, 0, i67, null, 0, i64 >> i31);
                                int i85 = i78 - (i79 - h90Var.g);
                                int i86 = (i85 <= 24 || i69 == 16384) ? i83 : (i85 - 24) + i83;
                                iArr10 = iArr18;
                                i19 = i50;
                                i34 = i84;
                                iArr11 = iArr19;
                                i20 = i62;
                                iArr9 = iArr20;
                                iH0 = h0(h90Var, iArr11, i20, i16, i86, i31, iArr24, i58, i10, iArr23, i60, 32767, iArr9, i34, i64) | iH04;
                            }
                        }
                        if (i16 != 2) {
                            int i87 = 0;
                            int i88 = 0;
                            for (int i89 = 0; i89 < i16; i89++) {
                                int i90 = iArr10[i19 + i89];
                                i87 = (iArr11[i20 + i89] * i90) + i87;
                                i88 = (i90 * i90) + i88;
                            }
                            int iO = sd0.o(i66, i87);
                            int i91 = i66 >> 1;
                            int i92 = (i91 * i91) + i88;
                            int i93 = iO * 2;
                            int i94 = i92 - i93;
                            int i95 = i93 + i92;
                            if (i95 < 161061 || i94 < 161061) {
                                i21 = iH0;
                                System.arraycopy(iArr11, i20, iArr10, i19, i16);
                            } else {
                                int iC = sd0.C(i94) >> 1;
                                i21 = iH0;
                                int iC2 = sd0.C(i95) >> 1;
                                int iF = sd0.F(sd0.w(i94, (iC - 7) << 1));
                                int iF2 = sd0.F(sd0.w(i95, (iC2 - 7) << 1));
                                if (iC < 7) {
                                    iC = 7;
                                }
                                if (iC2 < 7) {
                                    iC2 = 7;
                                }
                                int i96 = 0;
                                while (i96 < i16) {
                                    int i97 = i20 + i96;
                                    int i98 = iC2;
                                    int iM = sd0.m(i66, iArr11[i97]);
                                    int i99 = i19 + i96;
                                    int i100 = iArr10[i99];
                                    iArr11[i97] = (short) sd0.t((iM - i100) * iF, iC + 1);
                                    iArr10[i99] = (short) sd0.t((iM + i100) * iF2, i98 + 1);
                                    i96++;
                                    iC2 = i98;
                                    i66 = i66;
                                }
                            }
                        } else {
                            i21 = iH0;
                        }
                        if (i65 != 0) {
                            for (int i101 = i19; i101 < i16 + i19; i101++) {
                                iArr10[i101] = (short) (0 - iArr10[i101]);
                            }
                        }
                        i22 = i21;
                    }
                    jH0 = i22;
                    i17 = i18;
                } else {
                    sArr3 = sArr2;
                    i31 = i59;
                    iArr9 = iArr20;
                    i16 = i42;
                    i17 = i13;
                    jH0 = h0(h90Var, iArr19, i40, i16, i17, i31, i58 != -1 ? iArr8 : null, i58, i10, z3 ? null : iArr8, (sArr3[i37] * i30) - i32, 32767, iArr9, i34, (int) (j2 | j3));
                }
                jH02 = jH0;
                jH03 = jH02;
            }
            sArr[i37 * i29] = (short) (jH02 & 255);
            sArr[(r0 + i29) - 1] = (short) (jH03 & 255);
            int i102 = iArr3[i37] + iK + i43;
            z2 = i17 > (i16 << 3);
            i25 = i2;
            i26 = i3;
            sArr4 = sArr3;
            i27 = i5;
            i38 = i49;
            i28 = i7;
            yf2Var2 = yf2Var;
            i36 = i102;
            iArr14 = iArr8;
            iArr15 = iArr9;
            i37 = i41;
            i35 = i15;
            iv0Var2 = iv0Var;
        }
        bzVar.a = h90Var.h;
    }

    public static final void h(final y73 y73Var, final long j2, final long j3, ll5 ll5Var, lf1 lf1Var, int i2) {
        Integer numValueOf;
        int iIntValue;
        int iIntValue2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-600123837);
        int i3 = (b33Var.i(y73Var) ? 4 : 2) | i2 | (b33Var.f(j2) ? 32 : 16) | (b33Var.f(j3) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.g(ll5Var) ? 2048 : 1024;
        }
        int i4 = i3;
        int i5 = 1;
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            final l79 l79VarH = qp8.h(8, 6, 0, b33Var);
            int[] iArr = y73Var.a;
            iArr.getClass();
            if (iArr.length == 0) {
                numValueOf = null;
            } else {
                int i6 = iArr[0];
                int length = iArr.length - 1;
                if (1 <= length) {
                    while (true) {
                        int i7 = iArr[i5];
                        if (i6 < i7) {
                            i6 = i7;
                        }
                        if (i5 == length) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
                numValueOf = Integer.valueOf(i6);
            }
            if (numValueOf == null || (iIntValue = numValueOf.intValue()) < 0) {
                iIntValue = 0;
            }
            if (iIntValue <= 5) {
                iIntValue2 = 1;
            } else {
                ArrayList arrayList = new ArrayList();
                for (int i8 : iArr) {
                    if (i8 > 0) {
                        arrayList.add(Integer.valueOf(i8));
                    }
                }
                Integer num = (Integer) i81.W0(arrayList);
                iIntValue2 = num != null ? num.intValue() : 0;
            }
            boolean zE = ((i4 & 112) == 32) | b33Var.e(iIntValue2) | b33Var.g(l79VarH) | ((i4 & 896) == 256) | b33Var.i(y73Var);
            Object objP = b33Var.P();
            if (zE || objP == kf1.a) {
                final int i9 = iIntValue2;
                h13 h13Var = new h13() { // from class: oz0
                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        int i10;
                        long j4;
                        float f2;
                        long j5;
                        n92 n92Var;
                        int i11;
                        float f3;
                        float f4;
                        int[] iArr2;
                        float f5;
                        float f6;
                        long j6;
                        float f7;
                        y73 y73Var2;
                        long j7;
                        int i12;
                        int i13;
                        bq8 bq8Var;
                        float f8;
                        float f9;
                        long j8;
                        int i14;
                        n92 n92Var2 = (n92) obj;
                        n92Var2.getClass();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var2.b() >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var2.b() & 4294967295L));
                        float f10 = fIntBitsToFloat * 0.22f;
                        float f11 = 0.17f * fIntBitsToFloat2;
                        float f12 = (fIntBitsToFloat2 - f11) - (0.05f * fIntBitsToFloat2);
                        float f13 = ((fIntBitsToFloat - f10) - (0.08f * fIntBitsToFloat)) / 5.0f;
                        float f14 = f12 / 5.0f;
                        float f15 = fIntBitsToFloat / 90.0f;
                        if (f15 < 1.0f) {
                            f15 = 1.0f;
                        }
                        long j9 = j2;
                        float f16 = f11 + f12;
                        float f17 = f10 - (0.42f * f13);
                        float f18 = f15;
                        n92.b0(n92Var2, n69.F(r55.Z(new p81(p81.c(j9, p81.d(j9) * 0.1f)), new p81(p81.c(j9, p81.d(j9) * 0.04f))), f11, f16, 8), (Float.floatToRawIntBits(f11) & 4294967295L) | (Float.floatToRawIntBits(f17) << 32), (Float.floatToRawIntBits(f12) & 4294967295L) | (Float.floatToRawIntBits((2.0f * r7) + r17) << 32), (Float.floatToRawIntBits(r7) & 4294967295L) | (Float.floatToRawIntBits(r7) << 32), 0.0f, null, 240);
                        long j10 = j9;
                        long jC = p81.c(j10, p81.d(j9) * 0.32f);
                        int i15 = 1;
                        while (true) {
                            if (i15 >= 6) {
                                break;
                            }
                            float f19 = (i15 * f14) + f11;
                            long j11 = jC;
                            n92.b1(n92Var2, j11, (Float.floatToRawIntBits(f19) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), (Float.floatToRawIntBits(f19) & 4294967295L) | (Float.floatToRawIntBits(f10 + r17) << 32), f18 * 0.9f, 0, null, 496);
                            i15++;
                            j10 = j10;
                            f16 = f16;
                            jC = j11;
                        }
                        long j12 = j10;
                        long j13 = jC;
                        float f20 = f16;
                        int i16 = 0;
                        for (i10 = 6; i16 < i10; i10 = 6) {
                            float f21 = i16;
                            float f22 = (f21 * f13) + f10;
                            n92.b1(n92Var2, p81.c(j12, p81.d(j12) * 0.62f), (Float.floatToRawIntBits(f22) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L), (Float.floatToRawIntBits(f22) << 32) | (Float.floatToRawIntBits(f20) & 4294967295L), yf9.i(f21, 0.2f, 1.9f, f18), 1, null, 480);
                            i16++;
                            f18 = f18;
                        }
                        float f23 = f18;
                        int i17 = i9;
                        long j14 = j3;
                        if (i17 == 1) {
                            j4 = j12;
                            n92Var = n92Var2;
                            f2 = f11;
                            j5 = j14;
                            n92.b1(n92Var, p81.c(j12, p81.d(j12) * 0.9f), (Float.floatToRawIntBits(f10 - f23) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L), (Float.floatToRawIntBits(f11) & 4294967295L) | (Float.floatToRawIntBits((f10 + r17) + f23) << 32), 3.4f * f23, 1, null, 480);
                            i11 = i17;
                            f4 = f13;
                            f3 = f14;
                        } else {
                            j4 = j12;
                            f2 = f11;
                            j5 = j14;
                            n92.b1(n92Var2, j13, (Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), (Float.floatToRawIntBits(f10 + r17) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), f23 * 0.9f, 0, null, 496);
                            c79 c79VarA = l79.a(l79VarH, fo0.o(i17, "fr"), new b89(0L, n92Var2.d0(fIntBitsToFloat2 / 14.0f), ax2.l0, null, 0L, null, 0, 0L, null, 16777209), 0L, 1020);
                            float f24 = (int) (c79VarA.c & 4294967295L);
                            float f25 = (f17 - ((2.0f * (f24 * 0.35f)) + ((int) (r3 >> 32)))) - (f23 * 2.0f);
                            float f26 = f25 < 0.0f ? 0.0f : f25;
                            float f27 = ((f14 / 2.0f) + f2) - (f24 / 2.0f);
                            n92Var = n92Var2;
                            i11 = i17;
                            f3 = f14;
                            n92.M(n92Var, p81.c(j5, 0.2f), (Float.floatToRawIntBits(f27) & 4294967295L) | (Float.floatToRawIntBits(f26) << 32), (Float.floatToRawIntBits(r4) << 32) | (Float.floatToRawIntBits(f24) & 4294967295L), (Float.floatToRawIntBits(r6) & 4294967295L) | (Float.floatToRawIntBits(r6) << 32), null, 0.0f, 240);
                            aq8.d(n92Var, c79VarA, j5, (Float.floatToRawIntBits(f26 + r22) << 32) | (Float.floatToRawIntBits(f27) & 4294967295L), 248);
                            f4 = f13;
                        }
                        float fMin = Math.min(f4, f3) * 0.36f;
                        long jZ = k75.Z(j5, -4294967296L, 0.45f);
                        y73 y73Var3 = y73Var;
                        int i18 = y73Var3.b;
                        int[] iArr3 = y73Var3.a;
                        int i19 = y73Var3.d;
                        int i20 = y73Var3.c;
                        if (i18 > 0) {
                            float f28 = (((i18 - i11) + 0.5f) * f3) + f2;
                            float f29 = (i20 * f4) + f10;
                            float f30 = f28 - fMin;
                            n92 n92Var3 = n92Var;
                            float f31 = 2.0f * fMin;
                            iArr2 = iArr3;
                            j6 = j5;
                            y73Var2 = y73Var3;
                            i13 = i20;
                            f5 = f4;
                            f6 = fMin;
                            j7 = jZ;
                            f7 = f3;
                            i12 = i19;
                            n92.b0(n92Var3, n69.F(r55.Z(new p81(jZ), new p81(j5)), f30, f28 + fMin, 8), (Float.floatToRawIntBits(f29 - fMin) << 32) | (Float.floatToRawIntBits(f30) & 4294967295L), (Float.floatToRawIntBits(f31) & 4294967295L) | (Float.floatToRawIntBits((((i19 * f4) + f10) - f29) + f31) << 32), (Float.floatToRawIntBits(fMin) & 4294967295L) | (Float.floatToRawIntBits(fMin) << 32), 0.0f, null, 240);
                            n92Var = n92Var3;
                        } else {
                            iArr2 = iArr3;
                            f5 = f4;
                            f6 = fMin;
                            j6 = j5;
                            f7 = f3;
                            y73Var2 = y73Var3;
                            j7 = jZ;
                            i12 = i19;
                            i13 = i20;
                        }
                        ps3 ps3VarM0 = rt.M0(iArr2);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = ps3VarM0.iterator();
                        while (true) {
                            os3 os3Var = (os3) it;
                            if (!os3Var.Z) {
                                break;
                            }
                            Object next = os3Var.next();
                            int iIntValue3 = ((Number) next).intValue();
                            int i21 = iArr2[iIntValue3];
                            if (i21 > 0 && ((i14 = y73Var2.b) <= 0 || i21 != i14 || iIntValue3 > i12 || i13 > iIntValue3)) {
                                arrayList2.add(next);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
                        int size = arrayList2.size();
                        int i22 = 0;
                        while (i22 < size) {
                            Object obj2 = arrayList2.get(i22);
                            i22++;
                            int iIntValue4 = ((Number) obj2).intValue();
                            arrayList3.add(new g76(Integer.valueOf(iIntValue4), Integer.valueOf(iArr2[iIntValue4])));
                        }
                        int size2 = arrayList3.size();
                        int i23 = 0;
                        while (i23 < size2) {
                            int i24 = i23 + 1;
                            g76 g76Var = (g76) arrayList3.get(i23);
                            int iIntValue5 = ((Number) g76Var.X).intValue();
                            int iIntValue6 = ((Number) g76Var.Y).intValue() - i11;
                            if (iIntValue6 < 0 || iIntValue6 >= 5) {
                                i23 = i24;
                                j6 = j6;
                            } else {
                                n92 n92Var4 = n92Var;
                                n92.R0(n92Var4, new t57(r55.Z(new p81(j7), new p81(j6)), null, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (r3 >> 32)) - (0.3f * f6)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (r3 & 4294967295L)) - (f6 * 0.35f)) & 4294967295L), f6 * 1.2f), f6, (Float.floatToRawIntBits((iIntValue5 * f5) + f10) << 32) | (Float.floatToRawIntBits(((iIntValue6 + 0.5f) * f7) + f2) & 4294967295L), 0.0f, 120);
                                n92Var = n92Var4;
                                i23 = i24;
                            }
                        }
                        float f32 = f2 * 0.5f;
                        float f33 = f2 * 0.24f;
                        float f34 = f5 * 0.3f;
                        float f35 = f33 > f34 ? f34 : f33;
                        float f36 = f23 * 1.4f;
                        bq8 bq8Var2 = new bq8(f36, 0.0f, 1, 0, null, 26);
                        float f37 = f36;
                        long jC2 = p81.c(j4, p81.d(j4) * 0.8f);
                        int i25 = 0;
                        while (i25 < 6) {
                            float f38 = (i25 * f5) + f10;
                            int i26 = iArr2[i25];
                            if (i26 == -1) {
                                float f39 = f35;
                                bq8Var = bq8Var2;
                                long j15 = jC2;
                                float f40 = f38 - f39;
                                float f41 = f32 - f39;
                                float f42 = f38 + f39;
                                float f43 = f32 + f39;
                                n92 n92Var5 = n92Var;
                                f8 = f37;
                                n92.b1(n92Var5, j15, (Float.floatToRawIntBits(f40) << 32) | (Float.floatToRawIntBits(f41) & 4294967295L), (Float.floatToRawIntBits(f42) << 32) | (Float.floatToRawIntBits(f43) & 4294967295L), f8, 1, null, 480);
                                f9 = f39;
                                n92.b1(n92Var5, j15, (Float.floatToRawIntBits(f40) << 32) | (Float.floatToRawIntBits(f43) & 4294967295L), (Float.floatToRawIntBits(f42) << 32) | (Float.floatToRawIntBits(f41) & 4294967295L), f8, 1, null, 480);
                                j8 = j15;
                                n92Var = n92Var5;
                            } else if (i26 != 0) {
                                f9 = f35;
                                bq8Var = bq8Var2;
                                j8 = jC2;
                                f8 = f37;
                            } else {
                                long jFloatToRawIntBits = (Float.floatToRawIntBits(f38) << 32) | (Float.floatToRawIntBits(f32) & 4294967295L);
                                n92 n92Var6 = n92Var;
                                long j16 = jC2;
                                bq8 bq8Var3 = bq8Var2;
                                n92.X0(n92Var6, j16, f35, jFloatToRawIntBits, 0.0f, bq8Var3, 0, 104);
                                bq8Var = bq8Var3;
                                j8 = j16;
                                n92Var = n92Var6;
                                f8 = f37;
                                f9 = f35;
                            }
                            i25++;
                            jC2 = j8;
                            f37 = f8;
                            bq8Var2 = bq8Var;
                            f35 = f9;
                        }
                        return dj9.a;
                    }
                };
                b33Var.k0(h13Var);
                objP = h13Var;
            }
            l80.a(ll5Var, (h13) objP, b33Var, (i4 >> 9) & 14);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nz0(y73Var, j2, j3, ll5Var, i2, (byte) 1);
        }
    }

    public static int h0(h90 h90Var, int[] iArr, int i2, int i3, int i4, int i5, int[] iArr2, int i6, int i7, int[] iArr3, int i8, int i9, int[] iArr4, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int[] iArr5 = iArr2;
        int i15 = h90Var.e;
        boolean z2 = i5 == 1;
        int iH = sd0.H(i3, i5);
        if (i3 == 1) {
            i0(h90Var, iArr, i2, null, 0, iArr3, i8);
            return 1;
        }
        int i16 = i15 > 0 ? i15 : 0;
        if (iArr4 == null || iArr5 == null || (i16 == 0 && (((iH & 1) != 0 || i15 >= 0) && i5 <= 1))) {
            i12 = i6;
        } else {
            i12 = i10;
            System.arraycopy(iArr5, i6, iArr4, i12, i3);
            iArr5 = iArr4;
        }
        int i17 = i11;
        for (int i18 = 0; i18 < i16; i18++) {
            if (iArr5 != null) {
                b0(iArr5, i12, i3 >> i18, 1 << i18);
            }
            int i19 = i17 & 15;
            int i20 = i17 >> 4;
            if (i19 < 0) {
                System.out.println("e");
            }
            if (i20 < 0) {
                System.out.println("e");
            }
            byte[] bArr = a;
            i17 = (bArr[i20] << 2) | bArr[i19];
        }
        int i21 = i5 >> i16;
        int i22 = i17;
        int i23 = iH << i16;
        int i24 = 0;
        for (int i25 = i15; (i23 & 1) == 0 && i25 < 0; i25++) {
            if (iArr5 != null) {
                b0(iArr5, i12, i23, i21);
            }
            i22 |= i22 << i21;
            i21 <<= 1;
            i23 >>= 1;
            i24++;
        }
        if (i21 > 1 && iArr5 != null) {
            int i26 = i23 >> i16;
            int i27 = i21 << i16;
            int i28 = i26 * i27;
            int[] iArr6 = new int[i28];
            sd0.s(i27 > 0);
            if (z2) {
                int i29 = i27 - 2;
                for (int i30 = 0; i30 < i27; i30++) {
                    for (int i31 = 0; i31 < i26; i31++) {
                        iArr6[(jv0.b[i29 + i30] * i26) + i31] = iArr5[fo0.e(i31, i27, i30, i12)];
                    }
                }
            } else {
                for (int i32 = 0; i32 < i27; i32++) {
                    for (int i33 = 0; i33 < i26; i33++) {
                        iArr6[(i32 * i26) + i33] = iArr5[fo0.e(i33, i27, i32, i12)];
                    }
                }
            }
            System.arraycopy(iArr6, 0, iArr5, i12, i28);
        }
        int i34 = i24;
        int iJ0 = j0(h90Var, iArr, i2, i3, i4, i21, iArr5, i12, i7, i9, i22);
        if (i21 > 1) {
            int i35 = i23 >> i16;
            int i36 = i21 << i16;
            int i37 = i35 * i36;
            int[] iArr7 = new int[i37];
            if (z2) {
                int i38 = i36 - 2;
                for (int i39 = 0; i39 < i36; i39++) {
                    int i40 = 0;
                    while (i40 < i35) {
                        iArr7[(i40 * i36) + i39] = iArr[fo0.e(jv0.b[i38 + i39], i35, i40, i2)];
                        i40++;
                        iJ0 = iJ0;
                    }
                }
                i13 = iJ0;
            } else {
                i13 = iJ0;
                for (int i41 = 0; i41 < i36; i41++) {
                    for (int i42 = 0; i42 < i35; i42++) {
                        iArr7[(i42 * i36) + i41] = iArr[fo0.e(i41, i35, i42, i2)];
                    }
                }
            }
            i14 = 0;
            System.arraycopy(iArr7, 0, iArr, i2, i37);
        } else {
            i13 = iJ0;
            i14 = 0;
        }
        int i43 = i14;
        int i44 = i21;
        int i45 = i13;
        while (i43 < i34) {
            i44 >>= 1;
            i23 <<= 1;
            b0(iArr, i2, i23, i44);
            i43++;
            i45 |= i45 >> i44;
        }
        int i46 = i14;
        int i47 = i45;
        while (i46 < i16) {
            short s2 = b[i47];
            b0(iArr, i2, i3 >> i46, 1 << i46);
            i46++;
            i47 = s2;
        }
        int i48 = i44 << i16;
        if (iArr3 != null) {
            int iG = sd0.G((int) (i3 << 22));
            for (int i49 = i14; i49 < i3; i49++) {
                iArr3[i8 + i49] = sd0.n(iG, iArr[i2 + i49]);
            }
        }
        return ((1 << i48) - 1) & i47;
    }

    public static final void i(oe0 oe0Var, f13 f13Var, lf1 lf1Var, int i2) {
        int i3;
        byte b2;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1521214334);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(oe0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            nb0 nb0Var = t.l0;
            il5 il5Var = il5.b;
            ll5 ll5VarZ = eh9.Z(bi1.h(rr5.B(l68.m(rr5.j0(bi1.O(oe0Var.a(il5Var, nb0Var), bi1.m), 0.0f, 72.0f, 16.0f, 0.0f, 9), 40.0f), hk7.a), p81.c(-72057594037927936L, 0.42f), oz.z), false, null, null, f13Var, 15);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarZ);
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
            hl3 hl3Var = cd4.a;
            b2 = 1;
            fi3.a(cd4.d(), un9.i(R.string.playlists_cover_edit, b33Var), l68.m(il5Var, 20.0f), -4294967296L, b33Var, 3456, 0);
            b33Var.q(true);
        } else {
            b2 = 1;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rd4(oe0Var, f13Var, i2, b2);
        }
    }

    public static void i0(h90 h90Var, int[] iArr, int i2, int[] iArr2, int i3, int[] iArr3, int i4) {
        int iB;
        yf2 yf2Var = h90Var.f;
        int i5 = iArr2 != null ? 1 : 0;
        int[] iArr4 = iArr;
        int i6 = i2;
        int i7 = 0;
        while (true) {
            if (h90Var.g >= 8) {
                iB = yf2Var.b(1);
                h90Var.g -= 8;
            } else {
                iB = 0;
            }
            iArr4[i6] = iB != 0 ? -16384 : 16384;
            i7++;
            if (i7 >= i5 + 1) {
                break;
            }
            iArr4 = iArr2;
            i6 = i3;
        }
        if (iArr3 != null) {
            iArr3[i4] = iArr[i2] >> 4;
        }
    }

    public static final void j(zf2 zf2Var, String str, ny3 ny3Var, f13 f13Var, x46 x46Var, wp7 wp7Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var;
        th6 th6Var;
        fc5 fc5VarC;
        zf2Var.getClass();
        ny3Var.getClass();
        f13Var.getClass();
        x46Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-250464872);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var2.g(zf2Var) : b33Var2.i(zf2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var2.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? b33Var2.g(ny3Var) : b33Var2.i(ny3Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var2.i(f13Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var2.g(x46Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= (262144 & i2) == 0 ? b33Var2.g(wp7Var) : b33Var2.i(wp7Var) ? 131072 : 65536;
        }
        int i4 = i3;
        if (b33Var2.S(i4 & 1, (74899 & i4) != 74898)) {
            bq bqVarD = y76.D((Context) b33Var2.k(ch.b));
            String strConcat = "episodes:".concat(str);
            boolean zI = ((i4 & 112) == 32) | b33Var2.i(bqVarD);
            Object objP = b33Var2.P();
            Object obj = kf1.a;
            if (zI || objP == obj) {
                objP = new hc(bqVarD, str, (byte) 9);
                b33Var2.k0(objP);
            }
            f5a f5aVar = (f5a) zf2Var.a((h13) objP, strConcat);
            b66 b66VarU = a66.u(wp7Var, ny3Var, null, b33Var2, ((i4 >> 15) & 14) | 8 | ((i4 >> 3) & 112), 4);
            String str2 = (wp7Var == null || (th6Var = wp7Var.b) == null || (fc5VarC = th6Var.c()) == null) ? null : fc5VarC.a;
            ll5 ll5VarH = bi1.h(l68.c, ((k76) b33Var2.k(i89.a)).a, oz.z);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarH);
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
            r55.n(un9.i(str.equals("SE") ? R.string.podcasts_saved_episodes : R.string.podcasts_new_episodes, b33Var2), f13Var, false, null, null, b33Var2, (i4 >> 6) & 112);
            e5a e5aVarA = f5aVar.a();
            boolean zI2 = b33Var2.i(f5aVar);
            Object objP2 = b33Var2.P();
            if (zI2 || objP2 == obj) {
                objP2 = new r8(f5aVar, (byte) 5);
                b33Var2.k0(objP2);
            }
            b33Var = b33Var2;
            r55.v(e5aVarA, (f13) objP2, null, rw.Y(1726124072, new mu(x46Var, str, ny3Var, str2, b66VarU), b33Var2), b33Var, 3072, 4);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new en((Object) zf2Var, (Object) str, (Object) ny3Var, (w13) f13Var, (Object) x46Var, (Object) wp7Var, i2, (byte) 7);
        }
    }

    public static int j0(h90 h90Var, int[] iArr, int i2, int i3, int i4, int i5, int[] iArr2, int i6, int i7, int i8, int i9) {
        int i10;
        char c2;
        long j2;
        long j3;
        int i11;
        iv0 iv0Var = h90Var.a;
        int i12 = h90Var.b;
        int i13 = h90Var.d;
        yf2 yf2Var = h90Var.f;
        c17 c17Var = iv0Var.m;
        short[] sArr = c17Var.b;
        int i14 = i7 + 1;
        short s2 = c17Var.a[(iv0Var.b * i14) + i12];
        char c3 = 65535;
        if (i7 != -1 && i4 > sArr[s2 + sArr[s2]] + 12 && i3 > 2) {
            i90 i90Var = new i90();
            int i15 = i3 >> 1;
            int i16 = i2 + i15;
            int i17 = i7 - 1;
            int i18 = i5 == 1 ? (i9 & 1) | (i9 << 1) : i9;
            int i19 = (i5 + 1) >> 1;
            bz bzVar = new bz(i4);
            bz bzVar2 = new bz(i18);
            K(h90Var, i90Var, iArr, i2, iArr, i16, i15, bzVar, i19, i5, i17, 0, bzVar2);
            int i20 = bzVar.a;
            int i21 = bzVar2.a;
            int i22 = i90Var.b;
            int i23 = i90Var.c;
            int i24 = i90Var.d;
            int i25 = i90Var.e;
            int i26 = i90Var.f;
            if (i5 > 1 && (i25 & 16383) != 0) {
                if (i25 > 8192) {
                    i24 -= i24 >> (4 - i17);
                } else {
                    i24 += (i15 << 3) >> (5 - i17);
                    if (i24 > 0) {
                        i24 = 0;
                    }
                }
            }
            int i27 = (i20 - i24) / 2;
            if (i20 < i27) {
                i27 = i20;
            }
            if (i27 < 0) {
                i27 = 0;
            }
            int i28 = i20 - i27;
            int i29 = h90Var.g - i26;
            h90Var.g = i29;
            int i30 = iArr2 != null ? i6 + i15 : 0;
            if (i27 < i28) {
                int i31 = i27;
                int iJ0 = j0(h90Var, iArr, i16, i15, i28, i19, iArr2, i30, i17, sd0.m(i8, i23), i21 >> i19) << (i5 >> 1);
                int i32 = i28 - (i29 - h90Var.g);
                return j0(h90Var, iArr, i2, i15, (i32 <= 24 || i25 == 16384) ? i31 : (i32 - 24) + i31, i19, iArr2, i6, i17, sd0.m(i8, i22), i21) | iJ0;
            }
            int i33 = i27;
            int iJ02 = j0(h90Var, iArr, i2, i15, i33, i19, iArr2, i6, i17, sd0.m(i8, i22), i21);
            int i34 = i33 - (i29 - h90Var.g);
            if (i34 > 24 && i25 != 0) {
                i28 += i34 - 24;
            }
            return iJ02 | (j0(h90Var, iArr, i16, i15, i28, i19, iArr2, i30, i17, sd0.m(i8, i23), i21 >> i19) << (i5 >> 1));
        }
        int i35 = i4 - 1;
        int i36 = 0;
        int i37 = 0;
        int i38 = sArr[s2];
        while (i37 < 6) {
            int i39 = ((i36 + (i38 == true ? 1 : 0)) + 1) >> 1;
            if (sArr[s2 + i39] >= i35) {
                i38 = i39;
            } else {
                i36 = i39;
            }
            i37++;
            i38 = i38;
        }
        int i40 = i35 - (i36 == 0 ? (short) -1 : sArr[s2 + i36]);
        int i41 = sArr[s2 + (i38 == true ? 1 : 0)] - i35;
        int i42 = i38;
        if (i40 <= i41) {
            i42 = i36;
        }
        if (i42 == 0) {
            i10 = 0;
        } else {
            c17 c17Var2 = iv0Var.m;
            i10 = c17Var2.b[c17Var2.a[(i14 * iv0Var.b) + i12] + i42] + 1;
        }
        h90Var.g -= i10;
        int i43 = i42;
        while (true) {
            int i44 = h90Var.g;
            if (i44 >= 0 || i43 <= 0) {
                break;
            }
            int i45 = i44 + i10;
            h90Var.g = i45;
            int i46 = i43 - 1;
            if (i46 == 0) {
                i10 = 0;
            } else {
                c17 c17Var3 = iv0Var.m;
                i10 = c17Var3.b[c17Var3.a[(i14 * iv0Var.b) + i12] + i46] + 1;
            }
            h90Var.g = i45 - i10;
            i43 = i46;
        }
        if (i43 == 0) {
            int i47 = (1 << i5) - 1;
            int i48 = i9 & i47;
            if (i48 == 0) {
                Arrays.fill(iArr, i2, i2 + i3, 0);
                return 0;
            }
            if (iArr2 == null) {
                for (int i49 = 0; i49 < i3; i49++) {
                    int i50 = (h90Var.h * 1664525) + 1013904223;
                    h90Var.h = i50;
                    iArr[i2 + i49] = i50 >> 20;
                }
            } else {
                for (int i51 = 0; i51 < i3; i51++) {
                    int i52 = (h90Var.h * 1664525) + 1013904223;
                    h90Var.h = i52;
                    iArr[i2 + i51] = iArr2[i6 + i51] + ((i52 & 32768) != 0 ? 4 : -4);
                }
                i47 = i48;
            }
            y06.d0(iArr, i2, i3, i8);
            return i47;
        }
        int i53 = i43;
        if (i43 >= 8) {
            i53 = ((i43 & 7) + 8) << ((i43 >> 3) - 1);
        }
        int i54 = i53;
        int[] iArr3 = new int[i3];
        sd0.r("alg_unquant() needs at least one pulse", i54 > 0);
        sd0.r("alg_unquant() needs at least two dimensions", i3 > 1);
        long jG = yf2Var.g(k75.c(i3, i54 + 1) + k75.c(i3, i54));
        int[] iArr4 = k75.b;
        sd0.s(i54 > 0);
        sd0.s(i3 > 1);
        int i55 = i3;
        int i56 = i54;
        int i57 = 0;
        int i58 = 0;
        for (int i59 = 2; i55 > i59; i59 = 2) {
            if (i56 >= i55) {
                int i60 = iArr4[i55];
                long[] jArr = jv0.j;
                int i61 = i60 + i56;
                long j4 = jArr[i61 + 1];
                c2 = c3;
                int i62 = 0 - (jG >= j4 ? 1 : 0);
                long jB = jG - sd0.b(j4 & i62);
                long j5 = jArr[i60 + i55];
                if (j5 > jB) {
                    sd0.s(j4 > j5);
                    i11 = i55;
                    do {
                        i11--;
                        j3 = jv0.j[iArr4[i11] + i55];
                    } while (j3 > jB);
                } else {
                    j3 = jArr[i61];
                    int i63 = i56;
                    while (j3 > jB) {
                        i63--;
                        j3 = jv0.j[i60 + i63];
                    }
                    i11 = i63;
                }
                jG = jB - j3;
                short s3 = (short) (((i56 - i11) + i62) ^ i62);
                iArr3[i57] = s3;
                i58 = (s3 * s3) + i58;
                i56 = i11;
                i57++;
            } else {
                long j6 = jG;
                c2 = c3;
                long[] jArr2 = jv0.j;
                long j7 = jArr2[iArr4[i56] + i55];
                long j8 = jArr2[iArr4[i56 + 1] + i55];
                if (j7 > j6 || j6 >= j8) {
                    int i64 = 0 - (j6 >= j8 ? 1 : 0);
                    long jB2 = j6 - sd0.b(j8 & i64);
                    int i65 = i56;
                    do {
                        i65--;
                        j2 = jv0.j[iArr4[i65] + i55];
                    } while (j2 > jB2);
                    short s4 = (short) (i64 ^ ((i56 - i65) + i64));
                    iArr3[i57] = s4;
                    i58 = (s4 * s4) + i58;
                    i57++;
                    i56 = i65;
                    jG = jB2 - j2;
                } else {
                    jG = j6 - j7;
                    iArr3[i57] = 0;
                    i57++;
                }
            }
            i55--;
            c3 = c2;
        }
        long j9 = jG;
        long j10 = (i56 * 2) + 1;
        int i66 = 0 - (j9 >= j10 ? 1 : 0);
        long jB3 = j9 - sd0.b(j10 & i66);
        int i67 = (int) ((jB3 + 1) >> 1);
        if (i67 != 0) {
            jB3 -= (i67 * 2) - 1;
        }
        short s5 = (short) (i66 ^ ((i56 - i67) + i66));
        iArr3[i57] = s5;
        int i68 = -((int) jB3);
        short s6 = (short) (i68 ^ (i67 + i68));
        iArr3[i57 + 1] = s6;
        int i69 = (s6 * s6) + (s5 * s5) + i58;
        int i70 = 1;
        int iC = sd0.C(i69) >> 1;
        int iM = sd0.m(sd0.F(sd0.w(i69, (iC - 7) * 2)), i8);
        int i71 = 0;
        while (true) {
            iArr[i2 + i71] = (short) sd0.t(iArr3[i71] * iM, iC + 1);
            i71 += i70;
            if (i71 >= i3) {
                break;
            }
            i13 = i13;
            i70 = 1;
        }
        y06.N(iArr, i2, i3, -1, i5, i54, i13);
        if (i5 <= i70) {
            return i70;
        }
        int iH = sd0.H(i3, i5);
        int i72 = 0;
        int i73 = 0;
        while (true) {
            int i74 = 0;
            int i75 = 0;
            while (true) {
                i75 |= iArr3[(i72 * iH) + i74];
                i74 += i70;
                if (i74 >= iH) {
                    break;
                }
                i70 = 1;
            }
            i73 |= (i75 != 0 ? 1 : 0) << i72;
            i72++;
            if (i72 >= i5) {
                return i73;
            }
            i70 = 1;
        }
    }

    public static final void k(bq bqVar, String str, List list, boolean z2, f13 f13Var, lf1 lf1Var, int i2) {
        int i3;
        bqVar.getClass();
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1886627105);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var.g(bqVar) : b33Var.i(bqVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? b33Var.g(list) : b33Var.i(list) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.h(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.i(f13Var) ? 16384 : 8192;
        }
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            f72.b(bqVar, str, list, z2, f13Var, b33Var, (i3 & 57344) | (i3 & 14) | 8 | (i3 & 112) | (i3 & 896) | (i3 & 7168));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v80(bqVar, str, list, z2, f13Var, i2, (byte) 0);
        }
    }

    public static final String k0(Resources resources, int i2, int i3) throws Resources.NotFoundException {
        String quantityString = resources.getQuantityString(i2, i3, Integer.valueOf(i3));
        quantityString.getClass();
        return quantityString;
    }

    public static final void l(String str, boolean z2, h13 h13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(354554852);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.h(z2) ? 32 : 16) | (b33Var.i(h13Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            il5 il5Var = il5.b;
            ll5 ll5VarE = cw3.e(l68.j(l68.f(il5Var, 1.0f), 52.0f, 0.0f, 2), aq5Var, b33Var, 54);
            zi7 zi7Var = new zi7(2);
            boolean z3 = ((i3 & 896) == 256) | ((i3 & 112) == 32);
            Object objP2 = b33Var.P();
            if (z3 || objP2 == zh0Var) {
                objP2 = new z10(h13Var, z2, (byte) 0);
                b33Var.k0(objP2);
            }
            ll5 ll5VarG0 = rr5.g0(eh9.Y(ll5VarE, aq5Var, null, false, null, zi7Var, (f13) objP2, 12), 16.0f, 8.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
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
            z69.b(str, new e84(1.0f, true), ((k76) b33Var.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, i3 & 14, 0, 131064);
            b33Var = b33Var;
            d6.j(b33Var, l68.o(il5Var, 12.0f));
            rw.c(z2, h13Var, false, null, b33Var, (i3 >> 3) & 126, 12);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new a20(str, z2, h13Var, i2, (byte) 0);
        }
    }

    public static final List l0(ArrayList arrayList, jd8 jd8Var, boolean z2, boolean z3, h13 h13Var) {
        Comparator iuVar;
        jd8Var.getClass();
        int iOrdinal = jd8Var.ordinal();
        if (iOrdinal != 0) {
            byte b2 = 5;
            if (iOrdinal == 1) {
                iuVar = new vj6(b2);
            } else if (iOrdinal == 2) {
                Comparator vj6Var = new vj6((byte) 6);
                if (z3) {
                    vj6Var = new cd1(vj6Var, new dd1(new hs7((byte) 25), (byte) 7));
                }
                iuVar = new cd1(vj6Var, new dd1(new hs7((byte) 26), (byte) 8));
            } else {
                if (iOrdinal != 3) {
                    k91.d();
                    return null;
                }
                iuVar = new sp7(b2);
            }
        } else {
            iuVar = new iu(h13Var, (byte) 21);
        }
        if (z2) {
            iuVar = iuVar.reversed();
        }
        iuVar.getClass();
        return i81.k1(arrayList, iuVar);
    }

    public static final void m(bq bqVar, lf1 lf1Var, int i2) {
        String strJ;
        ce1 ce1Var;
        boolean z2;
        bqVar.getClass();
        aj0 aj0Var = bqVar.e;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(432228099);
        int i3 = i2 | (b33Var.i(bqVar) ? 4 : 2);
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            zq5 zq5VarN = m52.n(k5a.c, b33Var);
            zq5 zq5VarN2 = m52.n(fb3.c, b33Var);
            pj8 pj8VarV1 = aj0Var.v1(vh5.a, b33Var, 0);
            pj8 pj8VarV12 = aj0Var.v1(vh5.c, b33Var, 0);
            boolean z3 = ((j5a) zq5VarN.getValue()) != null;
            boolean z4 = ((bb3) zq5VarN2.getValue()) instanceof ab3;
            aj0 aj0Var2 = bqVar.e;
            du6 du6Var = l7.c;
            e86 e86Var = di3.a;
            am7.m(aj0Var2, du6Var, R.string.account_merge_history, null, wl1.f(null, "history"), z3, false, null, false, null, b33Var, 0, 8104);
            if (!z3) {
                strJ = um2.h(b33Var, -1240606089, R.string.account_merge_sign_in_first, b33Var, false);
            } else if (z4) {
                strJ = um2.h(b33Var, -1240603663, R.string.account_merge_running, b33Var, false);
            } else if (((bb3) zq5VarN2.getValue()) instanceof za3) {
                strJ = um2.h(b33Var, -1240600496, R.string.account_merge_paused, b33Var, false);
            } else if (((bb3) zq5VarN2.getValue()) instanceof xa3) {
                strJ = um2.h(b33Var, -1240597360, R.string.account_merge_failed, b33Var, false);
            } else if (((Number) pj8VarV1.getValue()).longValue() <= 0) {
                strJ = um2.h(b33Var, -1240594865, R.string.account_merge_never, b33Var, false);
            } else {
                b33Var.b0(-1240592671);
                String str = new SimpleDateFormat("d MMM", Locale.getDefault()).format(new Date(((Number) pj8VarV1.getValue()).longValue()));
                str.getClass();
                strJ = un9.j(R.string.account_merge_last, new Object[]{str, Integer.valueOf(((Number) pj8VarV12.getValue()).intValue())}, b33Var);
                b33Var.q(false);
            }
            String str2 = strJ;
            String strI = un9.i(R.string.account_merge_now, b33Var);
            hl3 hl3VarF = wl1.f(null, "sync");
            if (!z3 || z4) {
                ce1Var = null;
                z2 = false;
            } else {
                ce1Var = null;
                z2 = true;
            }
            boolean z5 = (i3 & 14) == 4 || b33Var.i(bqVar);
            Object objP = b33Var.P();
            if (z5 || objP == kf1.a) {
                objP = new p8(bqVar, b2);
                b33Var.k0(objP);
            }
            am7.i(strI, str2, hl3VarF, z2, (f13) objP, null, z4 ? l80.j : ce1Var, null, 0, 0, 0L, false, null, b33Var, 0, 0, 65376);
            b33Var = b33Var;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y6(bqVar, i2, (byte) 1);
        }
    }

    public static final ll5 m0(ll5 ll5Var, ka4 ka4Var, h13 h13Var, v59 v59Var, h13 h13Var2) {
        return ll5Var.c(new j49(ka4Var, h13Var, v59Var, h13Var2));
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(final x13 x13Var, final String str, final String str2, final boolean z2, final boolean z3, final f13 f13Var, final f13 f13Var2, final f13 f13Var3, String str3, v13 v13Var, String str4, x13 x13Var2, x13 x13Var3, v13 v13Var2, lf1 lf1Var, final int i2, final int i3, final int i4) {
        int i5;
        String str5;
        String str6;
        boolean z4;
        boolean z5;
        String str7;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        final v13 v13Var3;
        final x13 x13Var4;
        final x13 x13Var5;
        final v13 v13Var4;
        String str8;
        final String str9;
        zb7 zb7VarU;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(301552382);
        if ((i2 & 6) == 0) {
            i5 = (b33Var.i(x13Var) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            str5 = str;
            i5 |= b33Var.g(str5) ? 32 : 16;
        } else {
            str5 = str;
        }
        if ((i2 & 384) == 0) {
            str6 = str2;
            i5 |= b33Var.g(str6) ? 256 : 128;
        } else {
            str6 = str2;
        }
        if ((i2 & 3072) == 0) {
            z4 = z2;
            i5 |= b33Var.h(z4) ? 2048 : 1024;
        } else {
            z4 = z2;
        }
        if ((i2 & 24576) == 0) {
            z5 = z3;
            i5 |= b33Var.h(z5) ? 16384 : 8192;
        } else {
            z5 = z3;
        }
        if ((i2 & 196608) == 0) {
            i5 |= b33Var.i(f13Var) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= b33Var.i(f13Var2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= b33Var.i(f13Var3) ? 8388608 : 4194304;
        }
        int i11 = i4 & 256;
        if (i11 != 0) {
            i5 |= 100663296;
            str7 = str3;
        } else {
            str7 = str3;
            if ((i2 & 100663296) == 0) {
                i5 |= b33Var.g(str7) ? 67108864 : 33554432;
            }
        }
        int i12 = i4 & 512;
        if (i12 != 0) {
            i7 = i5 | 805306368;
        } else {
            if ((i2 & 805306368) == 0) {
                i6 = i5 | (b33Var.i(v13Var) ? 536870912 : 268435456);
            } else {
                i6 = i5;
            }
            i7 = i6;
        }
        int i13 = i4 & 1024;
        if (i13 != 0) {
            i9 = i3 | 6;
            i8 = i13;
        } else {
            i8 = i13;
            i9 = i3 | (b33Var.g(str4) ? 4 : 2);
        }
        int i14 = i4 & 2048;
        if (i14 != 0) {
            i9 |= 48;
            i10 = i14;
        } else if ((i3 & 48) == 0) {
            i10 = i14;
            i9 |= b33Var.i(x13Var2) ? 32 : 16;
        } else {
            i10 = i14;
        }
        int i15 = i9;
        int i16 = i4 & 4096;
        if (i16 == 0) {
            if ((i3 & 384) == 0) {
                i15 |= b33Var.i(x13Var3) ? 256 : 128;
            }
            byte b2 = 0;
            if (b33Var.S(i7 & 1, (i7 & 306783379) == 306783378 || (i15 & 147) != 146)) {
                b33Var.V();
                v13Var3 = v13Var;
                x13Var4 = x13Var2;
                x13Var5 = x13Var3;
                v13Var4 = v13Var2;
                str8 = str7;
                str9 = str4;
            } else {
                ce1 ce1VarY = null;
                if (i11 != 0) {
                    str7 = null;
                }
                v13 v13Var5 = i12 != 0 ? null : v13Var;
                String str10 = i8 != 0 ? null : str4;
                x13 x13Var6 = i10 != 0 ? rw.s : x13Var2;
                x13 x13Var7 = i16 != 0 ? rw.t : x13Var3;
                ce1 ce1Var = rw.u;
                if (x13Var == null) {
                    b33Var.b0(-1523933771);
                } else {
                    b33Var.b0(-1523933770);
                    ce1VarY = rw.Y(-1893737899, new ec8(x13Var, b2), b33Var);
                }
                b33Var.q(false);
                str8 = str7;
                y76.n(str5, str8, null, ce1VarY, x13Var6, rw.Y(-597419979, new z26(v13Var5, str6, str10, z4, z5, f13Var, f13Var2, f13Var3, x13Var7), b33Var), b33Var, ((i7 >> 3) & 14) | 196608 | ((i7 >> 21) & 112) | ((i15 << 9) & 57344), 4);
                v13Var4 = ce1Var;
                x13Var4 = x13Var6;
                v13Var3 = v13Var5;
                str9 = str10;
                x13Var5 = x13Var7;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                final String str11 = str8;
                zb7VarU.d = new v13() { // from class: fc8
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT0 = o42.t0(i2 | 1);
                        int iT02 = o42.t0(i3);
                        dt1.n(x13Var, str, str2, z2, z3, f13Var, f13Var2, f13Var3, str11, v13Var3, str9, x13Var4, x13Var5, v13Var4, (lf1) obj, iT0, iT02, i4);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i15 |= 384;
        byte b22 = 0;
        if (b33Var.S(i7 & 1, (i7 & 306783379) == 306783378 || (i15 & 147) != 146)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static char n0(int i2) throws mx2 {
        if (i2 < 45) {
            return i[i2];
        }
        throw mx2.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        mx8 mx8Var;
        bq bqVar;
        zq5 zq5Var;
        b86 b86Var;
        int i3;
        b86 b86Var2;
        Context context;
        mx8 mx8Var2;
        zq5 zq5Var2;
        zq5 zq5Var3;
        zq5 zq5Var4;
        zq5 zq5Var5;
        zq5 zq5Var6;
        zq5 zq5Var7;
        wp7 wp7Var2;
        b33 b33Var2;
        Context context2;
        zq5 zq5Var8;
        k76 k76Var;
        bq bqVar2;
        int i4;
        boolean z2;
        int i5;
        byte b2;
        boolean z3;
        int i6;
        int i7;
        zh0 zh0Var;
        bq bqVar3;
        zq5 zq5Var9;
        byte b3;
        im1 im1Var;
        b33 b33Var3;
        zq5 zq5Var10;
        wp7 wp7Var3;
        Context context3;
        b33 b33Var4;
        im1 im1Var2;
        zq5 zq5Var11;
        bq bqVar4;
        b33 b33Var5;
        zq5 zq5Var12;
        im1 im1Var3;
        bq bqVar5;
        Object u01Var;
        b33 b33Var6;
        Context context4;
        Object mv3Var;
        im1 im1Var4;
        zq5 zq5Var13;
        zq5 zq5Var14;
        String strJ;
        b33 b33Var7;
        im1 im1Var5;
        zq5 zq5Var15;
        Context context5;
        boolean z4;
        int i8;
        int i9;
        im1 im1Var6;
        byte b4;
        Object[] objArr;
        b33 b33Var8;
        zh0 zh0Var2;
        wp7 wp7Var4 = wp7Var;
        zf2 zf2Var = wp7Var4.g;
        b33 b33Var9 = (b33) lf1Var;
        b33Var9.c0(-1978723917);
        int i10 = i2 | (b33Var9.i(wp7Var4) ? 4 : 2);
        if (b33Var9.S(i10 & 1, (i10 & 3) != 2)) {
            bq bqVar6 = wp7Var4.a;
            Context context6 = (Context) b33Var9.k(ch.b);
            k76 k76Var2 = (k76) b33Var9.k(i89.a);
            Object objP = b33Var9.P();
            zh0 zh0Var3 = kf1.a;
            if (objP == zh0Var3) {
                objP = mj7.s0(b33Var9);
                b33Var9.k0(objP);
            }
            im1 im1Var7 = (im1) objP;
            Object objP2 = b33Var9.P();
            if (objP2 == zh0Var3) {
                objP2 = new wr4((byte) 11);
                b33Var9.k0(objP2);
            }
            mx8 mx8Var3 = (mx8) zf2Var.a((h13) objP2, "live.tab");
            b86 b86Var3 = mx8Var3.a;
            Object objP3 = b33Var9.P();
            if (objP3 == zh0Var3) {
                objP3 = n62.N(zo4.X);
                b33Var9.k0(objP3);
            }
            zq5 zq5Var16 = (zq5) objP3;
            zq5 zq5VarN = m52.n(fb8.d, b33Var9);
            zq5 zq5VarN2 = m52.n(gs4.c, b33Var9);
            Object objP4 = b33Var9.P();
            if (objP4 == zh0Var3) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var9.k0(objP4);
            }
            zq5 zq5Var17 = (zq5) objP4;
            Object objP5 = b33Var9.P();
            if (objP5 == zh0Var3) {
                objP5 = n62.N(Boolean.FALSE);
                b33Var9.k0(objP5);
            }
            zq5 zq5Var18 = (zq5) objP5;
            Object objP6 = b33Var9.P();
            if (objP6 == zh0Var3) {
                objP6 = n62.N(Boolean.FALSE);
                b33Var9.k0(objP6);
            }
            zq5 zq5Var19 = (zq5) objP6;
            Object objP7 = b33Var9.P();
            if (objP7 == zh0Var3) {
                objP7 = n62.N(Boolean.FALSE);
                b33Var9.k0(objP7);
            }
            zq5 zq5Var20 = (zq5) objP7;
            Object objP8 = b33Var9.P();
            if (objP8 == zh0Var3) {
                objP8 = n62.N(Boolean.FALSE);
                b33Var9.k0(objP8);
            }
            zq5 zq5Var21 = (zq5) objP8;
            Object objP9 = b33Var9.P();
            ek1 ek1Var = null;
            if (objP9 == zh0Var3) {
                objP9 = n62.N(null);
                b33Var9.k0(objP9);
            }
            zq5 zq5Var22 = (zq5) objP9;
            Object objP10 = b33Var9.P();
            if (objP10 == zh0Var3) {
                objP10 = n62.N(null);
                b33Var9.k0(objP10);
            }
            zq5 zq5Var23 = (zq5) objP10;
            boolean zI = b33Var9.i(context6) | b33Var9.i(bqVar6);
            Object objP11 = b33Var9.P();
            if (zI || objP11 == zh0Var3) {
                mx8Var = mx8Var3;
                objP11 = new v50(context6, bqVar6, zq5Var16, ek1Var, (byte) 1);
                bqVar = bqVar6;
                zq5Var = zq5Var16;
                b33Var9.k0(objP11);
            } else {
                bqVar = bqVar6;
                mx8Var = mx8Var3;
                zq5Var = zq5Var16;
            }
            mj7.W(b33Var9, (v13) objP11, dj9.a);
            Boolean boolL0 = sg0.l0(b33Var9);
            boolean zG = b33Var9.g(boolL0);
            im1 im1Var8 = im1Var7;
            Object objP12 = b33Var9.P();
            if (zG || objP12 == zh0Var3) {
                b86Var = b86Var3;
                objP12 = new f7(boolL0, zq5Var, null, (byte) 1);
                b33Var9.k0(objP12);
            } else {
                b86Var = b86Var3;
            }
            mj7.W(b33Var9, (v13) objP12, boolL0);
            Object objP13 = b33Var9.P();
            if (objP13 == zh0Var3) {
                objP13 = new wr4((byte) 10);
                b33Var9.k0(objP13);
            }
            g06 g06Var = (g06) zf2Var.a((h13) objP13, "live.once");
            zo4 zo4Var = (zo4) zq5Var.getValue();
            int i11 = i10 & 14;
            boolean zI2 = b33Var9.i(g06Var) | (i11 == 4 || b33Var9.i(wp7Var4)) | b33Var9.g(zq5VarN2);
            Object objP14 = b33Var9.P();
            if (zI2 || objP14 == zh0Var3) {
                i3 = i11;
                b86Var2 = b86Var;
                context = context6;
                mx8Var2 = mx8Var;
                c81 c81Var = new c81(g06Var, wp7Var, zq5Var, zq5VarN2, zq5Var23, zq5Var19, (ek1) null);
                zq5Var2 = zq5Var;
                zq5Var3 = zq5VarN2;
                zq5Var4 = zq5Var23;
                wp7Var4 = wp7Var;
                zq5Var5 = zq5Var19;
                b33Var9.k0(c81Var);
                objP14 = c81Var;
            } else {
                i3 = i11;
                zq5Var2 = zq5Var;
                zq5Var3 = zq5VarN2;
                zq5Var5 = zq5Var19;
                mx8Var2 = mx8Var;
                zq5Var4 = zq5Var23;
                b86Var2 = b86Var;
                context = context6;
            }
            mj7.W(b33Var9, (v13) objP14, zo4Var);
            mp2 mp2Var = l68.c;
            ll5 ll5VarH = bi1.h(mp2Var, k76Var2.a, oz.z);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            mx8 mx8Var4 = mx8Var2;
            int iHashCode = Long.hashCode(b33Var9.U);
            sb6 sb6VarM = b33Var9.m();
            ll5 ll5VarB = bi1.B(b33Var9, ll5VarH);
            ff1.l.getClass();
            b33Var9.e0();
            boolean z5 = b33Var9.T;
            zq5 zq5Var24 = zq5Var3;
            do3 do3Var = p74.W0;
            if (z5) {
                b33Var9.l(do3Var);
            } else {
                b33Var9.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var9, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var9, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var9, ne1Var3, numValueOf);
            nl8.y(b33Var9);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var9, ne1Var4, ll5VarB);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var9, 0);
            int iHashCode2 = Long.hashCode(b33Var9.U);
            sb6 sb6VarM2 = b33Var9.m();
            ll5 ll5VarB2 = bi1.B(b33Var9, mp2Var);
            b33Var9.e0();
            if (b33Var9.T) {
                b33Var9.l(do3Var);
            } else {
                b33Var9.n0();
            }
            nl8.B(b33Var9, ne1Var, ka1VarA);
            nl8.B(b33Var9, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var9, ne1Var3, b33Var9);
            nl8.B(b33Var9, ne1Var4, ll5VarB2);
            float fY = sp8.y(b33Var9);
            il5 il5Var = il5.b;
            d6.j(b33Var9, l68.h(il5Var, fY));
            if (((zo4) zq5Var2.getValue()) == zo4.i0) {
                b33Var9.b0(-357448701);
                ll5 ll5VarG0 = rr5.g0(il5Var, 20.0f, 8.0f);
                b85 b85VarC2 = de0.c(nb0Var, false);
                int iHashCode3 = Long.hashCode(b33Var9.U);
                sb6 sb6VarM3 = b33Var9.m();
                ll5 ll5VarB3 = bi1.B(b33Var9, ll5VarG0);
                b33Var9.e0();
                if (b33Var9.T) {
                    b33Var9.l(do3Var);
                } else {
                    b33Var9.n0();
                }
                nl8.B(b33Var9, ne1Var, b85VarC2);
                nl8.B(b33Var9, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var9, ne1Var3, b33Var9);
                nl8.B(b33Var9, ne1Var4, ll5VarB3);
                List listZ = r55.Z(0, 1);
                Integer numValueOf2 = Integer.valueOf(b86Var2.h());
                boolean zG2 = b33Var9.g(mx8Var4);
                Object objP15 = b33Var9.P();
                if (zG2 || objP15 == zh0Var3) {
                    objP15 = new g94(mx8Var4, (byte) 15);
                    b33Var9.k0(objP15);
                }
                context2 = context;
                cv3.b(listZ, numValueOf2, (h13) objP15, null, false, new rf4((byte) 5), b33Var9, 6, 24);
                b33Var9.q(true);
                if (b86Var2.h() == 0) {
                    b33Var9.b0(-357175033);
                    js4 js4Var = (js4) zq5Var24.getValue();
                    Object objP16 = b33Var9.P();
                    if (objP16 == zh0Var3) {
                        objP16 = new aq4(zq5Var5, (byte) 24);
                        b33Var9.k0(objP16);
                    }
                    f13 f13Var = (f13) objP16;
                    Object objP17 = b33Var9.P();
                    if (objP17 == zh0Var3) {
                        objP17 = new aq4(zq5Var20, (byte) 25);
                        b33Var9.k0(objP17);
                    }
                    f13 f13Var2 = (f13) objP17;
                    i4 = i3;
                    boolean z6 = i4 == 4 || b33Var9.i(wp7Var4);
                    Object objP18 = b33Var9.P();
                    if (z6 || objP18 == zh0Var3) {
                        objP18 = new i8(wp7Var4, (byte) 8);
                        b33Var9.k0(objP18);
                    }
                    f13 f13Var3 = (f13) objP18;
                    Object objP19 = b33Var9.P();
                    if (objP19 == zh0Var3) {
                        objP19 = new mq4(zq5Var4, (byte) 5);
                        b33Var9.k0(objP19);
                    }
                    is4 is4Var = js4.Companion;
                    im1Var8 = im1Var8;
                    zq5Var6 = zq5Var5;
                    zq5Var7 = zq5Var4;
                    zq5Var8 = zq5Var20;
                    b2 = 25;
                    z(wp7Var4, js4Var, f13Var, f13Var2, f13Var3, (h13) objP19, b33Var9, ((i10 << 3) & 112) | 1601094);
                    z4 = false;
                    b33Var9.q(false);
                    b33Var2 = b33Var9;
                    k76Var = k76Var2;
                    i5 = 4;
                    bqVar2 = bqVar;
                    zh0Var3 = zh0Var3;
                } else {
                    zq5Var6 = zq5Var5;
                    zq5Var7 = zq5Var4;
                    zq5Var8 = zq5Var20;
                    int i12 = i3;
                    z4 = false;
                    b33Var9.b0(-356772591);
                    sl4 sl4Var = sl4.a;
                    qj8 qj8VarJ = sl4.j("global");
                    Integer num = ((ll4) m52.m(qj8VarJ, qj8VarJ.getValue(), b33Var9, 0, 0).getValue()).c;
                    if (num != null) {
                        b33Var9.b0(-356616940);
                        i8 = i12;
                        objArr = 24;
                        im1Var6 = im1Var8;
                        i9 = 4;
                        k76Var = k76Var2;
                        b4 = 25;
                        zh0Var2 = zh0Var3;
                        z69.b(un9.h(R.plurals.live_online, num.intValue(), new Object[]{num}, b33Var9), rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 0.0f, 0.0f, 4.0f, 7), k76Var2.f, 0L, null, 0L, k39.a(), 0L, 0, false, 0, 0, ((dh9) b33Var9.k(i89.b)).j, b33Var9, 48, 0, 130040);
                        b33Var8 = b33Var9;
                        b33Var8.q(false);
                        zq5Var7 = zq5Var7;
                    } else {
                        k76Var = k76Var2;
                        i8 = i12;
                        i9 = 4;
                        im1Var6 = im1Var8;
                        b4 = 25;
                        objArr = 24;
                        b33Var8 = b33Var9;
                        zh0Var2 = zh0Var3;
                        b33Var8.b0(-356411565);
                        b33Var8.q(false);
                    }
                    float fH = H(wp7Var);
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    b2 = b4;
                    im1Var8 = im1Var6;
                    i4 = i8;
                    i5 = i9;
                    b33 b33Var10 = b33Var8;
                    zh0Var3 = zh0Var2;
                    bq bqVar7 = bqVar;
                    ym4.l(bqVar7, "global", fH, l68.f(new e84(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f), b33Var10, 56);
                    bqVar2 = bqVar7;
                    b33Var2 = b33Var10;
                    b33Var2.q(false);
                }
                b33Var2.q(z4);
                z3 = true;
                wp7Var2 = wp7Var;
                z2 = z4;
            } else {
                zq5Var6 = zq5Var5;
                zq5Var7 = zq5Var4;
                wp7Var2 = wp7Var4;
                b33Var2 = b33Var9;
                context2 = context;
                zq5Var8 = zq5Var20;
                k76Var = k76Var2;
                bqVar2 = bqVar;
                i4 = i3;
                z2 = false;
                i5 = 4;
                b2 = 25;
                if (((zo4) zq5Var2.getValue()) != zo4.Y) {
                    b33Var2.b0(-356221876);
                    ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 48.0f, 0.0f, 0.0f, 13);
                    b85 b85VarC3 = de0.c(t.n0, false);
                    int iHashCode4 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM4 = b33Var2.m();
                    ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarJ0);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var, b85VarC3);
                    nl8.B(b33Var2, ne1Var2, sb6VarM4);
                    fo0.t(iHashCode4, b33Var2, ne1Var3, b33Var2);
                    nl8.B(b33Var2, ne1Var4, ll5VarB4);
                    z2 = false;
                    r55.g(null, b33Var2, 0);
                    z3 = true;
                    b33Var2.q(true);
                    b33Var2.q(false);
                } else {
                    z3 = true;
                    b33Var2.b0(-355999885);
                    b33Var2.q(false);
                }
            }
            b33Var2.q(z3);
            String strI = un9.i(R.string.live_title, b33Var2);
            yq yqVar = wp7Var2.f;
            Object objP20 = b33Var2.P();
            if (objP20 == zh0Var3) {
                objP20 = new bd4((byte) 24);
                b33Var2.k0(objP20);
            }
            b33 b33Var11 = b33Var2;
            bq bqVar8 = bqVar2;
            boolean z7 = z2;
            zq5 zq5Var25 = zq5Var2;
            wp7 wp7Var5 = wp7Var2;
            ce1 ce1VarY = rw.Y(838303566, new sz7(zq5Var25, k76Var, zq5Var17, wp7Var5, zq5Var18, zq5VarN), b33Var11);
            zq5 zq5Var26 = zq5Var7;
            int i13 = i4;
            zh0 zh0Var4 = zh0Var3;
            int i14 = i5;
            im1 im1Var9 = im1Var8;
            sp8.e(strI, yqVar, (f13) objP20, null, null, null, false, false, null, ce1VarY, b33Var11, 3078, 6, 504);
            b33Var11.q(true);
            int iOrdinal = ((zo4) zq5Var25.getValue()).ordinal();
            if (iOrdinal != 1) {
                byte b5 = 6;
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        b33Var11.b0(269824621);
                        b33Var11.q(z7);
                    } else {
                        b33Var11.b0(1117070909);
                        boolean zI3 = b33Var11.i(im1Var9) | b33Var11.i(context2);
                        Object objP21 = b33Var11.P();
                        if (zI3 || objP21 == zh0Var4) {
                            objP21 = new v6(im1Var9, context2, zq5Var25, (byte) 3);
                            b33Var11.k0(objP21);
                        }
                        f13 f13Var4 = (f13) objP21;
                        boolean z8 = (i13 == i14 || b33Var11.i(wp7Var5)) ? true : z7 ? 1 : 0;
                        Object objP22 = b33Var11.P();
                        if (z8 || objP22 == zh0Var4) {
                            objP22 = new u8(wp7Var5, zq5Var25, (byte) 7);
                            b33Var11.k0(objP22);
                        }
                        k02.i(true, f13Var4, (f13) objP22, b33Var11, 6);
                        b33Var11.q(z7);
                    }
                    i6 = i13;
                    i7 = i14;
                    zh0Var = zh0Var4;
                    bqVar3 = bqVar8;
                    zq5Var9 = zq5Var26;
                    b3 = b2;
                    im1Var = im1Var9;
                    b33Var3 = b33Var11;
                    zq5Var10 = zq5Var18;
                } else {
                    b33Var11.b0(1117065021);
                    boolean zI4 = b33Var11.i(im1Var9) | b33Var11.i(context2) | b33Var11.i(bqVar8);
                    Object objP23 = b33Var11.P();
                    if (zI4 || objP23 == zh0Var4) {
                        objP23 = new xs4(im1Var9, context2, bqVar8, zq5Var25);
                        b33Var11.k0(objP23);
                    }
                    f13 f13Var5 = (f13) objP23;
                    Object[] objArr2 = (i13 == i14 || b33Var11.i(wp7Var5)) ? true : z7 ? 1 : 0;
                    Object objP24 = b33Var11.P();
                    if (objArr2 != false || objP24 == zh0Var4) {
                        objP24 = new u8(wp7Var5, zq5Var25, b5);
                        b33Var11.k0(objP24);
                    }
                    f13 f13Var6 = (f13) objP24;
                    im1Var = im1Var9;
                    i7 = i14;
                    zq5Var10 = zq5Var18;
                    zh0Var = zh0Var4;
                    zq5Var9 = zq5Var26;
                    b3 = b2;
                    i6 = i13;
                    c0a.e(bqVar8, rn9.Y, f13Var5, f13Var6, b33Var11, 56);
                    bqVar3 = bqVar8;
                    b33Var3 = b33Var11;
                    b33Var3.q(z7);
                }
            } else {
                i6 = i13;
                i7 = i14;
                zh0Var = zh0Var4;
                bqVar3 = bqVar8;
                zq5Var9 = zq5Var26;
                b3 = b2;
                im1Var = im1Var9;
                b33Var3 = b33Var11;
                zq5Var10 = zq5Var18;
                b33Var3.b0(1117049791);
                boolean zI5 = b33Var3.i(im1Var) | b33Var3.i(context2) | b33Var3.i(bqVar3);
                Object objP25 = b33Var3.P();
                if (zI5 || objP25 == zh0Var) {
                    objP25 = new xs4(im1Var, zq5Var25, context2, bqVar3);
                    b33Var3.k0(objP25);
                }
                f13 f13Var7 = (f13) objP25;
                boolean z9 = (i6 == i7 || b33Var3.i(wp7Var5)) ? true : z7 ? 1 : 0;
                Object objP26 = b33Var3.P();
                if (z9 || objP26 == zh0Var) {
                    objP26 = new u8(wp7Var5, zq5Var25, (byte) 5);
                    b33Var3.k0(objP26);
                }
                sg0.b(f13Var7, (f13) objP26, b33Var3, z7 ? 1 : 0);
                b33Var3.q(z7);
            }
            if (((Boolean) zq5Var10.getValue()).booleanValue()) {
                b33Var3.b0(1117083513);
                Object objP27 = b33Var3.P();
                if (objP27 == zh0Var) {
                    objP27 = new bd4(b3);
                    b33Var3.k0(objP27);
                }
                f13 f13Var8 = (f13) objP27;
                Object objP28 = b33Var3.P();
                if (objP28 == zh0Var) {
                    objP28 = new aq4(zq5Var10, (byte) 28);
                    b33Var3.k0(objP28);
                }
                k02.i(z7, f13Var8, (f13) objP28, b33Var3, 438);
            } else {
                b33Var3.b0(269917807);
            }
            b33Var3.q(z7);
            if (((Boolean) zq5Var6.getValue()).booleanValue()) {
                b33Var3.b0(269961300);
                hb8 hb8Var = (hb8) zq5VarN.getValue();
                String str = hb8Var != null ? hb8Var.b : null;
                if (str == null) {
                    str = "";
                }
                if (rp8.e0(str)) {
                    strJ = um2.h(b33Var3, 1117089878, R.string.live_title, b33Var3, z7);
                } else {
                    b33Var3.b0(1117091208);
                    strJ = un9.j(R.string.live_room_default_name, new Object[]{str}, b33Var3);
                    b33Var3.q(z7);
                }
                String str2 = strJ;
                boolean zBooleanValue = ((Boolean) zq5Var21.getValue()).booleanValue();
                boolean zI6 = b33Var3.i(im1Var) | b33Var3.i(bqVar3) | ((i6 == i7 || b33Var3.i(wp7Var5)) ? true : z7 ? 1 : 0) | b33Var3.i(context2);
                Object objP29 = b33Var3.P();
                if (zI6 || objP29 == zh0Var) {
                    im1 im1Var10 = im1Var;
                    b33Var7 = b33Var3;
                    im1Var5 = im1Var10;
                    bq bqVar9 = bqVar3;
                    Context context7 = context2;
                    zq5 zq5Var27 = zq5Var6;
                    pq4 pq4Var = new pq4(im1Var5, zq5Var21, bqVar9, wp7Var, context7, zq5Var27);
                    zq5Var11 = zq5Var21;
                    wp7Var3 = wp7Var;
                    zq5Var15 = zq5Var27;
                    bqVar3 = bqVar9;
                    context5 = context7;
                    b33Var7.k0(pq4Var);
                    objP29 = pq4Var;
                } else {
                    im1 im1Var11 = im1Var;
                    b33Var7 = b33Var3;
                    im1Var5 = im1Var11;
                    context5 = context2;
                    zq5Var11 = zq5Var21;
                    zq5Var15 = zq5Var6;
                    wp7Var3 = wp7Var5;
                }
                y13 y13Var = (y13) objP29;
                Object objP30 = b33Var7.P();
                if (objP30 == zh0Var) {
                    objP30 = new aq4(zq5Var15, (byte) 21);
                    b33Var7.k0(objP30);
                }
                f13 f13Var9 = (f13) objP30;
                im1Var2 = im1Var5;
                b33 b33Var12 = b33Var7;
                bqVar4 = bqVar3;
                context3 = context5;
                k02.c(str2, zBooleanValue, y13Var, f13Var9, b33Var12, 3072);
                b33Var4 = b33Var12;
                b33Var4.q(z7);
            } else {
                Context context8 = context2;
                wp7Var3 = wp7Var5;
                context3 = context8;
                b33Var4 = b33Var3;
                im1Var2 = im1Var;
                zq5Var11 = zq5Var21;
                bqVar4 = bqVar3;
                b33Var4.b0(270725295);
                b33Var4.q(z7);
            }
            if (((Boolean) zq5Var8.getValue()).booleanValue()) {
                b33Var4.b0(270751149);
                boolean zBooleanValue2 = ((Boolean) zq5Var11.getValue()).booleanValue();
                String str3 = (String) zq5Var22.getValue();
                boolean zI7 = b33Var4.i(im1Var2) | b33Var4.i(bqVar4) | ((i6 == i7 || b33Var4.i(wp7Var3)) ? true : z7 ? 1 : 0) | b33Var4.i(context3);
                Object objP31 = b33Var4.P();
                if (zI7 || objP31 == zh0Var) {
                    context4 = context3;
                    bq bqVar10 = bqVar4;
                    im1Var4 = im1Var2;
                    zq5Var13 = zq5Var22;
                    zq5 zq5Var28 = zq5Var8;
                    mv3Var = new mv3(im1Var4, zq5Var11, zq5Var13, bqVar10, wp7Var, context4, zq5Var28, (byte) 2);
                    bqVar5 = bqVar10;
                    wp7Var3 = wp7Var;
                    zq5Var14 = zq5Var28;
                    b33Var4.k0(mv3Var);
                } else {
                    context4 = context3;
                    mv3Var = objP31;
                    im1Var4 = im1Var2;
                    zq5Var13 = zq5Var22;
                    zq5Var14 = zq5Var8;
                    bqVar5 = bqVar4;
                }
                h13 h13Var = (h13) mv3Var;
                Object objP32 = b33Var4.P();
                if (objP32 == zh0Var) {
                    objP32 = new aq4(zq5Var13, (byte) 22);
                    b33Var4.k0(objP32);
                }
                f13 f13Var10 = (f13) objP32;
                Object objP33 = b33Var4.P();
                if (objP33 == zh0Var) {
                    objP33 = new q71(zq5Var14, zq5Var13, (byte) 13);
                    b33Var4.k0(objP33);
                }
                zq5Var12 = zq5Var14;
                context3 = context4;
                b33 b33Var13 = b33Var4;
                im1Var3 = im1Var4;
                y32.d(zBooleanValue2, str3, h13Var, f13Var10, (f13) objP33, b33Var13, 27648);
                b33Var5 = b33Var13;
                b33Var5.q(z7);
            } else {
                b33Var5 = b33Var4;
                zq5Var12 = zq5Var8;
                im1Var3 = im1Var2;
                bqVar5 = bqVar4;
                b33Var5.b0(271029839);
                b33Var5.q(z7);
            }
            g76 g76Var = (g76) zq5Var9.getValue();
            if (g76Var == null) {
                b33Var5.b0(271055041);
                b33Var5.q(z7);
                b33Var = b33Var5;
                wp7Var4 = wp7Var3;
            } else {
                b33Var5.b0(271055042);
                String str4 = (String) g76Var.X;
                String strN = (String) g76Var.Y;
                if (strN == null) {
                    str4.getClass();
                    strN = str4.length() == 8 ? u06.n(str4.substring(z7 ? 1 : 0, i7), " ", str4.substring(i7)) : str4;
                }
                String strJ2 = un9.j(R.string.live_join_question, new Object[]{strN}, b33Var5);
                String strI2 = un9.i(R.string.live_join_message, b33Var5);
                String strI3 = un9.i(R.string.live_join, b33Var5);
                boolean zI8 = b33Var5.i(im1Var3) | b33Var5.i(bqVar5) | ((i6 == i7 || b33Var5.i(wp7Var3)) ? true : z7 ? 1 : 0) | b33Var5.i(context3) | b33Var5.g(str4);
                Object objP34 = b33Var5.P();
                if (zI8 || objP34 == zh0Var) {
                    wp7 wp7Var6 = wp7Var3;
                    b33Var6 = b33Var5;
                    u01Var = new u01(str4, im1Var3, zq5Var11, bqVar5, wp7Var6, context3, zq5Var12);
                    wp7Var4 = wp7Var6;
                    b33Var6.k0(u01Var);
                } else {
                    b33Var6 = b33Var5;
                    u01Var = objP34;
                    wp7Var4 = wp7Var3;
                }
                f13 f13Var11 = (f13) u01Var;
                Object objP35 = b33Var6.P();
                if (objP35 == zh0Var) {
                    objP35 = new aq4(zq5Var9, (byte) 23);
                    b33Var6.k0(objP35);
                }
                b33 b33Var14 = b33Var6;
                s22.d(strJ2, strI2, f13Var11, (f13) objP35, strI3, null, false, b33Var14, 3072, 224);
                b33Var = b33Var14;
                b33Var.q(z7);
            }
        } else {
            b33Var = b33Var9;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var4, i2, (byte) 27);
        }
    }

    public static final String o0(ek1 ek1Var) {
        Object tg7Var;
        if (ek1Var instanceof q32) {
            return ((q32) ek1Var).toString();
        }
        try {
            tg7Var = ek1Var + '@' + a0(ek1Var);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (ug7.a(tg7Var) != null) {
            tg7Var = ek1Var.getClass().getName() + '@' + a0(ek1Var);
        }
        return (String) tg7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (r13.s(r12, r0) != r8) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e0, code lost:
    
        if (r13 != r8) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object p(Context context, bq bqVar, zq5 zq5Var, fk1 fk1Var) {
        bt4 bt4Var;
        Context context2;
        zq5 zq5Var2;
        Object objB;
        zq5 zq5Var3;
        boolean z2;
        Context context3;
        bq bqVar2;
        hb8 hb8Var;
        Context context4;
        if (fk1Var instanceof bt4) {
            bt4Var = (bt4) fk1Var;
            int i2 = bt4Var.m0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bt4Var.m0 = i2 - Integer.MIN_VALUE;
            } else {
                bt4Var = new bt4(fk1Var);
            }
        }
        Object objE = bt4Var.l0;
        int i3 = bt4Var.m0;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(objE);
            xt4 xt4Var = xt4.a;
            bt4Var.h0 = context;
            bt4Var.i0 = bqVar;
            bt4Var.j0 = zq5Var;
            bt4Var.m0 = 1;
            if (xt4Var.c(context, bt4Var) != jm1Var) {
            }
            return jm1Var;
        }
        if (i3 == 1) {
            zq5Var = bt4Var.j0;
            bqVar = bt4Var.i0;
            context = bt4Var.h0;
            x32.R(objE);
        } else {
            if (i3 == 2) {
                zq5Var2 = bt4Var.j0;
                bqVar = bt4Var.i0;
                context2 = bt4Var.h0;
                x32.R(objE);
                boolean zBooleanValue = ((Boolean) objE).booleanValue();
                fb8 fb8Var = fb8.a;
                bt4Var.h0 = context2;
                bt4Var.i0 = bqVar;
                bt4Var.j0 = zq5Var2;
                bt4Var.k0 = zBooleanValue;
                bt4Var.m0 = 3;
                objB = fb8Var.b(context2, bt4Var);
                if (objB != jm1Var) {
                    bq bqVar3 = bqVar;
                    zq5Var3 = zq5Var2;
                    z2 = zBooleanValue;
                    objE = objB;
                    context3 = context2;
                    bqVar2 = bqVar3;
                    hb8Var = (hb8) objE;
                    if (z2) {
                        u02 u02Var = u02.B0;
                        bt4Var.h0 = context3;
                        bt4Var.i0 = null;
                        bt4Var.j0 = zq5Var3;
                        bt4Var.k0 = z2;
                        bt4Var.m0 = 4;
                    }
                    if (hb8Var != null) {
                    }
                    zq5Var3.setValue(!z2 ? zo4.Y : (str == null || rp8.e0(str)) ? zo4.Z : !((st4) xt4.g.getValue()).a ? zo4.h0 : zo4.i0);
                    return dj9.a;
                }
                return jm1Var;
            }
            if (i3 == 3) {
                z2 = bt4Var.k0;
                zq5Var3 = bt4Var.j0;
                bqVar2 = bt4Var.i0;
                context3 = bt4Var.h0;
                x32.R(objE);
                hb8Var = (hb8) objE;
                if (z2 && hb8Var != null && hb8Var.e == null) {
                    try {
                        u02 u02Var2 = u02.B0;
                        bt4Var.h0 = context3;
                        bt4Var.i0 = null;
                        bt4Var.j0 = zq5Var3;
                        bt4Var.k0 = z2;
                        bt4Var.m0 = 4;
                    } catch (Throwable unused) {
                    }
                }
                if (hb8Var != null) {
                }
                zq5Var3.setValue(!z2 ? zo4.Y : (str == null || rp8.e0(str)) ? zo4.Z : !((st4) xt4.g.getValue()).a ? zo4.h0 : zo4.i0);
                return dj9.a;
            }
            if (i3 != 4) {
                if (i3 != 5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z2 = bt4Var.k0;
                zq5Var3 = bt4Var.j0;
                x32.R(objE);
                hb8Var = (hb8) objE;
                String str = hb8Var != null ? hb8Var.e : null;
                zq5Var3.setValue(!z2 ? zo4.Y : (str == null || rp8.e0(str)) ? zo4.Z : !((st4) xt4.g.getValue()).a ? zo4.h0 : zo4.i0);
                return dj9.a;
            }
            z2 = bt4Var.k0;
            zq5Var3 = bt4Var.j0;
            context4 = bt4Var.h0;
            try {
                x32.R(objE);
            } catch (Throwable unused2) {
            }
            fb8 fb8Var2 = fb8.a;
            bt4Var.h0 = null;
            bt4Var.i0 = null;
            bt4Var.j0 = zq5Var3;
            bt4Var.k0 = z2;
            bt4Var.m0 = 5;
            objE = fb8Var2.b(context4, bt4Var);
        }
        u6 u6Var = u6.a;
        bt4Var.h0 = context;
        bt4Var.i0 = bqVar;
        bt4Var.j0 = zq5Var;
        bt4Var.m0 = 2;
        objE = u6Var.e(context, bt4Var);
        if (objE != jm1Var) {
            zq5 zq5Var4 = zq5Var;
            context2 = context;
            zq5Var2 = zq5Var4;
            boolean zBooleanValue2 = ((Boolean) objE).booleanValue();
            fb8 fb8Var3 = fb8.a;
            bt4Var.h0 = context2;
            bt4Var.i0 = bqVar;
            bt4Var.j0 = zq5Var2;
            bt4Var.k0 = zBooleanValue2;
            bt4Var.m0 = 3;
            objB = fb8Var3.b(context2, bt4Var);
            if (objB != jm1Var) {
            }
        }
        return jm1Var;
        context4 = context3;
        fb8 fb8Var22 = fb8.a;
        bt4Var.h0 = null;
        bt4Var.i0 = null;
        bt4Var.j0 = zq5Var3;
        bt4Var.k0 = z2;
        bt4Var.m0 = 5;
        objE = fb8Var22.b(context4, bt4Var);
    }

    public static final qc7 p0(qc7 qc7Var, x64 x64Var, x64 x64Var2) {
        if (!x64Var.N() || !x64Var2.N()) {
            return qc7.e;
        }
        return n62.k(x64Var2.h0(w02.T(x64Var).R(qc7Var.e())), qc7Var.d());
    }

    public static final void q(zq5 zq5Var, boolean z2) {
        zq5Var.setValue(Boolean.valueOf(z2));
    }

    public static final Object q0(Object obj) {
        mo3 mo3Var = obj instanceof mo3 ? (mo3) obj : null;
        return mo3Var != null ? mo3Var.a : obj;
    }

    public static final void r(zq5 zq5Var, boolean z2) {
        zq5Var.setValue(Boolean.valueOf(z2));
    }

    public static final yi9 r0(ek1 ek1Var, zl1 zl1Var, Object obj) {
        yi9 yi9Var = null;
        if ((ek1Var instanceof km1) && zl1Var.k0(gt0.h0) != null) {
            km1 km1VarE = (km1) ek1Var;
            while (true) {
                if ((km1VarE instanceof r32) || (km1VarE = km1VarE.e()) == null) {
                    break;
                }
                if (km1VarE instanceof yi9) {
                    yi9Var = (yi9) km1VarE;
                    break;
                }
            }
            if (yi9Var != null) {
                yi9Var.w0(zl1Var, obj);
            }
        }
        return yi9Var;
    }

    public static final void s(bq bqVar, f13 f13Var, lf1 lf1Var, int i2) {
        bqVar.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1236722964);
        int i3 = (b33Var.i(bqVar) ? 4 : 2) | i2;
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            ck1 ck1Var = bqVar.b;
            String strI = un9.i(R.string.account_log_out_title, b33Var);
            String strI2 = un9.i(R.string.account_log_out_question, b33Var);
            String strI3 = un9.i(R.string.account_clear, b33Var);
            int i4 = i3 & 14;
            boolean zI = b33Var.i(ck1Var) | (i4 == 4 || b33Var.i(bqVar));
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            Object obj = objP;
            if (zI || objP == zh0Var) {
                n8 n8Var = new n8(ck1Var, bqVar, b);
                b33Var.k0(n8Var);
                obj = n8Var;
            }
            d22 d22Var = new d22(strI3, false, false, (f13) obj, 126);
            String strI4 = un9.i(R.string.account_keep, b33Var);
            int i5 = (b33Var.i(ck1Var) ? 1 : 0) | ((i4 == 4 || b33Var.i(bqVar)) ? (byte) 1 : (byte) 0);
            Object objP2 = b33Var.P();
            Object obj2 = objP2;
            if (i5 != 0 || objP2 == zh0Var) {
                n8 n8Var2 = new n8(ck1Var, bqVar, b2);
                b33Var.k0(n8Var2);
                obj2 = n8Var2;
            }
            s22.a(strI, strI2, r55.Z(d22Var, new d22(strI4, false, false, (f13) obj2, 124)), f13Var, null, false, null, b33Var, 3072, 112);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new o8(bqVar, f13Var, i2);
        }
    }

    public static final ll5 s0(ll5 ll5Var, qm qmVar) {
        return ll5Var.c(new e12(qmVar, w));
    }

    public static final void t(String str, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1909796729);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.g0(l68.j(l68.f(il5.b, 1.0f), 48.0f, 0.0f, 2), 32.0f, 20.0f), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).d, b33Var, (i3 & 14) | 48, 0, 130040);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 14, i2, str);
        }
    }

    public static final ll5 t0(qm qmVar) {
        return new e12(qmVar, v);
    }

    public static final void u(String str, boolean z2, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1144340699);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.h(z2) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            fk7 fk7VarB = hk7.b(14.0f);
            ll5 ll5VarH = l68.h(l68.f(rr5.h0(il5.b, 16.0f, 0.0f, 2), 1.0f), 50.0f);
            boolean z3 = (i3 & 112) == 32;
            Object objP2 = b33Var.P();
            if (z3 || objP2 == zh0Var) {
                objP2 = new x10(b2, z2);
                b33Var.k0(objP2);
            }
            ll5 ll5VarY = eh9.Y(bi1.h(rr5.B(k02.N(yd5.C(ll5VarH, (h13) objP2), aq5Var, 0.0f, 0.0f, b33Var, 48, 6), fk7VarB), k76Var.h, oz.z), aq5Var, null, z2, null, new zi7(0), f13Var, 8);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarY);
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
            z69.b(str, null, k76Var.j, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(i89.b)).k, 0L, hk8.h(17), null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213), b33Var, i3 & 14, 0, 131066);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y10(str, z2, f13Var, i2, (byte) 0);
        }
    }

    public static ByteBuffer u0(String str, List list) {
        int iRemaining = 8;
        for (int i2 = 0; i2 < list.size(); i2++) {
            iRemaining += ((ByteBuffer) list.get(i2)).remaining();
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iRemaining);
        byteBufferAllocate.putInt(iRemaining);
        byteBufferAllocate.put(str.getBytes(StandardCharsets.UTF_8), 0, 4);
        for (int i3 = 0; i3 < list.size(); i3++) {
            byteBufferAllocate.put((ByteBuffer) list.get(i3));
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    public static final void v(kj5 kj5Var, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        String string;
        String string2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1333807935);
        int i3 = i2 | (b33Var.i(kj5Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) b33Var.k(ch.b);
            int size = kj5Var.m.size();
            b33Var.b0(1889177400);
            jk4 jk4VarI = r55.I();
            if (size > 0) {
                b33Var.b0(-21208538);
                jk4VarI.add(new f22(un9.h(R.plurals.migrate_redownload, size, new Object[]{Integer.valueOf(size)}, b33Var), true, false, false, false, f13Var, 60));
            } else {
                b33Var.b0(-657349356);
            }
            b33Var.q(false);
            String strI = un9.i(R.string.library_close, b33Var);
            boolean z2 = size == 0;
            boolean z3 = size > 0;
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new w6((byte) 26);
                b33Var.k0(objP);
            }
            jk4VarI.add(new f22(strI, z2, false, false, z3, (f13) objP, 28));
            jk4 jk4VarA = r55.A(jk4VarI);
            b33Var.q(false);
            ce1 ce1Var = size > 0 ? s55.f : null;
            String strI2 = un9.i(R.string.migrate_done_title, b33Var);
            context.getClass();
            Resources resources = context.getResources();
            jk4 jk4VarI2 = r55.I();
            int i4 = kj5Var.a;
            if (i4 > 0) {
                jk4VarI2.add(k0(resources, R.plurals.migrate_n_playlists, i4));
            }
            int i5 = kj5Var.b;
            if (i5 > 0) {
                jk4VarI2.add(k0(resources, R.plurals.migrate_n_liked, i5));
            }
            int i6 = kj5Var.c;
            if (i6 > 0) {
                jk4VarI2.add(k0(resources, R.plurals.migrate_n_library, i6));
            }
            int i7 = kj5Var.d;
            if (i7 > 0) {
                jk4VarI2.add(k0(resources, R.plurals.migrate_n_history, i7));
            }
            int i8 = kj5Var.e;
            if (i8 > 0) {
                jk4VarI2.add(k0(resources, R.plurals.migrate_r_albums, i8));
            }
            int i9 = kj5Var.f;
            if (i9 > 0) {
                jk4VarI2.add(k0(resources, R.plurals.migrate_r_artists, i9));
            }
            int i10 = kj5Var.g;
            if (i10 > 0) {
                jk4VarI2.add(k0(resources, R.plurals.migrate_r_podcasts, i10));
            }
            int i11 = kj5Var.h;
            if (i11 > 0) {
                jk4VarI2.add(k0(resources, R.plurals.migrate_n_lyrics, i11));
            }
            int i12 = kj5Var.i;
            if (i12 > 0) {
                jk4VarI2.add(k0(resources, R.plurals.migrate_n_searches, i12));
            }
            int i13 = kj5Var.j;
            if (i13 > 0) {
                jk4VarI2.add(k0(resources, R.plurals.migrate_n_recognized, i13));
            }
            jk4 jk4VarA2 = r55.A(jk4VarI2);
            if (jk4VarA2.isEmpty()) {
                string2 = context.getString(R.string.migrate_nothing_new);
                string2.getClass();
            } else {
                if (jk4VarA2.Y == 1) {
                    string = (String) jk4VarA2.get(0);
                } else {
                    string = context.getString(R.string.migrate_list_and, i81.Q0(i81.G0(1, jk4VarA2), ", ", null, null, null, 62), i81.R0(jk4VarA2));
                    string.getClass();
                }
                string2 = context.getString(R.string.migrate_done_text, string);
                string2.getClass();
            }
            w02.c(strI2, string2, jk4VarA, f13Var2, null, false, ce1Var, b33Var, 3072, 112);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((Object) kj5Var, (Object) f13Var, (w13) f13Var2, i2, (byte) 5);
        }
    }

    public static ByteBuffer v0(String str, ByteBuffer byteBuffer) {
        return w0(str.getBytes(StandardCharsets.UTF_8), byteBuffer);
    }

    public static final void w(r10 r10Var, v13 v13Var, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-183517396);
        int i3 = (b33Var.g(r10Var) ? 4 : 2) | i2 | (b33Var.i(f13Var) ? 256 : 128);
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            ArrayList arrayList = new ArrayList();
            dg2 dg2Var = gj5.n0;
            dg2Var.getClass();
            u1 u1Var = new u1(dg2Var, b2);
            while (u1Var.hasNext()) {
                Object next = u1Var.next();
                if (r10Var.a.a((gj5) next) > 0) {
                    arrayList.add(next);
                }
            }
            rw.a(f13Var2, false, rw.Y(-1786923111, new mu((Object) k76Var, (Object) r10Var, (Object) f13Var, (Object) arrayList, (Object) v13Var, (byte) 1), b33Var), b33Var, 3078);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gh4((byte) 1, i2, r10Var, v13Var, f13Var, f13Var2);
        }
    }

    public static ByteBuffer w0(byte[] bArr, ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining() + 8);
        byteBufferAllocate.putInt(byteBuffer.remaining() + 8);
        byteBufferAllocate.put(bArr, 0, 4);
        byteBufferAllocate.put(byteBuffer);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0428 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x042a  */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v9, types: [x2] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void x(zf2 zf2Var, String str, ny3 ny3Var, final h13 h13Var, f13 f13Var, x46 x46Var, wp7 wp7Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var;
        Object arrayList;
        r98 r98Var;
        Object obj;
        String str2;
        wp7 wp7Var2;
        boolean z2;
        ny3 ny3Var2;
        boolean z3;
        boolean zI;
        Object obj2;
        String str3;
        Object obj3;
        boolean z4;
        b33 b33Var2;
        final zm6 zm6Var;
        int i4;
        zm6 zm6Var2;
        wb4 wb4Var;
        byte b2;
        b33 b33Var3;
        ?? r2;
        zq5 zq5Var;
        zq5 zq5Var2;
        th6 th6Var;
        fc5 fc5VarC;
        zf2Var.getClass();
        str.getClass();
        ny3Var.getClass();
        h13Var.getClass();
        f13Var.getClass();
        x46Var.getClass();
        b33 b33Var4 = (b33) lf1Var;
        b33Var4.c0(1178274965);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var4.g(zf2Var) : b33Var4.i(zf2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var4.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? b33Var4.g(ny3Var) : b33Var4.i(ny3Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var4.i(h13Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var4.i(f13Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= b33Var4.g(x46Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= (i2 & 2097152) == 0 ? b33Var4.g(wp7Var) : b33Var4.i(wp7Var) ? 1048576 : 524288;
        }
        if (b33Var4.S(i3 & 1, (599187 & i3) != 599186)) {
            bq bqVarD = y76.D((Context) b33Var4.k(ch.b));
            String strConcat = "podcast:".concat(str);
            boolean zI2 = b33Var4.i(bqVarD) | ((i3 & 112) == 32);
            Object objP = b33Var4.P();
            byte b3 = 8;
            Object obj4 = kf1.a;
            if (zI2 || objP == obj4) {
                objP = new hc(bqVarD, str, b3);
                b33Var4.k0(objP);
            }
            final fn6 fn6Var = (fn6) zf2Var.a((h13) objP, strConcat);
            r98 r98Var2 = fn6Var.e;
            final zq5 zq5VarN = m52.n(fn6Var.i, b33Var4);
            r98 r98Var3 = r98Var2;
            int i5 = i3;
            final b66 b66VarU = a66.u(wp7Var, ny3Var, null, b33Var4, ((i3 >> 18) & 14) | 8 | ((i3 >> 3) & 112), 4);
            wb4 wb4VarA = yb4.a(0, 3, b33Var4);
            Object objP2 = b33Var4.P();
            if (objP2 == obj4) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var4.k0(objP2);
            }
            final zq5 zq5Var3 = (zq5) objP2;
            Object objP3 = b33Var4.P();
            if (objP3 == obj4) {
                objP3 = n62.N("");
                b33Var4.k0(objP3);
            }
            zq5 zq5Var4 = (zq5) objP3;
            ek1 ek1Var = null;
            String str4 = (wp7Var == null || (th6Var = wp7Var.b) == null || (fc5VarC = th6Var.c()) == null) ? null : fc5VarC.a;
            String strQ = a66.q(rp8.D0((String) zq5Var4.getValue()).toString());
            boolean zE = b33Var4.e(r98Var3.size()) | b33Var4.g(strQ);
            Object objP4 = b33Var4.P();
            if (zE || objP4 == obj4) {
                if (strQ.length() != 0) {
                    arrayList = new ArrayList();
                    ListIterator listIterator = r98Var3.listIterator();
                    while (true) {
                        uj8 uj8Var = (uj8) listIterator;
                        if (!uj8Var.hasNext()) {
                            break;
                        }
                        Object next = uj8Var.next();
                        r98 r98Var4 = r98Var3;
                        oc9 oc9Var = (oc9) next;
                        if (rp8.R(a66.q(oc9Var.b), strQ, false) || rp8.R(a66.q(oc9Var.c()), strQ, false)) {
                            arrayList.add(next);
                        }
                        r98Var3 = r98Var4;
                    }
                } else {
                    arrayList = l80.W(r98Var3).c;
                }
                r98Var = r98Var3;
                b33Var4.k0(arrayList);
                obj = arrayList;
            } else {
                r98Var = r98Var3;
                obj = objP4;
            }
            final List list = (List) obj;
            Object objP5 = b33Var4.P();
            if (objP5 == obj4) {
                objP5 = o98.b(new yv(wb4VarA, (byte) 11));
                b33Var4.k0(objP5);
            }
            pj8 pj8Var = (pj8) objP5;
            Boolean bool = (Boolean) pj8Var.getValue();
            bool.getClass();
            Integer numValueOf = Integer.valueOf(r98Var.size());
            boolean zI3 = b33Var4.i(fn6Var) | b33Var4.g(strQ);
            Object objP6 = b33Var4.P();
            if (zI3 || objP6 == obj4) {
                objP6 = new as(fn6Var, strQ, pj8Var, ek1Var, (byte) 26);
                str2 = strQ;
                b33Var4.k0(objP6);
            } else {
                str2 = strQ;
            }
            mj7.X(bool, numValueOf, (v13) objP6, b33Var4);
            zm6 zm6Var3 = (zm6) fn6Var.d.getValue();
            Throwable th = (Throwable) fn6Var.f.getValue();
            mp2 mp2Var = l68.c;
            ll5 ll5VarH = bi1.h(mp2Var, ((k76) b33Var4.k(i89.a)).a, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            final String str5 = str4;
            int iHashCode = Long.hashCode(b33Var4.U);
            sb6 sb6VarM = b33Var4.m();
            ll5 ll5VarB = bi1.B(b33Var4, ll5VarH);
            ff1.l.getClass();
            b33Var4.e0();
            boolean z5 = b33Var4.T;
            f13 f13Var2 = p74.W0;
            if (z5) {
                b33Var4.l(f13Var2);
            } else {
                b33Var4.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var4, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var4, ne1Var2, sb6VarM);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var4, ne1Var3, numValueOf2);
            nl8.y(b33Var4);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var4, ne1Var4, ll5VarB);
            if (zm6Var3 == null && th != null) {
                b33Var4.b0(1387675059);
                b85 b85VarC2 = de0.c(t.n0, false);
                int iHashCode2 = Long.hashCode(b33Var4.U);
                sb6 sb6VarM2 = b33Var4.m();
                ll5 ll5VarB2 = bi1.B(b33Var4, mp2Var);
                b33Var4.e0();
                if (b33Var4.T) {
                    b33Var4.l(f13Var2);
                } else {
                    b33Var4.n0();
                }
                nl8.B(b33Var4, ne1Var, b85VarC2);
                nl8.B(b33Var4, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var4, ne1Var3, b33Var4);
                nl8.B(b33Var4, ne1Var4, ll5VarB2);
                boolean zI4 = b33Var4.i(fn6Var);
                Object objP7 = b33Var4.P();
                if (zI4 || objP7 == obj4) {
                    objP7 = new de(0, fn6Var, fn6.class, "load", "load()V", 0, (byte) 17);
                    b33Var4.k0(objP7);
                }
                r55.p(th, (f13) ((h23) objP7), null, b33Var4, 0);
                b33Var4.q(true);
                b33Var4.q(false);
                i4 = i5;
                b33Var3 = b33Var4;
                zm6Var2 = zm6Var3;
                obj3 = obj4;
                r2 = 0;
                wb4Var = wb4VarA;
                b2 = 16;
                str3 = null;
            } else if (zm6Var3 == null) {
                b33Var4.b0(1387679852);
                ll5 ll5VarF0 = rr5.f0(rr5.j0(bi1.O(l68.f(il5.b, 1.0f), bi1.m), 0.0f, 64.0f, 0.0f, 0.0f, 13), 32.0f);
                b85 b85VarC3 = de0.c(t.k0, false);
                int iHashCode3 = Long.hashCode(b33Var4.U);
                sb6 sb6VarM3 = b33Var4.m();
                ll5 ll5VarB3 = bi1.B(b33Var4, ll5VarF0);
                b33Var4.e0();
                if (b33Var4.T) {
                    b33Var4.l(f13Var2);
                } else {
                    b33Var4.n0();
                }
                nl8.B(b33Var4, ne1Var, b85VarC3);
                nl8.B(b33Var4, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var4, ne1Var3, b33Var4);
                nl8.B(b33Var4, ne1Var4, ll5VarB3);
                r55.g(null, b33Var4, 0);
                b33Var4.q(true);
                b33Var4.q(false);
                i4 = i5;
                b33Var3 = b33Var4;
                zm6Var2 = zm6Var3;
                str3 = null;
                obj3 = obj4;
                r2 = 0;
                wb4Var = wb4VarA;
                b2 = 16;
            } else {
                b33Var4.b0(1387691413);
                boolean zI5 = ((i5 & 7168) == 2048) | b33Var4.i(zm6Var3) | b33Var4.i(fn6Var) | b33Var4.g(zq5VarN) | b33Var4.i(list) | b33Var4.g(str2) | b33Var4.g(str5);
                if ((3670016 & i5) != 1048576) {
                    wp7Var2 = wp7Var;
                    if ((i5 & 2097152) == 0 || !b33Var4.i(wp7Var2)) {
                        z2 = false;
                    }
                    boolean z6 = zI5 | z2;
                    if ((i5 & 896) == 256) {
                        if ((i5 & 512) != 0) {
                            ny3Var2 = ny3Var;
                            if (b33Var4.i(ny3Var2)) {
                            }
                            zI = z6 | z3 | b33Var4.i(b66VarU);
                            Object objP8 = b33Var4.P();
                            if (!zI || objP8 == obj4) {
                                str3 = null;
                                obj3 = obj4;
                                z4 = false;
                                b33Var2 = b33Var4;
                                final ny3 ny3Var3 = ny3Var2;
                                final String str6 = str2;
                                final wp7 wp7Var3 = wp7Var2;
                                zm6Var = zm6Var3;
                                obj2 = new h13() { // from class: bn6
                                    @Override // defpackage.h13
                                    public final Object b(Object obj5) {
                                        lb4 lb4Var = (lb4) obj5;
                                        lb4Var.getClass();
                                        if (!((Boolean) zq5Var3.getValue()).booleanValue()) {
                                            lb4.b0(lb4Var, "header", new ce1(1949233790, true, new an6(zm6Var, fn6Var, h13Var, zq5VarN, (byte) 0)), 2);
                                        }
                                        List list2 = list;
                                        if (list2.isEmpty() && str6.length() == 0) {
                                            lb4.b0(lb4Var, "empty", r55.j, 2);
                                        }
                                        o84 o84Var = new o84((byte) 24);
                                        lb4Var.c0(list2.size(), new yf4(o84Var, list2, (byte) 23), new vv4(list2, (byte) 8), new ce1(2039820996, true, new se3(list2, str5, wp7Var3, ny3Var3, b66VarU, list2, (byte) 3)));
                                        return dj9.a;
                                    }
                                };
                                b33Var2.k0(obj2);
                            } else {
                                obj2 = objP8;
                                b33Var2 = b33Var4;
                                zm6Var = zm6Var3;
                                str3 = null;
                                obj3 = obj4;
                                z4 = false;
                            }
                            b33 b33Var5 = b33Var2;
                            i4 = i5;
                            zm6Var2 = zm6Var;
                            wb4Var = wb4VarA;
                            b2 = 16;
                            e32.b(null, wb4Var, x46Var, false, null, null, null, false, null, (h13) obj2, b33Var5, (i5 >> 9) & 896, 505);
                            b33 b33Var6 = b33Var5;
                            b33Var6.q(z4);
                            r2 = z4;
                            b33Var3 = b33Var6;
                        } else {
                            ny3Var2 = ny3Var;
                        }
                        z3 = false;
                        zI = z6 | z3 | b33Var4.i(b66VarU);
                        Object objP82 = b33Var4.P();
                        if (zI) {
                            str3 = null;
                            obj3 = obj4;
                            z4 = false;
                            b33Var2 = b33Var4;
                            final ny3 ny3Var32 = ny3Var2;
                            final String str62 = str2;
                            final wp7 wp7Var32 = wp7Var2;
                            zm6Var = zm6Var3;
                            obj2 = new h13() { // from class: bn6
                                @Override // defpackage.h13
                                public final Object b(Object obj5) {
                                    lb4 lb4Var = (lb4) obj5;
                                    lb4Var.getClass();
                                    if (!((Boolean) zq5Var3.getValue()).booleanValue()) {
                                        lb4.b0(lb4Var, "header", new ce1(1949233790, true, new an6(zm6Var, fn6Var, h13Var, zq5VarN, (byte) 0)), 2);
                                    }
                                    List list2 = list;
                                    if (list2.isEmpty() && str62.length() == 0) {
                                        lb4.b0(lb4Var, "empty", r55.j, 2);
                                    }
                                    o84 o84Var = new o84((byte) 24);
                                    lb4Var.c0(list2.size(), new yf4(o84Var, list2, (byte) 23), new vv4(list2, (byte) 8), new ce1(2039820996, true, new se3(list2, str5, wp7Var32, ny3Var32, b66VarU, list2, (byte) 3)));
                                    return dj9.a;
                                }
                            };
                            b33Var2.k0(obj2);
                            b33 b33Var52 = b33Var2;
                            i4 = i5;
                            zm6Var2 = zm6Var;
                            wb4Var = wb4VarA;
                            b2 = 16;
                            e32.b(null, wb4Var, x46Var, false, null, null, null, false, null, (h13) obj2, b33Var52, (i5 >> 9) & 896, 505);
                            b33 b33Var62 = b33Var52;
                            b33Var62.q(z4);
                            r2 = z4;
                            b33Var3 = b33Var62;
                        }
                    } else {
                        ny3Var2 = ny3Var;
                    }
                    z3 = true;
                    zI = z6 | z3 | b33Var4.i(b66VarU);
                    Object objP822 = b33Var4.P();
                    if (zI) {
                    }
                } else {
                    wp7Var2 = wp7Var;
                }
                z2 = true;
                boolean z62 = zI5 | z2;
                if ((i5 & 896) == 256) {
                }
                z3 = true;
                zI = z62 | z3 | b33Var4.i(b66VarU);
                Object objP8222 = b33Var4.P();
                if (zI) {
                }
            }
            if (((Boolean) zq5Var3.getValue()).booleanValue()) {
                b33Var3.b0(71235451);
                String str7 = (String) zq5Var4.getValue();
                Object objP9 = b33Var3.P();
                if (objP9 == obj3) {
                    zq5Var2 = zq5Var4;
                    objP9 = new mq4(zq5Var2, (byte) 23);
                    b33Var3.k0(objP9);
                } else {
                    zq5Var2 = zq5Var4;
                }
                h13 h13Var2 = (h13) objP9;
                String strI = un9.i(R.string.podcasts_search_hint, b33Var3);
                Object objP10 = b33Var3.P();
                if (objP10 == obj3) {
                    zq5Var = zq5Var3;
                    objP10 = new q71(zq5Var, zq5Var2, b2);
                    b33Var3.k0(objP10);
                } else {
                    zq5Var = zq5Var3;
                }
                a66.j(str7, h13Var2, strI, (f13) objP10, b33Var3, 3120);
                b33Var3.q(r2);
            } else {
                zq5Var = zq5Var3;
                zq5Var2 = zq5Var4;
                b33Var3.b0(71425326);
                f13 f13VarR = a66.r(wb4Var, zm6Var2 == null ? true : r2, b33Var3, r2);
                String str8 = zm6Var2 != null ? zm6Var2.a.b : str3;
                a66.g(str8 == null ? "" : str8, f13VarR, f13Var, rw.Y(-427274168, new p06(f13VarR, zq5Var, (byte) 1), b33Var3), b33Var3, ((i4 >> 6) & 896) | 3072, 0);
                b33Var3.q(r2);
            }
            b33Var3.q(true);
            boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
            Object objP11 = b33Var3.P();
            if (objP11 == obj3) {
                objP11 = new q71(zq5Var, zq5Var2, (byte) 17);
                b33Var3.k0(objP11);
            }
            sd0.a(zBooleanValue, (f13) objP11, b33Var3, 48, r2);
            b33Var = b33Var3;
        } else {
            b33 b33Var7 = b33Var4;
            b33Var7.V();
            b33Var = b33Var7;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new vu(zf2Var, str, ny3Var, h13Var, f13Var, x46Var, wp7Var, i2, (byte) 2);
        }
    }

    public static final void y(wp7 wp7Var, List list, List list2, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1874580654);
        int i3 = i2 | (b33Var2.i(wp7Var) ? 4 : 2) | (b33Var2.g(list) ? 32 : 16) | (b33Var2.g(list2) ? 256 : 128);
        byte b2 = 1;
        if (b33Var2.S(i3 & 1, (i3 & 147) != 146)) {
            z46 z46VarJ = rr5.j(0.0f, 0.0f, 0.0f, wp7Var.h.a() + 8.0f + 0.0f, 7);
            boolean z2 = ((i3 & 14) == 4 || b33Var2.i(wp7Var)) | ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object objP = b33Var2.P();
            if (z2 || objP == kf1.a) {
                objP = new s4(list, list2, wp7Var, b2);
                b33Var2.k0(objP);
            }
            b33Var = b33Var2;
            e32.b(null, null, z46VarJ, false, null, null, null, false, null, (h13) objP, b33Var, 0, 507);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 2, i2, (Object) wp7Var, (Object) list, (Object) list2);
        }
    }

    public static final void z(wp7 wp7Var, js4 js4Var, f13 f13Var, f13 f13Var2, f13 f13Var3, h13 h13Var, lf1 lf1Var, int i2) {
        int i3;
        f13 f13Var4;
        f13 f13Var5;
        h13 h13Var2;
        b33 b33Var;
        Object obj;
        Object ybVar;
        ma1 ma1Var = ma1.b;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2011380290);
        if ((i2 & 6) == 0) {
            i3 = (b33Var2.g(ma1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? b33Var2.g(wp7Var) : b33Var2.i(wp7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? b33Var2.g(js4Var) : b33Var2.i(js4Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var2.i(f13Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            f13Var4 = f13Var2;
            i3 |= b33Var2.i(f13Var4) ? 16384 : 8192;
        } else {
            f13Var4 = f13Var2;
        }
        if ((196608 & i2) == 0) {
            f13Var5 = f13Var3;
            i3 |= b33Var2.i(f13Var5) ? 131072 : 65536;
        } else {
            f13Var5 = f13Var3;
        }
        if ((1572864 & i2) == 0) {
            h13Var2 = h13Var;
            i3 |= b33Var2.i(h13Var2) ? 1048576 : 524288;
        } else {
            h13Var2 = h13Var;
        }
        if (b33Var2.S(i3 & 1, (599187 & i3) != 599186)) {
            bq bqVar = wp7Var.a;
            Object obj2 = (Context) b33Var2.k(ch.b);
            k76 k76Var = (k76) b33Var2.k(i89.a);
            Object objP = b33Var2.P();
            Object obj3 = kf1.a;
            if (objP == obj3) {
                objP = mj7.s0(b33Var2);
                b33Var2.k0(objP);
            }
            Object obj4 = (im1) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == obj3) {
                objP2 = n62.N(null);
                b33Var2.k0(objP2);
            }
            zq5 zq5Var = (zq5) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == obj3) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var2 = (zq5) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == obj3) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP4);
            }
            zq5 zq5Var3 = (zq5) objP4;
            boolean zI = b33Var2.i(bqVar) | b33Var2.i(obj2);
            Object objP5 = b33Var2.P();
            if (zI || objP5 == obj3) {
                obj = obj3;
                ybVar = new yb(bqVar, obj2, (Object) zq5Var, (Object) zq5Var2, (ek1) null, (byte) 19);
                b33Var2.k0(ybVar);
            } else {
                ybVar = objP5;
                obj = obj3;
            }
            mj7.W(b33Var2, (v13) ybVar, dj9.a);
            b17 b17VarQ = k02.Q(b33Var2);
            boolean zBooleanValue = ((Boolean) zq5Var3.getValue()).booleanValue();
            ll5 ll5VarF = l68.f(ma1Var.a(il5.b, 1.0f, true), 1.0f);
            boolean zI2 = b33Var2.i(obj4) | b33Var2.i(bqVar) | b33Var2.i(obj2);
            Object objP6 = b33Var2.P();
            if (zI2 || objP6 == obj) {
                Object dkVar = new dk(obj4, (Object) zq5Var3, (Object) bqVar, obj2, (Object) zq5Var, (Object) zq5Var2, (byte) 10);
                zq5Var = zq5Var;
                zq5Var2 = zq5Var2;
                b33Var2.k0(dkVar);
                objP6 = dkVar;
            }
            b33Var = b33Var2;
            k02.g(zBooleanValue, (f13) objP6, ll5VarF, b17VarQ, null, rw.Y(2094344009, new w(b17VarQ, zq5Var3, (byte) 16), b33Var2), false, 0.0f, rw.Y(41653094, new ys4(wp7Var, js4Var, k76Var, f13Var5, f13Var, f13Var4, h13Var2, zq5Var, zq5Var2), b33Var2), b33Var, 100859904, 208);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new en((Object) wp7Var, (Object) js4Var, (Object) f13Var, (Object) f13Var2, f13Var3, h13Var, i2, (byte) 6);
        }
    }

    public abstract void G(int i2);

    public abstract void e0(int i2);
}
