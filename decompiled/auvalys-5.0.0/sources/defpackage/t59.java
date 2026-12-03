package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t59 {
    public static final ya4 g = o32.R(new mh8(9), new e59(1));
    public final a86 a;
    public final a86 b = new a86(0.0f);
    public final b86 c = new b86(0);
    public qc7 d = qc7.e;
    public long e = q79.b;
    public final e86 f;

    public t59(q26 q26Var, float f) {
        this.a = new a86(f);
        this.f = new e86(q26Var, s57.J0);
    }

    public final void a(q26 q26Var, qc7 qc7Var, int i, int i2) {
        float f = i2 - i;
        this.b.i(f);
        float f2 = qc7Var.a;
        float f3 = qc7Var.b;
        qc7 qc7Var2 = this.d;
        float f4 = qc7Var2.a;
        a86 a86Var = this.a;
        if (f2 != f4 || f3 != qc7Var2.b) {
            boolean z = q26Var == q26.X;
            if (z) {
                f2 = f3;
            }
            float f5 = z ? qc7Var.d : qc7Var.c;
            float fH = a86Var.h();
            float f6 = i;
            float f7 = fH + f6;
            a86Var.i(a86Var.h() + ((f5 <= f7 && (f2 >= fH || f5 - f2 <= f6)) ? (f2 >= fH || f5 - f2 > f6) ? 0.0f : f2 - fH : f5 - f7));
            this.d = qc7Var;
        }
        a86Var.i(v62.A(a86Var.h(), 0.0f, f));
        this.c.i(i);
    }
}
