package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uk6 extends vt8 implements h13 {
    public ArrayList i0;
    public byte j0;
    public final /* synthetic */ tj6 k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ ad7 m0;
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ long o0;
    public final /* synthetic */ bq p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk6(tj6 tj6Var, String str, ad7 ad7Var, boolean z, long j, bq bqVar, ek1 ek1Var) {
        super(1, ek1Var);
        this.k0 = tj6Var;
        this.l0 = str;
        this.m0 = ad7Var;
        this.n0 = z;
        this.o0 = j;
        this.p0 = bqVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        long j = this.o0;
        bq bqVar = this.p0;
        return new uk6(this.k0, this.l0, this.m0, this.n0, j, bqVar, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0118, code lost:
    
        if (r0.k(r22.p0, r2, r22.o0, r22) != r12) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ff A[LOOP:0: B:44:0x00f9->B:46:0x00ff, LOOP_END] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objE;
        ArrayList arrayListB1;
        ArrayList arrayList;
        int size;
        int i;
        Iterator it;
        byte b = this.j0;
        ad7 ad7Var = this.m0;
        String str = this.l0;
        tj6 tj6Var = this.k0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.j0 = (byte) 1;
            objE = tj6Var.e(str, this);
            if (objE != jm1Var) {
            }
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
            objE = obj;
        } else {
            if (b == 2) {
                arrayListB1 = this.i0;
                x32.R(obj);
                arrayList = new ArrayList(j81.r0(arrayListB1, 10));
                size = arrayListB1.size();
                int i2 = 0;
                i = 0;
                while (i < size) {
                    Object obj2 = arrayListB1.get(i);
                    i++;
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        r55.l0();
                        throw null;
                    }
                    arrayList.add(jm6.a((jm6) obj2, i2));
                    i2 = i3;
                }
                this.i0 = null;
                this.j0 = (byte) 3;
                if (tj6Var.g(arrayList, this) != jm1Var) {
                    this.i0 = null;
                    this.j0 = (byte) 4;
                    if (tj6Var.k(str, this.o0, this) != jm1Var) {
                    }
                }
                return jm1Var;
            }
            if (b == 3) {
                x32.R(obj);
                this.i0 = null;
                this.j0 = (byte) 4;
                if (tj6Var.k(str, this.o0, this) != jm1Var) {
                    il6 il6Var = il6.a;
                    Iterable iterable = (Iterable) ad7Var.X;
                    ArrayList arrayList2 = new ArrayList(j81.r0(iterable, 10));
                    it = iterable.iterator();
                    while (it.hasNext()) {
                    }
                    this.i0 = null;
                    this.j0 = (byte) 5;
                }
                return jm1Var;
            }
            if (b != 4) {
                if (b == 5) {
                    x32.R(obj);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            il6 il6Var2 = il6.a;
            Iterable iterable2 = (Iterable) ad7Var.X;
            ArrayList arrayList22 = new ArrayList(j81.r0(iterable2, 10));
            it = iterable2.iterator();
            while (it.hasNext()) {
                arrayList22.add(((xb8) it.next()).a);
            }
            this.i0 = null;
            this.j0 = (byte) 5;
        }
        List list = (List) objE;
        Iterable iterable3 = (Iterable) ad7Var.X;
        ArrayList arrayList3 = new ArrayList(j81.r0(iterable3, 10));
        Iterator it2 = iterable3.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new jm6(0, this.o0, this.l0, ((xb8) it2.next()).a, null));
        }
        arrayListB1 = this.n0 ? i81.b1(arrayList3, list) : i81.b1(list, arrayList3);
        this.i0 = arrayListB1;
        this.j0 = (byte) 2;
        if (tj6Var.b(str, this) != jm1Var) {
            arrayList = new ArrayList(j81.r0(arrayListB1, 10));
            size = arrayListB1.size();
            int i22 = 0;
            i = 0;
            while (i < size) {
            }
            this.i0 = null;
            this.j0 = (byte) 3;
            if (tj6Var.g(arrayList, this) != jm1Var) {
            }
        }
        return jm1Var;
    }
}
