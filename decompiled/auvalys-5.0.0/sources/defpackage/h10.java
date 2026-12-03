package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h10 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ m10 k0;
    public final /* synthetic */ List l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h10(m10 m10Var, List list, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = m10Var;
        this.l0 = list;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        List list = this.l0;
        m10 m10Var = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new h10(m10Var, list, ek1Var, (byte) 0).q(dj9Var);
            default:
                return new h10(m10Var, list, ek1Var, (byte) 1).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object objF;
        bu buVarA;
        Object objR;
        wm6 wm6Var;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        m10 m10Var = this.k0;
        List<zy5> list = this.l0;
        switch (b) {
            case 0:
                ka4 ka4Var = m10Var.b;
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
                        objF = obj;
                    }
                } else {
                    x32.R(obj);
                    ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((zy5) it.next()).a);
                    }
                    this.j0 = (byte) 1;
                    objF = ka4Var.f(arrayList, this);
                    if (objF != jm1Var) {
                    }
                    break;
                }
                Iterable iterable = (Iterable) objF;
                int iG0 = r65.g0(j81.r0(iterable, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0 >= 16 ? iG0 : 16);
                for (Object obj2 : iterable) {
                    linkedHashMap.put(((bu) obj2).a, obj2);
                }
                ArrayList arrayList2 = new ArrayList();
                for (zy5 zy5Var : list) {
                    bu buVar = (bu) linkedHashMap.get(zy5Var.a);
                    Set set = qj5.a;
                    if (buVar != null) {
                        String str = buVar.b;
                        if (rp8.e0(str)) {
                            str = zy5Var.b;
                        }
                        String str2 = str;
                        String strL = buVar.c;
                        if (strL == null) {
                            strL = qj5.l(zy5Var.c);
                        }
                        String str3 = strL;
                        Long l = buVar.e;
                        if (l == null) {
                            l = zy5Var.d;
                        }
                        buVarA = bu.a(buVar, str2, str3, false, l, 0L, false, 105);
                    } else {
                        buVarA = bu.a(qj5.a(zy5Var), null, null, false, zy5Var.d, 0L, false, 111);
                    }
                    if ((buVar != null ? buVar.e : null) == null) {
                        m10Var.v++;
                    }
                    if (!buVarA.equals(buVar)) {
                        arrayList2.add(buVarA);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    this.j0 = (byte) 2;
                    if (ka4Var.G(arrayList2, this) != jm1Var) {
                    }
                }
                break;
            default:
                ka4 ka4Var2 = m10Var.b;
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
                        objR = obj;
                    }
                } else {
                    x32.R(obj);
                    ArrayList arrayList3 = new ArrayList(j81.r0(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((fz5) it2.next()).a);
                    }
                    this.j0 = (byte) 1;
                    objR = ka4Var2.r(arrayList3, this);
                    if (objR != jm1Var) {
                    }
                    break;
                }
                Iterable iterable2 = (Iterable) objR;
                int iG02 = r65.g0(j81.r0(iterable2, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iG02 >= 16 ? iG02 : 16);
                for (Object obj3 : iterable2) {
                    linkedHashMap2.put(((wm6) obj3).a, obj3);
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    fz5 fz5Var = (fz5) it3.next();
                    wm6 wm6Var2 = (wm6) linkedHashMap2.get(fz5Var.a);
                    Set set2 = qj5.a;
                    String str4 = fz5Var.d;
                    if (wm6Var2 != null) {
                        String str5 = wm6Var2.b;
                        if (rp8.e0(str5)) {
                            str5 = fz5Var.b;
                        }
                        String str6 = wm6Var2.c;
                        if (str6 == null) {
                            str6 = fz5Var.c;
                        }
                        String strL2 = wm6Var2.d;
                        if (strL2 == null) {
                            strL2 = qj5.l(str4);
                        }
                        String str7 = strL2;
                        String str8 = wm6Var2.e;
                        if (str8 == null) {
                            str8 = fz5Var.e;
                        }
                        String str9 = str8;
                        Long l2 = wm6Var2.f;
                        if (l2 == null) {
                            l2 = fz5Var.f;
                        }
                        wm6Var = wm6.a(wm6Var2, str5, str6, str7, str9, l2, 0L, null, 193);
                    } else {
                        wm6Var = new wm6(fz5Var.a, fz5Var.b, fz5Var.c, qj5.l(str4), fz5Var.e, fz5Var.f, 0L, null, 192);
                    }
                    if ((wm6Var2 != null ? wm6Var2.f : null) == null) {
                        m10Var.w++;
                    }
                    if (!wm6Var.equals(wm6Var2)) {
                        arrayList4.add(wm6Var);
                    }
                }
                if (!arrayList4.isEmpty()) {
                    this.j0 = (byte) 2;
                    if (ka4Var2.C(arrayList4, this) != jm1Var) {
                    }
                }
                break;
        }
        return jm1Var;
    }
}
