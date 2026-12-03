package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ms7 extends h23 implements h13 {
    public final /* synthetic */ byte l0;
    public final /* synthetic */ tr7 m0;
    public final /* synthetic */ xu2 n0;
    public final /* synthetic */ boolean o0;
    public final /* synthetic */ wp7 p0;
    public final /* synthetic */ zq5 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms7(byte b, xu2 xu2Var, zq5 zq5Var, wp7 wp7Var, tr7 tr7Var, boolean z) {
        super(1, st3.class, "submit", "SearchPage$submit(Lcom/auvalys/music/ui/screens/search/SearchModel;Landroidx/compose/ui/focus/FocusManager;ZLcom/auvalys/music/core/feature/ScreenScope;Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
        this.l0 = b;
        switch (b) {
            case 1:
                this.m0 = tr7Var;
                this.n0 = xu2Var;
                this.o0 = z;
                this.p0 = wp7Var;
                this.q0 = zq5Var;
                super(1, st3.class, "submit", "SearchPage$submit(Lcom/auvalys/music/ui/screens/search/SearchModel;Landroidx/compose/ui/focus/FocusManager;ZLcom/auvalys/music/core/feature/ScreenScope;Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
                break;
            default:
                this.m0 = tr7Var;
                this.n0 = xu2Var;
                this.o0 = z;
                this.p0 = wp7Var;
                this.q0 = zq5Var;
                break;
        }
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.l0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                ps7.o(this.m0, this.n0, this.o0, this.p0, this.q0, str);
                break;
            default:
                String str2 = (String) obj;
                str2.getClass();
                ps7.o(this.m0, this.n0, this.o0, this.p0, this.q0, str2);
                break;
        }
        return dj9Var;
    }
}
