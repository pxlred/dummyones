package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class v0 implements w44 {
    @Override // defpackage.w44
    public Object a(pt1 pt1Var) {
        return i(pt1Var);
    }

    public Object e() {
        return new LinkedHashMap();
    }

    public int f(Object obj) {
        ov6 ov6Var = (ov6) obj;
        ov6Var.getClass();
        return ov6Var.d();
    }

    public Iterator g(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.iterator();
    }

    public int h(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.size();
    }

    public final Object i(pt1 pt1Var) {
        Object objE = e();
        int iF = f(objE);
        rf1 rf1VarS = pt1Var.s(d());
        while (true) {
            int iF2 = rf1VarS.f(d());
            if (iF2 == -1) {
                rf1VarS.m(d());
                return l(objE);
            }
            j(rf1VarS, iF2 + iF, objE);
        }
    }

    public abstract void j(rf1 rf1Var, int i, Object obj);

    public Object k(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        jd0 jd0Var = new jd0();
        jd0Var.a = zArr;
        jd0Var.b = zArr.length;
        jd0Var.b(10);
        return jd0Var;
    }

    public Object l(Object obj) {
        ov6 ov6Var = (ov6) obj;
        ov6Var.getClass();
        return ov6Var.a();
    }
}
