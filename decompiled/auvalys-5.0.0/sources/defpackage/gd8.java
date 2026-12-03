package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gd8 extends vt8 implements h13 {
    public Iterator i0;
    public List j0;
    public byte k0;
    public final /* synthetic */ ArrayList l0;
    public final /* synthetic */ vb8 m0;
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ long o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd8(long j, ek1 ek1Var, vb8 vb8Var, ArrayList arrayList, boolean z) {
        super(1, ek1Var);
        this.l0 = arrayList;
        this.m0 = vb8Var;
        this.n0 = z;
        this.o0 = j;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        boolean z = this.n0;
        return new gd8(this.o0, (ek1) obj, this.m0, this.l0, z).q(dj9.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00ad -> B:14:0x005f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00b0 -> B:14:0x005f). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Iterator it;
        List list;
        byte b = this.k0;
        long j = this.o0;
        boolean z = this.n0;
        vb8 vb8Var = this.m0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            ArrayList arrayList = this.l0;
            ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                arrayList2.add(((xb8) obj2).a);
            }
            it = i81.C0(arrayList2, 500).iterator();
        } else if (b == 1) {
            List list2 = this.j0;
            Iterator it2 = this.i0;
            x32.R(obj);
            list = list2;
            it = it2;
            if (!z) {
                this.i0 = it;
                this.j0 = null;
                this.k0 = (byte) 2;
                if (vb8Var.a(list, j, this) != jm1Var) {
                }
                return jm1Var;
            }
        } else {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.i0;
            x32.R(obj);
        }
        boolean zHasNext = it.hasNext();
        Object obj3 = dj9.a;
        if (!zHasNext) {
            list = (List) it.next();
            Long l = z ? new Long(j) : null;
            this.i0 = it;
            this.j0 = list;
            this.k0 = (byte) 1;
            vb8Var.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append("UPDATE song SET likedAt = ? WHERE id IN (");
            Object objV = sd0.V(this, new iv4(fo0.q(list, sb, ")"), l, list, (byte) 1), vb8Var.a, false, true);
            if (objV == jm1Var) {
                obj3 = objV;
            }
            if (obj3 != jm1Var) {
                if (!z) {
                }
                boolean zHasNext2 = it.hasNext();
                Object obj32 = dj9.a;
                if (!zHasNext2) {
                    return obj32;
                }
            }
            return jm1Var;
        }
    }
}
