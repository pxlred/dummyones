package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class o42 implements rt7 {
    public static hl3 a;
    public static hl3 b;
    public static hl3 c;
    public static float d;
    public static long e;
    public static boolean f;

    public static final void A(final f13 f13Var, final v13 v13Var, final float f2, final float f3, lf1 lf1Var, final int i) {
        int i2;
        Object lc1Var;
        il5 il5Var;
        Object obj;
        zq5 zq5Var;
        nb0 nb0Var;
        long jC;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1876686183);
        int i3 = i & 6;
        pe0 pe0Var = pe0.a;
        if (i3 == 0) {
            i2 = (b33Var.g(pe0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? b33Var.g(v13Var) : b33Var.i(v13Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.d(f2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var.d(f3) ? 16384 : 8192;
        }
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            Object objP = b33Var.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = mj7.s0(b33Var);
                b33Var.k0(objP);
            }
            im1 im1Var = (im1) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj2) {
                objP2 = wl1.i(1.0f, b33Var);
            }
            a86 a86Var = (a86) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj2) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var.k0(objP3);
            }
            zq5 zq5Var2 = (zq5) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == obj2) {
                objP4 = n62.N(0L);
                b33Var.k0(objP4);
            }
            zq5 zq5Var3 = (zq5) objP4;
            r02 r02Var = (r02) b33Var.k(jg1.i);
            nb0 nb0Var2 = t.l0;
            il5 il5Var2 = il5.b;
            ll5 ll5VarO = l68.o(l68.c(rr5.j0(pe0Var.a(il5Var2, nb0Var2), 0.0f, f2, 0.0f, f3, 5), 1.0f), 24.0f);
            Object objP5 = b33Var.P();
            if (objP5 == obj2) {
                objP5 = new m22(a86Var, (byte) 4);
                b33Var.k0(objP5);
            }
            ll5 ll5VarF0 = tt3.F0(ll5VarO, (h13) objP5);
            boolean zI = ((i2 & 896) == 256 || ((i2 & 512) != 0 && b33Var.i(v13Var))) | b33Var.i(im1Var);
            Object objP6 = b33Var.P();
            if (zI || objP6 == obj2) {
                il5Var = il5Var2;
                obj = obj2;
                zq5Var = zq5Var2;
                nb0Var = nb0Var2;
                lc1Var = new lc1(zq5Var, im1Var, zq5Var3, a86Var, v13Var);
                b33Var.k0(lc1Var);
            } else {
                il5Var = il5Var2;
                obj = obj2;
                lc1Var = objP6;
                zq5Var = zq5Var2;
                nb0Var = nb0Var2;
            }
            ll5 ll5VarB = xt8.b(ll5VarF0, dj9.a, (PointerInputEventHandler) lc1Var);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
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
            nl8.B(b33Var, t.M0, ll5VarB2);
            int iM0 = k75.m0(v62.A(((Number) f13Var.a()).floatValue(), 0.0f, 1.0f) * (a86Var.h() - r02Var.D0(72.0f)));
            ll5 ll5VarA = pe0Var.a(il5Var, nb0Var);
            boolean zE = b33Var.e(iM0);
            Object objP7 = b33Var.P();
            if (zE || objP7 == obj) {
                objP7 = new hg(iM0, (byte) 7);
                b33Var.k0(objP7);
            }
            ll5 ll5VarB3 = rr5.B(l68.h(l68.o(sg0.a0(ll5VarA, (h13) objP7), 8.0f), 72.0f), hk7.b(4.0f));
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var.b0(-578378440);
                jC = ((k76) b33Var.k(i89.a)).f;
            } else {
                b33Var.b0(-578377595);
                jC = p81.c(((k76) b33Var.k(i89.a)).e, 0.8f);
            }
            b33Var.q(false);
            de0.a(bi1.h(ll5VarB3, jC, oz.z), b33Var, 0);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: hd4
                @Override // defpackage.v13
                public final Object l(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    o42.A(f13Var, v13Var, f2, f3, (lf1) obj3, o42.t0(i | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void B(final String str, final ArrayList arrayList, final ce1 ce1Var, lf1 lf1Var, final int i) {
        String str2;
        ArrayList arrayList2;
        final ce1 ce1Var2;
        final int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-547645925);
        int i3 = (b33Var.g(str) ? 4 : 2) | i | (b33Var.g(arrayList) ? 32 : 16);
        if (!b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            str2 = str;
            arrayList2 = arrayList;
            ce1Var2 = ce1Var;
            i2 = i;
            b33Var.V();
        } else {
            if (arrayList.isEmpty()) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b2 = 0;
                    zb7VarU.d = new v13(str, arrayList, ce1Var, i, b2) { // from class: ei6
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ String Y;
                        public final /* synthetic */ ArrayList Z;
                        public final /* synthetic */ ce1 h0;

                        {
                            this.X = b2;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b3 = this.X;
                            dj9 dj9Var = dj9.a;
                            ce1 ce1Var3 = this.h0;
                            ArrayList arrayList3 = this.Z;
                            String str3 = this.Y;
                            lf1 lf1Var2 = (lf1) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    o42.B(str3, arrayList3, ce1Var3, lf1Var2, o42.t0(385));
                                    break;
                                default:
                                    o42.B(str3, arrayList3, ce1Var3, lf1Var2, o42.t0(385));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            str2 = str;
            arrayList2 = arrayList;
            i2 = i;
            ce1Var2 = ce1Var;
            ll5 ll5VarF = l68.f(il5.b, 1.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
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
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            qv3.b(str2, b33Var, i3 & 14);
            ce1Var2.d(i81.J0(arrayList2), b33Var, 48);
            b33Var.q(true);
            Iterator it = i81.F0(arrayList2, 1).iterator();
            while (it.hasNext()) {
                ce1Var2.d((bi6) it.next(), b33Var, 48);
            }
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            final ArrayList arrayList3 = arrayList2;
            final String str3 = str2;
            final byte b3 = 1;
            zb7VarU2.d = new v13(str3, arrayList3, ce1Var2, i2, b3) { // from class: ei6
                public final /* synthetic */ byte X;
                public final /* synthetic */ String Y;
                public final /* synthetic */ ArrayList Z;
                public final /* synthetic */ ce1 h0;

                {
                    this.X = b3;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b32 = this.X;
                    dj9 dj9Var = dj9.a;
                    ce1 ce1Var3 = this.h0;
                    ArrayList arrayList32 = this.Z;
                    String str32 = this.Y;
                    lf1 lf1Var2 = (lf1) obj;
                    ((Integer) obj2).getClass();
                    switch (b32) {
                        case 0:
                            o42.B(str32, arrayList32, ce1Var3, lf1Var2, o42.t0(385));
                            break;
                        default:
                            o42.B(str32, arrayList32, ce1Var3, lf1Var2, o42.t0(385));
                            break;
                    }
                    return dj9Var;
                }
            };
        }
    }

    public static final void C(int i, boolean z, f13 f13Var, f13 f13Var2, f13 f13Var3, String str, f13 f13Var4, lf1 lf1Var, int i2) {
        b33 b33Var;
        rb2 rb2Var;
        il5 il5Var;
        ll5 ll5VarK;
        boolean z2;
        String strJ;
        f13Var.getClass();
        f13Var2.getClass();
        f13Var3.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1045089322);
        int i3 = i2 | (b33Var2.e(i) ? 4 : 2) | (b33Var2.h(z) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128) | (b33Var2.i(f13Var2) ? 2048 : 1024) | (b33Var2.g(str) ? 131072 : 65536) | (b33Var2.i(f13Var4) ? 1048576 : 524288);
        if (b33Var2.S(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = i3 >> 3;
            sd0.a(false, f13Var, b33Var2, i4 & 112, 1);
            rb2 rb2Var2 = i89.a;
            long j = ((k76) b33Var2.k(rb2Var2)).a;
            boolean z3 = ((ez4) b33Var2.k(i89.c)).a;
            il5 il5Var2 = il5.b;
            ll5 ll5VarF = l68.f(il5Var2, 1.0f);
            zh0 zh0Var = kf1.a;
            if (f13Var4 == null) {
                b33Var2.b0(-37684021);
                b33Var2.q(false);
                ll5VarK = bi1.h(il5Var2, j, oz.z);
                rb2Var = rb2Var2;
                z2 = false;
                il5Var = il5Var2;
            } else {
                b33Var2.b0(-37598430);
                boolean zH = ((3670016 & i3) == 1048576) | b33Var2.h(z3) | b33Var2.f(j);
                Object objP = b33Var2.P();
                if (zH || objP == zh0Var) {
                    rb2Var = rb2Var2;
                    il5Var = il5Var2;
                    al alVar = new al(f13Var4, z3, j, (byte) 1);
                    b33Var2.k0(alVar);
                    objP = alVar;
                } else {
                    rb2Var = rb2Var2;
                    il5Var = il5Var2;
                }
                ll5VarK = y06.K(il5Var, (h13) objP);
                z2 = false;
                b33Var2.q(false);
            }
            ll5 ll5VarH0 = rr5.h0(l68.h(bi1.O(ll5VarF.c(ll5VarK), bi1.m), 64.0f), 4.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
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
            nl8.B(b33Var2, t.O0, el7VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            boolean z4 = z2;
            ah.f(f13Var, l68.m(il5Var, 48.0f), false, null, null, null, k75.j, b33Var2, ((i3 >> 6) & 14) | 1572912, 60);
            if (str == null) {
                b33Var2.b0(54394052);
                strJ = un9.j(R.string.library_selected_n, new Object[]{Integer.valueOf(i)}, b33Var2);
                b33Var2.q(z4);
            } else {
                b33Var2.b0(54393773);
                b33Var2.q(z4);
                strJ = str;
            }
            z69.b(strJ, rr5.j0(new e84(1.0f, true), 4.0f, 0.0f, 0.0f, 0.0f, 14), ((k76) b33Var2.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var2.k(i89.b)).b, b33Var2, 0, 24576, 114680);
            boolean z5 = (i3 & 7168) == 2048 ? true : z4;
            Object objP2 = b33Var2.P();
            if (z5 || objP2 == zh0Var) {
                objP2 = new m60(f13Var2, (byte) 9);
                b33Var2.k0(objP2);
            }
            rw.e(z, (h13) objP2, null, false, ah.w(((k76) b33Var2.k(rb2Var)).e, ((k76) b33Var2.k(rb2Var)).f, ((k76) b33Var2.k(rb2Var)).a, b33Var2, 56), b33Var2, i4 & 14);
            hl3 hl3Var = tq1.f;
            e86 e86Var = di3.a;
            gf8.c(24576, 0, ((k76) b33Var2.k(rb2Var)).e, b33Var2, f13Var3, wl1.f(hl3Var, "more"), un9.i(R.string.library_more, b33Var2), i > 0 ? true : z4);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ak1(i, z, f13Var, f13Var2, f13Var3, str, f13Var4, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0066 A[EDGE_INSN: B:43:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final qw7 D(p74 p74Var, boolean z) {
        kl5 kl5Var = (kl5) p74Var.J0.g;
        b02 b02Var = null;
        if ((kl5Var.h0 & 8) != 0) {
            loop0: while (true) {
                if (kl5Var == null) {
                    break;
                }
                if ((kl5Var.Z & 8) != 0) {
                    kl5 kl5VarT0 = kl5Var;
                    dr5 dr5Var = null;
                    while (kl5VarT0 != null) {
                        if (kl5VarT0 instanceof ow7) {
                            b02Var = kl5VarT0;
                            break loop0;
                        }
                        if ((kl5VarT0.Z & 8) != 0 && (kl5VarT0 instanceof c02)) {
                            int i = 0;
                            for (kl5 kl5Var2 = ((c02) kl5VarT0).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                                if ((kl5Var2.Z & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        kl5VarT0 = kl5Var2;
                                    } else {
                                        if (dr5Var == null) {
                                            dr5Var = new dr5(new kl5[16]);
                                        }
                                        if (kl5VarT0 != null) {
                                            dr5Var.b(kl5VarT0);
                                            kl5VarT0 = null;
                                        }
                                        dr5Var.b(kl5Var2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        kl5VarT0 = eh9.t0(dr5Var);
                    }
                    if ((kl5Var.h0 & 8) != 0) {
                        break;
                    }
                    kl5Var = kl5Var.j0;
                } else if ((kl5Var.h0 & 8) != 0) {
                }
            }
        }
        b02Var.getClass();
        kl5 kl5Var3 = ((kl5) ((ow7) b02Var)).X;
        lw7 lw7VarW = p74Var.w();
        if (lw7VarW == null) {
            lw7VarW = new lw7();
        }
        return new qw7(kl5Var3, z, p74Var, lw7VarW);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void E(final xb8 xb8Var, ll5 ll5Var, final boolean z, final boolean z2, x42 x42Var, boolean z3, boolean z4, Integer num, boolean z5, boolean z6, boolean z7, boolean z8, v13 v13Var, boolean z9, final f13 f13Var, f13 f13Var2, final f13 f13Var3, lf1 lf1Var, final int i, final int i2, final int i3) {
        ll5 ll5Var2;
        boolean z10;
        int i4;
        int i5;
        boolean z11;
        int i6;
        boolean z12;
        int i7;
        Integer num2;
        int i8;
        int i9;
        boolean z13;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        b33 b33Var;
        final x42 x42Var2;
        final boolean z14;
        final v13 v13Var2;
        final f13 f13Var4;
        final boolean z15;
        final boolean z16;
        final boolean z17;
        final ll5 ll5Var3;
        final Integer num3;
        final boolean z18;
        final boolean z19;
        final boolean z20;
        zb7 zb7VarU;
        int i21;
        ll5 ll5Var4;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-276193330);
        int i22 = (i & 6) == 0 ? ((i & 8) == 0 ? b33Var2.g(xb8Var) : b33Var2.i(xb8Var) ? 4 : 2) | i : i;
        int i23 = i3 & 2;
        if (i23 != 0) {
            i22 |= 48;
        } else {
            if ((i & 48) == 0) {
                ll5Var2 = ll5Var;
                i22 |= b33Var2.g(ll5Var2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i22 |= b33Var2.h(z) ? 256 : 128;
            }
            if ((i & 3072) != 0) {
                z10 = z2;
                i22 |= b33Var2.h(z10) ? 2048 : 1024;
            } else {
                z10 = z2;
            }
            i4 = i3 & 16;
            if (i4 == 0) {
                i22 |= 24576;
            } else if ((i & 24576) == 0) {
                i22 |= b33Var2.e(x42Var == null ? -1 : x42Var.ordinal()) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 == 0) {
                i22 |= 196608;
                z11 = z3;
            } else {
                z11 = z3;
                if ((i & 196608) == 0) {
                    i22 |= b33Var2.h(z11) ? 131072 : 65536;
                }
            }
            i6 = i3 & 64;
            if (i6 == 0) {
                i22 |= 1572864;
                z12 = z4;
            } else {
                z12 = z4;
                if ((i & 1572864) == 0) {
                    i22 |= b33Var2.h(z12) ? 1048576 : 524288;
                }
            }
            i7 = i3 & 128;
            if (i7 == 0) {
                i22 |= 12582912;
                num2 = num;
            } else {
                num2 = num;
                if ((i & 12582912) == 0) {
                    i22 |= b33Var2.g(num2) ? 8388608 : 4194304;
                }
            }
            i8 = i22 | 100663296;
            i9 = i3 & 512;
            if (i9 != 0) {
                if ((805306368 & i) == 0) {
                    z13 = z5;
                    i8 |= b33Var2.h(z13) ? 536870912 : 268435456;
                }
                i10 = i3 & 1024;
                if (i10 != 0) {
                    i12 = i2 | 6;
                    i11 = i10;
                } else {
                    i11 = i10;
                    i12 = i2 | (b33Var2.h(z6) ? 4 : 2);
                }
                i13 = i3 & 2048;
                if (i13 != 0) {
                    i15 = i12 | 48;
                    i14 = i13;
                } else {
                    i14 = i13;
                    i15 = i12 | (b33Var2.h(z7) ? 32 : 16);
                }
                int i24 = i15;
                i16 = i3 & 4096;
                if (i16 != 0) {
                    i17 = i24 | 384;
                } else {
                    int i25 = i24;
                    if ((i2 & 384) == 0) {
                        i25 |= b33Var2.h(z8) ? 256 : 128;
                    }
                    i17 = i25;
                }
                int i26 = i3 & 8192;
                int i27 = i26 != 0 ? i17 | 3072 : i17 | (b33Var2.i(v13Var) ? 2048 : 1024);
                i18 = i3 & 16384;
                if (i18 != 0) {
                    i19 = i27 | 24576;
                } else {
                    i19 = i27;
                    if ((i2 & 24576) == 0) {
                        i19 |= b33Var2.h(z9) ? 16384 : 8192;
                    }
                }
                int i28 = i19 | (b33Var2.i(f13Var) ? 131072 : 65536);
                int i29 = i3 & 65536;
                i20 = (i29 != 0 ? i28 | 1572864 : i28 | (b33Var2.i(f13Var2) ? 1048576 : 524288)) | (b33Var2.i(f13Var3) ? 8388608 : 4194304);
                if (b33Var2.S(i8 & 1, ((i8 & 306783379) == 306783378 && (i20 & 4793491) == 4793490) ? false : true)) {
                    if (i23 != 0) {
                        ll5Var4 = il5.b;
                        i21 = i5;
                    } else {
                        i21 = i5;
                        ll5Var4 = ll5Var2;
                    }
                    x42 x42Var3 = i4 != 0 ? x42.X : x42Var;
                    if (i21 != 0) {
                        z11 = true;
                    }
                    if (i6 != 0) {
                        z12 = false;
                    }
                    if (i7 != 0) {
                        num2 = null;
                    }
                    if (i9 != 0) {
                        z13 = false;
                    }
                    final boolean z21 = i11 != 0 ? false : z6;
                    boolean z22 = i14 != 0 ? true : z7;
                    boolean z23 = i16 == 0 ? z8 : true;
                    v13 v13Var3 = i26 != 0 ? null : v13Var;
                    boolean z24 = i18 == 0 ? z9 : false;
                    f13Var4 = i29 != 0 ? null : f13Var2;
                    String str = xb8Var.b;
                    final x42 x42Var4 = x42Var3;
                    char c2 = 6;
                    List listS0 = rp8.s0(xb8Var.c, new String[]{", "}, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listS0) {
                        char c3 = c2;
                        if (!rp8.e0((String) obj)) {
                            arrayList.add(obj);
                        }
                        c2 = c3;
                    }
                    String strN = y76.N(arrayList);
                    if (rp8.e0(strN)) {
                        strN = null;
                    }
                    String strL = nc1.l(xb8Var.g);
                    if (strL.length() <= 0) {
                        strL = null;
                    }
                    String strQ0 = i81.Q0(rt.J0(new String[]{strN, strL}), " • ", null, null, null, 62);
                    ll7 ll7Var = (z13 && z21) ? ll7.Z : z ? ll7.Y : ll7.X;
                    final boolean z25 = z11;
                    final boolean z26 = z12;
                    final boolean z27 = z23;
                    ce1 ce1VarY = rw.Y(-980584942, new x13() { // from class: id4
                        @Override // defpackage.x13
                        public final Object d(Object obj2, Object obj3, Object obj4) {
                            lf1 lf1Var2 = (lf1) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            ((fl7) obj2).getClass();
                            b33 b33Var3 = (b33) lf1Var2;
                            if (b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                boolean z28 = z27;
                                xb8 xb8Var2 = xb8Var;
                                boolean z29 = z28 && xb8Var2.k != null;
                                boolean z30 = xb8Var2.i;
                                boolean z31 = z26 && xb8Var2.l != null;
                                boolean z32 = z25;
                                x42 x42Var5 = x42Var4;
                                gf8.z(z29, z30, z31, z32 && x42Var5 == x42.Y, z32 && x42Var5 == x42.h0, b33Var3, 0, 32);
                            } else {
                                b33Var3.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var2);
                    final boolean z28 = z13;
                    final boolean z29 = z10;
                    final Integer num4 = num2;
                    ce1 ce1VarY2 = rw.Y(195011170, new x13() { // from class: jd4
                        @Override // defpackage.x13
                        public final Object d(Object obj2, Object obj3, Object obj4) {
                            b33 b33Var3;
                            boolean z30;
                            oe0 oe0Var = (oe0) obj2;
                            lf1 lf1Var2 = (lf1) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            oe0Var.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((b33) lf1Var2).g(oe0Var) ? 4 : 2;
                            }
                            b33 b33Var4 = (b33) lf1Var2;
                            if (b33Var4.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                                Integer num5 = num4;
                                boolean z31 = z;
                                boolean z32 = z29;
                                if (num5 != null) {
                                    b33Var4.b0(-1512950583);
                                    gf8.t(oe0Var, num5.intValue(), z31, z32, b33Var4, iIntValue & 14);
                                    b33Var4.q(false);
                                } else {
                                    b33Var4.b0(-1512856932);
                                    String str2 = xb8Var.h;
                                    if (z28 && z21) {
                                        b33Var3 = b33Var4;
                                        z30 = true;
                                    } else {
                                        b33Var3 = b33Var4;
                                        z30 = false;
                                    }
                                    gf8.r(oe0Var, str2, z31, z32, z30, 0.0f, b33Var3, iIntValue & 14, 48);
                                    b33Var3.q(false);
                                }
                            } else {
                                b33Var4.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var2);
                    final boolean z30 = z13;
                    final v13 v13Var4 = v13Var3;
                    final boolean z31 = z24;
                    b33Var = b33Var2;
                    gf8.H(str, strQ0, ll5Var4, ll7Var, z22, null, null, null, ce1VarY, ce1VarY2, rw.Y(236939659, new v13() { // from class: kd4
                        @Override // defpackage.v13
                        public final Object l(Object obj2, Object obj3) {
                            v13 v13Var5;
                            lf1 lf1Var2 = (lf1) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            b33 b33Var3 = (b33) lf1Var2;
                            if (b33Var3.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var3, 48);
                                int iHashCode = Long.hashCode(b33Var3.U);
                                sb6 sb6VarM = b33Var3.m();
                                ll5 ll5VarB = bi1.B(b33Var3, il5.b);
                                ff1.l.getClass();
                                b33Var3.e0();
                                if (b33Var3.T) {
                                    b33Var3.l(p74.W0);
                                } else {
                                    b33Var3.n0();
                                }
                                nl8.B(b33Var3, t.O0, el7VarA);
                                nl8.B(b33Var3, t.N0, sb6VarM);
                                nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                                nl8.y(b33Var3);
                                nl8.B(b33Var3, t.M0, ll5VarB);
                                boolean z32 = z30;
                                if (z32) {
                                    b33Var3.b0(-503013115);
                                    f13 f13Var5 = f13Var;
                                    boolean zG = b33Var3.g(f13Var5);
                                    Object objP = b33Var3.P();
                                    if (zG || objP == kf1.a) {
                                        objP = new m60(f13Var5, (byte) 8);
                                        b33Var3.k0(objP);
                                    }
                                    rb2 rb2Var = i89.a;
                                    ux0 ux0VarW = ah.w(((k76) b33Var3.k(rb2Var)).e, ((k76) b33Var3.k(rb2Var)).f, ((k76) b33Var3.k(rb2Var)).a, b33Var3, 56);
                                    b33Var3 = b33Var3;
                                    rw.e(z21, (h13) objP, null, false, ux0VarW, b33Var3, 0);
                                    b33Var3.q(false);
                                } else {
                                    f13 f13Var6 = f13Var3;
                                    if (f13Var6 != null) {
                                        b33Var3.b0(-502663094);
                                        if (z31) {
                                            b33Var3.b0(-1540234490);
                                            gf8.n(f13Var6, 0L, b33Var3, 0);
                                        } else {
                                            b33Var3.b0(-1540233564);
                                            gf8.s(0, b33Var3, f13Var6, false);
                                        }
                                        b33Var3.q(false);
                                        b33Var3.q(false);
                                    } else {
                                        b33Var3.b0(-502562189);
                                        b33Var3.q(false);
                                    }
                                }
                                if (z32 || (v13Var5 = v13Var4) == null) {
                                    b33Var3.b0(-502499693);
                                } else {
                                    b33Var3.b0(-1540230631);
                                    v13Var5.l(b33Var3, 0);
                                }
                                b33Var3.q(false);
                                b33Var3.q(true);
                            } else {
                                b33Var3.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var2), f13Var4, f13Var, b33Var, ((i8 << 3) & 896) | 905969664 | ((i20 << 9) & 57344), ((i20 >> 15) & 112) | 6 | ((i20 >> 9) & 896), 224);
                    x42Var2 = x42Var4;
                    ll5Var3 = ll5Var4;
                    z14 = z22;
                    z16 = z25;
                    z17 = z26;
                    z19 = z27;
                    num3 = num4;
                    z15 = z30;
                    z18 = z21;
                    v13Var2 = v13Var4;
                    z20 = z31;
                } else {
                    b33Var = b33Var2;
                    b33Var.V();
                    x42Var2 = x42Var;
                    z14 = z7;
                    v13Var2 = v13Var;
                    f13Var4 = f13Var2;
                    z15 = z13;
                    z16 = z11;
                    z17 = z12;
                    ll5Var3 = ll5Var2;
                    num3 = num2;
                    z18 = z6;
                    z19 = z8;
                    z20 = z9;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13() { // from class: ld4
                        @Override // defpackage.v13
                        public final Object l(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iT0 = o42.t0(i | 1);
                            int iT02 = o42.t0(i2);
                            o42.E(xb8Var, ll5Var3, z, z2, x42Var2, z16, z17, num3, z15, z18, z14, z19, v13Var2, z20, f13Var, f13Var4, f13Var3, (lf1) obj2, iT0, iT02, i3);
                            return dj9.a;
                        }
                    };
                    return;
                }
                return;
            }
            i8 = i22 | 905969664;
            z13 = z5;
            i10 = i3 & 1024;
            if (i10 != 0) {
            }
            i13 = i3 & 2048;
            if (i13 != 0) {
            }
            int i242 = i15;
            i16 = i3 & 4096;
            if (i16 != 0) {
            }
            int i262 = i3 & 8192;
            if (i262 != 0) {
            }
            i18 = i3 & 16384;
            if (i18 != 0) {
            }
            int i282 = i19 | (b33Var2.i(f13Var) ? 131072 : 65536);
            int i292 = i3 & 65536;
            if (i292 != 0) {
            }
            i20 = (i292 != 0 ? i282 | 1572864 : i282 | (b33Var2.i(f13Var2) ? 1048576 : 524288)) | (b33Var2.i(f13Var3) ? 8388608 : 4194304);
            if (b33Var2.S(i8 & 1, ((i8 & 306783379) == 306783378 && (i20 & 4793491) == 4793490) ? false : true)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        ll5Var2 = ll5Var;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) != 0) {
        }
        i4 = i3 & 16;
        if (i4 == 0) {
        }
        i5 = i3 & 32;
        if (i5 == 0) {
        }
        i6 = i3 & 64;
        if (i6 == 0) {
        }
        i7 = i3 & 128;
        if (i7 == 0) {
        }
        i8 = i22 | 100663296;
        i9 = i3 & 512;
        if (i9 != 0) {
        }
        z13 = z5;
        i10 = i3 & 1024;
        if (i10 != 0) {
        }
        i13 = i3 & 2048;
        if (i13 != 0) {
        }
        int i2422 = i15;
        i16 = i3 & 4096;
        if (i16 != 0) {
        }
        int i2622 = i3 & 8192;
        if (i2622 != 0) {
        }
        i18 = i3 & 16384;
        if (i18 != 0) {
        }
        int i2822 = i19 | (b33Var2.i(f13Var) ? 131072 : 65536);
        int i2922 = i3 & 65536;
        if (i2922 != 0) {
        }
        i20 = (i2922 != 0 ? i2822 | 1572864 : i2822 | (b33Var2.i(f13Var2) ? 1048576 : 524288)) | (b33Var2.i(f13Var3) ? 8388608 : 4194304);
        if (b33Var2.S(i8 & 1, ((i8 & 306783379) == 306783378 && (i20 & 4793491) == 4793490) ? false : true)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void F(final Object obj, final List list, final x13 x13Var, final boolean z, final boolean z2, final h13 h13Var, final f13 f13Var, boolean z3, ll5 ll5Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        x13 x13Var2;
        boolean z4;
        h13 h13Var2;
        boolean z5;
        int i4;
        ll5 ll5Var2;
        final boolean z6;
        final ll5 ll5Var3;
        zb7 zb7VarU;
        list.getClass();
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2111110662);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? b33Var.g(obj) : b33Var.i(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? b33Var.g(list) : b33Var.i(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            x13Var2 = x13Var;
            i3 |= b33Var.i(x13Var2) ? 256 : 128;
        } else {
            x13Var2 = x13Var;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            z4 = z2;
            i3 |= b33Var.h(z4) ? 16384 : 8192;
        } else {
            z4 = z2;
        }
        if ((196608 & i) == 0) {
            h13Var2 = h13Var;
            i3 |= b33Var.i(h13Var2) ? 131072 : 65536;
        } else {
            h13Var2 = h13Var;
        }
        if ((1572864 & i) == 0) {
            i3 |= b33Var.i(f13Var) ? 1048576 : 524288;
        }
        int i5 = i2 & 128;
        if (i5 != 0) {
            i3 |= 12582912;
        } else {
            if ((12582912 & i) == 0) {
                z5 = z3;
                i3 |= b33Var.h(z5) ? 8388608 : 4194304;
            }
            i4 = i2 & 256;
            if (i4 != 0) {
                if ((100663296 & i) == 0) {
                    ll5Var2 = ll5Var;
                    i3 |= b33Var.g(ll5Var2) ? 67108864 : 33554432;
                }
                if (b33Var.S(i3 & 1, (38347923 & i3) != 38347922)) {
                    z6 = i5 != 0 ? false : z5;
                    ll5 ll5Var4 = i4 != 0 ? il5.b : ll5Var2;
                    int i6 = i3 << 6;
                    gf8.A(obj, list, x13Var2, h13Var2, ll5Var4, z, z4, false, z6, f13Var, b33Var, (i3 & 1022) | ((i3 >> 6) & 7168) | ((i3 >> 12) & 57344) | (458752 & i6) | (i6 & 3670016) | ((i3 << 3) & 234881024) | ((i3 << 9) & 1879048192), 128);
                    ll5Var3 = ll5Var4;
                } else {
                    b33Var.V();
                    z6 = z5;
                    ll5Var3 = ll5Var2;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13() { // from class: gd4
                        @Override // defpackage.v13
                        public final Object l(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            o42.F(obj, list, x13Var, z, z2, h13Var, f13Var, z6, ll5Var3, (lf1) obj2, o42.t0(i | 1), i2);
                            return dj9.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 100663296;
            ll5Var2 = ll5Var;
            if (b33Var.S(i3 & 1, (38347923 & i3) != 38347922)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        z5 = z3;
        i4 = i2 & 256;
        if (i4 != 0) {
        }
        ll5Var2 = ll5Var;
        if (b33Var.S(i3 & 1, (38347923 & i3) != 38347922)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final void G(String str, boolean z, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        ax2 ax2Var;
        str.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1622629372);
        int i2 = i | (b33Var2.g(str) ? 4 : 2) | (b33Var2.h(z) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128);
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(eh9.Z(rr5.B(bi1.N(il5Var), hk7.b(4.0f)), false, null, null, f13Var, 15), 0.0f, 10.0f, 0.0f, 0.0f, 13);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarJ0);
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
            b89 b89Var = ((dh9) b33Var2.k(rb2Var)).c;
            if (z) {
                b33Var2.b0(1230140348);
                ax2 ax2Var2 = ((dh9) b33Var2.k(rb2Var)).c.a.c;
                b33Var2.q(false);
                ax2Var = ax2Var2;
            } else {
                b33Var2.b0(1230140907);
                ax2 ax2Var3 = new ax2((((dh9) b33Var2.k(rb2Var)).c.a.c != null ? r4.X : 600) - 200);
                b33Var2.q(false);
                ax2Var = ax2Var3;
            }
            z69.b(str, null, z ? k76Var.e : k76Var.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(b89Var, 0L, 0L, ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var2, i2 & 14, 24576, 114682);
            b33Var = b33Var2;
            de0.a(bi1.h(l68.h(wl1.h(il5Var, 8.0f, b33Var, il5Var, 1.0f), 2.0f), z ? k76Var.e : 0L, oz.z), b33Var, 0);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y10(str, z, f13Var, i, (byte) 4);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object H(defpackage.bu8 r6, defpackage.t90 r7) {
        /*
            boolean r0 = r7 instanceof defpackage.ei7
            if (r0 == 0) goto L13
            r0 = r7
            ei7 r0 = (defpackage.ei7) r0
            int r1 = r0.j0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j0 = r1
            goto L18
        L13:
            ei7 r0 = new ei7
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.i0
            int r1 = r0.j0
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            bu8 r6 = r0.h0
            defpackage.x32.R(r7)
            goto L40
        L27:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.qi0.p(r6)
            r6 = 0
            return r6
        L2e:
            defpackage.x32.R(r7)
        L31:
            r0.h0 = r6
            r0.j0 = r2
            kn6 r7 = defpackage.kn6.Y
            java.lang.Object r7 = r6.d(r7, r0)
            jm1 r1 = defpackage.jm1.X
            if (r7 != r1) goto L40
            return r1
        L40:
            jn6 r7 = (defpackage.jn6) r7
            int r1 = r7.d
            java.util.List r7 = r7.a
            r1 = r1 & 66
            if (r1 == 0) goto L31
            int r1 = r7.size()
            r3 = 0
            r4 = r3
        L50:
            if (r4 >= r1) goto L62
            java.lang.Object r5 = r7.get(r4)
            rn6 r5 = (defpackage.rn6) r5
            boolean r5 = defpackage.s22.p(r5)
            if (r5 != 0) goto L5f
            goto L31
        L5f:
            int r4 = r4 + 1
            goto L50
        L62:
            java.lang.Object r6 = r7.get(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o42.H(bu8, t90):java.lang.Object");
    }

    public static final int I(int i, int i2, float f2, int i3) {
        int i4 = (i2 >> i3) & 255;
        return v62.B((int) (((i4 - r1) * f2) + ((i >> i3) & 255) + 0.5f), 0, 255);
    }

    public static final boolean J(Object obj) {
        if (!(obj instanceof l98)) {
            if ((obj instanceof w13) && (obj instanceof Serializable)) {
                return false;
            }
            return (obj instanceof Parcelable) || (obj instanceof Serializable) || (obj instanceof Binder) || (obj instanceof Size) || (obj instanceof SizeF) || (obj instanceof SparseArray);
        }
        l98 l98Var = (l98) obj;
        n98 n98VarD = l98Var.d();
        if (n98VarD != js5.Z && n98VarD != s57.J0 && n98VarD != s57.i0) {
            return false;
        }
        Object value = l98Var.getValue();
        return value == null || J(value);
    }

    public static int K(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 += iArr[i + i5] * iArr2[i2 + i5];
        }
        return i4;
    }

    public static final zq5 M(aq5 aq5Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = n62.N(Boolean.FALSE);
            b33Var.k0(objP);
        }
        zq5 zq5Var = (zq5) objP;
        byte b2 = 0;
        boolean z = (((i & 14) ^ 6) > 4 && b33Var.g(aq5Var)) || (i & 6) == 4;
        Object objP2 = b33Var.P();
        if (z || objP2 == zh0Var) {
            objP2 = new ru2(aq5Var, zq5Var, null, b2);
            b33Var.k0(objP2);
        }
        mj7.W(b33Var, (v13) objP2, aq5Var);
        return zq5Var;
    }

    public static final Object N(vn6 vn6Var, o49 o49Var, ek1 ek1Var) {
        Object objG = r55.G(new as(vn6Var, o49Var, null, (byte) 20), ek1Var);
        return objG == jm1.X ? objG : dj9.a;
    }

    public static t47 O(int i, int i2, y57 y57Var) {
        y57Var.getClass();
        if (i <= 0) {
            return new t47(new int[0], y57Var);
        }
        int iB = v62.B(i2, 0, i - 1);
        ps3 ps3VarN0 = v62.n0(0, i);
        ArrayList arrayList = new ArrayList();
        Iterator it = ps3VarN0.iterator();
        while (true) {
            os3 os3Var = (os3) it;
            if (!os3Var.Z) {
                ArrayList arrayList2 = new ArrayList(arrayList);
                i81.g1(arrayList2, y57Var);
                return new t47(i81.r1(i81.b1(r55.Y(Integer.valueOf(iB)), arrayList2)), y57Var);
            }
            Object next = os3Var.next();
            if (((Number) next).intValue() != iB) {
                arrayList.add(next);
            }
        }
    }

    public static final hl3 P() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Navigation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(12.93f, 4.26f, 6.15f, 14.99f);
        w86VarE.e(0.34f, 0.83f, -0.51f, 1.66f, -1.33f, 1.29f);
        w86VarE.i(-5.34f, -2.36f);
        w86VarE.e(-0.26f, -0.11f, -0.55f, -0.11f, -0.81f, 0.0f);
        w86VarE.i(-5.34f, 2.36f);
        w86VarE.e(-0.82f, 0.36f, -1.67f, -0.46f, -1.33f, -1.29f);
        w86VarE.i(6.15f, -14.99f);
        w86VarE.e(0.33f, -0.83f, 1.51f, -0.83f, 1.85f, 0.0f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static double Q(g93 g93Var, double[] dArr, double[] dArr2) {
        double d2;
        int iMin = Math.min(dArr.length - 1, dArr2.length);
        double d3 = g93Var.b;
        int i = 0;
        while (true) {
            if (i >= iMin) {
                d2 = d3;
                break;
            }
            if (d3 < dArr[i] || d3 >= dArr[i + 1]) {
                i++;
            } else {
                d2 = dArr2[i] % 360.0d;
                if (d2 < 0.0d) {
                    d2 += 360.0d;
                }
            }
        }
        if (Math.min(dArr.length - 1, dArr2.length) <= 0) {
            d2 = 0.0d;
        }
        double d4 = (d3 + d2) % 360.0d;
        return d4 < 0.0d ? d4 + 360.0d : d4;
    }

    public static final hl3 R() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Share", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(18.0f, 16.08f);
        w86VarD.e(-0.76f, 0.0f, -1.44f, 0.3f, -1.96f, 0.77f);
        w86VarD.h(8.91f, 12.7f);
        w86VarD.e(0.05f, -0.23f, 0.09f, -0.46f, 0.09f, -0.7f);
        w86VarD.l(-0.04f, -0.47f, -0.09f, -0.7f);
        w86VarD.i(7.05f, -4.11f);
        w86VarD.e(0.54f, 0.5f, 1.25f, 0.81f, 2.04f, 0.81f);
        w86VarD.e(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        w86VarD.l(-1.34f, -3.0f, -3.0f, -3.0f);
        w86VarD.l(-3.0f, 1.34f, -3.0f, 3.0f);
        w86VarD.e(0.0f, 0.24f, 0.04f, 0.47f, 0.09f, 0.7f);
        w86VarD.h(8.04f, 9.81f);
        w86VarD.d(7.5f, 9.31f, 6.79f, 9.0f, 6.0f, 9.0f);
        w86VarD.e(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        w86VarD.l(1.34f, 3.0f, 3.0f, 3.0f);
        w86VarD.e(0.79f, 0.0f, 1.5f, -0.31f, 2.04f, -0.81f);
        w86VarD.i(7.12f, 4.16f);
        w86VarD.e(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
        w86VarD.e(0.0f, 1.61f, 1.31f, 2.92f, 2.92f, 2.92f);
        w86VarD.l(2.92f, -1.31f, 2.92f, -2.92f);
        w86VarD.l(-1.31f, -2.92f, -2.92f, -2.92f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static final x42 S(ArrayList arrayList, Map map) {
        map.getClass();
        boolean zIsEmpty = arrayList.isEmpty();
        x42 x42Var = x42.X;
        if (zIsEmpty) {
            return x42Var;
        }
        int size = arrayList.size();
        boolean z = true;
        int i = 0;
        while (true) {
            x42 x42Var2 = x42.h0;
            if (i >= size) {
                return z ? x42Var2 : x42.Y;
            }
            Object obj = arrayList.get(i);
            i++;
            x42 x42Var3 = (x42) map.get((String) obj);
            if (x42Var3 == null) {
                x42Var3 = x42Var;
            }
            if (x42Var3 == x42Var || x42Var3 == x42.Z) {
                break;
            }
            if (x42Var3 != x42Var2) {
                z = false;
            }
        }
        return x42Var;
    }

    public static boolean T() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Huawei")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Huawei")) {
                return false;
            }
        }
        return "HWANE".equalsIgnoreCase(Build.DEVICE);
    }

    public static boolean U() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Nokia")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Nokia")) {
                return false;
            }
        }
        String str3 = Build.DEVICE;
        return "B2N".equalsIgnoreCase(str3) || "B2N_sprout".equalsIgnoreCase(str3);
    }

    public static boolean V() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("OnePlus")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("OnePlus")) {
                return false;
            }
        }
        return "OnePlus6".equalsIgnoreCase(Build.DEVICE);
    }

    public static boolean W() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("OnePlus")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("OnePlus")) {
                return false;
            }
        }
        return "OnePlus6T".equalsIgnoreCase(Build.DEVICE);
    }

    public static boolean X() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Redmi")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Redmi")) {
                return false;
            }
        }
        return "joyeuse".equalsIgnoreCase(Build.DEVICE);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Samsung")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (str2.equalsIgnoreCase("Samsung")) {
                if ("a05s".equalsIgnoreCase(Build.DEVICE)) {
                    String str3 = Build.MODEL;
                    str3.getClass();
                    String upperCase = str3.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    if (rp8.R(upperCase, "SM-A057", false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean Z() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Samsung")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Samsung")) {
                return false;
            }
        }
        return "J7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }

    public static boolean a0() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Samsung")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Samsung")) {
                return false;
            }
        }
        return "ON7XELTE".equalsIgnoreCase(Build.DEVICE) && Build.VERSION.SDK_INT >= 27;
    }

    public static boolean b0() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Samsung")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Samsung")) {
                return false;
            }
        }
        String str3 = Build.DEVICE;
        return "q4q".equalsIgnoreCase(str3) || "SCG16".equalsIgnoreCase(str3) || "SC-55C".equalsIgnoreCase(str3);
    }

    public static double c0(int i) {
        return (d0(i, 0) * 0.0722d) + (d0(i, 8) * 0.7152d) + (d0(i, 16) * 0.2126d);
    }

    public static final double d0(int i, int i2) {
        double d2 = ((i >> i2) & 255) / 255.0d;
        return d2 <= 0.03928d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
    }

    public static final void e(final oh6 oh6Var, final hl3 hl3Var, final g9 g9Var, final f13 f13Var, String str, lf1 lf1Var, final int i, final int i2) {
        String str2;
        int i3;
        b33 b33Var;
        String str3;
        int i4 = oh6Var.c;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1367450781);
        int i5 = i | (b33Var2.g(oh6Var) ? 4 : 2) | (b33Var2.g(hl3Var) ? 32 : 16) | (b33Var2.i(g9Var) ? 256 : 128) | (b33Var2.i(f13Var) ? 2048 : 1024);
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 = i5 | 24576;
            str2 = str;
        } else {
            str2 = str;
            i3 = i5 | (b33Var2.g(str2) ? 16384 : 8192);
        }
        boolean z = true;
        if (b33Var2.S(i3 & 1, (i3 & 9363) != 9362)) {
            String str4 = i6 != 0 ? null : str2;
            boolean z2 = ((i3 & 14) == 4) | ((i3 & 7168) == 2048);
            if ((i3 & 896) != 256 && !b33Var2.i(g9Var)) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objP = b33Var2.P();
            if (z3 || objP == kf1.a) {
                objP = new ci6(f13Var, oh6Var, g9Var);
                b33Var2.k0(objP);
            }
            f13 f13Var2 = (f13) objP;
            if (str4 == null || str4.length() == 0) {
                int i7 = i3;
                str3 = str4;
                b33Var2.b0(38865008);
                qv3.a(un9.i(i4, b33Var2), f13Var2, hl3Var, null, null, false, false, false, 0L, null, null, null, b33Var2, (i7 << 3) & 896, 0, 4088);
                b33Var = b33Var2;
                b33Var.q(false);
            } else {
                b33Var2.b0(38950351);
                str3 = str4;
                qv3.a(un9.i(i4, b33Var2), f13Var2, hl3Var, null, null, false, false, false, 0L, null, null, rw.Y(869387626, new gc1(str4, (byte) 5), b33Var2), b33Var2, (i3 << 3) & 896, 48, 2040);
                b33Var = b33Var2;
                b33Var.q(false);
            }
            str2 = str3;
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final String str5 = str2;
            zb7VarU.d = new v13(hl3Var, g9Var, f13Var, str5, i, i2) { // from class: hi6
                public final /* synthetic */ hl3 Y;
                public final /* synthetic */ g9 Z;
                public final /* synthetic */ f13 h0;
                public final /* synthetic */ String i0;
                public final /* synthetic */ byte j0;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.j0 = i2;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(513);
                    o42.e(this.X, this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0, this.j0);
                    return dj9.a;
                }
            };
        }
    }

    public static double[] e0(double[] dArr, double[][] dArr2) {
        dArr.getClass();
        double d2 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d3 = dArr3[0] * d2;
        double d4 = dArr[1];
        double d5 = (dArr3[1] * d4) + d3;
        double d6 = dArr[2];
        double d7 = (dArr3[2] * d6) + d5;
        double[] dArr4 = dArr2[1];
        double d8 = (dArr4[2] * d6) + (dArr4[1] * d4) + (dArr4[0] * d2);
        double[] dArr5 = dArr2[2];
        return new double[]{d7, d8, (d6 * dArr5[2]) + (d4 * dArr5[1]) + (d2 * dArr5[0])};
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(int i, int i2, long j, lf1 lf1Var, f13 f13Var, hl3 hl3Var, String str, boolean z) {
        hl3 hl3Var2;
        int i3;
        String str2;
        long j2;
        boolean z2;
        long j3;
        boolean z3;
        zb7 zb7VarU;
        int i4;
        boolean z4;
        Object objP;
        hl3Var.getClass();
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(13682603);
        if ((i & 6) == 0) {
            hl3Var2 = hl3Var;
            i3 = (b33Var.g(hl3Var2) ? 4 : 2) | i;
        } else {
            hl3Var2 = hl3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i3 |= b33Var.g(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                j2 = j;
                int i5 = b33Var.f(j2) ? 256 : 128;
                i3 |= i5;
            } else {
                j2 = j;
            }
            i3 |= i5;
        } else {
            j2 = j;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= b33Var.h(z2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= b33Var.i(f13Var) ? 16384 : 8192;
            }
            if (b33Var.S(i3 & 1, (i3 & 9363) == 9362)) {
                b33Var.V();
                j3 = j2;
                z3 = z2;
            } else {
                b33Var.X();
                if ((i & 1) == 0 || b33Var.B()) {
                    if ((i2 & 4) != 0) {
                        j2 = ((k76) b33Var.k(i89.a)).e;
                        i3 &= -897;
                    }
                    if (i6 != 0) {
                        i4 = i3;
                        z4 = false;
                    }
                    b33Var.r();
                    objP = b33Var.P();
                    if (objP == kf1.a) {
                        objP = fo0.h(b33Var);
                    }
                    il5 il5Var = il5.b;
                    ll5 ll5VarH0 = rr5.h0(t32.P(l68.h(l68.f(il5Var, 1.0f), 56.0f), (aq5) objP, Float.valueOf(0.99f), false, null, f13Var, b33Var, ((i4 << 6) & 3670016) | 438, 28), 20.0f, 0.0f, 2);
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.n0();
                    } else {
                        b33Var.l(p74.W0);
                    }
                    nl8.B(b33Var, t.O0, el7VarA);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    fi3.a(hl3Var2, null, l68.m(il5Var, !z4 ? 26.0f : 22.0f), j2, b33Var, (i4 & 14) | 48 | ((i4 << 3) & 7168), 0);
                    d6.j(b33Var, l68.o(il5Var, !z4 ? 12.0f : 16.0f));
                    b89 b89Var = ((dh9) b33Var.k(i89.b)).c;
                    rb2 rb2Var = i89.a;
                    z69.b(str2, new e84(1.0f, true), ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var, (i4 >> 3) & 14, 24960, 110584);
                    b33Var = b33Var;
                    e86 e86Var = di3.a;
                    fi3.a(wl1.f(null, "chevron_right"), null, l68.m(il5Var, 18.0f), ((k76) b33Var.k(rb2Var)).f, b33Var, 432, 0);
                    b33Var.q(true);
                    j3 = j2;
                    z3 = z4;
                } else {
                    b33Var.V();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                }
                i4 = i3;
                z4 = z2;
                b33Var.r();
                objP = b33Var.P();
                if (objP == kf1.a) {
                }
                il5 il5Var2 = il5.b;
                ll5 ll5VarH02 = rr5.h0(t32.P(l68.h(l68.f(il5Var2, 1.0f), 56.0f), (aq5) objP, Float.valueOf(0.99f), false, null, f13Var, b33Var, ((i4 << 6) & 3670016) | 438, 28), 20.0f, 0.0f, 2);
                el7 el7VarA2 = cl7.a(rw.c, t.t0, b33Var, 48);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH02);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                }
                nl8.B(b33Var, t.O0, el7VarA2);
                nl8.B(b33Var, t.N0, sb6VarM2);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode2));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB2);
                fi3.a(hl3Var2, null, l68.m(il5Var2, !z4 ? 26.0f : 22.0f), j2, b33Var, (i4 & 14) | 48 | ((i4 << 3) & 7168), 0);
                d6.j(b33Var, l68.o(il5Var2, !z4 ? 12.0f : 16.0f));
                b89 b89Var2 = ((dh9) b33Var.k(i89.b)).c;
                rb2 rb2Var2 = i89.a;
                z69.b(str2, new e84(1.0f, true), ((k76) b33Var.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var2, b33Var, (i4 >> 3) & 14, 24960, 110584);
                b33Var = b33Var;
                e86 e86Var2 = di3.a;
                fi3.a(wl1.f(null, "chevron_right"), null, l68.m(il5Var2, 18.0f), ((k76) b33Var.k(rb2Var2)).f, b33Var, 432, 0);
                b33Var.q(true);
                j3 = j2;
                z3 = z4;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new sd4(hl3Var, str, j3, z3, f13Var, i, i2);
                return;
            }
            return;
        }
        i3 |= 3072;
        z2 = z;
        if ((i & 24576) == 0) {
        }
        if (b33Var.S(i3 & 1, (i3 & 9363) == 9362)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final hl3 f0(bi6 bi6Var, b33 b33Var) {
        String str;
        e86 e86Var = di3.a;
        bi6Var.getClass();
        switch (bi6Var.ordinal()) {
            case 0:
                str = "playlist_add";
                break;
            case 1:
                str = "share";
                break;
            case 2:
                str = "radio";
                break;
            case 3:
                str = "timer";
                break;
            case 4:
                str = "album";
                break;
            case 5:
                str = "artist";
                break;
            case 6:
                str = "link";
                break;
            case 7:
                str = "image";
                break;
            case 8:
                str = "people";
                break;
            case 9:
                str = "equalizer";
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                str = "sparkles";
                break;
            case DictionaryEntry.READING /* 11 */:
                str = "speed";
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                str = "moon";
                break;
            case 13:
                str = "phone_eq";
                break;
            case 14:
                str = "more_horiz";
                break;
            default:
                k91.d();
                return null;
        }
        Object objP = b33Var.P();
        if (objP == kf1.a) {
            objP = new ou5((byte) 28);
            b33Var.k0(objP);
        }
        return di3.a(str, (f13) objP);
    }

    public static final void g(String str, ll5 ll5Var, p08 p08Var, String str2, boolean z, lf1 lf1Var, int i, int i2) {
        int i3;
        String str3;
        boolean z2;
        int i4;
        String str4;
        ll5Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1357067045);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.g(p08Var) ? 256 : 128;
        }
        boolean z3 = false;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                if ((i2 & 8) != 0) {
                    i4 = i3 & (-7169);
                    str4 = str;
                } else {
                    i4 = i3;
                    str4 = str2;
                }
                if ((i2 & 16) == 0) {
                    z3 = z;
                }
            } else {
                b33Var.V();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                z3 = z;
                i4 = i3;
                str4 = str2;
            }
            b33Var.r();
            gf8.D(str, ll5Var, 0.0f, p08Var, b33Var, (i4 & 126) | ((i4 << 3) & 7168), 4);
            str3 = str4;
            z2 = z3;
        } else {
            b33Var.V();
            str3 = str2;
            z2 = z;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new td4(str, ll5Var, p08Var, str3, z2, i, i2);
        }
    }

    public static final void h(oe0 oe0Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1560984141);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(oe0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            gf8.b(oe0Var, f13Var, b33Var, i2 & 126);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rd4(oe0Var, f13Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static kp4 h0(x34 x34Var) {
        long j;
        if (x34Var == null) {
            return kp4.f;
        }
        long j2 = 100;
        if (1 >= 100) {
            j = 100;
        } else {
            long j3 = 100 % 1;
            if (j3 < 0) {
                j3++;
            }
            long j4 = 1 % 1;
            if (j4 < 0) {
                j4++;
            }
            long j5 = (j3 - j4) % 1;
            if (j5 < 0) {
                j5++;
            }
            j = 100 - j5;
        }
        Long lA = yo4.a(x34Var, "queueMax");
        Long l = null;
        if (lA != null) {
            long jLongValue = lA.longValue();
            if (jLongValue > j || 1 > jLongValue) {
                lA = null;
            }
        }
        int iLongValue = lA != null ? (int) lA.longValue() : 20;
        long j6 = 1048576;
        if (4096 < 1048576) {
            long j7 = 1048576 % 1;
            if (j7 < 0) {
                j7++;
            }
            long j8 = 4096 % 1;
            if (j8 < 0) {
                j8++;
            }
            long j9 = (j7 - j8) % 1;
            if (j9 < 0) {
                j9++;
            }
            j6 = 1048576 - j9;
        }
        Long lA2 = yo4.a(x34Var, "frameBytes");
        if (lA2 != null) {
            long jLongValue2 = lA2.longValue();
            if (jLongValue2 > j6 || 4096 > jLongValue2) {
                lA2 = null;
            }
        }
        int iLongValue2 = lA2 != null ? (int) lA2.longValue() : 8192;
        long j10 = 120000;
        if (0 < 120000) {
            long j11 = 120000 % 1;
            if (j11 < 0) {
                j11++;
            }
            long j12 = 0 % 1;
            if (j12 < 0) {
                j12++;
            }
            long j13 = (j11 - j12) % 1;
            if (j13 < 0) {
                j13++;
            }
            j10 = 120000 - j13;
        }
        Long lA3 = yo4.a(x34Var, "suggestEveryMs");
        if (lA3 != null) {
            long jLongValue3 = lA3.longValue();
            if (jLongValue3 > j10 || 0 > jLongValue3) {
                lA3 = null;
            }
        }
        long jLongValue4 = lA3 != null ? lA3.longValue() : 5000L;
        if (1 < 100) {
            long j14 = 100 % 1;
            if (j14 < 0) {
                j14++;
            }
            long j15 = 1 % 1;
            if (j15 < 0) {
                j15++;
            }
            long j16 = (j14 - j15) % 1;
            if (j16 < 0) {
                j16++;
            }
            j2 = 100 - j16;
        }
        Long lA4 = yo4.a(x34Var, "suggestPerUser");
        if (lA4 != null) {
            long jLongValue5 = lA4.longValue();
            if (jLongValue5 > j2 || 1 > jLongValue5) {
                lA4 = null;
            }
        }
        Integer numValueOf = lA4 != null ? Integer.valueOf((int) lA4.longValue()) : null;
        long j17 = 500;
        if (1 < 500) {
            long j18 = 500 % 1;
            if (j18 < 0) {
                j18++;
            }
            long j19 = 1 % 1;
            if (j19 < 0) {
                j19++;
            }
            long j20 = (j18 - j19) % 1;
            if (j20 < 0) {
                j20++;
            }
            j17 = 500 - j20;
        }
        Long lA5 = yo4.a(x34Var, "suggestionsMax");
        if (lA5 != null) {
            long jLongValue6 = lA5.longValue();
            if (jLongValue6 <= j17 && 1 <= jLongValue6) {
                l = lA5;
            }
        }
        return new kp4(iLongValue, iLongValue2, jLongValue4, numValueOf, l != null ? (int) l.longValue() : 30);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(final wb4 wb4Var, float f2, float f3, lf1 lf1Var, final int i, final int i2) {
        int i3;
        float f4;
        int i4;
        float f5;
        final float f6;
        final float f7;
        zb7 zb7VarU;
        v13 v13Var;
        wb4Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(114361852);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(pe0.a) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(wb4Var) ? 32 : 16;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                f4 = f2;
                i3 |= b33Var.d(f4) ? 256 : 128;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    f5 = f3;
                    i3 |= b33Var.d(f5) ? 2048 : 1024;
                }
                if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
                    f6 = i5 != 0 ? 0.0f : f4;
                    float f8 = i4 == 0 ? f5 : 0.0f;
                    Object objP = b33Var.P();
                    zh0 zh0Var = kf1.a;
                    if (objP == zh0Var) {
                        objP = o98.b(new yv(wb4Var, (byte) 9));
                        b33Var.k0(objP);
                    }
                    pj8 pj8Var = (pj8) objP;
                    Object objP2 = b33Var.P();
                    if (objP2 == zh0Var) {
                        objP2 = o98.b(new yv(wb4Var, (byte) 10));
                        b33Var.k0(objP2);
                    }
                    pj8 pj8Var2 = (pj8) objP2;
                    if (((Number) pj8Var.getValue()).intValue() <= 15 || ((Number) pj8Var2.getValue()).intValue() == 0 || ((Number) pj8Var2.getValue()).intValue() >= ((Number) pj8Var.getValue()).intValue()) {
                        final float f9 = f8;
                        zb7VarU = b33Var.u();
                        if (zb7VarU != null) {
                            final byte b2 = 0;
                            v13Var = new v13() { // from class: ud4
                                @Override // defpackage.v13
                                public final Object l(Object obj, Object obj2) {
                                    byte b3 = b2;
                                    dj9 dj9Var = dj9.a;
                                    int i6 = i;
                                    switch (b3) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            int iT0 = o42.t0(i6 | 1);
                                            o42.i(wb4Var, f6, f9, (lf1) obj, iT0, i2);
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            int iT02 = o42.t0(i6 | 1);
                                            o42.i(wb4Var, f6, f9, (lf1) obj, iT02, i2);
                                            break;
                                    }
                                    return dj9Var;
                                }
                            };
                            zb7VarU.d = v13Var;
                            return;
                        }
                        return;
                    }
                    int i6 = i3 & 112;
                    boolean z = i6 == 32;
                    Object objP3 = b33Var.P();
                    byte b3 = 3;
                    if (z || objP3 == zh0Var) {
                        objP3 = new wz3(wb4Var, pj8Var, pj8Var2, b3);
                        b33Var.k0(objP3);
                    }
                    f13 f13Var = (f13) objP3;
                    boolean z2 = i6 == 32;
                    Object objP4 = b33Var.P();
                    if (z2 || objP4 == zh0Var) {
                        objP4 = new vd4(wb4Var, pj8Var, null);
                        b33Var.k0(objP4);
                    }
                    v13 v13Var2 = (v13) objP4;
                    int i7 = i3 & 14;
                    int i8 = i3 << 3;
                    A(f13Var, v13Var2, f6, f8, b33Var, i7 | (i8 & 7168) | (i8 & 57344));
                    f7 = f8;
                } else {
                    b33Var.V();
                    f6 = f4;
                    f7 = f5;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b4 = 1;
                    v13Var = new v13() { // from class: ud4
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b32 = b4;
                            dj9 dj9Var = dj9.a;
                            int i62 = i;
                            switch (b32) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT0 = o42.t0(i62 | 1);
                                    o42.i(wb4Var, f6, f7, (lf1) obj, iT0, i2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT02 = o42.t0(i62 | 1);
                                    o42.i(wb4Var, f6, f7, (lf1) obj, iT02, i2);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                    return;
                }
                return;
            }
            i3 |= 3072;
            f5 = f3;
            if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        f4 = f2;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        f5 = f3;
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:85:0x020c
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:195)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:62)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x046d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d4  */
    /* JADX WARN: Type inference failed for: r0v38, types: [ka4] */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v75, types: [android.content.res.ColorStateList] */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r44v0 */
    /* JADX WARN: Type inference failed for: r44v1 */
    /* JADX WARN: Type inference failed for: r44v2, types: [nf0] */
    /* JADX WARN: Type inference failed for: r44v3 */
    /* JADX WARN: Type inference failed for: r46v0 */
    /* JADX WARN: Type inference failed for: r46v1 */
    /* JADX WARN: Type inference failed for: r46v2, types: [nf0] */
    /* JADX WARN: Type inference failed for: r46v3 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final defpackage.d76 i0(int r55, defpackage.lf1 r56) throws org.xmlpull.v1.XmlPullParserException, android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o42.i0(int, lf1):d76");
    }

    public static final void j(String str, ll5 ll5Var, lf1 lf1Var, int i) {
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(825259089);
        int i2 = (b33Var.g(str) ? 4 : 2) | i | 48;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 & 126;
            il5 il5Var = il5.b;
            gf8.e(str, il5Var, b33Var, i3, 0);
            ll5Var = il5Var;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wc0(str, ll5Var, i, (byte) 2);
        }
    }

    public static final e99 j0(int i, List list) {
        Object next;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((e99) obj).b >= i) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        Object next2 = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i2 = ((e99) next).b;
                do {
                    Object next3 = it.next();
                    int i3 = ((e99) next3).b;
                    if (i2 > i3) {
                        next = next3;
                        i2 = i3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        e99 e99Var = (e99) next;
        if (e99Var != null) {
            return e99Var;
        }
        Iterator it2 = list.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                int i4 = ((e99) next2).b;
                do {
                    Object next4 = it2.next();
                    int i5 = ((e99) next4).b;
                    if (i4 < i5) {
                        next2 = next4;
                        i4 = i5;
                    }
                } while (it2.hasNext());
            }
        }
        return (e99) next2;
    }

    public static final void k(oe0 oe0Var, final hl3 hl3Var, final String str, float f2, boolean z, final f13 f13Var, lf1 lf1Var, final int i) {
        int i2;
        oe0 oe0Var2;
        boolean z2;
        final float f3;
        hl3Var.getClass();
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1662477210);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(oe0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(hl3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.d(f2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var.h(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var.i(f13Var) ? 131072 : 65536;
        }
        if (b33Var.S(i2 & 1, (74899 & i2) != 74898)) {
            oe0Var2 = oe0Var;
            z2 = z;
            gf8.h(oe0Var2, z2, f2, null, rw.Y(-250268642, new z6((Object) hl3Var, (Object) str, f13Var, (byte) 14), b33Var), b33Var, (i2 & 14) | 24576 | ((i2 >> 9) & 112) | ((i2 >> 3) & 896), 4);
            f3 = f2;
        } else {
            oe0Var2 = oe0Var;
            z2 = z;
            f3 = f2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final boolean z3 = z2;
            final oe0 oe0Var3 = oe0Var2;
            zb7VarU.d = new v13() { // from class: fd4
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    o42.k(oe0Var3, hl3Var, str, f3, z3, f13Var, (lf1) obj, o42.t0(i | 1));
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c1 A[PHI: r14 r15
      0x02c1: PHI (r14v4 java.util.List) = (r14v3 java.util.List), (r14v5 java.util.List) binds: [B:103:0x0275, B:116:0x02bf] A[DONT_GENERATE, DONT_INLINE]
      0x02c1: PHI (r15v6 int) = (r15v5 int), (r15v7 int) binds: [B:103:0x0275, B:116:0x02bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x043a  */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1, types: [int] */
    /* JADX WARN: Type inference failed for: r38v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k0(ViewStructure viewStructure, p74 p74Var, AutofillId autofillId, String str, sc7 sc7Var) {
        int i;
        boolean z;
        long j;
        long j2;
        char c2;
        long j3;
        boolean zBooleanValue;
        hh hhVar;
        cp cpVar;
        fi fiVar;
        tb9 tb9Var;
        zi7 zi7Var;
        boolean z2;
        rj1 rj1Var;
        Boolean bool;
        boolean z3;
        Integer num;
        Object obj;
        List list;
        boolean z4;
        String strG0;
        String[] strArrR;
        String[] strArrR2;
        int i2;
        int i3;
        boolean z5;
        hh hhVar2;
        tb9 tb9Var2;
        cp cpVar2;
        fi fiVar2;
        zi7 zi7Var2;
        boolean z6;
        vw7 vw7Var = tw7.a;
        vw7 vw7Var2 = kw7.a;
        lw7 lw7VarW = p74Var.w();
        boolean z7 = true;
        if (lw7VarW != null) {
            tq5 tq5Var = lw7VarW.X;
            j = 128;
            Object[] objArr = tq5Var.b;
            Object[] objArr2 = tq5Var.c;
            long[] jArr = tq5Var.a;
            j2 = 255;
            int length = jArr.length - 2;
            i = 2;
            if (length >= 0) {
                zBooleanValue = true;
                int i4 = 0;
                hhVar2 = null;
                z2 = false;
                tb9Var2 = null;
                cpVar2 = null;
                fiVar2 = null;
                rj1Var = null;
                bool = null;
                zi7Var2 = null;
                z3 = false;
                num = null;
                obj = null;
                c2 = 7;
                while (true) {
                    long j4 = jArr[i4];
                    j3 = -9187201950435737472L;
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j4 & 255) < 128) {
                                int i7 = (i4 << 3) + i6;
                                Object obj2 = objArr[i7];
                                Object obj3 = objArr2[i7];
                                vw7 vw7Var3 = (vw7) obj2;
                                if (tt3.o0(vw7Var3, tw7.s)) {
                                    obj3.getClass();
                                    hhVar2 = (hh) obj3;
                                } else if (tt3.o0(vw7Var3, tw7.a)) {
                                    obj3.getClass();
                                    String str2 = (String) i81.L0((List) obj3);
                                    if (str2 != null) {
                                        viewStructure.setContentDescription(str2);
                                    }
                                } else if (tt3.o0(vw7Var3, tw7.r)) {
                                    obj3.getClass();
                                    rj1Var = (rj1) obj3;
                                } else if (tt3.o0(vw7Var3, tw7.t)) {
                                    obj3.getClass();
                                    fiVar2 = (fi) obj3;
                                } else if (tt3.o0(vw7Var3, tw7.H)) {
                                    obj3.getClass();
                                    cpVar2 = (cp) obj3;
                                } else if (tt3.o0(vw7Var3, tw7.l)) {
                                    obj3.getClass();
                                    viewStructure.setFocused(((Boolean) obj3).booleanValue());
                                } else if (tt3.o0(vw7Var3, tw7.S)) {
                                    obj3.getClass();
                                    num = (Integer) obj3;
                                } else if (tt3.o0(vw7Var3, tw7.O)) {
                                    z3 = z7;
                                } else if (tt3.o0(vw7Var3, tw7.o)) {
                                    obj3.getClass();
                                    zBooleanValue = ((Boolean) obj3).booleanValue();
                                } else if (tt3.o0(vw7Var3, tw7.A)) {
                                    obj3.getClass();
                                    zi7Var2 = (zi7) obj3;
                                } else if (tt3.o0(vw7Var3, tw7.L)) {
                                    obj3.getClass();
                                    bool = (Boolean) obj3;
                                } else if (tt3.o0(vw7Var3, tw7.M)) {
                                    obj3.getClass();
                                    tb9Var2 = (tb9) obj3;
                                } else if (tt3.o0(vw7Var3, kw7.b)) {
                                    viewStructure.setClickable(z7);
                                } else if (tt3.o0(vw7Var3, kw7.c)) {
                                    viewStructure.setLongClickable(z7);
                                } else if (tt3.o0(vw7Var3, kw7.w)) {
                                    viewStructure.setFocusable(z7);
                                } else if (tt3.o0(vw7Var3, kw7.k)) {
                                    z2 = z7;
                                }
                                z6 = z7;
                                if (Build.VERSION.SDK_INT >= 34 && tt3.o0(vw7Var3, y06.x)) {
                                    obj = obj3;
                                }
                            } else {
                                z6 = z7;
                            }
                            j4 >>= 8;
                            i6++;
                            z7 = z6;
                        }
                        z5 = z7;
                        z5 = z5;
                        if (i5 != 8) {
                            break;
                        }
                    } else {
                        z5 = z7;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    z7 = z5 ? 1 : 0;
                }
            } else {
                z5 = true;
                c2 = 7;
                j3 = -9187201950435737472L;
                zBooleanValue = true;
                hhVar2 = null;
                z2 = false;
                tb9Var2 = null;
                cpVar2 = null;
                fiVar2 = null;
                rj1Var = null;
                bool = null;
                zi7Var2 = null;
                z3 = false;
                num = null;
                obj = null;
            }
            hhVar = hhVar2;
            tb9Var = tb9Var2;
            cpVar = cpVar2;
            fiVar = fiVar2;
            zi7Var = zi7Var2;
            z = z5;
        } else {
            i = 2;
            z = 1;
            j = 128;
            j2 = 255;
            c2 = 7;
            j3 = -9187201950435737472L;
            zBooleanValue = true;
            hhVar = null;
            cpVar = null;
            fiVar = null;
            tb9Var = null;
            zi7Var = null;
            z2 = false;
            rj1Var = null;
            bool = null;
            z3 = false;
            num = null;
            obj = null;
        }
        lw7 lw7VarW2 = p74Var.w();
        if (lw7VarW2 != null && lw7VarW2.Z && !lw7VarW2.h0) {
            lw7 lw7Var = new lw7();
            lw7Var.Z = lw7VarW2.Z;
            lw7Var.h0 = lw7VarW2.h0;
            lw7Var.X.j(lw7VarW2.X);
            lq5 lq5Var = new lq5(((dr5) ((jq5) p74Var.n()).Y).Z);
            lq5Var.c(p74Var.n());
            while (lq5Var.j()) {
                p74 p74Var2 = (p74) lq5Var.l(lq5Var.b - 1);
                lw7 lw7VarW3 = p74Var2.w();
                if (lw7VarW3 != null && !lw7VarW3.Z) {
                    lw7Var.c(lw7VarW3);
                    if (!lw7VarW3.h0) {
                        lq5Var.c(p74Var2.n());
                    }
                }
            }
            lw7VarW2 = lw7Var;
        }
        if (lw7VarW2 != null) {
            tq5 tq5Var2 = lw7VarW2.X;
            Object[] objArr3 = tq5Var2.b;
            Object[] objArr4 = tq5Var2.c;
            long[] jArr2 = tq5Var2.a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i8 = 8;
                list = null;
                int i9 = 0;
                while (true) {
                    long j5 = jArr2[i9];
                    long[] jArr3 = jArr2;
                    Object[] objArr5 = objArr3;
                    if ((((~j5) << c2) & j5 & j3) != j3) {
                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                        int i11 = 0;
                        while (i11 < i10) {
                            if ((j5 & j2) < j) {
                                int i12 = (i9 << 3) + i11;
                                Object obj4 = objArr5[i12];
                                Object obj5 = objArr4[i12];
                                i3 = i8;
                                vw7 vw7Var4 = (vw7) obj4;
                                i2 = i11;
                                if (tt3.o0(vw7Var4, tw7.j)) {
                                    viewStructure.setEnabled(false);
                                } else if (tt3.o0(vw7Var4, tw7.D)) {
                                    obj5.getClass();
                                    list = (List) obj5;
                                }
                            } else {
                                i2 = i11;
                                i3 = i8;
                            }
                            j5 >>= i3;
                            i11 = i2 + 1;
                            i8 = i3;
                        }
                        if (i10 != i8) {
                            break;
                        }
                        int i13 = i9;
                        if (i13 == length2) {
                            break;
                        }
                        i9 = i13 + 1;
                        objArr3 = objArr5;
                        jArr2 = jArr3;
                    }
                }
            } else {
                list = null;
            }
        }
        Integer numValueOf = Integer.valueOf(p74Var.Y);
        if (p74Var.u() == null) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : -1;
        viewStructure.setAutofillId(autofillId, iIntValue);
        viewStructure.setId(iIntValue, str, null, null);
        Integer numValueOf2 = hhVar != null ? Integer.valueOf(hhVar.a) : z2 ? Integer.valueOf((int) z) : tb9Var != null ? Integer.valueOf(i) : null;
        if (numValueOf2 != null) {
            viewStructure.setAutofillType(numValueOf2.intValue());
        }
        if (cpVar != null) {
            viewStructure.setAutofillValue(AutofillValue.forText(rr5.v0(cpVar.Y)));
        }
        if (fiVar != null) {
            viewStructure.setAutofillValue(fiVar.a);
        }
        if (rj1Var != null && (strArrR2 = y06.R(rj1Var)) != null) {
            viewStructure.setAutofillHints(strArrR2);
        }
        p74 p74Var3 = (p74) sc7Var.a.b(p74Var.Y);
        if (p74Var3 != null && p74Var3.k0 != -4) {
            yy2 yy2Var = sc7Var.c;
            int iD = sc7Var.d(p74Var3);
            long[] jArr4 = (long[]) yy2Var.Z;
            long j6 = jArr4[iD];
            long j7 = jArr4[iD + 1];
            int i14 = (int) (j6 >> 32);
            int i15 = (int) j6;
            viewStructure.setDimens(i14, i15, 0, 0, ((int) (j7 >> 32)) - i14, ((int) j7) - i15);
        }
        if (bool != null) {
            viewStructure.setSelected(bool.booleanValue());
        }
        if (tb9Var != null) {
            viewStructure.setCheckable(z);
            viewStructure.setChecked(tb9Var == tb9.X);
        } else if (bool != null && (zi7Var == null || zi7Var.a != 4)) {
            viewStructure.setCheckable(true);
            viewStructure.setChecked(bool.booleanValue());
        }
        rj1.a.getClass();
        String[] strArrR3 = y06.R(qj1.b);
        strArrR3.getClass();
        if (strArrR3.length == 0) {
            w57.n("Array is empty.");
            return;
        }
        String str3 = strArrR3[0];
        if (rj1Var != null && (strArrR = y06.R(rj1Var)) != null) {
            boolean zV0 = rt.v0(strArrR, str3);
            z4 = true;
            boolean z8 = zV0;
            boolean z9 = (!z3 || z8) ? z4 : false;
            viewStructure.setDataIsSensitive((!z9 || zBooleanValue) ? z4 : false);
            viewStructure.setVisibility(((yv5) p74Var.J0.e).J1() ? 4 : 0);
            if (list != null) {
                int size = list.size();
                String str4 = "";
                for (int i16 = 0; i16 < size; i16++) {
                    str4 = ((Object) str4) + ((cp) list.get(i16)).Y + "\n";
                }
                viewStructure.setText(str4);
                viewStructure.setClassName("android.widget.TextView");
            }
            if (((jq5) p74Var.n()).isEmpty() && zi7Var != null && (strG0 = a52.g0(zi7Var.a)) != null) {
                viewStructure.setClassName(strG0);
            }
            if (z2) {
                viewStructure.setClassName("android.widget.EditText");
                if (Build.VERSION.SDK_INT >= 28 && num != null) {
                    viewStructure.setMaxTextLength(num.intValue());
                }
                if (z9) {
                    viewStructure.setInputType(129);
                }
            }
            if (Build.VERSION.SDK_INT >= 35 || obj == null) {
            }
            df5.b();
            return;
        }
        z4 = true;
        if (z3) {
        }
        viewStructure.setDataIsSensitive((!z9 || zBooleanValue) ? z4 : false);
        viewStructure.setVisibility(((yv5) p74Var.J0.e).J1() ? 4 : 0);
        if (list != null) {
        }
        if (((jq5) p74Var.n()).isEmpty()) {
            viewStructure.setClassName(strG0);
        }
        if (z2) {
        }
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static final void l(String str, boolean z, f13 f13Var, lf1 lf1Var, int i) {
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1753072212);
        int i2 = (b33Var.g(str) ? 4 : 2) | i | (b33Var.h(z) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            gf8.B(str, z, null, f13Var, b33Var, (i2 & 126) | ((i2 << 3) & 7168));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y10(str, z, f13Var, i, (byte) 5);
        }
    }

    public static int m(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 4;
        }
        if (i == 3) {
            return 5;
        }
        if (i != 4) {
            return i != 5 ? 2 : 7;
        }
        return 6;
    }

    public static final List m0(rm7 rm7Var) {
        int iN = y12.N(rm7Var, "id");
        int iN2 = y12.N(rm7Var, "seq");
        int iN3 = y12.N(rm7Var, "from");
        int iN4 = y12.N(rm7Var, "to");
        jk4 jk4VarI = r55.I();
        while (rm7Var.u0()) {
            jk4VarI.add(new gx2((int) rm7Var.getLong(iN), (int) rm7Var.getLong(iN2), rm7Var.X(iN3), rm7Var.X(iN4)));
        }
        return i81.j1(r55.A(jk4VarI));
    }

    public static final long n(int i) {
        if (!(i > 0)) {
            jq3.a("The span value should be higher than 0");
        }
        return i;
    }

    public static final px8 n0(pm7 pm7Var, String str, boolean z) {
        rm7 rm7VarZ0 = pm7Var.z0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iN = y12.N(rm7VarZ0, "seqno");
            int iN2 = y12.N(rm7VarZ0, "cid");
            int iN3 = y12.N(rm7VarZ0, "name");
            int iN4 = y12.N(rm7VarZ0, "desc");
            if (iN != -1 && iN2 != -1 && iN3 != -1 && iN4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (rm7VarZ0.u0()) {
                    if (((int) rm7VarZ0.getLong(iN2)) >= 0) {
                        int i = (int) rm7VarZ0.getLong(iN);
                        String strX = rm7VarZ0.X(iN3);
                        String str2 = rm7VarZ0.getLong(iN4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i), strX);
                        linkedHashMap2.put(Integer.valueOf(i), str2);
                    }
                }
                List listK1 = i81.k1(linkedHashMap.entrySet(), new sg5((byte) 28));
                ArrayList arrayList = new ArrayList(j81.r0(listK1, 10));
                Iterator it = listK1.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listS1 = i81.s1(arrayList);
                List listK12 = i81.k1(linkedHashMap2.entrySet(), new sg5((byte) 29));
                ArrayList arrayList2 = new ArrayList(j81.r0(listK12, 10));
                Iterator it2 = listK12.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                px8 px8Var = new px8(str, z, listS1, i81.s1(arrayList2));
                r55.D(rm7VarZ0, null);
                return px8Var;
            }
            r55.D(rm7VarZ0, null);
            return null;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(String str, String str2, ce1 ce1Var, ll5 ll5Var, x13 x13Var, x13 x13Var2, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i, int i2) {
        ll5 ll5Var2;
        int i3;
        x13 x13Var3;
        int i4;
        x13 x13Var4;
        int i5;
        f13 f13Var3;
        int i6;
        int i7;
        ce1 ce1Var2;
        b33 b33Var;
        ll5 ll5Var3;
        f13 f13Var4;
        zb7 zb7VarU;
        int i8;
        str.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(245574418);
        int i9 = (b33Var2.g(str) ? 4 : 2) | i | (b33Var2.g(str2) ? 32 : 16);
        int i10 = i2 & 8;
        if (i10 != 0) {
            i9 |= 3072;
        } else {
            if ((i & 3072) == 0) {
                ll5Var2 = ll5Var;
                i9 |= b33Var2.g(ll5Var2) ? 2048 : 1024;
            }
            i3 = i2 & 32;
            if (i3 == 0) {
                i9 |= 196608;
            } else {
                if ((196608 & i) == 0) {
                    x13Var3 = x13Var;
                    i9 |= b33Var2.i(x13Var3) ? 131072 : 65536;
                }
                i4 = i2 & 64;
                if (i4 == 0) {
                    if ((1572864 & i) == 0) {
                        x13Var4 = x13Var2;
                        i9 |= b33Var2.i(x13Var4) ? 1048576 : 524288;
                    }
                    int i11 = i9 | (!b33Var2.i(f13Var) ? 8388608 : 4194304);
                    i5 = i2 & 256;
                    if (i5 == 0) {
                        i6 = i11 | 100663296;
                        f13Var3 = f13Var2;
                    } else {
                        f13Var3 = f13Var2;
                        i6 = i11 | (b33Var2.i(f13Var3) ? 67108864 : 33554432);
                    }
                    i7 = i6;
                    if (b33Var2.S(i7 & 1, (38339731 & i6) == 38339730)) {
                        ce1Var2 = ce1Var;
                        b33Var = b33Var2;
                        b33Var.V();
                        ll5Var3 = ll5Var2;
                        f13Var4 = f13Var3;
                    } else {
                        if (i10 != 0) {
                            ll5Var3 = il5.b;
                            i8 = i5;
                        } else {
                            i8 = i5;
                            ll5Var3 = ll5Var2;
                        }
                        x13 x13Var5 = i3 != 0 ? k75.h : x13Var3;
                        if (i4 != 0) {
                            x13Var4 = k75.i;
                        }
                        f13 f13Var5 = i8 != 0 ? null : f13Var3;
                        ce1Var2 = ce1Var;
                        b33Var = b33Var2;
                        gf8.F(str, str2, ll5Var3, null, 0.0f, 0.0f, x13Var5, rw.Y(418136243, new w(ce1Var2, x13Var4, (byte) 14), b33Var2), f13Var5, f13Var, b33Var, (i7 & 14) | 12582912 | (i7 & 112) | ((i7 >> 3) & 896) | (3670016 & (i7 << 3)) | (i7 & 234881024) | (1879048192 & (i7 << 6)), 56);
                        x13Var3 = x13Var5;
                        f13Var4 = f13Var5;
                    }
                    x13 x13Var6 = x13Var4;
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new nd4(str, str2, ce1Var2, ll5Var3, x13Var3, x13Var6, f13Var, f13Var4, i, i2);
                        return;
                    }
                    return;
                }
                i9 |= 1572864;
                x13Var4 = x13Var2;
                int i112 = i9 | (!b33Var2.i(f13Var) ? 8388608 : 4194304);
                i5 = i2 & 256;
                if (i5 == 0) {
                }
                i7 = i6;
                if (b33Var2.S(i7 & 1, (38339731 & i6) == 38339730)) {
                }
                x13 x13Var62 = x13Var4;
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            x13Var3 = x13Var;
            i4 = i2 & 64;
            if (i4 == 0) {
            }
            x13Var4 = x13Var2;
            int i1122 = i9 | (!b33Var2.i(f13Var) ? 8388608 : 4194304);
            i5 = i2 & 256;
            if (i5 == 0) {
            }
            i7 = i6;
            if (b33Var2.S(i7 & 1, (38339731 & i6) == 38339730)) {
            }
            x13 x13Var622 = x13Var4;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        ll5Var2 = ll5Var;
        i3 = i2 & 32;
        if (i3 == 0) {
        }
        x13Var3 = x13Var;
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        x13Var4 = x13Var2;
        int i11222 = i9 | (!b33Var2.i(f13Var) ? 8388608 : 4194304);
        i5 = i2 & 256;
        if (i5 == 0) {
        }
        i7 = i6;
        if (b33Var2.S(i7 & 1, (38339731 & i6) == 38339730)) {
        }
        x13 x13Var6222 = x13Var4;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final pj8 o0(bq bqVar, lf1 lf1Var) {
        bqVar.getClass();
        boolean zG = ((b33) lf1Var).g(bqVar);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = bqVar.a().p().a();
            b33Var.k0(objP);
        }
        zq5 zq5VarM = m52.m((js2) objP, ge2.X, b33Var, 48, 6);
        Object objP2 = b33Var.P();
        if (objP2 == zh0Var) {
            objP2 = o98.b(new hq(zq5VarM, (byte) 2));
            b33Var.k0(objP2);
        }
        return (pj8) objP2;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(final boolean z, final boolean z2, final f13 f13Var, final f13 f13Var2, final f13 f13Var3, boolean z3, x13 x13Var, lf1 lf1Var, final int i, final int i2) {
        boolean z4;
        int i3;
        int i4;
        x13 x13Var2;
        x13 x13Var3;
        b33 b33Var;
        zb7 zb7VarU;
        boolean z5;
        x13 x13Var4;
        gl7 gl7Var;
        boolean z6;
        int i5;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2050775009);
        int i6 = (b33Var2.h(z) ? 4 : 2) | i | (b33Var2.h(z2) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128) | (b33Var2.i(f13Var2) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i6 |= b33Var2.i(f13Var3) ? 16384 : 8192;
        }
        int i7 = i2 & 32;
        if (i7 == 0) {
            if ((196608 & i) == 0) {
                z4 = z3;
                i6 |= b33Var2.h(z4) ? 131072 : 65536;
            }
            i3 = i2 & 64;
            if (i3 == 0) {
                i4 = i6 | 1572864;
                x13Var2 = x13Var;
            } else {
                x13 x13Var5 = x13Var;
                i4 = i6 | (b33Var2.i(x13Var5) ? 1048576 : 524288);
                x13Var2 = x13Var5;
            }
            if (b33Var2.S(i4 & 1, (599187 & i4) == 599186)) {
                b33Var2.V();
                b33Var = b33Var2;
                x13Var3 = x13Var2;
            } else {
                boolean z7 = i7 != 0 ? true : z4;
                x13 x13Var6 = i3 != 0 ? k75.k : x13Var2;
                il5 il5Var = il5.b;
                ll5 ll5VarC = l68.f(il5Var, 1.0f).c(z7 ? rr5.i0(il5Var, 20.0f, 20.0f, 20.0f, 12.0f) : il5Var);
                el7 el7VarA = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.t0, b33Var2, 54);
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
                String strI = un9.i(z ? R.string.library_pause : R.string.library_play, b33Var2);
                gl7 gl7Var2 = gl7.a;
                gf8.l(strI, gl7Var2.a(il5Var, 1.0f, true), z ? l80.K(tq1.h, "pause") : l80.U(), false, z2, 0.0f, 0.0f, f13Var, b33Var2, ((i4 << 9) & 57344) | ((i4 << 15) & 29360128), 104);
                b33 b33Var3 = b33Var2;
                if (f13Var2 != null) {
                    b33Var3.b0(-682844937);
                    gl7Var = gl7Var2;
                    z5 = true;
                    z6 = false;
                    i5 = i4;
                    x13Var4 = x13Var6;
                    z(l80.X(), un9.i(R.string.library_shuffle, b33Var3), z2, f13Var2, b33Var3, ((i4 << 3) & 896) | (i4 & 7168));
                } else {
                    z5 = true;
                    x13Var4 = x13Var6;
                    gl7Var = gl7Var2;
                    z6 = false;
                    i5 = i4;
                    b33Var3.b0(306729925);
                }
                b33Var3.q(z6);
                x13Var4.d(gl7Var, b33Var3, Integer.valueOf(6 | ((i5 >> 15) & 112)));
                if (f13Var3 != null) {
                    b33Var3.b0(-682840624);
                    z(l80.K(null, "more_horiz"), un9.i(R.string.library_more, b33Var3), true, f13Var3, b33Var3, ((i5 >> 3) & 7168) | 384);
                } else {
                    b33Var3.b0(306856901);
                }
                b33Var3.q(z6);
                b33Var3.q(z5);
                z4 = z7;
                b33Var = b33Var3;
                x13Var3 = x13Var4;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                final boolean z8 = z4;
                final x13 x13Var7 = x13Var3;
                zb7VarU.d = new v13() { // from class: md4
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        o42.p(z, z2, f13Var, f13Var2, f13Var3, z8, x13Var7, (lf1) obj, o42.t0(i | 1), i2);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i6 |= 196608;
        z4 = z3;
        i3 = i2 & 64;
        if (i3 == 0) {
        }
        if (b33Var2.S(i4 & 1, (599187 & i4) == 599186)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void p0(Context context, g9 g9Var, List list, fc5 fc5Var) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (tt3.o0(((oh6) next).a, "share_song_card")) {
                    break;
                }
            }
        }
        oh6 oh6Var = (oh6) next;
        if (oh6Var == null) {
            tt3.M0(context, fc5Var);
        } else {
            try {
                oh6Var.d.b(g9Var);
            } catch (Throwable unused) {
            }
        }
    }

    public static qo2 q(v86 v86Var, ap2 ap2Var, String str, j77 j77Var, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            j77Var = null;
        }
        return new qo2(v86Var, ap2Var, str, j77Var);
    }

    public static final String q0(e99 e99Var, int i) {
        String str = e99Var.a;
        int iH0 = rp8.h0(str, "=w", 6);
        if (iH0 < 0) {
            return str;
        }
        if (!rp8.R(str, "googleusercontent.com", false) && !rp8.R(str, "ggpht.com", false)) {
            return str;
        }
        return str.substring(0, iH0) + "=w" + i + "-h" + i + "-l90-rj";
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(final String str, final String str2, ce1 ce1Var, ll5 ll5Var, x13 x13Var, boolean z, boolean z2, final f13 f13Var, final f13 f13Var2, final f13 f13Var3, lf1 lf1Var, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        int i5;
        final boolean z4;
        int i6;
        int i7;
        ce1 ce1Var2;
        b33 b33Var;
        ll5 ll5Var2;
        final boolean z5;
        final x13 x13Var2;
        zb7 zb7VarU;
        ce1 ce1Var3;
        str.getClass();
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-212319037);
        int i8 = (b33Var2.g(str) ? 4 : 2) | i | (b33Var2.g(str2) ? 32 : 16);
        int i9 = i8 | 3072;
        int i10 = i2 & 16;
        if (i10 == 0) {
            if ((i & 24576) == 0) {
                i9 |= b33Var2.i(x13Var) ? 16384 : 8192;
            }
            i3 = i2 & 32;
            if (i3 == 0) {
                i4 = i9 | 196608;
                z3 = z;
            } else {
                z3 = z;
                i4 = i9 | (b33Var2.h(z3) ? 131072 : 65536);
            }
            i5 = i2 & 64;
            if (i5 == 0) {
                i6 = i4 | 1572864;
                z4 = z2;
            } else {
                z4 = z2;
                i6 = i4 | (b33Var2.h(z4) ? 1048576 : 524288);
            }
            i7 = i6 | (!b33Var2.i(f13Var) ? 8388608 : 4194304) | (!b33Var2.i(f13Var2) ? 67108864 : 33554432) | (!b33Var2.i(f13Var3) ? 536870912 : 268435456);
            if (b33Var2.S(i7 & 1, (306783379 & i7) == 306783378)) {
                ce1Var2 = ce1Var;
                b33Var = b33Var2;
                b33Var.V();
                ll5Var2 = ll5Var;
                z5 = z3;
                x13Var2 = x13Var;
            } else {
                x13 x13Var3 = i10 != 0 ? k75.g : x13Var;
                if (i3 != 0) {
                    z3 = false;
                }
                if (i5 != 0) {
                    z4 = false;
                }
                ll7 ll7Var = z3 ? ll7.Y : ll7.X;
                ce1Var2 = ce1Var;
                ce1 ce1VarY = rw.Y(-760633001, new pd4(ce1Var2, z3, z4), b33Var2);
                if (f13Var3 == null) {
                    b33Var2.b0(1291076285);
                    b33Var2.q(false);
                    ce1Var3 = null;
                } else {
                    b33Var2.b0(1291076286);
                    ce1 ce1VarY2 = rw.Y(1125537342, new x(f13Var3, (byte) 3), b33Var2);
                    b33Var2.q(false);
                    ce1Var3 = ce1VarY2;
                }
                ll5Var2 = il5.b;
                b33Var = b33Var2;
                gf8.H(str, str2, ll5Var2, ll7Var, false, null, null, null, x13Var3, ce1VarY, ce1Var3, f13Var2, f13Var, b33Var, (i7 & 14) | 805306368 | (i7 & 112) | 384 | ((i7 << 12) & 234881024), ((i7 >> 21) & 112) | ((i7 >> 15) & 896), 240);
                z5 = z3;
                x13Var2 = x13Var3;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                final ce1 ce1Var4 = ce1Var2;
                final ll5 ll5Var3 = ll5Var2;
                zb7VarU.d = new v13() { // from class: qd4
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        o42.r(str, str2, ce1Var4, ll5Var3, x13Var2, z5, z4, f13Var, f13Var2, f13Var3, (lf1) obj, o42.t0(i | 1), i2);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i9 = i8 | 27648;
        i3 = i2 & 32;
        if (i3 == 0) {
        }
        i5 = i2 & 64;
        if (i5 == 0) {
        }
        i7 = i6 | (!b33Var2.i(f13Var) ? 8388608 : 4194304) | (!b33Var2.i(f13Var2) ? 67108864 : 33554432) | (!b33Var2.i(f13Var3) ? 536870912 : 268435456);
        if (b33Var2.S(i7 & 1, (306783379 & i7) == 306783378)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final double r0(double d2, double d3) {
        return Math.copySign(Math.pow(Math.abs(d2), d3), d2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    public static final void s(String str, h13 h13Var, String str2, f13 f13Var, ll5 ll5Var, lf1 lf1Var, int i) {
        ll5 ll5Var2;
        b33 b33Var;
        ll5 ll5VarO;
        kv2 kv2Var;
        zh0 zh0Var;
        kb8 kb8Var;
        il5 il5Var;
        int i2;
        ?? r0;
        b33 b33Var2;
        str.getClass();
        h13Var.getClass();
        str2.getClass();
        f13Var.getClass();
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-1660904450);
        int i3 = i | (b33Var3.g(str) ? 4 : 2) | (b33Var3.i(h13Var) ? 32 : 16) | (b33Var3.g(str2) ? 256 : 128) | (b33Var3.i(f13Var) ? 2048 : 1024) | 24576;
        byte b2 = 1;
        if (b33Var3.S(i3 & 1, (i3 & 9363) != 9362)) {
            Object objP = b33Var3.P();
            zh0 zh0Var2 = kf1.a;
            if (objP == zh0Var2) {
                objP = new kv2();
                b33Var3.k0(objP);
            }
            kv2 kv2Var2 = (kv2) objP;
            kb8 kb8Var2 = (kb8) b33Var3.k(jg1.s);
            Object objP2 = b33Var3.P();
            ek1 ek1Var = null;
            if (objP2 == zh0Var2) {
                objP2 = new mb3(kv2Var2, ek1Var, b2);
                b33Var3.k0(objP2);
            }
            mj7.W(b33Var3, (v13) objP2, dj9.a);
            int i4 = i3 >> 6;
            sd0.a(false, f13Var, b33Var3, i4 & 112, 1);
            il5 il5Var2 = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var2, 1.0f), 16.0f, 0.0f, 4.0f, 0.0f, 10);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var3, 48);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, ll5VarJ0);
            ff1.l.getClass();
            b33Var3.e0();
            boolean z = b33Var3.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var3, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var3, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var3, ne1Var3, numValueOf);
            nl8.y(b33Var3);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var3, ne1Var4, ll5VarB);
            ll5 ll5VarH = l68.h(new e84(1.0f, true), 56.0f);
            if (((ez4) b33Var3.k(i89.c)).a) {
                b33Var3.b0(696750575);
                ll5VarO = t32.o(il5Var2, sy.a, b33Var3, 2);
                b33Var3.q(false);
            } else {
                b33Var3.b0(696752418);
                b33Var3.q(false);
                ll5VarO = il5Var2;
            }
            ll5 ll5VarH0 = rr5.h0(ll5VarH.c(ll5VarO), 16.0f, 0.0f, 2);
            b85 b85VarC = de0.c(t.m0, false);
            int iHashCode2 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM2 = b33Var3.m();
            ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarH0);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var, b85VarC);
            nl8.B(b33Var3, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
            nl8.B(b33Var3, ne1Var4, ll5VarB2);
            if (str.length() == 0) {
                b33Var3.b0(-1900671416);
                kb8Var = kb8Var2;
                kv2Var = kv2Var2;
                i2 = i3;
                zh0Var = zh0Var2;
                il5Var = il5Var2;
                r0 = 0;
                z69.b(str2, null, ((k76) b33Var3.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var3.k(i89.b)).c, b33Var3, i4 & 14, 24576, 114682);
                b33Var2 = b33Var3;
            } else {
                kv2Var = kv2Var2;
                zh0Var = zh0Var2;
                kb8Var = kb8Var2;
                il5Var = il5Var2;
                i2 = i3;
                r0 = 0;
                b33Var3.b0(-1900604146);
                b33Var2 = b33Var3;
            }
            b33Var2.q(r0);
            b89 b89Var = ((dh9) b33Var2.k(i89.b)).c;
            rb2 rb2Var = i89.a;
            b89 b89VarA = b89.a(b89Var, ((k76) b33Var2.k(rb2Var)).e, 0L, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777214);
            nb8 nb8Var = new nb8(((k76) b33Var2.k(rb2Var)).e);
            k54 k54Var = new k54(r0, r0, 3, 119);
            kb8 kb8Var3 = kb8Var;
            boolean zG = b33Var2.g(kb8Var3);
            Object objP3 = b33Var2.P();
            if (zG || objP3 == zh0Var) {
                objP3 = new g94(kb8Var3, (byte) 6);
                b33Var2.k0(objP3);
            }
            b33 b33Var4 = b33Var2;
            s55.c(str, h13Var, bi1.o(l68.f(il5Var, 1.0f), kv2Var), false, false, b89VarA, k54Var, new i54(null, (h13) objP3, 47), true, 0, 0, null, null, null, nb8Var, null, b33Var4, (i2 & 14) | 102236160 | (i2 & 112), 0, 48664);
            b33 b33Var5 = b33Var4;
            b33Var5.q(true);
            ah.f(f13Var, null, false, null, null, null, k75.f, b33Var5, ((i2 >> 9) & 14) | 1572864, 62);
            b33Var5.q(true);
            ll5Var2 = il5Var;
            b33Var = b33Var5;
        } else {
            b33Var3.V();
            ll5Var2 = ll5Var;
            b33Var = b33Var3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nq(str, h13Var, str2, f13Var, ll5Var2, i, (byte) 4);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002e, code lost:
    
        if (r1.equals("QUEUED") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0037, code lost:
    
        if (r1.equals("RUNNING") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003c, code lost:
    
        return defpackage.x42.Y;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final x42 s0(m62 m62Var) {
        String str = m62Var != null ? m62Var.b : null;
        if (str != null) {
            switch (str.hashCode()) {
                case -2026200673:
                    break;
                case -1895367309:
                    break;
                case 2104194:
                    if (str.equals("DONE")) {
                        return x42.h0;
                    }
                    break;
                case 2066319421:
                    if (str.equals("FAILED")) {
                        return x42.Z;
                    }
                    break;
            }
        }
        return x42.X;
    }

    public static final void t(final String str, final yq yqVar, f13 f13Var, x13 x13Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        f13 f13Var2;
        int i4;
        final x13 x13Var2;
        final f13 f13Var3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1113563847);
        if ((i & 6) == 0) {
            i3 = i | (b33Var.g(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i3 | (b33Var.i(yqVar) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
            f13Var2 = f13Var;
        } else {
            f13Var2 = f13Var;
            i4 = i5 | (b33Var.i(f13Var2) ? 256 : 128);
        }
        int i7 = i4 | 3072;
        if (b33Var.S(i7 & 1, (i7 & 1171) != 1170)) {
            f13 f13Var4 = i6 != 0 ? null : f13Var2;
            ce1 ce1Var = k75.e;
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            rb2 rb2Var = i89.a;
            ll5 ll5VarH0 = rr5.h0(l68.h(bi1.O(bi1.h(ll5VarF, ((k76) b33Var.k(rb2Var)).a, oz.z), bi1.m), 64.0f), 4.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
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
            ll5 ll5VarB0 = eh9.b0(rr5.B(l68.m(il5Var, 48.0f), hk7.a), f13Var4, yqVar);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            hl3 hl3Var = tq1.c;
            e86 e86Var = di3.a;
            fi3.a(wl1.f(hl3Var, "back"), un9.i(R.string.library_back, b33Var), l68.m(il5Var, 24.0f), ((k76) b33Var.k(rb2Var)).e, b33Var, 384, 0);
            b33Var.q(true);
            String str2 = str == null ? "" : str;
            b89 b89Var = ((dh9) b33Var.k(i89.b)).b;
            long j = ((k76) b33Var.k(rb2Var)).e;
            gl7 gl7Var = gl7.a;
            z69.b(str2, rr5.j0(gl7Var.a(il5Var, 1.0f, true), 4.0f, 0.0f, 0.0f, 0.0f, 14), j, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var, 0, 24960, 110584);
            b33Var = b33Var;
            ce1Var.d(gl7Var, b33Var, 54);
            b33Var.q(true);
            f13Var3 = f13Var4;
            x13Var2 = ce1Var;
        } else {
            b33Var.V();
            x13Var2 = x13Var;
            f13Var3 = f13Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: ed4
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    o42.t(str, yqVar, f13Var3, x13Var2, (lf1) obj, o42.t0(i | 1), i2);
                    return dj9.a;
                }
            };
        }
    }

    public static final int t0(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }

    public static final void u(fl7 fl7Var, String str, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2126161735);
        if ((i & 48) == 0) {
            i2 = i | (b33Var2.g(str) ? 32 : 16);
        } else {
            i2 = i;
        }
        if (b33Var2.S(i2 & 1, (i2 & 17) != 16)) {
            b33Var = b33Var2;
            z69.b(str, rr5.j0(il5.b, 12.0f, 0.0f, 0.0f, 0.0f, 14), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var2.k(i89.b)).d, 0L, hk8.h(13), null, null, null, null, hk8.h(0), null, 0, hk8.h(17), null, 0, 16646013), b33Var, ((i2 >> 3) & 14) | 48, 24960, 110584);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(fl7Var, str, i, (byte) 22);
        }
    }

    public static void u0(int[] iArr, int[] iArr2, int i, bz bzVar, bz bzVar2, bz bzVar3, bz bzVar4, int i2) {
        int i3;
        int i4;
        int i5 = bzVar.a;
        int i6 = bzVar2.a;
        int i7 = bzVar3.a;
        int i8 = bzVar4.a;
        int i9 = 0;
        sd0.s(i2 >= 3);
        int i10 = iArr2[i];
        int i11 = iArr2[i + 1];
        int i12 = i10;
        int i13 = iArr2[i + 2];
        int i14 = i + 3;
        int i15 = i11;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            i3 = i5;
            if (i9 >= i2 - 3) {
                break;
            }
            int i18 = iArr[i16];
            int i19 = iArr2[i14];
            int i20 = (i18 * i15) + i6;
            int i21 = iArr[i16 + 1];
            int i22 = iArr2[i14 + 1];
            int i23 = (i15 * i21) + (i12 * i18) + i3;
            int i24 = (i21 * i13) + i20;
            int i25 = (i21 * i19) + (i18 * i13) + i7;
            int i26 = (i21 * i22) + (i18 * i19) + i8;
            int i27 = i16 + 3;
            int i28 = iArr[i16 + 2];
            int i29 = i14 + 3;
            int i30 = iArr2[i14 + 2];
            int i31 = (i13 * i28) + i23;
            int i32 = (i28 * i19) + i24;
            int i33 = (i28 * i22) + i25;
            int i34 = (i28 * i30) + i26;
            i16 += 4;
            int i35 = iArr[i27];
            i14 += 4;
            int i36 = iArr2[i29];
            int i37 = (i35 * i19) + i31;
            int i38 = i32 + (i35 * i22);
            int i39 = i33 + (i35 * i30);
            int i40 = (i35 * i36) + i34;
            i9 += 4;
            i13 = i36;
            i6 = i38;
            i7 = i39;
            i12 = i22;
            i15 = i30;
            i8 = i40;
            i5 = i37;
            i17 = i19;
        }
        int i41 = i9 + 1;
        if (i9 < i2) {
            int i42 = i16 + 1;
            int i43 = iArr[i16];
            int i44 = i14 + 1;
            int i45 = iArr2[i14];
            i4 = (i43 * i12) + i3;
            i6 = (i43 * i15) + i6;
            i7 = (i43 * i13) + i7;
            i8 += i43 * i45;
            i16 = i42;
            i17 = i45;
            i14 = i44;
        } else {
            i4 = i3;
        }
        int i46 = i9 + 2;
        if (i41 < i2) {
            int i47 = i16 + 1;
            int i48 = iArr[i16];
            int i49 = i14 + 1;
            int i50 = iArr2[i14];
            i4 = (i15 * i48) + i4;
            i6 += i48 * i13;
            i7 += i48 * i17;
            i8 += i48 * i50;
            i12 = i50;
            i14 = i49;
            i16 = i47;
        }
        if (i46 < i2) {
            int i51 = iArr[i16];
            i4 = (i13 * i51) + i4;
            i6 += i17 * i51;
            i7 += i12 * i51;
            i8 += i51 * iArr2[i14];
        }
        bzVar.a = i4;
        bzVar2.a = i6;
        bzVar3.a = i7;
        bzVar4.a = i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void v(List list, ll5 ll5Var, fk7 fk7Var, String str, j71 j71Var, float f2, lf1 lf1Var, int i, int i2) {
        int i3;
        float f3;
        j71 j71Var2;
        float f4;
        zb7 zb7VarU;
        float f5;
        int i4;
        j71 j71Var3;
        list.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-944361454);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? b33Var.g(list) : b33Var.i(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.g(fk7Var) ? 256 : 128;
        }
        int i5 = i3 | 24576;
        int i6 = i2 & 32;
        if (i6 == 0) {
            if ((196608 & i) == 0) {
                f3 = f2;
                i5 |= b33Var.d(f3) ? 131072 : 65536;
            }
            if (b33Var.S(i5 & 1, (73875 & i5) == 73874)) {
                b33Var.V();
                j71Var2 = j71Var;
                f4 = f3;
            } else {
                b33Var.X();
                if ((i & 1) == 0 || b33Var.B()) {
                    j71 j71Var4 = j71.X;
                    if (i6 != 0) {
                        f3 = 8.0f;
                    }
                    int i7 = i5;
                    f5 = f3;
                    i4 = i7;
                    j71Var3 = j71Var4;
                } else {
                    b33Var.V();
                    int i8 = i5;
                    f5 = f3;
                    i4 = i8;
                    j71Var3 = j71Var;
                }
                b33Var.r();
                if (list.size() == 1) {
                    b33Var.b0(-1293249667);
                    gf8.D((String) list.get(0), ll5Var, 0.0f, fk7Var, b33Var, (i4 & 112) | ((i4 << 3) & 7168), 4);
                } else {
                    b33Var.b0(-1293248081);
                    gf8.q(list, ll5Var, f5, j71Var3, b33Var, (i4 & 126) | ((i4 >> 9) & 896) | ((i4 >> 3) & 7168), 0);
                }
                b33Var.q(false);
                f4 = f5;
                j71Var2 = j71Var3;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new ck3(list, ll5Var, fk7Var, str, j71Var2, f4, i, i2);
                return;
            }
            return;
        }
        i5 = 221184 | i3;
        f3 = f2;
        if (b33Var.S(i5 & 1, (73875 & i5) == 73874)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void w(th6 th6Var, bq bqVar, fc5 fc5Var, List list, g9 g9Var, ah5 ah5Var, f13 f13Var, f13 f13Var2, f13 f13Var3, lf1 lf1Var, int i) {
        b33 b33Var;
        String strH;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(176958290);
        int i2 = i | (b33Var2.i(th6Var) ? 4 : 2) | (b33Var2.i(bqVar) ? 32 : 16) | (b33Var2.i(fc5Var) ? 256 : 128) | (b33Var2.g(list) ? 2048 : 1024) | (b33Var2.i(g9Var) ? 16384 : 8192);
        if ((i & 196608) == 0) {
            i2 |= b33Var2.g(ah5Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= b33Var2.i(f13Var) ? 1048576 : 524288;
        }
        int i3 = i2 | (b33Var2.i(f13Var2) ? 8388608 : 4194304);
        if (b33Var2.S(i3 & 1, (38347923 & i3) != 38347922)) {
            Context context = (Context) b33Var2.k(ch.b);
            Bundle bundle = fc5Var.d.J;
            String string = bundle != null ? bundle.getString("artist_id") : null;
            Bundle bundle2 = fc5Var.d.J;
            String string2 = bundle2 != null ? bundle2.getString("album_id") : null;
            oh6 oh6VarX = x("share_video", list);
            li6 li6Var = new li6(m52.F(fc5Var), oh6VarX != null, b14.a(), string != null, string2 != null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!ki6.a.contains(((oh6) obj).a)) {
                    arrayList.add(obj);
                }
            }
            zq5 zq5VarN = m52.n(yf6.b, b33Var2);
            e78 e78Var = (e78) zq5VarN.getValue();
            boolean zG = b33Var2.g(zq5VarN);
            Object objP = b33Var2.P();
            if (zG || objP == kf1.a) {
                strH = null;
                objP = new ys5(zq5VarN, null);
                b33Var2.k0(objP);
            } else {
                strH = null;
            }
            zq5 zq5VarP = i52.P(strH, e78Var, (v13) objP, b33Var2, 6);
            e78 e78Var2 = (e78) zq5VarN.getValue();
            if (e78Var2 instanceof b78) {
                b33Var2.b0(1966319656);
                b33Var2.q(false);
                Long l = (Long) zq5VarP.getValue();
                if (l != null) {
                    strH = tt3.y0(l.longValue());
                }
            } else if (tt3.o0(e78Var2, c78.a)) {
                strH = um2.h(b33Var2, -213663209, R.string.playback_sleep_end_of_song, b33Var2, false);
            } else {
                b33Var2.b0(1966441113);
                b33Var2.q(false);
            }
            b33Var = b33Var2;
            qv3.d(f13Var, ah5Var, 0.0f, false, rw.Y(1018230954, new bo4(bqVar, fc5Var, (byte) 22), b33Var2), null, null, rw.Y(-219065539, new zz3(li6Var, arrayList, list, f13Var, f13Var2, oh6VarX, f13Var3, context, g9Var, fc5Var, th6Var, strH, string2, string), b33Var2), b33Var, ((i3 >> 18) & 14) | 12610560 | ((i3 >> 12) & 112), 100);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new uc(th6Var, bqVar, fc5Var, list, g9Var, ah5Var, f13Var, f13Var2, f13Var3, i, (byte) 3);
        }
    }

    public static final oh6 x(String str, List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (tt3.o0(((oh6) next).a, str)) {
                break;
            }
        }
        return (oh6) next;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void y(th6 th6Var, bq bqVar, fc5 fc5Var, boolean z, ah5 ah5Var, f13 f13Var, h13 h13Var, lf1 lf1Var, int i) {
        fc5 fc5Var2;
        Context context;
        zq5 zq5Var;
        zq5 zq5Var2;
        Object obj;
        boolean z2;
        ek1 ek1Var;
        ek1 ek1Var2;
        byte b2;
        b33 b33Var;
        Object next;
        h38 h38Var;
        h38 h38Var2;
        Object y40Var;
        zq5 zq5Var3;
        bq bqVar2 = bqVar;
        th6Var.getClass();
        f13Var.getClass();
        h13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1388622084);
        int i2 = i | (b33Var2.i(th6Var) ? 4 : 2) | (b33Var2.i(bqVar2) ? 32 : 16) | (b33Var2.i(fc5Var) ? 256 : 128) | (b33Var2.h(z) ? 2048 : 1024) | (b33Var2.g(ah5Var) ? 16384 : 8192);
        if ((i & 1572864) == 0) {
            i2 |= b33Var2.i(h13Var) ? 1048576 : 524288;
        }
        int i3 = i2;
        boolean z3 = true;
        if (b33Var2.S(i3 & 1, (599187 & i3) != 599186)) {
            Context context2 = (Context) b33Var2.k(ch.b);
            e86 e86Var = di3.a;
            boolean zE = b33Var2.e(di3.b().ordinal());
            Object objP = b33Var2.P();
            Object obj2 = kf1.a;
            if (zE || objP == obj2) {
                objP = q42.I(fc4.Y, new ou5((byte) 27));
                b33Var2.k0(objP);
            }
            g84 g84Var = (g84) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == obj2) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP2);
            }
            zq5 zq5Var4 = (zq5) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == obj2) {
                objP3 = n62.N(null);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var5 = (zq5) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == obj2) {
                objP4 = mj7.s0(b33Var2);
                b33Var2.k0(objP4);
            }
            im1 im1Var = (im1) objP4;
            g9 g9Var = new g9(context2, bqVar2, th6Var, h13Var);
            if (!z || fc5Var == null) {
                fc5Var2 = fc5Var;
                context = context2;
                zq5Var = zq5Var4;
                zq5Var2 = zq5Var5;
                obj = obj2;
                z2 = false;
                b33Var2.b0(-683168290);
                b33Var2.q(false);
            } else {
                b33Var2.b0(-683641102);
                List list = (List) g84Var.getValue();
                int i4 = i3 & 112;
                boolean zI = b33Var2.i(fc5Var) | b33Var2.i(im1Var) | (i4 == 32 || b33Var2.i(bqVar2));
                Object objP5 = b33Var2.P();
                if (zI || objP5 == obj2) {
                    obj = obj2;
                    context = context2;
                    zq5Var3 = zq5Var4;
                    y40Var = new y40((Object) fc5Var, (Object) im1Var, (Object) bqVar, (Object) zq5Var5, (byte) 29);
                    b33Var2.k0(y40Var);
                } else {
                    zq5Var3 = zq5Var4;
                    obj = obj2;
                    y40Var = objP5;
                    context = context2;
                }
                f13 f13Var2 = (f13) y40Var;
                Object objP6 = b33Var2.P();
                if (objP6 == obj) {
                    objP6 = new o56(zq5Var3, (byte) 10);
                    b33Var2.k0(objP6);
                }
                zq5Var2 = zq5Var5;
                z2 = false;
                zq5Var = zq5Var3;
                bqVar2 = bqVar;
                w(th6Var, bqVar2, fc5Var, list, g9Var, ah5Var, f13Var, f13Var2, (f13) objP6, b33Var2, i4 | (i3 & 14) | 100663368 | (i3 & 896) | 32768 | ((i3 << 3) & 458752) | 1572864);
                fc5Var2 = fc5Var;
                g9Var = g9Var;
                b33Var2.q(false);
            }
            om6 om6Var = (om6) zq5Var2.getValue();
            if (om6Var == null) {
                b33Var2.b0(-683147707);
                b33Var2.q(z2);
                b33Var = b33Var2;
                ek1Var2 = null;
                b2 = 3;
            } else {
                b33Var2.b0(-683147706);
                if ((i3 & 112) != 32 && !b33Var2.i(bqVar2)) {
                    z3 = z2;
                }
                boolean zI2 = z3 | b33Var2.i(om6Var);
                Object objP7 = b33Var2.P();
                if (zI2 || objP7 == obj) {
                    ek1Var = null;
                    objP7 = new kd(bqVar2, om6Var, ek1Var, (byte) 4);
                    b33Var2.k0(objP7);
                } else {
                    ek1Var = null;
                }
                h13 h13Var2 = (h13) objP7;
                boolean z4 = om6Var.b;
                Object objP8 = b33Var2.P();
                if (objP8 == obj) {
                    objP8 = new o56(zq5Var2, (byte) 11);
                    b33Var2.k0(objP8);
                }
                ek1Var2 = ek1Var;
                b2 = 3;
                v62.a(bqVar, h13Var2, z4, (f13) objP8, null, b33Var2, ((i3 >> 3) & 14) | 3080, 16);
                b33Var = b33Var2;
                b33Var.q(z2);
            }
            if (!((Boolean) zq5Var.getValue()).booleanValue() || fc5Var2 == null) {
                b33Var2 = b33Var;
                b33Var2.b0(-682232834);
                b33Var2.q(z2);
            } else {
                b33Var.b0(-682821927);
                List list2 = (List) g84Var.getValue();
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = ek1Var2;
                        break;
                    } else {
                        next = it.next();
                        if (tt3.o0(((oh6) next).a, "share_video")) {
                            break;
                        }
                    }
                }
                oh6 oh6Var = (oh6) next;
                String strI = un9.i(R.string.look_share, b33Var);
                if (m52.F(fc5Var2)) {
                    b33Var.b0(-682457895);
                    b33Var.q(z2);
                    h38Var = ek1Var2;
                } else {
                    b33Var.b0(-1268944025);
                    String strI2 = un9.i(R.string.share_song_card, b33Var);
                    boolean zI3 = b33Var.i(context) | b33Var.i(g9Var) | b33Var.i(list2) | b33Var.i(fc5Var2);
                    Object objP9 = b33Var.P();
                    if (zI3 || objP9 == obj) {
                        ii6 ii6Var = new ii6((Object) context, (Object) g9Var, (Object) list2, (Object) fc5Var2, (byte) 0);
                        b33Var.k0(ii6Var);
                        objP9 = ii6Var;
                    }
                    h38 h38Var3 = new h38(strI2, null, false, null, (f13) objP9, 62);
                    b33Var.q(z2);
                    h38Var = h38Var3;
                }
                if (oh6Var == null) {
                    b33Var.b0(-682417099);
                    b33Var.q(z2);
                    h38Var2 = ek1Var2;
                } else {
                    b33Var.b0(-682417098);
                    String strI3 = un9.i(R.string.lyrics_share_video, b33Var);
                    boolean zI4 = b33Var.i(oh6Var) | b33Var.i(g9Var);
                    Object objP10 = b33Var.P();
                    if (zI4 || objP10 == obj) {
                        objP10 = new sf6(oh6Var, g9Var, b2);
                        b33Var.k0(objP10);
                    }
                    h38 h38Var4 = new h38(strI3, null, false, null, (f13) objP10, 62);
                    b33Var.q(z2);
                    h38Var2 = h38Var4;
                }
                ArrayList arrayListJ0 = rt.J0(new h38[]{h38Var, h38Var2});
                Object objP11 = b33Var.P();
                if (objP11 == obj) {
                    objP11 = new o56(zq5Var, (byte) 12);
                    b33Var.k0(objP11);
                }
                b33Var2 = b33Var;
                n62.c(strI, arrayListJ0, (f13) objP11, null, b33Var2, 3072, 18);
                b33Var2.q(z2);
            }
        } else {
            b33Var2.V();
        }
        zb7 zb7VarU = b33Var2.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ci3(th6Var, bqVar, fc5Var, z, ah5Var, f13Var, h13Var, i);
        }
    }

    public static final void z(hl3 hl3Var, String str, boolean z, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        String str2;
        hl3Var.getClass();
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-74616474);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(hl3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i2 |= b33Var.g(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.i(f13Var) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            gf8.j(hl3Var, str2, null, 0.0f, 0.0f, z, f13Var, b33Var, (i2 & 126) | ((i2 << 9) & 458752) | ((i2 << 12) & 29360128), 92);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new od4(hl3Var, str, z, f13Var, i, (byte) 0);
        }
    }

    @Override // defpackage.rt7
    public int a(int i) {
        int iG0 = g0(i);
        if (iG0 == -1 || g0(iG0) == -1) {
            return -1;
        }
        return iG0;
    }

    @Override // defpackage.rt7
    public int b(int i) {
        int iL0 = l0(i);
        if (iL0 == -1 || l0(iL0) == -1) {
            return -1;
        }
        return iL0;
    }

    @Override // defpackage.rt7
    public int c(int i) {
        return l0(i);
    }

    @Override // defpackage.rt7
    public int d(int i) {
        return g0(i);
    }

    public abstract int g0(int i);

    public abstract int l0(int i);

    public void L() {
    }
}
