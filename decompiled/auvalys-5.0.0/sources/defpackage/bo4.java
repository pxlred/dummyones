package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.lockscreen.LockScreenActivity;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bo4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ bo4(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        Float f;
        byte b = 8;
        byte b2 = 17;
        byte b3 = 2;
        byte b4 = 1;
        switch (this.X) {
            case 0:
                ((Integer) obj2).getClass();
                ((j) this.Z).a((wp7) this.Y, (lf1) obj, o42.t0(9));
                return dj9.a;
            case 1:
                ((Integer) obj2).getClass();
                ((j) this.Z).a((wp7) this.Y, (lf1) obj, o42.t0(9));
                return dj9.a;
            case 2:
                ((Integer) obj2).getClass();
                ((j) this.Z).a((wp7) this.Y, (lf1) obj, o42.t0(9));
                return dj9.a;
            case 3:
                ((Integer) obj2).getClass();
                k02.h((js4) this.Z, (f13) this.Y, (lf1) obj, o42.t0(57));
                return dj9.a;
            case 4:
                ((Integer) obj2).getClass();
                ((j) this.Z).a((wp7) this.Y, (lf1) obj, o42.t0(9));
                return dj9.a;
            case 5:
                ((Integer) obj2).getClass();
                ((j) this.Z).a((wp7) this.Y, (lf1) obj, o42.t0(9));
                return dj9.a;
            case 6:
                ((Integer) obj2).getClass();
                ((j) this.Z).a((wp7) this.Y, (lf1) obj, o42.t0(9));
                return dj9.a;
            case 7:
                ((Integer) obj2).getClass();
                kz7.u((pb6) this.Z, (f13) this.Y, (lf1) obj, o42.t0(1));
                return dj9.a;
            case 8:
                th6 th6Var = (th6) this.Z;
                LockScreenActivity lockScreenActivity = (LockScreenActivity) this.Y;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = LockScreenActivity.A0;
                zh0 zh0Var = kf1.a;
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zI = b33Var.i(lockScreenActivity);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        de deVar = new de(0, lockScreenActivity, LockScreenActivity.class, "unlock", "unlock()V", 0, (byte) 13);
                        b33Var.k0(deVar);
                        objP = deVar;
                    }
                    f13 f13Var = (f13) ((h23) objP);
                    boolean zI2 = b33Var.i(lockScreenActivity);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        de deVar2 = new de(0, lockScreenActivity, LockScreenActivity.class, "finish", "finish()V", 0, (byte) 14);
                        b33Var.k0(deVar2);
                        objP2 = deVar2;
                    }
                    tt3.B(th6Var, f13Var, (f13) ((h23) objP2), b33Var, 8);
                } else {
                    b33Var.V();
                }
                return dj9.a;
            case 9:
                vn6 vn6Var = (vn6) this.Z;
                zq5 zq5Var = (zq5) this.Y;
                rn6 rn6Var = (rn6) obj;
                ((Float) obj2).getClass();
                rn6Var.getClass();
                zq5Var.setValue(Float.valueOf(v62.A(Float.intBitsToFloat((int) (rn6Var.c >> 32)) / ((int) (((cu8) vn6Var).C0 >> 32)), 0.0f, 1.0f)));
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj2).getClass();
                rr5.r((rc8) this.Z, (ll5) this.Y, (lf1) obj, o42.t0(9));
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                v05 v05Var = (v05) this.Z;
                u45 u45Var = (u45) this.Y;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    boolean zG = b33Var2.g(v05Var) | b33Var2.g(u45Var);
                    Object objP3 = b33Var2.P();
                    if (zG || objP3 == kf1.a) {
                        objP3 = new p05(b3, v05Var, u45Var);
                        b33Var2.k0(objP3);
                    }
                    eh9.l((f13) objP3, null, false, null, null, null, null, s38.d, b33Var2, 805306368, 510);
                } else {
                    b33Var2.V();
                }
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Integer) obj2).getClass();
                rr5.m((v05) this.Z, (rc8) this.Y, (lf1) obj, o42.t0(65));
                return dj9.a;
            case 13:
                ((Integer) obj2).getClass();
                y12.c((rc8) this.Z, (f13) this.Y, (lf1) obj, o42.t0(57));
                return dj9.a;
            case 14:
                ((Integer) obj2).getClass();
                y12.s((k67) this.Z, (f13) this.Y, (lf1) obj, o42.t0(1));
                return dj9.a;
            case 15:
                ((Integer) obj2).getClass();
                y12.r((fc5) this.Z, (f13) this.Y, (lf1) obj, o42.t0(49));
                return dj9.a;
            case 16:
                ce1 ce1Var = (ce1) this.Z;
                la1 la1Var = (la1) this.Y;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ce1Var.d(la1Var, b33Var3, 0);
                } else {
                    b33Var3.V();
                }
                return dj9.a;
            case 17:
                HashMap map = (HashMap) this.Z;
                HashMap map2 = (HashMap) this.Y;
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                Object objValueOf = map.get(str);
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(map.size());
                    map.put(str, objValueOf);
                }
                int iIntValue4 = ((Number) objValueOf).intValue();
                Object objValueOf2 = map.get(str2);
                if (objValueOf2 == null) {
                    objValueOf2 = Integer.valueOf(map.size());
                    map.put(str2, objValueOf2);
                }
                Long lValueOf = Long.valueOf((iIntValue4 << 32) | ((Number) objValueOf2).intValue());
                Object obj3 = map2.get(lValueOf);
                if (obj3 == null) {
                    synchronized (uk5.b) {
                        f = uk5.c.f(str, str2);
                    }
                    map2.put(lValueOf, f);
                    obj3 = f;
                }
                return (Float) obj3;
            case 18:
                yv5 yv5Var = (yv5) this.Z;
                vv5 vv5Var = (vv5) this.Y;
                it0 it0Var = (it0) obj;
                v63 v63Var = (v63) obj2;
                p74 p74Var = yv5Var.y0;
                if (p74Var.I()) {
                    yv5Var.T0 = it0Var;
                    yv5Var.S0 = v63Var;
                    ((rg) s74.a(p74Var)).getSnapshotObserver().a.c(yv5Var, yv5.a1, vv5Var);
                    yv5Var.W0 = false;
                } else {
                    yv5Var.W0 = true;
                }
                return dj9.a;
            case 19:
                xc7 xc7Var = (xc7) this.Z;
                c94 c94Var = (c94) this.Y;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                xc7Var.X += c94Var.b.a(fFloatValue - xc7Var.X);
                return dj9.a;
            case 20:
                ((Integer) obj2).getClass();
                ((kb6) this.Z).c((ib6) this.Y, (lf1) obj, o42.t0(49));
                return dj9.a;
            case 21:
                th6 th6Var2 = (th6) this.Z;
                pj8 pj8Var = (pj8) this.Y;
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    Iterator it = yd8.m0.iterator();
                    while (it.hasNext()) {
                        yd8 yd8Var = (yd8) it.next();
                        String strI = un9.i(yd8Var.i0, b33Var4);
                        boolean zI3 = b33Var4.i(th6Var2) | b33Var4.e(yd8Var.ordinal());
                        Object objP4 = b33Var4.P();
                        if (zI3 || objP4 == kf1.a) {
                            objP4 = new sf6(th6Var2, yd8Var, b4);
                            b33Var4.k0(objP4);
                        }
                        qv3.a(strI, (f13) objP4, null, un9.i(yd8Var.j0, b33Var4), Boolean.valueOf(yd8Var == ((yd8) pj8Var.getValue())), false, false, false, 0L, null, null, null, b33Var4, 0, 0, 4068);
                    }
                } else {
                    b33Var4.V();
                }
                return dj9.a;
            case 22:
                bq bqVar = (bq) this.Z;
                fc5 fc5Var = (fc5) this.Y;
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    boolean zM = m52.M(bqVar, fc5Var, b33Var5);
                    ce1 ce1VarY = rw.Y(654572204, new yf0(fc5Var, b2), b33Var5);
                    String strC = m52.C(fc5Var);
                    String strR = m52.r(fc5Var);
                    if (rp8.e0(strR)) {
                        strR = null;
                    }
                    kz7.n(ce1VarY, strC, strR, 0.0f, rw.Y(1241189767, new je(zM, bqVar, fc5Var, b), b33Var5), b33Var5, 24582, 8);
                } else {
                    b33Var5.V();
                }
                return dj9.a;
            case 23:
                ((Integer) obj2).getClass();
                zi6.a((ej6) this.Z, (fc5) this.Y, (lf1) obj, o42.t0(7));
                return dj9.a;
            case 24:
                f13 f13Var2 = (f13) this.Z;
                zq5 zq5Var2 = (zq5) this.Y;
                lf1 lf1Var6 = (lf1) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                b33 b33Var6 = (b33) lf1Var6;
                if (b33Var6.S(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    String str3 = (String) zq5Var2.getValue();
                    Object objP5 = b33Var6.P();
                    zh0 zh0Var2 = kf1.a;
                    if (objP5 == zh0Var2) {
                        objP5 = new mq4(zq5Var2, (byte) 21);
                        b33Var6.k0(objP5);
                    }
                    h13 h13Var = (h13) objP5;
                    String strI2 = un9.i(R.string.playlists_name, b33Var6);
                    boolean zG2 = b33Var6.g(f13Var2);
                    Object objP6 = b33Var6.P();
                    if (zG2 || objP6 == zh0Var2) {
                        objP6 = new u50(f13Var2, b2);
                        b33Var6.k0(objP6);
                    }
                    v62.m(str3, h13Var, strI2, (f13) objP6, b33Var6, 48);
                } else {
                    b33Var6.V();
                }
                return dj9.a;
            case 25:
                ((Integer) obj2).getClass();
                ((j) this.Z).a((wp7) this.Y, (lf1) obj, o42.t0(9));
                return dj9.a;
            case 26:
                ((Integer) obj2).getClass();
                ((j) this.Z).a((wp7) this.Y, (lf1) obj, o42.t0(9));
                return dj9.a;
            case 27:
                ((Integer) obj2).getClass();
                ((j) this.Z).a((wp7) this.Y, (lf1) obj, o42.t0(9));
                return dj9.a;
            case 28:
                ((Integer) obj2).getClass();
                ((j) this.Z).a((wp7) this.Y, (lf1) obj, o42.t0(9));
                return dj9.a;
            default:
                ((Integer) obj2).getClass();
                ((j) this.Z).a((wp7) this.Y, (lf1) obj, o42.t0(9));
                return dj9.a;
        }
    }

    public /* synthetic */ bo4(Object obj, Object obj2, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }
}
