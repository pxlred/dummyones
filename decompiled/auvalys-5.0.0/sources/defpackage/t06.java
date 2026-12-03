package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t06 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ List Y;
    public final /* synthetic */ wp7 Z;
    public final /* synthetic */ ArrayList h0;
    public final /* synthetic */ Context i0;
    public final /* synthetic */ String j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;

    public /* synthetic */ t06(List list, wp7 wp7Var, pk6 pk6Var, String str, String str2, Context context, ArrayList arrayList, zq5 zq5Var, bq bqVar, j06 j06Var, nj6 nj6Var, ku7 ku7Var) {
        this.Y = list;
        this.Z = wp7Var;
        this.k0 = pk6Var;
        this.j0 = str;
        this.l0 = str2;
        this.i0 = context;
        this.h0 = arrayList;
        this.m0 = zq5Var;
        this.n0 = bqVar;
        this.o0 = j06Var;
        this.p0 = nj6Var;
        this.q0 = ku7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        th6 th6Var;
        boolean z;
        List list;
        String strQ0;
        String strConcat;
        ce1 ce1Var;
        String str;
        List list2;
        e99 e99VarJ0;
        String str2;
        String str3;
        Object obj3;
        ce1 ce1Var2;
        String strConcat2;
        ce1 ce1Var3;
        Object obj4;
        Object obj5;
        String str4;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str5 = "0:00";
        Object obj6 = kf1.a;
        Object obj7 = this.q0;
        Object obj8 = this.p0;
        Object obj9 = this.o0;
        Object obj10 = this.n0;
        Object obj11 = this.m0;
        Object obj12 = this.l0;
        Object obj13 = this.k0;
        switch (b) {
            case 0:
                byte b2 = 1;
                wp7 wp7Var = this.Z;
                th6 th6Var2 = wp7Var.b;
                pk6 pk6Var = (pk6) obj13;
                String str6 = (String) obj12;
                pj8 pj8Var = (pj8) obj11;
                bq bqVar = (bq) obj10;
                j06 j06Var = (j06) obj9;
                nj6 nj6Var = (nj6) obj8;
                ku7 ku7Var = (ku7) obj7;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    List list3 = this.Y;
                    boolean zG = b33Var.g(list3);
                    Object objP = b33Var.P();
                    Object obj14 = objP;
                    if (zG || objP == obj6) {
                        HashSet hashSet = new HashSet();
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            hashSet.add(((rk4) it.next()).b.a);
                        }
                        b33Var.k0(hashSet);
                        obj14 = hashSet;
                    }
                    HashSet hashSet2 = (HashSet) obj14;
                    th6Var2.getClass();
                    hashSet2.getClass();
                    fc5 fc5VarC = th6Var2.c();
                    if (fc5VarC == null || (str2 = fc5VarC.a) == null) {
                        th6Var = th6Var2;
                        z = false;
                    } else {
                        boolean zContains = hashSet2.contains(str2);
                        th6Var = th6Var2;
                        z = zContains;
                    }
                    Object objP2 = b33Var.P();
                    if (objP2 == obj6) {
                        objP2 = mj7.s0(b33Var);
                        b33Var.k0(objP2);
                    }
                    im1 im1Var = (im1) objP2;
                    boolean zG2 = b33Var.g(list3);
                    Object objP3 = b33Var.P();
                    if (zG2 || objP3 == obj6) {
                        Iterator it2 = list3.iterator();
                        long jIntValue = 0;
                        while (it2.hasNext()) {
                            jIntValue += ((rk4) it2.next()).b.g != null ? r7.intValue() : 0;
                            list3 = list3;
                        }
                        list = list3;
                        objP3 = Long.valueOf(jIntValue);
                        b33Var.k0(objP3);
                    } else {
                        list = list3;
                    }
                    long jLongValue = ((Number) objP3).longValue();
                    if (pk6Var == null || (list2 = pk6Var.a.d) == null || (e99VarJ0 = o42.j0(500, list2)) == null || (strQ0 = o42.q0(e99VarJ0, 1080)) == null) {
                        fk6 fk6Var = (fk6) pj8Var.getValue();
                        strQ0 = fk6Var != null ? fk6Var.d : null;
                    }
                    String str7 = this.j0;
                    th6 th6Var3 = th6Var;
                    String strH = un9.h((zp8.N(str7, "MPSP", false) || str7.equals("SE") || str7.equals("RDPN")) ? R.plurals.library_n_episodes : R.plurals.library_n_songs, list.size(), new Object[]{Integer.valueOf(list.size())}, b33Var);
                    if (jLongValue > 0) {
                        b33Var.b0(-1990975552);
                        String strR = y76.r(jLongValue);
                        if (strR == null) {
                            strR = "0:00";
                        }
                        strConcat = " • ".concat(strR);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(-1590666085);
                        b33Var.q(false);
                        strConcat = "";
                    }
                    String strN = wl1.n(strH, strConcat);
                    boolean z2 = z && th6Var3.e();
                    boolean z3 = !list.isEmpty();
                    fv fvVar = pk6Var != null ? pk6Var.a.c : null;
                    if (fvVar == null) {
                        b33Var.b0(-1590302051);
                        b33Var.q(false);
                        ce1Var = null;
                    } else {
                        b33Var.b0(-1590302050);
                        ce1 ce1VarY = rw.Y(827886947, new aw4(fvVar, wp7Var, b2), b33Var);
                        b33Var.q(false);
                        ce1Var = ce1VarY;
                    }
                    String str8 = pk6Var != null ? pk6Var.b : null;
                    boolean zH = b33Var.h(z) | b33Var.i(wp7Var);
                    Context context = this.i0;
                    boolean zI = zH | b33Var.i(context) | b33Var.i(im1Var);
                    ArrayList arrayList = this.h0;
                    boolean zI2 = zI | b33Var.i(arrayList) | b33Var.g(str6);
                    Object objP4 = b33Var.P();
                    if (zI2 || objP4 == obj6) {
                        Object s71Var = new s71(z, wp7Var, context, im1Var, arrayList, str6, (byte) 1);
                        str = str6;
                        b33Var.k0(s71Var);
                        objP4 = s71Var;
                    } else {
                        str = str6;
                    }
                    String str9 = str;
                    dt1.n(null, str9, strN, z2, z3, (f13) objP4, null, null, strQ0, ce1Var, str8, null, rw.Y(1126269245, new vz3(str7, bqVar, pj8Var, str9, pk6Var, j06Var, context, nj6Var, ku7Var, list), b33Var), null, b33Var, 14155782, 384, 10240);
                    break;
                }
                break;
            default:
                wp7 wp7Var2 = this.Z;
                th6 th6Var4 = wp7Var2.b;
                List list4 = (List) obj13;
                s28 s28Var = (s28) obj12;
                Boolean bool = (Boolean) obj11;
                zq5 zq5Var = (zq5) obj10;
                zq5 zq5Var2 = (zq5) obj9;
                m28 m28Var = (m28) obj8;
                f13 f13Var = (f13) obj7;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    List list5 = this.Y;
                    boolean zG3 = b33Var2.g(list5);
                    Object objP5 = b33Var2.P();
                    if (zG3 || objP5 == obj6) {
                        HashSet hashSet3 = new HashSet();
                        Iterator it3 = list5.iterator();
                        while (it3.hasNext()) {
                            hashSet3.add(((rk4) it3.next()).b.a);
                            str5 = str5;
                        }
                        str3 = str5;
                        b33Var2.k0(hashSet3);
                        obj3 = hashSet3;
                    } else {
                        str3 = "0:00";
                        obj3 = objP5;
                    }
                    HashSet hashSet4 = (HashSet) obj3;
                    th6Var4.getClass();
                    hashSet4.getClass();
                    fc5 fc5VarC2 = th6Var4.c();
                    boolean zContains2 = (fc5VarC2 == null || (str4 = fc5VarC2.a) == null) ? false : hashSet4.contains(str4);
                    Object objP6 = b33Var2.P();
                    if (objP6 == obj6) {
                        objP6 = mj7.s0(b33Var2);
                        b33Var2.k0(objP6);
                    }
                    im1 im1Var2 = (im1) objP6;
                    if (list4.size() >= 4) {
                        b33Var2.b0(-1876500938);
                        ce1 ce1VarY2 = rw.Y(1109879324, new ew(list4, (byte) 5), b33Var2);
                        b33Var2.q(false);
                        ce1Var2 = ce1VarY2;
                    } else {
                        b33Var2.b0(1958097976);
                        b33Var2.q(false);
                        ce1Var2 = null;
                    }
                    String str10 = (String) i81.L0(list4);
                    String strQ02 = str10 != null ? o42.q0(new e99(str10, 544, 544), 1080) : null;
                    String str11 = s28Var.b;
                    long j = s28Var.g;
                    int i = s28Var.f;
                    String strH2 = un9.h(R.plurals.library_n_songs, i, new Object[]{Integer.valueOf(i)}, b33Var2);
                    if (j > 0) {
                        b33Var2.b0(-1876490529);
                        String strR2 = y76.r(j);
                        if (strR2 == null) {
                            strR2 = str3;
                        }
                        strConcat2 = " • ".concat(strR2);
                        b33Var2.q(false);
                    } else {
                        b33Var2.b0(1958366745);
                        b33Var2.q(false);
                        strConcat2 = "";
                    }
                    String strN2 = wl1.n(strH2, strConcat2);
                    boolean z4 = zContains2 && th6Var4.e();
                    ArrayList arrayList2 = this.h0;
                    boolean z5 = !arrayList2.isEmpty();
                    r28 r28Var = s28Var.c;
                    byte b3 = 24;
                    if (r28Var == null) {
                        b33Var2.b0(1958796716);
                        b33Var2.q(false);
                        ce1Var3 = null;
                    } else {
                        b33Var2.b0(1958796717);
                        ce1 ce1VarY3 = rw.Y(1083513708, new hx4(r28Var, bool, zq5Var, b3), b33Var2);
                        b33Var2.q(false);
                        ce1Var3 = ce1VarY3;
                    }
                    boolean zH2 = b33Var2.h(zContains2) | b33Var2.i(wp7Var2);
                    Context context2 = this.i0;
                    boolean zI3 = zH2 | b33Var2.i(context2) | b33Var2.i(im1Var2) | b33Var2.i(arrayList2) | b33Var2.i(s28Var);
                    Object objP7 = b33Var2.P();
                    if (zI3 || objP7 == obj6) {
                        objP7 = new pu(zContains2, wp7Var2, context2, im1Var2, arrayList2, (Object) s28Var, (byte) 7);
                        obj4 = context2;
                        obj5 = arrayList2;
                        b33Var2.k0(objP7);
                    } else {
                        obj5 = arrayList2;
                        obj4 = context2;
                    }
                    f13 f13Var2 = (f13) objP7;
                    boolean zI4 = b33Var2.i(obj4) | b33Var2.i(im1Var2) | b33Var2.i(wp7Var2) | b33Var2.i(obj5) | b33Var2.i(s28Var);
                    Object objP8 = b33Var2.P();
                    if (zI4 || objP8 == obj6) {
                        objP8 = new qh(obj4, (Object) im1Var2, (Object) wp7Var2, obj5, (Object) s28Var, (byte) 25);
                        b33Var2.k0(objP8);
                    }
                    f13 f13Var3 = (f13) objP8;
                    Object objP9 = b33Var2.P();
                    if (objP9 == obj6) {
                        objP9 = new f37(zq5Var2, (byte) 24);
                        b33Var2.k0(objP9);
                    }
                    dt1.n(ce1Var2, str11, strN2, z4, z5, f13Var2, f13Var3, (f13) objP9, strQ02, ce1Var3, null, null, rw.Y(-1634815393, new la4((Object) this.j0, obj5, (Object) m28Var, (Object) f13Var, (byte) 25), b33Var2), null, b33Var2, 12582912, 384, 11264);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ t06(List list, wp7 wp7Var, List list2, s28 s28Var, ArrayList arrayList, Context context, Boolean bool, zq5 zq5Var, zq5 zq5Var2, String str, m28 m28Var, f13 f13Var) {
        this.Y = list;
        this.Z = wp7Var;
        this.k0 = list2;
        this.l0 = s28Var;
        this.h0 = arrayList;
        this.i0 = context;
        this.m0 = bool;
        this.n0 = zq5Var;
        this.o0 = zq5Var2;
        this.j0 = str;
        this.p0 = m28Var;
        this.q0 = f13Var;
    }
}
