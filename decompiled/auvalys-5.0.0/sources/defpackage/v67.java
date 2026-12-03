package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v67 extends df1 {
    public final /* synthetic */ byte b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v67(Object obj, byte b) {
        super((byte) 0);
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.df1
    public final int k(w23 w23Var) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                n78 n78Var = (n78) obj;
                return n78Var.i(n78Var.a.a(o32.p(w23Var)));
            default:
                r78 r78Var = (r78) obj;
                return r78Var.r(r78Var.c(o32.p(w23Var)));
        }
    }

    @Override // defpackage.df1
    public final d33 s(w23 w23Var) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                o78 o78Var = ((n78) obj).a;
                o78Var.h(o78Var.a(o32.p(w23Var)));
                break;
            default:
                r78 r78Var = (r78) obj;
                r78Var.N(r78Var.c(o32.p(w23Var)));
                break;
        }
        return null;
    }
}
