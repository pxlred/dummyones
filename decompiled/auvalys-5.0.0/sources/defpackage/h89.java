package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h89 {
    public final ArrayDeque a;
    public final ArrayDeque b;
    public final byte c;
    public final boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public h89(boolean z, int i) {
        this.c = i;
        this.d = z;
        this.a = new ArrayDeque(i);
        this.b = new ArrayDeque(i);
    }

    public final void a(z33 z33Var, int i, int i2) {
        ArrayDeque arrayDeque = this.a;
        w02.L(arrayDeque.isEmpty());
        w02.L(this.b.isEmpty());
        for (int i3 = 0; i3 < this.c; i3++) {
            arrayDeque.add(z33Var.J(k75.C(i, i2, this.d), i, i2));
        }
    }

    public final void b() {
        Iterator itE = e();
        while (true) {
            j14 j14Var = (j14) itE;
            if (!j14Var.hasNext()) {
                this.a.clear();
                this.b.clear();
                return;
            }
            ((h43) j14Var.next()).a();
        }
    }

    public final void c(z33 z33Var, int i, int i2) {
        if (!((j14) e()).hasNext()) {
            a(z33Var, i, i2);
            return;
        }
        h43 h43Var = (h43) ((j14) e()).next();
        if (h43Var.c == i && h43Var.d == i2) {
            return;
        }
        b();
        a(z33Var, i, i2);
    }

    public final int d() {
        return !((j14) e()).hasNext() ? this.c : this.a.size();
    }

    public final Iterator e() {
        Iterable[] iterableArr = {this.a, this.b};
        for (int i = 0; i < 2; i++) {
            iterableArr[i].getClass();
        }
        return new yt2(iterableArr).iterator();
    }

    public final h43 f() {
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            qi0.p("Textures are all in use. Please release in-use textures before calling useTexture.");
            return null;
        }
        h43 h43Var = (h43) arrayDeque.remove();
        this.b.add(h43Var);
        return h43Var;
    }
}
