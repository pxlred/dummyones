package defpackage;

import android.os.Trace;
import android.util.Pair;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bb0 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    public /* synthetic */ bb0(ed5 ed5Var, jc5 jc5Var, fm3 fm3Var, vk2 vk2Var, boolean z, qj0 qj0Var) {
        this.X = (byte) 1;
        this.Z = ed5Var;
        this.h0 = jc5Var;
        this.i0 = fm3Var;
        this.j0 = vk2Var;
        this.Y = z;
        this.k0 = qj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yq5 yq5VarC;
        qj0 qj0Var;
        byte b = this.X;
        Object obj = this.k0;
        Object obj2 = this.j0;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        Object obj5 = this.Z;
        switch (b) {
            case 0:
                b89 b89Var = (b89) obj5;
                y64 y64Var = (y64) obj4;
                String str = (String) obj3;
                r02 r02Var = (r02) obj2;
                zv2 zv2Var = (zv2) obj;
                boolean z = this.Y;
                Trace.beginSection("BackgroundTextMeasurement");
                try {
                    z88 z88VarH = g98.h();
                    yq5 yq5Var = z88VarH instanceof yq5 ? (yq5) z88VarH : null;
                    if (yq5Var == null || (yq5VarC = yq5Var.C(null, null)) == null) {
                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                    }
                    try {
                        z88 z88VarJ = yq5VarC.j();
                        try {
                            b89 b89VarP = ut8.p(b89Var, y64Var);
                            ge2 ge2Var = ge2.X;
                            rj rjVar = new rj(str, b89VarP, ge2Var, ge2Var, zv2Var, r02Var, z);
                            rjVar.c();
                            rjVar.b();
                            yq5VarC.w().L();
                            Trace.endSection();
                            return;
                        } finally {
                            z88.q(z88VarJ);
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            case 1:
                ed5 ed5Var = (ed5) obj5;
                jc5 jc5Var = (jc5) obj4;
                fm3 fm3Var = (fm3) obj3;
                vk2 vk2Var = (vk2) obj2;
                boolean z2 = this.Y;
                qj0 qj0Var2 = (qj0) obj;
                try {
                    cj4 cj4VarA = ed5Var.m0.a(jc5Var, fm3Var, ed5Var.Y, vk2Var);
                    fg fgVar = ed5Var.i0;
                    qj0Var = qj0Var2;
                    try {
                        fgVar.execute(new ad5(ed5Var, jc5Var, cj4VarA, z2, qj0Var));
                        return;
                    } catch (RuntimeException e) {
                        e = e;
                        qj0Var.c(e);
                        return;
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    qj0Var = qj0Var2;
                }
            default:
                Pair pair = (Pair) obj4;
                ((eg5) obj5).Y.h.v(((Integer) pair.first).intValue(), (tf5) pair.second, (qu4) obj3, (uc5) obj2, (IOException) obj, this.Y);
                return;
        }
    }

    public /* synthetic */ bb0(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
        this.k0 = obj5;
        this.Y = z;
    }
}
