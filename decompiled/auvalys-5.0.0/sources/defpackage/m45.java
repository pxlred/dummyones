package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.widget.Toast;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m45 extends vt8 implements v13 {
    public byte i0;
    public final /* synthetic */ k35 j0;
    public final /* synthetic */ yc8 k0;
    public final /* synthetic */ fe8 l0;
    public final /* synthetic */ boolean m0;
    public final /* synthetic */ t98 n0;
    public final /* synthetic */ Context o0;
    public final /* synthetic */ fc5 p0;
    public final /* synthetic */ f13 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m45(k35 k35Var, yc8 yc8Var, fe8 fe8Var, boolean z, t98 t98Var, Context context, fc5 fc5Var, f13 f13Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = k35Var;
        this.k0 = yc8Var;
        this.l0 = fe8Var;
        this.m0 = z;
        this.n0 = t98Var;
        this.o0 = context;
        this.p0 = fc5Var;
        this.q0 = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((m45) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new m45(this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
    
        if (r9.a(r0, r1, r14) == r13) goto L33;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objB;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        fe8 fe8Var = this.l0;
        k35 k35Var = this.j0;
        t98 t98Var = this.n0;
        boolean z = this.m0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            lu1 lu1Var = k35Var.b;
            boolean z2 = (z && (t98Var.get(fe8Var) instanceof kl7)) ? false : true;
            this.i0 = (byte) 1;
            objB = lu1Var.b(this.k0, fe8Var, 9000L, z2, this);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            this.q0.a();
            return dj9Var;
        }
        x32.R(obj);
        objB = obj;
        de8 de8Var = (de8) objB;
        if (de8Var instanceof ce8) {
            t98Var.put(fe8Var, kl7.a);
            if (z) {
                Toast.makeText(this.o0, R.string.lyrics_offline, 0).show();
                return dj9Var;
            }
        } else {
            k67 k67VarM = n72.m(this.k0, de8Var);
            t98Var.put(fe8Var, new hl7(de8Var, k67VarM));
            if (z && k67VarM != null) {
                c67 c67Var = k67VarM.b;
                c67Var.getClass();
                if (c67Var != c67.k0) {
                    String str = this.p0.a;
                    str.getClass();
                    this.i0 = (byte) 2;
                }
            }
        }
        return dj9Var;
    }
}
