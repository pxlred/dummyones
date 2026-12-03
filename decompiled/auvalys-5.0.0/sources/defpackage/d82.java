package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d82 extends sg7 implements v13 {
    public jn6 Z;
    public int h0;
    public byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ vc7 k0;
    public final /* synthetic */ ad7 l0;
    public final /* synthetic */ ad7 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d82(vc7 vc7Var, ad7 ad7Var, ad7 ad7Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = vc7Var;
        this.l0 = ad7Var;
        this.m0 = ad7Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((d82) o((ek1) obj2, (bu8) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        d82 d82Var = new d82(this.k0, this.l0, this.m0, ek1Var);
        d82Var.j0 = obj;
        return d82Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r1 = 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce A[EDGE_INSN: B:69:0x00ce->B:45:0x00ce BREAK  A[LOOP:0: B:40:0x00bb->B:44:0x00cb], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00af -> B:39:0x00b2). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        bu8 bu8Var;
        byte b;
        Object objD;
        byte b2;
        jn6 jn6Var;
        int size;
        int i;
        int size2;
        int i2;
        byte b3;
        Object objD2;
        Object obj2;
        Object obj3;
        byte b4 = this.i0;
        jn6 jn6Var2 = null;
        byte b5 = 2;
        byte b6 = 1;
        jm1 jm1Var = jm1.X;
        if (b4 == 0) {
            x32.R(obj);
            bu8Var = (bu8) this.j0;
            b = 0;
            if (b != 0) {
            }
        } else {
            if (b4 == 1) {
                ?? r1 = this.h0;
                bu8Var = (bu8) this.j0;
                x32.R(obj);
                objD = obj;
                b2 = r1;
                jn6Var = (jn6) objD;
                List list = jn6Var.a;
                size = list.size();
                i = 0;
                while (true) {
                    if (i >= size) {
                    }
                    i++;
                }
                List list2 = jn6Var.a;
                size2 = list2.size();
                while (i2 < size2) {
                }
                if (jn6Var.c != b5) {
                }
                this.j0 = bu8Var;
                this.Z = jn6Var;
                this.h0 = b3;
                this.i0 = b5;
                objD2 = bu8Var.d(kn6.Z, this);
                if (objD2 != jm1Var) {
                }
                return jm1Var;
            }
            if (b4 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ?? r12 = this.h0;
            jn6 jn6Var3 = this.Z;
            bu8 bu8Var2 = (bu8) this.j0;
            x32.R(obj);
            ?? r4 = true;
            objD2 = obj;
            byte b7 = r12;
            List list3 = ((jn6) objD2).a;
            int size3 = list3.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size3) {
                    break;
                }
                if (((rn6) list3.get(i3)).c()) {
                    b7 = r4;
                    break;
                }
                i3++;
            }
            ad7 ad7Var = this.l0;
            boolean zL0 = kz7.l0(jn6Var3, ((rn6) ad7Var.X).a);
            List list4 = jn6Var3.a;
            ad7 ad7Var2 = this.m0;
            if (!zL0) {
                int size4 = list4.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size4) {
                        obj3 = jn6Var2;
                        break;
                    }
                    obj3 = list4.get(i4);
                    if (((rn6) obj3).d) {
                        break;
                    }
                    i4++;
                }
                rn6 rn6Var = (rn6) obj3;
                if (rn6Var == null) {
                    byte b8 = r4;
                    b6 = b8;
                    bu8Var = bu8Var2;
                    b = b8;
                    if (b != 0) {
                        return dj9.a;
                    }
                    this.j0 = bu8Var;
                    this.Z = jn6Var2;
                    this.h0 = b;
                    this.i0 = b6;
                    objD = bu8Var.d(kn6.Y, this);
                    b2 = b;
                    if (objD != jm1Var) {
                        jn6Var = (jn6) objD;
                        List list5 = jn6Var.a;
                        size = list5.size();
                        i = 0;
                        while (true) {
                            if (i >= size) {
                                b2 = b6;
                                break;
                            }
                            if (!s22.s((rn6) list5.get(i))) {
                                break;
                            }
                            i++;
                        }
                        List list22 = jn6Var.a;
                        size2 = list22.size();
                        for (i2 = 0; i2 < size2; i2++) {
                            rn6 rn6Var2 = (rn6) list22.get(i2);
                            if (rn6Var2.c() || s22.P(rn6Var2, bu8Var.i0.C0, bu8Var.j())) {
                                break;
                            }
                        }
                        if (jn6Var.c != b5) {
                            r4 = true;
                            this.k0.X = true;
                            b3 = 1;
                        } else {
                            r4 = true;
                            b3 = b2;
                        }
                        this.j0 = bu8Var;
                        this.Z = jn6Var;
                        this.h0 = b3;
                        this.i0 = b5;
                        objD2 = bu8Var.d(kn6.Z, this);
                        if (objD2 != jm1Var) {
                            bu8Var2 = bu8Var;
                            jn6Var3 = jn6Var;
                            b7 = b3;
                            List list32 = ((jn6) objD2).a;
                            int size32 = list32.size();
                            int i32 = 0;
                            while (true) {
                                if (i32 >= size32) {
                                }
                                i32++;
                            }
                            ad7 ad7Var3 = this.l0;
                            boolean zL02 = kz7.l0(jn6Var3, ((rn6) ad7Var3.X).a);
                            List list42 = jn6Var3.a;
                            ad7 ad7Var22 = this.m0;
                            if (!zL02) {
                                int size5 = list42.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= size5) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = list42.get(i5);
                                    if (qn6.a(((rn6) obj2).a, ((rn6) ad7Var3.X).a)) {
                                        break;
                                    }
                                    i5++;
                                }
                                ad7Var22.X = obj2;
                            }
                        }
                    }
                    return jm1Var;
                }
                ad7Var3.X = rn6Var;
                ad7Var22.X = rn6Var;
            }
            bu8Var = bu8Var2;
            jn6Var2 = null;
            b5 = 2;
            b6 = 1;
            b = b7;
            if (b != 0) {
            }
        }
    }
}
