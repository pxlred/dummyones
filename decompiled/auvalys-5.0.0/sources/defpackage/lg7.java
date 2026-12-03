package defpackage;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lg7 extends Reader {
    public final lg0 X;
    public final Charset Y;
    public boolean Z;
    public InputStreamReader h0;

    public lg7(lg0 lg0Var, Charset charset) {
        lg0Var.getClass();
        charset.getClass();
        this.X = lg0Var;
        this.Y = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        dj9 dj9Var;
        this.Z = true;
        InputStreamReader inputStreamReader = this.h0;
        if (inputStreamReader != null) {
            inputStreamReader.close();
            dj9Var = dj9.a;
        } else {
            dj9Var = null;
        }
        if (dj9Var == null) {
            this.X.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i, int i2) throws IOException {
        cArr.getClass();
        if (this.Z) {
            ju1.q("Stream closed");
            return 0;
        }
        InputStreamReader inputStreamReader = this.h0;
        if (inputStreamReader == null) {
            lg0 lg0Var = this.X;
            inputStreamReader = new InputStreamReader(lg0Var.A0(), zn9.s(lg0Var, this.Y));
            this.h0 = inputStreamReader;
        }
        return inputStreamReader.read(cArr, i, i2);
    }
}
