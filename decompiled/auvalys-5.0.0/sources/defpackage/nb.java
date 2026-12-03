package defpackage;

import ai.onnxruntime.R;
import android.app.ActivityManager;
import android.content.Context;
import android.provider.Settings;
import com.auvalys.music.playback.PlaybackService;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nb extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ Context k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb(boolean z, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.j0 = z;
        this.k0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((nb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                ((nb) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case 2:
                return ((nb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((nb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((nb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((nb) o((ek1) obj2, bool)).q(dj9Var);
                return dj9Var;
            case 6:
                return ((nb) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((nb) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Context context = this.k0;
        switch (b) {
            case 0:
                return new nb(context, ek1Var, (byte) 0);
            case 1:
                return new nb(this.j0, context, ek1Var);
            case 2:
                return new nb(context, ek1Var, (byte) 2);
            case 3:
                return new nb(context, ek1Var, (byte) 3);
            case 4:
                return new nb(context, ek1Var, (byte) 4);
            case 5:
                nb nbVar = new nb(context, ek1Var, (byte) 5);
                nbVar.j0 = ((Boolean) obj).booleanValue();
                return nbVar;
            case 6:
                return new nb(context, ek1Var, (byte) 6);
            default:
                return new nb(context, ek1Var, (byte) 7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        boolean z;
        Object tg7Var;
        Object tg7Var2;
        boolean zBooleanValue;
        List<ActivityManager.RunningServiceInfo> runningServices;
        boolean z2;
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        Context context = this.k0;
        byte b2 = 1;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    w7 w7Var = new w7(context, ek1Var, (byte) 2);
                    this.j0 = true;
                    if (rr5.x0(mw1Var, w7Var, this) == jm1Var) {
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 1:
                x32.R(obj);
                e86 e86Var = po6.a;
                if (this.j0) {
                    context.getClass();
                    try {
                        tg7Var = Boolean.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f);
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (tg7Var instanceof tg7) {
                        tg7Var = obj2;
                    }
                    z = ((Boolean) tg7Var).booleanValue();
                }
                po6.a.setValue(Boolean.valueOf(z));
                break;
            case 2:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    xt4 xt4Var = xt4.a;
                    this.j0 = true;
                    if (xt4Var.c(context, this) == jm1Var) {
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 3:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    xt4 xt4Var2 = xt4.a;
                    this.j0 = true;
                    if (xt4Var2.c(context, this) == jm1Var) {
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 4:
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    gs4 gs4Var = gs4.a;
                    this.j0 = true;
                    obj = gs4Var.a(new ff4((byte) 28), new ff4((byte) 29), this);
                    if (obj == jm1Var) {
                    }
                } else if (!z6) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                vr4 vr4Var = (vr4) obj;
                if (vr4Var instanceof tr4) {
                    e86 e86Var2 = jb9.a;
                    wl1.x(context, R.string.live_code_changed, null);
                } else {
                    k02.H(context, vr4Var);
                }
                break;
            case 5:
                boolean z7 = this.j0;
                x32.R(obj);
                st3.t(context).execute(new mx4(z7, context, b2));
                break;
            case 6:
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    js2 js2VarQ0 = y76.D(context).e.q0(p25.m);
                    nb nbVar = new nb(context, ek1Var, (byte) 5);
                    this.j0 = true;
                    if (k02.p(js2VarQ0, nbVar, this) == jm1Var) {
                    }
                } else if (!z8) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            default:
                boolean z9 = this.j0;
                if (z9 && !z9) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    do {
                        Object systemService = context.getSystemService("activity");
                        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                        if (activityManager == null) {
                            zBooleanValue = false;
                        } else {
                            String name = PlaybackService.class.getName();
                            try {
                                runningServices = activityManager.getRunningServices(Integer.MAX_VALUE);
                                runningServices.getClass();
                            } catch (Throwable th2) {
                                tg7Var2 = new tg7(th2);
                            }
                            if (runningServices.isEmpty()) {
                                z2 = false;
                                tg7Var2 = Boolean.valueOf(z2);
                                Object obj3 = Boolean.FALSE;
                                if (tg7Var2 instanceof tg7) {
                                    tg7Var2 = obj3;
                                }
                                zBooleanValue = ((Boolean) tg7Var2).booleanValue();
                            } else {
                                Iterator<T> it = runningServices.iterator();
                                while (it.hasNext()) {
                                    if (tt3.o0(((ActivityManager.RunningServiceInfo) it.next()).service.getClassName(), name)) {
                                        z2 = true;
                                        tg7Var2 = Boolean.valueOf(z2);
                                        Object obj32 = Boolean.FALSE;
                                        if (tg7Var2 instanceof tg7) {
                                        }
                                        zBooleanValue = ((Boolean) tg7Var2).booleanValue();
                                    }
                                }
                                z2 = false;
                                tg7Var2 = Boolean.valueOf(z2);
                                Object obj322 = Boolean.FALSE;
                                if (tg7Var2 instanceof tg7) {
                                }
                                zBooleanValue = ((Boolean) tg7Var2).booleanValue();
                            }
                        }
                        if (!zBooleanValue) {
                            break;
                        } else {
                            this.j0 = true;
                        }
                    } while (s38.z0(200L, this) != jm1Var);
                }
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nb(Context context, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = context;
    }
}
