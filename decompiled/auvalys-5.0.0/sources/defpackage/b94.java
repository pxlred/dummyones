package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b94 {
    public final /* synthetic */ byte a;
    public final b86 b;
    public final b86 c;
    public boolean d;
    public Object e;
    public final pa4 f;

    public b94(int i, int i2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new b86(i);
                this.c = new b86(i2);
                this.f = new pa4(i, 30, 100);
                break;
            default:
                this.b = new b86(i);
                this.c = new b86(i2);
                this.f = new pa4(i, 90, 200);
                break;
        }
    }

    public final void a(int i, int i2) {
        byte b = this.a;
        b86 b86Var = this.c;
        pa4 pa4Var = this.f;
        b86 b86Var2 = this.b;
        switch (b) {
            case 0:
                if (i < 0.0f) {
                    jq3.a("Index should be non-negative");
                }
                b86Var2.i(i);
                pa4Var.a(i);
                b86Var.i(i2);
                break;
            default:
                if (i < 0.0f) {
                    jq3.a("Index should be non-negative (" + i + ")");
                }
                b86Var2.i(i);
                pa4Var.a(i);
                b86Var.i(i2);
                break;
        }
    }
}
