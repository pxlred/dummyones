package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pc7 implements zh4 {
    public final /* synthetic */ byte X;
    public final Object Y;

    public /* synthetic */ pc7(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.zh4
    public final void j(bi4 bi4Var, nh4 nh4Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                qo7 qo7Var = (qo7) obj;
                if (nh4Var != nh4.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                bi4Var.g().f(this);
                Bundle bundleF = qo7Var.f().F("androidx.savedstate.Restarter");
                if (bundleF == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleF.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    qi0.p("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    return;
                }
                int size = stringArrayList.size();
                int i = 0;
                while (i < size) {
                    String str = stringArrayList.get(i);
                    i++;
                    String str2 = str;
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str2, false, pc7.class.getClassLoader()).asSubclass(oo7.class);
                        clsAsSubclass.getClass();
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                objNewInstance.getClass();
                                if (!(qo7Var instanceof pu9)) {
                                    df5.l("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ", qo7Var);
                                    return;
                                }
                                LinkedHashMap linkedHashMap = ((td1) ((pu9) qo7Var)).d().a;
                                ya4 ya4VarF = qo7Var.f();
                                Iterator it = i81.x1(linkedHashMap.keySet()).iterator();
                                while (it.hasNext()) {
                                    iu9 iu9Var = (iu9) linkedHashMap.get(it.next());
                                    if (iu9Var != null) {
                                        t32.m(iu9Var, ya4VarF, qo7Var.g());
                                    }
                                }
                                if (!i81.x1(linkedHashMap.keySet()).isEmpty()) {
                                    ya4VarF.P();
                                }
                            } catch (Exception e) {
                                df5.p(u06.m("Failed to instantiate ", str2), e);
                                return;
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        df5.p(u06.n("Class ", str2, " wasn't found"), e3);
                        return;
                    }
                }
                return;
            case 1:
                td1 td1Var = (td1) obj;
                if (td1Var.i0 == null) {
                    pd1 pd1Var = (pd1) td1Var.getLastNonConfigurationInstance();
                    if (pd1Var != null) {
                        td1Var.i0 = pd1Var.a;
                    }
                    if (td1Var.i0 == null) {
                        td1Var.i0 = new ou9();
                    }
                }
                td1Var.X.f(this);
                return;
            case 2:
                new HashMap();
                h33[] h33VarArr = (h33[]) obj;
                if (h33VarArr.length > 0) {
                    h33 h33Var = h33VarArr[0];
                    throw null;
                }
                if (h33VarArr.length <= 0) {
                    return;
                }
                h33 h33Var2 = h33VarArr[0];
                throw null;
            default:
                if (nh4Var != nh4.ON_CREATE) {
                    df5.l("Next event must be ON_CREATE, it was ", nh4Var);
                    return;
                } else {
                    bi4Var.g().f(this);
                    ((mo7) obj).b();
                    return;
                }
        }
    }
}
