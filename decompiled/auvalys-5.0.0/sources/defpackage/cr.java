package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cr implements v13 {
    public final /* synthetic */ byte X = 3;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    public /* synthetic */ cr(zf2 zf2Var, aj0 aj0Var, ny3 ny3Var, zt5 zt5Var, z46 z46Var, ny3 ny3Var2, th6 th6Var, String str, bq bqVar) {
        this.Y = zf2Var;
        this.Z = aj0Var;
        this.h0 = ny3Var;
        this.l0 = zt5Var;
        this.i0 = z46Var;
        this.k0 = ny3Var2;
        this.m0 = th6Var;
        this.j0 = str;
        this.n0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        final th6 th6Var;
        zt5 zt5Var;
        dj9 dj9Var;
        th6 th6Var2;
        dj9 dj9Var2;
        zt5 zt5Var2;
        byte b = this.X;
        dj9 dj9Var3 = dj9.a;
        Object obj3 = this.n0;
        Object obj4 = this.m0;
        Object obj5 = this.i0;
        Object obj6 = this.l0;
        Object obj7 = this.k0;
        Object obj8 = this.h0;
        Object obj9 = this.Z;
        Object obj10 = this.Y;
        Object obj11 = this.j0;
        switch (b) {
            case 0:
                zf2 zf2Var = (zf2) obj10;
                aj0 aj0Var = (aj0) obj9;
                ny3 ny3Var = (ny3) obj8;
                zt5 zt5Var3 = (zt5) obj6;
                z46 z46Var = (z46) obj5;
                ny3 ny3Var2 = (ny3) obj7;
                final th6 th6Var3 = (th6) obj4;
                String str = (String) obj11;
                bq bqVar = (bq) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                final byte b2 = 0;
                final byte b3 = 1;
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    tk7 tk7Var = zf2Var.a;
                    boolean zO0 = tt3.o0(tk7Var, lk7.a);
                    zh0 zh0Var = kf1.a;
                    if (zO0) {
                        b33Var.b0(61294564);
                        boolean zI = b33Var.i(zt5Var3);
                        Object objP = b33Var.P();
                        if (zI || objP == zh0Var) {
                            zt5Var2 = zt5Var3;
                            objP = new l0(1, zt5Var2, zt5.class, "open", "open(Lcom/auvalys/music/ui/nav/Route;)V", 0, (byte) 1);
                            b33Var.k0(objP);
                        } else {
                            zt5Var2 = zt5Var3;
                        }
                        i52.d(zf2Var, aj0Var, ny3Var, (h13) ((h23) objP), z46Var, eh9.b(ny3Var2, bqVar, th6Var3, zt5Var2, z46Var, zf2Var, null, ny3Var, 64), b33Var, 262152);
                        b33Var.q(false);
                    } else if (tk7Var instanceof pk7) {
                        b33Var.b0(61299585);
                        mj7.c0(eh9.b(ny3Var2, bqVar, th6Var3, zt5Var3, z46Var, zf2Var, null, null, 192), (pk7) tk7Var, b33Var, 8);
                        b33Var.q(false);
                    } else {
                        dj9 dj9Var4 = null;
                        if (tk7Var instanceof kk7) {
                            b33Var.b0(1900424715);
                            sw8 sw8Var = eo2.a;
                            kk7 kk7Var = (kk7) tk7Var;
                            co2 co2VarD = eo2.d(kk7Var.a);
                            if (co2VarD == null) {
                                b33Var.b0(1900449855);
                                b33Var.q(false);
                                dj9Var2 = null;
                            } else {
                                b33Var.b0(61304834);
                                co2VarD.a(eh9.b(ny3Var2, bqVar, th6Var3, zt5Var3, z46Var, zf2Var, kk7Var.b, null, 128), b33Var, 8);
                                b33Var.q(false);
                                dj9Var2 = dj9Var3;
                            }
                            if (dj9Var2 == null) {
                                b33Var.b0(61307495);
                                l6a.n(null, eh9.b(ny3Var2, bqVar, th6Var3, zt5Var3, z46Var, zf2Var, null, null, 192), b33Var, 70);
                            } else {
                                b33Var.b0(61304023);
                            }
                            b33Var.q(false);
                            b33Var.q(false);
                        } else if (tt3.o0(tk7Var, ok7.a)) {
                            b33Var.b0(61310523);
                            ps7.r(zf2Var, aj0Var, ny3Var, z46Var, eh9.b(ny3Var2, bqVar, th6Var3, zt5Var3, z46Var, zf2Var, null, ny3Var, 64), b33Var, 32776);
                            b33Var.q(false);
                        } else {
                            mk7 mk7Var = mk7.a;
                            if (tt3.o0(tk7Var, mk7Var)) {
                                b33Var.b0(1900771419);
                                co2 co2VarD2 = eo2.d("library");
                                if (co2VarD2 == null) {
                                    b33Var.b0(1900796807);
                                    b33Var.q(false);
                                } else {
                                    b33Var.b0(61316026);
                                    co2VarD2.a(eh9.b(ny3Var2, bqVar, th6Var3, zt5Var3, z46Var, zf2Var, null, null, 192), b33Var, 8);
                                    b33Var.q(false);
                                    dj9Var4 = dj9Var3;
                                }
                                if (dj9Var4 == null) {
                                    b33Var.b0(61316912);
                                    l6a.n(mk7Var, eh9.b(ny3Var2, bqVar, th6Var3, zt5Var3, z46Var, zf2Var, null, null, 192), b33Var, 70);
                                } else {
                                    b33Var.b0(61315207);
                                }
                                b33Var.q(false);
                                b33Var.q(false);
                            } else {
                                rk7 rk7Var = rk7.a;
                                if (tt3.o0(tk7Var, rk7Var)) {
                                    b33Var.b0(1900923939);
                                    co2 co2VarD3 = eo2.d("you");
                                    if (co2VarD3 == null) {
                                        b33Var.b0(1900945607);
                                        b33Var.q(false);
                                    } else {
                                        b33Var.b0(61320826);
                                        co2VarD3.a(eh9.b(ny3Var2, bqVar, th6Var3, zt5Var3, z46Var, zf2Var, null, null, 192), b33Var, 8);
                                        b33Var.q(false);
                                        dj9Var4 = dj9Var3;
                                    }
                                    if (dj9Var4 == null) {
                                        b33Var.b0(61321708);
                                        l6a.n(rk7Var, eh9.b(ny3Var2, bqVar, th6Var3, zt5Var3, z46Var, zf2Var, null, null, 192), b33Var, 70);
                                    } else {
                                        b33Var.b0(61320127);
                                    }
                                    b33Var.q(false);
                                    b33Var.q(false);
                                } else if (tk7Var instanceof ik7) {
                                    b33Var.b0(61325006);
                                    ik7 ik7Var = (ik7) tk7Var;
                                    boolean zI2 = b33Var.i(th6Var3);
                                    Object objP2 = b33Var.P();
                                    if (zI2 || objP2 == zh0Var) {
                                        objP2 = new h13() { // from class: dr
                                            @Override // defpackage.h13
                                            public final Object b(Object obj12) {
                                                byte b4 = b2;
                                                dj9 dj9Var5 = dj9.a;
                                                th6 th6Var4 = th6Var3;
                                                List list = (List) obj12;
                                                switch (b4) {
                                                    case 0:
                                                        list.getClass();
                                                        th6.j(th6Var4, list, 0, 2);
                                                        break;
                                                    default:
                                                        list.getClass();
                                                        th6.j(th6Var4, list, 0, 2);
                                                        break;
                                                }
                                                return dj9Var5;
                                            }
                                        };
                                        b33Var.k0(objP2);
                                    }
                                    h13 h13Var = (h13) objP2;
                                    boolean zI3 = b33Var.i(zt5Var3);
                                    Object objP3 = b33Var.P();
                                    if (zI3 || objP3 == zh0Var) {
                                        objP3 = new l0(1, zt5Var3, zt5.class, "open", "open(Lcom/auvalys/music/ui/nav/Route;)V", 0, (byte) 3);
                                        b33Var.k0(objP3);
                                    }
                                    h13 h13Var2 = (h13) ((h23) objP3);
                                    boolean zI4 = b33Var.i(zt5Var3);
                                    Object objP4 = b33Var.P();
                                    if (zI4 || objP4 == zh0Var) {
                                        objP4 = new yq(zt5Var3, (byte) 2);
                                        b33Var.k0(objP4);
                                    }
                                    kz7.b(zf2Var, ik7Var, aj0Var, ny3Var2, h13Var, h13Var2, (f13) objP4, z46Var, str, eh9.b(ny3Var2, bqVar, th6Var3, zt5Var3, z46Var, zf2Var, null, null, 192), b33Var, 1073741832);
                                    b33Var.q(false);
                                } else if (tk7Var instanceof jk7) {
                                    b33Var.b0(61331344);
                                    jk7 jk7Var = (jk7) tk7Var;
                                    boolean zI5 = b33Var.i(th6Var3);
                                    Object objP5 = b33Var.P();
                                    if (zI5 || objP5 == zh0Var) {
                                        objP5 = new l0(1, th6Var3, th6.class, "playWithRadio", "playWithRadio(Lcom/auvalys/engine/model/Track;)V", 0, (byte) 4);
                                        th6Var2 = th6Var3;
                                        b33Var.k0(objP5);
                                    } else {
                                        th6Var2 = th6Var3;
                                    }
                                    h13 h13Var3 = (h13) ((h23) objP5);
                                    boolean zI6 = b33Var.i(zt5Var3);
                                    Object objP6 = b33Var.P();
                                    if (zI6 || objP6 == zh0Var) {
                                        objP6 = new l0(1, zt5Var3, zt5.class, "open", "open(Lcom/auvalys/music/ui/nav/Route;)V", 0, (byte) 5);
                                        b33Var.k0(objP6);
                                    }
                                    h13 h13Var4 = (h13) ((h23) objP6);
                                    boolean zI7 = b33Var.i(zt5Var3);
                                    Object objP7 = b33Var.P();
                                    if (zI7 || objP7 == zh0Var) {
                                        objP7 = new yq(zt5Var3, (byte) 4);
                                        b33Var.k0(objP7);
                                    }
                                    kz7.d(zf2Var, jk7Var, aj0Var, ny3Var2, h13Var3, h13Var4, (f13) objP7, z46Var, eh9.b(ny3Var2, bqVar, th6Var2, zt5Var3, z46Var, zf2Var, null, null, 192), b33Var, 134217736);
                                    b33Var.q(false);
                                } else if (tk7Var instanceof nk7) {
                                    b33Var.b0(1901594128);
                                    co2 co2VarD4 = eo2.d("online_playlist");
                                    if (co2VarD4 == null) {
                                        b33Var.b0(1901623050);
                                        b33Var.q(false);
                                        dj9Var = null;
                                        th6Var = th6Var3;
                                        zt5Var = zt5Var3;
                                    } else {
                                        b33Var.b0(61342679);
                                        Map mapSingletonMap = Collections.singletonMap("id", ((nk7) tk7Var).a);
                                        mapSingletonMap.getClass();
                                        th6Var = th6Var3;
                                        zt5Var = zt5Var3;
                                        co2VarD4.a(eh9.b(ny3Var2, bqVar, th6Var3, zt5Var3, z46Var, zf2Var, mapSingletonMap, null, 128), b33Var, 8);
                                        b33Var.q(false);
                                        dj9Var = dj9Var3;
                                    }
                                    if (dj9Var == null) {
                                        b33Var.b0(61346086);
                                        nk7 nk7Var = (nk7) tk7Var;
                                        boolean zI8 = b33Var.i(th6Var);
                                        Object objP8 = b33Var.P();
                                        if (zI8 || objP8 == zh0Var) {
                                            objP8 = new h13() { // from class: dr
                                                @Override // defpackage.h13
                                                public final Object b(Object obj12) {
                                                    byte b4 = b3;
                                                    dj9 dj9Var5 = dj9.a;
                                                    th6 th6Var4 = th6Var;
                                                    List list = (List) obj12;
                                                    switch (b4) {
                                                        case 0:
                                                            list.getClass();
                                                            th6.j(th6Var4, list, 0, 2);
                                                            break;
                                                        default:
                                                            list.getClass();
                                                            th6.j(th6Var4, list, 0, 2);
                                                            break;
                                                    }
                                                    return dj9Var5;
                                                }
                                            };
                                            b33Var.k0(objP8);
                                        }
                                        h13 h13Var5 = (h13) objP8;
                                        boolean zI9 = b33Var.i(zt5Var);
                                        Object objP9 = b33Var.P();
                                        if (zI9 || objP9 == zh0Var) {
                                            objP9 = new yq(zt5Var, (byte) 5);
                                            b33Var.k0(objP9);
                                        }
                                        kz7.w(zf2Var, nk7Var, aj0Var, ny3Var2, h13Var5, (f13) objP9, z46Var, str, eh9.b(ny3Var2, bqVar, th6Var, zt5Var, z46Var, zf2Var, null, null, 192), b33Var, 134217736);
                                    } else {
                                        b33Var.b0(61341746);
                                    }
                                    b33Var.q(false);
                                    b33Var.q(false);
                                } else {
                                    if (!(tk7Var instanceof qk7)) {
                                        throw yf9.c(b33Var, 61293852, false);
                                    }
                                    b33Var.b0(61352218);
                                    qk7 qk7Var = (qk7) tk7Var;
                                    boolean zI10 = b33Var.i(zt5Var3);
                                    Object objP10 = b33Var.P();
                                    if (zI10 || objP10 == zh0Var) {
                                        objP10 = new l0(1, zt5Var3, zt5.class, "open", "open(Lcom/auvalys/music/ui/nav/Route;)V", 0, (byte) 2);
                                        b33Var.k0(objP10);
                                    }
                                    h13 h13Var6 = (h13) ((h23) objP10);
                                    boolean zI11 = b33Var.i(zt5Var3);
                                    Object objP11 = b33Var.P();
                                    if (zI11 || objP11 == zh0Var) {
                                        objP11 = new yq(zt5Var3, (byte) 6);
                                        b33Var.k0(objP11);
                                    }
                                    kz7.A(zf2Var, qk7Var, aj0Var, ny3Var, h13Var6, (f13) objP11, z46Var, eh9.b(ny3Var2, bqVar, th6Var3, zt5Var3, z46Var, zf2Var, null, ny3Var, 64), b33Var, 16777224);
                                    b33Var.q(false);
                                }
                            }
                        }
                    }
                } else {
                    b33Var.V();
                }
                return dj9Var3;
            case 1:
                ((Integer) obj2).getClass();
                kz7.w((zf2) obj10, (nk7) obj7, (aj0) obj9, (ny3) obj8, (h13) obj6, (f13) obj4, (z46) obj5, (String) obj11, (wp7) obj3, (lf1) obj, o42.t0(134217737));
                return dj9Var3;
            case 2:
                ((Integer) obj2).getClass();
                kz7.d((zf2) obj10, (jk7) obj7, (aj0) obj9, (ny3) obj8, (h13) obj6, (h13) obj4, (f13) obj11, (z46) obj5, (wp7) obj3, (lf1) obj, o42.t0(134217737));
                return dj9Var3;
            default:
                ((Integer) obj2).getClass();
                ps7.p((String) obj11, (String) obj10, (h13) obj9, (f13) obj8, (f13) obj7, (f13) obj6, (f13) obj5, (kv2) obj4, (h13) obj3, (lf1) obj, o42.t0(113246209));
                return dj9Var3;
        }
    }

    public /* synthetic */ cr(zf2 zf2Var, jk7 jk7Var, aj0 aj0Var, ny3 ny3Var, h13 h13Var, h13 h13Var2, f13 f13Var, z46 z46Var, wp7 wp7Var, int i) {
        this.Y = zf2Var;
        this.k0 = jk7Var;
        this.Z = aj0Var;
        this.h0 = ny3Var;
        this.l0 = h13Var;
        this.m0 = h13Var2;
        this.j0 = f13Var;
        this.i0 = z46Var;
        this.n0 = wp7Var;
    }

    public /* synthetic */ cr(zf2 zf2Var, nk7 nk7Var, aj0 aj0Var, ny3 ny3Var, h13 h13Var, f13 f13Var, z46 z46Var, String str, wp7 wp7Var, int i) {
        this.Y = zf2Var;
        this.k0 = nk7Var;
        this.Z = aj0Var;
        this.h0 = ny3Var;
        this.l0 = h13Var;
        this.m0 = f13Var;
        this.i0 = z46Var;
        this.j0 = str;
        this.n0 = wp7Var;
    }

    public /* synthetic */ cr(String str, String str2, h13 h13Var, f13 f13Var, f13 f13Var2, f13 f13Var3, f13 f13Var4, kv2 kv2Var, h13 h13Var2, int i) {
        this.j0 = str;
        this.Y = str2;
        this.Z = h13Var;
        this.h0 = f13Var;
        this.k0 = f13Var2;
        this.l0 = f13Var3;
        this.i0 = f13Var4;
        this.m0 = kv2Var;
        this.n0 = h13Var2;
    }
}
