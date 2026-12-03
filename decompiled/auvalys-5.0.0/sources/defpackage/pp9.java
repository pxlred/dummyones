package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class pp9 {
    public final ot a;
    public final ot b;
    public final ot c;

    public pp9(ot otVar, ot otVar2, ot otVar3) {
        this.a = otVar;
        this.b = otVar2;
        this.c = otVar3;
    }

    public abstract qp9 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        ot otVar = this.c;
        Class cls2 = (Class) otVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        otVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException, SecurityException {
        ot otVar = this.a;
        Method method = (Method) otVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, pp9.class.getClassLoader()).getDeclaredMethod("read", pp9.class);
        otVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        String name = cls.getName();
        ot otVar = this.b;
        Method method = (Method) otVar.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, pp9.class);
        otVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((qp9) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((qp9) this).e.readParcelable(qp9.class.getClassLoader());
    }

    public final rp9 h() {
        String string = ((qp9) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (rp9) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            df5.p("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            df5.p("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            df5.p("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            df5.p("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((qp9) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((qp9) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(rp9 rp9Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (rp9Var == null) {
            ((qp9) this).e.writeString(null);
            return;
        }
        try {
            ((qp9) this).e.writeString(b(rp9Var.getClass()).getName());
            qp9 qp9VarA = a();
            try {
                d(rp9Var.getClass()).invoke(null, rp9Var, qp9VarA);
                Parcel parcel = qp9VarA.e;
                int i = qp9VarA.i;
                if (i >= 0) {
                    int i2 = qp9VarA.d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                df5.p("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                df5.p("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                df5.p("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                df5.p("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            df5.p(rp9Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
