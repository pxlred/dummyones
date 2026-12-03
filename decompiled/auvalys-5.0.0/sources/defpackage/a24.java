package defpackage;

import java.util.ArrayList;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a24 implements lo3 {
    public static final /* synthetic */ long Y;
    public static final /* synthetic */ long Z;
    public static final /* synthetic */ long h0;
    public final aw5 X;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;

    static {
        Unsafe unsafe = vt.a;
        Z = unsafe.objectFieldOffset(a24.class.getDeclaredField("_isCompleting$volatile"));
        h0 = unsafe.objectFieldOffset(a24.class.getDeclaredField("_rootCause$volatile"));
        Y = unsafe.objectFieldOffset(a24.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public a24(aw5 aw5Var, Throwable th) {
        this.X = aw5Var;
        this._rootCause$volatile = th;
    }

    public final void a(Throwable th) {
        Throwable thB = b();
        if (thB == null) {
            vt.a.putObjectVolatile(this, h0, th);
            return;
        }
        if (th == thB) {
            return;
        }
        Unsafe unsafe = vt.a;
        long j = Y;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            unsafe.putObjectVolatile(this, j, th);
            return;
        }
        if (!(objectVolatile instanceof Throwable)) {
            if (objectVolatile instanceof ArrayList) {
                ((ArrayList) objectVolatile).add(th);
                return;
            } else {
                ju1.n("State is ", objectVolatile);
                return;
            }
        }
        if (th == objectVolatile) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(objectVolatile);
        arrayList.add(th);
        unsafe.putObjectVolatile(this, j, arrayList);
    }

    public final Throwable b() {
        return (Throwable) vt.a.getObjectVolatile(this, h0);
    }

    @Override // defpackage.lo3
    public final aw5 c() {
        return this.X;
    }

    @Override // defpackage.lo3
    public final boolean d() {
        return b() == null;
    }

    public final boolean e() {
        return b() != null;
    }

    public final boolean f() {
        return vt.a.getIntVolatile(this, Z) == 1;
    }

    public final ArrayList g(Throwable th) {
        ArrayList arrayList;
        Unsafe unsafe = vt.a;
        long j = Y;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            arrayList = new ArrayList(4);
        } else if (objectVolatile instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(objectVolatile);
            arrayList = arrayList2;
        } else {
            if (!(objectVolatile instanceof ArrayList)) {
                ju1.n("State is ", objectVolatile);
                return null;
            }
            arrayList = (ArrayList) objectVolatile;
        }
        Throwable thB = b();
        if (thB != null) {
            arrayList.add(0, thB);
        }
        if (th != null && !th.equals(thB)) {
            arrayList.add(th);
        }
        unsafe.putObjectVolatile(this, j, dt1.n);
        return arrayList;
    }

    public final String toString() {
        return "Finishing[cancelling=" + e() + ", completing=" + f() + ", rootCause=" + b() + ", exceptions=" + vt.a.getObjectVolatile(this, Y) + ", list=" + this.X + ']';
    }
}
