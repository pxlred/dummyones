package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jc8 implements v13 {
    public final /* synthetic */ wb4 X;
    public final /* synthetic */ r98 Y;
    public final /* synthetic */ a86 Z;
    public final /* synthetic */ zq5 h0;

    public jc8(wb4 wb4Var, r98 r98Var, a86 a86Var, zq5 zq5Var) {
        this.X = wb4Var;
        this.Y = r98Var;
        this.Z = a86Var;
        this.h0 = zq5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0066, code lost:
    
        continue;
     */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        Object obj3;
        zq5 zq5Var;
        Object next;
        r98 r98Var;
        int i;
        rn6 rn6Var = (rn6) obj;
        long j = ((dy5) obj2).a;
        rn6Var.getClass();
        rn6Var.a();
        a86 a86Var = this.Z;
        a86Var.i(Float.intBitsToFloat((int) (j & 4294967295L)) + a86Var.h());
        List list = this.X.j().l;
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            obj3 = null;
            zq5Var = this.h0;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
            if (((rb4) next).l.equals((String) zq5Var.getValue())) {
                break;
            }
        }
        if (((rb4) next) != null) {
            float fH = (r1.q / 2.0f) + a86Var.h() + r1.p;
            Iterator it2 = list.iterator();
            while (true) {
                boolean zHasNext2 = it2.hasNext();
                r98Var = this.Y;
                if (!zHasNext2) {
                    break;
                }
                Object next2 = it2.next();
                rb4 rb4Var = (rb4) next2;
                if (!rb4Var.l.equals((String) zq5Var.getValue()) && !r98Var.isEmpty()) {
                    ListIterator listIterator = r98Var.listIterator();
                    while (true) {
                        uj8 uj8Var = (uj8) listIterator;
                        if (!uj8Var.hasNext()) {
                            break;
                        }
                        if (tt3.o0(((rk4) uj8Var.next()).a, rb4Var.l)) {
                            if (fH > rb4Var.p && fH < r7 + rb4Var.q) {
                                obj3 = next2;
                                break;
                            }
                        }
                    }
                }
            }
            rb4 rb4Var2 = (rb4) obj3;
            if (rb4Var2 != null) {
                ListIterator listIterator2 = r98Var.listIterator();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    uj8 uj8Var2 = (uj8) listIterator2;
                    i = -1;
                    if (!uj8Var2.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    if (tt3.o0(((rk4) uj8Var2.next()).a, (String) zq5Var.getValue())) {
                        break;
                    }
                    i3++;
                }
                ListIterator listIterator3 = r98Var.listIterator();
                while (true) {
                    uj8 uj8Var3 = (uj8) listIterator3;
                    if (!uj8Var3.hasNext()) {
                        break;
                    }
                    if (tt3.o0(((rk4) uj8Var3.next()).a, rb4Var2.l)) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                if (i3 >= 0 && i >= 0) {
                    r98Var.add(i, r98Var.remove(i3));
                    a86Var.i(a86Var.h() - (rb4Var2.p - r1.p));
                }
            }
        }
        return dj9.a;
    }
}
