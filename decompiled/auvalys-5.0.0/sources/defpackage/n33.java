package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class n33 implements Iterator, o44 {
    public final /* synthetic */ byte X;
    public int Y;
    public Object Z;
    public final Object h0;

    public n33(wq5 wq5Var) {
        this.X = (byte) 2;
        this.h0 = wq5Var;
        this.Y = -1;
        this.Z = m52.H(new vq5(wq5Var, this, null));
    }

    public void a() {
        Object objB;
        int i = this.Y;
        v42 v42Var = (v42) this.h0;
        if (i == -2) {
            objB = ((f13) v42Var.b).a();
        } else {
            h13 h13Var = (h13) v42Var.c;
            Object obj = this.Z;
            obj.getClass();
            objB = h13Var.b(obj);
        }
        this.Z = objB;
        this.Y = objB == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.X;
        Object obj = this.h0;
        switch (b) {
            case 0:
                if (this.Y < 0) {
                    a();
                }
                if (this.Y == 1) {
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                if (this.Y < ((Map) obj).size()) {
                    break;
                }
                break;
            default:
                pq8 pq8Var = (pq8) obj;
                Iterator it = (Iterator) this.Z;
                while (this.Y < pq8Var.b && it.hasNext()) {
                    it.next();
                    this.Y++;
                }
                if (this.Y < pq8Var.c && it.hasNext()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public Object next() {
        byte b = this.X;
        Object obj = this.h0;
        Object obj2 = null;
        switch (b) {
            case 0:
                if (this.Y < 0) {
                    a();
                }
                if (this.Y == 0) {
                    ju1.p();
                    return null;
                }
                Object obj3 = this.Z;
                obj3.getClass();
                this.Y = -1;
                return obj3;
            case 1:
                return ((kx7) this.Z).next();
            case 2:
                return ((kx7) this.Z).next();
            case 3:
                if (hasNext()) {
                    obj2 = this.Z;
                    this.Y++;
                    Object obj4 = ((Map) obj).get(obj2);
                    if (obj4 == null) {
                        throw new ConcurrentModificationException("Hash code of an element (" + obj2 + ") has changed after it was added to the persistent set.");
                    }
                    this.Z = ((ek4) obj4).b;
                } else {
                    ju1.p();
                }
                return obj2;
            default:
                pq8 pq8Var = (pq8) obj;
                Iterator it = (Iterator) this.Z;
                while (this.Y < pq8Var.b && it.hasNext()) {
                    it.next();
                    this.Y++;
                }
                int i = this.Y;
                if (i < pq8Var.c) {
                    this.Y = i + 1;
                    return it.next();
                }
                ju1.p();
                return null;
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        byte b = this.X;
        Object obj = this.h0;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i = this.Y;
                if (i != -1) {
                    ((pq5) obj).Y.h(i);
                    this.Y = -1;
                    return;
                }
                return;
            case 2:
                int i2 = this.Y;
                if (i2 != -1) {
                    ((wq5) obj).Y.m(i2);
                    this.Y = -1;
                    return;
                }
                return;
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public n33(pq8 pq8Var) {
        this.X = (byte) 4;
        this.h0 = pq8Var;
        this.Z = pq8Var.a.iterator();
    }

    public n33(v42 v42Var) {
        this.X = (byte) 0;
        this.h0 = v42Var;
        this.Y = -2;
    }

    public n33(Object obj, Map map) {
        this.X = (byte) 3;
        this.Z = obj;
        this.h0 = map;
    }

    public n33(pq5 pq5Var) {
        this.X = (byte) 1;
        this.h0 = pq5Var;
        this.Y = -1;
        this.Z = m52.H(new oq5(pq5Var, this, null));
    }
}
