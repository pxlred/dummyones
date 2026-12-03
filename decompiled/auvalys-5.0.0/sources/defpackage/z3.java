package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class z3 {
    public Object a;
    public final Object b;

    public z3(byte b) {
        switch (b) {
            case 2:
                this.a = rw.u(1);
                this.b = new ed1();
                break;
            default:
                this.b = new int[2];
                break;
        }
    }

    public abstract int[] b(int i);

    public int[] c(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.b;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public int d() {
        if (((my) this.a).a == 0) {
            return 2;
        }
        ed1 ed1Var = (ed1) this.b;
        if (!ed1Var.V()) {
            return 0;
        }
        if (ed1Var.isCancelled()) {
            return 2;
        }
        Object obj = ((m36) ed1Var.I()).a;
        if (m36.a(obj)) {
            return 1;
        }
        if (obj == null) {
            return 2;
        }
        return ((n36) obj).a;
    }

    public String e() {
        String str = (String) this.a;
        if (str != null) {
            return str;
        }
        tt3.N0("text");
        throw null;
    }

    public boolean f() {
        return ((a80) this.a).b && ((z70) this.b).b;
    }

    public abstract void h();

    public abstract int[] k(int i);

    public void l(boolean z) {
        a80 a80Var = (a80) this.a;
        a80Var.b = z;
        ArrayList arrayList = a80Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nz5 nz5Var = (nz5) obj;
            nz5Var.f(nz5Var.e && z);
        }
        ((z70) this.b).f(z);
    }

    public void g() {
    }

    public void j() {
    }

    public z3(t32 t32Var) {
        this.a = new a80(this);
        this.b = new z70(this, t32Var);
    }

    public void i(y70 y70Var) {
    }
}
