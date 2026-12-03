package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vh1 implements pm7, mr5 {
    public final pm7 X;
    public final mr5 Y;
    public zl1 Z;
    public Throwable h0;
    public final uh1 i0;

    public vh1(pm7 pm7Var) {
        or5 or5Var = new or5();
        pm7Var.getClass();
        this.X = pm7Var;
        this.Y = or5Var;
        this.i0 = new uh1(this);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        uh1 uh1Var = this.i0;
        if (uh1Var != null) {
            uh1Var.h(-1);
        }
        this.X.close();
    }

    @Override // defpackage.mr5
    public final Object d(ek1 ek1Var) {
        return this.Y.d(ek1Var);
    }

    @Override // defpackage.pm7
    public final boolean i0() {
        return this.X.i0();
    }

    @Override // defpackage.mr5
    public final void j(Object obj) {
        this.Y.j(null);
    }

    public final void l(StringBuilder sb) {
        int i;
        if (this.Z == null && this.h0 == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
        } else {
            sb.append("\t\tStatus: Acquired connection");
            sb.append('\n');
            zl1 zl1Var = this.Z;
            if (zl1Var != null) {
                sb.append("\t\tCoroutine: " + zl1Var);
                sb.append('\n');
            }
            Throwable th = this.h0;
            if (th != null) {
                sb.append("\t\tAcquired:");
                sb.append('\n');
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th.printStackTrace(printWriter);
                printWriter.flush();
                String string = stringWriter.toString();
                string.getClass();
                Iterator it = i81.F0(rp8.i0(string), 1).iterator();
                while (it.hasNext()) {
                    sb.append("\t\t" + ((String) it.next()));
                    sb.append('\n');
                }
            }
        }
        if (this.i0 != null) {
            StringBuilder sb2 = new StringBuilder("\t\tPrepared Statement Cache Size: ");
            uh1 uh1Var = this.i0;
            synchronized (((r24) uh1Var.g)) {
                i = uh1Var.c;
            }
            sb2.append(i);
            sb.append(sb2.toString());
            sb.append('\n');
        }
    }

    public final String toString() {
        return this.X.toString();
    }

    @Override // defpackage.pm7
    public final rm7 z0(String str) {
        str.getClass();
        uh1 uh1Var = this.i0;
        if (uh1Var == null) {
            return this.X.z0(str);
        }
        Object objD = uh1Var.d(str);
        objD.getClass();
        return new th1((rm7) objD);
    }
}
