package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tr7 {
    public static final pr7 p = new pr7();
    public static final gd7 q = new gd7("[(\\[][^)\\]]*[)\\]]");
    public static final gd7 r = new gd7("\\b(official|video|music|mv|lyrics?|audio|hd|4k|visualizer)\\b");
    public static final List s = r55.Z("medley", "mashup", "mix", "nonstop", "non stop", "kompilasi", "compilation", "full", "album", "/");
    public final im1 a;
    public final bq b;
    public final aj0 c;
    public final aj0 d;
    public final e86 e;
    public final e86 f;
    public final e86 g;
    public final e86 h;
    public final e86 i;
    public final e86 j;
    public final e86 k;
    public yi8 l;
    public yi8 m;
    public yi8 n;
    public yd o;

    public tr7(bq bqVar, im1 im1Var) {
        bqVar.getClass();
        this.a = im1Var;
        this.b = bqVar;
        this.c = bqVar.f;
        this.d = bqVar.e;
        this.e = n62.N("");
        ge2 ge2Var = ge2.X;
        this.f = n62.N(new mr8(ge2Var, ge2Var, ge2Var, 24));
        this.g = n62.N(null);
        this.h = n62.N(xg7.Y);
        this.i = n62.N(gh7.a);
        this.j = n62.N(p12.X);
        this.k = n62.N(null);
    }

    public static ArrayList b(List list, xg7 xg7Var, bj1 bj1Var, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            sp5 sp5Var = (sp5) obj;
            if (bj1Var.b(sp5Var) && (xg7Var == xg7.h0 || !z || xg7Var != xg7.Z || !pr7.d(sp5Var))) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (hashSet.add(pr7.c((sp5) obj2))) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r12v8, types: [bj1, ek1, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [yt] */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [fv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, bj1 bj1Var, boolean z, boolean z2, fk1 fk1Var) {
        qr7 qr7Var;
        bj1 bj1Var2;
        Object objO1;
        boolean z3;
        boolean z4;
        LinkedHashMap linkedHashMap;
        ad7 ad7Var;
        ?? r3;
        ?? r2;
        sp5 sp5Var;
        LinkedHashMap linkedHashMap2;
        ad7 ad7Var2;
        Object obj;
        Object obj2;
        List list;
        Object next;
        List list2;
        Object obj3;
        int i;
        Object g76Var;
        List list3;
        Object obj4;
        String str2 = str;
        if (fk1Var instanceof qr7) {
            qr7Var = (qr7) fk1Var;
            int i2 = qr7Var.p0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qr7Var.p0 = i2 - Integer.MIN_VALUE;
            } else {
                qr7Var = new qr7(this, fk1Var);
            }
        }
        Object objX = qr7Var.n0;
        int i3 = qr7Var.p0;
        yg7 yg7Var = yg7.h0;
        oc9 oc9Var = null;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(objX);
            qr7Var.h0 = str2;
            bj1Var2 = bj1Var;
            qr7Var.i0 = bj1Var2;
            qr7Var.l0 = z;
            qr7Var.m0 = z2;
            qr7Var.p0 = 1;
            objO1 = this.c.o1(str2, mr7.ALL, z2, qr7Var);
            if (objO1 != jm1Var) {
                z3 = z2;
                z4 = z;
            }
            return jm1Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ad7Var2 = qr7Var.k0;
            linkedHashMap2 = qr7Var.j0;
            x32.R(objX);
            obj4 = null;
            ad7Var = ad7Var2;
            linkedHashMap = linkedHashMap2;
            r2 = (yt) objX;
            obj = obj4;
            if ((ad7Var.X instanceof yt) && (list3 = (List) linkedHashMap.get(yg7Var)) != null) {
                n81.x0(list3, new eg(ad7Var, (byte) 8));
            }
            ArrayList arrayList = new ArrayList();
            dg2 dg2Var = yg7.n0;
            dg2Var.getClass();
            u1 u1Var = new u1(dg2Var, (byte) 0);
            while (u1Var.hasNext()) {
                yg7 yg7Var2 = (yg7) u1Var.next();
                ?? r4 = (List) linkedHashMap.get(yg7Var2);
                if (r4 == null) {
                    g76Var = obj;
                } else {
                    if (r4.isEmpty()) {
                        r4 = obj;
                    }
                    if (r4 != null) {
                        g76Var = new g76(yg7Var2, i81.s1(r4));
                    }
                }
                if (g76Var != null) {
                    arrayList.add(g76Var);
                }
            }
            return new yd((sp5) ad7Var.X, r2, arrayList);
        }
        boolean z5 = qr7Var.m0;
        z4 = qr7Var.l0;
        bj1 bj1Var3 = qr7Var.i0;
        String str3 = qr7Var.h0;
        x32.R(objX);
        z3 = z5;
        str2 = str3;
        objO1 = objX;
        bj1Var2 = bj1Var3;
        ur7 ur7Var = (ur7) objO1;
        ArrayList arrayList2 = ur7Var.b;
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj5 = arrayList2.get(i4);
            i4++;
            n81.v0(arrayList3, ((m38) obj5).b);
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj6 = arrayList3.get(i5);
            i5++;
            oc9 oc9Var2 = oc9Var;
            if (bj1Var2.b((sp5) obj6)) {
                arrayList4.add(obj6);
            }
            oc9Var = oc9Var2;
        }
        oc9 oc9Var3 = oc9Var;
        HashSet hashSet = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList4.size();
        int i6 = 0;
        while (i6 < size3) {
            Object obj7 = arrayList4.get(i6);
            i6++;
            if (hashSet.add(pr7.c((sp5) obj7))) {
                arrayList5.add(obj7);
            }
        }
        linkedHashMap = new LinkedHashMap();
        int size4 = arrayList5.size();
        int i7 = 0;
        while (true) {
            yg7 yg7Var3 = yg7.Y;
            yg7 yg7Var4 = yg7.X;
            if (i7 < size4) {
                Object obj8 = arrayList5.get(i7);
                int i8 = i7 + 1;
                sp5 sp5Var2 = (sp5) obj8;
                sp5Var2.getClass();
                int i9 = size4;
                if (sp5Var2 instanceof oc9) {
                    oc9 oc9Var4 = (oc9) sp5Var2;
                    i = i8;
                    if (oc9Var4.k) {
                        yg7Var3 = yg7.k0;
                    } else if (!oc9Var4.h) {
                        yg7Var3 = yg7Var4;
                    }
                } else {
                    i = i8;
                    if (sp5Var2 instanceof bc) {
                        yg7Var3 = yg7.Z;
                    } else if (sp5Var2 instanceof yt) {
                        yg7Var3 = ((yt) sp5Var2).e ? yg7.l0 : yg7Var;
                    } else {
                        if (!(sp5Var2 instanceof nj6)) {
                            k91.d();
                            return oc9Var3;
                        }
                        yg7Var3 = ((nj6) sp5Var2).f ? yg7.j0 : yg7.i0;
                    }
                }
                Object arrayList6 = linkedHashMap.get(yg7Var3);
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                    linkedHashMap.put(yg7Var3, arrayList6);
                }
                ((Collection) arrayList6).add(sp5Var2);
                size4 = i9;
                i7 = i;
            } else {
                if (z4) {
                    linkedHashMap.remove(yg7Var3);
                    List list4 = (List) linkedHashMap.get(yg7Var4);
                    if (list4 != null) {
                        n81.x0(list4, new w14(1, p, pr7.class, "looksLikeVideo", "looksLikeVideo(Lcom/auvalys/engine/model/MusicItem;)Z", 0, (byte) 4));
                    }
                }
                Iterable iterable = (List) linkedHashMap.get(yg7Var4);
                if (iterable == null) {
                    iterable = ge2.X;
                }
                ArrayList arrayList7 = new ArrayList();
                for (Object obj9 : iterable) {
                    if (obj9 instanceof oc9) {
                        arrayList7.add(obj9);
                    }
                }
                ad7Var = new ad7();
                sp5 sp5Var3 = ur7Var.a;
                if (sp5Var3 == null || !bj1Var2.b(sp5Var3)) {
                    sp5Var3 = oc9Var3;
                }
                ad7Var.X = sp5Var3;
                if ((sp5Var3 instanceof oc9) && !((oc9) sp5Var3).k) {
                    if (z4 && pr7.d(sp5Var3)) {
                        Object objE = pr7.e((oc9) ad7Var.X, arrayList7);
                        if (objE == null) {
                            objE = (sp5) i81.L0(arrayList7);
                        }
                        ad7Var.X = objE;
                    }
                    if (ad7Var.X instanceof oc9) {
                        str2.getClass();
                        List<String> list5 = s;
                        if (list5 == null || !list5.isEmpty()) {
                            for (String str4 : list5) {
                                String lowerCase = str2.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                if (rp8.R(lowerCase, str4, false)) {
                                    break;
                                }
                            }
                            if (pr7.b((oc9) ad7Var.X, arrayList7)) {
                                int size5 = arrayList7.size();
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= size5) {
                                        obj3 = oc9Var3;
                                        break;
                                    }
                                    obj3 = arrayList7.get(i10);
                                    i10++;
                                    oc9 oc9Var5 = (oc9) obj3;
                                    String str5 = oc9Var5.a;
                                    Object obj10 = ad7Var.X;
                                    obj10.getClass();
                                    if (!tt3.o0(str5, ((oc9) obj10).a) && !pr7.b(oc9Var5, arrayList7)) {
                                        break;
                                    }
                                }
                                Object obj11 = (oc9) obj3;
                                if (obj11 == null) {
                                    obj11 = (sp5) ad7Var.X;
                                }
                                ad7Var.X = obj11;
                            }
                        } else if (pr7.b((oc9) ad7Var.X, arrayList7)) {
                        }
                    }
                }
                Object obj12 = ad7Var.X;
                oc9 oc9Var6 = obj12 instanceof oc9 ? (oc9) obj12 : oc9Var3;
                if (oc9Var6 != null && (list2 = (List) linkedHashMap.get(yg7Var4)) != null) {
                    n81.x0(list2, new xn6(oc9Var6, (byte) 29));
                }
                Object obj13 = ad7Var.X;
                oc9 oc9Var7 = obj13 instanceof oc9 ? (oc9) obj13 : oc9Var3;
                if (oc9Var7 == null || (list = oc9Var7.c) == null) {
                    r3 = oc9Var3;
                } else {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = oc9Var3;
                            break;
                        }
                        next = it.next();
                        if (((fv) next).b != null) {
                            break;
                        }
                    }
                    r3 = (fv) next;
                }
                if (r3 != 0) {
                    List list6 = (List) linkedHashMap.get(yg7Var);
                    if (list6 != null) {
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj14 : list6) {
                            if (obj14 instanceof yt) {
                                arrayList8.add(obj14);
                            }
                        }
                        int size6 = arrayList8.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 >= size6) {
                                obj2 = oc9Var3;
                                break;
                            }
                            obj2 = arrayList8.get(i11);
                            i11++;
                            if (tt3.o0(((yt) obj2).a, r3.b)) {
                                break;
                            }
                        }
                        sp5Var = (yt) obj2;
                    } else {
                        sp5Var = oc9Var3;
                    }
                    if (sp5Var != null) {
                        if (list6 != null) {
                            list6.remove(sp5Var);
                        }
                        r2 = sp5Var;
                        obj = oc9Var3;
                    } else {
                        ?? r12 = oc9Var3;
                        ys5 ys5Var = new ys5((Object) this, (Object) r3, (ek1) r12, (byte) 24);
                        qr7Var.h0 = r12;
                        qr7Var.i0 = r12;
                        qr7Var.j0 = linkedHashMap;
                        qr7Var.k0 = ad7Var;
                        qr7Var.l0 = z4;
                        qr7Var.m0 = z3;
                        qr7Var.p0 = 2;
                        objX = c0a.x(4000L, ys5Var, qr7Var);
                        if (objX != jm1Var) {
                            linkedHashMap2 = linkedHashMap;
                            ad7Var2 = ad7Var;
                            obj4 = r12;
                        }
                    }
                } else {
                    Object obj15 = oc9Var3;
                    r2 = obj15;
                    obj = obj15;
                }
            }
        }
    }

    public final xg7 c() {
        return (xg7) this.h.getValue();
    }

    public final mr8 d() {
        return (mr8) this.f.getValue();
    }

    public final String e() {
        return (String) this.e.getValue();
    }

    public final void f() {
        hh7 hh7Var;
        String str = (String) this.g.getValue();
        if (str == null) {
            return;
        }
        xg7 xg7VarC = c();
        yi8 yi8Var = this.n;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        aj0 aj0Var = this.d;
        aj0Var.getClass();
        bj1 bj1Var = new bj1(((Boolean) aj0Var.T0(ij1.c)).booleanValue(), ((Boolean) aj0Var.T0(ij1.d)).booleanValue(), ((Boolean) aj0Var.T0(ij1.g)).booleanValue());
        boolean zBooleanValue = ((Boolean) this.d.T0(ij1.e)).booleanValue();
        boolean z = !((Boolean) this.d.T0(i2a.b)).booleanValue();
        String str2 = str + "|" + xg7VarC + "|" + bj1Var + "|" + zBooleanValue;
        synchronized (or7.a) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                LinkedHashMap linkedHashMap = rp8.R(str2, "|ALL|", false) ? or7.b : or7.c;
                nr7 nr7Var = (nr7) linkedHashMap.get(str2);
                if (nr7Var != null) {
                    if (jCurrentTimeMillis - nr7Var.b > 300000) {
                        linkedHashMap.remove(str2);
                    } else {
                        hh7Var = nr7Var.a;
                    }
                }
                hh7Var = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        e86 e86Var = this.i;
        if (hh7Var == null) {
            e86Var.setValue(gh7.a);
            this.n = rr5.Y(this.a, null, null, new f04(this, xg7VarC, str, bj1Var, zBooleanValue, z, str2, (ek1) null), 3);
        } else {
            e86Var.setValue(hh7Var);
            if (hh7Var instanceof dh7) {
                this.o = ((dh7) hh7Var).a;
            }
        }
    }

    public final void g() {
        yi8 yi8Var = this.l;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.l = rr5.Y(this.a, null, null, new re((Object) this, (Object) e(), ek1Var, (byte) 18), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if (r7 == r3) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007d, code lost:
    
        if (r7 == r3) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009d, code lost:
    
        if (r7 == r3) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00eb, code lost:
    
        if (r7 == r3) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00fa, code lost:
    
        if (r7 == r3) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v1, types: [aj0] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(bk4 bk4Var, fk1 fk1Var) {
        sr7 sr7Var;
        Object tg7Var;
        String str;
        ?? r6;
        bk4 bk4Var2;
        ?? r62;
        if (fk1Var instanceof sr7) {
            sr7Var = (sr7) fk1Var;
            int i = sr7Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                sr7Var.k0 = i - Integer.MIN_VALUE;
            } else {
                sr7Var = new sr7(this, fk1Var);
            }
        }
        Object objW0 = sr7Var.i0;
        int i2 = sr7Var.k0;
        ?? r5 = this.c;
        jm1 jm1Var = jm1.X;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
            bk4Var2 = bk4Var;
        }
        switch (i2) {
            case 0:
                x32.R(objW0);
                if (bk4Var instanceof ak4) {
                    String str2 = ((ak4) bk4Var).a;
                    sr7Var.k0 = 1;
                    objW0 = r5.t1(str2, sr7Var);
                    break;
                } else {
                    boolean z = bk4Var instanceof vj4;
                    if (z || (bk4Var instanceof wj4)) {
                        vj4 vj4Var = z ? (vj4) bk4Var : null;
                        if (vj4Var != null) {
                            r62 = vj4Var.a;
                        } else {
                            bk4Var.getClass();
                            r62 = ((wj4) bk4Var).a;
                        }
                        if (zp8.N(r62, "OLAK5uy_", false)) {
                            sr7Var.h0 = r62;
                            sr7Var.k0 = 2;
                            objW0 = r5.V(r62, sr7Var);
                            bk4Var = r62;
                            if (objW0 == jm1Var) {
                            }
                            tg7Var = (String) objW0;
                            bk4Var2 = bk4Var;
                            if (tg7Var instanceof tg7) {
                                tg7Var = null;
                            }
                            str = (String) tg7Var;
                            r6 = bk4Var2;
                            sr7Var.h0 = null;
                            if (str == null) {
                                sr7Var.k0 = 4;
                                objW0 = r5.W0(r6, sr7Var);
                                break;
                            } else {
                                sr7Var.k0 = 3;
                                objW0 = r5.U(str, sr7Var);
                                break;
                            }
                        } else {
                            str = null;
                            r6 = r62;
                            sr7Var.h0 = null;
                            if (str == null) {
                            }
                        }
                    } else {
                        if (!(bk4Var instanceof uj4)) {
                            if (bk4Var instanceof tj4) {
                                String str3 = ((tj4) bk4Var).a;
                                if (zp8.N(str3, "MPREb_", false)) {
                                    sr7Var.k0 = 6;
                                    objW0 = r5.U(str3, sr7Var);
                                    break;
                                }
                            }
                            return null;
                        }
                        String str4 = ((uj4) bk4Var).a;
                        sr7Var.k0 = 5;
                        objW0 = r5.W(str4, sr7Var);
                        break;
                    }
                }
                return jm1Var;
            case 1:
                x32.R(objW0);
                return (sp5) objW0;
            case 2:
                ?? r63 = sr7Var.h0;
                x32.R(objW0);
                bk4Var = r63;
                tg7Var = (String) objW0;
                bk4Var2 = bk4Var;
                if (tg7Var instanceof tg7) {
                }
                str = (String) tg7Var;
                r6 = bk4Var2;
                sr7Var.h0 = null;
                if (str == null) {
                }
                return jm1Var;
            case 3:
                x32.R(objW0);
                return ((gc) objW0).a;
            case 4:
                x32.R(objW0);
                return ((pk6) objW0).a;
            case 5:
                x32.R(objW0);
                return ((lu) objW0).a;
            case 6:
                x32.R(objW0);
                return ((gc) objW0).a;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public final void i() {
        yi8 yi8Var = this.m;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        String string = rp8.D0(e()).toString();
        if (string.length() == 0) {
            this.k.setValue(null);
        } else {
            this.m = rr5.Y(this.a, null, null, new gb(string, this, (ek1) null), 3);
        }
    }

    public final void j(String str) {
        String string = rp8.D0(str).toString();
        if (string.length() == 0) {
            return;
        }
        this.e.setValue(string);
        this.g.setValue(string);
        this.h.setValue(xg7.Y);
        this.o = null;
        f();
    }

    public final void k(mr8 mr8Var) {
        this.f.setValue(mr8Var);
    }

    public final void l(String str) {
        str.getClass();
        this.e.setValue(str);
        g();
        if (((qs7) this.d.T0(vr7.a)) == qs7.Y) {
            i();
        }
    }
}
