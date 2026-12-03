package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a61 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ r61 k0;
    public final /* synthetic */ ArrayList l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a61(r61 r61Var, ArrayList arrayList, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = r61Var;
        this.l0 = arrayList;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ArrayList arrayList = this.l0;
        r61 r61Var = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new a61(r61Var, arrayList, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new a61(r61Var, arrayList, ek1Var, (byte) 1).q(dj9Var);
            case 2:
                return new a61(r61Var, arrayList, ek1Var, (byte) 2).q(dj9Var);
            case 3:
                return new a61(r61Var, arrayList, ek1Var, (byte) 3).q(dj9Var);
            default:
                return new a61(r61Var, arrayList, ek1Var, (byte) 4).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object objL;
        Object objU0;
        Object objF;
        Object objY;
        Object objR;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = 0;
        jm1 jm1Var = jm1.X;
        r61 r61Var = this.k0;
        ArrayList arrayList = this.l0;
        switch (b) {
            case 0:
                aj0 aj0Var = r61Var.a;
                byte b2 = this.j0;
                if (b2 != 0) {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            x32.R(obj);
                            break;
                        } else {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        x32.R(obj);
                        objL = obj;
                    }
                } else {
                    x32.R(obj);
                    ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        arrayList2.add(((if6) obj2).b);
                    }
                    List listS1 = i81.s1(i81.w1(arrayList2));
                    this.j0 = (byte) 1;
                    objL = ((sj5) aj0Var.Y).l(listS1, this);
                    if (objL != jm1Var) {
                    }
                    break;
                }
                Set set = (Set) objL;
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    if6 if6Var = (if6) obj3;
                    ArrayList arrayList4 = arrayList;
                    if (!set.contains(if6Var.b + "@" + if6Var.c)) {
                        arrayList3.add(obj3);
                    }
                    arrayList = arrayList4;
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj4 = arrayList3.get(i);
                    i++;
                    if6 if6Var2 = (if6) obj4;
                    if (hashSet.add(if6Var2.b + "@" + if6Var2.c)) {
                        arrayList5.add(obj4);
                    }
                }
                if (!arrayList5.isEmpty()) {
                    this.j0 = (byte) 2;
                    if (aj0Var.H0(arrayList5, this) != jm1Var) {
                    }
                }
                break;
            case 1:
                aj0 aj0Var2 = r61Var.a;
                byte b3 = this.j0;
                if (b3 != 0) {
                    if (b3 != 1) {
                        if (b3 == 2) {
                            x32.R(obj);
                            break;
                        } else {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        x32.R(obj);
                        objU0 = obj;
                    }
                } else {
                    x32.R(obj);
                    ArrayList arrayList6 = new ArrayList(j81.r0(arrayList, 10));
                    int size4 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        Object obj5 = arrayList.get(i4);
                        i4++;
                        arrayList6.add(((l25) obj5).a);
                    }
                    this.j0 = (byte) 1;
                    objU0 = aj0Var2.U0(arrayList6, this);
                    if (objU0 != jm1Var) {
                    }
                    break;
                }
                HashSet hashSet2 = new HashSet();
                Iterator it = ((Iterable) objU0).iterator();
                while (it.hasNext()) {
                    hashSet2.add(((l25) it.next()).a);
                }
                ArrayList arrayList7 = new ArrayList();
                int size5 = arrayList.size();
                while (i < size5) {
                    Object obj6 = arrayList.get(i);
                    i++;
                    if (!hashSet2.contains(((l25) obj6).a)) {
                        arrayList7.add(obj6);
                    }
                }
                if (!arrayList7.isEmpty()) {
                    this.j0 = (byte) 2;
                    if (aj0Var2.G0(arrayList7, this) != jm1Var) {
                    }
                }
                break;
            case 2:
                aj0 aj0Var3 = r61Var.a;
                byte b4 = this.j0;
                if (b4 != 0) {
                    if (b4 != 1) {
                        if (b4 == 2) {
                            x32.R(obj);
                            break;
                        } else {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        x32.R(obj);
                        objF = obj;
                    }
                } else {
                    x32.R(obj);
                    ArrayList arrayList8 = new ArrayList(j81.r0(arrayList, 10));
                    int size6 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size6) {
                        Object obj7 = arrayList.get(i5);
                        i5++;
                        arrayList8.add(((bu) obj7).a);
                    }
                    this.j0 = (byte) 1;
                    objF = ((sj5) aj0Var3.Y).f(arrayList8, this);
                    if (objF != jm1Var) {
                    }
                    break;
                }
                Iterable iterable = (Iterable) objF;
                int iG0 = r65.g0(j81.r0(iterable, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0 >= 16 ? iG0 : 16);
                for (Object obj8 : iterable) {
                    linkedHashMap.put(((bu) obj8).a, obj8);
                }
                ArrayList arrayList9 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                it2.getClass();
                while (it2.hasNext()) {
                    bu buVarA = (bu) it2.next();
                    bu buVar = (bu) linkedHashMap.get(buVarA.a);
                    if (buVar != null) {
                        String str = buVar.b;
                        if (rp8.e0(str)) {
                            str = buVarA.b;
                        }
                        String str2 = str;
                        String str3 = buVar.c;
                        if (str3 == null) {
                            str3 = buVarA.c;
                        }
                        String str4 = str3;
                        Long l = buVar.e;
                        if (l == null) {
                            l = buVarA.e;
                        }
                        buVarA = bu.a(buVar, str2, str4, false, l, 0L, buVar.g || buVarA.g, 41);
                    }
                    if ((buVar != null ? buVar.e : null) == null && buVarA.e != null) {
                        r61Var.p++;
                    }
                    if (!buVarA.equals(buVar)) {
                        arrayList9.add(buVarA);
                    }
                }
                if (!arrayList9.isEmpty()) {
                    this.j0 = (byte) 2;
                    if (((sj5) aj0Var3.Y).G(arrayList9, this) != jm1Var) {
                    }
                }
                break;
            case 3:
                aj0 aj0Var4 = r61Var.a;
                byte b5 = this.j0;
                if (b5 != 0) {
                    if (b5 != 1) {
                        if (b5 == 2) {
                            x32.R(obj);
                            break;
                        } else {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        x32.R(obj);
                        objY = obj;
                    }
                } else {
                    x32.R(obj);
                    ArrayList arrayList10 = new ArrayList(j81.r0(arrayList, 10));
                    int size7 = arrayList.size();
                    while (i < size7) {
                        Object obj9 = arrayList.get(i);
                        i++;
                        arrayList10.add(((dc) obj9).a);
                    }
                    this.j0 = (byte) 1;
                    objY = ((sj5) aj0Var4.Y).y(arrayList10, this);
                    if (objY != jm1Var) {
                    }
                    break;
                }
                Iterable iterable2 = (Iterable) objY;
                int iG02 = r65.g0(j81.r0(iterable2, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iG02 >= 16 ? iG02 : 16);
                for (Object obj10 : iterable2) {
                    linkedHashMap2.put(((dc) obj10).a, obj10);
                }
                ArrayList arrayList11 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                it3.getClass();
                while (it3.hasNext()) {
                    dc dcVarA = (dc) it3.next();
                    dc dcVar = (dc) linkedHashMap2.get(dcVarA.a);
                    String str5 = dcVarA.c;
                    if (dcVar != null) {
                        String str6 = dcVar.d;
                        String str7 = dcVar.c;
                        boolean zE0 = rp8.e0(str7);
                        String str8 = dcVar.b;
                        if (rp8.e0(str8)) {
                            str8 = dcVarA.b;
                        }
                        String str9 = zE0 ? str5 : str7;
                        if (str6.length() == 0 && (zE0 || str7.equals(str5))) {
                            str6 = dcVarA.d;
                        }
                        String str10 = str6;
                        Integer num = dcVar.e;
                        if (num == null) {
                            num = dcVarA.e;
                        }
                        String str11 = dcVar.f;
                        if (str11 == null) {
                            str11 = dcVarA.f;
                        }
                        String str12 = str11;
                        String str13 = dcVar.g;
                        if (str13 == null) {
                            str13 = dcVarA.g;
                        }
                        String str14 = str13;
                        Integer num2 = dcVar.h;
                        if (num2 == null) {
                            num2 = dcVarA.h;
                        }
                        Integer num3 = num2;
                        Long l2 = dcVar.i;
                        if (l2 == null) {
                            l2 = dcVarA.i;
                        }
                        dcVarA = dc.a(dcVar, str8, str9, str10, num, str12, str14, num3, l2, 0L, 1537);
                    }
                    if ((dcVar != null ? dcVar.i : null) == null && dcVarA.i != null) {
                        r61Var.o++;
                    }
                    if (!dcVarA.equals(dcVar)) {
                        arrayList11.add(dcVarA);
                    }
                }
                if (!arrayList11.isEmpty()) {
                    this.j0 = (byte) 2;
                    if (((sj5) aj0Var4.Y).I(arrayList11, this) != jm1Var) {
                    }
                }
                break;
            default:
                aj0 aj0Var5 = r61Var.a;
                byte b6 = this.j0;
                if (b6 != 0) {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            x32.R(obj);
                            break;
                        } else {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            break;
                        }
                    } else {
                        x32.R(obj);
                        objR = obj;
                    }
                } else {
                    x32.R(obj);
                    ArrayList arrayList12 = new ArrayList(j81.r0(arrayList, 10));
                    int size8 = arrayList.size();
                    while (i < size8) {
                        Object obj11 = arrayList.get(i);
                        i++;
                        arrayList12.add(((wm6) obj11).a);
                    }
                    this.j0 = (byte) 1;
                    objR = ((sj5) aj0Var5.Y).r(arrayList12, this);
                    if (objR != jm1Var) {
                    }
                    break;
                }
                Iterable iterable3 = (Iterable) objR;
                int iG03 = r65.g0(j81.r0(iterable3, 10));
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iG03 >= 16 ? iG03 : 16);
                for (Object obj12 : iterable3) {
                    linkedHashMap3.put(((wm6) obj12).a, obj12);
                }
                ArrayList arrayList13 = new ArrayList();
                Iterator it4 = arrayList.iterator();
                it4.getClass();
                while (it4.hasNext()) {
                    wm6 wm6VarA = (wm6) it4.next();
                    wm6 wm6Var = (wm6) linkedHashMap3.get(wm6VarA.a);
                    if (wm6Var != null) {
                        String str15 = wm6Var.b;
                        if (rp8.e0(str15)) {
                            str15 = wm6VarA.b;
                        }
                        String str16 = str15;
                        String str17 = wm6Var.c;
                        if (str17 == null) {
                            str17 = wm6VarA.c;
                        }
                        String str18 = str17;
                        String str19 = wm6Var.d;
                        if (str19 == null) {
                            str19 = wm6VarA.d;
                        }
                        String str20 = str19;
                        String str21 = wm6Var.e;
                        if (str21 == null) {
                            str21 = wm6VarA.e;
                        }
                        String str22 = str21;
                        Long l3 = wm6Var.f;
                        if (l3 == null) {
                            l3 = wm6VarA.f;
                        }
                        Long l4 = l3;
                        Integer num4 = wm6Var.h;
                        if (num4 == null) {
                            num4 = wm6VarA.h;
                        }
                        wm6VarA = wm6.a(wm6Var, str16, str18, str20, str22, l4, 0L, num4, 65);
                    }
                    if ((wm6Var != null ? wm6Var.f : null) == null && wm6VarA.f != null) {
                        r61Var.q++;
                    }
                    if (!wm6VarA.equals(wm6Var)) {
                        arrayList13.add(wm6VarA);
                    }
                }
                if (!arrayList13.isEmpty()) {
                    this.j0 = (byte) 2;
                    if (((sj5) aj0Var5.Y).C(arrayList13, this) != jm1Var) {
                    }
                }
                break;
        }
        return jm1Var;
    }
}
