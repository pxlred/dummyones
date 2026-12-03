package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class s90 implements c00 {
    public zz b;
    public zz c;
    public zz d;
    public zz e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public s90() {
        ByteBuffer byteBuffer = c00.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        zz zzVar = zz.e;
        this.d = zzVar;
        this.e = zzVar;
        this.b = zzVar;
        this.c = zzVar;
    }

    public zz a(zz zzVar) throws b00 {
        if (zzVar.c == 2) {
            return zzVar.a == -1 ? zz.e : zzVar;
        }
        throw new b00(zzVar);
    }

    @Override // defpackage.c00
    public boolean c() {
        return this.h && this.g == c00.a;
    }

    @Override // defpackage.c00
    public boolean d() {
        return this.e != zz.e;
    }

    @Override // defpackage.c00
    public ByteBuffer e() {
        ByteBuffer byteBuffer = this.g;
        this.g = c00.a;
        return byteBuffer;
    }

    @Override // defpackage.c00
    public final void f(a00 a00Var) {
        this.g = c00.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        k(a00Var);
    }

    @Override // defpackage.c00
    public final zz h(zz zzVar) {
        this.d = zzVar;
        this.e = a(zzVar);
        return d() ? this.e : zz.e;
    }

    @Override // defpackage.c00
    public final void i() {
        this.h = true;
        l();
    }

    public void k(a00 a00Var) {
        b();
    }

    public final ByteBuffer n(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // defpackage.c00
    public final void reset() {
        ByteBuffer byteBuffer = c00.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        zz zzVar = zz.e;
        this.d = zzVar;
        this.e = zzVar;
        this.b = zzVar;
        this.c = zzVar;
        m();
    }

    public void b() {
    }

    public void l() {
    }

    public void m() {
    }
}
