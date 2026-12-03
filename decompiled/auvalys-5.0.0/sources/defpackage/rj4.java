package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rj4 {
    public final bq a;
    public final sy5 b;
    public final tc7 c;

    public rj4(bq bqVar) {
        this.a = bqVar;
        ry5 ry5VarA = bqVar.c.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ry5VarA.c(15L, timeUnit);
        ry5VarA.d(20L, timeUnit);
        ry5VarA.a(40L, timeUnit);
        ry5VarA.h = true;
        ry5VarA.i = true;
        this.b = new sy5(ry5VarA);
        this.c = new tc7(bqVar.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0938  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x09e7  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x09ef  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x09f7  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x09ff  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x094b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(qn3 qn3Var, String str, String str2, jr2 jr2Var, zm3 zm3Var, fk1 fk1Var) {
        oj4 oj4Var;
        ad7 ad7Var;
        bn3 bn3Var;
        Object objX0;
        qn3 qn3Var2;
        h13 h13Var;
        x13 x13Var;
        Object obj;
        ad7 ad7Var2;
        String str3;
        boolean z;
        bn3 bn3Var2;
        qn3 qn3Var3;
        ls lsVar;
        uh8 uh8Var;
        Object obj2;
        ad7 ad7Var3;
        qn3 qn3Var4;
        String str4;
        h13 h13Var2;
        x13 x13Var2;
        int iC0;
        Object tg7Var;
        h34 h34VarF;
        bn3 bn3Var3;
        rg8 rg8Var;
        bn3 bn3Var4;
        di8 di8Var;
        jm1 jm1Var;
        Integer num;
        String str5;
        Integer num2;
        String str6;
        String str7;
        qn3 qn3Var5;
        String str8;
        String str9;
        ad7 ad7Var4;
        String str10;
        int i;
        jm1 jm1Var2;
        Integer num3;
        h13 h13Var3;
        py4 py4Var;
        qn3 qn3Var6;
        String str11;
        jm1 jm1Var3;
        h13 h13Var4;
        String str12;
        ad7 ad7Var5;
        String str13;
        oc9[] oc9VarArr;
        int i2;
        String str14;
        int iC02;
        Object tg7Var2;
        h34 h34VarF2;
        String str15;
        Object next;
        String str16;
        h13 h13Var5;
        List list;
        boolean z2;
        qn3 qn3Var7;
        ks ksVar;
        String str17;
        String str18;
        ArrayList arrayListJ0;
        String str19;
        String str20;
        ArrayList arrayList;
        Integer num4;
        Iterator it;
        os3 os3Var;
        rj4 rj4Var = this;
        String str21 = str2;
        h13 h13Var6 = jr2Var;
        if (fk1Var instanceof oj4) {
            oj4Var = (oj4) fk1Var;
            int i3 = oj4Var.w0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                oj4Var.w0 = i3 - Integer.MIN_VALUE;
            } else {
                oj4Var = new oj4(rj4Var, fk1Var);
            }
        }
        oj4 oj4Var2 = oj4Var;
        Object objX02 = oj4Var2.u0;
        int i4 = oj4Var2.w0;
        bn3 bn3Var5 = bn3.Y;
        bn3 bn3Var6 = bn3.X;
        int i5 = 0;
        jm1 jm1Var4 = jm1.X;
        try {
            switch (i4) {
                case 0:
                    x32.R(objX02);
                    h13Var6.b(en3.a);
                    String strA = gh8.a(str);
                    if (strA == null) {
                        throw new cn3(bn3Var6);
                    }
                    ad7Var = new ad7();
                    int iOrdinal = qn3Var.ordinal();
                    if (iOrdinal == 0) {
                        bn3Var = bn3Var5;
                        oj4Var2.h0 = qn3Var;
                        oj4Var2.i0 = str21;
                        oj4Var2.j0 = h13Var6;
                        oj4Var2.k0 = zm3Var;
                        oj4Var2.l0 = ad7Var;
                        oj4Var2.w0 = 1;
                        uh8 uh8VarT = a52.T(strA);
                        if (uh8VarT != null) {
                            objX0 = uh8VarT;
                        } else if (a52.Q(strA)) {
                            px1 px1Var = w32.a;
                            objX0 = rr5.x0(mw1.Z, new as(strA, rj4Var, null, (byte) 14), oj4Var2);
                        } else {
                            objX0 = null;
                        }
                        if (objX0 != jm1Var4) {
                            qn3Var2 = qn3Var;
                            h13Var = jr2Var;
                            x13Var = zm3Var;
                            obj = objX0;
                            ad7Var2 = ad7Var;
                            str3 = str2;
                            uh8Var = (uh8) obj;
                            if (uh8Var != null) {
                                throw new cn3(bn3Var6);
                            }
                            obj2 = "title";
                            String strK = um2.k("https://open.spotify.com/embed/", uh8Var.a.X, "/", uh8Var.b);
                            oj4Var2.h0 = qn3Var2;
                            oj4Var2.i0 = str3;
                            oj4Var2.j0 = h13Var;
                            oj4Var2.k0 = x13Var;
                            oj4Var2.l0 = ad7Var2;
                            oj4Var2.m0 = uh8Var;
                            oj4Var2.w0 = 2;
                            px1 px1Var2 = w32.a;
                            x13 x13Var3 = x13Var;
                            Object objX03 = rr5.x0(mw1.Z, new c7((Object) strK, (Object) rj4Var, (ek1) null, (byte) 23), oj4Var2);
                            if (objX03 != jm1Var4) {
                                ad7 ad7Var6 = ad7Var2;
                                objX02 = objX03;
                                ad7Var3 = ad7Var6;
                                qn3Var4 = qn3Var2;
                                str4 = str3;
                                h13Var2 = h13Var;
                                x13Var2 = x13Var3;
                                String str22 = (String) objX02;
                                str22.getClass();
                                iC0 = rp8.c0(str22, "id=\"__NEXT_DATA__\"", 0, false, 6);
                                if (iC0 >= 0) {
                                    bn3Var3 = bn3Var;
                                    rg8Var = null;
                                    if (rg8Var != null) {
                                        throw new cn3(bn3Var3);
                                    }
                                    ArrayList arrayList2 = rg8Var.c;
                                    String str23 = rg8Var.a;
                                    String str24 = rg8Var.b;
                                    ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
                                    int size = arrayList2.size();
                                    int i6 = 0;
                                    while (i6 < size) {
                                        Object obj3 = arrayList2.get(i6);
                                        int i7 = i6 + 1;
                                        di8 di8Var2 = (di8) obj3;
                                        String str25 = di8Var2.a;
                                        ArrayList arrayList4 = arrayList2;
                                        List list2 = di8Var2.b;
                                        Long l = di8Var2.d;
                                        if (l != null) {
                                            long jLongValue = l.longValue();
                                            i = i7;
                                            jm1Var2 = jm1Var4;
                                            num3 = new Integer((int) (jLongValue / 1000));
                                        } else {
                                            i = i7;
                                            jm1Var2 = jm1Var4;
                                            num3 = null;
                                        }
                                        arrayList3.add(new ow9(str25, list2, num3, null));
                                        i6 = i;
                                        size = size;
                                        jm1Var4 = jm1Var2;
                                        arrayList2 = arrayList4;
                                    }
                                    ArrayList arrayList5 = arrayList2;
                                    jm1Var = jm1Var4;
                                    num = null;
                                    ad7Var3.X = arrayList3;
                                    if (uh8Var.a != ch8.PLAYLIST || arrayList5.size() < 100) {
                                        str5 = str24;
                                        num2 = null;
                                        str6 = null;
                                        str7 = str4;
                                        qn3Var5 = qn3Var4;
                                        str8 = str23;
                                        h13Var3 = h13Var2;
                                        if (!((List) ad7Var3.X).isEmpty()) {
                                        }
                                    } else {
                                        h13Var2.b(new fn3(0, null));
                                        n84 n84Var = new n84(h13Var2, (byte) 1);
                                        oj4Var2.h0 = qn3Var4;
                                        oj4Var2.i0 = str4;
                                        oj4Var2.j0 = h13Var2;
                                        oj4Var2.k0 = null;
                                        oj4Var2.l0 = str23;
                                        oj4Var2.m0 = str24;
                                        oj4Var2.n0 = ad7Var3;
                                        oj4Var2.o0 = null;
                                        oj4Var2.p0 = null;
                                        oj4Var2.q0 = null;
                                        oj4Var2.w0 = 3;
                                        Object objD = x13Var2.d(uh8Var, n84Var, oj4Var2);
                                        if (objD == jm1Var) {
                                            return jm1Var;
                                        }
                                        str9 = str23;
                                        str7 = str4;
                                        qn3Var5 = qn3Var4;
                                        objX02 = objD;
                                        ad7Var4 = ad7Var3;
                                        str10 = str24;
                                        py4Var = (py4) objX02;
                                        if (py4Var != null) {
                                            str5 = str10;
                                            str8 = str9;
                                            str6 = "The embedded browser (Android System WebView) is not available.";
                                            h13Var3 = h13Var2;
                                            num2 = num;
                                            ad7Var3 = ad7Var4;
                                            if (!((List) ad7Var3.X).isEmpty()) {
                                            }
                                        } else {
                                            ArrayList arrayList6 = py4Var.a;
                                            if (arrayList6.size() > ((List) ad7Var4.X).size()) {
                                                ad7Var4.X = arrayList6;
                                            }
                                            Integer num5 = py4Var.b;
                                            str5 = str10;
                                            str8 = str9;
                                            str6 = py4Var.c;
                                            num2 = num5;
                                            ad7Var3 = ad7Var4;
                                            h13Var3 = h13Var2;
                                            if (!((List) ad7Var3.X).isEmpty()) {
                                            }
                                        }
                                    }
                                } else {
                                    int iB0 = rp8.b0(str22, '>', iC0, 4);
                                    int iC03 = rp8.c0(str22, "</script>", iB0, false, 4);
                                    if (iB0 >= 0 && iC03 >= 0) {
                                        try {
                                            tg7Var = bh8.a.d(str22.substring(iB0 + 1, iC03));
                                        } catch (Throwable th) {
                                            tg7Var = new tg7(th);
                                        }
                                        if (tg7Var instanceof tg7) {
                                            tg7Var = null;
                                        }
                                        h34 h34Var = (h34) tg7Var;
                                        if (h34Var != null && (h34VarF = ym8.f(h34Var, "props", "pageProps", "state", "data", "entity")) != null) {
                                            List listR = ym8.r(ym8.f(h34VarF, "trackList"));
                                            ArrayList arrayList7 = new ArrayList();
                                            Iterator it2 = listR.iterator();
                                            int i8 = 0;
                                            while (it2.hasNext()) {
                                                h34 h34Var2 = (h34) it2.next();
                                                String strX = ym8.x(ym8.f(h34Var2, "uri"));
                                                String strX2 = ym8.x(ym8.f(h34Var2, "entityType"));
                                                Iterator it3 = it2;
                                                String strX3 = ym8.x(ym8.f(h34Var2, obj2));
                                                String str26 = (strX3 == null || rp8.e0(strX3)) ? null : strX3;
                                                if (str26 == null || !((strX2 == null || strX2.equals("track")) && (strX == null || zp8.N(strX, "spotify:track:", false)))) {
                                                    bn3Var4 = bn3Var;
                                                    i8++;
                                                    di8Var = null;
                                                } else {
                                                    String strX4 = ym8.x(ym8.f(h34Var2, "subtitle"));
                                                    if (strX4 == null) {
                                                        strX4 = "";
                                                    }
                                                    List listS0 = rp8.R(strX4, ", ", false) ? rp8.s0(strX4, new String[]{", "}, 6) : r55.Y(strX4);
                                                    bn3Var4 = bn3Var;
                                                    ArrayList arrayList8 = new ArrayList(j81.r0(listS0, 10));
                                                    for (Iterator it4 = listS0.iterator(); it4.hasNext(); it4 = it4) {
                                                        arrayList8.add(rp8.D0(zp8.K((String) it4.next(), (char) 160, ' ')).toString());
                                                    }
                                                    ArrayList arrayList9 = new ArrayList();
                                                    int size2 = arrayList8.size();
                                                    int i9 = 0;
                                                    while (i9 < size2) {
                                                        int i10 = size2;
                                                        Object obj4 = arrayList8.get(i9);
                                                        i9++;
                                                        if (((String) obj4).length() > 0) {
                                                            arrayList9.add(obj4);
                                                        }
                                                        size2 = i10;
                                                    }
                                                    Long lU = ym8.u(ym8.f(h34Var2, "duration"));
                                                    di8Var = new di8(str26, arrayList9, null, (lU == null || lU.longValue() <= 0) ? null : lU, strX, null, null);
                                                }
                                                if (di8Var != null) {
                                                    arrayList7.add(di8Var);
                                                }
                                                it2 = it3;
                                                bn3Var = bn3Var4;
                                            }
                                            bn3Var3 = bn3Var;
                                            String strG0 = i52.g0(ym8.f(h34VarF, "coverArt", "sources"));
                                            if (strG0 == null) {
                                                strG0 = i52.g0(ym8.f(h34VarF, "visualIdentity", "image"));
                                            }
                                            String strX5 = ym8.x(ym8.f(h34VarF, "name"));
                                            if (strX5 == null) {
                                                strX5 = ym8.x(ym8.f(h34VarF, obj2));
                                            }
                                            rg8Var = new rg8(i8, strX5, strG0, arrayList7);
                                        }
                                        if (rg8Var != null) {
                                        }
                                    }
                                }
                                String str27 = str19;
                                String str28 = (String) objX02;
                                ps3 ps3VarQ = r55.Q((Collection) ad7Var5.X);
                                ArrayList arrayList10 = new ArrayList();
                                it = ps3VarQ.iterator();
                                while (true) {
                                    os3Var = (os3) it;
                                    if (!os3Var.Z) {
                                    }
                                }
                            }
                        }
                    } else {
                        if (iOrdinal != 1) {
                            k91.d();
                            return null;
                        }
                        ms msVarA = xr.a(strA);
                        if (msVarA == null) {
                            throw new cn3(bn3Var6);
                        }
                        ls lsVar2 = ls.a;
                        String str29 = msVarA.c;
                        z = true;
                        String str30 = msVarA.a.X;
                        String str31 = msVarA.b;
                        bn3Var2 = bn3Var5;
                        StringBuilder sbO = um2.o("https://music.apple.com/", str29, "/", str30, "/");
                        sbO.append(str31);
                        String string = sbO.toString();
                        oj4Var2.h0 = qn3Var;
                        oj4Var2.i0 = str21;
                        oj4Var2.j0 = h13Var6;
                        oj4Var2.k0 = null;
                        oj4Var2.l0 = ad7Var;
                        oj4Var2.m0 = null;
                        oj4Var2.n0 = lsVar2;
                        oj4Var2.w0 = 4;
                        px1 px1Var3 = w32.a;
                        objX02 = rr5.x0(mw1.Z, new c7((Object) string, (Object) rj4Var, (ek1) null, (byte) 23), oj4Var2);
                        if (objX02 != jm1Var4) {
                            qn3Var3 = qn3Var;
                            lsVar = lsVar2;
                            String str32 = (String) objX02;
                            lsVar.getClass();
                            str32.getClass();
                            iC02 = rp8.c0(str32, "id=\"serialized-server-data\"", 0, false, 6);
                            if (iC02 >= 0) {
                                str16 = str21;
                                h13Var5 = h13Var6;
                                qn3Var7 = qn3Var3;
                                ksVar = null;
                                if (ksVar != null) {
                                    throw new cn3(bn3Var2);
                                }
                                String str33 = ksVar.a;
                                String str34 = ksVar.b;
                                ArrayList arrayList11 = ksVar.d;
                                ArrayList arrayList12 = new ArrayList(j81.r0(arrayList11, 10));
                                int size3 = arrayList11.size();
                                int i11 = 0;
                                while (i11 < size3) {
                                    Object obj5 = arrayList11.get(i11);
                                    i11++;
                                    os osVar = (os) obj5;
                                    String str35 = osVar.a;
                                    List list3 = osVar.b;
                                    Long l2 = osVar.d;
                                    arrayList12.add(new ow9(str35, list3, l2 != null ? new Integer((int) (l2.longValue() / 1000)) : null, osVar.c));
                                }
                                ad7Var.X = arrayList12;
                                str7 = str16;
                                h13Var3 = h13Var5;
                                num2 = ksVar.c;
                                str8 = str33;
                                str5 = str34;
                                ad7Var3 = ad7Var;
                                jm1Var = jm1Var4;
                                qn3Var5 = qn3Var7;
                                str6 = null;
                                if (!((List) ad7Var3.X).isEmpty()) {
                                    throw new cn3(bn3.Z);
                                }
                                int size4 = ((List) ad7Var3.X).size();
                                oc9[] oc9VarArr2 = new oc9[size4];
                                String str36 = str7;
                                AtomicInteger atomicInteger = new AtomicInteger(0);
                                AtomicInteger atomicInteger2 = new AtomicInteger(0);
                                h13Var3.b(new dn3(0, 0, size4));
                                int i12 = cx7.a;
                                i5 = 0;
                                String str37 = str6;
                                jm1 jm1Var5 = jm1Var;
                                qn3Var6 = qn3Var5;
                                str11 = str36;
                                rj4Var = this;
                                qj4 qj4Var = new qj4(ad7Var3, new bx7(3), oc9VarArr2, atomicInteger2, h13Var3, atomicInteger, size4, rj4Var, null);
                                oj4Var2.h0 = qn3Var6;
                                oj4Var2.i0 = str11;
                                oj4Var2.j0 = h13Var3;
                                oj4Var2.k0 = null;
                                oj4Var2.l0 = str8;
                                oj4Var2.m0 = str5;
                                oj4Var2.n0 = ad7Var3;
                                oj4Var2.o0 = num2;
                                oj4Var2.p0 = str37;
                                oj4Var2.q0 = oc9VarArr2;
                                oj4Var2.t0 = size4;
                                oj4Var2.w0 = 5;
                                jm1Var3 = jm1Var5;
                                if (r55.G(qj4Var, oj4Var2) == jm1Var3) {
                                    return jm1Var3;
                                }
                                String str38 = str8;
                                h13Var4 = h13Var3;
                                str12 = str38;
                                ad7Var5 = ad7Var3;
                                str13 = str37;
                                oc9VarArr = oc9VarArr2;
                                i2 = size4;
                                str14 = str5;
                                arrayListJ0 = rt.J0(oc9VarArr);
                                if (!arrayListJ0.isEmpty()) {
                                    throw new cn3(bn3.h0);
                                }
                                h13Var4.b(gn3.a);
                                if (str12 != null) {
                                    if (rp8.e0(str12)) {
                                        str12 = null;
                                    }
                                    if (str12 != null) {
                                        str11 = str12;
                                    }
                                }
                                js5 js5Var = js5.D0;
                                bq bqVar = rj4Var.a;
                                String str39 = qn3Var6.X;
                                oj4Var2.h0 = null;
                                oj4Var2.i0 = null;
                                oj4Var2.j0 = null;
                                oj4Var2.k0 = null;
                                oj4Var2.l0 = null;
                                oj4Var2.m0 = null;
                                oj4Var2.n0 = ad7Var5;
                                oj4Var2.o0 = num2;
                                oj4Var2.p0 = str13;
                                oj4Var2.q0 = oc9VarArr;
                                oj4Var2.r0 = arrayListJ0;
                                oj4Var2.s0 = str11;
                                oj4Var2.t0 = i2;
                                oj4Var2.w0 = 6;
                                String str40 = str11;
                                objX02 = js5Var.N(bqVar, str40, str14, arrayListJ0, str39, oj4Var2);
                                str19 = str40;
                                if (objX02 == jm1Var3) {
                                    return jm1Var3;
                                }
                                str20 = str13;
                                arrayList = arrayListJ0;
                                num4 = num2;
                            } else {
                                int iB02 = rp8.b0(str32, '>', iC02, 4);
                                int iC04 = rp8.c0(str32, "</script>", iB02, false, 4);
                                if (iB02 >= 0 && iC04 >= 0) {
                                    try {
                                        tg7Var2 = ls.b.d(str32.substring(iB02 + 1, iC04));
                                    } catch (Throwable th2) {
                                        tg7Var2 = new tg7(th2);
                                    }
                                    if (tg7Var2 instanceof tg7) {
                                        tg7Var2 = null;
                                    }
                                    h34 h34Var3 = (h34) tg7Var2;
                                    if (h34Var3 != null && ((h34VarF2 = ym8.f(h34Var3, "data", 0, "data")) != null || (h34VarF2 = ym8.f(h34Var3, 0, "data")) != null)) {
                                        List<h34> listR2 = ym8.r(ym8.f(h34VarF2, "sections"));
                                        Iterator it5 = listR2.iterator();
                                        while (true) {
                                            str15 = "itemKind";
                                            if (it5.hasNext()) {
                                                next = it5.next();
                                                if (tt3.o0(ym8.x(ym8.f((h34) next, "itemKind")), "containerDetailHeaderLockup")) {
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        h34 h34Var4 = (h34) next;
                                        String str41 = "items";
                                        h34 h34VarF3 = h34Var4 != null ? ym8.f(h34Var4, "items", 0) : null;
                                        String str42 = "subtitleLinks";
                                        List listR3 = ym8.r(ym8.f(h34VarF3, "subtitleLinks"));
                                        ArrayList arrayList13 = new ArrayList();
                                        Iterator it6 = listR3.iterator();
                                        while (it6.hasNext()) {
                                            String str43 = str21;
                                            h13 h13Var7 = h13Var6;
                                            String strX6 = ym8.x(ym8.f((h34) it6.next(), "title"));
                                            if (strX6 != null) {
                                                arrayList13.add(strX6);
                                            }
                                            str21 = str43;
                                            h13Var6 = h13Var7;
                                        }
                                        str16 = str21;
                                        h13Var5 = h13Var6;
                                        ArrayList arrayList14 = new ArrayList();
                                        int size5 = arrayList13.size();
                                        int i13 = 0;
                                        while (i13 < size5) {
                                            int i14 = size5;
                                            Object obj6 = arrayList13.get(i13);
                                            i13++;
                                            if (!rp8.e0((String) obj6)) {
                                                arrayList14.add(obj6);
                                            }
                                            size5 = i14;
                                        }
                                        String strX7 = ym8.x(ym8.f(h34VarF3, "title"));
                                        String str44 = "kind";
                                        if (tt3.o0(ym8.x(ym8.f(h34VarF2, "pageMetrics", "pageFields", "pageType")), "Album")) {
                                            list = arrayList14;
                                        } else {
                                            list = arrayList14;
                                            if (!tt3.o0(ym8.x(ym8.f(h34VarF3, "contentDescriptor", "kind")), "album")) {
                                                z2 = false;
                                            }
                                            ArrayList arrayList15 = new ArrayList();
                                            int i15 = 0;
                                            for (h34 h34Var5 : listR2) {
                                                boolean z3 = z2;
                                                String str45 = str41;
                                                qn3 qn3Var8 = qn3Var3;
                                                if (tt3.o0(ym8.x(ym8.f(h34Var5, str15)), "trackLockup")) {
                                                    Iterator it7 = ym8.r(ym8.f(h34Var5, str45)).iterator();
                                                    while (it7.hasNext()) {
                                                        h34 h34Var6 = (h34) it7.next();
                                                        String strX8 = ym8.x(ym8.f(h34Var6, "contentDescriptor", str44));
                                                        Iterator it8 = it7;
                                                        String strX9 = ym8.x(ym8.f(h34Var6, "title"));
                                                        if (strX9 == null || rp8.e0(strX9)) {
                                                            strX9 = null;
                                                        }
                                                        String str46 = str44;
                                                        if (strX9 == null || !(strX8 == null || strX8.equals("song"))) {
                                                            str17 = str15;
                                                            str18 = str42;
                                                            i15++;
                                                        } else {
                                                            List listR4 = ym8.r(ym8.f(h34Var6, str42));
                                                            ArrayList arrayList16 = new ArrayList();
                                                            Iterator it9 = listR4.iterator();
                                                            while (it9.hasNext()) {
                                                                Iterator it10 = it9;
                                                                String str47 = str15;
                                                                String strX10 = ym8.x(ym8.f((h34) it9.next(), "title"));
                                                                if (strX10 != null) {
                                                                    arrayList16.add(strX10);
                                                                }
                                                                str15 = str47;
                                                                it9 = it10;
                                                            }
                                                            str17 = str15;
                                                            ArrayList arrayList17 = new ArrayList();
                                                            int size6 = arrayList16.size();
                                                            str18 = str42;
                                                            int i16 = 0;
                                                            while (i16 < size6) {
                                                                int i17 = size6;
                                                                Object obj7 = arrayList16.get(i16);
                                                                i16++;
                                                                if (!rp8.e0((String) obj7)) {
                                                                    arrayList17.add(obj7);
                                                                }
                                                                size6 = i17;
                                                            }
                                                            boolean zIsEmpty = arrayList17.isEmpty();
                                                            List listY = arrayList17;
                                                            if (zIsEmpty) {
                                                                if (ym8.x(ym8.f(h34Var6, "artistName")) == null || (!rp8.e0(r9)) != z) {
                                                                    listY = z3 ? list : ge2.X;
                                                                } else {
                                                                    String strX11 = ym8.x(ym8.f(h34Var6, "artistName"));
                                                                    strX11.getClass();
                                                                    listY = r55.Y(strX11);
                                                                }
                                                            }
                                                            String strX12 = ym8.x(ym8.f(h34Var6, "tertiaryLinks", 0, "title"));
                                                            if (strX12 == null) {
                                                                strX12 = z3 ? strX7 : null;
                                                            }
                                                            Long lU2 = ym8.u(ym8.f(h34Var6, "duration"));
                                                            if (lU2 == null || lU2.longValue() <= 0) {
                                                                lU2 = null;
                                                            }
                                                            arrayList15.add(new os(strX9, listY, strX12, lU2));
                                                        }
                                                        it7 = it8;
                                                        str44 = str46;
                                                        str15 = str17;
                                                        str42 = str18;
                                                        z = true;
                                                    }
                                                }
                                                z2 = z3;
                                                str41 = str45;
                                                qn3Var3 = qn3Var8;
                                                z = true;
                                            }
                                            qn3Var7 = qn3Var3;
                                            String strX13 = strX7 != null ? ym8.x(ym8.f(h34VarF2, "seoData", "pageTitle")) : strX7;
                                            String strX14 = ym8.x(ym8.f(h34VarF3, "artwork", "dictionary", "url"));
                                            String strL = (strX14 != null || rp8.e0(strX14)) ? null : zp8.L(zp8.L(zp8.L(zp8.L(strX14, "{w}", String.valueOf(600)), "{h}", String.valueOf(600)), "{c}", "bb"), "{f}", "jpg");
                                            Long lU3 = ym8.u(ym8.f(h34VarF3, "trackCount"));
                                            ksVar = new ks(strX13, strL, lU3 == null ? Integer.valueOf((int) lU3.longValue()) : null, arrayList15, i15);
                                        }
                                        z2 = z;
                                        ArrayList arrayList152 = new ArrayList();
                                        int i152 = 0;
                                        while (r16.hasNext()) {
                                        }
                                        qn3Var7 = qn3Var3;
                                        if (strX7 != null) {
                                        }
                                        String strX142 = ym8.x(ym8.f(h34VarF3, "artwork", "dictionary", "url"));
                                        if (strX142 != null) {
                                            Long lU32 = ym8.u(ym8.f(h34VarF3, "trackCount"));
                                            ksVar = new ks(strX13, strL, lU32 == null ? Integer.valueOf((int) lU32.longValue()) : null, arrayList152, i152);
                                        }
                                    }
                                    if (ksVar != null) {
                                    }
                                }
                            }
                            String str272 = str19;
                            String str282 = (String) objX02;
                            ps3 ps3VarQ2 = r55.Q((Collection) ad7Var5.X);
                            ArrayList arrayList102 = new ArrayList();
                            it = ps3VarQ2.iterator();
                            while (true) {
                                os3Var = (os3) it;
                                if (!os3Var.Z) {
                                    ArrayList arrayList18 = new ArrayList(j81.r0(arrayList102, 10));
                                    int size7 = arrayList102.size();
                                    int i18 = i5;
                                    while (i18 < size7) {
                                        Object obj8 = arrayList102.get(i18);
                                        i18++;
                                        ow9 ow9Var = (ow9) ((List) ad7Var5.X).get(((Number) obj8).intValue());
                                        boolean zIsEmpty2 = ow9Var.b.isEmpty();
                                        String strJ = ow9Var.a;
                                        if (!zIsEmpty2) {
                                            strJ = um2.j(strJ, " - ", i81.Q0(ow9Var.b, ", ", null, null, null, 62));
                                        }
                                        arrayList18.add(strJ);
                                    }
                                    HashSet hashSet = new HashSet();
                                    ArrayList arrayList19 = new ArrayList();
                                    int size8 = arrayList.size();
                                    int i19 = i5;
                                    while (i19 < size8) {
                                        Object obj9 = arrayList.get(i19);
                                        i19++;
                                        if (hashSet.add(((oc9) obj9).a)) {
                                            arrayList19.add(obj9);
                                        }
                                    }
                                    return new on3(arrayList19.size(), ((List) ad7Var5.X).size(), num4, str282, str272, str20, arrayList18);
                                }
                                Object next2 = os3Var.next();
                                if (oc9VarArr[((Number) next2).intValue()] == null) {
                                    arrayList102.add(next2);
                                }
                            }
                        }
                    }
                    return jm1Var4;
                case 1:
                    ad7 ad7Var7 = (ad7) oj4Var2.l0;
                    x13Var = oj4Var2.k0;
                    h13Var = oj4Var2.j0;
                    str3 = oj4Var2.i0;
                    qn3 qn3Var9 = oj4Var2.h0;
                    x32.R(objX02);
                    ad7Var2 = ad7Var7;
                    qn3Var2 = qn3Var9;
                    bn3Var = bn3Var5;
                    obj = objX02;
                    uh8Var = (uh8) obj;
                    if (uh8Var != null) {
                    }
                    break;
                case 2:
                    uh8 uh8Var2 = (uh8) oj4Var2.m0;
                    ad7Var3 = (ad7) oj4Var2.l0;
                    x13Var2 = oj4Var2.k0;
                    h13Var2 = oj4Var2.j0;
                    str4 = oj4Var2.i0;
                    qn3Var4 = oj4Var2.h0;
                    x32.R(objX02);
                    bn3Var = bn3Var5;
                    obj2 = "title";
                    uh8Var = uh8Var2;
                    String str222 = (String) objX02;
                    str222.getClass();
                    iC0 = rp8.c0(str222, "id=\"__NEXT_DATA__\"", 0, false, 6);
                    if (iC0 >= 0) {
                    }
                    String str2722 = str19;
                    String str2822 = (String) objX02;
                    ps3 ps3VarQ22 = r55.Q((Collection) ad7Var5.X);
                    ArrayList arrayList1022 = new ArrayList();
                    it = ps3VarQ22.iterator();
                    while (true) {
                        os3Var = (os3) it;
                        if (!os3Var.Z) {
                        }
                    }
                    break;
                case 3:
                    ad7Var4 = (ad7) oj4Var2.n0;
                    str10 = (String) oj4Var2.m0;
                    str9 = (String) oj4Var2.l0;
                    h13Var2 = oj4Var2.j0;
                    str7 = oj4Var2.i0;
                    qn3Var5 = oj4Var2.h0;
                    x32.R(objX02);
                    num = null;
                    jm1Var = jm1Var4;
                    py4Var = (py4) objX02;
                    if (py4Var != null) {
                    }
                    break;
                case 4:
                    lsVar = (ls) oj4Var2.n0;
                    ad7 ad7Var8 = (ad7) oj4Var2.l0;
                    h13Var6 = oj4Var2.j0;
                    String str48 = oj4Var2.i0;
                    qn3Var3 = oj4Var2.h0;
                    x32.R(objX02);
                    ad7Var = ad7Var8;
                    str21 = str48;
                    bn3Var2 = bn3Var5;
                    z = true;
                    String str322 = (String) objX02;
                    lsVar.getClass();
                    str322.getClass();
                    iC02 = rp8.c0(str322, "id=\"serialized-server-data\"", 0, false, 6);
                    if (iC02 >= 0) {
                    }
                    String str27222 = str19;
                    String str28222 = (String) objX02;
                    ps3 ps3VarQ222 = r55.Q((Collection) ad7Var5.X);
                    ArrayList arrayList10222 = new ArrayList();
                    it = ps3VarQ222.iterator();
                    while (true) {
                        os3Var = (os3) it;
                        if (!os3Var.Z) {
                        }
                    }
                    break;
                case 5:
                    i2 = oj4Var2.t0;
                    oc9[] oc9VarArr3 = oj4Var2.q0;
                    String str49 = oj4Var2.p0;
                    Integer num6 = oj4Var2.o0;
                    ad7Var5 = (ad7) oj4Var2.n0;
                    str14 = (String) oj4Var2.m0;
                    String str50 = (String) oj4Var2.l0;
                    h13Var4 = oj4Var2.j0;
                    String str51 = oj4Var2.i0;
                    qn3Var6 = oj4Var2.h0;
                    x32.R(objX02);
                    oc9VarArr = oc9VarArr3;
                    str13 = str49;
                    num2 = num6;
                    jm1Var3 = jm1Var4;
                    str11 = str51;
                    str12 = str50;
                    arrayListJ0 = rt.J0(oc9VarArr);
                    if (!arrayListJ0.isEmpty()) {
                    }
                    break;
                case 6:
                    str19 = oj4Var2.s0;
                    arrayList = oj4Var2.r0;
                    oc9VarArr = oj4Var2.q0;
                    String str52 = oj4Var2.p0;
                    Integer num7 = oj4Var2.o0;
                    ad7Var5 = (ad7) oj4Var2.n0;
                    x32.R(objX02);
                    str20 = str52;
                    num4 = num7;
                    String str272222 = str19;
                    String str282222 = (String) objX02;
                    ps3 ps3VarQ2222 = r55.Q((Collection) ad7Var5.X);
                    ArrayList arrayList102222 = new ArrayList();
                    it = ps3VarQ2222.iterator();
                    while (true) {
                        os3Var = (os3) it;
                        if (!os3Var.Z) {
                        }
                    }
                    break;
                default:
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            throw new cn3(bn3.i0);
        }
    }
}
