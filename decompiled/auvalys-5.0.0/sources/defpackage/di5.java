package defpackage;

import java.io.Closeable;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class di5 implements Closeable {
    public final /* synthetic */ byte X;
    public final boolean Y;
    public final tf0 Z;
    public final Object h0;
    public final Closeable i0;

    public di5(byte b, boolean z) {
        this.X = b;
        switch (b) {
            case 1:
                this.Y = z;
                tf0 tf0Var = new tf0();
                this.Z = tf0Var;
                Inflater inflater = new Inflater(true);
                this.h0 = inflater;
                this.i0 = new xp3(new a77(tf0Var), inflater);
                break;
            default:
                this.Y = z;
                tf0 tf0Var2 = new tf0();
                this.Z = tf0Var2;
                Deflater deflater = new Deflater(-1, true);
                this.h0 = deflater;
                this.i0 = new yz1(tf0Var2, deflater);
                break;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        byte b = this.X;
        Closeable closeable = this.i0;
        switch (b) {
            case 0:
                ((yz1) closeable).close();
                break;
            default:
                ((xp3) closeable).close();
                break;
        }
    }
}
