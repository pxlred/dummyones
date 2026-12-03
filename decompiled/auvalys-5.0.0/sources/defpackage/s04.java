package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s04 extends h23 implements f13 {
    public final /* synthetic */ byte l0 = 2;
    public final /* synthetic */ zq5 m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s04(bq bqVar, wp7 wp7Var, oc9 oc9Var, zq5 zq5Var) {
        super(0, st3.class, "toggleLike", "SongMenu$toggleLike(Lcom/auvalys/music/AppGraph;Lcom/auvalys/music/core/feature/ScreenScope;Lcom/auvalys/engine/model/Track;Landroidx/compose/runtime/State;)V", 0);
        this.n0 = bqVar;
        this.o0 = wp7Var;
        this.p0 = oc9Var;
        this.m0 = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.l0;
        dj9 dj9Var = dj9.a;
        Object obj = this.p0;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        switch (b) {
            case 0:
                bq bqVar = (bq) obj3;
                rr5.Y(bqVar.b, null, null, new re(obj2, (Object) bqVar, obj, this.m0, (ek1) null, (byte) 9), 3);
                break;
            case 1:
                im1 im1Var = (im1) obj3;
                Context context = (Context) obj2;
                ta7 ta7Var = (ta7) obj;
                zq5 zq5Var = this.m0;
                if (!((Boolean) zq5Var.getValue()).booleanValue()) {
                    zq5Var.setValue(Boolean.TRUE);
                    rr5.Y(im1Var, null, null, new ca7(context, ta7Var, zq5Var, null, (byte) 1), 3);
                    break;
                }
                break;
            default:
                u55 u55Var = (u55) obj2;
                zq5 zq5Var2 = (zq5) obj;
                if (st3.m((Context) obj3, "android.permission.CAMERA") != 0) {
                    u55Var.T("android.permission.CAMERA");
                    break;
                } else {
                    this.m0.setValue(null);
                    zq5Var2.setValue(fl5.a);
                    break;
                }
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s04(im1 im1Var, zq5 zq5Var, Context context, ta7 ta7Var) {
        super(0, st3.class, "share", "StoryBody$share(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroid/content/Context;Lcom/auvalys/music/feature/you/RecapV6;)V", 0);
        this.n0 = im1Var;
        this.m0 = zq5Var;
        this.o0 = context;
        this.p0 = ta7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s04(Context context, u55 u55Var, zq5 zq5Var, zq5 zq5Var2) {
        super(0, st3.class, "scan", "SyncFlow$scan(Landroid/content/Context;Landroidx/activity/compose/ManagedActivityResultLauncher;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.n0 = context;
        this.o0 = u55Var;
        this.m0 = zq5Var;
        this.p0 = zq5Var2;
    }
}
