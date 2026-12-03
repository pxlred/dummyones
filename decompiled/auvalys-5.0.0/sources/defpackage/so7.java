package defpackage;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class so7 {
    public static final List a = r55.Z(Application.class, jo7.class);
    public static final List b = r55.Y(jo7.class);

    public static final Constructor a(Class cls, List list) throws SecurityException {
        list.getClass();
        Constructor<?>[] constructors = cls.getConstructors();
        constructors.getClass();
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            List listG1 = rt.g1(parameterTypes);
            if (list.equals(listG1)) {
                return constructor;
            }
            if (list.size() == listG1.size() && listG1.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final iu9 b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (iu9) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            w57.l("Failed to access ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            df5.p("An exception happened in constructor of " + cls, e3.getCause());
            return null;
        }
    }
}
