package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kg4 extends vt8 implements x13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kg4(Object obj, ek1 ek1Var, byte b) {
        super(3, ek1Var);
        this.i0 = b;
        this.l0 = obj;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.l0;
        switch (b) {
            case 0:
                kg4 kg4Var = new kg4((String) obj4, (ek1) obj3, (byte) 0);
                kg4Var.j0 = (List) obj;
                kg4Var.k0 = (List) obj2;
                return kg4Var.q(dj9Var);
            default:
                kg4 kg4Var2 = new kg4((k35) obj4, (ek1) obj3, (byte) 1);
                kg4Var2.j0 = (c15) obj;
                kg4Var2.k0 = (s25) obj2;
                return kg4Var2.q(dj9Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r6 == defpackage.s25.Y) goto L13;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        switch (b) {
            case 0:
                List list = (List) this.j0;
                List list2 = (List) this.k0;
                x32.R(obj);
                String str = (String) obj2;
                ArrayList arrayListB1 = i81.b1(list, list2);
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                int size = arrayListB1.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayListB1.get(i);
                    i++;
                    if (hashSet.add(((xb8) obj3).a)) {
                        arrayList.add(obj3);
                    }
                }
                return new g76(str, arrayList);
            default:
                c15 c15Var = (c15) this.j0;
                s25 s25Var = (s25) this.k0;
                x32.R(obj);
                if (c15Var != null) {
                    if (tt3.o0(c15Var.b, "none")) {
                        break;
                    } else {
                        rc8 rc8VarQ = ((k35) obj2).q(c15Var);
                        if (rc8VarQ != null && !rc8VarQ.b.c()) {
                            return new s45(rc8VarQ);
                        }
                    }
                    return q45.a;
                }
                if (s25Var == s25.Z) {
                    return r45.a;
                }
                return p45.a;
        }
    }
}
