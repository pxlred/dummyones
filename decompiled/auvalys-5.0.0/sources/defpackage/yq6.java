package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class yq6 {
    public static final List a = r55.Z(new g76(bt.Y, Integer.valueOf(R.string.poster_arr_orbit)), new g76(bt.Z, Integer.valueOf(R.string.poster_arr_stack)), new g76(bt.h0, Integer.valueOf(R.string.poster_arr_row)), new g76(bt.i0, Integer.valueOf(R.string.poster_arr_column)), new g76(bt.j0, Integer.valueOf(R.string.poster_arr_collage)), new g76(bt.k0, Integer.valueOf(R.string.poster_arr_one_large)));

    public static final void a(it6 it6Var, boolean z, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1622807145);
        byte b = 4;
        int i2 = (b33Var.i(it6Var) ? 4 : 2) | i | (b33Var.h(z) ? 32 : 16);
        boolean z2 = true;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            j(z ? R.string.poster_motion_video : R.string.poster_motion_photo, 0, b33Var);
            List listZ = r55.Z(Boolean.TRUE, Boolean.FALSE);
            Boolean boolValueOf = Boolean.valueOf(it6Var.s().h.j);
            if ((i2 & 14) != 4 && !b33Var.i(it6Var)) {
                z2 = false;
            }
            Object objP = b33Var.P();
            if (z2 || objP == kf1.a) {
                objP = new if2(it6Var, b);
                b33Var.k0(objP);
            }
            cv3.b(listZ, boolValueOf, (h13) objP, rr5.g0(il5.b, 16.0f, 6.0f), true, new rf4((byte) 28), b33Var, 27654, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hq6(it6Var, z, i, (byte) 0);
        }
    }

    public static final void b(it6 it6Var, lf1 lf1Var, int i) {
        it6 it6Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(348107741);
        byte b = 2;
        int i2 = (b33Var.i(it6Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            j80 j80Var = j80.Y;
            List listZ = r55.Z(new g76(j80Var, Integer.valueOf(R.string.poster_bg_original)), new g76(j80.Z, Integer.valueOf(R.string.poster_bg_blurred)), new g76(j80.h0, Integer.valueOf(R.string.poster_bg_gradient)), new g76(j80.i0, Integer.valueOf(R.string.poster_bg_plain)));
            j80 j80Var2 = it6Var.s().f;
            int i3 = i2 & 14;
            boolean z = i3 == 4 || b33Var.i(it6Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = new if2(it6Var, b);
                b33Var.k0(objP);
            }
            d(listZ, j80Var2, (h13) objP, b33Var, 0);
            if (it6Var.s().f == j80Var || !((Boolean) it6Var.n.getValue()).booleanValue()) {
                b33Var.b0(-1867852379);
            } else {
                b33Var.b0(-475896415);
                i(R.string.poster_bg_person_hint, 0, b33Var);
            }
            b33Var.q(false);
            float f = it6Var.s().g;
            x31 x31Var = new x31(0.0f, 1.0f);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new up6((byte) 4);
                b33Var.k0(objP2);
            }
            h13 h13Var = (h13) objP2;
            boolean z2 = i3 == 4 || b33Var.i(it6Var);
            Object objP3 = b33Var.P();
            if (z2 || objP3 == zh0Var) {
                objP3 = new if2(it6Var, (byte) 3);
                b33Var.k0(objP3);
            }
            it6Var2 = it6Var;
            m(R.string.poster_vignette, f, x31Var, h13Var, it6Var2, false, null, null, (h13) objP3, b33Var, 35840 | ((i2 << 12) & 57344), 224);
        } else {
            it6Var2 = it6Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jf2(it6Var2, i, b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    public static final void c(final it6 it6Var, lf1 lf1Var, int i) {
        boolean z;
        ?? r0;
        zh0 zh0Var;
        int i2;
        boolean z2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-947994817);
        int i3 = i | (b33Var.i(it6Var) ? 4 : 2);
        final byte b = 0;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            lu7 lu7VarA = it6Var.A();
            gu7 gu7Var = lu7VarA instanceof gu7 ? (gu7) lu7VarA : null;
            vu0 vu0Var = gu7Var != null ? (vu0) i81.M0(gu7Var.a, it6Var.s().c) : null;
            zh0 zh0Var2 = kf1.a;
            if (gu7Var == null || vu0Var == null) {
                z = true;
                r0 = 0;
                zh0Var = zh0Var2;
                i2 = i3;
                b33Var.b0(1991526260);
                i(R.string.poster_card_hint, 0, b33Var);
                b33Var.q(false);
            } else {
                b33Var.b0(1991602985);
                final int i4 = gu7Var.a;
                float f = vu0Var.c;
                x31 x31Var = new x31(0.3f, 1.8f);
                Object objP = b33Var.P();
                if (objP == zh0Var2) {
                    objP = new vq6((byte) 5);
                    b33Var.k0(objP);
                }
                h13 h13Var = (h13) objP;
                int i5 = i3 & 14;
                boolean zE = (i5 == 4 || b33Var.i(it6Var)) | b33Var.e(i4);
                Object objP2 = b33Var.P();
                if (zE || objP2 == zh0Var2) {
                    objP2 = new h13() { // from class: xq6
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            byte b2 = b;
                            dj9 dj9Var = dj9.a;
                            int i6 = i4;
                            it6 it6Var2 = it6Var;
                            float fFloatValue = ((Float) obj).floatValue();
                            switch (b2) {
                                case 0:
                                    gq6 gq6Var = new gq6(fFloatValue, (byte) 3);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i6, it6Var2, gq6Var));
                                    break;
                                case 1:
                                    gq6 gq6Var2 = new gq6(fFloatValue, (byte) 13);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i6, it6Var2, gq6Var2));
                                    break;
                                case 2:
                                    mq6 mq6Var = new mq6(fFloatValue, (byte) 0);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i6, it6Var2, mq6Var));
                                    break;
                                case 3:
                                    mq6 mq6Var2 = new mq6(fFloatValue, (byte) 2);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i6, it6Var2, mq6Var2));
                                    break;
                                default:
                                    gq6 gq6Var3 = new gq6(fFloatValue, (byte) 18);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i6, it6Var2, gq6Var3));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP2);
                }
                int i6 = 35840 | ((i3 << 12) & 57344);
                zh0Var = zh0Var2;
                i2 = i3;
                m(R.string.poster_card_size, f, x31Var, h13Var, it6Var, false, null, null, (h13) objP2, b33Var, i6, 224);
                float f2 = vu0Var.d;
                x31 x31Var2 = new x31(-45.0f, 45.0f);
                Object objP3 = b33Var.P();
                if (objP3 == zh0Var) {
                    objP3 = new vq6((byte) 6);
                    b33Var.k0(objP3);
                }
                h13 h13Var2 = (h13) objP3;
                boolean zE2 = (i5 == 4 || b33Var.i(it6Var)) | b33Var.e(i4);
                Object objP4 = b33Var.P();
                if (zE2 || objP4 == zh0Var) {
                    z2 = true;
                    final ?? r6 = 1 == true ? 1 : 0;
                    objP4 = new h13() { // from class: xq6
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            byte b2 = r6;
                            dj9 dj9Var = dj9.a;
                            int i62 = i4;
                            it6 it6Var2 = it6Var;
                            float fFloatValue = ((Float) obj).floatValue();
                            switch (b2) {
                                case 0:
                                    gq6 gq6Var = new gq6(fFloatValue, (byte) 3);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, gq6Var));
                                    break;
                                case 1:
                                    gq6 gq6Var2 = new gq6(fFloatValue, (byte) 13);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, gq6Var2));
                                    break;
                                case 2:
                                    mq6 mq6Var = new mq6(fFloatValue, (byte) 0);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, mq6Var));
                                    break;
                                case 3:
                                    mq6 mq6Var2 = new mq6(fFloatValue, (byte) 2);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, mq6Var2));
                                    break;
                                default:
                                    gq6 gq6Var3 = new gq6(fFloatValue, (byte) 18);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, gq6Var3));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP4);
                } else {
                    z2 = true;
                }
                z = z2;
                m(R.string.poster_card_turn, f2, x31Var2, h13Var2, it6Var, false, null, null, (h13) objP4, b33Var, i6, 224);
                float f3 = vu0Var.e;
                x31 x31Var3 = new x31(-60.0f, 60.0f);
                Object objP5 = b33Var.P();
                if (objP5 == zh0Var) {
                    objP5 = new vq6((byte) 7);
                    b33Var.k0(objP5);
                }
                h13 h13Var3 = (h13) objP5;
                boolean zE3 = ((i5 == 4 || b33Var.i(it6Var)) ? z : false) | b33Var.e(i4);
                Object objP6 = b33Var.P();
                if (zE3 || objP6 == zh0Var) {
                    final byte b2 = 2;
                    objP6 = new h13() { // from class: xq6
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            byte b22 = b2;
                            dj9 dj9Var = dj9.a;
                            int i62 = i4;
                            it6 it6Var2 = it6Var;
                            float fFloatValue = ((Float) obj).floatValue();
                            switch (b22) {
                                case 0:
                                    gq6 gq6Var = new gq6(fFloatValue, (byte) 3);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, gq6Var));
                                    break;
                                case 1:
                                    gq6 gq6Var2 = new gq6(fFloatValue, (byte) 13);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, gq6Var2));
                                    break;
                                case 2:
                                    mq6 mq6Var = new mq6(fFloatValue, (byte) 0);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, mq6Var));
                                    break;
                                case 3:
                                    mq6 mq6Var2 = new mq6(fFloatValue, (byte) 2);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, mq6Var2));
                                    break;
                                default:
                                    gq6 gq6Var3 = new gq6(fFloatValue, (byte) 18);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, gq6Var3));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP6);
                }
                m(R.string.poster_card_tilt_side, f3, x31Var3, h13Var3, it6Var, false, null, null, (h13) objP6, b33Var, i6, 224);
                float f4 = vu0Var.f;
                x31 x31Var4 = new x31(-45.0f, 45.0f);
                Object objP7 = b33Var.P();
                if (objP7 == zh0Var) {
                    objP7 = new vq6((byte) 8);
                    b33Var.k0(objP7);
                }
                h13 h13Var4 = (h13) objP7;
                boolean zE4 = ((i5 == 4 || b33Var.i(it6Var)) ? z : false) | b33Var.e(i4);
                Object objP8 = b33Var.P();
                if (zE4 || objP8 == zh0Var) {
                    final byte b3 = 3;
                    objP8 = new h13() { // from class: xq6
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            byte b22 = b3;
                            dj9 dj9Var = dj9.a;
                            int i62 = i4;
                            it6 it6Var2 = it6Var;
                            float fFloatValue = ((Float) obj).floatValue();
                            switch (b22) {
                                case 0:
                                    gq6 gq6Var = new gq6(fFloatValue, (byte) 3);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, gq6Var));
                                    break;
                                case 1:
                                    gq6 gq6Var2 = new gq6(fFloatValue, (byte) 13);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, gq6Var2));
                                    break;
                                case 2:
                                    mq6 mq6Var = new mq6(fFloatValue, (byte) 0);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, mq6Var));
                                    break;
                                case 3:
                                    mq6 mq6Var2 = new mq6(fFloatValue, (byte) 2);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, mq6Var2));
                                    break;
                                default:
                                    gq6 gq6Var3 = new gq6(fFloatValue, (byte) 18);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, gq6Var3));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP8);
                }
                m(R.string.poster_card_tilt_forward, f4, x31Var4, h13Var4, it6Var, false, null, null, (h13) objP8, b33Var, i6, 224);
                float f5 = vu0Var.g;
                x31 x31Var5 = new x31(0.0f, 1.0f);
                Object objP9 = b33Var.P();
                if (objP9 == zh0Var) {
                    objP9 = new vq6((byte) 9);
                    b33Var.k0(objP9);
                }
                h13 h13Var5 = (h13) objP9;
                boolean zE5 = ((i5 == 4 || b33Var.i(it6Var)) ? z : false) | b33Var.e(i4);
                Object objP10 = b33Var.P();
                if (zE5 || objP10 == zh0Var) {
                    final byte b4 = 4;
                    objP10 = new h13() { // from class: xq6
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            byte b22 = b4;
                            dj9 dj9Var = dj9.a;
                            int i62 = i4;
                            it6 it6Var2 = it6Var;
                            float fFloatValue = ((Float) obj).floatValue();
                            switch (b22) {
                                case 0:
                                    gq6 gq6Var = new gq6(fFloatValue, (byte) 3);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, gq6Var));
                                    break;
                                case 1:
                                    gq6 gq6Var2 = new gq6(fFloatValue, (byte) 13);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, gq6Var2));
                                    break;
                                case 2:
                                    mq6 mq6Var = new mq6(fFloatValue, (byte) 0);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, mq6Var));
                                    break;
                                case 3:
                                    mq6 mq6Var2 = new mq6(fFloatValue, (byte) 2);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, mq6Var2));
                                    break;
                                default:
                                    gq6 gq6Var3 = new gq6(fFloatValue, (byte) 18);
                                    it6Var2.getClass();
                                    it6Var2.C(new oc(i62, it6Var2, gq6Var3));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP10);
                }
                m(R.string.poster_card_lift, f5, x31Var5, h13Var5, it6Var, false, null, null, (h13) objP10, b33Var, i6, 224);
                f72.k(rw.Y(48815720, new tx3((Object) it6Var, i4, (byte) 5), b33Var), b33Var, 6);
                r0 = 0;
                b33Var.q(false);
            }
            j(R.string.poster_arrangement, r0, b33Var);
            bt btVar = it6Var.s().d;
            if ((i2 & 14) != 4 && !b33Var.i(it6Var)) {
                z = r0;
            }
            Object objP11 = b33Var.P();
            if (z || objP11 == zh0Var) {
                objP11 = new uq6(it6Var, (byte) 7);
                b33Var.k0(objP11);
            }
            d(a, btVar, (h13) objP11, b33Var, r0);
            f72.k(rw.Y(-1919434612, new jf2(it6Var, (byte) 11), b33Var), b33Var, 6);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jf2(it6Var, i, (byte) 12);
        }
    }

    public static final void d(List list, Object obj, h13 h13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-20032632);
        int i2 = i | (b33Var.g(list) ? 4 : 2) | (b33Var.g(obj) ? 32 : 16) | (b33Var.i(h13Var) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            Map mapM0 = q65.m0(list);
            int size = list.size();
            il5 il5Var = il5.b;
            if (size <= 5) {
                b33Var.b0(208462848);
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((g76) it.next()).X);
                }
                cv3.b(arrayList, obj, h13Var, rr5.g0(il5Var, 16.0f, 6.0f), true, new u56(mapM0, (byte) 1), b33Var, (i2 & 112) | 27648 | (i2 & 896), 0);
                b33Var.q(false);
            } else {
                b33Var.b0(208751706);
                ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, 1.0f), 16.0f, 6.0f);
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
                ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((g76) it2.next()).X);
                }
                cv3.a(arrayList2, obj == null ? ((g76) i81.J0(list)).X : obj, h13Var, new u56(mapM0, (byte) 2), null, null, true, false, null, b33Var, 1572864 | (i2 & 896), 432);
                b33Var.q(true);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fq6(list, obj, h13Var, i, (byte) 0);
        }
    }

    public static final void e(it6 it6Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1418835530);
        byte b = 4;
        int i2 = (b33Var.i(it6Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            List listZ = r55.Z(br1.X, br1.Y);
            j(R.string.poster_cut_quality, 0, b33Var);
            br1 br1Var = (br1) it6Var.p.getValue();
            boolean z = (i2 & 14) == 4 || b33Var.i(it6Var);
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new if2(it6Var, (byte) 6);
                b33Var.k0(objP);
            }
            cv3.b(listZ, br1Var, (h13) objP, rr5.g0(il5.b, 16.0f, 6.0f), true, new rf4((byte) 29), b33Var, 27654, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jf2(it6Var, i, b);
        }
    }

    public static final void f(it6 it6Var, lf1 lf1Var, int i) {
        Object next;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-522305515);
        int i2 = i | (b33Var.i(it6Var) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            wy4 wy4Var = it6Var.s().i;
            j(R.string.poster_look, 0, b33Var);
            List listZ = r55.Z(new g76(dz4.Y, Integer.valueOf(R.string.poster_look_clean)), new g76(dz4.Z, Integer.valueOf(R.string.poster_look_cinema)), new g76(dz4.h0, Integer.valueOf(R.string.poster_look_old_film)));
            dg2 dg2Var = dz4.j0;
            dg2Var.getClass();
            u1 u1Var = new u1(dg2Var, (byte) 0);
            while (true) {
                if (!u1Var.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = u1Var.next();
                    if (((dz4) next).X.equals(wy4Var)) {
                        break;
                    }
                }
            }
            int i3 = i2 & 14;
            boolean z = i3 == 4 || b33Var.i(it6Var);
            Object objP = b33Var.P();
            byte b = 13;
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = new if2(it6Var, b);
                b33Var.k0(objP);
            }
            d(listZ, next, (h13) objP, b33Var, 0);
            j(R.string.poster_grade, 0, b33Var);
            List listZ2 = r55.Z(new g76(o53.Y, Integer.valueOf(R.string.poster_grade_original)), new g76(o53.Z, Integer.valueOf(R.string.poster_grade_warm)), new g76(o53.h0, Integer.valueOf(R.string.poster_grade_cool)), new g76(o53.i0, Integer.valueOf(R.string.poster_grade_neon)), new g76(o53.j0, Integer.valueOf(R.string.poster_grade_film)));
            o53 o53Var = wy4Var.a;
            boolean z2 = i3 == 4 || b33Var.i(it6Var);
            Object objP2 = b33Var.P();
            byte b2 = 16;
            if (z2 || objP2 == zh0Var) {
                objP2 = new if2(it6Var, b2);
                b33Var.k0(objP2);
            }
            d(listZ2, o53Var, (h13) objP2, b33Var, 0);
            float f = wy4Var.c;
            x31 x31Var = new x31(0.0f, 1.0f);
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = new up6((byte) 13);
                b33Var.k0(objP3);
            }
            h13 h13Var = (h13) objP3;
            boolean z3 = i3 == 4 || b33Var.i(it6Var);
            Object objP4 = b33Var.P();
            byte b3 = 17;
            if (z3 || objP4 == zh0Var) {
                objP4 = new if2(it6Var, b3);
                b33Var.k0(objP4);
            }
            int i4 = ((i2 << 12) & 57344) | 35840;
            m(R.string.poster_fx_key_light, f, x31Var, h13Var, it6Var, false, null, null, (h13) objP4, b33Var, i4, 224);
            float f2 = wy4Var.b;
            x31 x31Var2 = new x31(0.0f, 1.0f);
            Object objP5 = b33Var.P();
            if (objP5 == zh0Var) {
                objP5 = new up6((byte) 14);
                b33Var.k0(objP5);
            }
            h13 h13Var2 = (h13) objP5;
            boolean z4 = i3 == 4 || b33Var.i(it6Var);
            Object objP6 = b33Var.P();
            if (z4 || objP6 == zh0Var) {
                objP6 = new if2(it6Var, (byte) 18);
                b33Var.k0(objP6);
            }
            m(R.string.poster_fx_glow, f2, x31Var2, h13Var2, it6Var, false, null, null, (h13) objP6, b33Var, i4, 224);
            float f3 = wy4Var.e;
            x31 x31Var3 = new x31(0.0f, 1.0f);
            Object objP7 = b33Var.P();
            if (objP7 == zh0Var) {
                objP7 = new up6((byte) 16);
                b33Var.k0(objP7);
            }
            h13 h13Var3 = (h13) objP7;
            boolean z5 = i3 == 4 || b33Var.i(it6Var);
            Object objP8 = b33Var.P();
            if (z5 || objP8 == zh0Var) {
                objP8 = new if2(it6Var, (byte) 19);
                b33Var.k0(objP8);
            }
            m(R.string.poster_fx_sparkle, f3, x31Var3, h13Var3, it6Var, false, null, null, (h13) objP8, b33Var, i4, 224);
            float f4 = wy4Var.d;
            x31 x31Var4 = new x31(0.0f, 1.0f);
            Object objP9 = b33Var.P();
            if (objP9 == zh0Var) {
                objP9 = new up6((byte) 17);
                b33Var.k0(objP9);
            }
            h13 h13Var4 = (h13) objP9;
            boolean z6 = i3 == 4 || b33Var.i(it6Var);
            Object objP10 = b33Var.P();
            if (z6 || objP10 == zh0Var) {
                objP10 = new if2(it6Var, (byte) 20);
                b33Var.k0(objP10);
            }
            m(R.string.poster_fx_streak, f4, x31Var4, h13Var4, it6Var, false, null, null, (h13) objP10, b33Var, i4, 224);
            float f5 = wy4Var.f;
            x31 x31Var5 = new x31(0.0f, 1.0f);
            Object objP11 = b33Var.P();
            if (objP11 == zh0Var) {
                objP11 = new up6((byte) 11);
                b33Var.k0(objP11);
            }
            h13 h13Var5 = (h13) objP11;
            boolean z7 = i3 == 4 || b33Var.i(it6Var);
            Object objP12 = b33Var.P();
            if (z7 || objP12 == zh0Var) {
                objP12 = new if2(it6Var, (byte) 14);
                b33Var.k0(objP12);
            }
            m(R.string.poster_fx_grain, f5, x31Var5, h13Var5, it6Var, false, null, null, (h13) objP12, b33Var, i4, 224);
            float f6 = wy4Var.g;
            x31 x31Var6 = new x31(0.0f, 1.0f);
            Object objP13 = b33Var.P();
            if (objP13 == zh0Var) {
                objP13 = new up6((byte) 12);
                b33Var.k0(objP13);
            }
            h13 h13Var6 = (h13) objP13;
            boolean z8 = i3 == 4 || b33Var.i(it6Var);
            Object objP14 = b33Var.P();
            if (z8 || objP14 == zh0Var) {
                objP14 = new if2(it6Var, (byte) 15);
                b33Var.k0(objP14);
            }
            m(R.string.poster_fx_rim, f6, x31Var6, h13Var6, it6Var, false, null, null, (h13) objP14, b33Var, i4, 224);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jf2(it6Var, i, (byte) 6);
        }
    }

    public static final void g(it6 it6Var, h13 h13Var) {
        fp6 fp6VarS = it6Var.s();
        fp6VarS.getClass();
        fp6 fp6VarA = fp6.a(fp6VarS, null, null, null, null, null, null, 0.0f, null, (wy4) h13Var.b(fp6VarS.i), null, null, null, 0, null, null, 32511);
        if (tt3.o0(fp6VarA, fp6VarS)) {
            return;
        }
        if (it6Var.I == null) {
            it6Var.I = fp6VarS;
        }
        it6Var.c0(fp6VarA);
        it6Var.b0(true);
        it6Var.R();
    }

    public static final void h(it6 it6Var, lf1 lf1Var, int i) {
        byte b;
        il5 il5Var;
        float f;
        or6 or6Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-427619741);
        byte b2 = 2;
        int i2 = i | (b33Var.i(it6Var) ? 4 : 2);
        byte b3 = 1;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            fp6 fp6VarS = it6Var.s();
            j(R.string.poster_format, 0, b33Var);
            im2 im2Var = im2.Y;
            im2 im2Var2 = im2.Z;
            List listZ = r55.Z(im2Var, im2Var2);
            im2 im2Var3 = fp6VarS.l;
            or6 or6Var2 = fp6VarS.a;
            int i3 = i2 & 14;
            boolean z = i3 == 4 || b33Var.i(it6Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = new uq6(it6Var, (byte) 8);
                b33Var.k0(objP);
            }
            il5 il5Var2 = il5.b;
            cv3.b(listZ, im2Var3, (h13) objP, rr5.g0(il5Var2, 16.0f, 6.0f), true, new oq6(b2), b33Var, 27654, 0);
            if (fp6VarS.l == im2Var2) {
                b33Var.b0(-346259715);
                float f2 = fp6VarS.m / 100.0f;
                x31 x31Var = new x31(0.5f, 1.0f);
                Object objP2 = b33Var.P();
                if (objP2 == zh0Var) {
                    objP2 = new up6((byte) 3);
                    b33Var.k0(objP2);
                }
                h13 h13Var = (h13) objP2;
                boolean z2 = i3 == 4 || b33Var.i(it6Var);
                Object objP3 = b33Var.P();
                if (z2 || objP3 == zh0Var) {
                    objP3 = new if2(it6Var, b3);
                    b33Var.k0(objP3);
                }
                il5Var = il5Var2;
                f = 16.0f;
                or6Var = or6Var2;
                m(R.string.poster_quality, f2, x31Var, h13Var, it6Var, false, null, null, (h13) objP3, b33Var, ((i2 << 12) & 57344) | 35840, 224);
                b33Var.q(false);
            } else {
                il5Var = il5Var2;
                f = 16.0f;
                or6Var = or6Var2;
                b33Var.b0(-346104033);
                b33Var.q(false);
            }
            b = 1;
            z69.b(un9.j(R.string.poster_size_info, new Object[]{Integer.valueOf(or6Var.X), Integer.valueOf(or6Var.Y), tt3.L0(or6Var, b33Var)}, b33Var), rr5.f0(il5Var, f), -26272052956626944L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).e, b33Var, 48, 0, 131064);
        } else {
            b = 1;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jf2(it6Var, i, b);
        }
    }

    public static final void i(int i, int i2, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(949937496);
        int i3 = (b33Var.e(i) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            f72.l(un9.i(i, b33Var), b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zn3(i, i2, (byte) 8);
        }
    }

    public static final void j(int i, int i2, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1523767527);
        int i3 = (b33Var.e(i) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            f72.m(un9.i(i, b33Var), b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zn3(i, i2, (byte) 7);
        }
    }

    public static final void k(it6 it6Var, lf1 lf1Var, int i) {
        it6 it6Var2;
        b33 b33Var;
        int i2;
        dd6 dd6Var;
        int i3;
        int i4;
        zh0 zh0Var;
        byte b;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(784271813);
        int i5 = i | (b33Var2.i(it6Var) ? 4 : 2);
        byte b2 = 3;
        if (b33Var2.S(i5 & 1, (i5 & 3) != 2)) {
            int i6 = i5 & 14;
            boolean z = i6 == 4 || b33Var2.i(it6Var);
            Object objP = b33Var2.P();
            byte b3 = 12;
            zh0 zh0Var2 = kf1.a;
            if (z || objP == zh0Var2) {
                objP = new if2(it6Var, b3);
                b33Var2.k0(objP);
            }
            h13 h13Var = (h13) objP;
            h13Var.getClass();
            b33Var2.b0(670992906);
            q9 q9Var = new q9(b2);
            boolean zG = b33Var2.g(h13Var);
            Object objP2 = b33Var2.P();
            if (zG || objP2 == zh0Var2) {
                objP2 = new mi0(h13Var, (byte) 11);
                b33Var2.k0(objP2);
            }
            u55 u55VarI0 = k75.i0(q9Var, (h13) objP2, b33Var2, 0);
            boolean zI = b33Var2.i(u55VarI0);
            Object objP3 = b33Var2.P();
            if (zI || objP3 == zh0Var2) {
                objP3 = new p71(u55VarI0, (byte) 4);
                b33Var2.k0(objP3);
            }
            f13 f13Var = (f13) objP3;
            b33Var2.q(false);
            boolean z2 = i6 == 4 || b33Var2.i(it6Var);
            Object objP4 = b33Var2.P();
            byte b4 = 5;
            if (z2 || objP4 == zh0Var2) {
                objP4 = new if2(it6Var, b4);
                b33Var2.k0(objP4);
            }
            h13 h13Var2 = (h13) objP4;
            h13Var2.getClass();
            b33Var2.b0(-633177695);
            q9 q9Var2 = new q9(b2);
            boolean zG2 = b33Var2.g(h13Var2);
            Object objP5 = b33Var2.P();
            if (zG2 || objP5 == zh0Var2) {
                objP5 = new mi0(h13Var2, (byte) 10);
                b33Var2.k0(objP5);
            }
            u55 u55VarI02 = k75.i0(q9Var2, (h13) objP5, b33Var2, 0);
            boolean zI2 = b33Var2.i(u55VarI02);
            Object objP6 = b33Var2.P();
            if (zI2 || objP6 == zh0Var2) {
                objP6 = new p71(u55VarI02, (byte) 3);
                b33Var2.k0(objP6);
            }
            b33Var2.q(false);
            final fp6 fp6VarS = it6Var.s();
            dd6 dd6Var2 = fp6VarS.h;
            cs6 cs6Var = fp6VarS.n;
            f72.k(rw.Y(734409240, new kq6((Object) cs6Var, objP6, (Object) f13Var, (Object) it6Var, (byte) 0), b33Var2), b33Var2, 6);
            if (cs6Var != null) {
                b33Var2.b0(2065982358);
                e(it6Var, b33Var2, 8 | i6);
            } else {
                b33Var2.b0(-379040003);
            }
            b33Var2.q(false);
            if (cs6Var != null) {
                b33Var2.b0(2065983674);
                t(it6Var, cs6Var, b33Var2, 8 | i6);
            } else {
                b33Var2.b0(-378995363);
            }
            b33Var2.q(false);
            if (it6Var.u()) {
                b33Var2.b0(2065986355);
                kz7.g(it6Var, b33Var2, 8 | i6);
            } else {
                b33Var2.b0(-378918979);
            }
            b33Var2.q(false);
            byte b5 = 7;
            if (it6Var.u()) {
                b33Var2.b0(-378859521);
                float f = dd6Var2.a;
                x31 x31Var = new x31(0.3f, 3.0f);
                Object objP7 = b33Var2.P();
                if (objP7 == zh0Var2) {
                    objP7 = new up6((byte) 6);
                    b33Var2.k0(objP7);
                }
                h13 h13Var3 = (h13) objP7;
                boolean z3 = i6 == 4 || b33Var2.i(it6Var);
                Object objP8 = b33Var2.P();
                if (z3 || objP8 == zh0Var2) {
                    objP8 = new if2(it6Var, b5);
                    b33Var2.k0(objP8);
                }
                int i7 = (i5 << 12) & 57344;
                i4 = i5;
                dd6Var = dd6Var2;
                m(R.string.poster_photo_size, f, x31Var, h13Var3, it6Var, false, null, null, (h13) objP8, b33Var2, 35840 | i7, 224);
                g76 g76VarI = it6Var.I(it6Var.s());
                float fFloatValue = ((Number) g76VarI.X).floatValue();
                float fFloatValue2 = ((Number) g76VarI.Y).floatValue();
                boolean z4 = fFloatValue > 1.0f;
                boolean z5 = fFloatValue2 > 1.0f;
                float f2 = dd6Var.b;
                x31 x31Var2 = z4 ? new x31(-fFloatValue, fFloatValue) : new x31(-1.0f, 1.0f);
                boolean zI3 = b33Var2.i(fp6VarS);
                Object objP9 = b33Var2.P();
                if (zI3 || objP9 == zh0Var2) {
                    final byte b6 = 0;
                    objP9 = new h13() { // from class: lq6
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            byte b7 = b6;
                            fp6 fp6Var = fp6VarS;
                            float fFloatValue3 = ((Float) obj).floatValue();
                            switch (b7) {
                                case 0:
                                    return yq6.v(fFloatValue3 / fp6Var.a.X);
                                default:
                                    return yq6.v(fFloatValue3 / fp6Var.a.Y);
                            }
                        }
                    };
                    b33Var2.k0(objP9);
                }
                h13 h13Var4 = (h13) objP9;
                boolean z6 = i6 == 4 || b33Var2.i(it6Var);
                Object objP10 = b33Var2.P();
                if (z6 || objP10 == zh0Var2) {
                    b = 8;
                    objP10 = new if2(it6Var, b);
                    b33Var2.k0(objP10);
                } else {
                    b = 8;
                }
                int i8 = 32768 | i7;
                byte b7 = b;
                m(R.string.poster_photo_shift_x, f2, x31Var2, h13Var4, it6Var, z4, null, null, (h13) objP10, b33Var2, i8, 192);
                float f3 = dd6Var.c;
                x31 x31Var3 = z5 ? new x31(-fFloatValue2, fFloatValue2) : new x31(-1.0f, 1.0f);
                boolean zI4 = b33Var2.i(fp6VarS);
                Object objP11 = b33Var2.P();
                zh0Var = zh0Var2;
                if (zI4 || objP11 == zh0Var) {
                    final byte b8 = 1;
                    objP11 = new h13() { // from class: lq6
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            byte b72 = b8;
                            fp6 fp6Var = fp6VarS;
                            float fFloatValue3 = ((Float) obj).floatValue();
                            switch (b72) {
                                case 0:
                                    return yq6.v(fFloatValue3 / fp6Var.a.X);
                                default:
                                    return yq6.v(fFloatValue3 / fp6Var.a.Y);
                            }
                        }
                    };
                    b33Var2.k0(objP11);
                }
                h13 h13Var5 = (h13) objP11;
                i3 = i6;
                boolean z7 = i3 == 4 || b33Var2.i(it6Var);
                Object objP12 = b33Var2.P();
                if (z7 || objP12 == zh0Var) {
                    objP12 = new if2(it6Var, (byte) 11);
                    b33Var2.k0(objP12);
                }
                m(R.string.poster_photo_shift_y, f3, x31Var3, h13Var5, it6Var, z5, null, null, (h13) objP12, b33Var2, i8, 192);
                f72.k(rw.Y(-589659668, new jf2(it6Var, (byte) 5), b33Var2), b33Var2, 6);
                a(it6Var, cs6Var != null, b33Var2, b7 | i3);
                i2 = 0;
                b33Var2.q(false);
            } else {
                i2 = 0;
                dd6Var = dd6Var2;
                i3 = i6;
                i4 = i5;
                zh0Var = zh0Var2;
                b33Var2.b0(-377692867);
                b33Var2.q(false);
            }
            j(R.string.poster_photo_group_background, i2, b33Var2);
            float f4 = dd6Var.f;
            pi4 pi4Var = dd6Var.i;
            x31 x31Var4 = new x31(0.0f, 0.7f);
            Object objP13 = b33Var2.P();
            if (objP13 == zh0Var) {
                objP13 = new up6((byte) 15);
                b33Var2.k0(objP13);
            }
            h13 h13Var6 = (h13) objP13;
            boolean z8 = i3 == 4 || b33Var2.i(it6Var);
            Object objP14 = b33Var2.P();
            byte b9 = 21;
            if (z8 || objP14 == zh0Var) {
                objP14 = new if2(it6Var, b9);
                b33Var2.k0(objP14);
            }
            int i9 = 35840 | ((i4 << 12) & 57344);
            m(R.string.poster_photo_dim, f4, x31Var4, h13Var6, it6Var, false, null, null, (h13) objP14, b33Var2, i9, 224);
            float f5 = dd6Var.g;
            x31 x31Var5 = new x31(0.0f, 1.0f);
            Object objP15 = b33Var2.P();
            if (objP15 == zh0Var) {
                objP15 = new up6((byte) 21);
                b33Var2.k0(objP15);
            }
            h13 h13Var7 = (h13) objP15;
            boolean z9 = i3 == 4 || b33Var2.i(it6Var);
            Object objP16 = b33Var2.P();
            if (z9 || objP16 == zh0Var) {
                objP16 = new if2(it6Var, (byte) 29);
                b33Var2.k0(objP16);
            }
            m(R.string.poster_photo_blur, f5, x31Var5, h13Var7, it6Var, false, null, null, (h13) objP16, b33Var2, i9, 224);
            float f6 = dd6Var.h;
            x31 x31Var6 = new x31(0.0f, 1.0f);
            Object objP17 = b33Var2.P();
            if (objP17 == zh0Var) {
                objP17 = new vq6((byte) 1);
                b33Var2.k0(objP17);
            }
            h13 h13Var8 = (h13) objP17;
            boolean z10 = i3 == 4 || b33Var2.i(it6Var);
            Object objP18 = b33Var2.P();
            if (z10 || objP18 == zh0Var) {
                objP18 = new uq6(it6Var, (byte) 6);
                b33Var2.k0(objP18);
            }
            m(R.string.poster_card_light, f6, x31Var6, h13Var8, it6Var, false, null, null, (h13) objP18, b33Var2, i9, 224);
            it6Var2 = it6Var;
            j(R.string.poster_light_color, 0, b33Var2);
            ll5 ll5VarG0 = rr5.g0(l68.f(il5.b, 1.0f), 14.0f, 6.0f);
            el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.t0, b33Var2, 54);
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
            nl8.B(b33Var2, t.O0, el7VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            String strI = un9.i(R.string.poster_light_auto, b33Var2);
            boolean z11 = pi4Var == pi4.Z;
            boolean z12 = i3 == 4 || b33Var2.i(it6Var2);
            Object objP19 = b33Var2.P();
            if (z12 || objP19 == zh0Var) {
                objP19 = new iq6(it6Var2, (byte) 7);
                b33Var2.k0(objP19);
            }
            f72.n(strI, null, z11, false, null, (f13) objP19, b33Var2, 0, 26);
            b33Var = b33Var2;
            b33Var.b0(1791424548);
            dg2 dg2Var = pi4.i0;
            ArrayList arrayList = new ArrayList();
            dg2Var.getClass();
            u1 u1Var = new u1(dg2Var, (byte) 0);
            while (u1Var.hasNext()) {
                Object next = u1Var.next();
                if (((pi4) next).X != null) {
                    arrayList.add(next);
                }
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                pi4 pi4Var2 = (pi4) arrayList.get(i10);
                pi4Var2.X.getClass();
                long jLongValue = ((int) r0.longValue()) << 32;
                boolean z13 = pi4Var == pi4Var2;
                boolean zE = (i3 == 4 || b33Var.i(it6Var2)) | b33Var.e(pi4Var2.ordinal());
                Object objP20 = b33Var.P();
                if (zE || objP20 == zh0Var) {
                    objP20 = new sf6(it6Var2, pi4Var2, (byte) 10);
                    b33Var.k0(objP20);
                }
                f72.j(jLongValue, z13, (f13) objP20, b33Var, 0);
                i10 = i11;
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            it6Var2 = it6Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jf2(it6Var2, i, (byte) 3);
        }
    }

    public static final void l(it6 it6Var, h13 h13Var, lf1 lf1Var, int i) {
        it6Var.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1349569201);
        int i2 = (b33Var.i(it6Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= b33Var.i(h13Var) ? 32 : 16;
        }
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            ll5 ll5VarJ0 = rr5.j0(st3.N(l68.c, st3.E(b33Var), false, 14), 0.0f, 8.0f, 0.0f, 0.0f, 13);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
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
            switch (it6Var.B().ordinal()) {
                case 0:
                    b33Var.b0(-2037713401);
                    k(it6Var, b33Var, (i2 & 14) | 8);
                    b33Var.q(false);
                    break;
                case 1:
                    b33Var.b0(-2037711962);
                    c(it6Var, b33Var, (i2 & 14) | 8);
                    b33Var.q(false);
                    break;
                case 2:
                    b33Var.b0(-2037710521);
                    p(it6Var, b33Var, (i2 & 14) | 8);
                    b33Var.q(false);
                    break;
                case 3:
                    b33Var.b0(-2037708884);
                    b(it6Var, b33Var, (i2 & 14) | 8);
                    b33Var.q(false);
                    break;
                case 4:
                    b33Var.b0(-2037707191);
                    f(it6Var, b33Var, (i2 & 14) | 8);
                    b33Var.q(false);
                    break;
                case 5:
                    b33Var.b0(-2037705690);
                    s(it6Var, b33Var, (i2 & 14) | 8);
                    b33Var.q(false);
                    break;
                case 6:
                    b33Var.b0(-2037704132);
                    o(it6Var, h13Var, b33Var, (i2 & 112) | (i2 & 14) | 8);
                    b33Var.q(false);
                    break;
                case 7:
                    b33Var.b0(-2037702009);
                    n(it6Var, b33Var, (i2 & 14) | 8);
                    b33Var.q(false);
                    break;
                case 8:
                    b33Var.b0(-2037700504);
                    h(it6Var, b33Var, (i2 & 14) | 8);
                    b33Var.q(false);
                    break;
                default:
                    throw yf9.c(b33Var, -2037714444, false);
            }
            u06.x(il5.b, 16.0f, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new eq6(it6Var, h13Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(final int i, final float f, final x31 x31Var, final h13 h13Var, final it6 it6Var, boolean z, h13 h13Var2, h13 h13Var3, final h13 h13Var4, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        final boolean z2;
        int i5;
        int i6;
        b33 b33Var;
        final h13 h13Var5;
        final h13 h13Var6;
        zb7 zb7VarU;
        h13 h13Var7;
        h13 h13Var8;
        int i7;
        h13 h13Var9;
        Object obj;
        h13 h13Var10;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1131444392);
        if ((i2 & 6) == 0) {
            i4 = (b33Var2.e(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var2.d(f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= b33Var2.g(x31Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= b33Var2.i(h13Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= (i2 & 32768) == 0 ? b33Var2.g(it6Var) : b33Var2.i(it6Var) ? 16384 : 8192;
        }
        int i8 = i3 & 32;
        if (i8 != 0) {
            i4 |= 196608;
        } else {
            if ((196608 & i2) == 0) {
                z2 = z;
                i4 |= b33Var2.h(z2) ? 131072 : 65536;
            }
            i5 = i3 & 64;
            if (i5 != 0) {
                if ((1572864 & i2) == 0) {
                    i4 |= b33Var2.i(h13Var2) ? 1048576 : 524288;
                }
                i6 = i3 & 128;
                if (i6 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    i4 |= b33Var2.i(h13Var3) ? 8388608 : 4194304;
                }
                if ((i2 & 100663296) == 0) {
                    i4 |= b33Var2.i(h13Var4) ? 67108864 : 33554432;
                }
                boolean z3 = false;
                if (b33Var2.S(i4 & 1, (i4 & 38347923) != 38347922)) {
                    boolean z4 = i8 != 0 ? true : z2;
                    Object obj2 = kf1.a;
                    if (i5 != 0) {
                        Object objP = b33Var2.P();
                        if (objP == obj2) {
                            objP = new up6((byte) 7);
                            b33Var2.k0(objP);
                        }
                        h13Var7 = (h13) objP;
                    } else {
                        h13Var7 = h13Var2;
                    }
                    if (i6 != 0) {
                        Object objP2 = b33Var2.P();
                        if (objP2 == obj2) {
                            objP2 = new up6((byte) 7);
                            b33Var2.k0(objP2);
                        }
                        h13Var8 = (h13) objP2;
                    } else {
                        h13Var8 = h13Var3;
                    }
                    float f2 = x31Var.b;
                    float f3 = x31Var.a;
                    float f4 = f2 - f3;
                    Float fValueOf = Float.valueOf(f4);
                    h13 h13Var11 = h13Var8;
                    if (f4 <= 0.0f) {
                        fValueOf = null;
                    }
                    float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
                    float fA = v62.A((((Number) h13Var7.b(Float.valueOf(f))).floatValue() - f3) / fFloatValue, 0.0f, 1.0f);
                    String strI = un9.i(i, b33Var2);
                    String str = (String) h13Var.b(Float.valueOf(f));
                    boolean zD = ((29360128 & i4) == 8388608) | ((234881024 & i4) == 67108864) | ((i4 & 896) == 256) | b33Var2.d(fFloatValue);
                    Object objP3 = b33Var2.P();
                    if (zD || objP3 == obj2) {
                        i7 = i4;
                        h13Var9 = h13Var7;
                        obj = obj2;
                        h13Var10 = h13Var11;
                        Object je4Var = new je4(h13Var4, (Object) h13Var10, (Object) x31Var, fFloatValue, (byte) 2);
                        b33Var2.k0(je4Var);
                        objP3 = je4Var;
                    } else {
                        i7 = i4;
                        obj = obj2;
                        h13Var9 = h13Var7;
                        h13Var10 = h13Var11;
                    }
                    h13 h13Var12 = (h13) objP3;
                    if ((57344 & i7) == 16384 || ((i7 & 32768) != 0 && b33Var2.i(it6Var))) {
                        z3 = true;
                    }
                    Object objP4 = b33Var2.P();
                    if (z3 || objP4 == obj) {
                        objP4 = new iq6(it6Var, (byte) 6);
                        b33Var2.k0(objP4);
                    }
                    b33Var = b33Var2;
                    f72.p(strI, str, fA, z4, h13Var12, (f13) objP4, b33Var, (i7 >> 6) & 7168, 0);
                    h13Var6 = h13Var10;
                    z2 = z4;
                    h13Var5 = h13Var9;
                } else {
                    b33Var = b33Var2;
                    b33Var.V();
                    h13Var5 = h13Var2;
                    h13Var6 = h13Var3;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13() { // from class: qq6
                        @Override // defpackage.v13
                        public final Object l(Object obj3, Object obj4) {
                            ((Integer) obj4).getClass();
                            yq6.m(i, f, x31Var, h13Var, it6Var, z2, h13Var5, h13Var6, h13Var4, (lf1) obj3, o42.t0(i2 | 1), i3);
                            return dj9.a;
                        }
                    };
                    return;
                }
                return;
            }
            i4 |= 1572864;
            i6 = i3 & 128;
            if (i6 != 0) {
            }
            if ((i2 & 100663296) == 0) {
            }
            boolean z32 = false;
            if (b33Var2.S(i4 & 1, (i4 & 38347923) != 38347922)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        z2 = z;
        i5 = i3 & 64;
        if (i5 != 0) {
        }
        i6 = i3 & 128;
        if (i6 != 0) {
        }
        if ((i2 & 100663296) == 0) {
        }
        boolean z322 = false;
        if (b33Var2.S(i4 & 1, (i4 & 38347923) != 38347922)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v34 */
    public static final void n(it6 it6Var, lf1 lf1Var, int i) {
        it6 it6Var2;
        b33 b33Var;
        ?? r1;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        lb0 lb0Var = t.v0;
        vs vsVar = rw.e;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-2108802159);
        int i2 = i | (b33Var2.i(it6Var) ? 4 : 2);
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            List list = it6Var.s().b;
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((tr6) it.next()).a);
            }
            Set setX1 = i81.x1(arrayList);
            String strJ = un9.j(R.string.poster_pick_count, new Object[]{Integer.valueOf(setX1.size())}, b33Var2);
            b89 b89VarA = b89.a(((dh9) b33Var2.k(i89.b)).i, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
            il5 il5Var = il5.b;
            il5 il5Var2 = il5Var;
            boolean z = false;
            Set set = setX1;
            z69.b(strJ, rr5.g0(il5Var, 16.0f, 4.0f), -3671307979849728L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var2, 48, 0, 131064);
            b33 b33Var3 = b33Var2;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var3, 0);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, il5Var2);
            ff1.l.getClass();
            b33Var3.e0();
            boolean z2 = b33Var3.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var4, ka1VarA);
            nl8.B(b33Var3, ne1Var3, sb6VarM);
            fo0.t(iHashCode, b33Var3, ne1Var2, b33Var3);
            nl8.B(b33Var3, ne1Var, ll5VarB);
            b33Var3.b0(1622129745);
            it6 it6Var3 = it6Var;
            b33 b33Var4 = b33Var3;
            for (tr6 tr6Var : (List) it6Var3.e.getValue()) {
                String str = tr6Var.a;
                String str2 = tr6Var.d;
                Set set2 = set;
                boolean zContains = set2.contains(str);
                boolean z3 = set2.size() >= 5 && !zContains;
                ll5 ll5VarK0 = mj7.k0(l68.f(il5Var2, 1.0f), z3 ? 0.45f : 1.0f);
                boolean z4 = !z3;
                boolean zH = b33Var4.h(zContains) | b33Var4.i(set2) | b33Var4.i(tr6Var) | ((i2 & 14) == 4 || b33Var4.i(it6Var3));
                Object objP = b33Var4.P();
                if (zH || objP == kf1.a) {
                    objP = new tb1(zContains, set2, tr6Var, it6Var3);
                    b33Var4.k0(objP);
                }
                ll5 ll5VarG0 = rr5.g0(eh9.Z(ll5VarK0, z4, null, null, (f13) objP, 14), 16.0f, 7.0f);
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var4, 48);
                int iHashCode2 = Long.hashCode(b33Var4.U);
                sb6 sb6VarM2 = b33Var4.m();
                ll5 ll5VarB2 = bi1.B(b33Var4, ll5VarG0);
                ff1.l.getClass();
                b33Var4.e0();
                if (b33Var4.T) {
                    b33Var4.l(do3Var);
                } else {
                    b33Var4.n0();
                }
                nl8.B(b33Var4, ne1Var4, el7VarA);
                nl8.B(b33Var4, ne1Var3, sb6VarM2);
                fo0.t(iHashCode2, b33Var4, ne1Var2, b33Var4);
                nl8.B(b33Var4, ne1Var, ll5VarB2);
                ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var2, 40.0f), hk7.b(6.0f)), -62446578215944192L, oz.z);
                b85 b85VarC = de0.c(t.j0, false);
                int iHashCode3 = Long.hashCode(b33Var4.U);
                sb6 sb6VarM3 = b33Var4.m();
                ll5 ll5VarB3 = bi1.B(b33Var4, ll5VarH);
                b33Var4.e0();
                if (b33Var4.T) {
                    b33Var4.l(do3Var);
                } else {
                    b33Var4.n0();
                }
                nl8.B(b33Var4, ne1Var4, b85VarC);
                nl8.B(b33Var4, ne1Var3, sb6VarM3);
                fo0.t(iHashCode3, b33Var4, ne1Var2, b33Var4);
                nl8.B(b33Var4, ne1Var, ll5VarB3);
                if (str2 != null) {
                    b33Var4.b0(1479669811);
                    x33 x33Var = x33.a;
                    k02.a(x33.o(120, str2), l68.c, kj1.a, b33Var4, 1573296);
                    r1 = 0;
                } else {
                    r1 = 0;
                    b33Var4.b0(1479839908);
                }
                b33Var4.q(r1);
                b33Var4.q(true);
                d6.j(b33Var4, l68.o(il5Var2, 12.0f));
                e84 e84Var = new e84(1.0f, true);
                ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var4, r1);
                int iHashCode4 = Long.hashCode(b33Var4.U);
                sb6 sb6VarM4 = b33Var4.m();
                ll5 ll5VarB4 = bi1.B(b33Var4, e84Var);
                b33Var4.e0();
                if (b33Var4.T) {
                    b33Var4.l(do3Var);
                } else {
                    b33Var4.n0();
                }
                nl8.B(b33Var4, ne1Var4, ka1VarA2);
                nl8.B(b33Var4, ne1Var3, sb6VarM4);
                fo0.t(iHashCode4, b33Var4, ne1Var2, b33Var4);
                nl8.B(b33Var4, ne1Var, ll5VarB4);
                String str3 = tr6Var.b;
                rb2 rb2Var = i89.b;
                b89 b89Var = ((dh9) b33Var4.k(rb2Var)).i;
                ax2 ax2Var = ax2.l0;
                set = set2;
                b33 b33Var5 = b33Var4;
                z69.b(str3, null, -3671307979849728L, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(b89Var, 0L, hk8.h(15), ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var5, 0, 24960, 110586);
                z69.b(tr6Var.c, null, -26272052956626944L, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var5.k(rb2Var)).j, 0L, 0L, ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var5, 0, 24960, 110586);
                b33 b33Var6 = b33Var5;
                b33Var6.q(true);
                f72.t(zContains, null, b33Var6, 0, 2);
                b33Var6.q(true);
                it6Var3 = it6Var;
                z = false;
                il5Var2 = il5Var2;
                ne1Var = ne1Var;
                ne1Var2 = ne1Var2;
                do3Var = do3Var;
                ne1Var3 = ne1Var3;
                b33Var4 = b33Var6;
            }
            boolean z5 = z;
            it6Var2 = it6Var3;
            b33Var4.q(z5);
            b33Var4.q(true);
            b33Var = b33Var4;
        } else {
            it6Var2 = it6Var;
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jf2(it6Var2, i, (byte) 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05ea A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x05ec  */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(it6 it6Var, h13 h13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        byte b;
        q9 q9Var;
        int i2;
        int i3;
        Context context;
        dm8 dm8Var;
        Context context2;
        ne1 ne1Var;
        mb0 mb0Var;
        vs vsVar;
        e86 e86Var;
        il5 il5Var;
        ne1 ne1Var2;
        ne1 ne1Var3;
        int i4;
        int i5;
        ?? r3;
        int i6;
        final it6 it6Var2;
        zh0 zh0Var;
        zh0 zh0Var2;
        boolean z;
        lj3 lj3Var;
        int i7;
        vs vsVar2;
        zh0 zh0Var3;
        int i8;
        ne1 ne1Var4;
        ne1 ne1Var5;
        ne1 ne1Var6;
        b33 b33Var2;
        boolean zI;
        zh0 zh0Var4;
        ne1 ne1Var7;
        ne1 ne1Var8;
        float f;
        zh0 zh0Var5;
        b33 b33Var3;
        fk7 fk7Var;
        final gm8 gm8Var;
        Context context3;
        final it6 it6Var3;
        Object ii6Var;
        b33 b33Var4;
        boolean zI2;
        Object objP;
        float f2;
        Object next;
        final it6 it6Var4 = it6Var;
        h13 h13Var2 = h13Var;
        ne1 ne1Var9 = t.M0;
        ne1 ne1Var10 = t.P0;
        ne1 ne1Var11 = t.N0;
        ne1 ne1Var12 = t.O0;
        mb0 mb0Var2 = t.s0;
        vs vsVar3 = rw.e;
        b33 b33Var5 = (b33) lf1Var;
        b33Var5.c0(531317667);
        byte b2 = 2;
        int i9 = i | (b33Var5.i(it6Var4) ? 4 : 2);
        if ((i & 48) == 0) {
            i9 |= b33Var5.i(h13Var2) ? 32 : 16;
        }
        int i10 = i9;
        if (b33Var5.S(i10 & 1, (i10 & 19) != 18)) {
            Context context4 = (Context) b33Var5.k(ch.b);
            q9 q9Var2 = new q9(b2);
            int i11 = i10 & 14;
            int i12 = i10 & 112;
            boolean zI3 = (i11 == 4 || b33Var5.i(it6Var4)) | (i12 == 32) | b33Var5.i(context4);
            Object objP2 = b33Var5.P();
            zh0 zh0Var6 = kf1.a;
            if (zI3 || objP2 == zh0Var6) {
                q9Var = q9Var2;
                i2 = i11;
                i3 = 0;
                ox3 ox3Var = new ox3(it6Var4, h13Var2, false, context4, (byte) 17);
                context4 = context4;
                b33Var5.k0(ox3Var);
                objP2 = ox3Var;
            } else {
                q9Var = q9Var2;
                i2 = i11;
                i3 = 0;
            }
            u55 u55VarI0 = k75.i0(q9Var, (h13) objP2, b33Var5, i3);
            lu7 lu7VarA = it6Var4.A();
            e86 e86Var2 = it6Var4.r;
            iu7 iu7Var = lu7VarA instanceof iu7 ? (iu7) lu7VarA : null;
            if (iu7Var != null) {
                Iterator it = it6Var4.s().j.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (tt3.o0(((dm8) next).a, iu7Var.a)) {
                            break;
                        }
                    }
                }
                context = context4;
                dm8Var = (dm8) next;
            } else {
                context = context4;
                dm8Var = null;
            }
            String strJ = un9.j(R.string.poster_sticker_count, new Object[]{Integer.valueOf(it6Var4.s().j.size())}, b33Var5);
            b89 b89Var = ((dh9) b33Var5.k(i89.b)).j;
            il5 il5Var2 = il5.b;
            z69.b(strJ, rr5.g0(il5Var2, 16.0f, 2.0f), -26272052956626944L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var5, 48, 0, 131064);
            f72.k(rw.Y(-1749973130, new kl6((Object) it6Var4, (Object) u55VarI0, (byte) 5), b33Var5), b33Var5, 6);
            if (dm8Var != null) {
                b33Var5.b0(1531316411);
                ne1Var2 = ne1Var10;
                Context context5 = context;
                final dm8 dm8Var2 = dm8Var;
                f72.k(rw.Y(150416529, new kq6(it6Var4, (Object) dm8Var, (Object) context, (Object) h13Var, (byte) 1), b33Var5), b33Var5, 6);
                float f3 = dm8Var2.f;
                x31 x31Var = new x31(0.0f, 1.0f);
                Object objP3 = b33Var5.P();
                if (objP3 == zh0Var6) {
                    objP3 = new up6((byte) 18);
                    b33Var5.k0(objP3);
                }
                h13 h13Var3 = (h13) objP3;
                gq6 gq6Var = new gq6(0.25f, (byte) 16);
                gq6 gq6Var2 = new gq6(0.25f, (byte) 5);
                i5 = i2;
                boolean zI4 = (i5 == 4 || b33Var5.i(it6Var4)) | b33Var5.i(dm8Var2);
                Object objP4 = b33Var5.P();
                if (zI4 || objP4 == zh0Var6) {
                    f2 = f3;
                    final byte b3 = 0;
                    objP4 = new h13() { // from class: sq6
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            byte b4 = b3;
                            dj9 dj9Var = dj9.a;
                            dm8 dm8Var3 = dm8Var2;
                            it6 it6Var5 = it6Var4;
                            float fFloatValue = ((Float) obj).floatValue();
                            switch (b4) {
                                case 0:
                                    it6Var5.o0(dm8Var3.a, true, new gq6(fFloatValue, (byte) 6));
                                    break;
                                default:
                                    it6Var5.o0(dm8Var3.a, true, new gq6(fFloatValue, (byte) 17));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var5.k0(objP4);
                } else {
                    f2 = f3;
                }
                int i13 = 35840 | ((i10 << 12) & 57344);
                e86Var = e86Var2;
                context2 = context5;
                vsVar = vsVar3;
                il5Var = il5Var2;
                ne1Var = ne1Var12;
                ne1Var3 = ne1Var11;
                mb0Var = mb0Var2;
                zh0Var = zh0Var6;
                i4 = i12;
                i6 = 4;
                m(R.string.poster_size, f2, x31Var, h13Var3, it6Var4, false, gq6Var, gq6Var2, (h13) objP4, b33Var5, i13, 32);
                float f4 = dm8Var2.g;
                x31 x31Var2 = new x31(-180.0f, 180.0f);
                Object objP5 = b33Var5.P();
                if (objP5 == zh0Var) {
                    objP5 = new up6((byte) 19);
                    b33Var5.k0(objP5);
                }
                h13 h13Var4 = (h13) objP5;
                boolean zI5 = (i5 == 4 || b33Var5.i(it6Var4)) | b33Var5.i(dm8Var2);
                Object objP6 = b33Var5.P();
                if (zI5 || objP6 == zh0Var) {
                    final byte b4 = 1;
                    objP6 = new h13() { // from class: sq6
                        @Override // defpackage.h13
                        public final Object b(Object obj) {
                            byte b42 = b4;
                            dj9 dj9Var = dj9.a;
                            dm8 dm8Var3 = dm8Var2;
                            it6 it6Var5 = it6Var4;
                            float fFloatValue = ((Float) obj).floatValue();
                            switch (b42) {
                                case 0:
                                    it6Var5.o0(dm8Var3.a, true, new gq6(fFloatValue, (byte) 6));
                                    break;
                                default:
                                    it6Var5.o0(dm8Var3.a, true, new gq6(fFloatValue, (byte) 17));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var5.k0(objP6);
                }
                m(R.string.poster_turn, f4, x31Var2, h13Var4, it6Var, false, null, null, (h13) objP6, b33Var5, i13, 224);
                it6Var2 = it6Var;
                r3 = 0;
                b33Var5.q(false);
            } else {
                context2 = context;
                ne1Var = ne1Var12;
                mb0Var = mb0Var2;
                vsVar = vsVar3;
                e86Var = e86Var2;
                il5Var = il5Var2;
                ne1Var2 = ne1Var10;
                ne1Var3 = ne1Var11;
                i4 = i12;
                i5 = i2;
                r3 = 0;
                r3 = 0;
                i6 = 4;
                it6Var2 = it6Var4;
                zh0Var = zh0Var6;
                if (it6Var2.s().j.isEmpty()) {
                    b33Var5.b0(1532455103);
                    b33Var5.q(false);
                } else {
                    b33Var5.b0(1532407053);
                    i(R.string.poster_sticker_hint, 0, b33Var5);
                    b33Var5.q(false);
                }
            }
            j(R.string.poster_my_stickers, r3, b33Var5);
            if (((List) e86Var.getValue()).isEmpty()) {
                b33Var5.b0(1532529224);
                i(R.string.poster_my_stickers_empty, r3, b33Var5);
                b33Var5.q(r3);
                h13Var2 = h13Var;
                it6Var4 = it6Var2;
                b33Var = b33Var5;
                b = 1;
            } else {
                b33Var5.b0(1532636546);
                ArrayList arrayListC0 = i81.C0((List) e86Var.getValue(), i6);
                il5 il5Var3 = il5Var;
                ll5 ll5VarH0 = rr5.h0(il5Var3, 12.0f, 0.0f, 2);
                vs vsVar4 = vsVar;
                ka1 ka1VarA = ia1.a(vsVar4, t.v0, b33Var5, r3);
                int iHashCode = Long.hashCode(b33Var5.U);
                sb6 sb6VarM = b33Var5.m();
                ll5 ll5VarB = bi1.B(b33Var5, ll5VarH0);
                ff1.l.getClass();
                b33Var5.e0();
                boolean z2 = b33Var5.T;
                do3 do3Var = p74.W0;
                if (z2) {
                    b33Var5.l(do3Var);
                } else {
                    b33Var5.n0();
                }
                ne1 ne1Var13 = ne1Var;
                nl8.B(b33Var5, ne1Var13, ka1VarA);
                ne1 ne1Var14 = ne1Var3;
                nl8.B(b33Var5, ne1Var14, sb6VarM);
                ne1 ne1Var15 = ne1Var2;
                fo0.t(iHashCode, b33Var5, ne1Var15, b33Var5);
                ne1 ne1Var16 = ne1Var9;
                nl8.B(b33Var5, ne1Var16, ll5VarB);
                b33Var5.b0(-132410184);
                int size = arrayListC0.size();
                int i14 = 0;
                b33 b33Var6 = b33Var5;
                while (i14 < size) {
                    int i15 = i14 + 1;
                    List list = (List) arrayListC0.get(i14);
                    ll5 ll5VarF = l68.f(il5Var3, 1.0f);
                    ArrayList arrayList = arrayListC0;
                    int i16 = size;
                    zh0 zh0Var7 = zh0Var;
                    mb0 mb0Var3 = mb0Var;
                    el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), mb0Var3, b33Var6, 6);
                    il5 il5Var4 = il5Var3;
                    int iHashCode2 = Long.hashCode(b33Var6.U);
                    sb6 sb6VarM2 = b33Var6.m();
                    ll5 ll5VarB2 = bi1.B(b33Var6, ll5VarF);
                    ff1.l.getClass();
                    b33Var6.e0();
                    if (b33Var6.T) {
                        b33Var6.l(do3Var);
                    } else {
                        b33Var6.n0();
                    }
                    nl8.B(b33Var6, ne1Var13, el7VarA);
                    nl8.B(b33Var6, ne1Var14, sb6VarM2);
                    fo0.t(iHashCode2, b33Var6, ne1Var15, b33Var6);
                    nl8.B(b33Var6, ne1Var16, ll5VarB2);
                    b33Var6.b0(-308739300);
                    Iterator it2 = list.iterator();
                    b33 b33Var7 = b33Var6;
                    while (it2.hasNext()) {
                        final gm8 gm8Var2 = (gm8) it2.next();
                        if (1.0f <= 0.0d) {
                            eq3.a("invalid weight; must be greater than zero");
                        }
                        ll5 ll5VarH02 = rr5.h0(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 4.0f, 1);
                        ka1 ka1VarA2 = ia1.a(vsVar4, t.w0, b33Var7, 48);
                        Iterator it3 = it2;
                        int iHashCode3 = Long.hashCode(b33Var7.U);
                        sb6 sb6VarM3 = b33Var7.m();
                        ll5 ll5VarB3 = bi1.B(b33Var7, ll5VarH02);
                        ff1.l.getClass();
                        b33Var7.e0();
                        if (b33Var7.T) {
                            b33Var7.l(do3Var);
                        } else {
                            b33Var7.n0();
                        }
                        nl8.B(b33Var7, ne1Var13, ka1VarA2);
                        nl8.B(b33Var7, ne1Var14, sb6VarM3);
                        fo0.t(iHashCode3, b33Var7, ne1Var15, b33Var7);
                        nl8.B(b33Var7, ne1Var16, ll5VarB3);
                        il5 il5Var5 = il5Var4;
                        ll5 ll5VarH = bi1.h(rr5.B(l68.h(l68.f(il5Var5, 1.0f), 80.0f), hk7.b(16.0f)), -62446578215944192L, oz.z);
                        boolean zI6 = (i5 == 4 || b33Var7.i(it6Var2)) | b33Var7.i(gm8Var2);
                        Object objP7 = b33Var7.P();
                        if (zI6) {
                            zh0Var2 = zh0Var7;
                        } else {
                            zh0Var2 = zh0Var7;
                            if (objP7 != zh0Var2) {
                                z = false;
                            }
                            ll5 ll5VarZ = eh9.Z(ll5VarH, false, null, null, (f13) objP7, 15);
                            b85 b85VarC = de0.c(t.n0, z);
                            int iHashCode4 = Long.hashCode(b33Var7.U);
                            sb6 sb6VarM4 = b33Var7.m();
                            ll5 ll5VarB4 = bi1.B(b33Var7, ll5VarZ);
                            b33Var7.e0();
                            if (b33Var7.T) {
                                b33Var7.n0();
                            } else {
                                b33Var7.l(do3Var);
                            }
                            nl8.B(b33Var7, ne1Var13, b85VarC);
                            nl8.B(b33Var7, ne1Var14, sb6VarM4);
                            fo0.t(iHashCode4, b33Var7, ne1Var15, b33Var7);
                            nl8.B(b33Var7, ne1Var16, ll5VarB4);
                            lj3Var = (lj3) it6Var2.s.get(gm8Var2.a);
                            if (lj3Var != null) {
                                b33Var7.b0(-793992157);
                                i7 = 0;
                                b33Var7.q(false);
                                zh0Var3 = zh0Var2;
                                ne1Var5 = ne1Var15;
                                b33Var2 = b33Var7;
                                vsVar2 = vsVar4;
                                i8 = i16;
                                ne1Var4 = ne1Var14;
                                ne1Var6 = ne1Var16;
                            } else {
                                i7 = 0;
                                b33Var7.b0(-793992156);
                                vsVar2 = vsVar4;
                                zh0Var3 = zh0Var2;
                                i8 = i16;
                                ne1Var4 = ne1Var14;
                                ne1Var5 = ne1Var15;
                                b33 b33Var8 = b33Var7;
                                ne1Var6 = ne1Var16;
                                o32.d(lj3Var, rr5.f0(l68.c, 6.0f), null, b33Var8, 432, 248);
                                b33Var2 = b33Var8;
                                b33Var2.q(false);
                            }
                            b33Var2.q(true);
                            el7 el7VarA2 = cl7.a(rw.c, mb0Var3, b33Var2, i7);
                            int iHashCode5 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM5 = b33Var2.m();
                            ll5 ll5VarB5 = bi1.B(b33Var2, il5Var5);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.n0();
                            } else {
                                b33Var2.l(do3Var);
                            }
                            nl8.B(b33Var2, ne1Var13, el7VarA2);
                            nl8.B(b33Var2, ne1Var4, sb6VarM5);
                            fo0.t(iHashCode5, b33Var2, ne1Var5, b33Var2);
                            nl8.B(b33Var2, ne1Var6, ll5VarB5);
                            hl3 hl3Var = vp6.d;
                            String strI = un9.i(R.string.poster_edit, b33Var2);
                            ll5 ll5VarM = l68.m(il5Var5, 34.0f);
                            fk7 fk7Var2 = hk7.a;
                            ll5 ll5VarB6 = rr5.B(ll5VarM, fk7Var2);
                            Context context6 = context2;
                            int i17 = i4;
                            zI = (i5 != 4 || b33Var2.i(it6Var2)) | b33Var2.i(context6) | b33Var2.i(gm8Var2) | (i17 != 32);
                            Object objP8 = b33Var2.P();
                            if (zI) {
                                zh0Var4 = zh0Var3;
                                if (objP8 != zh0Var4) {
                                    fk7Var = fk7Var2;
                                    i4 = i17;
                                    gm8Var = gm8Var2;
                                    ne1Var7 = ne1Var6;
                                    ne1Var8 = ne1Var4;
                                    f = 34.0f;
                                    b33Var3 = b33Var2;
                                    ii6Var = objP8;
                                    zh0Var5 = zh0Var4;
                                    context3 = context6;
                                    it6Var3 = it6Var;
                                }
                                b33Var4 = b33Var3;
                                fi3.a(hl3Var, strI, rr5.f0(eh9.Z(ll5VarB6, false, null, null, (f13) ii6Var, 15), 8.0f), -26272052956626944L, b33Var4, 0, 0);
                                hl3 hl3VarF = wl1.f(null, "trash");
                                String strI2 = un9.i(R.string.poster_delete, b33Var4);
                                ll5 ll5VarB7 = rr5.B(l68.m(il5Var5, f), fk7Var);
                                zI2 = (i5 == 4 || b33Var4.i(it6Var3)) | b33Var4.i(gm8Var);
                                objP = b33Var4.P();
                                if (zI2 || objP == zh0Var5) {
                                    final byte b5 = 1;
                                    objP = new f13() { // from class: tq6
                                        @Override // defpackage.f13
                                        public final Object a() {
                                            byte b6 = b5;
                                            dj9 dj9Var = dj9.a;
                                            gm8 gm8Var3 = gm8Var;
                                            it6 it6Var5 = it6Var3;
                                            switch (b6) {
                                                case 0:
                                                    it6Var5.J(gm8Var3.a);
                                                    break;
                                                default:
                                                    String str = gm8Var3.a;
                                                    it6Var5.getClass();
                                                    rr5.Y(eh9.l0(it6Var5), null, null, new ws6(it6Var5, str, null, (byte) 1), 3);
                                                    break;
                                            }
                                            return dj9Var;
                                        }
                                    };
                                    b33Var4.k0(objP);
                                }
                                fi3.a(hl3VarF, strI2, rr5.f0(eh9.Z(ll5VarB7, false, null, null, (f13) objP, 15), 8.0f), -26272052956626944L, b33Var4, 0, 0);
                                b33Var4.q(true);
                                b33Var4.q(true);
                                it6Var2 = it6Var3;
                                context2 = context3;
                                zh0Var7 = zh0Var5;
                                ne1Var15 = ne1Var5;
                                it2 = it3;
                                ne1Var14 = ne1Var8;
                                vsVar4 = vsVar2;
                                i16 = i8;
                                ne1Var16 = ne1Var7;
                                b33Var7 = b33Var4;
                                il5Var4 = il5Var5;
                            } else {
                                zh0Var4 = zh0Var3;
                            }
                            i4 = i17;
                            it6Var3 = it6Var;
                            fk7Var = fk7Var2;
                            gm8Var = gm8Var2;
                            ne1Var7 = ne1Var6;
                            ne1Var8 = ne1Var4;
                            b33Var3 = b33Var2;
                            f = 34.0f;
                            zh0Var5 = zh0Var4;
                            context3 = context6;
                            ii6Var = new ii6((Object) it6Var3, context3, (Object) gm8Var, (Object) h13Var, (byte) 3);
                            b33Var3.k0(ii6Var);
                            b33Var4 = b33Var3;
                            fi3.a(hl3Var, strI, rr5.f0(eh9.Z(ll5VarB6, false, null, null, (f13) ii6Var, 15), 8.0f), -26272052956626944L, b33Var4, 0, 0);
                            hl3 hl3VarF2 = wl1.f(null, "trash");
                            String strI22 = un9.i(R.string.poster_delete, b33Var4);
                            ll5 ll5VarB72 = rr5.B(l68.m(il5Var5, f), fk7Var);
                            zI2 = (i5 == 4 || b33Var4.i(it6Var3)) | b33Var4.i(gm8Var);
                            objP = b33Var4.P();
                            if (zI2) {
                                final byte b52 = 1;
                                objP = new f13() { // from class: tq6
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b6 = b52;
                                        dj9 dj9Var = dj9.a;
                                        gm8 gm8Var3 = gm8Var;
                                        it6 it6Var5 = it6Var3;
                                        switch (b6) {
                                            case 0:
                                                it6Var5.J(gm8Var3.a);
                                                break;
                                            default:
                                                String str = gm8Var3.a;
                                                it6Var5.getClass();
                                                rr5.Y(eh9.l0(it6Var5), null, null, new ws6(it6Var5, str, null, (byte) 1), 3);
                                                break;
                                        }
                                        return dj9Var;
                                    }
                                };
                                b33Var4.k0(objP);
                            }
                            fi3.a(hl3VarF2, strI22, rr5.f0(eh9.Z(ll5VarB72, false, null, null, (f13) objP, 15), 8.0f), -26272052956626944L, b33Var4, 0, 0);
                            b33Var4.q(true);
                            b33Var4.q(true);
                            it6Var2 = it6Var3;
                            context2 = context3;
                            zh0Var7 = zh0Var5;
                            ne1Var15 = ne1Var5;
                            it2 = it3;
                            ne1Var14 = ne1Var8;
                            vsVar4 = vsVar2;
                            i16 = i8;
                            ne1Var16 = ne1Var7;
                            b33Var7 = b33Var4;
                            il5Var4 = il5Var5;
                        }
                        z = false;
                        final boolean z3 = false ? 1 : 0;
                        objP7 = new f13() { // from class: tq6
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b6 = z3;
                                dj9 dj9Var = dj9.a;
                                gm8 gm8Var3 = gm8Var2;
                                it6 it6Var5 = it6Var2;
                                switch (b6) {
                                    case 0:
                                        it6Var5.J(gm8Var3.a);
                                        break;
                                    default:
                                        String str = gm8Var3.a;
                                        it6Var5.getClass();
                                        rr5.Y(eh9.l0(it6Var5), null, null, new ws6(it6Var5, str, null, (byte) 1), 3);
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        b33Var7.k0(objP7);
                        ll5 ll5VarZ2 = eh9.Z(ll5VarH, false, null, null, (f13) objP7, 15);
                        b85 b85VarC2 = de0.c(t.n0, z);
                        int iHashCode42 = Long.hashCode(b33Var7.U);
                        sb6 sb6VarM42 = b33Var7.m();
                        ll5 ll5VarB42 = bi1.B(b33Var7, ll5VarZ2);
                        b33Var7.e0();
                        if (b33Var7.T) {
                        }
                        nl8.B(b33Var7, ne1Var13, b85VarC2);
                        nl8.B(b33Var7, ne1Var14, sb6VarM42);
                        fo0.t(iHashCode42, b33Var7, ne1Var15, b33Var7);
                        nl8.B(b33Var7, ne1Var16, ll5VarB42);
                        lj3Var = (lj3) it6Var2.s.get(gm8Var2.a);
                        if (lj3Var != null) {
                        }
                        b33Var2.q(true);
                        el7 el7VarA22 = cl7.a(rw.c, mb0Var3, b33Var2, i7);
                        int iHashCode52 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM52 = b33Var2.m();
                        ll5 ll5VarB52 = bi1.B(b33Var2, il5Var5);
                        b33Var2.e0();
                        if (b33Var2.T) {
                        }
                        nl8.B(b33Var2, ne1Var13, el7VarA22);
                        nl8.B(b33Var2, ne1Var4, sb6VarM52);
                        fo0.t(iHashCode52, b33Var2, ne1Var5, b33Var2);
                        nl8.B(b33Var2, ne1Var6, ll5VarB52);
                        hl3 hl3Var2 = vp6.d;
                        String strI3 = un9.i(R.string.poster_edit, b33Var2);
                        ll5 ll5VarM2 = l68.m(il5Var5, 34.0f);
                        fk7 fk7Var22 = hk7.a;
                        ll5 ll5VarB62 = rr5.B(ll5VarM2, fk7Var22);
                        Context context62 = context2;
                        int i172 = i4;
                        zI = (i5 != 4 || b33Var2.i(it6Var2)) | b33Var2.i(context62) | b33Var2.i(gm8Var2) | (i172 != 32);
                        Object objP82 = b33Var2.P();
                        if (zI) {
                        }
                        i4 = i172;
                        it6Var3 = it6Var;
                        fk7Var = fk7Var22;
                        gm8Var = gm8Var2;
                        ne1Var7 = ne1Var6;
                        ne1Var8 = ne1Var4;
                        b33Var3 = b33Var2;
                        f = 34.0f;
                        zh0Var5 = zh0Var4;
                        context3 = context62;
                        ii6Var = new ii6((Object) it6Var3, context3, (Object) gm8Var, (Object) h13Var, (byte) 3);
                        b33Var3.k0(ii6Var);
                        b33Var4 = b33Var3;
                        fi3.a(hl3Var2, strI3, rr5.f0(eh9.Z(ll5VarB62, false, null, null, (f13) ii6Var, 15), 8.0f), -26272052956626944L, b33Var4, 0, 0);
                        hl3 hl3VarF22 = wl1.f(null, "trash");
                        String strI222 = un9.i(R.string.poster_delete, b33Var4);
                        ll5 ll5VarB722 = rr5.B(l68.m(il5Var5, f), fk7Var);
                        zI2 = (i5 == 4 || b33Var4.i(it6Var3)) | b33Var4.i(gm8Var);
                        objP = b33Var4.P();
                        if (zI2) {
                        }
                        fi3.a(hl3VarF22, strI222, rr5.f0(eh9.Z(ll5VarB722, false, null, null, (f13) objP, 15), 8.0f), -26272052956626944L, b33Var4, 0, 0);
                        b33Var4.q(true);
                        b33Var4.q(true);
                        it6Var2 = it6Var3;
                        context2 = context3;
                        zh0Var7 = zh0Var5;
                        ne1Var15 = ne1Var5;
                        it2 = it3;
                        ne1Var14 = ne1Var8;
                        vsVar4 = vsVar2;
                        i16 = i8;
                        ne1Var16 = ne1Var7;
                        b33Var7 = b33Var4;
                        il5Var4 = il5Var5;
                    }
                    ne1 ne1Var17 = ne1Var16;
                    ne1 ne1Var18 = ne1Var15;
                    b33 b33Var9 = b33Var7;
                    vs vsVar5 = vsVar4;
                    int i18 = i16;
                    zh0 zh0Var8 = zh0Var7;
                    il5Var3 = il5Var4;
                    Context context7 = context2;
                    ne1 ne1Var19 = ne1Var14;
                    it6 it6Var5 = it6Var2;
                    b33Var9.q(false);
                    b33Var9.b0(-308703391);
                    int size2 = 4 - list.size();
                    int i19 = 0;
                    while (i19 < size2) {
                        int i20 = i19;
                        if (1.0f <= 0.0d) {
                            eq3.a("invalid weight; must be greater than zero");
                        }
                        d6.j(b33Var9, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                        i19 = i20 + 1;
                    }
                    b33Var9.q(false);
                    b33Var9.q(true);
                    it6Var2 = it6Var5;
                    context2 = context7;
                    mb0Var = mb0Var3;
                    ne1Var15 = ne1Var18;
                    i14 = i15;
                    arrayListC0 = arrayList;
                    ne1Var14 = ne1Var19;
                    vsVar4 = vsVar5;
                    ne1Var16 = ne1Var17;
                    zh0Var = zh0Var8;
                    b33Var6 = b33Var9;
                    size = i18;
                }
                h13Var2 = h13Var;
                it6Var4 = it6Var2;
                b33Var = b33Var6;
                b = 1;
                u06.w(b33Var, false, true, false);
            }
        } else {
            b33Var = b33Var5;
            b = 1;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new eq6(it6Var4, h13Var2, i, b);
        }
    }

    public static final void p(it6 it6Var, lf1 lf1Var, int i) {
        Object next;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2065415108);
        int i2 = i | (b33Var.i(it6Var) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            c53 c53Var = it6Var.s().e;
            dg2 dg2Var = y43.m0;
            dg2Var.getClass();
            u1 u1Var = new u1(dg2Var, (byte) 0);
            while (true) {
                if (!u1Var.hasNext()) {
                    next = null;
                    break;
                }
                next = u1Var.next();
                y43 y43Var = (y43) next;
                if (y43Var.X == c53Var.c && y43Var.Y == c53Var.d && y43Var.Z == c53Var.f) {
                    break;
                }
            }
            y43 y43Var2 = (y43) next;
            j(R.string.poster_glass, 0, b33Var);
            List listZ = r55.Z(new g76(y43.h0, Integer.valueOf(R.string.poster_glass_smoked)), new g76(y43.i0, Integer.valueOf(R.string.poster_glass_clear)), new g76(y43.j0, Integer.valueOf(R.string.poster_glass_milk)), new g76(y43.k0, Integer.valueOf(R.string.poster_glass_dark)));
            int i3 = i2 & 14;
            boolean z = i3 == 4 || b33Var.i(it6Var);
            Object objP = b33Var.P();
            byte b = 22;
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = new if2(it6Var, b);
                b33Var.k0(objP);
            }
            d(listZ, y43Var2, (h13) objP, b33Var, 0);
            float f = c53Var.a;
            x31 x31Var = new x31(0.0f, 1.0f);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new up6((byte) 26);
                b33Var.k0(objP2);
            }
            h13 h13Var = (h13) objP2;
            boolean z2 = i3 == 4 || b33Var.i(it6Var);
            Object objP3 = b33Var.P();
            if (z2 || objP3 == zh0Var) {
                objP3 = new uq6(it6Var, (byte) 2);
                b33Var.k0(objP3);
            }
            int i4 = 35840 | ((i2 << 12) & 57344);
            m(R.string.poster_style_perspective, f, x31Var, h13Var, it6Var, false, null, null, (h13) objP3, b33Var, i4, 224);
            float f2 = c53Var.b;
            x31 x31Var2 = new x31(0.0f, 1.0f);
            Object objP4 = b33Var.P();
            if (objP4 == zh0Var) {
                objP4 = new up6((byte) 28);
                b33Var.k0(objP4);
            }
            h13 h13Var2 = (h13) objP4;
            boolean z3 = i3 == 4 || b33Var.i(it6Var);
            Object objP5 = b33Var.P();
            if (z3 || objP5 == zh0Var) {
                objP5 = new uq6(it6Var, (byte) 3);
                b33Var.k0(objP5);
            }
            m(R.string.poster_style_thickness, f2, x31Var2, h13Var2, it6Var, false, null, null, (h13) objP5, b33Var, i4, 224);
            float f3 = c53Var.c;
            x31 x31Var3 = new x31(0.0f, 1.0f);
            Object objP6 = b33Var.P();
            if (objP6 == zh0Var) {
                objP6 = new up6((byte) 29);
                b33Var.k0(objP6);
            }
            h13 h13Var3 = (h13) objP6;
            boolean z4 = i3 == 4 || b33Var.i(it6Var);
            Object objP7 = b33Var.P();
            if (z4 || objP7 == zh0Var) {
                objP7 = new uq6(it6Var, (byte) 4);
                b33Var.k0(objP7);
            }
            m(R.string.poster_style_frost, f3, x31Var3, h13Var3, it6Var, false, null, null, (h13) objP7, b33Var, i4, 224);
            float f4 = c53Var.d;
            x31 x31Var4 = new x31(0.0f, 1.0f);
            Object objP8 = b33Var.P();
            if (objP8 == zh0Var) {
                objP8 = new vq6((byte) 0);
                b33Var.k0(objP8);
            }
            h13 h13Var4 = (h13) objP8;
            boolean z5 = i3 == 4 || b33Var.i(it6Var);
            Object objP9 = b33Var.P();
            if (z5 || objP9 == zh0Var) {
                objP9 = new uq6(it6Var, (byte) 5);
                b33Var.k0(objP9);
            }
            m(R.string.poster_style_opacity, f4, x31Var4, h13Var4, it6Var, false, null, null, (h13) objP9, b33Var, i4, 224);
            float f5 = c53Var.e;
            x31 x31Var5 = new x31(0.0f, 1.0f);
            Object objP10 = b33Var.P();
            if (objP10 == zh0Var) {
                objP10 = new vq6((byte) 2);
                b33Var.k0(objP10);
            }
            h13 h13Var5 = (h13) objP10;
            boolean z6 = i3 == 4 || b33Var.i(it6Var);
            Object objP11 = b33Var.P();
            byte b2 = 23;
            if (z6 || objP11 == zh0Var) {
                objP11 = new if2(it6Var, b2);
                b33Var.k0(objP11);
            }
            m(R.string.poster_style_corners, f5, x31Var5, h13Var5, it6Var, false, null, null, (h13) objP11, b33Var, i4, 224);
            float f6 = c53Var.f;
            x31 x31Var6 = new x31(0.0f, 1.0f);
            Object objP12 = b33Var.P();
            if (objP12 == zh0Var) {
                objP12 = new up6((byte) 20);
                b33Var.k0(objP12);
            }
            h13 h13Var6 = (h13) objP12;
            boolean z7 = i3 == 4 || b33Var.i(it6Var);
            Object objP13 = b33Var.P();
            byte b3 = 24;
            if (z7 || objP13 == zh0Var) {
                objP13 = new if2(it6Var, b3);
                b33Var.k0(objP13);
            }
            m(R.string.poster_style_reflection, f6, x31Var6, h13Var6, it6Var, false, null, null, (h13) objP13, b33Var, i4, 224);
            float f7 = c53Var.g;
            x31 x31Var7 = new x31(0.0f, 1.0f);
            Object objP14 = b33Var.P();
            if (objP14 == zh0Var) {
                objP14 = new up6((byte) 22);
                b33Var.k0(objP14);
            }
            h13 h13Var7 = (h13) objP14;
            boolean z8 = i3 == 4 || b33Var.i(it6Var);
            Object objP15 = b33Var.P();
            byte b4 = 25;
            if (z8 || objP15 == zh0Var) {
                objP15 = new if2(it6Var, b4);
                b33Var.k0(objP15);
            }
            m(R.string.poster_style_dof, f7, x31Var7, h13Var7, it6Var, false, null, null, (h13) objP15, b33Var, i4, 224);
            j(R.string.poster_shadow, 0, b33Var);
            float f8 = c53Var.h;
            x31 x31Var8 = new x31(0.0f, 1.0f);
            Object objP16 = b33Var.P();
            if (objP16 == zh0Var) {
                objP16 = new up6((byte) 23);
                b33Var.k0(objP16);
            }
            h13 h13Var8 = (h13) objP16;
            boolean z9 = i3 == 4 || b33Var.i(it6Var);
            Object objP17 = b33Var.P();
            if (z9 || objP17 == zh0Var) {
                objP17 = new if2(it6Var, (byte) 26);
                b33Var.k0(objP17);
            }
            m(R.string.poster_shadow_strength, f8, x31Var8, h13Var8, it6Var, false, null, null, (h13) objP17, b33Var, i4, 224);
            float f9 = c53Var.i;
            x31 x31Var9 = new x31(0.0f, 1.0f);
            Object objP18 = b33Var.P();
            if (objP18 == zh0Var) {
                objP18 = new up6((byte) 24);
                b33Var.k0(objP18);
            }
            h13 h13Var9 = (h13) objP18;
            boolean z10 = i3 == 4 || b33Var.i(it6Var);
            Object objP19 = b33Var.P();
            byte b5 = 27;
            if (z10 || objP19 == zh0Var) {
                objP19 = new if2(it6Var, b5);
                b33Var.k0(objP19);
            }
            m(R.string.poster_shadow_blur, f9, x31Var9, h13Var9, it6Var, false, null, null, (h13) objP19, b33Var, i4, 224);
            float f10 = c53Var.j;
            x31 x31Var10 = new x31(0.0f, 1.0f);
            Object objP20 = b33Var.P();
            if (objP20 == zh0Var) {
                objP20 = new up6((byte) 25);
                b33Var.k0(objP20);
            }
            h13 h13Var10 = (h13) objP20;
            boolean z11 = i3 == 4 || b33Var.i(it6Var);
            Object objP21 = b33Var.P();
            if (z11 || objP21 == zh0Var) {
                objP21 = new if2(it6Var, (byte) 28);
                b33Var.k0(objP21);
            }
            m(R.string.poster_shadow_distance, f10, x31Var10, h13Var10, it6Var, false, null, null, (h13) objP21, b33Var, i4, 224);
            float f11 = c53Var.k;
            x31 x31Var11 = new x31(0.0f, 360.0f);
            Object objP22 = b33Var.P();
            if (objP22 == zh0Var) {
                objP22 = new up6((byte) 27);
                b33Var.k0(objP22);
            }
            h13 h13Var11 = (h13) objP22;
            boolean z12 = i3 == 4 || b33Var.i(it6Var);
            Object objP23 = b33Var.P();
            if (z12 || objP23 == zh0Var) {
                objP23 = new uq6(it6Var, (byte) 0);
                b33Var.k0(objP23);
            }
            m(R.string.poster_shadow_direction, f11, x31Var11, h13Var11, it6Var, false, null, null, (h13) objP23, b33Var, i4, 224);
            List listZ2 = r55.Z(new g76(o08.Y, Integer.valueOf(R.string.poster_tone_neutral)), new g76(o08.Z, Integer.valueOf(R.string.poster_tone_warm)), new g76(o08.h0, Integer.valueOf(R.string.poster_tone_cover)));
            o08 o08Var = c53Var.l;
            boolean z13 = i3 == 4 || b33Var.i(it6Var);
            Object objP24 = b33Var.P();
            if (z13 || objP24 == zh0Var) {
                objP24 = new uq6(it6Var, (byte) 1);
                b33Var.k0(objP24);
            }
            d(listZ2, o08Var, (h13) objP24, b33Var, 0);
            f72.k(rw.Y(2015552535, new jf2(it6Var, (byte) 7), b33Var), b33Var, 6);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jf2(it6Var, i, (byte) 8);
        }
    }

    public static final void q(it6 it6Var, h13 h13Var) {
        fp6 fp6VarS = it6Var.s();
        fp6VarS.getClass();
        fp6 fp6VarA = fp6.a(fp6VarS, null, null, null, null, (c53) h13Var.b(fp6VarS.e), null, 0.0f, null, null, null, null, null, 0, null, null, 32751);
        if (tt3.o0(fp6VarA, fp6VarS)) {
            return;
        }
        if (it6Var.I == null) {
            it6Var.I = fp6VarS;
        }
        it6Var.c0(fp6VarA);
        it6Var.b0(true);
        it6Var.R();
    }

    public static final void r(String str, h13 h13Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-153442171);
        byte b = 4;
        int i2 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.i(h13Var) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(str);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            String strI = un9.i(str.length() == 0 ? R.string.poster_text_add : R.string.poster_text_edit, b33Var);
            String strI2 = un9.i(R.string.poster_done, b33Var);
            String strI3 = un9.i(R.string.poster_cancel, b33Var);
            boolean z = (i2 & 112) == 32;
            Object objP2 = b33Var.P();
            if (z || objP2 == zh0Var) {
                objP2 = new ub(h13Var, zq5Var, (byte) 4);
                b33Var.k0(objP2);
            }
            f72.s(strI, null, strI2, strI3, (f13) objP2, f13Var, !rp8.e0((String) zq5Var.getValue()), rw.Y(-2045053988, new oh(zq5Var, b), b33Var), b33Var, 12779568, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((Object) str, (Object) h13Var, f13Var, i, (byte) 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [int] */
    /* JADX WARN: Type inference failed for: r9v1, types: [b33, lf1] */
    public static final void s(it6 it6Var, lf1 lf1Var, int i) {
        Throwable th;
        w69 w69Var;
        final byte b;
        Object obj;
        int i2;
        final byte b2;
        Object obj2;
        zq5 zq5Var;
        zh0 zh0Var;
        byte b3;
        zq5 zq5Var2;
        ?? r14;
        int i3;
        Object obj3;
        zq5 zq5Var3;
        Object obj4;
        Object next;
        final it6 it6Var2 = it6Var;
        ?? r9 = (b33) lf1Var;
        r9.c0(708178140);
        int i4 = i | (r9.i(it6Var2) ? 4 : 2);
        if (r9.S(i4 & 1, (i4 & 3) != 2)) {
            Object objP = r9.P();
            zh0 zh0Var2 = kf1.a;
            Throwable th2 = null;
            Object obj5 = objP;
            if (objP == zh0Var2) {
                e86 e86VarN = n62.N(null);
                r9.k0(e86VarN);
                obj5 = e86VarN;
            }
            zq5 zq5Var4 = (zq5) obj5;
            Object objP2 = r9.P();
            Object obj6 = objP2;
            if (objP2 == zh0Var2) {
                e86 e86VarN2 = n62.N(null);
                r9.k0(e86VarN2);
                obj6 = e86VarN2;
            }
            zq5 zq5Var5 = (zq5) obj6;
            lu7 lu7VarA = it6Var2.A();
            ju7 ju7Var = lu7VarA instanceof ju7 ? (ju7) lu7VarA : null;
            if (ju7Var != null) {
                Iterator it = it6Var2.s().k.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        th = th2;
                        next = th;
                        break;
                    } else {
                        next = it.next();
                        th = th2;
                        if (tt3.o0(((w69) next).a, ju7Var.a)) {
                            break;
                        } else {
                            th2 = th;
                        }
                    }
                }
                w69Var = (w69) next;
            } else {
                th = null;
                w69Var = null;
            }
            kq6 kq6Var = new kq6(it6Var, (Object) w69Var, (Object) zq5Var5, (Object) zq5Var4, (byte) 2);
            it6Var2 = it6Var;
            final w69 w69Var2 = w69Var;
            f72.k(rw.Y(-263261655, kq6Var, r9), r9, 6);
            if (w69Var2 == null) {
                r9.b0(456507992);
                if (it6Var2.s().k.isEmpty()) {
                    r9.b0(456576998);
                } else {
                    r9.b0(1954389979);
                    i(R.string.poster_text_hint, 0, r9);
                }
                r9.q(false);
                r9.q(false);
                zq5Var2 = zq5Var5;
                r14 = 0;
                zq5Var = zq5Var4;
                i2 = i4;
                b3 = 1;
                zh0Var = zh0Var2;
            } else {
                r9.b0(456622568);
                List listZ = r55.Z(new g76(a89.Y, Integer.valueOf(R.string.poster_text_style_clean)), new g76(a89.Z, Integer.valueOf(R.string.poster_text_style_bold)), new g76(a89.h0, Integer.valueOf(R.string.poster_text_style_serif)), new g76(a89.i0, Integer.valueOf(R.string.poster_text_style_highlight)), new g76(a89.j0, Integer.valueOf(R.string.poster_text_style_outline)));
                a89 a89Var = w69Var2.c;
                int i5 = i4 & 14;
                boolean zI = (i5 == 4 || r9.i(it6Var2)) | r9.i(w69Var2);
                Object objP3 = r9.P();
                if (zI || objP3 == zh0Var2) {
                    b = 0;
                    h13 h13Var = new h13() { // from class: wq6
                        @Override // defpackage.h13
                        public final Object b(Object obj7) {
                            byte b4 = b;
                            dj9 dj9Var = dj9.a;
                            w69 w69Var3 = w69Var2;
                            it6 it6Var3 = it6Var2;
                            switch (b4) {
                                case 0:
                                    a89 a89Var2 = (a89) obj7;
                                    a89Var2.getClass();
                                    it6Var3.p0(w69Var3.a, false, new xn6(a89Var2, (byte) 4));
                                    break;
                                case 1:
                                    it6Var3.p0(w69Var3.a, true, new gq6(((Float) obj7).floatValue(), (byte) 23));
                                    break;
                                default:
                                    it6Var3.p0(w69Var3.a, true, new gq6(((Float) obj7).floatValue(), (byte) 27));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    r9.k0(h13Var);
                    obj = h13Var;
                } else {
                    b = 0;
                    obj = objP3;
                }
                d(listZ, a89Var, (h13) obj, r9, b);
                j(R.string.poster_text_color, b, r9);
                i2 = i4;
                List listZ2 = r55.Z(new g76(-1, new p81(-4294967296L)), new g76(-2, new p81(-67534108711976960L)));
                List list = it6Var2.K.a;
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                byte b4 = b;
                for (Object obj7 : list) {
                    ?? r142 = b4 + 1;
                    if (b4 < 0) {
                        r55.l0();
                        throw th;
                    }
                    arrayList = arrayList;
                    arrayList.add(new g76(Integer.valueOf(b4), new p81(((Number) obj7).intValue() << 32)));
                    b4 = r142;
                }
                f72.k(rw.Y(1704988677, new hx4((Object) i81.b1(i81.b1(listZ2, arrayList), r55.Y(new g76(-3, new p81(-61198989000704L)))), (Object) w69Var2, (Object) it6Var2, (byte) 9), r9), r9, 6);
                float f = w69Var2.g;
                x31 x31Var = new x31(0.0f, 1.0f);
                Object objP4 = r9.P();
                Object obj8 = objP4;
                if (objP4 == zh0Var2) {
                    vq6 vq6Var = new vq6((byte) 3);
                    r9.k0(vq6Var);
                    obj8 = vq6Var;
                }
                h13 h13Var2 = (h13) obj8;
                gq6 gq6Var = new gq6(0.3f, (byte) 16);
                gq6 gq6Var2 = new gq6(0.3f, (byte) 5);
                boolean zI2 = (i5 == 4 || r9.i(it6Var2)) | r9.i(w69Var2);
                Object objP5 = r9.P();
                if (zI2 || objP5 == zh0Var2) {
                    b2 = 1;
                    h13 h13Var3 = new h13() { // from class: wq6
                        @Override // defpackage.h13
                        public final Object b(Object obj72) {
                            byte b42 = b2;
                            dj9 dj9Var = dj9.a;
                            w69 w69Var3 = w69Var2;
                            it6 it6Var3 = it6Var2;
                            switch (b42) {
                                case 0:
                                    a89 a89Var2 = (a89) obj72;
                                    a89Var2.getClass();
                                    it6Var3.p0(w69Var3.a, false, new xn6(a89Var2, (byte) 4));
                                    break;
                                case 1:
                                    it6Var3.p0(w69Var3.a, true, new gq6(((Float) obj72).floatValue(), (byte) 23));
                                    break;
                                default:
                                    it6Var3.p0(w69Var3.a, true, new gq6(((Float) obj72).floatValue(), (byte) 27));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    r9.k0(h13Var3);
                    obj2 = h13Var3;
                } else {
                    b2 = 1;
                    obj2 = objP5;
                }
                h13 h13Var4 = (h13) obj2;
                int i6 = 35840 | ((i2 << 12) & 57344);
                zq5Var = zq5Var4;
                zh0Var = zh0Var2;
                b3 = b2;
                zq5Var2 = zq5Var5;
                r14 = 0;
                m(R.string.poster_size, f, x31Var, h13Var2, it6Var2, false, gq6Var, gq6Var2, h13Var4, r9, i6, 32);
                float f2 = w69Var2.h;
                x31 x31Var2 = new x31(-180.0f, 180.0f);
                Object objP6 = r9.P();
                if (objP6 == zh0Var) {
                    i3 = 4;
                    vq6 vq6Var2 = new vq6((byte) 4);
                    r9.k0(vq6Var2);
                    obj3 = vq6Var2;
                } else {
                    i3 = 4;
                    obj3 = objP6;
                }
                h13 h13Var5 = (h13) obj3;
                int i7 = (r9.i(w69Var2) ? 1 : 0) | ((i5 == i3 || r9.i(it6Var2)) ? b3 : (byte) 0);
                Object objP7 = r9.P();
                Object obj9 = objP7;
                if (i7 != 0 || objP7 == zh0Var) {
                    final byte b5 = 2;
                    h13 h13Var6 = new h13() { // from class: wq6
                        @Override // defpackage.h13
                        public final Object b(Object obj72) {
                            byte b42 = b5;
                            dj9 dj9Var = dj9.a;
                            w69 w69Var3 = w69Var2;
                            it6 it6Var3 = it6Var2;
                            switch (b42) {
                                case 0:
                                    a89 a89Var2 = (a89) obj72;
                                    a89Var2.getClass();
                                    it6Var3.p0(w69Var3.a, false, new xn6(a89Var2, (byte) 4));
                                    break;
                                case 1:
                                    it6Var3.p0(w69Var3.a, true, new gq6(((Float) obj72).floatValue(), (byte) 23));
                                    break;
                                default:
                                    it6Var3.p0(w69Var3.a, true, new gq6(((Float) obj72).floatValue(), (byte) 27));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    r9.k0(h13Var6);
                    obj9 = h13Var6;
                }
                m(R.string.poster_turn, f2, x31Var2, h13Var5, it6Var2, false, null, null, (h13) obj9, r9, i6, 224);
                r9.q(false);
            }
            String str = (String) zq5Var.getValue();
            if (str == null) {
                r9.b0(457686177);
                r9.q(r14);
            } else {
                r9.b0(457686178);
                byte b6 = ((i2 & 14) == 4 || r9.i(it6Var2)) ? b3 : r14;
                Object objP8 = r9.P();
                if (b6 != 0 || objP8 == zh0Var) {
                    zq5Var3 = zq5Var;
                    ox3 ox3Var = new ox3((Object) it6Var2, (Object) zq5Var2, (Object) zq5Var3, (byte) 18);
                    r9.k0(ox3Var);
                    obj4 = ox3Var;
                } else {
                    zq5Var3 = zq5Var;
                    obj4 = objP8;
                }
                h13 h13Var7 = (h13) obj4;
                Object objP9 = r9.P();
                Object obj10 = objP9;
                if (objP9 == zh0Var) {
                    o56 o56Var = new o56(zq5Var3, (byte) 17);
                    r9.k0(o56Var);
                    obj10 = o56Var;
                }
                r(str, h13Var7, (f13) obj10, r9, 384);
                r9.q(r14);
            }
        } else {
            r9.V();
        }
        zb7 zb7VarU = r9.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jf2(it6Var2, i, (byte) 9);
        }
    }

    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r0v35 */
    public static final void t(it6 it6Var, cs6 cs6Var, lf1 lf1Var, int i) {
        byte b;
        boolean z;
        zh0 zh0Var;
        ?? r0;
        boolean z2;
        il5 il5Var;
        zq5 zq5Var;
        boolean z3;
        Object obj;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1547923857);
        int i2 = (b33Var.i(it6Var) ? 4 : 2) | i | (b33Var.g(cs6Var) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            j(R.string.poster_video_group, 0, b33Var);
            long j = cs6Var.b;
            boolean z4 = cs6Var.e;
            long j2 = cs6Var.f;
            long jW = j - (it6Var.w() * 1000);
            if (jW < 0) {
                jW = 0;
            }
            boolean zG = b33Var.g(cs6Var.a);
            Object objP = b33Var.P();
            zh0 zh0Var2 = kf1.a;
            Object obj2 = objP;
            if (zG || objP == zh0Var2) {
                e86 e86VarN = n62.N(Long.valueOf(j2));
                b33Var.k0(e86VarN);
                obj2 = e86VarN;
            }
            zq5 zq5Var2 = (zq5) obj2;
            if (jW > 0) {
                b33Var.b0(-863935880);
                String strI = un9.i(R.string.poster_video_start, b33Var);
                long j3 = j2 / 1000;
                long j4 = j3 >= 0 ? j3 : 0L;
                String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4 / 60), Long.valueOf(j4 % 60)}, 2));
                float f = j2 / jW;
                int i3 = i2 & 14;
                boolean zG2 = b33Var.g(zq5Var2) | b33Var.f(jW) | (i3 == 4 || b33Var.i(it6Var));
                Object objP2 = b33Var.P();
                if (zG2 || objP2 == zh0Var2) {
                    zq5Var = zq5Var2;
                    j60 j60Var = new j60(jW, it6Var, zq5Var, (byte) 6);
                    b33Var.k0(j60Var);
                    objP2 = j60Var;
                } else {
                    zq5Var = zq5Var2;
                }
                h13 h13Var = (h13) objP2;
                boolean zG3 = (i3 == 4 || b33Var.i(it6Var)) | b33Var.g(zq5Var);
                Object objP3 = b33Var.P();
                if (zG3 || objP3 == zh0Var2) {
                    z3 = false;
                    nq6 nq6Var = new nq6(it6Var, zq5Var, (byte) 0);
                    b33Var.k0(nq6Var);
                    obj = nq6Var;
                } else {
                    z3 = false;
                    obj = objP3;
                }
                f13 f13Var = (f13) obj;
                zh0Var = zh0Var2;
                b = 4;
                z = z4;
                z2 = z3;
                r0 = 1;
                f72.p(strI, str, f, false, h13Var, f13Var, b33Var, 0, 8);
                b33Var.q(z2);
            } else {
                b = 4;
                z = z4;
                zh0Var = zh0Var2;
                r0 = 1;
                z2 = false;
                b33Var.b0(-863542831);
                b33Var.q(false);
            }
            List list = cp6.a;
            List listB = cp6.b(Long.valueOf(cs6Var.b));
            int size = listB.size();
            il5 il5Var2 = il5.b;
            if (size > r0) {
                b33Var.b0(-863414925);
                Integer numValueOf = Integer.valueOf(it6Var.w());
                boolean z5 = ((i2 & 14) == b || b33Var.i(it6Var)) ? r0 : z2 ? 1 : 0;
                Object objP4 = b33Var.P();
                Object obj3 = objP4;
                if (z5 || objP4 == zh0Var) {
                    if2 if2Var = new if2(it6Var, (byte) 9);
                    b33Var.k0(if2Var);
                    obj3 = if2Var;
                }
                il5Var = il5Var2;
                cv3.b(listB, numValueOf, (h13) obj3, rr5.g0(il5Var2, 16.0f, 6.0f), true, new oq6(z2 ? (byte) 1 : (byte) 0), b33Var, 27648, 0);
                b33Var.q(z2);
            } else {
                il5Var = il5Var2;
                b33Var.b0(-863201583);
                b33Var.q(z2);
            }
            List listF = cp6.f(r0, z);
            vr6 vr6VarE = cp6.e(it6Var.s().o.c, r0, z);
            if ((i2 & 14) == b || b33Var.i(it6Var)) {
                z2 = r0;
            }
            Object objP5 = b33Var.P();
            Object obj4 = objP5;
            if (z2 || objP5 == zh0Var) {
                if2 if2Var2 = new if2(it6Var, (byte) 10);
                b33Var.k0(if2Var2);
                obj4 = if2Var2;
            }
            cv3.b(listF, vr6VarE, (h13) obj4, rr5.g0(il5Var, 16.0f, 6.0f), true, new oq6(r0), b33Var, 27648, 0);
        } else {
            b = 4;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kl6(it6Var, cs6Var, i, b);
        }
    }

    public static final String u(float f) {
        return fo0.o(k75.m0(f), "°");
    }

    public static final String v(float f) {
        return fo0.o(k75.m0(f * 100.0f), "%");
    }
}
