package defpackage;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class df1 {
    public final Object a;

    public df1(byte b) {
        switch (b) {
            case 1:
                yp5 yp5Var = ls3.a;
                this.a = new yp5();
                break;
            case 2:
                this.a = new Object();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public boolean a(int i, d33 d33Var, Object obj) {
        ArrayList arrayListD = d33Var.d();
        boolean z = false;
        if (arrayListD != null) {
            int size = arrayListD.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj2 = arrayListD.get(i2);
                if (!(obj2 instanceof w23)) {
                    if (!(obj2 instanceof d33)) {
                        ju1.n("Unexpected child source info ", obj2);
                        break;
                    }
                    if (a(i, (d33) obj2, obj)) {
                        b(d33Var.e(), d33Var, obj2);
                        return true;
                    }
                } else if (obj2.equals(obj)) {
                    b(d33Var.e(), d33Var, obj2);
                    return true;
                }
                i2++;
            }
        } else {
            if (!d33Var.a()) {
                b(i, d33Var, null);
                return true;
            }
            int iC = d33Var.c();
            int iB = d33Var.b();
            if (obj instanceof Integer) {
                Number number = (Number) obj;
                int iIntValue = number.intValue();
                if ((iC <= iIntValue && iIntValue < iB) || (iC == iB && iC == number.intValue())) {
                    z = true;
                }
                if (z) {
                    b(d33Var.e(), d33Var, null);
                }
                return z;
            }
        }
        return false;
    }

    public void b(int i, d33 d33Var, Object obj) {
        ((ArrayList) this.a).add(new ef1(i, null, null));
    }

    public abstract void c(ex7 ex7Var);

    public abstract void d();

    public abstract void e();

    public abstract oa4 f(int i, int i2, int i3, long j);

    public abstract boolean g(long j, Object obj);

    public abstract double h(long j, Object obj);

    public abstract float i(long j, Object obj);

    public List j(na4 na4Var, int i, long j) {
        yp5 yp5Var = (yp5) this.a;
        List list = (List) yp5Var.b(i);
        if (list != null) {
            return list;
        }
        List listD = na4Var.d(i);
        int size = listD.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((x75) listD.get(i2)).S(j));
        }
        yp5Var.i(i, arrayList);
        return arrayList;
    }

    public abstract int k(w23 w23Var);

    public void l(int i, Object obj, d33 d33Var, Object obj2) {
        if (tt3.o0(obj, kf1.a)) {
            b(i, d33Var, null);
        }
    }

    public abstract void m(Object obj, long j, boolean z);

    public abstract void n(byte b, long j, Object obj);

    public abstract void o(Object obj, long j, double d);

    public abstract void p(Object obj, long j, float f);

    public abstract h13 q(ex7 ex7Var);

    public abstract void r(rv0 rv0Var);

    public abstract d33 s(w23 w23Var);

    public d33 t(Object obj) {
        if (obj instanceof w23) {
            return s((w23) obj);
        }
        if (obj instanceof d33) {
            return (d33) obj;
        }
        ju1.n("Unexpected child source info ", obj);
        return null;
    }

    public boolean u() {
        Unsafe unsafe = (Unsafe) this.a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            sj9.i(th);
            return false;
        }
    }

    public abstract boolean v();

    public /* synthetic */ df1(Object obj) {
        this.a = obj;
    }
}
