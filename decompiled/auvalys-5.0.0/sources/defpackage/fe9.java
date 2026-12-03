package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fe9 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ne9 Y;

    public /* synthetic */ fe9(ne9 ne9Var, byte b) {
        this.X = b;
        this.Y = ne9Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        ne9 ne9Var = this.Y;
        switch (b) {
            case 0:
                return Boolean.valueOf((tt3.o0(ne9Var.d.getValue(), ne9Var.c()) && ne9Var.h.h() == Long.MIN_VALUE && !((Boolean) ne9Var.i.getValue()).booleanValue()) ? false : true);
            default:
                return Long.valueOf(ne9Var.b());
        }
    }
}
