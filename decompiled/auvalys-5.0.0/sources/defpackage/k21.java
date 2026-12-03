package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k21 implements i21 {
    public static final Map b;
    public final Class a;

    static {
        List listZ = r55.Z(f13.class, h13.class, v13.class, x13.class, y13.class, z13.class, a23.class, b23.class, c23.class, d23.class, g13.class, i13.class, j13.class, k13.class, l13.class, m13.class, n13.class, o13.class, p13.class, q13.class, s13.class, t13.class, u13.class);
        ArrayList arrayList = new ArrayList(j81.r0(listZ, 10));
        int i = 0;
        for (Object obj : listZ) {
            int i2 = i + 1;
            if (i < 0) {
                r55.l0();
                throw null;
            }
            arrayList.add(new g76((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = q65.m0(arrayList);
    }

    public k21(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // defpackage.i21
    public final Class a() {
        return this.a;
    }

    public final String b() {
        String strT;
        Class cls = this.a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strT2 = k75.t(cls.getName());
            return strT2 == null ? cls.getCanonicalName() : strT2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (strT = k75.t(componentType.getName())) != null) {
            strConcat = strT.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final String c() {
        String strT0;
        Class cls = this.a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strT02 = k75.t0(cls.getName());
                return strT02 == null ? cls.getSimpleName() : strT02;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strT0 = k75.t0(componentType.getName())) != null) {
                strConcat = strT0.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return rp8.u0(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return rp8.t0('$', simpleName, simpleName);
        }
        return rp8.u0(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean d(Object obj) {
        Class clsR = this.a;
        clsR.getClass();
        Map map = b;
        map.getClass();
        Integer num = (Integer) map.get(clsR);
        if (num != null) {
            return eh9.n0(num.intValue(), obj);
        }
        if (clsR.isPrimitive()) {
            clsR = x32.r(dd7.a(clsR));
        }
        return clsR.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof k21) && x32.r(this).equals(x32.r((k21) obj));
    }

    public final int hashCode() {
        return x32.r(this).hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
