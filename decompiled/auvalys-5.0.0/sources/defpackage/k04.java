package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k04 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ bq k0;
    public final /* synthetic */ List l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k04(bq bqVar, ek1 ek1Var, List list) {
        super(2, ek1Var);
        this.i0 = (byte) 2;
        this.l0 = list;
        this.k0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((k04) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        bq bqVar = this.k0;
        List list = this.l0;
        switch (b) {
            case 0:
                return new k04(bqVar, list, ek1Var, (byte) 0);
            case 1:
                return new k04(bqVar, list, ek1Var, (byte) 1);
            default:
                return new k04(bqVar, ek1Var, list);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object objT0;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        bq bqVar = this.k0;
        List list = this.l0;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                this.j0 = true;
                if (list.isEmpty()) {
                    objT0 = ge2.X;
                } else {
                    vb8 vb8VarA = bqVar.a().A();
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (hashSet.add(((oc9) obj2).a)) {
                            arrayList.add(obj2);
                        }
                    }
                    objT0 = mj7.T0(bqVar.a(), new sv(arrayList, vb8VarA, ek1Var, (byte) 5), this);
                }
                return objT0 == jm1Var ? jm1Var : dj9Var;
            case 1:
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                s57 s57Var = s57.C0;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    if (((xb8) obj3).k == null) {
                        arrayList2.add(obj3);
                    }
                }
                this.j0 = true;
                return s57Var.N(bqVar, arrayList2, true, this) == jm1Var ? jm1Var : dj9Var;
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    List listE0 = i81.E0(list);
                    w50 w50Var = new w50(bqVar, null, (byte) 4);
                    this.j0 = true;
                    obj = n72.p(listE0, 500, w50Var, this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return i81.x1((Iterable) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k04(bq bqVar, List list, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = bqVar;
        this.l0 = list;
    }
}
