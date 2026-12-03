package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class t90 implements ek1, km1, Serializable {
    public final ek1 X;

    public t90(ek1 ek1Var) {
        this.X = ek1Var;
    }

    @Override // defpackage.km1
    public km1 e() {
        ek1 ek1Var = this.X;
        if (ek1Var instanceof km1) {
            return (km1) ek1Var;
        }
        return null;
    }

    public ek1 o(ek1 ek1Var, Object obj) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement p() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        ct1 ct1Var = (ct1) getClass().getAnnotation(ct1.class);
        String str = null;
        if (ct1Var == null || ct1Var.v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? ct1Var.l()[iIntValue] : -1;
        s31 s31Var = eh9.o;
        s31 s31Var2 = eh9.p;
        if (s31Var2 == null) {
            try {
                s31 s31Var3 = new s31(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                eh9.p = s31Var3;
                s31Var2 = s31Var3;
            } catch (Exception unused2) {
                eh9.p = s31Var;
                s31Var2 = s31Var;
            }
        }
        if (s31Var2 != s31Var && (method = s31Var2.a) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = s31Var2.b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = s31Var2.c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = ct1Var.c();
        } else {
            strC = str + '/' + ct1Var.c();
        }
        return new StackTraceElement(strC, ct1Var.m(), ct1Var.f(), i);
    }

    public Object q(Object obj) {
        x32.R(obj);
        return obj;
    }

    public String toString() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objP = p();
        if (objP == null) {
            objP = getClass().getName();
        }
        sb.append(objP);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ek1
    public final void u(Object obj) {
        while (true) {
            t90 t90Var = this;
            ek1 ek1Var = t90Var.X;
            ek1Var.getClass();
            try {
                obj = t90Var.q(obj);
                if (obj == jm1.X) {
                    return;
                }
            } catch (Throwable th) {
                obj = new tg7(th);
            }
            t90Var.r();
            if (!(ek1Var instanceof t90)) {
                ek1Var.u(obj);
                return;
            }
            this = ek1Var;
        }
    }

    public void r() {
    }
}
