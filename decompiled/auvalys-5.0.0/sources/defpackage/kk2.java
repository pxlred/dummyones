package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kk2 implements lh6 {
    public final zw X;
    public final /* synthetic */ mk2 Y;

    public kk2(mk2 mk2Var, zw zwVar) {
        this.Y = mk2Var;
        this.X = zwVar;
    }

    @Override // defpackage.lh6
    public final void H(la9 la9Var, int i) {
        zw zwVar = this.X;
        try {
            ka9 ka9Var = new ka9();
            la9Var.n(0, ka9Var);
            if (ka9Var.i) {
                return;
            }
            mk2 mk2Var = this.Y;
            if (mk2Var.a == 1) {
                long j = ka9Var.k;
                mk2Var.b = j;
                mk2Var.a = (j <= 0 || j == -9223372036854775807L) ? 3 : 2;
                zwVar.g(j);
                return;
            }
            long j2 = mk2Var.b;
            if (j2 != -9223372036854775807L) {
                w02.L(j2 == ka9Var.k);
            }
        } catch (RuntimeException e) {
            zwVar.b(gm2.a(e, 1000));
        }
    }

    @Override // defpackage.lh6
    public final void d(vf6 vf6Var) {
        Throwable cause = vf6Var.getCause();
        if ((cause instanceof pl2) && ((pl2) cause).X == 1) {
            r55.N("ExoPlayerAssetLoader", "Releasing the player timed out.", vf6Var);
        } else {
            Object obj = gm2.Y.get(vf6Var.b());
            this.X.b(gm2.a(vf6Var, ((Integer) (obj != null ? obj : 1000)).intValue()));
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // defpackage.lh6
    public final void y(id9 id9Var) {
        zw zwVar = this.X;
        boolean z = true;
        try {
            ?? A = id9Var.a(1);
            int i = A;
            if (id9Var.a(2)) {
                i = A + 1;
            }
            for (int i2 = 0; i2 < id9Var.a.size(); i2++) {
                int i3 = ((hd9) id9Var.a.get(i2)).b.c;
                if (i3 != 1 && i3 != 2) {
                    wl1.z("Unsupported track type: ", i3, "ExoPlayerAssetLoader");
                }
            }
            mk2 mk2Var = this.Y;
            if (i > 0) {
                zwVar.c(i);
                ((el2) mk2Var.f).V(true);
                return;
            }
            String strE = jl8.e((Context) mk2Var.c, ((vc2) mk2Var.d).a);
            if (strE == null || !tj5.h(strE)) {
                z = false;
            }
            zwVar.b(gm2.a(new IllegalStateException(z ? "The asset loader has no audio or video track to output. Try setting an image duration on input image MediaItems." : "The asset loader has no audio or video track to output."), 1001));
        } catch (RuntimeException e) {
            zwVar.b(gm2.a(e, 1000));
        }
    }
}
