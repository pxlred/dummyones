package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class l78 {
    public static final vj6 h = new vj6((byte) 2);
    public static final vj6 i = new vj6((byte) 3);
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;
    public final Object g;

    public l78(int i2) {
        this.a = (byte) 2;
        this.b = i2;
        if (i2 <= 0) {
            qi0.n("maxSize <= 0");
            throw null;
        }
        this.f = new e21((byte) 1);
        this.g = new r24((byte) 5);
    }

    public void a(float f, int i2) {
        k78 k78Var;
        k78[] k78VarArr = (k78[]) this.g;
        ArrayList arrayList = (ArrayList) this.f;
        if (this.b != 1) {
            Collections.sort(arrayList, h);
            this.b = 1;
        }
        int i3 = this.e;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.e = i4;
            k78Var = k78VarArr[i4];
        } else {
            k78Var = new k78();
        }
        int i5 = this.c;
        this.c = i5 + 1;
        k78Var.a = i5;
        k78Var.b = i2;
        k78Var.c = f;
        arrayList.add(k78Var);
        this.d += i2;
        while (true) {
            int i6 = this.d;
            if (i6 <= 2000) {
                return;
            }
            int i7 = i6 - 2000;
            k78 k78Var2 = (k78) arrayList.get(0);
            int i8 = k78Var2.b;
            if (i8 <= i7) {
                this.d -= i8;
                arrayList.remove(0);
                int i9 = this.e;
                if (i9 < 5) {
                    this.e = i9 + 1;
                    k78VarArr[i9] = k78Var2;
                }
            } else {
                k78Var2.b = i8 - i7;
                this.d -= i7;
            }
        }
    }

    public Object b(Object obj) {
        return null;
    }

    public void c(Object obj, Object obj2, Object obj3) {
        obj.getClass();
    }

    public Object d(Object obj) {
        Object objPut;
        synchronized (((r24) this.g)) {
            Object obj2 = ((e21) this.f).X.get(obj);
            if (obj2 != null) {
                this.d++;
                return obj2;
            }
            this.e++;
            Object objB = b(obj);
            if (objB == null) {
                return null;
            }
            synchronized (((r24) this.g)) {
                objPut = ((e21) this.f).X.put(obj, objB);
                if (objPut != null) {
                    ((e21) this.f).X.put(obj, objPut);
                } else {
                    this.c++;
                }
            }
            if (objPut != null) {
                c(obj, objB, objPut);
                return objPut;
            }
            h(this.b);
            return objB;
        }
    }

    public float e() {
        ArrayList arrayList = (ArrayList) this.f;
        if (this.b != 0) {
            Collections.sort(arrayList, i);
            this.b = 0;
        }
        float f = 0.5f * this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            k78 k78Var = (k78) arrayList.get(i3);
            i2 += k78Var.b;
            if (i2 >= f) {
                return k78Var.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((k78) arrayList.get(arrayList.size() - 1)).c;
    }

    public Object f(Object obj, Object obj2) {
        Object objPut;
        obj.getClass();
        synchronized (((r24) this.g)) {
            this.c++;
            objPut = ((e21) this.f).X.put(obj, obj2);
            if (objPut != null) {
                this.c--;
            }
        }
        if (objPut != null) {
            c(obj, objPut, obj2);
        }
        h(this.b);
        return objPut;
    }

    public Object g(Object obj) {
        Object objRemove;
        synchronized (((r24) this.g)) {
            objRemove = ((e21) this.f).X.remove(obj);
            if (objRemove != null) {
                this.c--;
            }
        }
        if (objRemove != null) {
            c(obj, objRemove, null);
        }
        return objRemove;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(int i2) {
        Object key;
        Object value;
        while (true) {
            synchronized (((r24) this.g)) {
                try {
                    if (this.c < 0 || (((e21) this.f).X.isEmpty() && this.c != 0)) {
                        break;
                    }
                    if (this.c <= i2 || ((e21) this.f).X.isEmpty()) {
                        break;
                    }
                    Set setEntrySet = ((e21) this.f).X.entrySet();
                    setEntrySet.getClass();
                    Map.Entry entry = (Map.Entry) i81.K0(setEntrySet);
                    if (entry == null) {
                        return;
                    }
                    key = entry.getKey();
                    value = entry.getValue();
                    e21 e21Var = (e21) this.f;
                    key.getClass();
                    e21Var.X.remove(key);
                    int i3 = this.c;
                    value.getClass();
                    this.c = i3 - 1;
                } catch (Throwable th) {
                    throw th;
                }
            }
            c(key, value, null);
        }
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 2:
                synchronized (((r24) this.g)) {
                    try {
                        int i2 = this.d;
                        int i3 = this.e + i2;
                        str = "LruCache[maxSize=" + this.b + ",hits=" + this.d + ",misses=" + this.e + ",hitRate=" + (i3 != 0 ? (i2 * 100) / i3 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public l78(int[] iArr, int[] iArr2, int i2, int i3, int i4, int i5) {
        this.a = (byte) 1;
        this.f = iArr;
        this.g = iArr2;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public l78() {
        this.a = (byte) 0;
        this.g = new k78[5];
        this.f = new ArrayList();
        this.b = -1;
    }

    public l78(int i2, ty tyVar, int i3, int i4, int i5, String str) {
        this.a = (byte) 3;
        this.b = i2;
        this.f = tyVar;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.g = str;
    }
}
