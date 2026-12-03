package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i10 extends vt8 implements h13 {
    public HashSet i0;
    public m10 j0;
    public int k0;
    public byte l0;
    public final /* synthetic */ m10 m0;
    public final /* synthetic */ List n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i10(m10 m10Var, List list, ek1 ek1Var) {
        super(1, ek1Var);
        this.m0 = m10Var;
        this.n0 = list;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        return new i10(this.m0, this.n0, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0190, code lost:
    
        if (r0 != r9) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba A[LOOP:0: B:27:0x00b4->B:29:0x00ba, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015c  */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Throwable, java.util.HashSet] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objV;
        HashSet hashSet;
        Object objV2;
        Iterator it;
        int size;
        int i;
        int size2;
        int i2;
        int size3;
        int i3;
        int i4;
        int size4;
        int i5;
        Object objX;
        m10 m10Var = this.m0;
        ka4 ka4Var = m10Var.b;
        byte b = this.l0;
        Object obj2 = null;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.l0 = (byte) 1;
            objV = sd0.V(this, new n15((byte) 28), ((ej5) ka4Var.Z).a, true, false);
            if (objV != jm1Var) {
            }
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
            objV = obj;
        } else {
            if (b != 2) {
                if (b != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i6 = this.k0;
                m10 m10Var2 = this.j0;
                x32.R(obj);
                i4 = i6;
                m10Var = m10Var2;
                objX = obj;
                m10Var.y = ((Number) objX).intValue() + i4;
                return dj9.a;
            }
            HashSet hashSet2 = this.i0;
            x32.R(obj);
            hashSet = hashSet2;
            objV2 = obj;
            Long l = (Long) objV2;
            long jLongValue = l == null ? l.longValue() : m10Var.h;
            List list = this.n0;
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                um2.u((String) it.next(), arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            size = arrayList.size();
            i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                String str = (String) obj3;
                if (str.length() > 0 && str.length() <= 500) {
                    arrayList2.add(obj3);
                }
            }
            HashSet hashSet3 = new HashSet();
            ArrayList arrayList3 = new ArrayList();
            size2 = arrayList2.size();
            i2 = 0;
            while (i2 < size2) {
                Object obj4 = arrayList2.get(i2);
                i2++;
                Object obj5 = obj2;
                String lowerCase = ((String) obj4).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (hashSet3.add(lowerCase)) {
                    arrayList3.add(obj4);
                }
                obj2 = obj5;
            }
            ?? r18 = obj2;
            ArrayList arrayList4 = new ArrayList();
            size3 = arrayList3.size();
            i3 = 0;
            while (i3 < size3) {
                Object obj6 = arrayList3.get(i3);
                i3++;
                String lowerCase2 = ((String) obj6).toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                if (!hashSet.contains(lowerCase2)) {
                    arrayList4.add(obj6);
                }
            }
            i4 = m10Var.y;
            ArrayList arrayList5 = new ArrayList(j81.r0(arrayList4, 10));
            size4 = arrayList4.size();
            int i7 = 0;
            i5 = 0;
            while (i5 < size4) {
                Object obj7 = arrayList4.get(i5);
                i5++;
                int i8 = i7 + 1;
                if (i7 < 0) {
                    r55.l0();
                    throw r18;
                }
                arrayList5.add(new wr7((String) obj7, (jLongValue - 1) - i7));
                size4 = size4;
                i7 = i8;
            }
            this.i0 = r18;
            this.j0 = m10Var;
            this.k0 = i4;
            this.l0 = (byte) 3;
            objX = ka4Var.X(arrayList5, this);
        }
        hashSet = new HashSet();
        Iterator it2 = ((Iterable) objV).iterator();
        while (it2.hasNext()) {
            String lowerCase3 = rp8.D0((String) it2.next()).toString().toLowerCase(Locale.ROOT);
            lowerCase3.getClass();
            hashSet.add(lowerCase3);
        }
        this.i0 = hashSet;
        this.l0 = (byte) 2;
        objV2 = sd0.V(this, new n15((byte) 26), ((ej5) ka4Var.Z).a, true, false);
        if (objV2 != jm1Var) {
            Long l2 = (Long) objV2;
            if (l2 == null) {
            }
            List list2 = this.n0;
            ArrayList arrayList6 = new ArrayList(j81.r0(list2, 10));
            it = list2.iterator();
            while (it.hasNext()) {
            }
            ArrayList arrayList22 = new ArrayList();
            size = arrayList6.size();
            i = 0;
            while (i < size) {
            }
            HashSet hashSet32 = new HashSet();
            ArrayList arrayList32 = new ArrayList();
            size2 = arrayList22.size();
            i2 = 0;
            while (i2 < size2) {
            }
            ?? r182 = obj2;
            ArrayList arrayList42 = new ArrayList();
            size3 = arrayList32.size();
            i3 = 0;
            while (i3 < size3) {
            }
            i4 = m10Var.y;
            ArrayList arrayList52 = new ArrayList(j81.r0(arrayList42, 10));
            size4 = arrayList42.size();
            int i72 = 0;
            i5 = 0;
            while (i5 < size4) {
            }
            this.i0 = r182;
            this.j0 = m10Var;
            this.k0 = i4;
            this.l0 = (byte) 3;
            objX = ka4Var.X(arrayList52, this);
        }
        return jm1Var;
    }
}
