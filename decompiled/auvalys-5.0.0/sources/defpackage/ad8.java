package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.auvalys.music.playback.PlaybackService;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ad8 extends nx1 {
    public final td8 e;
    public final List f;
    public final k12 g;
    public final boolean h;
    public final l36 i;
    public volatile hd2 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad8(PlaybackService playbackService, td8 td8Var, List list, k12 k12Var, boolean z, l36 l36Var) {
        super(playbackService);
        l36Var.getClass();
        this.e = td8Var;
        this.f = list;
        this.g = k12Var;
        this.h = z;
        this.i = l36Var;
        this.c = true;
        this.d = l36Var == l36.Y ? sd0.o : sd0.n;
    }

    @Override // defpackage.nx1
    public final void c(Context context, j95 j95Var, boolean z, o00 o00Var, Handler handler, yk2 yk2Var, ArrayList arrayList) {
        context.getClass();
        arrayList.add(new ob8(context, this.b, j95Var, z, handler, yk2Var, o00Var, this.e, this.g));
    }

    @Override // defpackage.nx1
    public final o00 d(Context context) {
        context.getClass();
        if (this.i != l36.Y) {
            ru1 ru1Var = new ru1(context);
            ru1Var.d = false;
            ru1Var.e = this.h;
            ru1Var.c = new eq((c00[]) i81.b1(r55.Y(this.e), this.f).toArray(new c00[0]), new t48(), new rd8(false));
            return ru1Var.a();
        }
        ru1 ru1Var2 = new ru1(context);
        ru1Var2.d = true;
        ru1Var2.e = true;
        ru1Var2.c = new eq(new c00[0], new t48(), new rd8(false));
        hd2 hd2Var = new hd2(ru1Var2.a(), i81.b1(r55.Y(this.e), this.f));
        this.j = hd2Var;
        return hd2Var;
    }

    @Override // defpackage.nx1
    public final void e(Context context, ArrayList arrayList) {
        context.getClass();
    }

    @Override // defpackage.nx1
    public final void f(Context context, yk2 yk2Var, Looper looper, ArrayList arrayList) {
        context.getClass();
        looper.getClass();
    }

    @Override // defpackage.nx1
    public final void g(Context context, yk2 yk2Var, Looper looper, ArrayList arrayList) {
        context.getClass();
        looper.getClass();
    }

    @Override // defpackage.nx1
    public final void h(Context context, j95 j95Var, boolean z, Handler handler, yk2 yk2Var, ArrayList arrayList) {
        context.getClass();
    }
}
