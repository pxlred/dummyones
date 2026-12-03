package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kr7 implements w44 {
    public final k21 a;
    public final List b;
    public final g84 c;
    public final Map d;
    public final LinkedHashMap e;

    public kr7(String str, k21 k21Var, k21[] k21VarArr, w44[] w44VarArr, Annotation[] annotationArr) {
        this.a = k21Var;
        this.b = ge2.X;
        this.c = q42.I(fc4.X, new sf6(str, this, (byte) 21));
        if (k21VarArr.length != w44VarArr.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + k21Var.c() + " should be marked @Serializable");
        }
        int iMin = Math.min(k21VarArr.length, w44VarArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(new g76(k21VarArr[i], w44VarArr[i]));
        }
        Map mapM0 = q65.m0(arrayList);
        this.d = mapM0;
        Set<Map.Entry> setEntrySet = mapM0.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : setEntrySet) {
            String strA = ((w44) entry.getValue()).d().a();
            Object obj = linkedHashMap.get(strA);
            if (obj == null) {
                linkedHashMap.containsKey(strA);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                StringBuilder sb = new StringBuilder("Multiple sealed subclasses of '");
                sb.append(this.a);
                sb.append("' have the same serial name '");
                sb.append(strA);
                sb.append("': '");
                sb.append(entry2.getKey());
                Object key = entry.getKey();
                sb.append("', '");
                sb.append(key);
                sb.append('\'');
                throw new IllegalStateException(sb.toString().toString());
            }
            linkedHashMap.put(strA, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(r65.g0(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (w44) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.e = linkedHashMap2;
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.b = listAsList;
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7VarD = d();
        rf1 rf1VarS = pt1Var.s(tx7VarD);
        Object objP = null;
        String strJ = null;
        while (true) {
            int iF = rf1VarS.f(d());
            if (iF == -1) {
                if (objP != null) {
                    rf1VarS.m(tx7VarD);
                    return objP;
                }
                qi0.m(u06.m("Polymorphic value has not been read for class ", strJ));
                return null;
            }
            if (iF == 0) {
                strJ = rf1VarS.j(d(), iF);
            } else {
                if (iF != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    if (strJ == null) {
                        strJ = "unknown class";
                    }
                    sb.append(strJ);
                    sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb.append(iF);
                    throw new yx7(sb.toString());
                }
                if (strJ == null) {
                    qi0.n("Cannot read polymorphic value before its type token");
                    return null;
                }
                objP = rf1VarS.p(d(), iF, t32.t(this, rf1VarS, strJ), null);
            }
        }
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        obj.getClass();
        w44 w44VarU = t32.u(this, ep8Var, obj);
        tx7 tx7VarD = d();
        ep8 ep8VarA = ep8Var.a(tx7VarD);
        ep8VarA.w(d(), 0, w44VarU.d().a());
        ep8VarA.s(d(), 1, w44VarU, obj);
        ep8VarA.x(tx7VarD);
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return (tx7) this.c.getValue();
    }
}
