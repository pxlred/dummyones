package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yz {
    public final fm3 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public zz d;
    public zz e;
    public boolean f;

    public yz(fm3 fm3Var) {
        this.a = fm3Var;
        zz zzVar = zz.e;
        this.d = zzVar;
        this.e = zzVar;
        this.f = false;
    }

    public final zz a(zz zzVar) throws b00 {
        if (zzVar.equals(zz.e)) {
            throw new b00(zzVar);
        }
        int i = 0;
        while (true) {
            fm3 fm3Var = this.a;
            if (i >= fm3Var.size()) {
                this.e = zzVar;
                return zzVar;
            }
            c00 c00Var = (c00) fm3Var.get(i);
            zz zzVarH = c00Var.h(zzVar);
            if (c00Var.d()) {
                w02.L(!zzVarH.equals(zz.e));
                zzVar = zzVarH;
            }
            i++;
        }
    }

    public final void b(a00 a00Var) {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = this.e;
        this.f = false;
        long j = a00Var.a;
        int i = 0;
        while (true) {
            fm3 fm3Var = this.a;
            if (i >= fm3Var.size()) {
                break;
            }
            c00 c00Var = (c00) fm3Var.get(i);
            c00Var.f(new a00(j));
            if (c00Var.d()) {
                j = c00Var.j(j);
                w02.L(j >= 0);
                arrayList.add(c00Var);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= c(); i2++) {
            this.c[i2] = ((c00) arrayList.get(i2)).e();
        }
    }

    public final int c() {
        return this.c.length - 1;
    }

    public final ByteBuffer d() {
        if (!f()) {
            return c00.a;
        }
        ByteBuffer byteBuffer = this.c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(c00.a);
        return this.c[c()];
    }

    public final boolean e() {
        return this.f && ((c00) this.b.get(c())).c() && !this.c[c()].hasRemaining();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yz)) {
            return false;
        }
        fm3 fm3Var = ((yz) obj).a;
        fm3 fm3Var2 = this.a;
        if (fm3Var2.size() != fm3Var.size()) {
            return false;
        }
        for (int i = 0; i < fm3Var2.size(); i++) {
            if (fm3Var2.get(i) != fm3Var.get(i)) {
                return false;
            }
        }
        return true;
    }

    public final boolean f() {
        return !this.b.isEmpty();
    }

    public final void g(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            int i = 0;
            while (i <= c()) {
                if (!this.c[i].hasRemaining()) {
                    ArrayList arrayList = this.b;
                    c00 c00Var = (c00) arrayList.get(i);
                    if (!c00Var.c()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : c00.a;
                        long jRemaining = byteBuffer2.remaining();
                        c00Var.g(byteBuffer2);
                        this.c[i] = c00Var.e();
                        z |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < c()) {
                        ((c00) arrayList.get(i + 1)).i();
                    }
                }
                i++;
            }
        }
    }

    public final void h() {
        if (!f() || this.f) {
            return;
        }
        this.f = true;
        ((c00) this.b.get(0)).i();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void i(ByteBuffer byteBuffer) {
        if (!f() || this.f) {
            return;
        }
        g(byteBuffer);
    }

    public final void j() {
        int i = 0;
        while (true) {
            fm3 fm3Var = this.a;
            if (i >= fm3Var.size()) {
                this.b.clear();
                this.c = new ByteBuffer[0];
                zz zzVar = zz.e;
                this.d = zzVar;
                this.e = zzVar;
                this.f = false;
                return;
            }
            c00 c00Var = (c00) fm3Var.get(i);
            c00Var.f(a00.b);
            c00Var.reset();
            i++;
        }
    }
}
