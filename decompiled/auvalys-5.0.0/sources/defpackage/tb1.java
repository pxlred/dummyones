package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tb1 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ tb1(boolean z, ny3 ny3Var, oc9 oc9Var, List list) {
        this.X = (byte) 1;
        this.Y = z;
        this.Z = ny3Var;
        this.i0 = oc9Var;
        this.h0 = list;
    }

    @Override // defpackage.f13
    public final Object a() {
        th6 th6VarA;
        th6 th6VarA2;
        byte b = this.X;
        ek1 ek1Var = null;
        boolean z = this.Y;
        dj9 dj9Var = dj9.a;
        Object obj = this.h0;
        Object obj2 = this.Z;
        Object obj3 = this.i0;
        switch (b) {
            case 0:
                sp5 sp5Var = (sp5) obj3;
                ny3 ny3Var = (ny3) obj2;
                List list = (List) obj;
                if (sp5Var instanceof oc9) {
                    if (!z || (th6VarA = yw5.a()) == null) {
                        ny3Var.a.l(sp5Var, list);
                        break;
                    } else {
                        th6VarA.u();
                        break;
                    }
                } else {
                    ny3Var.b.b(sp5Var);
                    break;
                }
                break;
            case 1:
                ny3 ny3Var2 = (ny3) obj2;
                oc9 oc9Var = (oc9) obj3;
                List list2 = (List) obj;
                if (!z || (th6VarA2 = yw5.a()) == null) {
                    ny3Var2.a.l(oc9Var, list2);
                    break;
                } else {
                    th6VarA2.u();
                    break;
                }
                break;
            case 2:
                bq bqVar = (bq) obj3;
                rr5.Y(bqVar.b, null, null, new u04(bqVar, this.Y, (oc9) obj2, (zq5) obj, (ek1) null), 3);
                break;
            default:
                Set set = (Set) obj3;
                it6 it6Var = (it6) obj;
                String str = ((tr6) obj2).a;
                LinkedHashSet linkedHashSetN0 = z ? kz7.n0(set, str) : kz7.t0(set, str);
                if (!linkedHashSetN0.isEmpty()) {
                    it6Var.getClass();
                    List list3 = (List) it6Var.e.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : list3) {
                        if (linkedHashSetN0.contains(((tr6) obj4).a)) {
                            arrayList.add(obj4);
                        }
                    }
                    List listM1 = i81.m1(arrayList, 5);
                    if (!listM1.isEmpty()) {
                        it6Var.i(new kc(listM1, (byte) 6));
                        it6Var.i0(hu7.a);
                        rr5.Y(eh9.l0(it6Var), null, null, new vs6(it6Var, listM1, ek1Var, (byte) 1), 3);
                        break;
                    }
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ tb1(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.i0 = obj;
        this.Y = z;
        this.Z = obj2;
        this.h0 = obj3;
    }

    public /* synthetic */ tb1(boolean z, Set set, tr6 tr6Var, it6 it6Var) {
        this.X = (byte) 3;
        this.Y = z;
        this.i0 = set;
        this.Z = tr6Var;
        this.h0 = it6Var;
    }
}
