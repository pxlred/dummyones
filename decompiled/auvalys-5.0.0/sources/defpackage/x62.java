package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x62 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public boolean j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ Context l0;
    public final /* synthetic */ bq m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x62(Context context, bq bqVar, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = context;
        this.m0 = bqVar;
        this.k0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((x62) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        bq bqVar = this.m0;
        Context context = this.l0;
        String str = this.k0;
        switch (b) {
            case 0:
                return new x62(context, bqVar, str, ek1Var);
            default:
                return new x62(str, context, bqVar, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        t77 t77Var;
        Boolean bool;
        boolean z = true;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    cy5 cy5Var = cy5.a;
                    Context context = this.l0;
                    bq bqVar = this.m0;
                    String str = this.k0;
                    this.j0 = true;
                    if (cy5.f(context, bqVar, str, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            default:
                jm1 jm1Var2 = jm1.X;
                boolean z3 = this.j0;
                try {
                    if (!z3) {
                        x32.R(obj);
                        cy5 cy5Var2 = cy5.a;
                        String strE = cy5.e(this.k0);
                        File file = new File(cy5.b(this.l0), cy5.d(strE));
                        String str2 = this.k0;
                        String strConcat = ((rp8.R(str2, "googleusercontent.com", false) || rp8.R(str2, "ggpht.com", false)) && !strE.equals(this.k0)) ? strE.concat("=w544-h544-l90-rj") : this.k0;
                        cy5.b(this.l0).mkdirs();
                        File file2 = new File(file.getPath() + ".tmp");
                        bq bqVar2 = this.m0;
                        sy5 sy5Var = cy5.c;
                        if (sy5Var == null) {
                            ry5 ry5VarA = bqVar2.c.a();
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            ry5VarA.c(10L, timeUnit);
                            ry5VarA.d(15L, timeUnit);
                            sy5Var = new sy5(ry5VarA);
                            cy5.c = sy5Var;
                        }
                        r81 r81Var = new r81((byte) 14);
                        r81Var.P(strConcat);
                        r81Var.t();
                        kg7 kg7VarE = new e77(sy5Var, r81Var.m(), false).e();
                        try {
                            if (kg7VarE.j() && (t77Var = kg7VarE.k0) != null && t77Var.l() <= 3145728) {
                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                try {
                                    InputStream inputStreamD = t77Var.d();
                                    byte[] bArr = new byte[32768];
                                    long j = 0;
                                    while (true) {
                                        int i = inputStreamD.read(bArr);
                                        if (i >= 0) {
                                            j += i;
                                            if (j > 3145728) {
                                                fileOutputStream.close();
                                                file2.delete();
                                                bool = Boolean.FALSE;
                                                fileOutputStream.close();
                                            } else {
                                                fileOutputStream.write(bArr, 0, i);
                                            }
                                        } else {
                                            fileOutputStream.close();
                                            if (j == 0) {
                                                file2.delete();
                                                bool = Boolean.FALSE;
                                            } else {
                                                kg7VarE.close();
                                                if (!file2.renameTo(file)) {
                                                    kp2.v0(file2, file, 4);
                                                    file2.delete();
                                                }
                                                cy5 cy5Var3 = cy5.a;
                                                Context context2 = this.l0;
                                                this.j0 = true;
                                                if (cy5Var3.g(context2, this) == jm1Var2) {
                                                    return jm1Var2;
                                                }
                                            }
                                        }
                                    }
                                } finally {
                                }
                            } else {
                                bool = Boolean.FALSE;
                            }
                            kg7VarE.close();
                            return bool;
                        } finally {
                        }
                    } else {
                        if (!z3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                } catch (Exception e) {
                    Log.d("AuvalysCovers", "keeping cover failed: " + e.getMessage());
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x62(String str, Context context, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = str;
        this.l0 = context;
        this.m0 = bqVar;
    }
}
