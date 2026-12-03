package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cc6 extends l3 implements rm3, Collection, o44 {
    public static final cc6 h0;
    public final Object X;
    public final Object Y;
    public final tb6 Z;

    static {
        u02 u02Var = u02.k0;
        h0 = new cc6(u02Var, u02Var, tb6.Z);
    }

    public cc6(Object obj, Object obj2, tb6 tb6Var) {
        this.X = obj;
        this.Y = obj2;
        this.Z = tb6Var;
    }

    @Override // defpackage.u0
    public final int a() {
        tb6 tb6Var = this.Z;
        tb6Var.getClass();
        return tb6Var.Y;
    }

    public final cc6 b(Object obj) {
        tb6 tb6VarC = this.Z;
        ek4 ek4Var = (ek4) tb6VarC.get(obj);
        if (ek4Var == null) {
            return this;
        }
        Object obj2 = ek4Var.a;
        Object obj3 = ek4Var.b;
        uf9 uf9Var = tb6VarC.X;
        uf9 uf9VarV = uf9Var.v(obj != null ? obj.hashCode() : 0, 0, obj);
        if (uf9Var != uf9VarV) {
            tb6VarC = uf9VarV == null ? tb6.Z : new tb6(uf9VarV, tb6VarC.Y - 1);
        }
        u02 u02Var = u02.k0;
        if (obj2 != u02Var) {
            Object obj4 = tb6VarC.get(obj2);
            obj4.getClass();
            tb6VarC = tb6VarC.c(obj2, new ek4(((ek4) obj4).a, obj3));
        }
        if (obj3 != u02Var) {
            Object obj5 = tb6VarC.get(obj3);
            obj5.getClass();
            tb6VarC = tb6VarC.c(obj3, new ek4(obj2, ((ek4) obj5).b));
        }
        Object obj6 = obj2 != u02Var ? this.X : obj3;
        if (obj3 != u02Var) {
            obj2 = this.Y;
        }
        return new cc6(obj6, obj2, tb6VarC);
    }

    @Override // defpackage.u0, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.Z.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new n33(this.X, this.Z);
    }
}
