package defpackage;

import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l6 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ks2 Y;

    public /* synthetic */ l6(ks2 ks2Var, byte b) {
        this.X = b;
        this.Y = ks2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    @Override // defpackage.ks2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj, ek1 ek1Var) throws Throwable {
        k6 k6Var;
        hd hdVar;
        k41 k41Var;
        String strValueOf;
        o41 o41Var;
        w71 w71Var;
        y71 y71Var;
        a81 a81Var;
        ns1 ns1Var;
        it2 it2Var;
        ud3 ud3Var;
        zd3 zd3Var;
        qw3 qw3Var;
        vg4 vg4Var;
        xg4 xg4Var;
        zg4 zg4Var;
        ch4 ch4Var;
        eh4 eh4Var;
        c35 c35Var;
        uz5 uz5Var;
        sd6 sd6Var;
        xo0 xo0VarF;
        pg6 pg6Var;
        ug6 ug6Var;
        en6 en6Var;
        zx6 zx6Var;
        ey9 ey9Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ks2 ks2Var = this.Y;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                if (ek1Var instanceof k6) {
                    k6Var = (k6) ek1Var;
                    int i = k6Var.i0;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        k6Var.i0 = i - Integer.MIN_VALUE;
                    } else {
                        k6Var = new k6(this, ek1Var);
                    }
                }
                Object obj2 = k6Var.h0;
                int i2 = k6Var.i0;
                if (i2 != 0) {
                    if (i2 == 1) {
                        x32.R(obj2);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj2);
                if (!((Boolean) obj).booleanValue()) {
                    return dj9Var;
                }
                k6Var.i0 = 1;
                return ks2Var.h(obj, k6Var) == jm1Var ? jm1Var : dj9Var;
            case 1:
                if (ek1Var instanceof hd) {
                    hdVar = (hd) ek1Var;
                    int i3 = hdVar.i0;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        hdVar.i0 = i3 - Integer.MIN_VALUE;
                    } else {
                        hdVar = new hd(this, ek1Var);
                    }
                }
                Object obj3 = hdVar.h0;
                int i4 = hdVar.i0;
                if (i4 != 0) {
                    if (i4 == 1) {
                        x32.R(obj3);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj3);
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(xk1.k((xb8) it.next()));
                }
                hdVar.i0 = 1;
                return ks2Var.h(arrayList, hdVar) == jm1Var ? jm1Var : dj9Var;
            case 2:
                if (ek1Var instanceof k41) {
                    k41Var = (k41) ek1Var;
                    int i5 = k41Var.i0;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        k41Var.i0 = i5 - Integer.MIN_VALUE;
                    } else {
                        k41Var = new k41(this, ek1Var);
                    }
                }
                Object obj4 = k41Var.h0;
                int i6 = k41Var.i0;
                if (i6 != 0) {
                    if (i6 == 1) {
                        x32.R(obj4);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj4);
                Map mapA = ((qq5) obj).a();
                LinkedHashMap linkedHashMap = new LinkedHashMap(r65.g0(mapA.size()));
                for (Map.Entry entry : mapA.entrySet()) {
                    linkedHashMap.put(((gu6) entry.getKey()).a, entry.getValue());
                }
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                for (String str : i81.j1(linkedHashMap.keySet())) {
                    h51 h51Var = h51.a;
                    if (h51.c(str)) {
                        Object obj5 = linkedHashMap.get(str);
                        if (obj5 instanceof Set) {
                            Iterable iterable = (Iterable) obj5;
                            ArrayList arrayList2 = new ArrayList(j81.r0(iterable, 10));
                            Iterator it2 = iterable.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(String.valueOf(it2.next()));
                            }
                            strValueOf = i81.Q0(i81.j1(arrayList2), "\u0001", null, null, null, 62);
                        } else {
                            strValueOf = String.valueOf(obj5);
                        }
                        Charset charset = cx0.a;
                        byte[] bytes = str.getBytes(charset);
                        bytes.getClass();
                        messageDigest.update(bytes);
                        messageDigest.update((byte) 0);
                        byte[] bytes2 = strValueOf.getBytes(charset);
                        bytes2.getClass();
                        messageDigest.update(bytes2);
                        messageDigest.update((byte) 1);
                    }
                }
                byte[] bArrDigest = messageDigest.digest();
                bArrDigest.getClass();
                String strQ0 = i81.Q0(rt.d1(12, bArrDigest), "", null, null, new h11((byte) 15), 30);
                k41Var.i0 = 1;
                return ks2Var.h(strQ0, k41Var) == jm1Var ? jm1Var : dj9Var;
            case 3:
                if (ek1Var instanceof o41) {
                    o41Var = (o41) ek1Var;
                    int i7 = o41Var.i0;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        o41Var.i0 = i7 - Integer.MIN_VALUE;
                    } else {
                        o41Var = new o41(this, ek1Var);
                    }
                }
                Object obj6 = o41Var.h0;
                int i8 = o41Var.i0;
                if (i8 != 0) {
                    if (i8 == 1) {
                        x32.R(obj6);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj6);
                q7 q7Var = (q7) obj;
                objO = q7Var != null ? q7Var.a : null;
                o41Var.i0 = 1;
                return ks2Var.h(objO, o41Var) == jm1Var ? jm1Var : dj9Var;
            case 4:
                if (ek1Var instanceof w71) {
                    w71Var = (w71) ek1Var;
                    int i9 = w71Var.i0;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        w71Var.i0 = i9 - Integer.MIN_VALUE;
                    } else {
                        w71Var = new w71(this, ek1Var);
                    }
                }
                Object obj7 = w71Var.h0;
                int i10 = w71Var.i0;
                if (i10 != 0) {
                    if (i10 == 1) {
                        x32.R(obj7);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj7);
                List<xb8> list2 = (List) obj;
                ArrayList arrayList3 = new ArrayList(j81.r0(list2, 10));
                for (xb8 xb8Var : list2) {
                    arrayList3.add(new g76(xb8Var, xb8Var.l));
                }
                w71Var.i0 = 1;
                return ks2Var.h(arrayList3, w71Var) == jm1Var ? jm1Var : dj9Var;
            case 5:
                if (ek1Var instanceof y71) {
                    y71Var = (y71) ek1Var;
                    int i11 = y71Var.i0;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        y71Var.i0 = i11 - Integer.MIN_VALUE;
                    } else {
                        y71Var = new y71(this, ek1Var);
                    }
                }
                Object obj8 = y71Var.h0;
                int i12 = y71Var.i0;
                if (i12 != 0) {
                    if (i12 == 1) {
                        x32.R(obj8);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj8);
                List<xb8> list3 = (List) obj;
                ArrayList arrayList4 = new ArrayList(j81.r0(list3, 10));
                for (xb8 xb8Var2 : list3) {
                    arrayList4.add(new g76(xb8Var2, xb8Var2.l));
                }
                y71Var.i0 = 1;
                return ks2Var.h(arrayList4, y71Var) == jm1Var ? jm1Var : dj9Var;
            case 6:
                if (ek1Var instanceof a81) {
                    a81Var = (a81) ek1Var;
                    int i13 = a81Var.i0;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        a81Var.i0 = i13 - Integer.MIN_VALUE;
                    } else {
                        a81Var = new a81(this, ek1Var);
                    }
                }
                Object obj9 = a81Var.h0;
                int i14 = a81Var.i0;
                if (i14 != 0) {
                    if (i14 == 1) {
                        x32.R(obj9);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj9);
                List<xb8> list4 = (List) obj;
                ArrayList arrayList5 = new ArrayList(j81.r0(list4, 10));
                for (xb8 xb8Var3 : list4) {
                    arrayList5.add(new g76(xb8Var3, xb8Var3.k));
                }
                a81Var.i0 = 1;
                return ks2Var.h(arrayList5, a81Var) == jm1Var ? jm1Var : dj9Var;
            case 7:
                if (ek1Var instanceof ns1) {
                    ns1Var = (ns1) ek1Var;
                    int i15 = ns1Var.i0;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        ns1Var.i0 = i15 - Integer.MIN_VALUE;
                    } else {
                        ns1Var = new ns1(this, ek1Var);
                    }
                }
                Object obj10 = ns1Var.h0;
                int i16 = ns1Var.i0;
                if (i16 == 0) {
                    x32.R(obj10);
                    lj8 lj8Var = (lj8) obj;
                    if (lj8Var instanceof r67) {
                        throw ((r67) lj8Var).b;
                    }
                    if (lj8Var instanceof sr1) {
                        Object obj11 = ((sr1) lj8Var).b;
                        ns1Var.i0 = 1;
                        return ks2Var.h(obj11, ns1Var) == jm1Var ? jm1Var : dj9Var;
                    }
                    if ((lj8Var instanceof up2) || (lj8Var instanceof ui9) || (lj8Var instanceof rv5)) {
                        qi0.p("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    } else {
                        k91.d();
                    }
                } else {
                    if (i16 == 1) {
                        x32.R(obj10);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 8:
                if (ek1Var instanceof it2) {
                    it2Var = (it2) ek1Var;
                    int i17 = it2Var.i0;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        it2Var.i0 = i17 - Integer.MIN_VALUE;
                    } else {
                        it2Var = new it2(this, ek1Var);
                    }
                }
                Object obj12 = it2Var.h0;
                int i18 = it2Var.i0;
                if (i18 != 0) {
                    if (i18 == 1) {
                        x32.R(obj12);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj12);
                if (obj == null) {
                    return dj9Var;
                }
                it2Var.i0 = 1;
                return ks2Var.h(obj, it2Var) == jm1Var ? jm1Var : dj9Var;
            case 9:
                if (ek1Var instanceof ud3) {
                    ud3Var = (ud3) ek1Var;
                    int i19 = ud3Var.i0;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        ud3Var.i0 = i19 - Integer.MIN_VALUE;
                    } else {
                        ud3Var = new ud3(this, ek1Var);
                    }
                }
                Object obj13 = ud3Var.h0;
                int i20 = ud3Var.i0;
                if (i20 != 0) {
                    if (i20 == 1) {
                        x32.R(obj13);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj13);
                List listM1 = i81.m1((List) obj, 6);
                ArrayList arrayList6 = new ArrayList(j81.r0(listM1, 10));
                Iterator it3 = listM1.iterator();
                while (it3.hasNext()) {
                    arrayList6.add(xk1.k((xb8) it3.next()));
                }
                ud3Var.i0 = 1;
                return ks2Var.h(arrayList6, ud3Var) == jm1Var ? jm1Var : dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                if (ek1Var instanceof zd3) {
                    zd3Var = (zd3) ek1Var;
                    int i21 = zd3Var.i0;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        zd3Var.i0 = i21 - Integer.MIN_VALUE;
                    } else {
                        zd3Var = new zd3(this, ek1Var);
                    }
                }
                Object obj14 = zd3Var.h0;
                int i22 = zd3Var.i0;
                if (i22 != 0) {
                    if (i22 == 1) {
                        x32.R(obj14);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj14);
                j5a j5aVar = (j5a) obj;
                if (j5aVar != null && rp8.R(j5aVar.a, "SAPISID", false)) {
                    z = true;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                zd3Var.i0 = 1;
                return ks2Var.h(boolValueOf, zd3Var) == jm1Var ? jm1Var : dj9Var;
            case DictionaryEntry.READING /* 11 */:
                if (ek1Var instanceof qw3) {
                    qw3Var = (qw3) ek1Var;
                    int i23 = qw3Var.i0;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        qw3Var.i0 = i23 - Integer.MIN_VALUE;
                    } else {
                        qw3Var = new qw3(this, ek1Var);
                    }
                }
                Object obj15 = qw3Var.h0;
                int i24 = qw3Var.i0;
                if (i24 != 0) {
                    if (i24 == 1) {
                        x32.R(obj15);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj15);
                if (((qq5) obj) != null) {
                    bq bqVar = sw3.b;
                    if (bqVar == null) {
                        tt3.N0("graph");
                        throw null;
                    }
                    objO = k02.O(bqVar.e);
                }
                qw3Var.i0 = 1;
                return ks2Var.h(objO, qw3Var) == jm1Var ? jm1Var : dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                if (ek1Var instanceof vg4) {
                    vg4Var = (vg4) ek1Var;
                    int i25 = vg4Var.i0;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        vg4Var.i0 = i25 - Integer.MIN_VALUE;
                    } else {
                        vg4Var = new vg4(this, ek1Var);
                    }
                }
                Object obj16 = vg4Var.h0;
                int i26 = vg4Var.i0;
                if (i26 != 0) {
                    if (i26 == 1) {
                        x32.R(obj16);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj16);
                List<xb8> list5 = (List) obj;
                ArrayList arrayList7 = new ArrayList(j81.r0(list5, 10));
                for (xb8 xb8Var4 : list5) {
                    arrayList7.add(new g76(xb8Var4, xb8Var4.k));
                }
                vg4Var.i0 = 1;
                return ks2Var.h(arrayList7, vg4Var) == jm1Var ? jm1Var : dj9Var;
            case 13:
                if (ek1Var instanceof xg4) {
                    xg4Var = (xg4) ek1Var;
                    int i27 = xg4Var.i0;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        xg4Var.i0 = i27 - Integer.MIN_VALUE;
                    } else {
                        xg4Var = new xg4(this, ek1Var);
                    }
                }
                Object obj17 = xg4Var.h0;
                int i28 = xg4Var.i0;
                if (i28 != 0) {
                    if (i28 == 1) {
                        x32.R(obj17);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj17);
                List<xb8> list6 = (List) obj;
                ArrayList arrayList8 = new ArrayList(j81.r0(list6, 10));
                for (xb8 xb8Var5 : list6) {
                    arrayList8.add(new g76(xb8Var5, xb8Var5.l));
                }
                xg4Var.i0 = 1;
                return ks2Var.h(arrayList8, xg4Var) == jm1Var ? jm1Var : dj9Var;
            case 14:
                if (ek1Var instanceof zg4) {
                    zg4Var = (zg4) ek1Var;
                    int i29 = zg4Var.i0;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        zg4Var.i0 = i29 - Integer.MIN_VALUE;
                    } else {
                        zg4Var = new zg4(this, ek1Var);
                    }
                }
                Object obj18 = zg4Var.h0;
                int i30 = zg4Var.i0;
                if (i30 != 0) {
                    if (i30 == 1) {
                        x32.R(obj18);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj18);
                List<xb8> list7 = (List) obj;
                ArrayList arrayList9 = new ArrayList(j81.r0(list7, 10));
                for (xb8 xb8Var6 : list7) {
                    arrayList9.add(new g76(xb8Var6, xb8Var6.l));
                }
                zg4Var.i0 = 1;
                return ks2Var.h(arrayList9, zg4Var) == jm1Var ? jm1Var : dj9Var;
            case 15:
                if (ek1Var instanceof ch4) {
                    ch4Var = (ch4) ek1Var;
                    int i31 = ch4Var.i0;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        ch4Var.i0 = i31 - Integer.MIN_VALUE;
                    } else {
                        ch4Var = new ch4(this, ek1Var);
                    }
                }
                Object obj19 = ch4Var.h0;
                int i32 = ch4Var.i0;
                if (i32 == 0) {
                    x32.R(obj19);
                    String string = rp8.D0((String) obj).toString();
                    ch4Var.i0 = 1;
                    return ks2Var.h(string, ch4Var) == jm1Var ? jm1Var : dj9Var;
                }
                if (i32 == 1) {
                    x32.R(obj19);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                if (ek1Var instanceof eh4) {
                    eh4Var = (eh4) ek1Var;
                    int i33 = eh4Var.i0;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        eh4Var.i0 = i33 - Integer.MIN_VALUE;
                    } else {
                        eh4Var = new eh4(this, ek1Var);
                    }
                }
                Object obj20 = eh4Var.h0;
                int i34 = eh4Var.i0;
                if (i34 == 0) {
                    x32.R(obj20);
                    String string2 = rp8.D0((String) obj).toString();
                    eh4Var.i0 = 1;
                    return ks2Var.h(string2, eh4Var) == jm1Var ? jm1Var : dj9Var;
                }
                if (i34 == 1) {
                    x32.R(obj20);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                if (ek1Var instanceof c35) {
                    c35Var = (c35) ek1Var;
                    int i35 = c35Var.i0;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        c35Var.i0 = i35 - Integer.MIN_VALUE;
                    } else {
                        c35Var = new c35(this, ek1Var);
                    }
                }
                Object obj21 = c35Var.h0;
                int i36 = c35Var.i0;
                if (i36 != 0) {
                    if (i36 == 1) {
                        x32.R(obj21);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj21);
                l25 l25Var = (l25) obj;
                objO = l25Var != null ? l25Var.b : null;
                c35Var.i0 = 1;
                return ks2Var.h(objO, c35Var) == jm1Var ? jm1Var : dj9Var;
            case 18:
                if (ek1Var instanceof uz5) {
                    uz5Var = (uz5) ek1Var;
                    int i37 = uz5Var.i0;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        uz5Var.i0 = i37 - Integer.MIN_VALUE;
                    } else {
                        uz5Var = new uz5(this, ek1Var);
                    }
                }
                Object obj22 = uz5Var.h0;
                int i38 = uz5Var.i0;
                if (i38 == 0) {
                    x32.R(obj22);
                    uz5Var.i0 = 1;
                    if (ks2Var.h(obj, uz5Var) != jm1Var) {
                    }
                    return jm1Var;
                }
                if (i38 != 1) {
                    if (i38 == 2) {
                        x32.R(obj22);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj22);
                uz5Var.i0 = 2;
                if (s38.z0(300L, uz5Var) != jm1Var) {
                    return dj9Var;
                }
                return jm1Var;
            case 19:
                if (ek1Var instanceof sd6) {
                    sd6Var = (sd6) ek1Var;
                    int i39 = sd6Var.i0;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        sd6Var.i0 = i39 - Integer.MIN_VALUE;
                    } else {
                        sd6Var = new sd6(this, ek1Var);
                    }
                }
                Object obj23 = sd6Var.h0;
                int i40 = sd6Var.i0;
                if (i40 != 0) {
                    if (i40 == 1) {
                        x32.R(obj23);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj23);
                ArrayList arrayList10 = new ArrayList();
                Iterator it4 = ((List) obj).iterator();
                while (it4.hasNext()) {
                    String str2 = ((vo0) it4.next()).a;
                    try {
                        xo0VarF = y06.F(str2);
                    } catch (Exception e) {
                        Log.w("PipePresenceSrc", "Failed to create CameraIdentifier for pipeId: " + str2, e);
                        xo0VarF = null;
                    }
                    if (xo0VarF != null) {
                        arrayList10.add(xo0VarF);
                    }
                }
                sd6Var.i0 = 1;
                return ks2Var.h(arrayList10, sd6Var) == jm1Var ? jm1Var : dj9Var;
            case 20:
                if (ek1Var instanceof pg6) {
                    pg6Var = (pg6) ek1Var;
                    int i41 = pg6Var.i0;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        pg6Var.i0 = i41 - Integer.MIN_VALUE;
                    } else {
                        pg6Var = new pg6(this, ek1Var);
                    }
                }
                Object obj24 = pg6Var.h0;
                int i42 = pg6Var.i0;
                if (i42 == 0) {
                    x32.R(obj24);
                    Boolean boolValueOf2 = Boolean.valueOf(((su5) obj).c);
                    pg6Var.i0 = 1;
                    return ks2Var.h(boolValueOf2, pg6Var) == jm1Var ? jm1Var : dj9Var;
                }
                if (i42 == 1) {
                    x32.R(obj24);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 21:
                if (ek1Var instanceof ug6) {
                    ug6Var = (ug6) ek1Var;
                    int i43 = ug6Var.i0;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        ug6Var.i0 = i43 - Integer.MIN_VALUE;
                    } else {
                        ug6Var = new ug6(this, ek1Var);
                    }
                }
                Object obj25 = ug6Var.h0;
                int i44 = ug6Var.i0;
                if (i44 != 0) {
                    if (i44 == 1) {
                        x32.R(obj25);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj25);
                xb8 xb8Var7 = (xb8) obj;
                Boolean boolValueOf3 = Boolean.valueOf((xb8Var7 != null ? xb8Var7.k : null) != null);
                ug6Var.i0 = 1;
                return ks2Var.h(boolValueOf3, ug6Var) == jm1Var ? jm1Var : dj9Var;
            case 22:
                if (ek1Var instanceof en6) {
                    en6Var = (en6) ek1Var;
                    int i45 = en6Var.i0;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        en6Var.i0 = i45 - Integer.MIN_VALUE;
                    } else {
                        en6Var = new en6(this, ek1Var);
                    }
                }
                Object obj26 = en6Var.h0;
                int i46 = en6Var.i0;
                if (i46 != 0) {
                    if (i46 == 1) {
                        x32.R(obj26);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj26);
                wm6 wm6Var = (wm6) obj;
                Boolean boolValueOf4 = Boolean.valueOf((wm6Var != null ? wm6Var.f : null) != null);
                en6Var.i0 = 1;
                return ks2Var.h(boolValueOf4, en6Var) == jm1Var ? jm1Var : dj9Var;
            case 23:
                if (ek1Var instanceof zx6) {
                    zx6Var = (zx6) ek1Var;
                    int i47 = zx6Var.i0;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        zx6Var.i0 = i47 - Integer.MIN_VALUE;
                    } else {
                        zx6Var = new zx6(this, ek1Var);
                    }
                }
                Object obj27 = zx6Var.h0;
                int i48 = zx6Var.i0;
                if (i48 != 0) {
                    if (i48 == 1) {
                        x32.R(obj27);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj27);
                q7 q7Var2 = (q7) obj;
                objO = q7Var2 != null ? q7Var2.a : null;
                zx6Var.i0 = 1;
                return ks2Var.h(objO, zx6Var) == jm1Var ? jm1Var : dj9Var;
            default:
                if (ek1Var instanceof ey9) {
                    ey9Var = (ey9) ek1Var;
                    int i49 = ey9Var.i0;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        ey9Var.i0 = i49 - Integer.MIN_VALUE;
                    } else {
                        ey9Var = new ey9(this, ek1Var);
                    }
                }
                Object obj28 = ey9Var.h0;
                int i50 = ey9Var.i0;
                if (i50 != 0) {
                    if (i50 == 1) {
                        x32.R(obj28);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj28);
                xb8 xb8Var8 = (xb8) obj;
                Boolean boolValueOf5 = Boolean.valueOf((xb8Var8 != null ? xb8Var8.k : null) != null);
                ey9Var.i0 = 1;
                return ks2Var.h(boolValueOf5, ey9Var) == jm1Var ? jm1Var : dj9Var;
        }
    }
}
