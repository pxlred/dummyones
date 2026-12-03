package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d85 implements c85 {
    public final int a;
    public final int b;
    public final Map c;
    public final h13 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ e85 f;
    public final /* synthetic */ h13 g;

    public d85(int i, int i2, Map map, h13 h13Var, e85 e85Var, h13 h13Var2) {
        this.e = i;
        this.f = e85Var;
        this.g = h13Var2;
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = h13Var;
    }

    @Override // defpackage.c85
    public final int a() {
        return this.b;
    }

    @Override // defpackage.c85
    public final int b() {
        return this.a;
    }

    @Override // defpackage.c85
    public final void c() {
        e85 e85Var = this.f;
        boolean z = e85Var instanceof iz4;
        h13 h13Var = this.g;
        if (z) {
            h13Var.b(((iz4) e85Var).t0);
            return;
        }
        h13Var.b(new g58(this.e, e85Var.getLayoutDirection(), e85Var.a(), e85Var.w0()));
    }

    @Override // defpackage.c85
    public final Map d() {
        return this.c;
    }

    @Override // defpackage.c85
    public final h13 g() {
        return this.d;
    }
}
