package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nw8 extends vt8 implements h13 {
    public int i0;
    public Iterator j0;
    public bc k0;
    public dc l0;
    public byte m0;
    public final /* synthetic */ ArrayList n0;
    public final /* synthetic */ f6 o0;
    public final /* synthetic */ long p0;
    public final /* synthetic */ ArrayList q0;
    public final /* synthetic */ boolean r0;
    public final /* synthetic */ Set s0;
    public final /* synthetic */ HashSet t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw8(ArrayList arrayList, f6 f6Var, long j, ArrayList arrayList2, boolean z, Set set, HashSet hashSet, ek1 ek1Var) {
        super(1, ek1Var);
        this.n0 = arrayList;
        this.o0 = f6Var;
        this.p0 = j;
        this.q0 = arrayList2;
        this.r0 = z;
        this.s0 = set;
        this.t0 = hashSet;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        Set set = this.s0;
        HashSet hashSet = this.t0;
        return new nw8(this.n0, this.o0, this.p0, this.q0, this.r0, set, hashSet, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:39:0x00f4, B:41:0x00f8], limit reached: 64 */
    /* JADX WARN: Path cross not found for [B:41:0x00f8, B:39:0x00f4], limit reached: 64 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0116  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00df -> B:36:0x00e4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00eb -> B:38:0x00f2). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Iterator it;
        int i;
        Object objV;
        bc bcVar;
        Iterator it2;
        int i2;
        dc dcVar;
        Object obj2;
        jm1 jm1Var;
        Object obj3;
        dc dcVarA;
        Set set;
        Iterator it3;
        int i3;
        byte b = this.m0;
        dj9 dj9Var = dj9.a;
        f6 f6Var = this.o0;
        dc dcVar2 = null;
        jm1 jm1Var2 = jm1.X;
        if (b == 0) {
            x32.R(obj);
            it = this.n0.iterator();
            i = 0;
            if (!it.hasNext()) {
            }
        } else if (b == 1) {
            i2 = this.i0;
            bc bcVar2 = this.k0;
            Iterator it4 = this.j0;
            x32.R(obj);
            bcVar = bcVar2;
            it2 = it4;
            objV = obj;
            dcVar = (dc) objV;
            if (dcVar == null) {
            }
            if (obj2 != null) {
            }
            dcVarA = dc.a(xk1.f(bcVar, dcVar), null, null, null, null, null, null, null, obj3, 0L, 1791);
            if (dcVarA.equals(dcVar)) {
            }
        } else {
            if (b != 2) {
                if (b != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = this.i0;
                it3 = this.j0;
                x32.R(obj);
                while (it3.hasNext()) {
                    String str = (String) it3.next();
                    if (!this.t0.contains(str)) {
                        this.j0 = it3;
                        this.k0 = null;
                        this.l0 = null;
                        this.i0 = i3;
                        this.m0 = (byte) 3;
                        Object objV2 = sd0.V(this, new w5(str, (byte) 10), f6Var.a, false, true);
                        if (objV2 != jm1Var2) {
                            objV2 = dj9Var;
                        }
                        if (objV2 == jm1Var2) {
                            return jm1Var2;
                        }
                    }
                }
                return dj9Var;
            }
            i2 = this.i0;
            dc dcVar3 = this.l0;
            bcVar = this.k0;
            Iterator it5 = this.j0;
            x32.R(obj);
            dc dcVar4 = dcVar3;
            i = i2;
            it = it5;
            dcVar = dcVar4;
            if (dcVar != null || dcVar.h == null) {
                this.q0.add(bcVar.a);
            }
            dcVar2 = null;
            if (!it.hasNext()) {
                bcVar = (bc) it.next();
                String str2 = bcVar.a;
                this.j0 = it;
                this.k0 = bcVar;
                this.l0 = dcVar2;
                this.i0 = i;
                this.m0 = (byte) 1;
                objV = sd0.V(this, new w5(str2, (byte) 7), f6Var.a, true, false);
                if (objV != jm1Var2) {
                    int i4 = i;
                    it2 = it;
                    i2 = i4;
                    dcVar = (dc) objV;
                    obj2 = dcVar == null ? dcVar.i : dcVar2;
                    if (obj2 != null) {
                        jm1Var = jm1Var2;
                        Object l = new Long(this.p0 - (i2 * 1000));
                        i2++;
                        obj3 = l;
                    } else {
                        jm1Var = jm1Var2;
                        obj3 = obj2;
                    }
                    dcVarA = dc.a(xk1.f(bcVar, dcVar), null, null, null, null, null, null, null, obj3, 0L, 1791);
                    if (dcVarA.equals(dcVar)) {
                        this.j0 = it2;
                        this.k0 = bcVar;
                        this.l0 = dcVar;
                        this.i0 = i2;
                        this.m0 = (byte) 2;
                        Object objV3 = sd0.V(this, new y(f6Var, dcVarA, (byte) 8), f6Var.a, false, true);
                        jm1Var2 = jm1Var;
                        if (objV3 != jm1Var2) {
                            objV3 = dj9Var;
                        }
                        if (objV3 != jm1Var2) {
                            it5 = it2;
                            dcVar3 = dcVar;
                            dc dcVar42 = dcVar3;
                            i = i2;
                            it = it5;
                            dcVar = dcVar42;
                            if (dcVar != null) {
                            }
                            this.q0.add(bcVar.a);
                            dcVar2 = null;
                            if (!it.hasNext()) {
                                if (this.r0 && (set = this.s0) != null) {
                                    it3 = set.iterator();
                                    i3 = i;
                                    while (it3.hasNext()) {
                                    }
                                }
                                return dj9Var;
                            }
                        }
                    } else {
                        jm1Var2 = jm1Var;
                        Iterator it6 = it2;
                        i = i2;
                        it = it6;
                        if (dcVar != null) {
                        }
                        this.q0.add(bcVar.a);
                        dcVar2 = null;
                        if (!it.hasNext()) {
                        }
                    }
                }
                return jm1Var2;
            }
        }
    }
}
