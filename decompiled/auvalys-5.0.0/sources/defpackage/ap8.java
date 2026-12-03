package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ap8 {
    public static final Set p = rt.i1(new String[]{"live", "remix", "rmx", "cover", "karaoke", "instrumental", "sped", "slowed", "nightcore", "reverb", "acoustic", "mix", "dj", "extended", "mashup", "medley", "loop", "hour", "8d", "reaction", "tutorial", "minus"});
    public static final long[] q = {800, 2000};
    public final aj0 a;
    public final sy5 b;
    public final aj0 c;
    public final p8 d;
    public final vn e = new vn(64, 0.75f, true, 10);
    public final ConcurrentHashMap f = new ConcurrentHashMap();
    public final ConcurrentHashMap g = new ConcurrentHashMap();
    public final ConcurrentHashMap h = new ConcurrentHashMap();
    public final ck1 i;
    public final ConcurrentHashMap j;
    public final yq3 k;
    public final ConcurrentHashMap l;
    public final sw8 m;
    public final ConcurrentHashMap n;
    public final ConcurrentHashMap o;

    public ap8(aj0 aj0Var, sy5 sy5Var, aj0 aj0Var2, p8 p8Var) {
        this.a = aj0Var;
        this.b = sy5Var;
        this.c = aj0Var2;
        this.d = p8Var;
        tr8 tr8VarA = ur8.a();
        px1 px1Var = w32.a;
        this.i = r55.h(bi1.I(tr8VarA, mw1.Z));
        this.j = new ConcurrentHashMap(256);
        this.k = new yq3(sy5Var);
        this.l = new ConcurrentHashMap();
        this.m = new sw8(new qg8((Object) this, (byte) 3));
        this.n = new ConcurrentHashMap();
        this.o = new ConcurrentHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x0360, code lost:
    
        r0 = r12;
        r12 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02b0, code lost:
    
        if (r5 == r15) goto L153;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0322 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:133:0x03d6 -> B:134:0x03df). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0127 -> B:36:0x012a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fk1 fk1Var) {
        po8 po8Var;
        int iIntValue;
        oo8 oo8Var;
        ArrayList arrayList;
        po8 po8Var2;
        String str2;
        String str3;
        String str4;
        Iterator it;
        int i;
        Iterator it2;
        double d;
        Integer num;
        int i2;
        ArrayList arrayList2;
        String str5;
        String str6;
        po8 po8Var3;
        int i3;
        String str7;
        String str8;
        Iterator it3;
        oc9 oc9Var;
        co8 co8Var;
        jz jzVarI;
        Object objE;
        if (fk1Var instanceof po8) {
            po8Var = (po8) fk1Var;
            int i4 = po8Var.v0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                po8Var.v0 = i4 - Integer.MIN_VALUE;
            } else {
                po8Var = new po8(this, fk1Var);
            }
        }
        Object objX = po8Var.t0;
        int i5 = po8Var.v0;
        int i6 = 1;
        Object obj = jm1.X;
        if (i5 == 0) {
            x32.R(objX);
            oo8 oo8Var2 = (oo8) this.h.get(str);
            if (oo8Var2 == null) {
                return null;
            }
            String str9 = oo8Var2.a;
            Integer num2 = oo8Var2.c;
            if (num2 == null) {
                return null;
            }
            iIntValue = num2.intValue();
            String strB = lo8.b(str9);
            if (rp8.e0(strB)) {
                return null;
            }
            String str10 = (String) i81.L0(oo8Var2.b);
            if (str10 == null) {
                str10 = "";
            }
            String string = rp8.D0(str9 + " " + str10).toString();
            oo8Var = oo8Var2;
            arrayList = new ArrayList();
            po8Var2 = po8Var;
            str2 = string;
            str3 = str;
            str4 = strB;
            it = r55.Z(mr7.SONGS, mr7.VIDEOS).iterator();
            i = iIntValue;
            if (it.hasNext()) {
            }
        } else if (i5 == 1) {
            int i7 = po8Var.r0;
            Iterator it4 = po8Var.m0;
            ArrayList arrayList3 = po8Var.l0;
            String str11 = po8Var.k0;
            String str12 = po8Var.j0;
            oo8 oo8Var3 = po8Var.i0;
            String str13 = po8Var.h0;
            x32.R(objX);
            po8Var2 = po8Var;
            str2 = str11;
            ArrayList arrayList4 = arrayList3;
            str3 = str13;
            oo8Var = oo8Var3;
            it = it4;
            iIntValue = i7;
            ur7 ur7Var = (ur7) objX;
            if (ur7Var != null) {
                str7 = str2;
                i3 = i6;
            } else {
                ArrayList arrayList5 = ur7Var.b;
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList5.size();
                i3 = i6;
                int i8 = 0;
                while (i8 < size) {
                    Object obj2 = arrayList5.get(i8);
                    i8++;
                    n81.v0(arrayList6, ((m38) obj2).b);
                    str2 = str2;
                }
                str7 = str2;
                ArrayList arrayList7 = new ArrayList();
                int size2 = arrayList6.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj3 = arrayList6.get(i9);
                    i9++;
                    int i10 = size2;
                    if (obj3 instanceof oc9) {
                        arrayList7.add(obj3);
                    }
                    size2 = i10;
                }
                int size3 = arrayList7.size();
                int i11 = 0;
                while (i11 < size3) {
                    Object obj4 = arrayList7.get(i11);
                    i11++;
                    arrayList4.add((oc9) obj4);
                }
                sp5 sp5Var = ur7Var.a;
                if (sp5Var != null && (sp5Var instanceof oc9)) {
                    arrayList4.add(sp5Var);
                }
            }
            arrayList = arrayList4;
            str4 = str12;
            i6 = i3;
            str2 = str7;
            i = iIntValue;
            if (it.hasNext()) {
                String str14 = str4;
                oo8 oo8Var4 = oo8Var;
                arrayList4 = arrayList;
                ji6 ji6Var = new ji6((Object) this, (Object) str2, it.next(), (ek1) null, (byte) 13);
                po8Var2.h0 = str3;
                po8Var2.i0 = oo8Var4;
                po8Var2.j0 = str14;
                po8Var2.k0 = str2;
                po8Var2.l0 = arrayList4;
                po8Var2.m0 = it;
                po8Var2.r0 = i;
                po8Var2.v0 = i6;
                objX = c0a.x(8000L, ji6Var, po8Var2);
                if (objX != obj) {
                    oo8Var = oo8Var4;
                    iIntValue = i;
                    str12 = str14;
                    ur7 ur7Var2 = (ur7) objX;
                    if (ur7Var2 != null) {
                    }
                    arrayList = arrayList4;
                    str4 = str12;
                    i6 = i3;
                    str2 = str7;
                    i = iIntValue;
                    if (it.hasNext()) {
                        ArrayList arrayList8 = arrayList;
                        String str15 = str4;
                        oo8 oo8Var5 = oo8Var;
                        int i12 = i6;
                        ArrayList arrayListI = lo8.i(oo8Var5.a);
                        ArrayList arrayList9 = oo8Var5.b;
                        ArrayList arrayList10 = new ArrayList(j81.r0(arrayList9, 10));
                        int size4 = arrayList9.size();
                        int i13 = 0;
                        while (i13 < size4) {
                            Object obj5 = arrayList9.get(i13);
                            i13++;
                            String lowerCase = ((String) obj5).toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            arrayList10.add(lowerCase);
                        }
                        ArrayList arrayList11 = new ArrayList();
                        int size5 = arrayList10.size();
                        int i14 = 0;
                        while (i14 < size5) {
                            Object obj6 = arrayList10.get(i14);
                            i14++;
                            if (!rp8.e0((String) obj6)) {
                                arrayList11.add(obj6);
                            }
                        }
                        String str16 = str15;
                        double dMax = Math.max(3.0d, i * 0.02d);
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList12 = new ArrayList();
                        int size6 = arrayList8.size();
                        int i15 = 0;
                        while (i15 < size6) {
                            double d2 = dMax;
                            Object obj7 = arrayList8.get(i15);
                            i15++;
                            if (hashSet.add(((oc9) obj7).a)) {
                                arrayList12.add(obj7);
                            }
                            dMax = d2;
                        }
                        double d3 = dMax;
                        ArrayList arrayList13 = new ArrayList();
                        int size7 = arrayList12.size();
                        int i16 = 0;
                        while (i16 < size7) {
                            Object obj8 = arrayList12.get(i16);
                            int i17 = i16 + 1;
                            oc9 oc9Var2 = (oc9) obj8;
                            String str17 = oc9Var2.a;
                            int i18 = size7;
                            String str18 = oc9Var2.b;
                            if (tt3.o0(str17, str3) || (num = oc9Var2.e) == null) {
                                str5 = str16;
                                i2 = i17;
                                arrayList2 = arrayList12;
                            } else {
                                i2 = i17;
                                arrayList2 = arrayList12;
                                if (Math.abs(num.intValue() - i) <= d3) {
                                    ArrayList arrayListI2 = lo8.i(str18);
                                    ArrayList arrayListI3 = lo8.i(str16);
                                    if (!arrayListI3.isEmpty() && (r15 = arrayListI2.size() - arrayListI3.size()) >= 0) {
                                        str5 = str16;
                                        int i19 = 0;
                                        while (true) {
                                            int size8 = arrayListI3.size();
                                            str6 = str3;
                                            int i20 = 0;
                                            while (true) {
                                                if (i20 < size8) {
                                                    int i21 = size8;
                                                    po8Var3 = po8Var2;
                                                    if (!tt3.o0(arrayListI2.get(i19 + i20), arrayListI3.get(i20))) {
                                                        break;
                                                    }
                                                    i20++;
                                                    size8 = i21;
                                                    po8Var2 = po8Var3;
                                                } else {
                                                    po8Var3 = po8Var2;
                                                    Set<String> set = p;
                                                    if ((set instanceof Collection) && set.isEmpty()) {
                                                        String lowerCase2 = u06.n(oc9Var2.c(), " ", str18).toLowerCase(Locale.ROOT);
                                                        lowerCase2.getClass();
                                                        if (arrayList11.isEmpty()) {
                                                        }
                                                    } else {
                                                        for (String str19 : set) {
                                                            if (!arrayListI2.contains(str19) || arrayListI.contains(str19)) {
                                                            }
                                                        }
                                                        String lowerCase22 = u06.n(oc9Var2.c(), " ", str18).toLowerCase(Locale.ROOT);
                                                        lowerCase22.getClass();
                                                        if (arrayList11.isEmpty()) {
                                                            int size9 = arrayList11.size();
                                                            int i22 = 0;
                                                            while (true) {
                                                                if (i22 < size9) {
                                                                    Object obj9 = arrayList11.get(i22);
                                                                    i22++;
                                                                    if (rp8.R(lowerCase22, (String) obj9, false)) {
                                                                        arrayList13.add(obj8);
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i19++;
                                            str3 = str6;
                                            po8Var2 = po8Var3;
                                        }
                                        size7 = i18;
                                        arrayList12 = arrayList2;
                                        i16 = i2;
                                        str16 = str5;
                                        str3 = str6;
                                        po8Var2 = po8Var3;
                                    }
                                }
                                str5 = str16;
                            }
                            str6 = str3;
                            po8Var3 = po8Var2;
                            size7 = i18;
                            arrayList12 = arrayList2;
                            i16 = i2;
                            str16 = str5;
                            str3 = str6;
                            po8Var2 = po8Var3;
                        }
                        hg hgVar = new hg(i, (byte) 14);
                        hg8 hg8Var = new hg8((byte) 17);
                        h13[] h13VarArr = new h13[2];
                        h13VarArr[0] = hgVar;
                        h13VarArr[i12] = hg8Var;
                        it2 = i81.m1(i81.k1(arrayList13, eh9.c0(h13VarArr)), 3).iterator();
                        d = d3;
                        po8Var = po8Var2;
                        if (!it2.hasNext()) {
                        }
                    }
                }
                return obj;
            }
        } else if (i5 == 2) {
            double d4 = po8Var.s0;
            int i23 = po8Var.r0;
            oc9 oc9Var3 = po8Var.o0;
            it3 = po8Var.n0;
            str8 = po8Var.h0;
            x32.R(objX);
            i = i23;
            d = d4;
            oc9Var = oc9Var3;
            co8Var = (co8) objX;
            if (co8Var == null) {
                String str20 = co8Var.i;
                po8Var.h0 = str8;
                po8Var.i0 = null;
                po8Var.j0 = null;
                po8Var.k0 = null;
                po8Var.l0 = null;
                po8Var.m0 = null;
                po8Var.n0 = it3;
                po8Var.o0 = oc9Var;
                po8Var.p0 = co8Var;
                po8Var.q0 = jzVarI;
                po8Var.r0 = i;
                po8Var.s0 = d;
                po8Var.v0 = 3;
                objE = e(jzVarI, str20, po8Var);
                if (objE != obj) {
                }
                return obj;
            }
            if (!it2.hasNext()) {
            }
        } else {
            if (i5 != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            double d5 = po8Var.s0;
            int i24 = po8Var.r0;
            jz jzVar = po8Var.q0;
            co8 co8Var2 = po8Var.p0;
            oc9 oc9Var4 = po8Var.o0;
            Iterator it5 = po8Var.n0;
            String str21 = po8Var.h0;
            x32.R(objX);
            int i25 = i24;
            d = d5;
            co8 co8Var3 = co8Var2;
            str3 = str21;
            jzVarI = jzVar;
            if (!((Boolean) objX).booleanValue()) {
                return p(str3, co8Var3, jzVarI, oc9Var4.a);
            }
            it2 = it5;
            i = i25;
            if (!it2.hasNext()) {
                oc9Var = (oc9) it2.next();
                qo8 qo8Var = new qo8((Object) this, (Object) oc9Var, (ek1) null, (byte) 0);
                po8Var.h0 = str3;
                po8Var.i0 = null;
                po8Var.j0 = null;
                po8Var.k0 = null;
                po8Var.l0 = null;
                po8Var.m0 = null;
                po8Var.n0 = it2;
                po8Var.o0 = oc9Var;
                po8Var.p0 = null;
                po8Var.q0 = null;
                po8Var.r0 = i;
                po8Var.s0 = d;
                po8Var.v0 = 2;
                double d6 = d;
                Object objX2 = c0a.x(25000L, qo8Var, po8Var);
                if (objX2 != obj) {
                    str8 = str3;
                    d = d6;
                    it3 = it2;
                    objX = objX2;
                    co8Var = (co8) objX;
                    if (co8Var == null || (jzVarI = w22.I(co8Var.b, d())) == null) {
                        it2 = it3;
                        str3 = str8;
                        if (!it2.hasNext()) {
                            return null;
                        }
                    } else {
                        String str202 = co8Var.i;
                        po8Var.h0 = str8;
                        po8Var.i0 = null;
                        po8Var.j0 = null;
                        po8Var.k0 = null;
                        po8Var.l0 = null;
                        po8Var.m0 = null;
                        po8Var.n0 = it3;
                        po8Var.o0 = oc9Var;
                        po8Var.p0 = co8Var;
                        po8Var.q0 = jzVarI;
                        po8Var.r0 = i;
                        po8Var.s0 = d;
                        po8Var.v0 = 3;
                        objE = e(jzVarI, str202, po8Var);
                        if (objE != obj) {
                            oc9 oc9Var5 = oc9Var;
                            co8Var3 = co8Var;
                            objX = objE;
                            i25 = i;
                            it5 = it3;
                            str3 = str8;
                            oc9Var4 = oc9Var5;
                            if (!((Boolean) objX).booleanValue()) {
                            }
                        }
                    }
                }
                return obj;
            }
        }
    }

    public final jz b(co8 co8Var) {
        co8Var.getClass();
        return w22.I(co8Var.b, (xn8) this.c.T0(dg6.d));
    }

    public final fa3 c() {
        fv5 fv5Var = fv5.a;
        boolean zB = fv5.b();
        aj0 aj0Var = this.c;
        return zB ? (fa3) aj0Var.T0(dg6.M) : (fa3) aj0Var.T0(dg6.L);
    }

    public final xn8 d() {
        du6 du6Var = dg6.b;
        aj0 aj0Var = this.c;
        xn8 xn8Var = (xn8) aj0Var.T0(du6Var);
        xn8 xn8Var2 = (xn8) aj0Var.T0(dg6.c);
        boolean zBooleanValue = ((Boolean) aj0Var.T0(dg6.e)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) aj0Var.T0(dg6.f)).booleanValue();
        fv5 fv5Var = fv5.a;
        boolean zB = fv5.b();
        xn8Var.getClass();
        xn8Var2.getClass();
        return (!zBooleanValue || (zBooleanValue2 && !zB)) ? zB ? xn8Var2 : xn8Var : xn8.Y;
    }

    public final Object e(jz jzVar, String str, fk1 fk1Var) {
        Long l = jzVar.e;
        if (l == null) {
            return Boolean.TRUE;
        }
        long jLongValue = l.longValue();
        if (jLongValue < 1100000) {
            return Boolean.TRUE;
        }
        px1 px1Var = w32.a;
        return rr5.x0(mw1.Z, new os6(jzVar, str, jLongValue, this, null, (byte) 1), fk1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, String str2, fk1 fk1Var) {
        ro8 ro8Var;
        oo8 oo8Var;
        String str3;
        String str4;
        oo8 oo8Var2;
        String str5;
        Object tg7Var;
        oo8 oo8Var3;
        String str6;
        String str7;
        String str8;
        xb8 xb8Var;
        String str9;
        oo8 oo8Var4;
        List list;
        Integer num;
        Object next;
        Object obj;
        Object obj2;
        Object next2;
        String str10 = str;
        if (fk1Var instanceof ro8) {
            ro8Var = (ro8) fk1Var;
            int i = ro8Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ro8Var.n0 = i - Integer.MIN_VALUE;
            } else {
                ro8Var = new ro8(this, fk1Var);
            }
        }
        Object objC = ro8Var.l0;
        int i2 = ro8Var.n0;
        ConcurrentHashMap concurrentHashMap = this.h;
        ConcurrentHashMap concurrentHashMap2 = this.j;
        Object obj3 = jm1.X;
        if (i2 == 0) {
            x32.R(objC);
            x50 x50Var = (x50) concurrentHashMap2.get(str10);
            if (x50Var != null) {
                return x50Var;
            }
            oo8Var = (oo8) concurrentHashMap.get(str10);
            if (oo8Var == null) {
                try {
                    vb8 vb8VarA = this.d.Y.a().A();
                    ro8Var.h0 = str10;
                    str3 = str2;
                    try {
                        ro8Var.i0 = str3;
                        ro8Var.j0 = oo8Var;
                        ro8Var.k0 = null;
                        ro8Var.n0 = 1;
                        objC = vb8VarA.c(str10, ro8Var);
                        if (objC != obj3) {
                            str4 = str10;
                            oo8Var2 = oo8Var;
                            str5 = str3;
                        }
                    } catch (Throwable th) {
                        th = th;
                        tg7Var = new tg7(th);
                        str4 = str10;
                        oo8Var2 = oo8Var;
                        str5 = str3;
                        if (tg7Var instanceof tg7) {
                        }
                        xb8Var = (xb8) tg7Var;
                        if (xb8Var != null) {
                        }
                        if (oo8Var2 != null) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str3 = str2;
                }
                return obj3;
            }
            str4 = str10;
            oo8Var2 = oo8Var;
            str5 = str2;
            if (oo8Var2 != null) {
                so8 so8Var = new so8(this, str4, null, (byte) 0);
                ro8Var.h0 = str4;
                ro8Var.i0 = str5;
                ro8Var.j0 = null;
                ro8Var.k0 = null;
                ro8Var.n0 = 2;
                objC = c0a.x(2500L, so8Var, ro8Var);
                if (objC != obj3) {
                    str7 = str5;
                    str8 = str4;
                    oo8Var3 = (oo8) objC;
                    String str11 = str8;
                    str5 = str7;
                    str6 = str11;
                    if (oo8Var3 == null) {
                    }
                }
                return obj3;
            }
            oo8Var3 = oo8Var2;
            str6 = str4;
            if (oo8Var3 == null) {
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    str7 = ro8Var.i0;
                    str8 = ro8Var.h0;
                    x32.R(objC);
                    oo8Var3 = (oo8) objC;
                    String str112 = str8;
                    str5 = str7;
                    str6 = str112;
                    if (oo8Var3 == null) {
                        Log.w("AuvalysStreams", "Hi-Fi: no title for " + str6 + ", YouTube plays it");
                        return null;
                    }
                    String str12 = oo8Var3.a;
                    String str13 = (String) i81.L0(oo8Var3.b);
                    if (str13 == null) {
                        str13 = "";
                    }
                    String string = rp8.D0(str12 + " " + str13).toString();
                    ro8Var.h0 = str6;
                    str9 = null;
                    ro8Var.i0 = null;
                    ro8Var.j0 = null;
                    ro8Var.k0 = oo8Var3;
                    ro8Var.n0 = 3;
                    Object objN = n(str5, string, ro8Var);
                    if (objN != obj3) {
                        oo8Var4 = oo8Var3;
                        objC = objN;
                        list = (List) objC;
                        if (list != null) {
                        }
                    }
                    return obj3;
                }
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oo8Var4 = ro8Var.k0;
                str6 = ro8Var.h0;
                x32.R(objC);
                str9 = null;
                list = (List) objC;
                if (list != null) {
                    return str9;
                }
                Integer num2 = oo8Var4.c;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    num = num2;
                    if (iIntValue <= 0) {
                        num = str9;
                    }
                }
                if (num != 0) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (it.hasNext()) {
                            int iAbs = Math.abs(((x50) next2).d - num.intValue());
                            do {
                                Object next3 = it.next();
                                int iAbs2 = Math.abs(((x50) next3).d - num.intValue());
                                if (iAbs > iAbs2) {
                                    next2 = next3;
                                    iAbs = iAbs2;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next2 = str9;
                    }
                    x50 x50Var2 = (x50) next2;
                    obj = (x50Var2 == null || Math.abs(x50Var2.d - num.intValue()) > 5) ? str9 : x50Var2;
                } else {
                    String strQ0 = i81.Q0(lo8.i(lo8.b(oo8Var4.a)), " ", null, null, null, 62);
                    if (strQ0.length() != 0) {
                        String str14 = (String) i81.L0(oo8Var4.b);
                        String strQ02 = str14 != null ? i81.Q0(lo8.i(str14), " ", null, null, null, 62) : str9;
                        String str15 = strQ02 != null ? strQ02 : "";
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = str9;
                                break;
                            }
                            next = it2.next();
                            x50 x50Var3 = (x50) next;
                            String strQ03 = i81.Q0(lo8.i(lo8.b(x50Var3.b)), " ", null, null, null, 62);
                            String strQ04 = i81.Q0(lo8.i(x50Var3.c), " ", null, null, null, 62);
                            if (strQ03.equals(strQ0) && (str15.length() == 0 || rp8.R(strQ04, str15, false) || (strQ04.length() > 0 && rp8.R(str15, strQ04, false)))) {
                                break;
                            }
                        }
                        obj = (x50) next;
                    }
                }
                if (obj != null) {
                    concurrentHashMap2.put(str6, obj);
                    obj2 = obj;
                } else {
                    obj2 = str9;
                }
                if (obj2 == null) {
                    Log.i("AuvalysStreams", "Hi-Fi: the server has no match for " + str6 + ", YouTube plays it");
                }
                return obj2;
            }
            oo8Var2 = ro8Var.j0;
            str5 = ro8Var.i0;
            str4 = ro8Var.h0;
            try {
                x32.R(objC);
            } catch (Throwable th3) {
                th = th3;
                str3 = str5;
                oo8Var = oo8Var2;
                str10 = str4;
                tg7Var = new tg7(th);
                str4 = str10;
                oo8Var2 = oo8Var;
                str5 = str3;
                if (tg7Var instanceof tg7) {
                }
                xb8Var = (xb8) tg7Var;
                if (xb8Var != null) {
                }
                if (oo8Var2 != null) {
                }
            }
        }
        tg7Var = (xb8) objC;
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        xb8Var = (xb8) tg7Var;
        if (xb8Var != null) {
            List listS0 = rp8.s0(xb8Var.c, new String[]{","}, 6);
            ArrayList arrayList = new ArrayList(j81.r0(listS0, 10));
            Iterator it3 = listS0.iterator();
            while (it3.hasNext()) {
                um2.u((String) it3.next(), arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj4 = arrayList.get(i3);
                i3++;
                if (((String) obj4).length() > 0) {
                    arrayList2.add(obj4);
                }
            }
            oo8 oo8Var5 = new oo8(xb8Var.g, xb8Var.b, arrayList2);
            concurrentHashMap.put(str4, oo8Var5);
            oo8Var2 = oo8Var5;
        }
        if (oo8Var2 != null) {
        }
    }

    public final void g(String str, boolean z) {
        mo8 mo8Var;
        str.getClass();
        synchronized (this.e) {
            mo8Var = (mo8) this.e.remove(str);
        }
        no8 no8Var = (no8) this.f.get(str);
        if (no8Var != null && !no8Var.a.d()) {
            this.f.remove(str);
        }
        if (!z || mo8Var == null) {
            return;
        }
        if (!tt3.o0(mo8Var.d, "auvalys-api")) {
            this.g.put(mo8Var.d, Long.valueOf(System.currentTimeMillis() + 300000));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap concurrentHashMap = this.o;
        final io8 io8Var = new io8(jCurrentTimeMillis);
        concurrentHashMap.compute(str, new BiFunction() { // from class: jo8
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return (g76) io8Var.l(obj, obj2);
            }
        });
    }

    public final void h(String str) {
        final byte b;
        synchronized (this.e) {
            Collection collectionKeySet = this.e.keySet();
            b = 2;
            final ub8 ub8Var = new ub8(str, b);
            final byte b2 = 0;
            collectionKeySet.removeIf(new Predicate() { // from class: ko8
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    byte b3 = b2;
                    ub8 ub8Var2 = (ub8) ub8Var;
                    switch (b3) {
                    }
                    return ((Boolean) ub8Var2.b(obj)).booleanValue();
                }
            });
        }
        Set setEntrySet = this.f.entrySet();
        final ub8 ub8Var2 = new ub8(str, (byte) 3);
        final byte b3 = 1;
        setEntrySet.removeIf(new Predicate() { // from class: ko8
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                byte b32 = b3;
                ub8 ub8Var22 = (ub8) ub8Var2;
                switch (b32) {
                }
                return ((Boolean) ub8Var22.b(obj)).booleanValue();
            }
        });
        this.j.clear();
        Set setKeySet = this.l.keySet();
        final ub8 ub8Var3 = new ub8(str, (byte) 4);
        setKeySet.removeIf(new Predicate() { // from class: ko8
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                byte b32 = b;
                ub8 ub8Var22 = (ub8) ub8Var3;
                switch (b32) {
                }
                return ((Boolean) ub8Var22.b(obj)).booleanValue();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, fk1 fk1Var) throws IOException {
        to8 to8Var;
        if (fk1Var instanceof to8) {
            to8Var = (to8) fk1Var;
            int i = to8Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                to8Var.k0 = i - Integer.MIN_VALUE;
            } else {
                to8Var = new to8(this, fk1Var);
            }
        }
        Object objX = to8Var.i0;
        jm1 jm1Var = jm1.X;
        int i2 = to8Var.k0;
        ek1 ek1Var = null;
        try {
            if (i2 == 0) {
                x32.R(objX);
                mo8 mo8VarO = o(str);
                if (mo8VarO != null) {
                    return mo8VarO;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                no8 no8Var = (no8) this.f.get(str);
                if (no8Var != null && !no8Var.a.d()) {
                    if (!no8Var.a.isCancelled()) {
                        Object objQ = no8Var.a.Q();
                        if (objQ instanceof lo3) {
                            qi0.p("This job has not completed yet");
                            return null;
                        }
                        hd1 hd1Var = objQ instanceof hd1 ? (hd1) objQ : null;
                        if ((hd1Var != null ? hd1Var.a : null) == null || jCurrentTimeMillis - no8Var.b > 30000) {
                            this.f.remove(str, no8Var);
                            no8Var = null;
                        }
                    }
                }
                if (no8Var == null) {
                    qz1 qz1VarV = rr5.v(this.i, null, new so8(str, this, null), 3);
                    no8 no8Var2 = new no8(qz1VarV);
                    qz1VarV.n0(new gs7((Object) no8Var2, (byte) 12));
                    no8 no8Var3 = (no8) this.f.putIfAbsent(str, no8Var2);
                    if (no8Var3 == null) {
                        no8Var3 = no8Var2;
                    }
                    if (no8Var3 != no8Var2) {
                        qz1VarV.j(null);
                    }
                    no8Var = no8Var3;
                }
                c07 c07Var = new c07((Object) no8Var, ek1Var, (byte) 7);
                to8Var.h0 = str;
                to8Var.k0 = 1;
                objX = c0a.x(20000L, c07Var, to8Var);
                if (objX == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = to8Var.h0;
                x32.R(objX);
            }
            mo8 mo8Var = (mo8) objX;
            if (mo8Var != null) {
                return mo8Var;
            }
            str.getClass();
            throw new u78(u06.n("waiting for the stream of ", str, " took too long"));
        } catch (CancellationException e) {
            zl1 zl1Var = to8Var.Y;
            zl1Var.getClass();
            if (!y12.k0(zl1Var)) {
                throw e;
            }
            ju1.q(u06.n("the stream lookup for ", str, " was cancelled"));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, fa3 fa3Var, fk1 fk1Var) {
        uo8 uo8Var;
        String str2;
        fa3 fa3Var2;
        String strC;
        int i;
        if (fk1Var instanceof uo8) {
            uo8Var = (uo8) fk1Var;
            int i2 = uo8Var.l0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uo8Var.l0 = i2 - Integer.MIN_VALUE;
            } else {
                uo8Var = new uo8(this, fk1Var);
            }
        }
        Object obj = uo8Var.j0;
        int i3 = uo8Var.l0;
        if (i3 == 0) {
            x32.R(obj);
            hr7 hr7Var = hr7.a;
            String strA = hr7Var.a();
            if (strA != null) {
                String strF = hr7Var.f();
                String strConcat = (strF == null || (strC = hr7Var.c("api.stream")) == null) ? null : strF.concat(strC);
                if (strConcat != null) {
                    uo8Var.h0 = fa3Var;
                    uo8Var.i0 = strConcat;
                    uo8Var.l0 = 1;
                    Object objL = l(str, strA, uo8Var);
                    Object obj2 = jm1.X;
                    if (objL == obj2) {
                        return obj2;
                    }
                    String str3 = strConcat;
                    obj = objL;
                    str2 = str3;
                    fa3Var2 = fa3Var;
                }
            }
            return null;
        }
        if (i3 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str2 = uo8Var.i0;
        fa3Var2 = uo8Var.h0;
        x32.R(obj);
        x50 x50Var = (x50) obj;
        if (x50Var != null) {
            int iB = fa3Var2.b();
            String str4 = fa3Var2 == fa3.Y ? "audio/mpeg" : "audio/flac";
            int iOrdinal = fa3Var2.ordinal();
            if (iOrdinal == 0) {
                i = 320000;
            } else if (iOrdinal == 1) {
                i = 1411200;
            } else {
                if (iOrdinal != 2) {
                    k91.d();
                    return null;
                }
                i = 4608000;
            }
            return new jz(iB, str4, i, str2 + x50Var.a + "?quality=" + fa3Var2.c(), null, new Integer(fa3Var2 == fa3.h0 ? 192000 : 44100), new Integer(2), fa3Var2.c());
        }
        return null;
    }

    public final boolean k(String str) {
        ConcurrentHashMap concurrentHashMap = this.o;
        g76 g76Var = (g76) concurrentHashMap.get(str);
        if (g76Var == null) {
            return false;
        }
        int iIntValue = ((Number) g76Var.X).intValue();
        if (System.currentTimeMillis() - ((Number) g76Var.Y).longValue() <= 600000) {
            return iIntValue >= 2;
        }
        concurrentHashMap.remove(str);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r4v0, types: [ap8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, t14] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, t14] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(String str, String str2, fk1 fk1Var) {
        vo8 vo8Var;
        if (fk1Var instanceof vo8) {
            vo8Var = (vo8) fk1Var;
            int i = vo8Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                vo8Var.l0 = i - Integer.MIN_VALUE;
            } else {
                vo8Var = new vo8(this, fk1Var);
            }
        }
        Object objH0 = vo8Var.j0;
        int i2 = vo8Var.l0;
        ?? r3 = this.n;
        try {
            if (i2 == 0) {
                x32.R(objH0);
                x50 x50Var = (x50) this.j.get(str);
                if (x50Var != null) {
                    return x50Var;
                }
                final zu7 zu7Var = new zu7((Object) this, (Object) str, (Object) str2, (byte) 8);
                Object objComputeIfAbsent = r3.computeIfAbsent(str, new Function() { // from class: ho8
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return (pz1) zu7Var.b(obj);
                    }
                });
                objComputeIfAbsent.getClass();
                pz1 pz1Var = (pz1) objComputeIfAbsent;
                vo8Var.h0 = str;
                vo8Var.i0 = pz1Var;
                vo8Var.l0 = 1;
                objH0 = pz1Var.h0(vo8Var);
                jm1 jm1Var = jm1.X;
                this = pz1Var;
                if (objH0 == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                pz1 pz1Var2 = vo8Var.i0;
                str = vo8Var.h0;
                x32.R(objH0);
                this = pz1Var2;
            }
            if (!this.d()) {
                r3.remove(str, this);
            }
            return objH0;
        } finally {
            if (!this.d()) {
                r3.remove(str, this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:81:0x0209, B:89:0x0229], limit reached: 123 */
    /* JADX WARN: Path cross not found for [B:89:0x0229, B:81:0x0209], limit reached: 123 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0281 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01dc A[LOOP:2: B:75:0x01da->B:76:0x01dc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023c A[LOOP:1: B:91:0x023a->B:92:0x023c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x013d -> B:95:0x0256). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x016d -> B:63:0x0174). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x0251 -> B:95:0x0256). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(String str, fk1 fk1Var) throws qv5 {
        xo8 xo8Var;
        String str2;
        List list;
        HashSet hashSet;
        int i;
        int i2;
        xo8 xo8Var2;
        String str3;
        ArrayList arrayList;
        String str4;
        Object obj;
        int size;
        int i3;
        int i4;
        lj9 e;
        String lowerCase;
        int size2;
        int i5;
        long j;
        String str5;
        int i6;
        String str6;
        jz jzVarI;
        int i7;
        int i8;
        String str7;
        mo8 mo8Var;
        String str8 = str;
        if (fk1Var instanceof xo8) {
            xo8Var = (xo8) fk1Var;
            int i9 = xo8Var.t0;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                xo8Var.t0 = i9 - Integer.MIN_VALUE;
            } else {
                xo8Var = new xo8(this, fk1Var);
            }
        }
        Object objQ = xo8Var.r0;
        int i10 = xo8Var.t0;
        ConcurrentHashMap concurrentHashMap = this.g;
        int i11 = 2;
        int i12 = 1;
        Object obj2 = jm1.X;
        if (i10 == 0) {
            x32.R(objQ);
            xo8Var.h0 = str8;
            xo8Var.t0 = 1;
            objQ = q(str8, xo8Var);
            if (objQ == obj2) {
                return obj2;
            }
        } else if (i10 == 1) {
            str8 = xo8Var.h0;
            x32.R(objQ);
        } else if (i10 == 2) {
            long j2 = xo8Var.q0;
            i2 = xo8Var.p0;
            int i13 = xo8Var.o0;
            arrayList = xo8Var.l0;
            str6 = xo8Var.k0;
            hashSet = xo8Var.j0;
            list = xo8Var.i0;
            str4 = xo8Var.h0;
            try {
                x32.R(objQ);
                j = j2;
                i6 = i13;
                str5 = str4;
                obj = obj2;
            } catch (lj9 e2) {
                e = e2;
                i = i13;
                obj = obj2;
                Locale locale = Locale.ROOT;
                str2 = e.X;
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
                if (!rp8.R(lowerCase, "age", false) || rp8.R(lowerCase, "sign in", false) || rp8.R(lowerCase, "login", false) || rp8.R(lowerCase, "umur", false) || rp8.R(lowerCase, "usia", false)) {
                    i = 1;
                }
                ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                size2 = arrayList.size();
                i5 = 0;
                while (i5 < size2) {
                    Object obj3 = arrayList.get(i5);
                    i5++;
                    arrayList2.add(((v21) obj3).a);
                }
                n81.v0(hashSet, arrayList2);
                xo8Var2 = xo8Var;
                str3 = str4;
                i4 = 1;
                i2 += i4;
                i12 = i4;
                i11 = 2;
                obj2 = obj;
                if (i2 >= i11) {
                }
            } catch (pa9 unused) {
                i = i13;
                obj = obj2;
                ArrayList arrayList3 = new ArrayList(j81.r0(arrayList, 10));
                size = arrayList.size();
                i3 = 0;
                while (i3 < size) {
                    Object obj4 = arrayList.get(i3);
                    i3++;
                    arrayList3.add(((v21) obj4).a);
                }
                n81.v0(hashSet, arrayList3);
                str2 = "clients did not answer in 25 s";
                xo8Var2 = xo8Var;
                str3 = str4;
                i4 = 1;
                i2 += i4;
                i12 = i4;
                i11 = 2;
                obj2 = obj;
                if (i2 >= i11) {
                }
            }
            co8 co8Var = (co8) objQ;
            jzVarI = w22.I(co8Var.b, d());
            if (jzVarI != null) {
            }
        } else {
            if (i10 != 3) {
                if (i10 != 4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i8 = xo8Var.o0;
                str7 = xo8Var.k0;
                str3 = xo8Var.h0;
                x32.R(objQ);
                i7 = 1;
                mo8Var = (mo8) objQ;
                if (mo8Var == null) {
                    return mo8Var;
                }
                throw new qv5(str3, str7, i8 != 0 ? i7 : 0);
            }
            int i14 = xo8Var.p0;
            i6 = xo8Var.o0;
            jzVarI = xo8Var.n0;
            co8 co8Var2 = xo8Var.m0;
            HashSet hashSet2 = xo8Var.j0;
            List list2 = xo8Var.i0;
            str5 = xo8Var.h0;
            x32.R(objQ);
            list = list2;
            obj = obj2;
            if (((Boolean) objQ).booleanValue()) {
                String str9 = co8Var2.h;
                concurrentHashMap.put(str9, new Long(System.currentTimeMillis() + 300000));
                hashSet2.add(str9);
                String str10 = str5;
                str2 = str9 + ": last byte refused";
                i = i6;
                xo8Var2 = xo8Var;
                str3 = str10;
                hashSet = hashSet2;
                i4 = 1;
                i2 = i14;
                i2 += i4;
                i12 = i4;
                i11 = 2;
                obj2 = obj;
                if (i2 >= i11) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        v21 v21Var = (v21) next;
                        Iterator it2 = it;
                        Object obj5 = obj2;
                        if (!hashSet.contains(v21Var.a)) {
                            if (i2 == 1) {
                                arrayList.add(next);
                            } else {
                                Long l = (Long) concurrentHashMap.get(v21Var.a);
                                if ((l != null ? l.longValue() : 0L) < jCurrentTimeMillis) {
                                }
                            }
                        }
                        it = it2;
                        obj2 = obj5;
                    }
                    Object obj6 = obj2;
                    if (arrayList.isEmpty()) {
                        obj = obj6;
                        i4 = 1;
                        i2 += i4;
                        i12 = i4;
                        i11 = 2;
                        obj2 = obj;
                        if (i2 >= i11) {
                        }
                    } else {
                        try {
                        } catch (lj9 e3) {
                            e = e3;
                            obj = obj6;
                            str4 = str3;
                            xo8Var = xo8Var2;
                            Locale locale2 = Locale.ROOT;
                            str2 = e.X;
                            lowerCase = str2.toLowerCase(locale2);
                            lowerCase.getClass();
                            if (!rp8.R(lowerCase, "age", false)) {
                            }
                            i = 1;
                            ArrayList arrayList22 = new ArrayList(j81.r0(arrayList, 10));
                            size2 = arrayList.size();
                            i5 = 0;
                            while (i5 < size2) {
                            }
                            n81.v0(hashSet, arrayList22);
                            xo8Var2 = xo8Var;
                            str3 = str4;
                            i4 = 1;
                            i2 += i4;
                            i12 = i4;
                            i11 = 2;
                            obj2 = obj;
                            if (i2 >= i11) {
                            }
                        } catch (pa9 unused2) {
                            obj = obj6;
                            str4 = str3;
                            xo8Var = xo8Var2;
                            ArrayList arrayList32 = new ArrayList(j81.r0(arrayList, 10));
                            size = arrayList.size();
                            i3 = 0;
                            while (i3 < size) {
                            }
                            n81.v0(hashSet, arrayList32);
                            str2 = "clients did not answer in 25 s";
                            xo8Var2 = xo8Var;
                            str3 = str4;
                            i4 = 1;
                            i2 += i4;
                            i12 = i4;
                            i11 = 2;
                            obj2 = obj;
                            if (i2 >= i11) {
                            }
                        }
                        qo8 qo8Var = new qo8(this, arrayList, str3, (ek1) null);
                        xo8Var2.h0 = str3;
                        xo8Var2.i0 = list;
                        xo8Var2.j0 = hashSet;
                        xo8Var2.k0 = str2;
                        xo8Var2.l0 = arrayList;
                        xo8Var2.m0 = null;
                        xo8Var2.n0 = null;
                        xo8Var2.o0 = i;
                        xo8Var2.p0 = i2;
                        xo8Var2.q0 = jCurrentTimeMillis;
                        xo8Var2.t0 = 2;
                        Object objW = c0a.w(25000L, qo8Var, xo8Var2);
                        obj = obj6;
                        if (objW == obj) {
                            return obj;
                        }
                        int i15 = i;
                        objQ = objW;
                        str6 = str2;
                        str5 = str3;
                        xo8Var = xo8Var2;
                        i6 = i15;
                        j = jCurrentTimeMillis;
                        try {
                        } catch (lj9 e4) {
                            e = e4;
                            i = i6;
                            str4 = str5;
                            Locale locale22 = Locale.ROOT;
                            str2 = e.X;
                            lowerCase = str2.toLowerCase(locale22);
                            lowerCase.getClass();
                            if (!rp8.R(lowerCase, "age", false)) {
                            }
                            i = 1;
                            ArrayList arrayList222 = new ArrayList(j81.r0(arrayList, 10));
                            size2 = arrayList.size();
                            i5 = 0;
                            while (i5 < size2) {
                            }
                            n81.v0(hashSet, arrayList222);
                            xo8Var2 = xo8Var;
                            str3 = str4;
                            i4 = 1;
                            i2 += i4;
                            i12 = i4;
                            i11 = 2;
                            obj2 = obj;
                            if (i2 >= i11) {
                            }
                        } catch (pa9 unused3) {
                            i = i6;
                            str4 = str5;
                            ArrayList arrayList322 = new ArrayList(j81.r0(arrayList, 10));
                            size = arrayList.size();
                            i3 = 0;
                            while (i3 < size) {
                            }
                            n81.v0(hashSet, arrayList322);
                            str2 = "clients did not answer in 25 s";
                            xo8Var2 = xo8Var;
                            str3 = str4;
                            i4 = 1;
                            i2 += i4;
                            i12 = i4;
                            i11 = 2;
                            obj2 = obj;
                            if (i2 >= i11) {
                            }
                        }
                        co8 co8Var3 = (co8) objQ;
                        jzVarI = w22.I(co8Var3.b, d());
                        if (jzVarI != null) {
                            hashSet.add(co8Var3.h);
                            i = i6;
                            i4 = 1;
                            xo8Var2 = xo8Var;
                            str3 = str5;
                            str2 = str6;
                            i2 += i4;
                            i12 = i4;
                            i11 = 2;
                            obj2 = obj;
                            if (i2 >= i11) {
                                Object obj7 = obj2;
                                i7 = i12;
                                xo8Var2.h0 = str3;
                                xo8Var2.i0 = null;
                                xo8Var2.j0 = null;
                                xo8Var2.k0 = str2;
                                xo8Var2.l0 = null;
                                xo8Var2.m0 = null;
                                xo8Var2.n0 = null;
                                xo8Var2.o0 = i;
                                xo8Var2.t0 = 4;
                                Object objA = a(str3, xo8Var2);
                                if (objA == obj7) {
                                    return obj7;
                                }
                                int i16 = i;
                                objQ = objA;
                                i8 = i16;
                                str7 = str2;
                                mo8Var = (mo8) objQ;
                                if (mo8Var == null) {
                                }
                            }
                        } else {
                            String str11 = co8Var3.i;
                            xo8Var.h0 = str5;
                            xo8Var.i0 = list;
                            xo8Var.j0 = hashSet;
                            xo8Var.k0 = null;
                            xo8Var.l0 = null;
                            xo8Var.m0 = co8Var3;
                            xo8Var.n0 = jzVarI;
                            xo8Var.o0 = i6;
                            xo8Var.p0 = i2;
                            xo8Var.q0 = j;
                            xo8Var.t0 = 3;
                            Object objE = e(jzVarI, str11, xo8Var);
                            if (objE == obj) {
                                return obj;
                            }
                            objQ = objE;
                            i14 = i2;
                            hashSet2 = hashSet;
                            co8Var2 = co8Var3;
                            if (((Boolean) objQ).booleanValue()) {
                                return p(str5, co8Var2, jzVarI, null);
                            }
                        }
                    }
                }
            }
        }
        mo8 mo8Var2 = (mo8) objQ;
        if (mo8Var2 != null) {
            return mo8Var2;
        }
        str2 = "no client gave audio";
        list = w21.d;
        hashSet = new HashSet();
        i = 0;
        i2 = 0;
        xo8Var2 = xo8Var;
        str3 = str8;
        if (i2 >= i11) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e9, code lost:
    
        if (r0 < 500) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a3 -> B:43:0x00d0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(String str, String str2, fk1 fk1Var) {
        yo8 yo8Var;
        ap8 ap8Var;
        int i;
        yo8 yo8Var2;
        String str3;
        String str4;
        int i2;
        String str5;
        String str6;
        String str7;
        String str8;
        int i3;
        String str9;
        String str10;
        int i4;
        int i5;
        if (fk1Var instanceof yo8) {
            yo8Var = (yo8) fk1Var;
            int i6 = yo8Var.m0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                yo8Var.m0 = i6 - Integer.MIN_VALUE;
                ap8Var = this;
            } else {
                ap8Var = this;
                yo8Var = new yo8(ap8Var, fk1Var);
            }
        }
        Object obj = yo8Var.k0;
        int i7 = yo8Var.m0;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i7 == 0) {
            x32.R(obj);
            i = 0;
            yo8Var2 = yo8Var;
            str3 = str;
            str4 = str2;
            if (i < 3) {
                if (i > 0) {
                    long j = q[i - 1];
                    yo8Var2.h0 = str3;
                    yo8Var2.i0 = str4;
                    yo8Var2.j0 = i;
                    yo8Var2.m0 = 1;
                    if (s38.z0(j, yo8Var2) != jm1Var) {
                        int i8 = i;
                        str10 = str4;
                        yo8Var = yo8Var2;
                        i4 = i8;
                        str9 = str3;
                        String str11 = str9;
                        str5 = str10;
                        str6 = str11;
                        i2 = i4;
                        wo8 wo8Var = new wo8(ap8Var, str6, str5, ek1Var, (byte) 1);
                        yo8Var.h0 = str6;
                        yo8Var.i0 = str5;
                        yo8Var.j0 = i2;
                        yo8Var.m0 = 2;
                        Object objW = c0a.w(7000L, wo8Var, yo8Var);
                        if (objW == jm1Var) {
                        }
                    }
                }
                str5 = str4;
                yo8Var = yo8Var2;
                i2 = i;
                str6 = str3;
                wo8 wo8Var2 = new wo8(ap8Var, str6, str5, ek1Var, (byte) 1);
                yo8Var.h0 = str6;
                yo8Var.i0 = str5;
                yo8Var.j0 = i2;
                yo8Var.m0 = 2;
                Object objW2 = c0a.w(7000L, wo8Var2, yo8Var);
                if (objW2 == jm1Var) {
                }
            }
            return null;
        }
        if (i7 != 1) {
            if (i7 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = yo8Var.j0;
            str8 = yo8Var.i0;
            str7 = yo8Var.h0;
            try {
                x32.R(obj);
                return obj;
            } catch (e50 e) {
                e = e;
                i5 = e.X;
                Log.w("AuvalysStreams", wl1.l("Auvalys search answered HTTP ", i5, " (try ", i3 + 1, "/3)"));
                if (i5 != 408) {
                    if (i5 != 429) {
                    }
                }
                yo8 yo8Var3 = yo8Var;
                str4 = str8;
                str3 = str7;
                i = i3 + 1;
                yo8Var2 = yo8Var3;
                ap8Var = this;
                if (i < 3) {
                }
                return null;
            } catch (IOException e2) {
                Log.w("AuvalysStreams", "Auvalys search failed (try " + (i3 + 1) + "/3): " + e2.getMessage());
                yo8 yo8Var32 = yo8Var;
                str4 = str8;
                str3 = str7;
                i = i3 + 1;
                yo8Var2 = yo8Var32;
                ap8Var = this;
                if (i < 3) {
                }
                return null;
            } catch (pa9 unused) {
                Log.w("AuvalysStreams", "Auvalys search timed out (try " + (i3 + 1) + "/3)");
                yo8 yo8Var322 = yo8Var;
                str4 = str8;
                str3 = str7;
                i = i3 + 1;
                yo8Var2 = yo8Var322;
                ap8Var = this;
                if (i < 3) {
                }
                return null;
            }
        }
        i4 = yo8Var.j0;
        str10 = yo8Var.i0;
        str9 = yo8Var.h0;
        x32.R(obj);
        String str112 = str9;
        str5 = str10;
        str6 = str112;
        i2 = i4;
        try {
        } catch (e50 e3) {
            e = e3;
            String str12 = str5;
            str7 = str6;
            str8 = str12;
            i3 = i2;
            i5 = e.X;
            Log.w("AuvalysStreams", wl1.l("Auvalys search answered HTTP ", i5, " (try ", i3 + 1, "/3)"));
            if (i5 != 408) {
            }
            yo8 yo8Var3222 = yo8Var;
            str4 = str8;
            str3 = str7;
            i = i3 + 1;
            yo8Var2 = yo8Var3222;
            ap8Var = this;
            if (i < 3) {
            }
            return null;
        } catch (IOException e4) {
            String str13 = str5;
            str7 = str6;
            str8 = str13;
            i3 = i2;
            Log.w("AuvalysStreams", "Auvalys search failed (try " + (i3 + 1) + "/3): " + e4.getMessage());
            yo8 yo8Var32222 = yo8Var;
            str4 = str8;
            str3 = str7;
            i = i3 + 1;
            yo8Var2 = yo8Var32222;
            ap8Var = this;
            if (i < 3) {
            }
            return null;
        } catch (pa9 unused2) {
            String str14 = str5;
            str7 = str6;
            str8 = str14;
            i3 = i2;
            Log.w("AuvalysStreams", "Auvalys search timed out (try " + (i3 + 1) + "/3)");
            yo8 yo8Var322222 = yo8Var;
            str4 = str8;
            str3 = str7;
            i = i3 + 1;
            yo8Var2 = yo8Var322222;
            ap8Var = this;
            if (i < 3) {
            }
            return null;
        }
        wo8 wo8Var22 = new wo8(ap8Var, str6, str5, ek1Var, (byte) 1);
        yo8Var.h0 = str6;
        yo8Var.i0 = str5;
        yo8Var.j0 = i2;
        yo8Var.m0 = 2;
        Object objW22 = c0a.w(7000L, wo8Var22, yo8Var);
        return objW22 == jm1Var ? jm1Var : objW22;
    }

    public final mo8 o(String str) {
        mo8 mo8Var;
        str.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.e) {
            mo8Var = (mo8) this.e.get(str);
        }
        if (mo8Var != null) {
            if (mo8Var.c - jCurrentTimeMillis <= 60000) {
                mo8Var = null;
            }
            if (mo8Var != null && (!((Boolean) this.c.T0(dg6.K)).booleanValue() || tt3.o0(mo8Var.d, "auvalys-api"))) {
                return mo8Var;
            }
        }
        return null;
    }

    public final mo8 p(String str, co8 co8Var, jz jzVar, String str2) {
        Boolean boolValueOf;
        boolean z;
        boolean z2;
        Long l = co8Var.c;
        mo8 mo8Var = new mo8(jzVar, co8Var.i, l != null ? l.longValue() * 1000 : System.currentTimeMillis() + 300000, co8Var.h);
        synchronized (this.e) {
            this.e.put(str, mo8Var);
        }
        vg2 vg2Var = vd8.a;
        Double d = co8Var.d;
        str.getClass();
        if (d != null && Math.abs(d.doubleValue()) <= Double.MAX_VALUE) {
            vd8.g.put(str, d);
        }
        jz jzVarI = w22.I(co8Var.b, xn8.X);
        if (jzVarI != null) {
            boolValueOf = Boolean.valueOf(jzVarI.a == jzVar.a);
        } else {
            boolValueOf = null;
        }
        ConcurrentHashMap concurrentHashMap = yf6.m;
        int i = jzVar.a;
        String str3 = jzVar.b;
        int i2 = jzVar.c;
        Integer num = jzVar.f;
        Long l2 = jzVar.e;
        String str4 = co8Var.h;
        Double d2 = co8Var.d;
        aj0 aj0Var = this.c;
        xn8 xn8Var = (xn8) aj0Var.T0(dg6.b);
        xn8 xn8Var2 = (xn8) aj0Var.T0(dg6.c);
        boolean zBooleanValue = ((Boolean) aj0Var.T0(dg6.e)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) aj0Var.T0(dg6.f)).booleanValue();
        fv5 fv5Var = fv5.a;
        boolean zB = fv5.b();
        xn8Var.getClass();
        xn8Var2.getClass();
        if (!zBooleanValue || (zBooleanValue2 && !zB)) {
            z = zBooleanValue2;
            z2 = false;
        } else {
            z = zBooleanValue2;
            z2 = true;
        }
        if (zBooleanValue && (!z || zB)) {
            xn8Var = xn8.Y;
        } else if (zB) {
            xn8Var = xn8Var2;
        }
        concurrentHashMap.put(str, new un8(i, str3, i2, num, l2, str4, d2, str2, new m17(zB, xn8Var, z2), boolValueOf));
        sj8 sj8Var = yf6.n;
        sj8Var.n(null, Long.valueOf(((Number) sj8Var.getValue()).longValue() + 1));
        rr5.Y(this.i, null, null, new cj((Object) this, (Object) str, (Object) jzVar, (Object) co8Var, (ek1) null, (byte) 26), 3);
        return mo8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(String str, fk1 fk1Var) {
        zo8 zo8Var;
        hr7 hr7Var;
        String strA;
        Object objL;
        String str2;
        String str3;
        String strC;
        int i;
        if (fk1Var instanceof zo8) {
            zo8Var = (zo8) fk1Var;
            int i2 = zo8Var.l0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zo8Var.l0 = i2 - Integer.MIN_VALUE;
            } else {
                zo8Var = new zo8(this, fk1Var);
            }
        }
        Object obj = zo8Var.j0;
        Object obj2 = jm1.X;
        int i3 = zo8Var.l0;
        if (i3 == 0) {
            x32.R(obj);
            if (((Boolean) this.c.T0(dg6.K)).booleanValue() && !k(str) && (strA = (hr7Var = hr7.a).a()) != null) {
                String strF = hr7Var.f();
                String strConcat = (strF == null || (strC = hr7Var.c("api.stream")) == null) ? null : strF.concat(strC);
                if (strConcat != null) {
                    zo8Var.h0 = str;
                    zo8Var.i0 = strConcat;
                    zo8Var.l0 = 1;
                    objL = l(str, strA, zo8Var);
                    if (objL == obj2) {
                        return obj2;
                    }
                    String str4 = strConcat;
                    str2 = str;
                    str3 = str4;
                }
            }
            return null;
        }
        if (i3 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str3 = zo8Var.i0;
        String str5 = zo8Var.h0;
        x32.R(obj);
        objL = obj;
        str2 = str5;
        x50 x50Var = (x50) objL;
        if (x50Var != null) {
            fa3 fa3VarC = c();
            int iB = fa3VarC.b();
            String str6 = fa3VarC == fa3.Y ? "audio/mpeg" : "audio/flac";
            int iOrdinal = fa3VarC.ordinal();
            if (iOrdinal == 0) {
                i = 320000;
            } else if (iOrdinal == 1) {
                i = 1411200;
            } else {
                if (iOrdinal != 2) {
                    k91.d();
                    return null;
                }
                i = 4608000;
            }
            int i4 = i;
            String str7 = str3 + x50Var.a + "?quality=" + fa3VarC.c();
            Integer num = new Integer(fa3VarC == fa3.h0 ? 192000 : 44100);
            jz jzVar = new jz(iB, str6, i4, str7, null, num, new Integer(2), fa3VarC.c());
            long jCurrentTimeMillis = System.currentTimeMillis() + 3600000;
            String strC2 = hr7.a.c("ua.plain");
            if (strC2 == null) {
                strC2 = "";
            }
            String str8 = strC2;
            mo8 mo8Var = new mo8(jzVar, str8, jCurrentTimeMillis, "auvalys-api");
            synchronized (this.e) {
                this.e.put(str2, mo8Var);
            }
            if (str6.equalsIgnoreCase("audio/flac") && !this.l.containsKey(str2)) {
                rr5.Y(this.i, null, null, new l5(this, str2, jzVar, str8, (ek1) null), 3);
            }
            yf6.m.put(str2, new un8(iB, str6, i4, num, null, "auvalys-api", null, null, null, Boolean.TRUE));
            sj8 sj8Var = yf6.n;
            sj8Var.n(null, new Long(((Number) sj8Var.getValue()).longValue() + 1));
            return mo8Var;
        }
        return null;
    }
}
