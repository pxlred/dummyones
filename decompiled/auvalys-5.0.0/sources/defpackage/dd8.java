package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dd8 extends vt8 implements h13 {
    public Iterator i0;
    public byte j0;
    public final /* synthetic */ ArrayList k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ vb8 m0;
    public final /* synthetic */ long n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd8(long j, ek1 ek1Var, vb8 vb8Var, ArrayList arrayList, boolean z) {
        super(1, ek1Var);
        this.k0 = arrayList;
        this.l0 = z;
        this.m0 = vb8Var;
        this.n0 = j;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        vb8 vb8Var = this.m0;
        return new dd8(this.n0, (ek1) obj, vb8Var, this.k0, this.l0).q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Iterator it;
        Object obj2;
        byte b = this.j0;
        if (b == 0) {
            x32.R(obj);
            it = i81.C0(this.k0, 500).iterator();
        } else {
            if (b != 1 && b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = this.i0;
            x32.R(obj);
        }
        while (true) {
            boolean zHasNext = it.hasNext();
            Object obj3 = dj9.a;
            if (!zHasNext) {
                return obj3;
            }
            List list = (List) it.next();
            obj2 = jm1.X;
            boolean z = this.l0;
            vb8 vb8Var = this.m0;
            this.i0 = it;
            if (z) {
                this.j0 = (byte) 1;
                if (vb8Var.a(list, this.n0, this) == obj2) {
                    break;
                }
            } else {
                this.j0 = (byte) 2;
                vb8Var.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("UPDATE song SET addedAt = NULL, likedAt = NULL WHERE id IN (");
                String strQ = fo0.q(list, sb, ")");
                Object objV = sd0.V(this, new z5(strQ, list, (byte) 18), vb8Var.a, false, true);
                if (objV == obj2) {
                    obj3 = objV;
                }
                if (obj3 == obj2) {
                    break;
                }
            }
        }
        return obj2;
    }
}
