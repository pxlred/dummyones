package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ys1 {
    public final sj8 a;

    public ys1() {
        this.a = k75.k(ui9.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(aw0 aw0Var, fk1 fk1Var) {
        qx5 qx5Var;
        if (fk1Var instanceof qx5) {
            qx5Var = (qx5) fk1Var;
            int i = qx5Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qx5Var.j0 = i - Integer.MIN_VALUE;
            } else {
                qx5Var = new qx5(this, fk1Var);
            }
        }
        Object obj = qx5Var.h0;
        int i2 = qx5Var.j0;
        if (i2 != 0) {
            if (i2 == 1) {
                throw wl1.d(obj);
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
        } else {
            x32.R(obj);
            qx5Var.j0 = 1;
            this.a.a(aw0Var, qx5Var);
        }
    }

    public lj8 b() {
        return (lj8) this.a.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(lj8 lj8Var) {
        sj8 sj8Var;
        Object value;
        lj8 lj8Var2;
        lj8Var.getClass();
        do {
            sj8Var = this.a;
            value = sj8Var.getValue();
            lj8Var2 = (lj8) value;
            if ((lj8Var2 instanceof r67) || tt3.o0(lj8Var2, ui9.b)) {
                lj8Var2 = lj8Var;
            } else if (lj8Var2 instanceof sr1) {
                if (lj8Var.a > ((sr1) lj8Var2).a) {
                }
            } else if (!(lj8Var2 instanceof up2)) {
                if (lj8Var2 instanceof rv5) {
                    qi0.p("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    return;
                } else {
                    k91.d();
                    return;
                }
            }
        } while (!sj8Var.l(value, lj8Var2));
    }

    public ys1(int i) {
        this.a = k75.k(new int[i]);
    }
}
