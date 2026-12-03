package defpackage;

import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ux7 implements tx7, dj0 {
    public final tx7 a;
    public final String b;
    public final Set c;

    public ux7(tx7 tx7Var) {
        tx7Var.getClass();
        this.a = tx7Var;
        this.b = tx7Var.a() + '?';
        this.c = oz.a0(tx7Var);
    }

    @Override // defpackage.tx7
    public final String a() {
        return this.b;
    }

    @Override // defpackage.dj0
    public final Set b() {
        return this.c;
    }

    @Override // defpackage.tx7
    public final boolean c() {
        return true;
    }

    @Override // defpackage.tx7
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // defpackage.tx7
    public final v62 e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ux7) {
            return tt3.o0(this.a, ((ux7) obj).a);
        }
        return false;
    }

    @Override // defpackage.tx7
    public final int f() {
        return this.a.f();
    }

    @Override // defpackage.tx7
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // defpackage.tx7
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.tx7
    public final boolean h() {
        return this.a.h();
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.tx7
    public final List i(int i) {
        return this.a.i(i);
    }

    @Override // defpackage.tx7
    public final tx7 j(int i) {
        return this.a.j(i);
    }

    @Override // defpackage.tx7
    public final boolean k(int i) {
        return this.a.k(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
