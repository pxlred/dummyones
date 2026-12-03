package defpackage;

import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vd3 extends vt8 implements y13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ List j0;
    public /* synthetic */ List k0;
    public /* synthetic */ List l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vd3(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = 4;
        List list = (List) obj;
        List list2 = (List) obj2;
        List list3 = (List) obj3;
        ek1 ek1Var = (ek1) obj4;
        switch (b) {
            case 0:
                vd3 vd3Var = new vd3(i, ek1Var, (byte) 0);
                vd3Var.j0 = list;
                vd3Var.k0 = list2;
                vd3Var.l0 = list3;
                return vd3Var.q(dj9Var);
            case 1:
                vd3 vd3Var2 = new vd3(i, ek1Var, (byte) 1);
                vd3Var2.j0 = list;
                vd3Var2.k0 = list2;
                vd3Var2.l0 = list3;
                return vd3Var2.q(dj9Var);
            default:
                vd3 vd3Var3 = new vd3(i, ek1Var, (byte) 2);
                vd3Var3.j0 = list;
                vd3Var3.k0 = list2;
                vd3Var3.l0 = list3;
                return vd3Var3.q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                List list = this.j0;
                List list2 = this.k0;
                List list3 = this.l0;
                x32.R(obj);
                return new g90(i81.q1(list), i81.q1(list2), i81.q1(list3));
            case 1:
                List list4 = this.j0;
                List list5 = this.k0;
                List list6 = this.l0;
                x32.R(obj);
                return new s65(i81.q1(list4), i81.q1(list5), i81.q1(list6));
            default:
                List list7 = this.j0;
                List list8 = this.k0;
                List<m62> list9 = this.l0;
                x32.R(obj);
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                for (m62 m62Var : list9) {
                    String str = m62Var.b;
                    String str2 = m62Var.a;
                    int iHashCode = str.hashCode();
                    if (iHashCode != -2026200673) {
                        if (iHashCode != -1895367309) {
                            if (iHashCode == 2104194 && str.equals("DONE")) {
                                hashSet.add(str2);
                            }
                        } else if (str.equals("QUEUED")) {
                            hashSet2.add(str2);
                        }
                    } else if (str.equals("RUNNING")) {
                        hashSet2.add(str2);
                    }
                }
                return new dl7(i81.q1(list7), i81.q1(list8), hashSet, hashSet2);
        }
    }
}
