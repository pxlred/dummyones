package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kc implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;

    public /* synthetic */ kc(List list, byte b) {
        this.X = b;
        this.Y = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0121  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        byte b = this.X;
        int i = 0;
        dj9 dj9Var = dj9.a;
        List<yr5> list = this.Y;
        switch (b) {
            case 0:
                return "t" + list.get(((Integer) obj).intValue());
            case 1:
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                r74Var.d();
                lt0 lt0Var = r74Var.X;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (lt0Var.b() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lt0Var.b() & 4294967295L));
                ej4 ej4Var = new ej4(this.Y, null, 0L, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L));
                float fD0 = r74Var.D0(32.0f);
                n92.b0(r74Var, ej4Var, 0L, 0L, (Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(fD0) & 4294967295L), 0.0f, new bq8(r74Var.D0(2.0f), 0.0f, 0, 0, null, 30), 214);
                return dj9Var;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                return ((oc9) i81.J0((List) list.get(iIntValue))).a + ":" + iIntValue;
            case 3:
                th6 th6Var = (th6) obj;
                th6Var.getClass();
                y95 y95VarB = th6Var.b();
                if (th6Var.d().isEmpty() || y95VarB == null) {
                    th6.j(th6Var, list, 0, 6);
                } else {
                    ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(n72.b0((oc9) it.next()));
                    }
                    y95VarB.u0(arrayList);
                }
                return dj9Var;
            case 4:
                th6 th6Var2 = (th6) obj;
                th6Var2.getClass();
                if (th6Var2.d().isEmpty()) {
                    th6.j(th6Var2, list, 0, 6);
                } else {
                    Iterator it2 = new c75(list).iterator();
                    while (true) {
                        ListIterator listIterator = (ListIterator) ((xh7) it2).Y;
                        if (listIterator.hasPrevious()) {
                            oc9 oc9Var = (oc9) listIterator.previous();
                            oc9Var.getClass();
                            List listY = r55.Y(n72.b0(oc9Var));
                            if (!listY.isEmpty()) {
                                Bundle bundleT = th6.t(listY);
                                bundleT.putBoolean("next", true);
                                th6.r(th6Var2, "auvalys.ENQUEUE", bundleT, null, 4);
                            }
                        }
                    }
                }
                return dj9Var;
            case 5:
                ((Map) obj).getClass();
                int iG0 = r65.g0(j81.r0(list, 10));
                if (iG0 < 16) {
                    iG0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
                for (yr5 yr5Var : list) {
                    linkedHashMap.put(yr5Var.a, new dm6(yr5Var.d, yr5Var.e, yr5Var.b, yr5Var.c));
                }
                return linkedHashMap;
            case 6:
                fp6 fp6Var = (fp6) obj;
                fp6Var.getClass();
                bt btVar = fp6Var.d;
                List list2 = this.Y;
                List listH = i52.h(btVar, list2.size(), fp6Var.a);
                List list3 = fp6Var.b;
                ArrayList arrayList2 = new ArrayList(j81.r0(list3, 10));
                int i2 = 0;
                for (Object obj2 : list3) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        r55.l0();
                        throw null;
                    }
                    arrayList2.add(new g76(((tr6) obj2).a, i81.M0(i2, fp6Var.c)));
                    i2 = i3;
                }
                Map mapM0 = q65.m0(arrayList2);
                ArrayList arrayList3 = new ArrayList(j81.r0(list2, 10));
                for (Object obj3 : list2) {
                    int i4 = i + 1;
                    if (i < 0) {
                        r55.l0();
                        throw null;
                    }
                    vu0 vu0Var = (vu0) mapM0.get(((tr6) obj3).a);
                    if (vu0Var == null) {
                        vu0Var = (vu0) listH.get(i);
                    } else {
                        if (!vu0Var.h || list2.size() != list3.size()) {
                            vu0Var = null;
                        }
                        if (vu0Var == null) {
                        }
                    }
                    arrayList3.add(vu0Var);
                    i = i4;
                }
                return fp6.a(fp6Var, null, list2, arrayList3, null, null, null, 0.0f, null, null, null, null, null, 0, null, null, 32761);
            case 7:
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    ((oz1) it3.next()).b();
                }
                return dj9Var;
            case 8:
                x24 x24Var = (x24) obj;
                x24Var.getClass();
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    s22.j(x24Var, (String) it4.next());
                }
                return dj9Var;
            case 9:
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                x24 x24Var2 = new x24();
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    s22.j(x24Var2, (String) it5.next());
                }
                y34Var.b(x24Var2.a(), "feedbackTokens");
                return dj9Var;
            default:
                y34 y34Var2 = (y34) obj;
                y34Var2.getClass();
                x24 x24Var3 = new x24();
                Iterator it6 = list.iterator();
                while (it6.hasNext()) {
                    s22.j(x24Var3, (String) it6.next());
                }
                y34Var2.b(x24Var3.a(), "channelIds");
                return dj9Var;
        }
    }
}
