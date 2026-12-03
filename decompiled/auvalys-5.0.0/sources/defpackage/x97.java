package defpackage;

import ai.onnxruntime.R;
import android.content.res.Resources;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x97 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ j67 Y;
    public final /* synthetic */ wp7 Z;

    public /* synthetic */ x97(j67 j67Var, wp7 wp7Var, byte b) {
        this.X = b;
        this.Y = j67Var;
        this.Z = wp7Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        il5 il5Var = il5.b;
        dj9 dj9Var = dj9.a;
        final wp7 wp7Var = this.Z;
        final j67 j67Var = this.Y;
        final byte b2 = 1;
        switch (b) {
            case 0:
                o94 o94Var = (o94) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                o94Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(o94Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    eh9.y(un9.i(R.string.you_top_artists, b33Var), eh9.P(160, 48, b33Var, o94.a(o94Var, il5Var)), rw.Y(-454786914, new v13() { // from class: z97
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v3, types: [b33, lf1] */
                        /* JADX WARN: Type inference failed for: r1v6, types: [b33, lf1] */
                        /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
                        /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, sf6] */
                        /* JADX WARN: Type inference failed for: r6v5 */
                        /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
                        /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, sf6] */
                        /* JADX WARN: Type inference failed for: r7v7 */
                        @Override // defpackage.v13
                        public final Object l(Object obj4, Object obj5) throws Resources.NotFoundException {
                            byte b3 = b2;
                            dj9 dj9Var2 = dj9.a;
                            zh0 zh0Var = kf1.a;
                            int i = 0;
                            wp7 wp7Var2 = wp7Var;
                            j67 j67Var2 = j67Var;
                            switch (b3) {
                                case 0:
                                    lf1 lf1Var2 = (lf1) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    ?? r1 = (b33) lf1Var2;
                                    if (r1.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        for (d67 d67Var : i81.m1(j67Var2.c, 10)) {
                                            String str = d67Var.d;
                                            String str2 = d67Var.b;
                                            String str3 = d67Var.c;
                                            String strQ0 = eh9.q0(d67Var.f, r1);
                                            boolean zI = r1.i(wp7Var2) | r1.g(d67Var);
                                            f13 f13VarP = r1.P();
                                            if (zI || f13VarP == zh0Var) {
                                                f13VarP = new sf6(wp7Var2, d67Var, (byte) 15);
                                                r1.k0(f13VarP);
                                            }
                                            eh9.x(null, str, false, str2, str3, strQ0, null, f13VarP, r1, 390, 64);
                                        }
                                    } else {
                                        r1.V();
                                    }
                                    return dj9Var2;
                                default:
                                    lf1 lf1Var3 = (lf1) obj4;
                                    int iIntValue3 = ((Integer) obj5).intValue();
                                    ?? r12 = (b33) lf1Var3;
                                    if (r12.S(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                                        for (Object obj6 : i81.m1(j67Var2.b, 10)) {
                                            int i2 = i + 1;
                                            if (i < 0) {
                                                r55.l0();
                                                throw null;
                                            }
                                            e67 e67Var = (e67) obj6;
                                            Integer numValueOf = Integer.valueOf(i2);
                                            String str4 = e67Var.d;
                                            String str5 = e67Var.c;
                                            int i3 = e67Var.e;
                                            String strG = yr8.g(R.plurals.you_n_plays, i3, new Object[]{Integer.valueOf(i3)}, r12);
                                            String strQ02 = eh9.q0(e67Var.f, r12);
                                            boolean zG = r12.g(e67Var) | r12.i(wp7Var2);
                                            f13 f13VarP2 = r12.P();
                                            if (zG || f13VarP2 == zh0Var) {
                                                f13VarP2 = new sf6(e67Var, wp7Var2, (byte) 16);
                                                r12.k0(f13VarP2);
                                            }
                                            eh9.x(numValueOf, str4, true, str5, strG, strQ02, null, f13VarP2, r12, 384, 64);
                                            i = i2;
                                        }
                                    } else {
                                        r12.V();
                                    }
                                    return dj9Var2;
                            }
                        }
                    }, b33Var), b33Var, 384);
                    break;
                }
            case 1:
                o94 o94Var2 = (o94) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                o94Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(o94Var2) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else {
                    String strI = un9.i(R.string.you_top_albums, b33Var2);
                    ll5 ll5VarP = eh9.P(200, 48, b33Var2, o94.a(o94Var2, il5Var));
                    final byte b3 = z ? (byte) 1 : (byte) 0;
                    eh9.y(strI, ll5VarP, rw.Y(1256491453, new v13() { // from class: z97
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v3, types: [b33, lf1] */
                        /* JADX WARN: Type inference failed for: r1v6, types: [b33, lf1] */
                        /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
                        /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, sf6] */
                        /* JADX WARN: Type inference failed for: r6v5 */
                        /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
                        /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, sf6] */
                        /* JADX WARN: Type inference failed for: r7v7 */
                        @Override // defpackage.v13
                        public final Object l(Object obj4, Object obj5) throws Resources.NotFoundException {
                            byte b32 = b3;
                            dj9 dj9Var2 = dj9.a;
                            zh0 zh0Var = kf1.a;
                            int i = 0;
                            wp7 wp7Var2 = wp7Var;
                            j67 j67Var2 = j67Var;
                            switch (b32) {
                                case 0:
                                    lf1 lf1Var22 = (lf1) obj4;
                                    int iIntValue22 = ((Integer) obj5).intValue();
                                    ?? r1 = (b33) lf1Var22;
                                    if (r1.S(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                                        for (d67 d67Var : i81.m1(j67Var2.c, 10)) {
                                            String str = d67Var.d;
                                            String str2 = d67Var.b;
                                            String str3 = d67Var.c;
                                            String strQ0 = eh9.q0(d67Var.f, r1);
                                            boolean zI = r1.i(wp7Var2) | r1.g(d67Var);
                                            f13 f13VarP = r1.P();
                                            if (zI || f13VarP == zh0Var) {
                                                f13VarP = new sf6(wp7Var2, d67Var, (byte) 15);
                                                r1.k0(f13VarP);
                                            }
                                            eh9.x(null, str, false, str2, str3, strQ0, null, f13VarP, r1, 390, 64);
                                        }
                                    } else {
                                        r1.V();
                                    }
                                    return dj9Var2;
                                default:
                                    lf1 lf1Var3 = (lf1) obj4;
                                    int iIntValue3 = ((Integer) obj5).intValue();
                                    ?? r12 = (b33) lf1Var3;
                                    if (r12.S(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                                        for (Object obj6 : i81.m1(j67Var2.b, 10)) {
                                            int i2 = i + 1;
                                            if (i < 0) {
                                                r55.l0();
                                                throw null;
                                            }
                                            e67 e67Var = (e67) obj6;
                                            Integer numValueOf = Integer.valueOf(i2);
                                            String str4 = e67Var.d;
                                            String str5 = e67Var.c;
                                            int i3 = e67Var.e;
                                            String strG = yr8.g(R.plurals.you_n_plays, i3, new Object[]{Integer.valueOf(i3)}, r12);
                                            String strQ02 = eh9.q0(e67Var.f, r12);
                                            boolean zG = r12.g(e67Var) | r12.i(wp7Var2);
                                            f13 f13VarP2 = r12.P();
                                            if (zG || f13VarP2 == zh0Var) {
                                                f13VarP2 = new sf6(e67Var, wp7Var2, (byte) 16);
                                                r12.k0(f13VarP2);
                                            }
                                            eh9.x(numValueOf, str4, true, str5, strG, strQ02, null, f13VarP2, r12, 384, 64);
                                            i = i2;
                                        }
                                    } else {
                                        r12.V();
                                    }
                                    return dj9Var2;
                            }
                        }
                    }, b33Var2), b33Var2, 384);
                    break;
                }
            default:
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else {
                    String strJ = un9.j(R.string.you_n_songs_title, new Object[]{Integer.valueOf(j67Var.a.size())}, b33Var3);
                    boolean zI = b33Var3.i(wp7Var) | b33Var3.g(j67Var);
                    Object objP = b33Var3.P();
                    if (zI || objP == kf1.a) {
                        objP = new w78(wp7Var, j67Var, (byte) 5);
                        b33Var3.k0(objP);
                    }
                    gf8.w(strJ, null, null, (f13) objP, null, b33Var3, 0, 46);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
