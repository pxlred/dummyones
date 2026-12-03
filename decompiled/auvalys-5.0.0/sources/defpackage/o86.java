package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o86 implements n67, fo6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o86(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.fo6
    public final Object a(String str, h13 h13Var, fk1 fk1Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((r86) obj).a(str, h13Var, fk1Var);
            default:
                return ((mo6) obj).a(str, h13Var, fk1Var);
        }
    }

    @Override // defpackage.n67
    public final pm7 c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((r86) obj).b;
            default:
                return ((mo6) obj).b;
        }
    }
}
