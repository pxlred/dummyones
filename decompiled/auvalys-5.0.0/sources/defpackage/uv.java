package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uv {
    public final im1 a;
    public final bq b;
    public final String c;
    public final boolean d;
    public final e86 e;
    public final e86 f;
    public final e86 g;
    public final e86 h;
    public final e86 i;
    public ArrayList j;
    public bj1 k;
    public yi8 l;
    public final y67 m;
    public final y67 n;
    public final y67 o;
    public final y67 p;

    public uv(bq bqVar, im1 im1Var, String str) {
        str.getClass();
        this.a = im1Var;
        this.b = bqVar;
        this.c = str;
        p34 p34Var = xk1.a;
        this.d = zp8.N(str, "local:", false);
        ek1 ek1Var = null;
        this.e = n62.N(null);
        this.f = n62.N(null);
        Boolean bool = Boolean.FALSE;
        this.g = n62.N(bool);
        this.h = n62.N(bool);
        this.i = n62.N(null);
        byte b = 3;
        this.m = s22.p0(new ss2(bqVar.a().n().b(str), new dd(b, ek1Var, (byte) 4), (byte) 1), im1Var, w28.a(), null);
        a76 a76VarE = bqVar.a().E();
        a76VarE.getClass();
        ss2 ss2Var = new ss2(t32.r(a76VarE.a, new String[]{"song"}, new y05(str, (byte) 17)), new dd(b, ek1Var, b), (byte) 1);
        kj8 kj8VarA = w28.a();
        ge2 ge2Var = ge2.X;
        this.n = s22.p0(ss2Var, im1Var, kj8VarA, ge2Var);
        a76 a76VarE2 = bqVar.a().E();
        a76VarE2.getClass();
        this.o = s22.p0(new ss2(t32.r(a76VarE2.a, new String[]{"album"}, new y05(str, (byte) 18)), new dd(b, ek1Var, (byte) 2), (byte) 1), im1Var, w28.a(), ge2Var);
        this.p = s22.p0(a66.t(bqVar), im1Var, w28.a(), s65.d);
        rr5.Y(im1Var, null, null, new lv(this, ek1Var, (byte) 0), 3);
        e();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable a(String str, fk1 fk1Var) {
        mv mvVar;
        if (fk1Var instanceof mv) {
            mvVar = (mv) fk1Var;
            int i = mvVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                mvVar.j0 = i - Integer.MIN_VALUE;
            } else {
                mvVar = new mv(this, fk1Var);
            }
        }
        Object objX0 = mvVar.h0;
        int i2 = mvVar.j0;
        ek1 ek1Var = null;
        try {
            if (i2 == 0) {
                x32.R(objX0);
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                k0 k0Var = new k0(this, str, ek1Var, (byte) 13);
                mvVar.j0 = 1;
                objX0 = rr5.x0(mw1Var, k0Var, mvVar);
                jm1 jm1Var = jm1.X;
                if (objX0 == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(objX0);
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : (Iterable) objX0) {
                if (hashSet.add(((oc9) obj).a)) {
                    arrayList.add(obj);
                }
            }
            this.j = arrayList;
            return arrayList;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w("Auvalys", "artist songs of " + this.c + " failed", e2);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(iv ivVar, fk1 fk1Var) {
        nv nvVar;
        int i;
        m38 m38Var;
        ArrayList arrayList;
        String str;
        int i2;
        iv ivVar2 = ivVar;
        if (fk1Var instanceof nv) {
            nvVar = (nv) fk1Var;
            int i3 = nvVar.n0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nvVar.n0 = i3 - Integer.MIN_VALUE;
            } else {
                nvVar = new nv(this, fk1Var);
            }
        }
        Object obj = nvVar.l0;
        int i4 = nvVar.n0;
        if (i4 == 0) {
            x32.R(obj);
            Iterator it = ivVar2.c.iterator();
            int i5 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (y76.K((m38) it.next())) {
                    i = i5;
                    break;
                }
                i5++;
            }
            if (i >= 0) {
                m38Var = (m38) ivVar2.c.get(i);
                List list = m38Var.b;
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof oc9) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size) {
                            break;
                        }
                        Object obj3 = arrayList.get(i6);
                        i6++;
                        if (((oc9) obj3).e == null) {
                            kj4 kj4Var = m38Var.c;
                            if (kj4Var != null && (str = kj4Var.a) != null) {
                                String str2 = zp8.N(str, "VL", false) ? str : null;
                                if (str2 != null) {
                                    nvVar.h0 = ivVar2;
                                    nvVar.i0 = m38Var;
                                    nvVar.j0 = arrayList;
                                    nvVar.k0 = i;
                                    nvVar.n0 = 1;
                                    Serializable serializableA = a(str2, nvVar);
                                    Serializable serializable = jm1.X;
                                    if (serializableA == serializable) {
                                        return serializable;
                                    }
                                    int i7 = i;
                                    obj = serializableA;
                                    i2 = i7;
                                }
                            }
                        }
                    }
                }
            }
            return ivVar2;
        }
        if (i4 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = nvVar.k0;
        ArrayList arrayList2 = nvVar.j0;
        m38Var = nvVar.i0;
        iv ivVar3 = nvVar.h0;
        x32.R(obj);
        arrayList = arrayList2;
        ivVar2 = ivVar3;
        List<oc9> list2 = (List) obj;
        if (list2 != null && !list2.isEmpty()) {
            int iG0 = r65.g0(j81.r0(list2, 10));
            if (iG0 < 16) {
                iG0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
            for (oc9 oc9Var : list2) {
                linkedHashMap.put(oc9Var.a, oc9Var.e);
            }
            ArrayList arrayList3 = new ArrayList(j81.r0(arrayList, 10));
            int size2 = arrayList.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj4 = arrayList.get(i8);
                i8++;
                oc9 oc9VarB = (oc9) obj4;
                if (oc9VarB.e == null) {
                    oc9VarB = oc9.b(oc9VarB, null, null, (Integer) linkedHashMap.get(oc9VarB.a), null, null, null, null, null, 131055);
                }
                arrayList3.add(oc9VarB);
            }
            ArrayList arrayListU1 = i81.u1(ivVar2.c);
            arrayListU1.set(i2, m38.a(m38Var, arrayList3));
            return iv.a(ivVar2, arrayListU1, false, 507);
        }
        return ivVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(iv ivVar, fk1 fk1Var) {
        ov ovVar;
        if (fk1Var instanceof ov) {
            ovVar = (ov) fk1Var;
            int i = ovVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ovVar.j0 = i - Integer.MIN_VALUE;
            } else {
                ovVar = new ov(this, fk1Var);
            }
        }
        Object obj = ovVar.h0;
        int i2 = ovVar.j0;
        if (i2 == 0) {
            x32.R(obj);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            pv pvVar = new pv(ivVar, this, null);
            ovVar.j0 = 1;
            Object objX0 = rr5.x0(mw1Var, pvVar, ovVar);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    public final void d(Context context, kj4 kj4Var, b66 b66Var, boolean z) {
        kj4Var.getClass();
        b66Var.getClass();
        rr5.Y(this.a, null, null, new qv(context, b66Var, z, this, kj4Var, (ek1) null), 3);
    }

    public final void e() {
        if (this.d) {
            return;
        }
        yi8 yi8Var = this.l;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.g.setValue(Boolean.TRUE);
        this.f.setValue(null);
        this.l = rr5.Y(this.a, null, null, new d7((Object) this, ek1Var, (byte) 4), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(lu luVar, fk1 fk1Var) {
        rv rvVar;
        if (fk1Var instanceof rv) {
            rvVar = (rv) fk1Var;
            int i = rvVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                rvVar.j0 = i - Integer.MIN_VALUE;
            } else {
                rvVar = new rv(this, fk1Var);
            }
        }
        Object obj = rvVar.h0;
        int i2 = rvVar.j0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            m0 m0Var = new m0((Object) this, (Object) luVar, ek1Var, (byte) 7);
            rvVar.j0 = 1;
            Object objX0 = rr5.x0(mw1Var, m0Var, rvVar);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }
}
