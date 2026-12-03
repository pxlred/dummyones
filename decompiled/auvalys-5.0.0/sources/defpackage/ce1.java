package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ce1 implements v13, x13, y13, z13, a23, b23, c23, d23, g13, i13, k13, l13, m13, n13, o13, p13, q13, s13, t13 {
    public final int X;
    public final boolean Y;
    public Object Z;
    public zb7 h0;
    public ArrayList i0;

    public ce1(int i, boolean z, Object obj) {
        this.X = i;
        this.Y = z;
        this.Z = obj;
    }

    @Override // defpackage.x13
    public final /* bridge */ /* synthetic */ Object d(Object obj, Object obj2, Object obj3) {
        return g(obj, (lf1) obj2, ((Number) obj3).intValue());
    }

    public final Object e(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(this.X);
        q(b33Var);
        int iX = i | (b33Var.g(this) ? rw.x(2, 0) : rw.x(1, 0));
        Object obj = this.Z;
        eh9.U(2, obj);
        Object objL = ((v13) obj).l(b33Var, Integer.valueOf(iX));
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new be1(2, this, ce1.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8, (byte) 0);
        }
        return objL;
    }

    public final Object g(Object obj, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(this.X);
        q(b33Var);
        int iX = b33Var.g(this) ? rw.x(2, 1) : rw.x(1, 1);
        Object obj2 = this.Z;
        eh9.U(3, obj2);
        Object objD = ((x13) obj2).d(obj, b33Var, Integer.valueOf(iX | i));
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(this, obj, i, (byte) 5);
        }
        return objD;
    }

    public final Object h(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(this.X);
        q(b33Var);
        int iX = b33Var.g(this) ? rw.x(2, 6) : rw.x(1, 6);
        Object obj5 = this.Z;
        eh9.U(8, obj5);
        Object objK = ((c23) obj5).k(obj, bool, obj2, obj3, obj4, b33Var, Integer.valueOf(i | iX));
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new en(this, obj, bool, obj2, obj3, obj4, i);
        }
        return objK;
    }

    public final Object i(Object obj, Object obj2, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(this.X);
        q(b33Var);
        int iX = b33Var.g(this) ? rw.x(2, 2) : rw.x(1, 2);
        Object obj3 = this.Z;
        eh9.U(4, obj3);
        Object objJ = ((y13) obj3).j(obj, obj2, b33Var, Integer.valueOf(iX | i));
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh(this, obj, obj2, i);
        }
        return objJ;
    }

    @Override // defpackage.y13
    public final /* bridge */ /* synthetic */ Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        return i(obj, obj2, (lf1) obj3, ((Number) obj4).intValue());
    }

    @Override // defpackage.c23
    public final /* bridge */ /* synthetic */ Object k(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, b33 b33Var, Integer num) {
        return h(obj, bool, obj2, obj3, obj4, b33Var, num.intValue());
    }

    @Override // defpackage.v13
    public final /* bridge */ /* synthetic */ Object l(Object obj, Object obj2) {
        return e(((Number) obj2).intValue(), (lf1) obj);
    }

    @Override // defpackage.z13
    public final /* bridge */ /* synthetic */ Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return o(obj, obj2, obj3, (lf1) obj4, ((Number) obj5).intValue());
    }

    @Override // defpackage.a23
    public final /* bridge */ /* synthetic */ Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        return p(obj, obj2, obj3, obj4, (lf1) obj5, ((Number) serializable).intValue());
    }

    public final Object o(Object obj, Object obj2, Object obj3, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(this.X);
        q(b33Var);
        int iX = b33Var.g(this) ? rw.x(2, 3) : rw.x(1, 3);
        Object obj4 = this.Z;
        eh9.U(5, obj4);
        Object objM = ((z13) obj4).m(obj, obj2, obj3, b33Var, Integer.valueOf(iX | i));
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ae1((byte) 0, i, this, obj, obj2, obj3);
        }
        return objM;
    }

    public final Object p(Object obj, Object obj2, Object obj3, Object obj4, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(this.X);
        q(b33Var);
        int iX = b33Var.g(this) ? rw.x(2, 4) : rw.x(1, 4);
        Object obj5 = this.Z;
        eh9.U(6, obj5);
        Object objN = ((a23) obj5).n(obj, obj2, obj3, obj4, b33Var, Integer.valueOf(i | iX));
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new sb(this, obj, obj2, obj3, obj4, i, (byte) 2);
        }
        return objN;
    }

    public final void q(lf1 lf1Var) {
        zb7 zb7VarA;
        if (!this.Y || (zb7VarA = ((b33) lf1Var).A()) == null) {
            return;
        }
        zb7VarA.f();
        zb7 zb7Var = this.h0;
        if (zb7Var == null || !zb7Var.a() || zb7Var == zb7VarA || tt3.o0(zb7Var.c, zb7VarA.c)) {
            this.h0 = zb7VarA;
            return;
        }
        ArrayList arrayList = this.i0;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.i0 = arrayList2;
            arrayList2.add(zb7VarA);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zb7 zb7Var2 = (zb7) arrayList.get(i);
            if (zb7Var2 == null || !zb7Var2.a() || zb7Var2 == zb7VarA || tt3.o0(zb7Var2.c, zb7VarA.c)) {
                arrayList.set(i, zb7VarA);
                return;
            }
        }
        arrayList.add(zb7VarA);
    }
}
