package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jn3 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ bq k0;
    public final /* synthetic */ String l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jn3(bq bqVar, String str, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = bqVar;
        this.l0 = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        String str = this.l0;
        bq bqVar = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new jn3(bqVar, str, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new jn3(bqVar, str, ek1Var, (byte) 1).q(dj9Var);
            case 2:
                return new jn3(bqVar, str, ek1Var, (byte) 2).q(dj9Var);
            case 3:
                return new jn3(bqVar, str, ek1Var, (byte) 3).q(dj9Var);
            case 4:
                return new jn3(bqVar, str, ek1Var, (byte) 4).q(dj9Var);
            default:
                return new jn3(bqVar, str, ek1Var, (byte) 5).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object objE1;
        Object obj2;
        Object objO1;
        Object objE12;
        Object objE13;
        byte b = this.i0;
        int i = 0;
        String str = this.l0;
        bq bqVar = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    aj0 aj0Var = bqVar.f;
                    this.j0 = true;
                    objE1 = aj0.e1(aj0Var, this.l0, null, null, this, 14);
                    if (objE1 == jm1Var) {
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    objE1 = obj;
                }
                x17 x17Var = (x17) objE1;
                ArrayList arrayList = x17Var.a;
                int size = arrayList.size();
                while (true) {
                    if (i < size) {
                        obj2 = arrayList.get(i);
                        i++;
                        if (tt3.o0(((oc9) obj2).a, str)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                oc9 oc9Var = (oc9) obj2;
                if (oc9Var == null) {
                    oc9 oc9Var2 = (oc9) i81.M0(x17Var.b, x17Var.a);
                    if (oc9Var2 != null && tt3.o0(oc9Var2.a, str)) {
                    }
                }
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    aj0 aj0Var2 = bqVar.f;
                    this.j0 = true;
                    objO1 = aj0Var2.o1(str, mr7.SONGS, true, this);
                    if (objO1 == jm1Var) {
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    objO1 = obj;
                }
                ur7 ur7Var = (ur7) objO1;
                List listA0 = r55.a0(ur7Var.a);
                ArrayList arrayList2 = ur7Var.b;
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj3 = arrayList2.get(i2);
                    i2++;
                    n81.v0(arrayList3, ((m38) obj3).b);
                }
                ArrayList arrayListB1 = i81.b1(listA0, arrayList3);
                ArrayList arrayList4 = new ArrayList();
                int size3 = arrayListB1.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj4 = arrayListB1.get(i3);
                    i3++;
                    if (obj4 instanceof oc9) {
                        arrayList4.add(obj4);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size4 = arrayList4.size();
                while (i < size4) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    if (hashSet.add(((oc9) obj5).a)) {
                        arrayList5.add(obj5);
                    }
                }
                break;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    aj0 aj0Var3 = bqVar.f;
                    String strM = u06.m("RDAMPL", str);
                    this.j0 = true;
                    objE12 = aj0.e1(aj0Var3, null, strM, null, this, 12);
                    if (objE12 == jm1Var) {
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    objE12 = obj;
                }
                break;
            case 3:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    aj0 aj0Var4 = bqVar.f;
                    String strM2 = u06.m("RDAMPL", str);
                    this.j0 = true;
                    objE13 = aj0.e1(aj0Var4, null, strM2, null, this, 12);
                    if (objE13 == jm1Var) {
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    objE13 = obj;
                }
                break;
            case 4:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objA = uv8.a(bqVar, str, 100, this);
                    if (objA == jm1Var) {
                        break;
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    aj0 aj0Var5 = bqVar.f;
                    this.j0 = true;
                    Object objU = aj0Var5.U(str, this);
                    if (objU == jm1Var) {
                        break;
                    }
                } else if (!z6) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
        }
        return jm1Var;
    }
}
