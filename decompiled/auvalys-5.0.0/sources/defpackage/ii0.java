package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ii0 {
    public final b58 a;
    public final long b;
    public hs1 c;
    public long d;
    public File e;
    public OutputStream f;
    public long g;
    public long h;
    public th7 i;

    public ii0(b58 b58Var) {
        b58Var.getClass();
        this.a = b58Var;
        this.b = 5242880L;
    }

    public final void a() throws IOException {
        OutputStream outputStream = this.f;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            ao9.f(this.f);
            this.f = null;
            File file = this.e;
            this.e = null;
            b58 b58Var = this.a;
            long j = this.g;
            synchronized (b58Var) {
                if (file.exists()) {
                    if (j == 0) {
                        file.delete();
                        return;
                    }
                    c58 c58VarB = c58.b(file, j, -9223372036854775807L, b58Var.c);
                    c58VarB.getClass();
                    zi0 zi0VarE = b58Var.c.e(c58VarB.X);
                    zi0VarE.getClass();
                    w02.L(zi0VarE.c(c58VarB.Y, c58VarB.Z));
                    long jA = fj1.a(zi0VarE.e);
                    if (jA != -1) {
                        w02.L(c58VarB.Y + c58VarB.Z <= jA);
                    }
                    if (b58Var.d == null) {
                        b58Var.a(c58VarB);
                        b58Var.c.n();
                        b58Var.notifyAll();
                        return;
                    }
                    try {
                        b58Var.d.b0(c58VarB.Z, c58VarB.j0, file.getName());
                        b58Var.a(c58VarB);
                        try {
                            b58Var.c.n();
                            b58Var.notifyAll();
                            return;
                        } catch (IOException e) {
                            throw new fi0(e);
                        }
                    } catch (IOException e2) {
                        throw new fi0(e2);
                    }
                }
            }
        } catch (Throwable th) {
            ao9.f(this.f);
            this.f = null;
            File file2 = this.e;
            this.e = null;
            file2.delete();
            throw th;
        }
    }

    public final void b(hs1 hs1Var) {
        File fileC;
        long j = hs1Var.g;
        long jMin = j == -1 ? -1L : Math.min(j - this.h, this.d);
        b58 b58Var = this.a;
        String str = hs1Var.h;
        String str2 = ao9.a;
        long j2 = hs1Var.f + this.h;
        synchronized (b58Var) {
            try {
                b58Var.c();
                zi0 zi0VarE = b58Var.c.e(str);
                zi0VarE.getClass();
                w02.L(zi0VarE.c(j2, jMin));
                if (!b58Var.a.exists()) {
                    b58.d(b58Var.a);
                    b58Var.n();
                }
                pb8 pb8Var = b58Var.b;
                pb8Var.getClass();
                str.getClass();
                if (jMin != -1) {
                    pb8Var.a(b58Var, jMin);
                }
                File file = new File(b58Var.a, Integer.toString(b58Var.f.nextInt(10)));
                if (!file.exists()) {
                    b58.d(file);
                }
                fileC = c58.c(file, zi0VarE.a, j2, System.currentTimeMillis());
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e = fileC;
        FileOutputStream fileOutputStream = new FileOutputStream(this.e);
        th7 th7Var = this.i;
        if (th7Var == null) {
            this.i = new th7(fileOutputStream, 20480);
        } else {
            th7Var.d(fileOutputStream);
        }
        this.f = this.i;
        this.g = 0L;
    }
}
