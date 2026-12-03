package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o21 {
    public static final o21 c = new o21();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, n21 n21Var, nh4 nh4Var, Class cls) {
        nh4 nh4Var2 = (nh4) map.get(n21Var);
        if (nh4Var2 == null || nh4Var == nh4Var2) {
            if (nh4Var2 == null) {
                map.put(n21Var, nh4Var);
                return;
            }
            return;
        }
        String name = n21Var.b.getName();
        String name2 = cls.getName();
        String strValueOf = String.valueOf(nh4Var2);
        String strValueOf2 = String.valueOf(nh4Var);
        StringBuilder sbO = um2.o("Method ", name, " in ", name2, " already declared with different @OnLifecycleEvent value: previous value ");
        sbO.append(strValueOf);
        sbO.append(", new value ");
        sbO.append(strValueOf2);
        throw new IllegalArgumentException(sbO.toString());
    }

    public final m21 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            m21 m21VarA = (m21) map2.get(superclass);
            if (m21VarA == null) {
                m21VarA = a(superclass, null);
            }
            map.putAll(m21VarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            m21 m21VarA2 = (m21) map2.get(cls2);
            if (m21VarA2 == null) {
                m21VarA2 = a(cls2, null);
            }
            for (Map.Entry entry : m21VarA2.b.entrySet()) {
                b(map, (n21) entry.getKey(), (nh4) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            yz5 yz5Var = (yz5) method.getAnnotation(yz5.class);
            if (yz5Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!bi4.class.isAssignableFrom(parameterTypes[0])) {
                        qi0.n("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                nh4 nh4VarValue = yz5Var.value();
                if (parameterTypes.length > 1) {
                    if (!nh4.class.isAssignableFrom(parameterTypes[1])) {
                        qi0.n("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (nh4VarValue != nh4.ON_ANY) {
                        qi0.n("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    qi0.n("cannot have more than 2 params");
                    return null;
                }
                b(map, new n21(i, method), nh4VarValue, cls);
                z = true;
            }
        }
        m21 m21Var = new m21(map);
        map2.put(cls, m21Var);
        this.b.put(cls, Boolean.valueOf(z));
        return m21Var;
    }
}
