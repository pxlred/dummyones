package defpackage;

import ai.onnxruntime.R;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import com.auvalys.music.feature.widget.WidgetControlReceiver;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class kl8 {
    public static final oe9 A(Object obj, String str, lf1 lf1Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = new oe9(new cr5(obj), null, str);
            b33Var.k0(objP);
        }
        oe9 oe9Var = (oe9) objP;
        oe9Var.a(obj, b33Var, (i & 8) | 48 | (i & 14));
        Object objP2 = b33Var.P();
        if (objP2 == zh0Var) {
            objP2 = new gs7((Object) oe9Var, (byte) 24);
            b33Var.k0(objP2);
        }
        mj7.R(oe9Var, (h13) objP2, b33Var);
        return oe9Var;
    }

    public static final void a(sk9 sk9Var, Locale locale, lf1 lf1Var, int i) {
        long j;
        float f;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-309756951);
        int i2 = (b33Var.g(sk9Var) ? 4 : 2) | i | (b33Var.g(locale) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            String strI = un9.i(R.string.update_downloading, b33Var);
            gd7 gd7Var = qk9.a;
            long j2 = sk9Var.c;
            long j3 = sk9Var.d;
            if (j3 <= 0) {
                f = 0.0f;
                j = j3;
            } else {
                long jC = v62.C(j2, 0L, j3);
                j = j3;
                f = (float) (jC / j);
            }
            String strJ = un9.j(R.string.update_progress, new Object[]{qk9.b(sk9Var.c, locale), qk9.b(j, locale)}, b33Var);
            String strI2 = un9.i(R.string.look_cancel, b33Var);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new gf9(zq5Var, (byte) 1);
                b33Var.k0(objP2);
            }
            List listY = r55.Y(new d22(strI2, false, false, (f13) objP2, 62));
            boolean z = !sk9Var.b;
            Float fValueOf = Float.valueOf(f);
            boolean zI = b33Var.i(context) | ((i2 & 14) == 4);
            Object objP3 = b33Var.P();
            if (zI || objP3 == zh0Var) {
                objP3 = new dv8(sk9Var, context, zq5Var, (byte) 3);
                b33Var.k0(objP3);
            }
            a52.a(strI, fValueOf, listY, (f13) objP3, strJ, z, b33Var, 0, 16);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8((Object) sk9Var, (Object) locale, i, (byte) 21);
        }
    }

    public static final void b(xk9 xk9Var, Locale locale, lf1 lf1Var, int i) {
        ce1 ce1VarY;
        mk9 mk9Var = xk9Var.a;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1735856717);
        int i2 = (b33Var.g(xk9Var) ? 4 : 2) | i | (b33Var.g(locale) ? 32 : 16);
        byte b = 18;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            boolean z = xk9Var.b;
            String str = mk9Var.e;
            if (rp8.e0(str)) {
                b33Var.b0(-1500998157);
                b33Var.q(false);
                ce1VarY = null;
            } else {
                b33Var.b0(-1500955594);
                ce1VarY = rw.Y(1764334868, new gc1(str, (byte) 10), b33Var);
                b33Var.q(false);
            }
            ce1 ce1Var = ce1VarY;
            String strI = un9.i(R.string.update_title, b33Var);
            String str2 = mk9Var.b;
            gd7 gd7Var = qk9.a;
            String strJ = un9.j(R.string.update_offer_line, new Object[]{str2, qk9.b(mk9Var.c, locale)}, b33Var);
            b33Var.b0(-1710969997);
            jk4 jk4VarI = r55.I();
            Object obj = kf1.a;
            if (z) {
                b33Var.b0(-1597607070);
            } else {
                b33Var.b0(-51538006);
                String strI2 = un9.i(R.string.update_later, b33Var);
                Object objP = b33Var.P();
                if (objP == obj) {
                    objP = new f79(b);
                    b33Var.k0(objP);
                }
                jk4VarI.add(new d22(strI2, false, false, (f13) objP, 62));
            }
            b33Var.q(false);
            String strI3 = un9.i(R.string.update_now, b33Var);
            boolean zI = b33Var.i(context);
            Object objP2 = b33Var.P();
            if (zI || objP2 == obj) {
                objP2 = new l(context, (byte) 21);
                b33Var.k0(objP2);
            }
            jk4VarI.add(new d22(strI3, false, false, (f13) objP2, 92));
            jk4 jk4VarA = r55.A(jk4VarI);
            b33Var.q(false);
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = new f79((byte) 19);
                b33Var.k0(objP3);
            }
            s22.a(strI, strJ, jk4VarA, (f13) objP3, null, !z, ce1Var, b33Var, 3072, 16);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8((Object) xk9Var, (Object) locale, i, (byte) 22);
        }
    }

    public static final void c(int i, lf1 lf1Var) {
        int i2;
        List listY;
        List listY2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2143771203);
        byte b = 15;
        if (b33Var.S(i & 1, i != 0)) {
            zq5 zq5VarN = m52.n(ek9.c, b33Var);
            Context context = (Context) b33Var.k(ch.b);
            Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            if (locale == null) {
                locale = Locale.getDefault();
            }
            String strI = un9.i(R.string.look_cancel, b33Var);
            zk9 zk9Var = (zk9) zq5VarN.getValue();
            if (tt3.o0(zk9Var, tk9.a)) {
                b33Var.b0(1420186049);
                b33Var.q(false);
            } else if (zk9Var instanceof xk9) {
                b33Var.b0(1420187250);
                locale.getClass();
                b((xk9) zk9Var, locale, b33Var, 0);
                b33Var.q(false);
            } else {
                boolean z = zk9Var instanceof wk9;
                byte b2 = 17;
                byte b3 = 16;
                byte b4 = 20;
                Object obj = kf1.a;
                if (z) {
                    b33Var.b0(1420190312);
                    String strI2 = un9.i(R.string.update_permission_title, b33Var);
                    String strI3 = un9.i(R.string.update_permission_text, b33Var);
                    String strI4 = un9.i(R.string.update_later, b33Var);
                    Object objP = b33Var.P();
                    if (objP == obj) {
                        objP = new f79(b4);
                        b33Var.k0(objP);
                    }
                    d22 d22Var = new d22(strI4, false, false, (f13) objP, 62);
                    String strI5 = un9.i(R.string.update_open_settings, b33Var);
                    boolean zI = b33Var.i(context);
                    Object objP2 = b33Var.P();
                    if (zI || objP2 == obj) {
                        objP2 = new l(context, b3);
                        b33Var.k0(objP2);
                    }
                    List listZ = r55.Z(d22Var, new d22(strI5, false, false, (f13) objP2, 92));
                    boolean zI2 = b33Var.i(context);
                    Object objP3 = b33Var.P();
                    if (zI2 || objP3 == obj) {
                        objP3 = new l(context, b2);
                        b33Var.k0(objP3);
                    }
                    s22.a(strI2, strI3, listZ, (f13) objP3, null, !((wk9) zk9Var).b, null, b33Var, 0, 80);
                    b33Var.q(false);
                } else if (zk9Var instanceof sk9) {
                    b33Var.b0(1420212772);
                    sk9 sk9Var = (sk9) zk9Var;
                    if (sk9Var.e) {
                        b33Var.b0(1076960453);
                    } else {
                        b33Var.b0(1420213237);
                        locale.getClass();
                        a(sk9Var, locale, b33Var, 0);
                    }
                    b33Var.q(false);
                    b33Var.q(false);
                } else if (zk9Var instanceof yk9) {
                    b33Var.b0(1420215810);
                    String strI6 = un9.i(((yk9) zk9Var).c ? R.string.update_installing : R.string.update_preparing, b33Var);
                    Object objP4 = b33Var.P();
                    if (objP4 == obj) {
                        objP4 = new f79((byte) 14);
                        b33Var.k0(objP4);
                    }
                    List listY3 = r55.Y(new d22(strI, false, false, (f13) objP4, 62));
                    boolean zI3 = b33Var.i(context);
                    Object objP5 = b33Var.P();
                    if (zI3 || objP5 == obj) {
                        objP5 = new l(context, (byte) 18);
                        b33Var.k0(objP5);
                    }
                    a52.a(strI6, null, listY3, (f13) objP5, null, false, b33Var, 48, 112);
                    b33Var = b33Var;
                    b33Var.q(false);
                } else if (zk9Var instanceof rk9) {
                    b33Var.b0(1420228865);
                    rk9 rk9Var = (rk9) zk9Var;
                    s62 s62Var = rk9Var.c;
                    int iOrdinal = s62Var.ordinal();
                    String strI7 = un9.i(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? R.string.update_download_failed : R.string.update_failed_gone : R.string.update_failed_space : R.string.update_failed_limit : R.string.update_failed_busy, b33Var);
                    if (s62Var == s62.i0 || s62Var == s62.Z) {
                        b33Var.b0(1078113591);
                        String strI8 = un9.i(R.string.look_ok, b33Var);
                        Object objP6 = b33Var.P();
                        if (objP6 == obj) {
                            objP6 = new f79(b);
                            b33Var.k0(objP6);
                        }
                        listY2 = r55.Y(new d22(strI8, false, false, (f13) objP6, 124));
                        b33Var.q(false);
                    } else {
                        b33Var.b0(1078233964);
                        Object objP7 = b33Var.P();
                        if (objP7 == obj) {
                            objP7 = new f79(b3);
                            b33Var.k0(objP7);
                        }
                        d22 d22Var2 = new d22(strI, false, false, (f13) objP7, 62);
                        String strI9 = un9.i(R.string.update_retry, b33Var);
                        boolean zI4 = b33Var.i(context);
                        Object objP8 = b33Var.P();
                        if (zI4 || objP8 == obj) {
                            objP8 = new l(context, (byte) 19);
                            b33Var.k0(objP8);
                        }
                        listY2 = r55.Z(d22Var2, new d22(strI9, false, false, (f13) objP8, 92));
                        b33Var.q(false);
                    }
                    boolean zI5 = b33Var.i(context);
                    Object objP9 = b33Var.P();
                    if (zI5 || objP9 == obj) {
                        objP9 = new l(context, b4);
                        b33Var.k0(objP9);
                    }
                    s22.a(null, strI7, listY2, (f13) objP9, null, true ^ rk9Var.b, null, b33Var, 6, 80);
                    b33Var.q(false);
                } else {
                    byte b5 = 22;
                    if (zk9Var instanceof uk9) {
                        b33Var.b0(1420270060);
                        String strI10 = un9.i(R.string.update_install_failed, b33Var);
                        uk9 uk9Var = (uk9) zk9Var;
                        switch (uk9Var.c.ordinal()) {
                            case 0:
                                i2 = R.string.update_install_aborted;
                                break;
                            case 1:
                                i2 = R.string.update_install_blocked;
                                break;
                            case 2:
                                i2 = R.string.update_install_storage;
                                break;
                            case 3:
                            case 4:
                                i2 = R.string.update_install_conflict;
                                break;
                            case 5:
                                i2 = R.string.update_install_incompatible;
                                break;
                            case 6:
                                i2 = R.string.update_install_timeout;
                                break;
                            case 7:
                                i2 = R.string.update_install_other;
                                break;
                            default:
                                k91.d();
                                return;
                        }
                        String strI11 = un9.i(i2, b33Var);
                        if (uk9Var.d) {
                            b33Var.b0(1078852972);
                            Object objP10 = b33Var.P();
                            if (objP10 == obj) {
                                objP10 = new f79(b2);
                                b33Var.k0(objP10);
                            }
                            d22 d22Var3 = new d22(strI, false, false, (f13) objP10, 62);
                            String strI12 = un9.i(R.string.update_retry, b33Var);
                            boolean zI6 = b33Var.i(context);
                            Object objP11 = b33Var.P();
                            if (zI6 || objP11 == obj) {
                                objP11 = new l(context, b5);
                                b33Var.k0(objP11);
                            }
                            listY = r55.Z(d22Var3, new d22(strI12, false, false, (f13) objP11, 92));
                            b33Var.q(false);
                        } else {
                            b33Var.b0(1079132375);
                            String strI13 = un9.i(R.string.look_ok, b33Var);
                            Object objP12 = b33Var.P();
                            if (objP12 == obj) {
                                objP12 = new f79((byte) 21);
                                b33Var.k0(objP12);
                            }
                            listY = r55.Y(new d22(strI13, false, false, (f13) objP12, 124));
                            b33Var.q(false);
                        }
                        boolean zI7 = b33Var.i(context);
                        Object objP13 = b33Var.P();
                        if (zI7 || objP13 == obj) {
                            objP13 = new l(context, (byte) 23);
                            b33Var.k0(objP13);
                        }
                        s22.a(strI10, strI11, listY, (f13) objP13, null, !uk9Var.b, null, b33Var, 0, 80);
                        b33Var.q(false);
                    } else {
                        if (!(zk9Var instanceof vk9)) {
                            throw yf9.c(b33Var, 1420188150, false);
                        }
                        b33Var.b0(1420293203);
                        String strI14 = un9.i(R.string.update_invalid_title, b33Var);
                        String strI15 = un9.i(R.string.update_invalid_text, b33Var);
                        String strI16 = un9.i(R.string.look_ok, b33Var);
                        Object objP14 = b33Var.P();
                        if (objP14 == obj) {
                            objP14 = new f79(b5);
                            b33Var.k0(objP14);
                        }
                        List listY4 = r55.Y(new d22(strI16, false, false, (f13) objP14, 124));
                        boolean zI8 = b33Var.i(context);
                        Object objP15 = b33Var.P();
                        if (zI8 || objP15 == obj) {
                            objP15 = new l(context, (byte) 24);
                            b33Var.k0(objP15);
                        }
                        s22.a(strI14, strI15, listY4, (f13) objP15, null, true ^ ((vk9) zk9Var).b, null, b33Var, 0, 80);
                        b33Var.q(false);
                    }
                }
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new mh8(i, b);
        }
    }

    public static final void d(ne9 ne9Var, le9 le9Var, Object obj, Object obj2, hq2 hq2Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(867041821);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(ne9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(le9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? b33Var.g(obj) : b33Var.i(obj) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? b33Var.g(obj2) : b33Var.i(obj2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? b33Var.g(hq2Var) : b33Var.i(hq2Var) ? 16384 : 8192;
        }
        if (!b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            b33Var.V();
        } else if (ne9Var.h()) {
            le9Var.g(obj, obj2, hq2Var);
        } else {
            le9Var.h(obj2, hq2Var, null, null);
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new sb(ne9Var, le9Var, obj, obj2, hq2Var, i, (byte) 11);
        }
    }

    public static final void e(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(434196415);
        if (b33Var.S(i & 1, i != 0)) {
            Context context = (Context) b33Var.k(ch.b);
            String strI = un9.i(((Boolean) m52.n(ek9.e, b33Var).getValue()).booleanValue() ? R.string.update_checking : R.string.update_check, b33Var);
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(null, "update");
            boolean zI = b33Var.i(context);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (zI || objP == obj) {
                objP = new l(context, (byte) 15);
                b33Var.k0(objP);
            }
            am7.i(strI, null, hl3VarF, false, (f13) objP, null, null, null, 0, 0, 0L, false, null, b33Var, 0, 0, 65514);
            aj0 aj0Var = y76.D(context).e;
            du6 du6Var = pk9.a;
            hl3 hl3VarF2 = wl1.f(null, "bell");
            boolean zI2 = b33Var.i(context);
            Object objP2 = b33Var.P();
            if (zI2 || objP2 == obj) {
                objP2 = new o40(context, (byte) 9);
                b33Var.k0(objP2);
            }
            am7.m(aj0Var, du6Var, R.string.update_notify, null, hl3VarF2, false, false, null, false, (h13) objP2, b33Var, 0, 4072);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new mh8(i, (byte) 14);
        }
    }

    public static final w24 f(x34 x34Var, String... strArr) {
        w24 w24Var;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Object obj = x34Var.get(strArr[i]);
            w24Var = obj instanceof w24 ? (w24) obj : null;
            if (w24Var != null) {
                break;
            }
            i++;
        }
        return w24Var == null ? new w24(ge2.X) : w24Var;
    }

    public static final LinkedHashMap g(ArrayList arrayList) {
        String str = v86.Y;
        v86 v86VarX = r24.x("/");
        g76[] g76VarArr = {new g76(v86VarX, new y5a(v86VarX, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(r65.g0(1));
        q65.k0(linkedHashMap, g76VarArr);
        for (y5a y5aVar : i81.k1(arrayList, new sp7((byte) 25))) {
            if (((y5a) linkedHashMap.put(y5aVar.a, y5aVar)) == null) {
                while (true) {
                    v86 v86Var = y5aVar.a;
                    v86 v86VarC = v86Var.c();
                    if (v86VarC != null) {
                        y5a y5aVar2 = (y5a) linkedHashMap.get(v86VarC);
                        if (y5aVar2 != null) {
                            y5aVar2.q.add(v86Var);
                            break;
                        }
                        y5a y5aVar3 = new y5a(v86VarC, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                        linkedHashMap.put(v86VarC, y5aVar3);
                        y5aVar3.q.add(v86Var);
                        y5aVar = y5aVar3;
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static void h() {
        d6.w("Not in application's main thread", p());
    }

    public static String i(long j) {
        long j2 = j / 1000;
        if (j2 < 0) {
            j2 = 0;
        }
        return (j2 / 60) + ":" + rp8.k0(String.valueOf(j2 % 60), 2, '0');
    }

    public static final String j(c44 c44Var) {
        if (c44Var instanceof u34) {
            return null;
        }
        String strA = c44Var.a();
        if (strA.length() > 0) {
            return strA;
        }
        return null;
    }

    public static final he9 k(oe9 oe9Var, bh9 bh9Var, String str, lf1 lf1Var, int i, int i2) {
        ge9 ge9Var;
        if ((i2 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean zG = ((b33) lf1Var).g(oe9Var);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (zG || objP == zh0Var) {
            objP = new he9(oe9Var, bh9Var, str);
            b33Var.k0(objP);
        }
        he9 he9Var = (he9) objP;
        boolean zG2 = b33Var.g(oe9Var) | b33Var.i(he9Var);
        Object objP2 = b33Var.P();
        if (zG2 || objP2 == zh0Var) {
            objP2 = new rm8((Object) oe9Var, (Object) he9Var, (byte) 20);
            b33Var.k0(objP2);
        }
        mj7.R(he9Var, (h13) objP2, b33Var);
        if (oe9Var.h() && (ge9Var = (ge9) he9Var.b.getValue()) != null) {
            oe9 oe9Var2 = he9Var.c;
            ge9Var.X.g(ge9Var.Z.b(oe9Var2.f().b()), ge9Var.Z.b(oe9Var2.f().d()), (hq2) ge9Var.Y.b(oe9Var2.f()));
        }
        return he9Var;
    }

    public static final le9 l(ne9 ne9Var, Object obj, Object obj2, hq2 hq2Var, bh9 bh9Var, lf1 lf1Var, int i) {
        Object obj3;
        Object obj4;
        int i2 = i & 14;
        int i3 = i2 ^ 6;
        boolean z = true;
        boolean z2 = (i3 > 4 && ((b33) lf1Var).g(ne9Var)) || (i & 6) == 4;
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (z2 || objP == zh0Var) {
            z88 z88VarC = ww6.c();
            h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
            z88 z88VarG = ww6.g(z88VarC);
            try {
                obj3 = obj2;
                wo woVar = (wo) bh9Var.a.b(obj3);
                woVar.d();
                obj4 = obj;
                le9 le9Var = new le9(ne9Var, obj4, woVar, bh9Var);
                ww6.v(z88VarC, z88VarG, h13VarE);
                b33Var.k0(le9Var);
                objP = le9Var;
            } catch (Throwable th) {
                ww6.v(z88VarC, z88VarG, h13VarE);
                throw th;
            }
        } else {
            obj4 = obj;
            obj3 = obj2;
        }
        le9 le9Var2 = (le9) objP;
        int i4 = (i >> 3) & 8;
        int i5 = i << 3;
        d(ne9Var, le9Var2, obj4, obj3, hq2Var, b33Var, i2 | (i4 << 6) | (i5 & 896) | (i4 << 9) | (i5 & 7168) | (57344 & i5));
        if ((i3 <= 4 || !b33Var.g(ne9Var)) && (i & 6) != 4) {
            z = false;
        }
        boolean zG = b33Var.g(le9Var2) | z;
        Object objP2 = b33Var.P();
        if (zG || objP2 == zh0Var) {
            objP2 = new rm8((Object) ne9Var, (Object) le9Var2, (byte) 18);
            b33Var.k0(objP2);
        }
        mj7.R(le9Var2, (h13) objP2, b33Var);
        return le9Var2;
    }

    public static final h34 m(x34 x34Var, String... strArr) {
        h34 h34Var;
        int length = strArr.length;
        int i = 0;
        while (true) {
            h34Var = null;
            if (i < length) {
                h34 h34Var2 = (h34) x34Var.get(strArr[i]);
                if (h34Var2 != null && !(h34Var2 instanceof u34)) {
                    h34Var = h34Var2;
                }
                if (h34Var != null) {
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return h34Var;
    }

    public static final String n(int i) {
        y76.q(16);
        String string = Integer.toString(i, 16);
        string.getClass();
        return "0x".concat(string);
    }

    public static final boolean o(int i, KeyEvent keyEvent) {
        return ((int) (i52.y(keyEvent) >> 32)) == i;
    }

    public static boolean p() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static final String q(x34 x34Var, String... strArr) {
        for (String str : strArr) {
            Object obj = (h34) x34Var.get(str);
            if (obj instanceof c44) {
                String strJ = j((c44) obj);
                if (strJ != null) {
                    return strJ;
                }
            } else if (obj instanceof w24) {
                ArrayList arrayList = new ArrayList();
                for (h34 h34Var : (Iterable) obj) {
                    String strJ2 = h34Var instanceof c44 ? j((c44) h34Var) : h34Var instanceof x34 ? z((x34) h34Var, "name", "title") : null;
                    if (strJ2 != null) {
                        arrayList.add(strJ2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    return i81.Q0(arrayList, ", ", null, null, null, 62);
                }
            } else {
                continue;
            }
        }
        return null;
    }

    public static final Long r(x34 x34Var, String... strArr) {
        Long lValueOf;
        Long lValueOf2;
        int length = strArr.length;
        int i = 0;
        while (true) {
            lValueOf = null;
            if (i >= length) {
                break;
            }
            Object obj = x34Var.get(strArr[i]);
            c44 c44Var = obj instanceof c44 ? (c44) obj : null;
            if (c44Var != null) {
                try {
                    lValueOf2 = Long.valueOf(i34.h(c44Var));
                } catch (f34 unused) {
                    lValueOf2 = null;
                }
                if (lValueOf2 == null) {
                    Double D = yp8.D(c44Var.a());
                    if (D != null) {
                        lValueOf = Long.valueOf((long) D.doubleValue());
                    }
                } else {
                    lValueOf = lValueOf2;
                }
            }
            if (lValueOf != null) {
                break;
            }
            i++;
        }
        return lValueOf;
    }

    public static final z5a s(v86 v86Var, ap2 ap2Var, h13 h13Var) {
        Throwable th;
        Throwable th2;
        Throwable th3;
        int iL;
        ap2Var.getClass();
        l44 l44VarH = ap2Var.H(v86Var);
        try {
            long size = l44VarH.size();
            long j = size - 22;
            if (j < 0) {
                throw new IOException("not a zip: size=" + l44VarH.size());
            }
            long jMax = Math.max(size - 65558, 0L);
            do {
                a77 a77Var = new a77(l44VarH.d(j));
                try {
                    if (a77Var.l() == 101010256) {
                        int iS = a77Var.s() & 65535;
                        int iS2 = a77Var.s() & 65535;
                        long jS = a77Var.s() & 65535;
                        if (jS != (a77Var.s() & 65535) || iS != 0 || iS2 != 0) {
                            throw new IOException("unsupported zip: spanned");
                        }
                        a77Var.skip(4L);
                        int iS3 = a77Var.s() & 65535;
                        ge0 ge0Var = new ge0(jS, 4294967295L & a77Var.l(), iS3);
                        a77Var.w(iS3);
                        a77Var.close();
                        long j2 = j - 20;
                        if (j2 > 0) {
                            a77Var = new a77(l44VarH.d(j2));
                            try {
                                if (a77Var.l() == 117853008) {
                                    int iL2 = a77Var.l();
                                    long jP = a77Var.p();
                                    if (a77Var.l() != 1 || iL2 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    a77Var = new a77(l44VarH.d(jP));
                                    try {
                                        iL = a77Var.l();
                                    } catch (Throwable th4) {
                                        try {
                                        } catch (Throwable th5) {
                                            x32.e(th4, th5);
                                        }
                                        th3 = th4;
                                    }
                                    if (iL != 101075792) {
                                        throw new IOException("bad zip: expected " + n(101075792) + " but was " + n(iL));
                                    }
                                    a77Var.skip(12L);
                                    int iL3 = a77Var.l();
                                    int iL4 = a77Var.l();
                                    long jP2 = a77Var.p();
                                    if (jP2 != a77Var.p() || iL3 != 0 || iL4 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    a77Var.skip(8L);
                                    try {
                                        th3 = null;
                                    } catch (Throwable th6) {
                                        th3 = th6;
                                    }
                                    ge0Var = new ge0(jP2, a77Var.p(), iS3);
                                    if (th3 != null) {
                                        throw th3;
                                    }
                                }
                                try {
                                    th2 = null;
                                } catch (Throwable th7) {
                                    th2 = th7;
                                }
                            } catch (Throwable th8) {
                                try {
                                } catch (Throwable th9) {
                                    x32.e(th8, th9);
                                }
                                th2 = th8;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        a77Var = new a77(l44VarH.d(ge0Var.b));
                        try {
                            long j3 = ge0Var.a;
                            for (long j4 = 0; j4 < j3; j4++) {
                                y5a y5aVarU = u(a77Var);
                                if (y5aVarU.h >= ge0Var.b) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                if (((Boolean) h13Var.b(y5aVarU)).booleanValue()) {
                                    arrayList.add(y5aVarU);
                                }
                            }
                            try {
                                th = null;
                            } catch (Throwable th10) {
                                th = th10;
                            }
                        } catch (Throwable th11) {
                            try {
                            } catch (Throwable th12) {
                                x32.e(th11, th12);
                            }
                            th = th11;
                        }
                        if (th != null) {
                            throw th;
                        }
                        z5a z5aVar = new z5a(v86Var, ap2Var, g(arrayList));
                        try {
                            l44VarH.close();
                        } catch (Throwable unused) {
                        }
                        return z5aVar;
                    }
                    a77Var.close();
                    j--;
                } finally {
                    a77Var.close();
                }
            } while (j >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PendingIntent t(Context context, String str) {
        int i;
        context.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != -1896775292) {
            if (iHashCode != -406870016) {
                i = (iHashCode == 1136280664 && str.equals("com.auvalys.music.widget.PLAY_PAUSE")) ? 7101 : 7104;
            } else if (str.equals("com.auvalys.music.widget.NEXT")) {
                i = 7102;
            }
        } else if (str.equals("com.auvalys.music.widget.PREVIOUS")) {
            i = 7103;
        }
        Intent action = new Intent(context, (Class<?>) WidgetControlReceiver.class).setAction(str);
        action.getClass();
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i, action, 201326592);
        broadcast.getClass();
        return broadcast;
    }

    public static final y5a u(final a77 a77Var) throws IOException {
        int iL = a77Var.l();
        if (iL != 33639248) {
            throw new IOException("bad zip: expected " + n(33639248) + " but was " + n(iL));
        }
        a77Var.skip(4L);
        short s = a77Var.s();
        int i = s & 65535;
        if ((s & 1) != 0) {
            ju1.q("unsupported zip: general purpose bit flag=".concat(n(i)));
            return null;
        }
        int iS = a77Var.s() & 65535;
        int iS2 = a77Var.s() & 65535;
        int iS3 = a77Var.s() & 65535;
        long jL = a77Var.l() & 4294967295L;
        final zc7 zc7Var = new zc7();
        zc7Var.X = a77Var.l() & 4294967295L;
        final zc7 zc7Var2 = new zc7();
        zc7Var2.X = a77Var.l() & 4294967295L;
        int iS4 = a77Var.s() & 65535;
        int iS5 = a77Var.s() & 65535;
        int iS6 = a77Var.s() & 65535;
        a77Var.skip(8L);
        final zc7 zc7Var3 = new zc7();
        zc7Var3.X = a77Var.l() & 4294967295L;
        String strW = a77Var.w(iS4);
        if (rp8.S(strW, (char) 0)) {
            ju1.q("bad zip: filename contains 0x00");
            return null;
        }
        long j = zc7Var2.X == 4294967295L ? 8L : 0L;
        if (zc7Var.X == 4294967295L) {
            j += 8;
        }
        if (zc7Var3.X == 4294967295L) {
            j += 8;
        }
        final long j2 = j;
        final ad7 ad7Var = new ad7();
        final ad7 ad7Var2 = new ad7();
        final ad7 ad7Var3 = new ad7();
        final vc7 vc7Var = new vc7();
        v(a77Var, iS5, new v13() { // from class: a6a
            @Override // defpackage.v13
            public final Object l(Object obj, Object obj2) throws IOException {
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                a77 a77Var2 = a77Var;
                if (iIntValue == 1) {
                    vc7 vc7Var2 = vc7Var;
                    if (vc7Var2.X) {
                        ju1.q("bad zip: zip64 extra repeated");
                        return null;
                    }
                    vc7Var2.X = true;
                    if (jLongValue < j2) {
                        ju1.q("bad zip: zip64 extra too short");
                        return null;
                    }
                    zc7 zc7Var4 = zc7Var2;
                    long jP = zc7Var4.X;
                    if (jP == 4294967295L) {
                        jP = a77Var2.p();
                    }
                    zc7Var4.X = jP;
                    zc7 zc7Var5 = zc7Var;
                    zc7Var5.X = zc7Var5.X == 4294967295L ? a77Var2.p() : 0L;
                    zc7 zc7Var6 = zc7Var3;
                    zc7Var6.X = zc7Var6.X == 4294967295L ? a77Var2.p() : 0L;
                } else if (iIntValue == 10) {
                    if (jLongValue < 4) {
                        ju1.q("bad zip: NTFS extra too short");
                        return null;
                    }
                    a77Var2.skip(4L);
                    kl8.v(a77Var2, (int) (jLongValue - 4), new b6a(ad7Var, a77Var2, ad7Var2, ad7Var3));
                }
                return dj9.a;
            }
        });
        if (j2 > 0 && !vc7Var.X) {
            ju1.q("bad zip: zip64 extra required but absent");
            return null;
        }
        String strW2 = a77Var.w(iS6);
        String str = v86.Y;
        return new y5a(r24.x("/").e(strW), zp8.F(strW, "/", false), strW2, jL, zc7Var.X, zc7Var2.X, iS, zc7Var3.X, iS3, iS2, (Long) ad7Var.X, (Long) ad7Var2.X, (Long) ad7Var3.X, 57344);
    }

    public static final void v(a77 a77Var, int i, v13 v13Var) throws IOException {
        tf0 tf0Var = a77Var.Y;
        long j = i;
        while (j != 0) {
            if (j < 4) {
                ju1.q("bad zip: truncated header in extra field");
                return;
            }
            int iS = a77Var.s() & 65535;
            long jS = a77Var.s() & 65535;
            long j2 = j - 4;
            if (j2 < jS) {
                ju1.q("bad zip: truncated value in extra field");
                return;
            }
            a77Var.v0(jS);
            long j3 = tf0Var.Y;
            v13Var.l(Integer.valueOf(iS), Long.valueOf(jS));
            long j4 = (tf0Var.Y + jS) - j3;
            if (j4 < 0) {
                ju1.q(u06.k(iS, "unsupported zip: too many bytes processed for "));
                return;
            } else {
                if (j4 > 0) {
                    tf0Var.skip(j4);
                }
                j = j2 - jS;
            }
        }
    }

    public static final y5a w(a77 a77Var, y5a y5aVar) throws IOException {
        int iL = a77Var.l();
        if (iL != 67324752) {
            throw new IOException("bad zip: expected " + n(67324752) + " but was " + n(iL));
        }
        a77Var.skip(2L);
        short s = a77Var.s();
        int i = s & 65535;
        if ((s & 1) != 0) {
            ju1.q("unsupported zip: general purpose bit flag=".concat(n(i)));
            return null;
        }
        a77Var.skip(18L);
        int iS = a77Var.s() & 65535;
        a77Var.skip(a77Var.s() & 65535);
        if (y5aVar == null) {
            a77Var.skip(iS);
            return null;
        }
        ad7 ad7Var = new ad7();
        ad7 ad7Var2 = new ad7();
        ad7 ad7Var3 = new ad7();
        v(a77Var, iS, new b6a(a77Var, ad7Var, ad7Var2, ad7Var3));
        return new y5a(y5aVar.a, y5aVar.b, y5aVar.c, y5aVar.d, y5aVar.e, y5aVar.f, y5aVar.g, y5aVar.h, y5aVar.i, y5aVar.j, y5aVar.k, y5aVar.l, y5aVar.m, (Integer) ad7Var.X, (Integer) ad7Var2.X, (Integer) ad7Var3.X);
    }

    public static void x(Runnable runnable) {
        if (p()) {
            runnable.run();
        } else {
            d6.w("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(runnable));
        }
    }

    public static void y(yf2 yf2Var, int[] iArr) {
        int[][] iArrW = tt3.w(2, 3);
        int iC = yf2Var.c(w48.j, 8);
        int i = iC / 5;
        iArrW[0][2] = i;
        iArrW[1][2] = iC - (i * 5);
        for (int i2 = 0; i2 < 2; i2++) {
            iArrW[i2][0] = yf2Var.c(w48.t, 8);
            iArrW[i2][1] = yf2Var.c(w48.v, 8);
        }
        for (int i3 = 0; i3 < 2; i3++) {
            int[] iArr2 = iArrW[i3];
            int i4 = (iArr2[2] * 3) + iArr2[0];
            iArr2[0] = i4;
            short[] sArr = w48.i;
            short s = sArr[i4];
            iArr[i3] = sd0.g0(s, sd0.j0(sArr[i4 + 1] - s, 6554), (iArrW[i3][1] * 2) + 1);
        }
        iArr[0] = iArr[0] - iArr[1];
    }

    public static final String z(x34 x34Var, String... strArr) {
        String str;
        String strJ;
        String string;
        int length = strArr.length;
        int i = 0;
        while (true) {
            str = null;
            if (i >= length) {
                break;
            }
            Object obj = x34Var.get(strArr[i]);
            c44 c44Var = obj instanceof c44 ? (c44) obj : null;
            if (c44Var != null && (strJ = j(c44Var)) != null && (string = rp8.D0(strJ).toString()) != null && string.length() > 0) {
                str = string;
            }
            if (str != null) {
                break;
            }
            i++;
        }
        return str;
    }
}
