package defpackage;

import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b62 extends vt8 implements h13 {
    public byte i0;
    public final /* synthetic */ bq j0;
    public final /* synthetic */ File k0;
    public final /* synthetic */ m62 l0;
    public final /* synthetic */ long m0;
    public final /* synthetic */ long n0;
    public final /* synthetic */ String o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b62(bq bqVar, File file, m62 m62Var, long j, long j2, String str, ek1 ek1Var) {
        super(1, ek1Var);
        this.j0 = bqVar;
        this.k0 = file;
        this.l0 = m62Var;
        this.m0 = j;
        this.n0 = j2;
        this.o0 = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        long j = this.n0;
        String str = this.o0;
        return new b62(this.j0, this.k0, this.l0, this.m0, j, str, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0086, code lost:
    
        if (r1.e(r2, r23) != r8) goto L21;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        byte b = this.i0;
        String str = this.o0;
        File file = this.k0;
        bq bqVar = this.j0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            l52 l52VarP = bqVar.a().p();
            String absolutePath = file.getAbsolutePath();
            Long l = new Long(this.n0);
            m62 m62Var = this.l0;
            long j = this.m0;
            m62 m62VarA = m62.a(m62Var, "DONE", j, j, null, 0L, null, l, absolutePath, null, 561);
            this.i0 = (byte) 1;
            if (l52VarP.f(m62VarA, this) != jm1Var) {
            }
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
        } else {
            if (b != 2) {
                if (b == 3) {
                    x32.R(obj);
                    return dj9.a;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            l52 l52VarP2 = bqVar.a().p();
            List listY = r55.Y(str);
            this.i0 = (byte) 3;
        }
        vb8 vb8VarA = bqVar.a().A();
        String absolutePath2 = file.getAbsolutePath();
        this.i0 = (byte) 2;
        if (vb8VarA.i(str, absolutePath2, this) != jm1Var) {
            l52 l52VarP22 = bqVar.a().p();
            List listY2 = r55.Y(str);
            this.i0 = (byte) 3;
        }
        return jm1Var;
    }
}
