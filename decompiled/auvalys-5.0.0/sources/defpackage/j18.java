package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class j18 {
    public static final List a = r55.Z(new g76(Integer.valueOf(R.string.lyrics_font_ios), "inter"), new g76(Integer.valueOf(R.string.lyrics_font_rounded), "nunito"), new g76(Integer.valueOf(R.string.lyrics_font_system), null), new g76(Integer.valueOf(R.string.lyrics_font_playfair), "playfair_display"), new g76(Integer.valueOf(R.string.lyrics_font_editorial), "newsreader"), new g76(Integer.valueOf(R.string.lyrics_font_grotesk), "space_grotesk"), new g76(Integer.valueOf(R.string.lyrics_font_rubik), "rubik"), new g76(Integer.valueOf(R.string.lyrics_font_dmsans), "dm_sans"), new g76(Integer.valueOf(R.string.lyrics_font_hand), "caveat"));

    public static final void a(String str, boolean z, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        rb2 rb2Var;
        long j;
        long j2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1594013133);
        int i2 = i | (b33Var2.g(str) ? 4 : 2) | (b33Var2.h(z) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128);
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            b89 b89VarA = b89.a(((dh9) b33Var2.k(i89.b)).c, 0L, hk8.h(14), null, null, null, null, 0L, null, 0, hk8.h(18), null, 0, 16646141);
            if (z) {
                b33Var2.b0(1456710523);
                rb2Var = i89.a;
                j = ((k76) b33Var2.k(rb2Var)).j;
            } else {
                b33Var2.b0(1456711287);
                rb2Var = i89.a;
                j = ((k76) b33Var2.k(rb2Var)).e;
            }
            b33Var2.q(false);
            long j3 = j;
            ll5 ll5VarB = rr5.B(il5.b, hk7.a(50));
            if (z) {
                b33Var2.b0(1456714425);
                j2 = ((k76) b33Var2.k(rb2Var)).h;
            } else {
                b33Var2.b0(1456715054);
                j2 = ((k76) b33Var2.k(rb2Var)).n ? 6663208139845795840L : 2988270843911471104L;
            }
            b33Var2.q(false);
            b33Var = b33Var2;
            z69.b(str, rr5.g0(eh9.Z(bi1.h(ll5VarB, j2, oz.z), false, null, new zi7(3), f13Var, 11), 12.0f, 6.0f), j3, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var, i2 & 14, 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y10(str, z, f13Var, i, (byte) 8);
        }
    }

    public static final void b(String str, ArrayList arrayList, int i, String str2, h13 h13Var, lf1 lf1Var, int i2, int i3) {
        int i4;
        str.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1690979449);
        int i5 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.g(arrayList) ? 32 : 16) | (b33Var.e(i) ? 256 : 128);
        int i6 = i3 & 8;
        if (i6 != 0) {
            i4 = i5 | 3072;
        } else {
            i4 = i5 | (b33Var.g(str2) ? 2048 : 1024);
        }
        int i7 = i4 | (b33Var.i(h13Var) ? 16384 : 8192);
        if (b33Var.S(i7 & 1, (i7 & 9363) != 9362)) {
            if (i6 != 0) {
                str2 = null;
            }
            g(str, b33Var, i7 & 14);
            f(rw.Y(2118375923, new rh(str2, i, h13Var, arrayList), b33Var), b33Var, 6);
        } else {
            b33Var.V();
        }
        String str3 = str2;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fk(str, arrayList, i, str3, h13Var, i2, i3);
        }
    }

    public static final void c(float f, h13 h13Var, lf1 lf1Var, int i) {
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1916148250);
        int i2 = (b33Var.d(f) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            g(un9.i(R.string.lyrics_share_fill, b33Var), b33Var, 0);
            rw.b(v62.A(f, 0.0f, 1.0f), h13Var, l68.f(il5.b, 1.0f), new x31(0.0f, 1.0f), 0, false, null, 0L, 0L, 0L, b33Var, 432, 4080);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xc0(f, i, h13Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(int i, lf1 lf1Var, h13 h13Var, String str, String str2) {
        int i2;
        b33 b33Var;
        h13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1346284298);
        if ((i & 6) == 0) {
            i2 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.i(h13Var) ? 256 : 128;
        }
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) b33Var2.k(ch.b);
            boolean z = (i2 & 112) == 32;
            Object objP = b33Var2.P();
            if (!z) {
                Object obj = objP;
                if (objP == kf1.a) {
                    HashMap map = a18.a;
                    List list = a;
                    ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) ((g76) it.next()).Y);
                    }
                    boolean zContains = arrayList.contains(str2);
                    ArrayList arrayListB1 = arrayList;
                    if (!zContains) {
                        arrayListB1 = i81.b1(r55.Y(str2), arrayList);
                    }
                    b33Var2.k0(arrayListB1);
                    obj = arrayListB1;
                }
                List list2 = (List) obj;
                il5 il5Var = il5.b;
                ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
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
                nl8.B(b33Var2, t.O0, el7VarA);
                nl8.B(b33Var2, t.N0, sb6VarM);
                nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var2);
                nl8.B(b33Var2, t.M0, ll5VarB);
                int i3 = i2;
                z69.b(un9.i(R.string.lyrics_share_font, b33Var2), rr5.j0(il5Var, 0.0f, 0.0f, 12.0f, 0.0f, 11), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).f, b33Var2, 48, 0, 131064);
                b33 b33Var3 = b33Var2;
                d6.j(b33Var3, new e84(1.0f, true));
                cv3.a(list2, list2.contains(str) ? str : (String) i81.J0(list2), h13Var, new yf0(context, (byte) 22), null, null, false, false, new oq6((byte) 11), b33Var3, i3 & 896, 240);
                b33Var3.q(true);
                b33Var = b33Var3;
            }
        } else {
            b33Var2.V();
            b33Var = b33Var2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) str, (Object) str2, (w13) h13Var, i, (byte) 24);
        }
    }

    public static final void e(final y08 y08Var, List list, String str, h13 h13Var, lf1 lf1Var, int i) {
        int i2;
        int i3;
        int i4;
        Integer num;
        byte b;
        byte b2;
        final byte b3;
        final h13 h13Var2 = h13Var;
        y08Var.getClass();
        x08 x08Var = y08Var.a;
        list.getClass();
        h13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-715422265);
        int i5 = (b33Var.g(y08Var) ? 4 : 2) | i | (b33Var.g(list) ? 32 : 16);
        if ((i & 384) == 0) {
            i5 |= b33Var.g(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= b33Var.i(h13Var2) ? 2048 : 1024;
        }
        if (b33Var.S(i5 & 1, (i5 & 1171) != 1170)) {
            String strI = un9.i(R.string.lyrics_share_background, b33Var);
            b33Var.b0(-326021561);
            final dg2 dg2Var = x08.k0;
            ArrayList arrayList = new ArrayList(j81.r0(dg2Var, 10));
            u1 u1Var = new u1(dg2Var, (byte) 0);
            while (u1Var.hasNext()) {
                arrayList.add(un9.i(((x08) u1Var.next()).X, b33Var));
            }
            b33Var.q(false);
            int iIndexOf = dg2Var.indexOf(x08Var);
            int i6 = i5 & 7168;
            int i7 = i5 & 14;
            boolean zI = (i6 == 2048) | (i7 == 4) | b33Var.i(dg2Var);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (zI || objP == obj) {
                i2 = i5;
                final byte b4 = 0;
                objP = new h13() { // from class: h18
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b5 = b4;
                        dj9 dj9Var = dj9.a;
                        dg2 dg2Var2 = dg2Var;
                        h13 h13Var3 = h13Var2;
                        int iIntValue = ((Integer) obj2).intValue();
                        switch (b5) {
                            case 0:
                                h13Var3.b(y08.a(y08Var, (x08) dg2Var2.get(iIntValue), null, null, null, null, 0, 0, 126));
                                break;
                            default:
                                h13Var3.b(y08.a(y08Var, null, null, null, (b28) dg2Var2.get(iIntValue), null, 0, 0, 119));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP);
            } else {
                i2 = i5;
            }
            i(strI, arrayList, iIndexOf, (h13) objP, b33Var, 0);
            String str2 = y08Var.c;
            boolean z = (i7 == 4) | (i6 == 2048);
            Object objP2 = b33Var.P();
            if (z || objP2 == obj) {
                final byte b5 = 0;
                objP2 = new h13() { // from class: i18
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b6 = b5;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var3 = h13Var2;
                        switch (b6) {
                            case 0:
                                h13Var3.b(y08.a(y08Var, null, null, (String) obj2, null, null, 0, 0, 123));
                                break;
                            case 1:
                                h13Var3.b(y08.a(y08Var, null, null, null, null, null, ((Integer) obj2).intValue(), 0, 95));
                                break;
                            default:
                                h13Var3.b(y08.a(y08Var, null, null, null, null, null, 0, ((Integer) obj2).intValue(), 63));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP2);
            }
            d((i2 >> 3) & 112, b33Var, (h13) objP2, str2, str);
            String strI2 = un9.i(R.string.lyrics_share_weight, b33Var);
            b33Var.b0(-326012153);
            final dg2 dg2Var2 = b28.i0;
            ArrayList arrayList2 = new ArrayList(j81.r0(dg2Var2, 10));
            u1 u1Var2 = new u1(dg2Var2, (byte) 0);
            while (u1Var2.hasNext()) {
                arrayList2.add(un9.i(((b28) u1Var2.next()).X, b33Var));
            }
            b33Var.q(false);
            int iIndexOf2 = dg2Var2.indexOf(y08Var.d);
            boolean zI2 = (i7 == 4) | (i6 == 2048) | b33Var.i(dg2Var2);
            Object objP3 = b33Var.P();
            if (zI2 || objP3 == obj) {
                final byte b6 = 1;
                objP3 = new h13() { // from class: h18
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b52 = b6;
                        dj9 dj9Var = dj9.a;
                        dg2 dg2Var22 = dg2Var2;
                        h13 h13Var3 = h13Var2;
                        int iIntValue = ((Integer) obj2).intValue();
                        switch (b52) {
                            case 0:
                                h13Var3.b(y08.a(y08Var, (x08) dg2Var22.get(iIntValue), null, null, null, null, 0, 0, 126));
                                break;
                            default:
                                h13Var3.b(y08.a(y08Var, null, null, null, (b28) dg2Var22.get(iIntValue), null, 0, 0, 119));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP3);
            }
            i(strI2, arrayList2, iIndexOf2, (h13) objP3, b33Var, 0);
            List listZ = r55.Z(w08.X, w08.Y, w08.Z);
            String strI3 = un9.i(R.string.lyrics_share_align, b33Var);
            List listZ2 = r55.Z(un9.i(R.string.lyrics_position_left, b33Var), un9.i(R.string.lyrics_position_center, b33Var), un9.i(R.string.lyrics_position_right, b33Var));
            int iIndexOf3 = listZ.indexOf(y08Var.e);
            boolean z2 = (i7 == 4) | (i6 == 2048);
            Object objP4 = b33Var.P();
            if (z2 || objP4 == obj) {
                objP4 = new zu7(h13Var2, y08Var, listZ, (byte) 2);
                b33Var.k0(objP4);
            }
            i(strI3, listZ2, iIndexOf3, (h13) objP4, b33Var, 0);
            if (x08Var == x08.Z) {
                b33Var.b0(-1515898068);
                ArrayList arrayListB1 = i81.b1(i81.m1(list, 5), r55.Z(-14408668, -15592942, -1, -16777216, -657931));
                String strI4 = un9.i(R.string.lyrics_share_bg_color, b33Var);
                int i8 = y08Var.f;
                boolean z3 = (i6 == 2048) | (i7 == 4);
                Object objP5 = b33Var.P();
                if (z3 || objP5 == obj) {
                    b3 = 1;
                    objP5 = new h13() { // from class: i18
                        @Override // defpackage.h13
                        public final Object b(Object obj2) {
                            byte b62 = b3;
                            dj9 dj9Var = dj9.a;
                            h13 h13Var3 = h13Var2;
                            switch (b62) {
                                case 0:
                                    h13Var3.b(y08.a(y08Var, null, null, (String) obj2, null, null, 0, 0, 123));
                                    break;
                                case 1:
                                    h13Var3.b(y08.a(y08Var, null, null, null, null, null, ((Integer) obj2).intValue(), 0, 95));
                                    break;
                                default:
                                    h13Var3.b(y08.a(y08Var, null, null, null, null, null, 0, ((Integer) obj2).intValue(), 63));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP5);
                } else {
                    b3 = 1;
                }
                h13 h13Var3 = (h13) objP5;
                i3 = i7;
                i4 = i6;
                b = 0;
                b2 = b3;
                num = -1;
                b(strI4, arrayListB1, i8, null, h13Var3, b33Var, 0, 8);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                i3 = i7;
                i4 = i6;
                num = -1;
                b = 0;
                b2 = 1;
                b33Var.b0(-1515637637);
                b33Var.q(false);
            }
            String strI5 = un9.i(R.string.lyrics_share_text_color, b33Var);
            ArrayList arrayListB12 = i81.b1(r55.Z(num, -15592942), i81.m1(list, 3));
            int i9 = y08Var.g;
            String strI6 = un9.i(R.string.lyrics_share_auto, b33Var);
            byte b7 = i4 == 2048 ? b2 : b;
            if (i3 != 4) {
                b2 = b;
            }
            int i10 = b7 | b2;
            Object objP6 = b33Var.P();
            if (i10 != 0 || objP6 == obj) {
                h13Var2 = h13Var;
                final byte b8 = 2;
                objP6 = new h13() { // from class: i18
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b62 = b8;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var32 = h13Var2;
                        switch (b62) {
                            case 0:
                                h13Var32.b(y08.a(y08Var, null, null, (String) obj2, null, null, 0, 0, 123));
                                break;
                            case 1:
                                h13Var32.b(y08.a(y08Var, null, null, null, null, null, ((Integer) obj2).intValue(), 0, 95));
                                break;
                            default:
                                h13Var32.b(y08.a(y08Var, null, null, null, null, null, 0, ((Integer) obj2).intValue(), 63));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP6);
            } else {
                h13Var2 = h13Var;
            }
            b33 b33Var2 = b33Var;
            b(strI5, arrayListB12, i9, strI6, (h13) objP6, b33Var2, 0, 0);
            b33Var = b33Var2;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ri2((byte) 8, i, y08Var, list, str, h13Var2);
        }
    }

    public static final void f(ce1 ce1Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1476399585);
        if (b33Var.S(i & 1, (i & 3) != 2)) {
            ll5 ll5VarG = st3.G(il5.b, st3.E(b33Var), true, false);
            el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.t0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG);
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
            um2.p(6, ce1Var, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xh2(ce1Var, i, (byte) 9);
        }
    }

    public static final void g(String str, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(905693013);
        if ((i & 6) == 0) {
            i2 = i | (b33Var2.g(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.j0(il5.b, 0.0f, 8.0f, 0.0f, 4.0f, 5), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).f, b33Var, (i2 & 14) | 48, 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s93((byte) 2, i, str);
        }
    }

    public static final void h(n18 n18Var, h13 h13Var, lf1 lf1Var, int i) {
        n18Var.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1494639126);
        int i2 = (b33Var.e(n18Var.ordinal()) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= b33Var.i(h13Var) ? 32 : 16;
        }
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            String strI = un9.i(R.string.lyrics_share_ratio, b33Var);
            b33Var.b0(1829128950);
            dg2 dg2Var = n18.l0;
            ArrayList arrayList = new ArrayList(j81.r0(dg2Var, 10));
            u1 u1Var = new u1(dg2Var, (byte) 0);
            while (u1Var.hasNext()) {
                arrayList.add(un9.i(((n18) u1Var.next()).X, b33Var));
            }
            b33Var.q(false);
            int iIndexOf = dg2Var.indexOf(n18Var);
            boolean zI = b33Var.i(dg2Var) | ((i2 & 112) == 32);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new y97(h13Var, dg2Var, (byte) 18);
                b33Var.k0(objP);
            }
            i(strI, arrayList, iIndexOf, (h13) objP, b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gm4(n18Var, h13Var, i, (byte) 2);
        }
    }

    public static final void i(final String str, final List list, final int i, h13 h13Var, lf1 lf1Var, final int i2) {
        final h13 h13Var2;
        str.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-774337582);
        byte b = 4;
        int i3 = (b33Var.g(str) ? 4 : 2) | i2 | (b33Var.g(list) ? 32 : 16) | (b33Var.e(i) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.i(h13Var) ? 2048 : 1024;
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            g(str, b33Var, i3 & 14);
            int i4 = i3 >> 3;
            cv3.b(i81.s1(r55.Q(list)), Integer.valueOf(i), h13Var, l68.f(il5.b, 1.0f), false, new ew(list, b), b33Var, (i4 & 112) | 3072 | (i4 & 896), 16);
            h13Var2 = h13Var;
        } else {
            h13Var2 = h13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: g18
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j18.i(str, list, i, h13Var2, (lf1) obj, o42.t0(i2 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void j(String str, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i) {
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2088654287);
        int i2 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16) | (b33Var.i(f13Var2) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            g(un9.i(R.string.lyrics_video_start, b33Var), b33Var, 0);
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            mb0 mb0Var = t.t0;
            us usVar = rw.c;
            el7 el7VarA = cl7.a(usVar, mb0Var, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF);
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
            b89 b89Var = ((dh9) b33Var.k(i89.b)).c;
            rb2 rb2Var = i89.a;
            z69.b(str, new e84(1.0f, true), ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, i2 & 14, 0, 131064);
            b33Var = b33Var;
            boolean z2 = ((k76) b33Var.k(rb2Var)).n;
            long j = z2 ? -4294967296L : -68098158177026048L;
            long j2 = z2 ? 5620492330663411712L : 3691892052997439488L;
            ll5 ll5VarB2 = rr5.B(bi1.w(il5Var, mt3.X), hk7.b(9.0f));
            long j3 = z2 ? 6663208139845795840L : 2988270843911471104L;
            bf3 bf3Var = oz.z;
            ll5 ll5VarH = bi1.h(ll5VarB2, j3, bf3Var);
            el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            l(un9.i(R.string.lyrics_video_earlier, b33Var), j, f13Var, b33Var, (i2 << 3) & 896);
            de0.a(bi1.h(rr5.h0(l68.c(l68.o(il5Var, 1.0f), 1.0f), 0.0f, 8.0f, 1), j2, bf3Var), b33Var, 0);
            l(un9.i(R.string.lyrics_video_later, b33Var), j, f13Var2, b33Var, i2 & 896);
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh2(str, f13Var, f13Var2, i, (byte) 1);
        }
    }

    public static final void k(final long j, final long j2, final boolean z, final h13 h13Var, lf1 lf1Var, final int i) {
        b33 b33Var;
        zh0 zh0Var;
        long j3;
        h13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2096367863);
        int i2 = i | (b33Var2.f(j) ? 4 : 2) | (b33Var2.f(j2) ? 32 : 16) | (b33Var2.h(z) ? 256 : 128) | (b33Var2.i(h13Var) ? 2048 : 1024);
        if (b33Var2.S(i2 & 1, (i2 & 1171) != 1170)) {
            g(un9.i(R.string.lyrics_video_start, b33Var2), b33Var2, 0);
            Object objP = b33Var2.P();
            zh0 zh0Var2 = kf1.a;
            if (objP == zh0Var2) {
                objP = n62.N(null);
                b33Var2.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            if (j2 < 1) {
                zh0Var = zh0Var2;
                j3 = 1;
            } else {
                zh0Var = zh0Var2;
                j3 = j2;
            }
            float f = j3;
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            il5 il5Var = il5.b;
            ll5 ll5VarB = bi1.B(b33Var2, il5Var);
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
            Float f2 = (Float) zq5Var.getValue();
            long jFloatValue = (f2 != null ? (long) f2.floatValue() : j) / 1000;
            if (jFloatValue < 0) {
                jFloatValue = 0;
            }
            zh0 zh0Var3 = zh0Var;
            z69.b((jFloatValue / 60) + ":" + rp8.k0(String.valueOf(jFloatValue % 60), 2, '0'), l68.o(il5Var, 52.0f), ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).c, b33Var2, 48, 0, 131064);
            Float f3 = (Float) zq5Var.getValue();
            float fA = v62.A(f3 != null ? f3.floatValue() : j, 0.0f, f);
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var3) {
                objP2 = new xq7(zq5Var, (byte) 4);
                b33Var2.k0(objP2);
            }
            h13 h13Var2 = (h13) objP2;
            e84 e84Var = new e84(1.0f, true);
            x31 x31Var = new x31(0.0f, f);
            boolean z2 = (i2 & 7168) == 2048;
            Object objP3 = b33Var2.P();
            if (z2 || objP3 == zh0Var3) {
                objP3 = new ub(zq5Var, h13Var);
                b33Var2.k0(objP3);
            }
            rw.b(fA, h13Var2, e84Var, x31Var, 0, z, (f13) objP3, 0L, 0L, 0L, b33Var2, ((i2 << 9) & 458752) | 48, 3984);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(j, j2, z, h13Var, i) { // from class: f18
                public final /* synthetic */ long X;
                public final /* synthetic */ long Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ h13 h0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1);
                    j18.k(this.X, this.Y, this.Z, this.h0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void l(String str, long j, f13 f13Var, lf1 lf1Var, int i) {
        String str2;
        int i2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1006921430);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (b33Var2.g(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.f(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.i(f13Var) ? 256 : 128;
        }
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            b33Var = b33Var2;
            z69.b(str2, rr5.g0(eh9.Z(il5.b, false, null, new zi7(0), f13Var, 11), 14.0f, 8.0f), j, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(i89.b)).c, 0L, hk8.h(14), null, null, null, null, 0L, null, 0, hk8.h(18), null, 0, 16646141), b33Var, (i2 & 14) | ((i2 << 3) & 896), 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new g97(str, j, f13Var, i);
        }
    }

    public static final void m(final List list, final pt9 pt9Var, final h13 h13Var, lf1 lf1Var, final int i) {
        int i2;
        list.getClass();
        pt9Var.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-260536372);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (b33Var.e(pt9Var.ordinal()) ? 32 : 16);
        if ((i & 384) == 0) {
            i3 |= b33Var.i(h13Var) ? 256 : 128;
        }
        if (!b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            b33Var.V();
        } else {
            if (list.size() < 2) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b = 0;
                    zb7VarU.d = new v13() { // from class: e18
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b2 = b;
                            dj9 dj9Var = dj9.a;
                            short s = i;
                            h13 h13Var2 = h13Var;
                            pt9 pt9Var2 = pt9Var;
                            List list2 = list;
                            lf1 lf1Var2 = (lf1) obj;
                            ((Integer) obj2).getClass();
                            switch (b2) {
                                case 0:
                                    j18.m(list2, pt9Var2, h13Var2, lf1Var2, o42.t0(s | 1));
                                    break;
                                default:
                                    j18.m(list2, pt9Var2, h13Var2, lf1Var2, o42.t0(s | 1));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    return;
                }
                return;
            }
            String strI = un9.i(R.string.lyrics_video_style, b33Var);
            b33Var.b0(-1267343892);
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(un9.i(((pt9) it.next()).X, b33Var));
            }
            b33Var.q(false);
            int iIndexOf = list.indexOf(pt9Var);
            boolean z = ((i3 & 896) == 256) | ((i3 & 14) == 4);
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new y97(h13Var, list, (byte) 19);
                b33Var.k0(objP);
            }
            i(strI, arrayList, iIndexOf, (h13) objP, b33Var, 0);
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            final byte b2 = 1;
            zb7VarU2.d = new v13() { // from class: e18
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    byte b22 = b2;
                    dj9 dj9Var = dj9.a;
                    short s = i;
                    h13 h13Var2 = h13Var;
                    pt9 pt9Var2 = pt9Var;
                    List list2 = list;
                    lf1 lf1Var2 = (lf1) obj;
                    ((Integer) obj2).getClass();
                    switch (b22) {
                        case 0:
                            j18.m(list2, pt9Var2, h13Var2, lf1Var2, o42.t0(s | 1));
                            break;
                        default:
                            j18.m(list2, pt9Var2, h13Var2, lf1Var2, o42.t0(s | 1));
                            break;
                    }
                    return dj9Var;
                }
            };
        }
    }
}
