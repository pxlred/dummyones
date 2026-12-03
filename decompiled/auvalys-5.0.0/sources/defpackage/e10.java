package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e10 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ fk6 l0;
    public final /* synthetic */ String m0;
    public final /* synthetic */ long n0;
    public final /* synthetic */ List o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e10(Object obj, fk6 fk6Var, List list, String str, long j, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = fk6Var;
        this.o0 = list;
        this.m0 = str;
        this.n0 = j;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        List list = this.o0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.k0;
        switch (b) {
            case 0:
                m10 m10Var = (m10) obj2;
                ArrayList arrayList = (ArrayList) list;
                long j = this.n0;
                return new e10(m10Var, this.l0, arrayList, this.m0, j, (ek1) obj, (byte) 0).q(dj9Var);
            case 1:
                m10 m10Var2 = (m10) obj2;
                long j2 = this.n0;
                return new e10(m10Var2, this.l0, this.o0, this.m0, j2, (ek1) obj, (byte) 1).q(dj9Var);
            case 2:
                r61 r61Var = (r61) obj2;
                ArrayList arrayList2 = (ArrayList) list;
                long j3 = this.n0;
                return new e10(r61Var, this.l0, arrayList2, this.m0, j3, (ek1) obj, (byte) 2).q(dj9Var);
            default:
                r61 r61Var2 = (r61) obj2;
                long j4 = this.n0;
                return new e10(r61Var2, this.l0, this.o0, this.m0, j4, (ek1) obj, (byte) 3).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = 0;
        List list = this.o0;
        fk6 fk6Var = this.l0;
        Object obj2 = this.k0;
        jm1 jm1Var = jm1.X;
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
                ka4 ka4Var = ((m10) obj2).b;
                ArrayList arrayList = (ArrayList) list;
                ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                int size = arrayList.size();
                int i2 = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        r55.l0();
                        throw null;
                    }
                    g76 g76Var = (g76) obj3;
                    arrayList2.add(new jm6(i2, this.n0, this.m0, (String) g76Var.X, (String) g76Var.Y));
                    i2 = i3;
                }
                this.j0 = true;
                return ka4Var.N(fk6Var, arrayList2, this) == jm1Var ? jm1Var : dj9Var;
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
                ka4 ka4Var2 = ((m10) obj2).b;
                ArrayList arrayList3 = new ArrayList(j81.r0(list, 10));
                int i4 = 0;
                for (Object obj4 : list) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        r55.l0();
                        throw null;
                    }
                    arrayList3.add(new jm6(i4, this.n0, this.m0, (String) obj4, null));
                    i4 = i5;
                }
                this.j0 = true;
                return ka4Var2.N(fk6Var, arrayList3, this) == jm1Var ? jm1Var : dj9Var;
            case 2:
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var = ((r61) obj2).a;
                ArrayList arrayList4 = (ArrayList) list;
                ArrayList arrayList5 = new ArrayList(j81.r0(arrayList4, 10));
                int size2 = arrayList4.size();
                int i6 = 0;
                while (i < size2) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        r55.l0();
                        throw null;
                    }
                    arrayList5.add(new jm6(i6, this.n0, this.m0, (String) obj5, null));
                    i6 = i7;
                }
                this.j0 = true;
                return ((sj5) aj0Var.Y).N(fk6Var, arrayList5, this) == jm1Var ? jm1Var : dj9Var;
            default:
                boolean z4 = this.j0;
                if (z4) {
                    if (z4) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var2 = ((r61) obj2).a;
                ArrayList arrayList6 = new ArrayList(j81.r0(list, 10));
                int i8 = 0;
                for (Object obj6 : list) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        r55.l0();
                        throw null;
                    }
                    arrayList6.add(new jm6(i8, this.n0, this.m0, (String) obj6, null));
                    i8 = i9;
                }
                this.j0 = true;
                return ((sj5) aj0Var2.Y).N(fk6Var, arrayList6, this) == jm1Var ? jm1Var : dj9Var;
        }
    }
}
