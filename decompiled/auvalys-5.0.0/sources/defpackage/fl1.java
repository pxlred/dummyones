package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fl1 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ rc4 Y;

    public /* synthetic */ fl1(rc4 rc4Var, byte b) {
        this.X = b;
        this.Y = rc4Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        rc4 rc4Var = this.Y;
        switch (b) {
            case 0:
                x64 x64Var = (x64) obj;
                d79 d79VarD = rc4Var.d();
                if (d79VarD != null) {
                    d79VarD.c = x64Var;
                }
                return dj9Var;
            case 1:
                e86 e86Var = rc4Var.t;
                h69 h69Var = (h69) obj;
                String str = h69Var.a.Y;
                cp cpVar = rc4Var.j;
                if (!tt3.o0(str, cpVar != null ? cpVar.Y : null)) {
                    rc4Var.k.setValue(o83.X);
                    if (((Boolean) e86Var.getValue()).booleanValue()) {
                        e86Var.setValue(Boolean.FALSE);
                    } else {
                        rc4Var.s.setValue(Boolean.FALSE);
                    }
                }
                long j = q79.b;
                rc4Var.f(j);
                rc4Var.e(j);
                rc4Var.u.b(h69Var);
                rc4Var.b.b();
                return dj9Var;
            case 2:
                rc4Var.r.b(((nl3) obj).a);
                return dj9Var;
            case 3:
                return Boolean.valueOf(rc4Var.r.b(((nl3) obj).a));
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                rc4Var.q.setValue(bool);
                return dj9Var;
        }
    }
}
