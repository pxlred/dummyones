package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gl implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ml Y;

    public /* synthetic */ gl(ml mlVar, byte b) {
        this.X = b;
        this.Y = mlVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ml mlVar = this.Y;
        switch (b) {
            case 0:
                f13 f13Var = (f13) obj;
                View view = mlVar.a;
                Handler handler = view.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    f13Var.a();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new gg(f13Var, (byte) 2));
                    }
                }
                return dj9Var;
            case 1:
                ActionMode actionMode = mlVar.h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return dj9Var;
            case 2:
                ActionMode actionMode2 = mlVar.h;
                if (actionMode2 != null) {
                    actionMode2.invalidateContentRect();
                }
                return dj9Var;
            default:
                mlVar.e.d();
                return new ca(mlVar, (byte) 3);
        }
    }
}
