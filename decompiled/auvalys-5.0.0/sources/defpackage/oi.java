package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oi implements t63 {
    public static boolean f = true;
    public final rg a;
    public final Object b = new Object();
    public hu9 c;
    public boolean d;
    public final mi e;

    public oi(rg rgVar) {
        this.a = rgVar;
        mi miVar = new mi();
        this.e = miVar;
        if (rgVar.isAttachedToWindow()) {
            Context context = rgVar.getContext();
            if (!this.d) {
                context.getApplicationContext().registerComponentCallbacks(miVar);
                this.d = true;
            }
        }
        rgVar.addOnAttachStateChangeListener(new ni(this, (byte) 0));
    }

    @Override // defpackage.t63
    public final void a(v63 v63Var) {
        synchronized (this.b) {
            if (!v63Var.s) {
                v63Var.s = true;
                v63Var.b();
            }
        }
    }

    @Override // defpackage.t63
    public final v63 b() {
        x63 e73Var;
        x63 c73Var;
        v63 v63Var;
        synchronized (this.b) {
            try {
                rg rgVar = this.a;
                int i = Build.VERSION.SDK_INT;
                if (i >= 29) {
                    rgVar.getUniqueDrawingId();
                }
                if (i >= 29) {
                    c73Var = new c73();
                } else {
                    if (f) {
                        try {
                            e73Var = new a73(this.a, new qt0(), new lt0());
                        } catch (Throwable unused) {
                            f = false;
                            e73Var = new e73(c(this.a));
                        }
                    } else {
                        e73Var = new e73(c(this.a));
                    }
                    c73Var = e73Var;
                }
                v63Var = new v63(c73Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return v63Var;
    }

    public final k92 c(rg rgVar) {
        hu9 hu9Var = this.c;
        if (hu9Var != null) {
            return hu9Var;
        }
        hu9 hu9Var2 = new hu9(rgVar.getContext());
        hu9Var2.setClipChildren(false);
        hu9Var2.setClipToPadding(false);
        hu9Var2.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        rgVar.addView(hu9Var2, -1);
        this.c = hu9Var2;
        return hu9Var2;
    }
}
