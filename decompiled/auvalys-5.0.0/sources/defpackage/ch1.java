package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ch1 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ tc5 Y;
    public final /* synthetic */ md5 Z;

    public /* synthetic */ ch1(tc5 tc5Var, md5 md5Var, byte b) {
        this.X = b;
        this.Y = tc5Var;
        this.Z = md5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set setUnmodifiableSet;
        switch (this.X) {
            case 0:
                tc5 tc5Var = this.Y;
                md5 md5Var = this.Z;
                if (tc5Var.j()) {
                    return;
                }
                ld5 ld5Var = md5Var.d;
                ld5Var.getClass();
                synchronized (tc5Var) {
                    try {
                        e93 e93Var = tc5Var.H;
                        Collection collection = (Collection) e93Var.i0.remove(ld5Var);
                        if (collection == null) {
                            setUnmodifiableSet = Collections.EMPTY_SET;
                        } else {
                            vc1 vc1VarA = vc1.a(e93Var.k0);
                            vc1VarA.addAll(collection);
                            e93Var.j0 -= collection.size();
                            collection.clear();
                            setUnmodifiableSet = Collections.unmodifiableSet(vc1VarA);
                        }
                        Iterator it = setUnmodifiableSet.iterator();
                        while (it.hasNext()) {
                            tc5Var.G.l((String) it.next(), md5Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (tc5Var.A) {
                    if (tc5.k(md5Var)) {
                        return;
                    }
                    if (tc5Var.i(md5Var)) {
                        tc5Var.A = false;
                    }
                }
                tc5Var.e.getClass();
                return;
            case 1:
                this.Y.g.N0(this.Z, Integer.MIN_VALUE, 12, rf5.P0(new w65((byte) 21)));
                return;
            case 2:
                this.Y.g.N0(this.Z, Integer.MIN_VALUE, 11, rf5.P0(new w65((byte) 17)));
                return;
            case 3:
                this.Y.g.N0(this.Z, Integer.MIN_VALUE, 3, rf5.P0(new w65((byte) 27)));
                return;
            case 4:
                this.Y.g.N0(this.Z, Integer.MIN_VALUE, 1, rf5.P0(new w65((byte) 14)));
                return;
            case 5:
                this.Y.g.L0(this.Z, Integer.MIN_VALUE);
                return;
            case 6:
                this.Y.g.L0(this.Z, Integer.MIN_VALUE);
                return;
            case 7:
                this.Y.g.N0(this.Z, Integer.MIN_VALUE, 1, rf5.P0(new w65((byte) 14)));
                return;
            case 8:
                this.Y.g.N0(this.Z, Integer.MIN_VALUE, 9, rf5.P0(new w65((byte) 22)));
                return;
            default:
                this.Y.g.N0(this.Z, Integer.MIN_VALUE, 7, rf5.P0(new w65((byte) 18)));
                return;
        }
    }
}
