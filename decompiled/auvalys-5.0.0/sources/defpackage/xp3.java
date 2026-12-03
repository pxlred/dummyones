package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xp3 implements zd8 {
    public final a77 X;
    public final Inflater Y;
    public int Z;
    public boolean h0;

    public xp3(a77 a77Var, Inflater inflater) {
        this.X = a77Var;
        this.Y = inflater;
    }

    @Override // defpackage.zd8
    public final long M(tf0 tf0Var, long j) throws DataFormatException, IOException {
        tf0Var.getClass();
        do {
            long jD = d(tf0Var, j);
            if (jD > 0) {
                return jD;
            }
            Inflater inflater = this.Y;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.X.d());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.h0) {
            return;
        }
        this.Y.end();
        this.h0 = true;
        this.X.close();
    }

    public final long d(tf0 tf0Var, long j) throws DataFormatException, IOException {
        Inflater inflater = this.Y;
        tf0Var.getClass();
        if (j < 0) {
            qi0.m(um2.i("byteCount < 0: ", j));
            return 0L;
        }
        if (this.h0) {
            qi0.p("closed");
            return 0L;
        }
        if (j != 0) {
            try {
                pt7 pt7VarF0 = tf0Var.f0(1);
                int iMin = (int) Math.min(j, 8192 - pt7VarF0.c);
                boolean zNeedsInput = inflater.needsInput();
                a77 a77Var = this.X;
                if (zNeedsInput && !a77Var.d()) {
                    pt7 pt7Var = a77Var.Y.X;
                    pt7Var.getClass();
                    int i = pt7Var.c;
                    int i2 = pt7Var.b;
                    int i3 = i - i2;
                    this.Z = i3;
                    inflater.setInput(pt7Var.a, i2, i3);
                }
                int iInflate = inflater.inflate(pt7VarF0.a, pt7VarF0.c, iMin);
                int i4 = this.Z;
                if (i4 != 0) {
                    int remaining = i4 - inflater.getRemaining();
                    this.Z -= remaining;
                    a77Var.skip(remaining);
                }
                if (iInflate > 0) {
                    pt7VarF0.c += iInflate;
                    long j2 = iInflate;
                    tf0Var.Y += j2;
                    return j2;
                }
                if (pt7VarF0.b == pt7VarF0.c) {
                    tf0Var.X = pt7VarF0.a();
                    st7.a(pt7VarF0);
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        return 0L;
    }

    @Override // defpackage.zd8
    public final oa9 f() {
        return this.X.X.f();
    }
}
