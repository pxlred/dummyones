package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yf3 extends uy8 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yf3(byte b, Object obj, Object obj2, String str) {
        super(str, true);
        this.e = b;
        this.f = obj;
        this.g = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.uy8
    public final long a() {
        int i;
        long jA;
        mg3[] mg3VarArr;
        switch (this.e) {
            case 0:
                fg3 fg3Var = (fg3) this.f;
                fg3Var.X.a(fg3Var, (mz7) ((ad7) this.g).X);
                return -1L;
            case 1:
                try {
                    ((fg3) this.f).X.b((mg3) this.g);
                } catch (IOException e) {
                    ce6 ce6Var = ce6.a;
                    ce6 ce6Var2 = ce6.a;
                    String str = "Http2Connection.Listener failure for " + ((fg3) this.f).Z;
                    ce6Var2.getClass();
                    ce6.i(4, str, e);
                    try {
                        ((mg3) this.g).c(2, e);
                    } catch (IOException unused) {
                    }
                }
                return -1L;
            default:
                w8 w8Var = (w8) this.f;
                mz7 mz7Var = (mz7) this.g;
                ad7 ad7Var = new ad7();
                fg3 fg3Var2 = (fg3) w8Var.Z;
                synchronized (fg3Var2.B0) {
                    synchronized (fg3Var2) {
                        try {
                            mz7 mz7Var2 = fg3Var2.v0;
                            mz7 mz7Var3 = new mz7();
                            mz7Var2.getClass();
                            Object[] objArr = 0;
                            for (int i2 = 0; i2 < 10; i2++) {
                                if (((1 << i2) & mz7Var2.a) != 0) {
                                    mz7Var3.b(i2, mz7Var2.b[i2]);
                                }
                            }
                            for (int i3 = 0; i3 < 10; i3++) {
                                if (((1 << i3) & mz7Var.a) != 0) {
                                    mz7Var3.b(i3, mz7Var.b[i3]);
                                }
                            }
                            ad7Var.X = mz7Var3;
                            jA = mz7Var3.a() - mz7Var2.a();
                            mg3VarArr = (jA == 0 || fg3Var2.Y.isEmpty()) ? null : (mg3[]) fg3Var2.Y.values().toArray(new mg3[0]);
                            mz7 mz7Var4 = (mz7) ad7Var.X;
                            mz7Var4.getClass();
                            fg3Var2.v0 = mz7Var4;
                            fg3Var2.n0.c(new yf3(objArr == true ? 1 : 0, fg3Var2, ad7Var, fg3Var2.Z + " onSettings"), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        fg3Var2.B0.d((mz7) ad7Var.X);
                    } catch (IOException e2) {
                        fg3Var2.d(2, 2, e2);
                    }
                }
                if (mg3VarArr != null) {
                    for (mg3 mg3Var : mg3VarArr) {
                        synchronized (mg3Var) {
                            mg3Var.f += jA;
                            if (jA > 0) {
                                mg3Var.notifyAll();
                            }
                        }
                    }
                }
                return -1L;
        }
    }
}
