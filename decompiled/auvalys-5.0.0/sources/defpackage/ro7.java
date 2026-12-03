package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ro7 implements mu9 {
    public final Application a;
    public final lu9 b;
    public final Bundle c;
    public final ei4 d;
    public final ya4 e;

    public ro7(Application application, qo7 qo7Var, Bundle bundle) {
        lu9 lu9Var;
        this.e = qo7Var.f();
        this.d = qo7Var.g();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            lu9Var = lu9.c;
            if (lu9Var == null) {
                lu9Var = new lu9(application);
                lu9.c = lu9Var;
            }
        } else {
            lu9Var = new lu9(null);
        }
        this.b = lu9Var;
    }

    @Override // defpackage.mu9
    public final iu9 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        qi0.n("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // defpackage.mu9
    public final iu9 b(Class cls, vp5 vp5Var) {
        jm8 jm8Var = l6a.A;
        LinkedHashMap linkedHashMap = vp5Var.a;
        String str = (String) linkedHashMap.get(jm8Var);
        if (str == null) {
            qi0.p("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(sg0.o) == null || linkedHashMap.get(sg0.p) == null) {
            if (this.d != null) {
                return d(cls, str);
            }
            qi0.p("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(lu9.d);
        boolean zIsAssignableFrom = lm.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? so7.a(cls, so7.b) : so7.a(cls, so7.a);
        return constructorA == null ? this.b.b(cls, vp5Var) : (!zIsAssignableFrom || application == null) ? so7.b(cls, constructorA, sg0.F(vp5Var)) : so7.b(cls, constructorA, application, sg0.F(vp5Var));
    }

    @Override // defpackage.mu9
    public final iu9 c(k21 k21Var, vp5 vp5Var) {
        return b(x32.q(k21Var), vp5Var);
    }

    public final iu9 d(Class cls, String str) {
        ei4 ei4Var = this.d;
        if (ei4Var == null) {
            w57.p("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean zIsAssignableFrom = lm.class.isAssignableFrom(cls);
        Application application = this.a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? so7.a(cls, so7.b) : so7.a(cls, so7.a);
        if (constructorA == null) {
            if (application != null) {
                return this.b.a(cls);
            }
            nu9 nu9Var = nu9.a;
            if (nu9Var == null) {
                nu9Var = new nu9();
                nu9.a = nu9Var;
            }
            return nu9Var.a(cls);
        }
        ya4 ya4Var = this.e;
        ya4Var.getClass();
        jo7 jo7VarX = o32.x(ya4Var.F(str), this.c);
        ko7 ko7Var = new ko7(str, jo7VarX);
        ko7Var.d(ya4Var, ei4Var);
        oh4 oh4Var = ei4Var.i;
        if (oh4Var == oh4.Y || oh4Var.compareTo(oh4.h0) >= 0) {
            ya4Var.P();
        } else {
            ei4Var.a(new sw1((Object) ei4Var, (Object) ya4Var, (byte) 1));
        }
        iu9 iu9VarB = (!zIsAssignableFrom || application == null) ? so7.b(cls, constructorA, jo7VarX) : so7.b(cls, constructorA, application, jo7VarX);
        iu9VarB.a("androidx.lifecycle.savedstate.vm.tag", ko7Var);
        return iu9VarB;
    }
}
