package defpackage;

import java.io.Serializable;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ng4 extends vt8 implements a23 {
    public /* synthetic */ List i0;
    public /* synthetic */ g76 j0;
    public /* synthetic */ g76 k0;
    public /* synthetic */ g76 l0;
    public /* synthetic */ g76 m0;
    public final /* synthetic */ fh4 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng4(fh4 fh4Var, ek1 ek1Var) {
        super(6, ek1Var);
        this.n0 = fh4Var;
    }

    @Override // defpackage.a23
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        ng4 ng4Var = new ng4(this.n0, (ek1) serializable);
        ng4Var.i0 = (List) obj;
        ng4Var.j0 = (g76) obj2;
        ng4Var.k0 = (g76) obj3;
        ng4Var.l0 = (g76) obj4;
        ng4Var.m0 = (g76) obj5;
        return ng4Var.q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        km6 km6Var;
        Comparator d12Var;
        List list = this.i0;
        g76 g76Var = this.j0;
        g76 g76Var2 = this.k0;
        g76 g76Var3 = this.l0;
        g76 g76Var4 = this.m0;
        x32.R(obj);
        List<dc> list2 = (List) g76Var.X;
        List list3 = (List) g76Var.Y;
        zd zdVar = (zd) g76Var2.X;
        boolean zBooleanValue = ((Boolean) g76Var2.Y).booleanValue();
        String str = (String) g76Var3.X;
        List list4 = (List) g76Var3.Y;
        boolean zBooleanValue2 = ((Boolean) g76Var4.X).booleanValue();
        boolean zBooleanValue3 = ((Boolean) g76Var4.Y).booleanValue();
        ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
        for (dc dcVar : list2) {
            String str2 = dcVar.a;
            String str3 = dcVar.b;
            String str4 = dcVar.c;
            String str5 = dcVar.f;
            List list5 = list3;
            Integer num = dcVar.e;
            Integer num2 = dcVar.h;
            int iIntValue = num2 != null ? num2.intValue() : 0;
            Long l = dcVar.i;
            boolean z = l != null;
            long jLongValue = l != null ? l.longValue() : 0L;
            List list6 = list4;
            boolean z2 = zBooleanValue3;
            arrayList.add(new ec(str2, str3, str4, str5, num, iIntValue, 0L, 0L, false, z, jLongValue, dcVar.j, x42.X));
            list4 = list6;
            list3 = list5;
            zBooleanValue3 = z2;
        }
        List list7 = list3;
        List list8 = list4;
        boolean z3 = zBooleanValue3;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list7) {
            String str6 = ((bu) obj2).a;
            str6.getClass();
            if (zp8.N(str6, "UC", false) || zp8.N(str6, "local:", false)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            bu buVar = (bu) obj3;
            String str7 = buVar.a;
            String str8 = buVar.b;
            String str9 = buVar.c;
            List list9 = list8;
            Long l2 = buVar.e;
            boolean z4 = l2 != null;
            long jLongValue2 = l2 != null ? l2.longValue() : 0L;
            int i2 = size;
            zd zdVar2 = zdVar;
            arrayList3.add(new cu(str7, str8, str9, 0, 0L, z4, jLongValue2, buVar.f));
            zdVar = zdVar2;
            list8 = list9;
            size = i2;
        }
        List list10 = list8;
        zd zdVar3 = zdVar;
        if (str.length() == 0) {
            int iOrdinal = zdVar3.ordinal();
            if (iOrdinal == 0) {
                km6Var = km6.X;
            } else if (iOrdinal == 1) {
                km6Var = km6.Y;
            } else {
                if (iOrdinal != 2) {
                    k91.d();
                    return null;
                }
                km6Var = km6.Z;
            }
            List listX = i52.X(list, km6Var, zBooleanValue);
            int iOrdinal2 = zdVar3.ordinal();
            fh4 fh4Var = this.n0;
            if (iOrdinal2 == 0) {
                d12Var = new d12(fh4Var, (byte) 18);
            } else if (iOrdinal2 == 1) {
                d12Var = new tg(fh4Var);
            } else {
                if (iOrdinal2 != 2) {
                    k91.d();
                    return null;
                }
                d12Var = new d12(fh4Var, (byte) 19);
            }
            ArrayList arrayListB1 = i81.b1(arrayList, arrayList3);
            if (zBooleanValue) {
                d12Var = d12Var.reversed();
            }
            d12Var.getClass();
            return new dg4(listX, i81.k1(arrayListB1, d12Var), ge2.X, str);
        }
        String strA = j39.a(str);
        tg tgVar = new tg((byte) 21);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list) {
            Collator collator = j39.a;
            if (j39.b(((gk6) obj4).a.b, strA)) {
                arrayList4.add(obj4);
            }
        }
        List listK1 = i81.k1(arrayList4, new mg4(tgVar, (byte) 0));
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : list10) {
            xb8 xb8Var = (xb8) obj5;
            if (!z3 || !xb8Var.j) {
                if (!zBooleanValue2 || !xb8Var.i) {
                    Collator collator2 = j39.a;
                    if (j39.b(xb8Var.b, strA) || j39.b(xb8Var.c, strA) || j39.b(xb8Var.f, strA)) {
                        arrayList5.add(obj5);
                    }
                }
            }
        }
        List listK12 = i81.k1(arrayList5, new mg4(tgVar, (byte) 1));
        ArrayList arrayList6 = new ArrayList();
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj6 = arrayList3.get(i3);
            i3++;
            Collator collator3 = j39.a;
            if (j39.b(((cu) obj6).b, strA)) {
                arrayList6.add(obj6);
            }
        }
        List listK13 = i81.k1(arrayList6, new mg4(tgVar, (byte) 2));
        ArrayList arrayList7 = new ArrayList();
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj7 = arrayList.get(i4);
            i4++;
            ec ecVar = (ec) obj7;
            Collator collator4 = j39.a;
            if (j39.b(ecVar.b, strA) || j39.b(ecVar.c, strA)) {
                arrayList7.add(obj7);
            }
        }
        return new dg4(listK1, i81.b1(listK13, i81.k1(arrayList7, new mg4(tgVar, (byte) 3))), listK12, str);
    }
}
