package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class at8 {
    public final int a;
    public final Matrix b;
    public final boolean c;
    public final Rect d;
    public final boolean e;
    public final int f;
    public final z30 g;
    public int h;
    public int i;
    public nt8 k;
    public zs8 l;
    public boolean j = false;
    public final HashSet m = new HashSet();
    public boolean n = false;
    public final ArrayList o = new ArrayList();

    public at8(int i, int i2, z30 z30Var, Matrix matrix, boolean z, Rect rect, int i3, int i4, boolean z2) {
        this.f = i;
        this.a = i2;
        this.g = z30Var;
        this.b = matrix;
        this.c = z;
        this.d = rect;
        this.i = i3;
        this.h = i4;
        this.e = z2;
        this.l = new zs8(i2, z30Var.a);
    }

    public final void a() {
        d6.w("Edge is already closed.", !this.n);
    }

    public final void b() {
        kl8.h();
        this.l.a();
        this.n = true;
        this.o.clear();
        this.m.clear();
    }

    public final nt8 c(ep0 ep0Var, boolean z) {
        kl8.h();
        a();
        z30 z30Var = this.g;
        nt8 nt8Var = new nt8(z30Var.a, ep0Var, z, z30Var.c, new vs8(this, (byte) 0));
        try {
            ul3 ul3Var = nt8Var.k;
            zs8 zs8Var = this.l;
            if (zs8Var.g(ul3Var, new ws8(zs8Var, (byte) 0))) {
                r55.c0(zs8Var.e).a(new xs8(ul3Var, (byte) 0), a32.a());
            }
            this.k = nt8Var;
            e();
            return nt8Var;
        } catch (RuntimeException e) {
            nt8Var.c();
            throw e;
        } catch (nz1 e2) {
            throw new AssertionError("Surface is somehow already closed", e2);
        }
    }

    public final void d() {
        boolean z;
        kl8.h();
        a();
        zs8 zs8Var = this.l;
        kl8.h();
        if (zs8Var.p == null) {
            synchronized (zs8Var.a) {
                z = zs8Var.c;
            }
            if (!z) {
                return;
            }
        }
        this.j = false;
        this.l.a();
        this.l = new zs8(this.a, this.g.a);
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        tc tcVar;
        Executor executor;
        kl8.h();
        d40 d40Var = new d40(this.d, this.i, this.h, this.c, this.b, this.e);
        nt8 nt8Var = this.k;
        int i = 0;
        Object[] objArr = 0;
        if (nt8Var != null) {
            synchronized (nt8Var.a) {
                nt8Var.l = d40Var;
                tcVar = nt8Var.m;
                executor = nt8Var.n;
            }
            if (tcVar != null && executor != null) {
                executor.execute(new kt8(tcVar, d40Var, objArr == true ? 1 : 0));
            }
        }
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vi1) obj).accept(d40Var);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SurfaceEdge{targets=");
        sb.append(this.f);
        sb.append(", format=");
        sb.append(this.a);
        sb.append(", resolution=");
        sb.append(this.g.a);
        sb.append(", cropRect=");
        sb.append(this.d);
        sb.append(", rotationDegrees=");
        sb.append(this.i);
        sb.append(", mirroring=");
        sb.append(this.e);
        sb.append(", sensorToBufferTransform= ");
        Matrix matrix = this.b;
        sb.append(matrix);
        sb.append(", rotationInTransform= ");
        sb.append(rd9.b(matrix));
        sb.append(", isMirrorInTransform= ");
        sb.append(rd9.e(matrix));
        sb.append(", isClosed=");
        sb.append(this.n);
        sb.append('}');
        return sb.toString();
    }
}
