package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h54 {
    public final kb8 a;
    public i54 b;
    public xu2 c;

    public h54(kb8 kb8Var) {
        this.a = kb8Var;
    }

    public final i54 a() {
        i54 i54Var = this.b;
        if (i54Var != null) {
            return i54Var;
        }
        tt3.N0("keyboardActions");
        throw null;
    }

    public final boolean b(int i) {
        h13 h13Var;
        kb8 kb8Var;
        if (i == 7) {
            h13Var = a().a;
        } else {
            if (i == 2 || i == 6 || i == 5) {
                a();
            } else if (i == 3) {
                h13Var = a().b;
            } else if (i == 4) {
                a();
            } else if (i != 1 && i != 0) {
                qi0.p("invalid ImeAction");
                return false;
            }
            h13Var = null;
        }
        if (h13Var != null) {
            h13Var.b(this);
            return true;
        }
        if (i == 6) {
            xu2 xu2Var = this.c;
            if (xu2Var != null) {
                ((zu2) xu2Var).h(1, true);
                return true;
            }
            tt3.N0("focusManager");
            throw null;
        }
        if (i != 5) {
            if (i != 7 || (kb8Var = this.a) == null) {
                return false;
            }
            ((e02) kb8Var).a();
            return true;
        }
        xu2 xu2Var2 = this.c;
        if (xu2Var2 != null) {
            ((zu2) xu2Var2).h(2, true);
            return true;
        }
        tt3.N0("focusManager");
        throw null;
    }
}
