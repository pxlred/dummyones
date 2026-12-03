package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t77 implements Closeable {
    public lg7 X;
    public final /* synthetic */ byte Y;
    public final long Z;
    public final Object h0;
    public final lg0 i0;

    public /* synthetic */ t77(Object obj, long j, lg0 lg0Var, byte b) {
        this.Y = b;
        this.h0 = obj;
        this.Z = j;
        this.i0 = lg0Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        zn9.d(s0());
    }

    public final InputStream d() {
        return s0().A0();
    }

    public final byte[] j() throws IOException {
        long jL = l();
        if (jL > 2147483647L) {
            ju1.q(um2.i("Cannot buffer entire body for content length: ", jL));
            return null;
        }
        lg0 lg0VarS0 = s0();
        try {
            byte[] bArrR = lg0VarS0.r();
            lg0VarS0.close();
            int length = bArrR.length;
            if (jL == -1 || jL == length) {
                return bArrR;
            }
            throw new IOException("Content-Length (" + jL + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    public final long l() {
        switch (this.Y) {
        }
        return this.Z;
    }

    public final ig5 p() {
        byte b = this.Y;
        Object obj = this.h0;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = ig5.c;
                try {
                    return k02.v(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            default:
                return (ig5) obj;
        }
    }

    public final String s() throws IOException {
        Charset charsetA;
        lg0 lg0VarS0 = s0();
        try {
            ig5 ig5VarP = p();
            if (ig5VarP == null || (charsetA = ig5VarP.a(cx0.a)) == null) {
                charsetA = cx0.a;
            }
            String strU = lg0VarS0.U(zn9.s(lg0VarS0, charsetA));
            lg0VarS0.close();
            return strU;
        } finally {
        }
    }

    public final lg0 s0() {
        byte b = this.Y;
        lg0 lg0Var = this.i0;
        switch (b) {
            case 0:
                return (a77) lg0Var;
            default:
                return (tf0) lg0Var;
        }
    }
}
