package defpackage;

import android.os.HandlerThread;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jn2 {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;
    public Object e;

    public jn2(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.c = new Object();
                this.d = null;
                this.e = null;
                this.b = 0;
                break;
            default:
                this.b = 0;
                this.c = new short[16];
                this.d = null;
                this.e = null;
                break;
        }
    }

    public String a() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.d)[i2];
            if (obj instanceof tx7) {
                tx7 tx7Var = (tx7) obj;
                boolean zO0 = tt3.o0(tx7Var.e(), cq8.j);
                int[] iArr = (int[]) this.e;
                if (!zO0) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(tx7Var.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.e)[i2]);
                    sb.append("]");
                }
            } else if (obj == u02.v0) {
                sb.append("[<debug info disabled>]");
            } else if (obj != u02.w0) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public void b() {
        HandlerThread handlerThread;
        synchronized (this.c) {
            try {
                w02.L(this.b > 0);
                int i = this.b - 1;
                this.b = i;
                if (i == 0 && (handlerThread = (HandlerThread) this.e) != null) {
                    handlerThread.quit();
                    this.e = null;
                    this.d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c() {
        int i = this.b * 2;
        this.d = Arrays.copyOf((Object[]) this.d, i);
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = -1;
        }
        rt.A0(0, 0, 14, (int[]) this.e, iArr);
        this.e = iArr;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return a();
            default:
                return super.toString();
        }
    }

    public jn2(c34 c34Var) {
        this.a = (byte) 1;
        this.c = c34Var;
        this.d = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        this.e = iArr;
        this.b = -1;
    }

    public jn2(int i, xf0 xf0Var, zl1 zl1Var, js2 js2Var) {
        this.a = (byte) 3;
        this.c = js2Var;
        this.b = i;
        this.d = xf0Var;
        this.e = zl1Var;
    }
}
