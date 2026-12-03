package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wg5 extends vt8 implements h13 {
    public byte i0;
    public final /* synthetic */ tj6 j0;
    public final /* synthetic */ fk6 k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ String m0;
    public final /* synthetic */ long n0;
    public final /* synthetic */ String o0;
    public final /* synthetic */ String p0;
    public final /* synthetic */ String q0;
    public final /* synthetic */ List r0;
    public final /* synthetic */ List s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg5(tj6 tj6Var, fk6 fk6Var, String str, String str2, long j, String str3, String str4, String str5, List list, List list2, ek1 ek1Var) {
        super(1, ek1Var);
        this.j0 = tj6Var;
        this.k0 = fk6Var;
        this.l0 = str;
        this.m0 = str2;
        this.n0 = j;
        this.o0 = str3;
        this.p0 = str4;
        this.q0 = str5;
        this.r0 = list;
        this.s0 = list2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        List list = this.r0;
        List list2 = this.s0;
        return new wg5(this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, list, list2, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0116, code lost:
    
        if (r7.g(r1, r26) != r10) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e0  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        String str;
        String str2;
        Integer num;
        Integer num2;
        fk6 fk6VarA;
        byte b = this.i0;
        List list = this.s0;
        List list2 = this.r0;
        tj6 tj6Var = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            fk6 fk6Var = this.k0;
            fk6 fk6Var2 = fk6Var == null ? new fk6(this.l0, this.m0, null, null, null, false, false, this.n0, 0L, null, null, 1916) : fk6Var;
            if (fk6Var == null || (str = fk6Var.b) == null) {
                str = this.m0;
            }
            String str3 = str;
            String str4 = this.o0;
            if (str4 == null) {
                if (fk6Var == null) {
                    str2 = null;
                    if (fk6Var != null || (str = fk6Var.d) == null) {
                        String str5 = this.p0;
                    }
                    String str6 = str5;
                    boolean z = fk6Var == null ? fk6Var.f : false;
                    num = new Integer(list2.size());
                    if (!(num.intValue() <= 0)) {
                        num = null;
                    }
                    if (num == null) {
                        if (fk6Var == null) {
                            num2 = null;
                            fk6VarA = fk6.a(fk6Var2, str3, str2, str6, this.q0, z, this.n0, num2, 705);
                            this.i0 = (byte) 1;
                            if (tj6Var.l(fk6VarA, this) != jm1Var) {
                            }
                            return jm1Var;
                        }
                        num = fk6Var.k;
                    }
                    num2 = num;
                    fk6VarA = fk6.a(fk6Var2, str3, str2, str6, this.q0, z, this.n0, num2, 705);
                    this.i0 = (byte) 1;
                    if (tj6Var.l(fk6VarA, this) != jm1Var) {
                    }
                    return jm1Var;
                }
                str4 = fk6Var.c;
            }
            str2 = str4;
            if (fk6Var != null) {
            }
            String str52 = this.p0;
            String str62 = str52;
            if (fk6Var == null) {
            }
            num = new Integer(list2.size());
            if (!(num.intValue() <= 0)) {
            }
            if (num == null) {
            }
            num2 = num;
            fk6VarA = fk6.a(fk6Var2, str3, str2, str62, this.q0, z, this.n0, num2, 705);
            this.i0 = (byte) 1;
            if (tj6Var.l(fk6VarA, this) != jm1Var) {
            }
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
        } else {
            if (b != 2) {
                if (b == 3) {
                    x32.R(obj);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    r55.l0();
                    throw null;
                }
                String str7 = ((xb8) obj2).a;
                oc9 oc9Var = (oc9) i81.M0(i, list2);
                arrayList.add(new jm6(i, this.n0, this.l0, str7, oc9Var != null ? oc9Var.i : null));
                i = i2;
            }
            this.i0 = (byte) 3;
        }
        if (!list.isEmpty()) {
            this.i0 = (byte) 2;
            if (tj6Var.b(this.l0, this) != jm1Var) {
                ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
                int i3 = 0;
                while (r2.hasNext()) {
                }
                this.i0 = (byte) 3;
            }
            return jm1Var;
        }
        return dj9.a;
    }
}
