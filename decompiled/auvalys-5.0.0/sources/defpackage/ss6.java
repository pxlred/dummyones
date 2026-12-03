package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ss6 extends vt8 implements v13 {
    public vb8 i0;
    public ad7 j0;
    public Collection k0;
    public Iterator l0;
    public ad7 m0;
    public int n0;
    public byte o0;
    public /* synthetic */ Object p0;
    public final /* synthetic */ it6 q0;
    public final /* synthetic */ List r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss6(it6 it6Var, List list, ek1 ek1Var) {
        super(2, ek1Var);
        this.q0 = it6Var;
        this.r0 = list;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ss6) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        ss6 ss6Var = new ss6(this.q0, this.r0, ek1Var);
        ss6Var.p0 = obj;
        return ss6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0067, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x014f -> B:54:0x0151). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        vb8 vb8VarA;
        ad7 ad7Var;
        int i;
        vb8 vb8Var;
        ad7 ad7Var2;
        Collection collection;
        Iterator it;
        ad7 ad7Var3;
        int i2;
        Throwable th;
        Iterator it2;
        ad7 ad7Var4;
        Collection arrayList;
        vb8 vb8Var2;
        Object obj2;
        tr6 tr6Var;
        Object objC;
        boolean zHasNext;
        im1 im1Var = (im1) this.p0;
        byte b = this.o0;
        List list = this.r0;
        byte b2 = 1;
        if (b == 0) {
            x32.R(obj);
            vb8VarA = y76.D(this.q0.b).a().A();
            ad7Var = new ad7();
            i = 0;
            arrayList = new ArrayList();
            it2 = list.iterator();
            vb8Var2 = vb8VarA;
            ad7Var4 = ad7Var;
            zHasNext = it2.hasNext();
            jm1 jm1Var = jm1.X;
            if (zHasNext) {
            }
            return jm1Var;
        }
        if (b == 1) {
            i2 = this.n0;
            ad7Var3 = this.m0;
            it = this.l0;
            collection = this.k0;
            ad7Var2 = this.j0;
            vb8Var = this.i0;
            try {
                x32.R(obj);
                objC = obj;
            } catch (Throwable th2) {
                th = th2;
                Object tg7Var = new tg7(th);
                ad7 ad7Var5 = ad7Var3;
                i = i2;
                ad7Var = ad7Var2;
                it2 = it;
                ad7Var4 = ad7Var5;
                vb8 vb8Var3 = vb8Var;
                arrayList = collection;
                vb8Var2 = vb8Var3;
                obj2 = tg7Var;
                if (obj2 instanceof tg7) {
                }
                xb8 xb8Var = (xb8) obj2;
                if (xb8Var == null) {
                }
                if (tr6Var == null) {
                }
                zHasNext = it2.hasNext();
                jm1 jm1Var2 = jm1.X;
                if (zHasNext) {
                }
                return jm1Var2;
            }
            obj2 = (xb8) objC;
            ad7 ad7Var6 = ad7Var3;
            i = i2;
            ad7Var = ad7Var2;
            it2 = it;
            ad7Var4 = ad7Var6;
            vb8 vb8Var4 = vb8Var;
            arrayList = collection;
            vb8Var2 = vb8Var4;
            if (obj2 instanceof tg7) {
            }
            xb8 xb8Var2 = (xb8) obj2;
            if (xb8Var2 == null) {
            }
            if (tr6Var == null) {
            }
            zHasNext = it2.hasNext();
            jm1 jm1Var22 = jm1.X;
            if (zHasNext) {
            }
            return jm1Var22;
        }
        if (b != 2) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i3 = this.n0;
        ad7Var = this.j0;
        vb8 vb8Var5 = this.i0;
        x32.R(obj);
        i = i3;
        vb8VarA = vb8Var5;
        char c = 2;
        b2 = 1;
        arrayList = new ArrayList();
        it2 = list.iterator();
        vb8Var2 = vb8VarA;
        ad7Var4 = ad7Var;
        zHasNext = it2.hasNext();
        jm1 jm1Var222 = jm1.X;
        if (zHasNext) {
            String str = (String) it2.next();
            try {
            } catch (Throwable th3) {
                th = th3;
                Iterator it3 = it2;
                ad7Var2 = ad7Var;
                i2 = i;
                ad7Var3 = ad7Var4;
                it = it3;
                Collection collection2 = arrayList;
                vb8Var = vb8Var2;
                collection = collection2;
                Object tg7Var2 = new tg7(th);
                ad7 ad7Var52 = ad7Var3;
                i = i2;
                ad7Var = ad7Var2;
                it2 = it;
                ad7Var4 = ad7Var52;
                vb8 vb8Var32 = vb8Var;
                arrayList = collection;
                vb8Var2 = vb8Var32;
                obj2 = tg7Var2;
                if (obj2 instanceof tg7) {
                }
                xb8 xb8Var22 = (xb8) obj2;
                if (xb8Var22 == null) {
                }
                if (tr6Var == null) {
                }
                zHasNext = it2.hasNext();
                jm1 jm1Var2222 = jm1.X;
                if (zHasNext) {
                }
                return jm1Var2222;
            }
            this.p0 = im1Var;
            this.i0 = vb8Var2;
            this.j0 = ad7Var;
            this.k0 = arrayList;
            this.l0 = it2;
            this.m0 = ad7Var4;
            this.n0 = i;
            this.o0 = b2;
            objC = vb8Var2.c(str, this);
            if (objC != jm1Var2222) {
                Iterator it4 = it2;
                ad7Var2 = ad7Var;
                i2 = i;
                ad7Var3 = ad7Var4;
                it = it4;
                Collection collection3 = arrayList;
                vb8Var = vb8Var2;
                collection = collection3;
                obj2 = (xb8) objC;
                ad7 ad7Var62 = ad7Var3;
                i = i2;
                ad7Var = ad7Var2;
                it2 = it;
                ad7Var4 = ad7Var62;
                vb8 vb8Var42 = vb8Var;
                arrayList = collection;
                vb8Var2 = vb8Var42;
                if (obj2 instanceof tg7) {
                    obj2 = null;
                }
                xb8 xb8Var222 = (xb8) obj2;
                tr6Var = xb8Var222 == null ? new tr6(xb8Var222.a, xb8Var222.b, xb8Var222.c, xb8Var222.h, xb8Var222.g) : null;
                if (tr6Var == null) {
                    arrayList.add(tr6Var);
                    b2 = 1;
                } else {
                    b2 = 1;
                }
                zHasNext = it2.hasNext();
                jm1 jm1Var22222 = jm1.X;
                if (zHasNext) {
                    List list2 = (List) arrayList;
                    int iG0 = r65.g0(j81.r0(list2, 10));
                    if (iG0 < 16) {
                        iG0 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
                    for (Object obj3 : list2) {
                        linkedHashMap.put(((tr6) obj3).a, obj3);
                    }
                    ad7Var4.X = linkedHashMap;
                    if (((Map) ad7Var.X).size() != list.size()) {
                        int i4 = i + 1;
                        if (i < 6) {
                            this.p0 = im1Var;
                            this.i0 = vb8Var2;
                            this.j0 = ad7Var;
                            this.k0 = null;
                            this.l0 = null;
                            this.m0 = null;
                            this.n0 = i4;
                            c = 2;
                            this.o0 = (byte) 2;
                            if (s38.z0(500L, this) != jm1Var22222) {
                                i = i4;
                                vb8VarA = vb8Var2;
                                b2 = 1;
                                arrayList = new ArrayList();
                                it2 = list.iterator();
                                vb8Var2 = vb8VarA;
                                ad7Var4 = ad7Var;
                                zHasNext = it2.hasNext();
                                jm1 jm1Var222222 = jm1.X;
                                if (zHasNext) {
                                }
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        tr6 tr6Var2 = (tr6) ((Map) ad7Var.X).get((String) it5.next());
                        if (tr6Var2 != null) {
                            arrayList2.add(tr6Var2);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList2.get(i5);
                        i5++;
                        if (hashSet.add(((tr6) obj4).a)) {
                            arrayList3.add(obj4);
                        }
                    }
                    return arrayList3;
                }
            }
        }
        return jm1Var222222;
    }
}
