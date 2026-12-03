package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xm3 extends h23 implements f13 {
    public final /* synthetic */ byte l0;
    public final /* synthetic */ boolean m0;
    public final /* synthetic */ Context n0;
    public final /* synthetic */ f13 o0;
    public final /* synthetic */ zq5 p0;
    public final /* synthetic */ zq5 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm3(boolean z, Context context, f13 f13Var, zq5 zq5Var, zq5 zq5Var2, byte b) {
        super(0, st3.class, "cancel", "ImportLinkDialog$cancel(ZLandroid/content/Context;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.l0 = b;
        switch (b) {
            case 1:
                this.m0 = z;
                this.n0 = context;
                this.o0 = f13Var;
                this.p0 = zq5Var;
                this.q0 = zq5Var2;
                super(0, st3.class, "cancel", "ImportLinkDialog$cancel(ZLandroid/content/Context;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
                break;
            default:
                this.m0 = z;
                this.n0 = context;
                this.o0 = f13Var;
                this.p0 = zq5Var;
                this.q0 = zq5Var2;
                break;
        }
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.l0;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.q0;
        zq5 zq5Var2 = this.p0;
        f13 f13Var = this.o0;
        Context context = this.n0;
        boolean z = this.m0;
        switch (b) {
            case 0:
                a52.g(f13Var, zq5Var2, zq5Var, context, z);
                break;
            default:
                a52.g(f13Var, zq5Var2, zq5Var, context, z);
                break;
        }
        return dj9Var;
    }
}
