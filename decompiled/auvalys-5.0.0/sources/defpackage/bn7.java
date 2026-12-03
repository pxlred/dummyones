package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bn7 implements Iterable {
    public ym7 X;
    public ym7 Y;
    public final WeakHashMap Z = new WeakHashMap();
    public int h0 = 0;

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        if (((defpackage.xm7) r6).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bn7)) {
            return false;
        }
        bn7 bn7Var = (bn7) obj;
        if (this.h0 != bn7Var.h0) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = bn7Var.iterator();
        while (true) {
            xm7 xm7Var = (xm7) it;
            if (!xm7Var.hasNext()) {
                break;
            }
            xm7 xm7Var2 = (xm7) it2;
            if (!xm7Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) xm7Var.next();
            Object next = xm7Var2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                break;
            }
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            xm7 xm7Var = (xm7) it;
            if (!xm7Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) xm7Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ym7 ym7Var = this.X;
        ym7 ym7Var2 = this.Y;
        xm7 xm7Var = new xm7();
        xm7Var.X = ym7Var2;
        xm7Var.Y = ym7Var;
        this.Z.put(xm7Var, Boolean.FALSE);
        return xm7Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            xm7 xm7Var = (xm7) it;
            if (!xm7Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) xm7Var.next()).toString());
            if (xm7Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
