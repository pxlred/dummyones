package defpackage;

import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class q23 {
    public static final hh0 a;

    static {
        ls5 ls5Var = ls5.Y;
        a = new hh0(new xg0((byte) 9), new wh7(new lg1(new hh0(new xg0((byte) 7), ls5Var), new hh0(new xg0((byte) 8), ls5Var))));
    }

    public static Object a(l1 l1Var) throws Exception {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        p23.a.getClass();
        CopyOnWriteArraySet copyOnWriteArraySet = o23.Y;
        Iterator it = copyOnWriteArraySet.iterator();
        while (true) {
            if (!it.hasNext()) {
                boolean z = true;
                w02.C(!RuntimeException.class.isAssignableFrom(vq9.class), "Futures.getChecked exception type (%s) must not be a RuntimeException", vq9.class);
                try {
                    b(new Exception());
                } catch (Throwable unused) {
                    z = false;
                }
                w02.C(z, "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", vq9.class);
                if (copyOnWriteArraySet.size() > 1000) {
                    copyOnWriteArraySet.clear();
                }
                copyOnWriteArraySet.add(new WeakReference(vq9.class));
            } else if (vq9.class.equals(((WeakReference) it.next()).get())) {
                break;
            }
        }
        try {
            return l1Var.get(500000L, timeUnit);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw b(e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof Error) {
                throw new mm1((Error) cause);
            }
            if (cause instanceof RuntimeException) {
                throw new id1(cause);
            }
            throw b(cause);
        } catch (TimeoutException e3) {
            throw b(e3);
        }
    }

    public static Exception b(Throwable th) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        Collection collectionAsList = Arrays.asList(vq9.class.getConstructors());
        hh0 hh0Var = a;
        hh0Var.getClass();
        if (collectionAsList == null) {
            collectionAsList = x32.G(collectionAsList.iterator());
        }
        Object[] array = collectionAsList.toArray();
        Arrays.sort(array, hh0Var);
        ArrayList arrayListF = x32.F(Arrays.asList(array));
        int size = arrayListF.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListF.get(i);
            i++;
            Constructor constructor = (Constructor) obj;
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            Object[] objArr = new Object[parameterTypes.length];
            int i2 = 0;
            while (true) {
                objNewInstance = null;
                if (i2 < parameterTypes.length) {
                    Class<?> cls = parameterTypes[i2];
                    if (!cls.equals(String.class)) {
                        if (!cls.equals(Throwable.class)) {
                            break;
                        }
                        objArr[i2] = th;
                    } else {
                        objArr[i2] = th.toString();
                    }
                    i2++;
                } else {
                    try {
                        objNewInstance = constructor.newInstance(objArr);
                        break;
                    } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused) {
                    }
                }
            }
            Exception exc = (Exception) objNewInstance;
            if (exc != null) {
                if (exc.getCause() == null) {
                    exc.initCause(th);
                }
                return exc;
            }
        }
        throw new IllegalArgumentException("No appropriate constructor for exception of type " + vq9.class + " in response to chained exception", th);
    }
}
