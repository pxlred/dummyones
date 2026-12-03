package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class l33 extends q2 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, l33> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected gj9 unknownFields;

    public l33() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = gj9.f;
    }

    public static l33 d(Class cls) throws ClassNotFoundException {
        l33 l33Var = defaultInstanceMap.get(cls);
        if (l33Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                l33Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (l33Var != null) {
            return l33Var;
        }
        try {
            l33 l33Var2 = (l33) ((l33) sj9.a.allocateInstance(cls)).c(6);
            if (l33Var2 != null) {
                defaultInstanceMap.put(cls, l33Var2);
                return l33Var2;
            }
            w57.m();
            return null;
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Object e(Method method, l33 l33Var, Object... objArr) {
        try {
            return method.invoke(l33Var, objArr);
        } catch (IllegalAccessException e) {
            df5.p("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            df5.p("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(l33 l33Var, boolean z) {
        byte bByteValue = ((Byte) l33Var.c(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        uz6 uz6Var = uz6.c;
        uz6Var.getClass();
        boolean zC = uz6Var.a(l33Var.getClass()).c(l33Var);
        if (z) {
            l33Var.c(2);
        }
        return zC;
    }

    public static void j(Class cls, l33 l33Var) {
        l33Var.h();
        defaultInstanceMap.put(cls, l33Var);
    }

    @Override // defpackage.q2
    public final int a(op7 op7Var) {
        int iG;
        int iG2;
        if (g()) {
            if (op7Var == null) {
                uz6 uz6Var = uz6.c;
                uz6Var.getClass();
                iG2 = uz6Var.a(getClass()).g(this);
            } else {
                iG2 = op7Var.g(this);
            }
            if (iG2 >= 0) {
                return iG2;
            }
            qi0.p(u06.k(iG2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (op7Var == null) {
            uz6 uz6Var2 = uz6.c;
            uz6Var2.getClass();
            iG = uz6Var2.a(getClass()).g(this);
        } else {
            iG = op7Var.g(this);
        }
        k(iG);
        return iG;
    }

    @Override // defpackage.q2
    public final void b(f71 f71Var) {
        uz6 uz6Var = uz6.c;
        uz6Var.getClass();
        op7 op7VarA = uz6Var.a(getClass());
        n85 n85Var = f71Var.a;
        if (n85Var == null) {
            n85Var = new n85(f71Var);
        }
        op7VarA.f(this, n85Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        uz6 uz6Var = uz6.c;
        uz6Var.getClass();
        return uz6Var.a(getClass()).d(this, (l33) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            uz6 uz6Var = uz6.c;
            uz6Var.getClass();
            return uz6Var.a(getClass()).e(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        uz6 uz6Var2 = uz6.c;
        uz6Var2.getClass();
        int iE = uz6Var2.a(getClass()).e(this);
        this.memoizedHashCode = iE;
        return iE;
    }

    public final l33 i() {
        return (l33) c(4);
    }

    public final void k(int i) {
        if (i < 0) {
            qi0.p(u06.k(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = gi5.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        gi5.c(this, sb, 0);
        return sb.toString();
    }
}
