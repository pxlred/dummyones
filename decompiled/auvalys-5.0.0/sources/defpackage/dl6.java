package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dl6 extends vt8 implements h13 {
    public ArrayList i0;
    public byte j0;
    public final /* synthetic */ tj6 k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ int m0;
    public final /* synthetic */ int n0;
    public final /* synthetic */ ad7 o0;
    public final /* synthetic */ ad7 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl6(tj6 tj6Var, String str, int i, int i2, ad7 ad7Var, ad7 ad7Var2, ek1 ek1Var) {
        super(1, ek1Var);
        this.k0 = tj6Var;
        this.l0 = str;
        this.m0 = i;
        this.n0 = i2;
        this.o0 = ad7Var;
        this.p0 = ad7Var2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        ad7 ad7Var = this.o0;
        ad7 ad7Var2 = this.p0;
        return new dl6(this.k0, this.l0, this.m0, this.n0, ad7Var, ad7Var2, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0 A[RETURN] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        ArrayList arrayListU1;
        int i;
        ArrayList arrayList;
        int size;
        int i2;
        byte b = this.j0;
        dj9 dj9Var = dj9.a;
        String str = this.l0;
        tj6 tj6Var = this.k0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.j0 = (byte) 1;
            obj = tj6Var.e(str, this);
            if (obj != jm1Var) {
            }
        }
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b == 4) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.i0 = null;
                this.j0 = (byte) 4;
                return tj6Var.k(str, jCurrentTimeMillis, this) != jm1Var ? jm1Var : dj9Var;
            }
            arrayListU1 = this.i0;
            x32.R(obj);
            arrayList = new ArrayList(j81.r0(arrayListU1, 10));
            size = arrayListU1.size();
            int i3 = 0;
            i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayListU1.get(i2);
                i2++;
                int i4 = i3 + 1;
                if (i3 < 0) {
                    r55.l0();
                    throw null;
                }
                arrayList.add(jm6.a((jm6) obj2, i3));
                i3 = i4;
            }
            this.i0 = null;
            this.j0 = (byte) 3;
            if (tj6Var.g(arrayList, this) != jm1Var) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                this.i0 = null;
                this.j0 = (byte) 4;
                if (tj6Var.k(str, jCurrentTimeMillis2, this) != jm1Var) {
                }
            }
        }
        x32.R(obj);
        arrayListU1 = i81.u1((Collection) obj);
        int i5 = this.m0;
        if (i5 >= 0 && i5 < arrayListU1.size() && (i = this.n0) >= 0 && i < arrayListU1.size()) {
            jm6 jm6Var = (jm6) arrayListU1.remove(i5);
            arrayListU1.add(i, jm6Var);
            this.o0.X = jm6Var;
            this.p0.X = i81.M0(i + 1, arrayListU1);
            this.i0 = arrayListU1;
            this.j0 = (byte) 2;
            if (tj6Var.b(str, this) != jm1Var) {
                arrayList = new ArrayList(j81.r0(arrayListU1, 10));
                size = arrayListU1.size();
                int i32 = 0;
                i2 = 0;
                while (i2 < size) {
                }
                this.i0 = null;
                this.j0 = (byte) 3;
                if (tj6Var.g(arrayList, this) != jm1Var) {
                }
            }
        }
    }
}
