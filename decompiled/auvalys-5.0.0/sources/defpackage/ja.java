package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ja extends ox2 implements tj9 {
    public final cp0 Y;
    public final kn0 Z;
    public final String h0;
    public final yo0 i0;

    public ja(cp0 cp0Var, String str, kn0 kn0Var) {
        super(cp0Var);
        this.Y = cp0Var;
        this.Z = kn0Var;
        kn0Var.q();
        this.h0 = str;
        yo0 yo0Var = null;
        if (str != null) {
            Iterator it = cp0Var.n().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                yo0 yo0Var2 = (yo0) it.next();
                if (str.equals(yo0Var2.d().b)) {
                    yo0Var = yo0Var2;
                    break;
                }
            }
            d6.q("Physical camera id " + str + " not found in logical camera " + cp0Var.i(), yo0Var != null);
            this.i0 = yo0Var;
        } else {
            this.i0 = null;
        }
        i30 i30Var = kn0.f;
        Boolean bool = Boolean.FALSE;
        ((Boolean) kn0Var.a(i30Var, bool)).getClass();
        ((Boolean) kn0Var.a(kn0.g, bool)).getClass();
    }

    @Override // defpackage.yo0
    public final int A(int i) {
        yo0 yo0Var = this.i0;
        return yo0Var != null ? yo0Var.A(i) : this.X.A(i);
    }

    @Override // defpackage.ox2, defpackage.yo0
    public final float I() {
        yo0 yo0Var = this.i0;
        return yo0Var != null ? yo0Var.I() : this.X.I();
    }

    @Override // defpackage.ox2, defpackage.cp0
    public final boolean O() {
        return this.X.O();
    }

    @Override // defpackage.ox2, defpackage.cp0, defpackage.yo0
    public final oq0 d() {
        yo0 yo0Var = this.i0;
        return yo0Var != null ? yo0Var.d() : this.X.d();
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        yo0 yo0Var = this.i0;
        if (yo0Var != null) {
            if (yo0Var instanceof tj9) {
                return ((tj9) yo0Var).e(cls);
            }
            return null;
        }
        cp0 cp0Var = this.Y;
        if (cp0Var instanceof tj9) {
            return ((tj9) cp0Var).e(cls);
        }
        return null;
    }

    @Override // defpackage.yo0
    public final int f() {
        yo0 yo0Var = this.i0;
        return yo0Var != null ? yo0Var.f() : this.X.f();
    }

    @Override // defpackage.ox2, defpackage.cp0
    public final boolean h() {
        return this.X.h();
    }

    @Override // defpackage.ox2, defpackage.cp0
    public final cp0 m() {
        return this.Y;
    }

    @Override // defpackage.ox2, defpackage.yo0
    public final Set n() {
        return this.i0 != null ? Collections.EMPTY_SET : this.X.n();
    }

    @Override // defpackage.ox2, defpackage.yo0
    public final int t() {
        yo0 yo0Var = this.i0;
        return yo0Var != null ? yo0Var.t() : this.X.t();
    }
}
