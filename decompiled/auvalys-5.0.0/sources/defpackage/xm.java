package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xm implements zh4 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ xm(zq5 zq5Var, zq5 zq5Var2) {
        this.X = (byte) 4;
        this.Z = zq5Var;
        this.Y = zq5Var2;
    }

    @Override // defpackage.zh4
    public final void j(bi4 bi4Var, nh4 nh4Var) {
        byte b = this.X;
        Object obj = this.Y;
        Object obj2 = this.Z;
        switch (b) {
            case 0:
                ((zq5) obj2).setValue(Boolean.valueOf(((ei4) obj).i.compareTo(oh4.h0) >= 0));
                break;
            case 1:
                Window window = (Window) obj;
                View view = (View) obj2;
                if (nh4Var == nh4.ON_RESUME) {
                    tc7 tc7Var = new tc7(view);
                    int i = Build.VERSION.SDK_INT;
                    c0a e0aVar = i >= 35 ? new e0a(window, tc7Var, (byte) 1) : i >= 30 ? new c0a(window, tc7Var, (byte) 1) : new c0a(window, tc7Var, (byte) 0);
                    e0aVar.r();
                    e0aVar.l(1);
                    break;
                }
                break;
            case 2:
                sz5 sz5Var = (sz5) obj;
                td1 td1Var = (td1) obj2;
                if (nh4Var == nh4.ON_CREATE) {
                    OnBackInvokedDispatcher onBackInvokedDispatcher = td1Var.getOnBackInvokedDispatcher();
                    onBackInvokedDispatcher.getClass();
                    sz5Var.b(onBackInvokedDispatcher);
                    break;
                }
                break;
            case 3:
                zq5 zq5Var = (zq5) obj2;
                if (nh4Var == ((nh4) obj)) {
                    ((f13) zq5Var.getValue()).a();
                    break;
                }
                break;
            default:
                zq5 zq5Var2 = (zq5) obj2;
                zq5 zq5Var3 = (zq5) obj;
                int i2 = ss9.a[nh4Var.ordinal()];
                if (i2 == 1) {
                    Boolean bool = Boolean.TRUE;
                    zq5Var2.setValue(bool);
                    zq5Var3.setValue(bool);
                    break;
                } else if (i2 == 2) {
                    zq5Var2.setValue(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xm(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }
}
