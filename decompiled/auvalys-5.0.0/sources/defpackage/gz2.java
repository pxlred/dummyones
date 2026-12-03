package defpackage;

import android.content.Context;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gz2 implements bs8 {
    public final Context X;
    public final String Y;
    public final jd1 Z;
    public final sw8 h0;
    public boolean i0;

    public gz2(Context context, String str, jd1 jd1Var) {
        context.getClass();
        jd1Var.getClass();
        this.X = context;
        this.Y = str;
        this.Z = jd1Var;
        this.h0 = new sw8(new il1(this, (byte) 8));
    }

    @Override // defpackage.bs8
    public final bz2 O() {
        return ((fz2) this.h0.getValue()).d(false);
    }

    @Override // defpackage.bs8
    public final bz2 S() {
        return ((fz2) this.h0.getValue()).d(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        sw8 sw8Var = this.h0;
        if (sw8Var.a()) {
            ((fz2) sw8Var.getValue()).close();
        }
    }

    @Override // defpackage.bs8
    public final String getDatabaseName() {
        return this.Y;
    }

    @Override // defpackage.bs8
    public final void setWriteAheadLoggingEnabled(boolean z) {
        sw8 sw8Var = this.h0;
        if (sw8Var.a()) {
            ((fz2) sw8Var.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.i0 = z;
    }
}
