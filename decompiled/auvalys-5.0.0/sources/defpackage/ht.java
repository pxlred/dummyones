package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ht extends l71 {
    public final /* synthetic */ byte b = 1;
    public final qk4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht(w44 w44Var) {
        super(w44Var);
        w44Var.getClass();
        tx7 tx7VarD = w44Var.d();
        tx7VarD.getClass();
        this.c = new ft(tx7VarD, (byte) 0);
    }

    @Override // defpackage.w44
    public final tx7 d() {
        byte b = this.b;
        qk4 qk4Var = this.c;
        switch (b) {
        }
        return (ft) qk4Var;
    }

    @Override // defpackage.v0
    public final Object e() {
        switch (this.b) {
            case 0:
                return new ArrayList();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // defpackage.v0
    public final int f(Object obj) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet.size();
        }
    }

    @Override // defpackage.v0
    public final Object k(Object obj) {
        switch (this.b) {
            case 0:
                throw null;
            default:
                throw null;
        }
    }

    @Override // defpackage.v0
    public final Object l(Object obj) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet;
        }
    }

    @Override // defpackage.l71
    public final void m(Object obj, Object obj2, int i) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                arrayList.add(i, obj2);
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                linkedHashSet.add(obj2);
                break;
        }
    }

    public ht() {
        super(ss3.a);
        tv6 tv6Var = ss3.b;
        tv6Var.getClass();
        this.c = new ft(tv6Var, (byte) 1);
    }
}
