package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cg implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ rg Y;

    public /* synthetic */ cg(rg rgVar, byte b) {
        this.X = b;
        this.Y = rgVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        rg rgVar = this.Y;
        switch (b) {
            case 0:
                return new zj(rgVar, rgVar.getTextInputService(), (im1) obj);
            case 1:
                f13 f13Var = (f13) obj;
                Handler handler = rgVar.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    f13Var.a();
                } else {
                    Handler handler2 = rgVar.getHandler();
                    if (handler2 != null) {
                        handler2.post(new gg(f13Var, (byte) 0));
                    }
                }
                return dj9Var;
            case 2:
                ((zu2) rgVar.getFocusOwner()).h(((du2) obj).a, false);
                return dj9Var;
            case 3:
                return rgVar.getSavedStateRegistry();
            case 4:
                return Boolean.valueOf(rgVar.getScrollCaptureInProgress());
            case 5:
                return rgVar.getInputModeManager();
            case 6:
                return rgVar.getTextInputService();
            case 7:
                return rgVar.getSoftwareKeyboardController();
            case 8:
                return rgVar.getTextToolbar();
            default:
                return rgVar.getPointerIconService();
        }
    }
}
