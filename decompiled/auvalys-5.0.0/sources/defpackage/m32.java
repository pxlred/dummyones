package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m32 extends ap2 {
    public final ap2 Z;

    public m32(ap2 ap2Var) {
        ap2Var.getClass();
        this.Z = ap2Var;
    }

    @Override // defpackage.ap2
    public final ro2 E(v86 v86Var) {
        v86Var.getClass();
        ro2 ro2VarE = this.Z.E(v86Var);
        if (ro2VarE == null) {
            return null;
        }
        v86 v86Var2 = (v86) ro2VarE.d;
        if (v86Var2 == null) {
            return ro2VarE;
        }
        boolean z = ro2VarE.b;
        boolean z2 = ro2VarE.c;
        Long l = (Long) ro2VarE.e;
        Long l2 = (Long) ro2VarE.f;
        Long l3 = (Long) ro2VarE.g;
        Long l4 = (Long) ro2VarE.h;
        Map map = (Map) ro2VarE.i;
        map.getClass();
        return new ro2(z, z2, v86Var2, l, l2, l3, l4, map);
    }

    @Override // defpackage.ap2
    public final l44 H(v86 v86Var) {
        return this.Z.H(v86Var);
    }

    @Override // defpackage.ap2
    public final c68 K(v86 v86Var, boolean z) throws IOException {
        v86 v86VarC = v86Var.c();
        if (v86VarC != null) {
            et etVar = new et();
            while (v86VarC != null && !w(v86VarC)) {
                etVar.addFirst(v86VarC);
                v86VarC = v86VarC.c();
            }
            Iterator<E> it = etVar.iterator();
            while (it.hasNext()) {
                l((v86) it.next());
            }
        }
        return this.Z.K(v86Var, z);
    }

    @Override // defpackage.ap2
    public final zd8 N(v86 v86Var) {
        v86Var.getClass();
        return this.Z.N(v86Var);
    }

    @Override // defpackage.ap2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.Z.close();
    }

    @Override // defpackage.ap2
    public final c68 d(v86 v86Var) {
        return this.Z.d(v86Var);
    }

    @Override // defpackage.ap2
    public final void j(v86 v86Var, v86 v86Var2) throws IOException {
        v86Var2.getClass();
        this.Z.j(v86Var, v86Var2);
    }

    @Override // defpackage.ap2
    public final void l(v86 v86Var) throws IOException {
        v86Var.getClass();
        this.Z.l(v86Var);
    }

    @Override // defpackage.ap2
    public final void p(v86 v86Var) {
        v86Var.getClass();
        this.Z.p(v86Var);
    }

    public final String toString() {
        return dd7.a(m32.class).c() + '(' + this.Z + ')';
    }

    @Override // defpackage.ap2
    public final List y(v86 v86Var) throws IOException {
        List<v86> listY = this.Z.y(v86Var);
        ArrayList arrayList = new ArrayList();
        for (v86 v86Var2 : listY) {
            v86Var2.getClass();
            arrayList.add(v86Var2);
        }
        m81.t0(arrayList);
        return arrayList;
    }
}
