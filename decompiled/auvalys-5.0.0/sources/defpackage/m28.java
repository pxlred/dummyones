package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m28 {
    public final im1 a;
    public final bq b;
    public final String c;
    public final e86 d;
    public final e86 e;
    public final e86 f;

    public m28(bq bqVar, im1 im1Var, String str) {
        bqVar.getClass();
        this.a = im1Var;
        this.b = bqVar;
        this.c = str;
        this.d = n62.N(i28.a);
        this.e = n62.N(null);
        this.f = n62.N(Boolean.FALSE);
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        l28 l28Var;
        Object next;
        if (fk1Var instanceof l28) {
            l28Var = (l28) fk1Var;
            int i = l28Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                l28Var.j0 = i - Integer.MIN_VALUE;
            } else {
                l28Var = new l28(this, fk1Var);
            }
        }
        Object objV = l28Var.h0;
        int i2 = l28Var.j0;
        if (i2 == 0) {
            x32.R(objV);
            tj6 tj6VarW = this.b.a().w();
            l28Var.j0 = 1;
            objV = sd0.V(l28Var, new vg6((byte) 15), tj6VarW.a, true, false);
            jm1 jm1Var = jm1.X;
            if (objV == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objV);
        }
        Iterator it = ((Iterable) objV).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (tt3.o0(((fk6) next).j, "shared:".concat(this.c))) {
                break;
            }
        }
        fk6 fk6Var = (fk6) next;
        if (fk6Var != null) {
            return fk6Var.a;
        }
        return null;
    }

    public final void b() {
        this.d.setValue(i28.a);
        rr5.Y(this.a, null, null, new o50((Object) this, (ek1) null, (byte) 15), 3);
    }

    public final void c(boolean z) {
        this.f.setValue(Boolean.valueOf(z));
    }
}
