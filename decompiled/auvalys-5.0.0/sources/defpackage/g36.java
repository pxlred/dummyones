package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g36 implements AutoCloseable {
    public final j36 X;
    public final Object Y;
    public boolean Z;
    public long h0;
    public long i0;
    public long j0;
    public long k0;
    public long l0;
    public final ArrayList m0;
    public final LinkedHashMap n0;

    public g36(j36 j36Var) {
        j36Var.getClass();
        this.X = j36Var;
        this.Y = new Object();
        this.h0 = 1L;
        this.i0 = Long.MIN_VALUE;
        this.j0 = Long.MIN_VALUE;
        this.k0 = Long.MIN_VALUE;
        this.l0 = Long.MIN_VALUE;
        this.m0 = new ArrayList();
        this.n0 = new LinkedHashMap();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.Y) {
            if (this.Z) {
                return;
            }
            this.Z = true;
            ArrayList arrayListU1 = i81.u1(this.n0.values());
            this.n0.clear();
            ArrayList arrayList = new ArrayList(this.m0);
            this.m0.clear();
            int size = arrayListU1.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListU1.get(i2);
                i2++;
                Object obj2 = ((m36) obj).a;
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj3 = arrayList.get(i);
                i++;
                f36 f36Var = (f36) obj3;
                f36Var.getClass();
                f36Var.a(-1L, new n36(11));
            }
        }
    }

    public final void d(long j) {
        synchronized (this.Y) {
            try {
                if (this.Z) {
                    return;
                }
                this.k0 = j;
                ArrayList arrayList = this.m0;
                int size = arrayList.size();
                f36 f36Var = null;
                boolean z = false;
                int i = 0;
                Object obj = null;
                while (true) {
                    if (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        if (((f36) obj2).b == j) {
                            if (z) {
                                break;
                            }
                            obj = obj2;
                            z = true;
                        }
                    } else if (!z) {
                    }
                }
                obj = null;
                f36 f36Var2 = (f36) obj;
                if (f36Var2 != null) {
                    this.l0 = f36Var2.e;
                    this.m0.remove(f36Var2);
                    f36Var = f36Var2;
                }
                if (f36Var != null) {
                    f36Var.a(-1L, new n36(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(long j, Object obj) {
        int i;
        Object m36Var;
        ArrayList arrayListP;
        Object obj2;
        synchronized (this.Y) {
            try {
                i = 0;
                if (this.Z || this.X.a(this.l0, j)) {
                    m36Var = new m36(obj);
                } else {
                    ArrayList arrayList = this.m0;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            obj2 = null;
                            break;
                        }
                        obj2 = arrayList.get(i2);
                        i2++;
                        if (this.X.a(((f36) obj2).e, j)) {
                            break;
                        }
                    }
                    f36 f36Var = (f36) obj2;
                    if (f36Var != null) {
                        arrayListP = p(f36Var.d, f36Var.e, f36Var.a);
                        f36Var.a(j, obj);
                        this.m0.remove(f36Var);
                        m36Var = null;
                    } else {
                        this.n0.put(Long.valueOf(j), new m36(obj));
                        if (this.n0.size() > 3) {
                            m36Var = this.n0.remove(Long.valueOf(((Number) i81.I0(this.n0.keySet())).longValue()));
                        } else {
                            m36Var = null;
                            arrayListP = null;
                        }
                    }
                }
                arrayListP = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        m36 m36Var2 = (m36) m36Var;
        if (m36Var2 == null || m36.a(m36Var2.a)) {
        }
        if (arrayListP != null) {
            int size2 = arrayListP.size();
            while (i < size2) {
                Object obj3 = arrayListP.get(i);
                i++;
                f36 f36Var2 = (f36) obj3;
                f36Var2.getClass();
                f36Var2.a(-1L, new n36(12));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(long j, long j2, long j3, e36 e36Var) throws Throwable {
        Object obj;
        Object obj2;
        Object next;
        m36 m36Var;
        ArrayList arrayListP;
        boolean z;
        Object objRemove;
        Object n36Var;
        Object next2;
        e36Var.getClass();
        Object obj3 = this.Y;
        synchronized (obj3) {
            try {
                ArrayList arrayList = this.m0;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayList.get(i);
                    i++;
                    if (((f36) obj2).b == j) {
                        break;
                    }
                }
                f36 f36Var = (f36) obj2;
                if (f36Var != null) {
                    Log.w("CXCP", "onOutputStarted was invoked multiple times with a previously started output!onOutputStarted with " + ny2.a(j) + ", " + ("CameraTimestamp(value=" + j2 + ")") + ", " + j3 + ". Previously started output: " + f36Var + ". Ignoring.");
                } else {
                    boolean z2 = this.Z;
                    long j4 = this.h0;
                    obj = obj3;
                    try {
                        this.h0 = j4 + 1;
                        if (z2 || this.k0 == j || this.l0 == j3) {
                            Iterator it = this.n0.keySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                } else {
                                    next = it.next();
                                    if (this.X.a(j3, ((Number) next).longValue())) {
                                        break;
                                    }
                                }
                            }
                            Long l = (Long) next;
                            m36Var = l != null ? (m36) this.n0.remove(l) : null;
                            arrayListP = null;
                            z = true;
                        } else {
                            boolean z3 = j < this.j0;
                            if (!z3) {
                                this.j0 = j;
                            }
                            boolean z4 = j3 < this.i0;
                            if (!z4) {
                                this.i0 = j3;
                            }
                            boolean z5 = z3 || z4;
                            Iterator it2 = this.n0.keySet().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    next2 = null;
                                    break;
                                } else {
                                    next2 = it2.next();
                                    if (this.X.a(j3, ((Number) next2).longValue())) {
                                        break;
                                    }
                                }
                            }
                            Long l2 = (Long) next2;
                            if (l2 != null) {
                                objRemove = this.n0.remove(l2);
                                arrayListP = p(j4, j3, z5);
                                m36Var = null;
                                z = true;
                                if (arrayListP != null) {
                                    int size2 = arrayListP.size();
                                    int i2 = 0;
                                    while (i2 < size2) {
                                        Object obj4 = arrayListP.get(i2);
                                        i2++;
                                        f36 f36Var2 = (f36) obj4;
                                        f36Var2.getClass();
                                        f36Var2.a(-1L, new n36(12));
                                    }
                                }
                                if (m36Var != null && !m36.a(m36Var.a)) {
                                }
                                if (z) {
                                    return;
                                }
                                if (z2) {
                                    n36Var = new n36(11);
                                } else {
                                    m36 m36Var2 = (m36) objRemove;
                                    n36Var = m36Var2 != null ? m36Var2.a : new n36(10);
                                }
                                e36Var.a(n36Var);
                                return;
                            }
                            this.m0.add(new f36(z5, j, j2, j4, j3, e36Var));
                            arrayListP = null;
                            m36Var = null;
                            z = false;
                        }
                        objRemove = null;
                        if (arrayListP != null) {
                        }
                        if (m36Var != null) {
                        }
                        if (z) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                obj = obj3;
            }
        }
    }

    public final ArrayList p(long j, long j2, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.m0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            f36 f36Var = (f36) obj;
            if (f36Var.a == z && f36Var.d < j && f36Var.e < j2) {
                arrayList.add(obj);
            }
        }
        arrayList2.removeAll(arrayList);
        return arrayList;
    }
}
