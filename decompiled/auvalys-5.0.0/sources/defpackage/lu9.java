package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lu9 extends nu9 {
    public static lu9 c;
    public static final jm8 d = new jm8((byte) 22);
    public final Application b;

    public lu9(Application application) {
        this.b = application;
    }

    @Override // defpackage.nu9, defpackage.mu9
    public final iu9 a(Class cls) {
        Application application = this.b;
        if (application != null) {
            return d(cls, application);
        }
        w57.p("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    @Override // defpackage.nu9, defpackage.mu9
    public final iu9 b(Class cls, vp5 vp5Var) {
        if (this.b != null) {
            return a(cls);
        }
        Application application = (Application) vp5Var.a.get(d);
        if (application != null) {
            return d(cls, application);
        }
        if (!lm.class.isAssignableFrom(cls)) {
            return y32.w(cls);
        }
        qi0.n("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    public final iu9 d(Class cls, Application application) {
        if (!lm.class.isAssignableFrom(cls)) {
            return y32.w(cls);
        }
        try {
            iu9 iu9Var = (iu9) cls.getConstructor(Application.class).newInstance(application);
            iu9Var.getClass();
            return iu9Var;
        } catch (IllegalAccessException e) {
            w57.l("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            w57.l("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            w57.l("Cannot create an instance of ", cls, e3);
            return null;
        } catch (InvocationTargetException e4) {
            w57.l("Cannot create an instance of ", cls, e4);
            return null;
        }
    }
}
