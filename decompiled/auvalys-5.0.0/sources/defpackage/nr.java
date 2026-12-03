package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.auvalys.music.AuvalysApp;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nr extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ AuvalysApp k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nr(AuvalysApp auvalysApp, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = auvalysApp;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((nr) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((nr) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        AuvalysApp auvalysApp = this.k0;
        switch (b) {
            case 0:
                nr nrVar = new nr(auvalysApp, ek1Var, (byte) 0);
                nrVar.j0 = obj;
                return nrVar;
            default:
                nr nrVar2 = new nr(auvalysApp, ek1Var, (byte) 1);
                nrVar2.j0 = obj;
                return nrVar2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        AuvalysApp auvalysApp = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                try {
                    s38.X0(auvalysApp, r55.Z(tr.f(auvalysApp, "search", R.string.look_tab_search, R.drawable.look_shortcut_search, "com.auvalys.music.action.SEARCH"), tr.f(auvalysApp, "library", R.string.look_tab_library, R.drawable.look_shortcut_library, "com.auvalys.music.action.LIBRARY")));
                    break;
                } catch (Throwable unused) {
                    break;
                }
            default:
                x32.R(obj);
                try {
                    p34 p34Var = mr6.b;
                    Context applicationContext = auvalysApp.getApplicationContext();
                    applicationContext.getClass();
                    n62.s(applicationContext, null);
                    break;
                } catch (Throwable unused2) {
                    break;
                }
        }
        return dj9Var;
        return dj9Var;
    }
}
