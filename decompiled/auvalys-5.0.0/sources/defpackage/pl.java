package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pl extends TextPaint {
    public cd9 a;
    public l49 b;
    public byte c;
    public g08 d;
    public p81 e;
    public nf0 f;
    public j12 g;
    public f68 h;
    public o92 i;

    public final cd9 a() {
        cd9 cd9Var = this.a;
        if (cd9Var != null) {
            return cd9Var;
        }
        cd9 cd9Var2 = new cd9(this);
        this.a = cd9Var2;
        return cd9Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (i == this.c) {
            return;
        }
        a().s(i);
        this.c = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(nf0 nf0Var, long j, float f) {
        if (nf0Var == null) {
            this.g = null;
            this.f = null;
            this.h = null;
            setShader(null);
            return;
        }
        if (nf0Var instanceof nb8) {
            d(hl8.n(((nb8) nf0Var).a, f));
            return;
        }
        if (!(nf0Var instanceof b08)) {
            k91.d();
            return;
        }
        byte b = 0;
        if (tt3.o0(this.f, nf0Var)) {
            f68 f68Var = this.h;
            if (!(f68Var == null ? false : f68.a(f68Var.a, j))) {
            }
        } else if (j != 9205357640488583168L) {
            this.f = nf0Var;
            this.h = new f68(j);
            this.g = o98.b(new ol(b, j, nf0Var));
        }
        cd9 cd9VarA = a();
        j12 j12Var = this.g;
        cd9VarA.x(j12Var != null ? (Shader) j12Var.getValue() : null);
        this.e = null;
        mj7.O0(this, f);
    }

    public final void d(long j) {
        p81 p81Var = this.e;
        if ((p81Var == null ? false : di9.a(p81Var.a, j)) || j == 16) {
            return;
        }
        this.e = new p81(j);
        setColor(k75.v0(j));
        this.g = null;
        this.f = null;
        this.h = null;
        setShader(null);
    }

    public final void e(o92 o92Var) {
        if (o92Var == null || tt3.o0(this.i, o92Var)) {
            return;
        }
        this.i = o92Var;
        if (o92Var.equals(lp2.a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(o92Var instanceof bq8)) {
            k91.d();
            return;
        }
        a().C(1);
        bq8 bq8Var = (bq8) o92Var;
        a().B(bq8Var.a);
        cd9 cd9VarA = a();
        ((Paint) cd9VarA.Z).setStrokeMiter(bq8Var.b);
        a().A(bq8Var.d);
        a().z(bq8Var.c);
        a().w(bq8Var.e);
    }

    public final void f(g08 g08Var) {
        if (g08Var == null || tt3.o0(this.d, g08Var)) {
            return;
        }
        this.d = g08Var;
        if (g08Var.equals(g08.d)) {
            clearShadowLayer();
            return;
        }
        g08 g08Var2 = this.d;
        float f = g08Var2.c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Float.intBitsToFloat((int) (g08Var2.b >> 32)), Float.intBitsToFloat((int) (this.d.b & 4294967295L)), k75.v0(this.d.a));
    }

    public final void g(l49 l49Var) {
        if (l49Var == null || tt3.o0(this.b, l49Var)) {
            return;
        }
        this.b = l49Var;
        int i = l49Var.a;
        setUnderlineText((i | 1) == i);
        int i2 = this.b.a;
        setStrikeThruText((i2 | 2) == i2);
    }
}
