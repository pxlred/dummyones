package defpackage;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ConcurrentModificationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qi0 implements gn2, zs, bl4, d43, kv6, et0, qk3, ay0, e52 {
    public static final qi0 Y = new qi0((byte) 0);
    public static final qi0 Z = new qi0((byte) 1);
    public static final qi0 h0 = new qi0((byte) 2);
    public final /* synthetic */ byte X;

    public /* synthetic */ qi0(eq eqVar) {
        this.X = (byte) 23;
    }

    public static /* synthetic */ void i() {
        throw new ConcurrentModificationException();
    }

    public static void j(int i) {
        throw new fj9(u06.k(i, "An unknown field for index "));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void k(int i, int i2, String str) {
        throw new IllegalArgumentException((str + i + ((char) i2)).toString());
    }

    public static /* synthetic */ void l(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void m(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void n(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void o(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException((str + obj + obj2 + obj3).toString());
    }

    public static /* synthetic */ void p(String str) {
        throw new IllegalStateException(str);
    }

    @Override // defpackage.d43, defpackage.yq9
    public void a(vq9 vq9Var) {
        r55.N("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", vq9Var);
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        long jQ;
        cj4 cj4Var;
        il2 il2Var;
        ty1 ty1Var;
        switch (this.X) {
            case 9:
                qu1 qu1Var = (qu1) obj;
                uu1 uu1Var = qu1Var.b;
                if (qu1Var == uu1Var.l && uu1Var.p != null) {
                    su1 su1Var = uu1Var.r;
                    int i = su1Var.b;
                    if (i != -1) {
                        long j = ((xz) su1Var.e).f / i;
                        w00 w00Var = uu1Var.v;
                        w00Var.getClass();
                        jQ = ao9.Q(w00Var.a.getSampleRate(), j);
                    } else {
                        jQ = -9223372036854775807L;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - uu1Var.Y;
                    cj4 cj4Var2 = uu1Var.p;
                    int i2 = ((xz) uu1Var.r.e).f;
                    long jZ = ao9.Z(jQ);
                    yq3 yq3Var = ((c95) cj4Var2.X).M1;
                    Handler handler = (Handler) yq3Var.Y;
                    if (handler != null) {
                        handler.post(new e00(yq3Var, i2, jZ, jElapsedRealtime));
                        return;
                    }
                    return;
                }
                return;
            case DictionaryEntry.BASE_FORM /* 10 */:
                qu1 qu1Var2 = (qu1) obj;
                qu1Var2.getClass();
                uu1.e0.getAndDecrement();
                cj4 cj4Var3 = qu1Var2.b.p;
                if (cj4Var3 != null) {
                    xz xzVar = qu1Var2.a;
                    j00 j00Var = new j00(xzVar.a, xzVar.b);
                    yq3 yq3Var2 = ((c95) cj4Var3.X).M1;
                    Handler handler2 = (Handler) yq3Var2.Y;
                    if (handler2 != null) {
                        handler2.post(new e00(yq3Var2, (Object) j00Var, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
            case DictionaryEntry.READING /* 11 */:
                qu1 qu1Var3 = (qu1) obj;
                uu1 uu1Var2 = qu1Var3.b;
                if (qu1Var3 == uu1Var2.l && (cj4Var = uu1Var2.p) != null && uu1Var2.Q && (il2Var = ((c95) cj4Var.X).N0) != null) {
                    il2Var.a();
                    return;
                }
                return;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                qu1 qu1Var4 = (qu1) obj;
                uu1 uu1Var3 = qu1Var4.b;
                if (qu1Var4 == uu1Var3.l && uu1Var3.O) {
                    uu1Var3.P = true;
                    return;
                }
                return;
            default:
                cj4 cj4Var4 = ((pu1) obj).a.p;
                if (cj4Var4 != null) {
                    c95 c95Var = (c95) cj4Var4.X;
                    synchronized (c95Var.X) {
                        ty1Var = c95Var.v0;
                    }
                    if (ty1Var != null) {
                        synchronized (ty1Var.c) {
                            ty1Var.f.getClass();
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // defpackage.e52
    public double c(double d) {
        switch (this.X) {
            case 26:
                double d2 = d < 0.0d ? -d : d;
                return Math.copySign(d2 >= 0.0031308049535603718d ? (Math.pow(d2, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d2 / 0.07739938080495357d, d);
            case 27:
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
            case 28:
                float[] fArr = l91.a;
                return l91.b(l91.c, d);
            default:
                float[] fArr2 = l91.a;
                return l91.a(l91.c, d);
        }
    }

    @Override // defpackage.zs
    public int d(int i, y64 y64Var) {
        switch (this.X) {
            case 6:
                return Math.round((1.0f + (y64Var == y64.X ? -1.0f : 1.0f)) * (i / 2.0f));
            default:
                return Math.round((1.0f + 0.0f) * ((i + 0) / 2.0f));
        }
    }

    @Override // defpackage.kv6
    public void e(nt8 nt8Var) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(nt8Var.b.getWidth(), nt8Var.b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        nt8Var.a(surface, a32.a(), new pr0(surface, surfaceTexture, (byte) 0));
    }

    @Override // defpackage.gn2
    public dn2[] f() {
        switch (this.X) {
            case 3:
                return new dn2[]{new p3()};
            case 4:
                return new dn2[]{new r3()};
            default:
                return new dn2[]{new ta()};
        }
    }

    @Override // defpackage.qk3
    public void g(rk3 rk3Var) {
        try {
            nk3 nk3VarC = rk3Var.c();
            StringBuilder sb = new StringBuilder("OnImageAvailableListener: mCurrentRequest ID = null, image.isNull = ");
            sb.append(nk3VarC == null);
            o32.z("CaptureNode", sb.toString());
            if (nk3VarC != null) {
                kl8.h();
                o32.e0("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + nk3VarC);
                nk3VarC.close();
            }
        } catch (IllegalStateException unused) {
        }
    }

    public /* synthetic */ qi0(byte b) {
        this.X = b;
    }

    @Override // defpackage.et0
    public void cancel() {
    }
}
