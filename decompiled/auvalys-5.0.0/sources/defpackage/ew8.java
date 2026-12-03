package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ew8 extends vt8 implements h13 {
    public int i0;
    public Iterator j0;
    public Object k0;
    public Iterator l0;
    public byte m0;
    public final /* synthetic */ List n0;
    public final /* synthetic */ f6 o0;
    public final /* synthetic */ long p0;
    public final /* synthetic */ boolean q0;
    public final /* synthetic */ Set r0;
    public final /* synthetic */ HashSet s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew8(List list, f6 f6Var, long j, boolean z, Set set, HashSet hashSet, ek1 ek1Var) {
        super(1, ek1Var);
        this.n0 = list;
        this.o0 = f6Var;
        this.p0 = j;
        this.q0 = z;
        this.r0 = set;
        this.s0 = hashSet;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        Set set = this.r0;
        HashSet hashSet = this.s0;
        return new ew8(this.n0, this.o0, this.p0, this.q0, set, hashSet, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Path cross not found for [B:13:0x005b, B:21:0x0088], limit reached: 57 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0101  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0085 -> B:13:0x005b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x008a -> B:13:0x005b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00b7 -> B:30:0x00bc). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Iterator it;
        int i;
        Object objV;
        oc9 oc9Var;
        xb8 xb8Var;
        Object objV2;
        Set set;
        Iterator it2;
        int i2;
        byte b = this.m0;
        dj9 dj9Var = dj9.a;
        f6 f6Var = this.o0;
        byte b2 = 1;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            it = this.n0.iterator();
            i = 0;
            if (it.hasNext()) {
            }
        } else if (b == 1) {
            int i3 = this.i0;
            oc9 oc9Var2 = (oc9) this.k0;
            Iterator it3 = this.j0;
            x32.R(obj);
            i = i3;
            it = it3;
            oc9Var = oc9Var2;
            objV = obj;
            xb8Var = (xb8) objV;
            if (xb8Var != null) {
                String str = oc9Var.a;
                Long l = new Long(this.p0 - (i * 1000));
                this.j0 = it;
                this.k0 = null;
                this.l0 = null;
                this.i0 = i;
                this.m0 = (byte) 2;
                objV2 = sd0.V(this, new b6(l, str, (byte) 0), f6Var.a, false, true);
                if (objV2 != jm1Var) {
                }
                if (objV2 != jm1Var) {
                }
                return jm1Var;
            }
            if (it.hasNext()) {
            }
        } else {
            if (b != 2) {
                if (b != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = this.i0;
                it2 = this.l0;
                f6Var = (f6) this.k0;
                x32.R(obj);
                while (it2.hasNext()) {
                    List list = (List) it2.next();
                    this.j0 = null;
                    this.k0 = f6Var;
                    this.l0 = it2;
                    this.i0 = i2;
                    this.m0 = (byte) 3;
                    f6Var.getClass();
                    StringBuilder sb = new StringBuilder();
                    sb.append("UPDATE song SET addedAt = NULL WHERE id IN (");
                    Object objV3 = sd0.V(this, new z5(fo0.q(list, sb, ")"), list, b2), f6Var.a, false, true);
                    if (objV3 != jm1Var) {
                        objV3 = dj9Var;
                    }
                    if (objV3 == jm1Var) {
                        return jm1Var;
                    }
                }
                return dj9Var;
            }
            int i4 = this.i0;
            Iterator it4 = this.j0;
            x32.R(obj);
            Iterator it5 = it4;
            i = i4 + 1;
            it = it5;
            if (it.hasNext()) {
                oc9Var = (oc9) it.next();
                String str2 = oc9Var.a;
                this.j0 = it;
                this.k0 = oc9Var;
                this.l0 = null;
                this.i0 = i;
                this.m0 = (byte) 1;
                objV = sd0.V(this, new w5(str2, (byte) 5), f6Var.a, true, false);
                if (objV != jm1Var) {
                    xb8Var = (xb8) objV;
                    if (xb8Var != null && xb8Var.l == null) {
                        String str3 = oc9Var.a;
                        Long l2 = new Long(this.p0 - (i * 1000));
                        this.j0 = it;
                        this.k0 = null;
                        this.l0 = null;
                        this.i0 = i;
                        this.m0 = (byte) 2;
                        objV2 = sd0.V(this, new b6(l2, str3, (byte) 0), f6Var.a, false, true);
                        if (objV2 != jm1Var) {
                            objV2 = dj9Var;
                        }
                        if (objV2 != jm1Var) {
                            int i5 = i;
                            it4 = it;
                            i4 = i5;
                            Iterator it52 = it4;
                            i = i4 + 1;
                            it = it52;
                            if (it.hasNext()) {
                                if (this.q0 && (set = this.r0) != null) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj2 : set) {
                                        if (!this.s0.contains((String) obj2)) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    it2 = i81.C0(arrayList, 500).iterator();
                                    i2 = i;
                                    while (it2.hasNext()) {
                                    }
                                }
                                return dj9Var;
                            }
                        }
                    } else if (it.hasNext()) {
                    }
                }
                return jm1Var;
            }
        }
    }
}
