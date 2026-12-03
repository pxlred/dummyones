package defpackage;

import android.util.Log;
import androidx.camera.camera2.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.camera2.compat.quirk.UseTorchAsFlashQuirk;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mr1 implements b07 {
    public final ir1 X;
    public final kr1 Y;
    public final nr1 Z;
    public final byte h0;

    /* JADX WARN: Multi-variable type inference failed */
    public mr1(ir1 ir1Var, kr1 kr1Var, nr1 nr1Var, int i) {
        this.X = ir1Var;
        this.Y = kr1Var;
        this.Z = nr1Var;
        this.h0 = i;
    }

    @Override // defpackage.a07
    public final Object get() {
        ir1 ir1Var = this.X;
        nr1 nr1Var = this.Z;
        kr1 kr1Var = this.Y;
        byte b = this.h0;
        switch (b) {
            case 0:
                nl9 nl9Var = (nl9) nr1Var.b.get();
                rm9 rm9Var = (rm9) kr1Var.k.get();
                if (nr1Var.c.get() == null) {
                    return new rl9(nl9Var, rm9Var, (ul9) nr1Var.l.get(), nr1Var.j, nr1Var.i, nr1Var.h);
                }
                df5.b();
                return null;
            case 1:
                ll9 ll9Var = nr1Var.a;
                sq0 sq0Var = (sq0) kr1Var.C.get();
                ll9Var.getClass();
                sq0Var.getClass();
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "Prepared UseCaseCameraContext (Deferred)");
                }
                return new nl9(new kl9(ll9Var, (byte) 0), sq0Var, ll9Var.b, new kl9(ll9Var, (byte) 1));
            case 2:
                nr1Var.a.getClass();
                return null;
            case 3:
                return new xz1(nr1Var.k, (rm9) kr1Var.k.get());
            case 4:
                return new am9(nr1Var.h, nr1Var.e, (nl9) nr1Var.b.get(), nr1Var.j, (rm9) kr1Var.k.get(), (es0) ir1Var.a.f);
            case 5:
                b07 b07Var = nr1Var.f;
                b07 b07Var2 = nr1Var.g;
                b07Var.getClass();
                b07Var2.getClass();
                if (du0.c) {
                    Object obj = b07Var2.get();
                    obj.getClass();
                    return (au0) obj;
                }
                Object obj2 = b07Var.get();
                obj2.getClass();
                return (au0) obj2;
            case 6:
                vt0 vt0Var = (vt0) nr1Var.d.get();
                or2 or2Var = (or2) kr1Var.r.get();
                jc9 jc9Var = (jc9) kr1Var.q.get();
                st9 st9Var = (st9) kr1Var.v.get();
                rm9 rm9Var2 = (rm9) kr1Var.k.get();
                gb1 gb1Var = (gb1) kr1Var.m.get();
                lq0 lq0Var = (lq0) kr1Var.j.get();
                zn0 zn0VarA = kr1Var.c.a();
                rt3 rt3Var = (rt3) kr1Var.w.get();
                lq0Var.getClass();
                rt3Var.getClass();
                return new cu0(vt0Var, or2Var, jc9Var, st9Var, rm9Var2, gb1Var, lq0Var.a().a(UseTorchAsFlashQuirk.class) ? new tc7(lq0Var, zn0VarA, rt3Var) : js5.o0, (sp0) kr1Var.f.get(), nr1Var.e, (nl9) nr1Var.b.get(), (uz4) kr1Var.n.get());
            case 7:
                sp0 sp0Var = (sp0) kr1Var.f.get();
                nl9 nl9Var2 = (nl9) nr1Var.b.get();
                i6a i6aVar = (i6a) kr1Var.g.get();
                rm9 rm9Var3 = (rm9) kr1Var.k.get();
                kr1Var.a();
                sp0Var.getClass();
                nl9Var2.getClass();
                i6aVar.getClass();
                rm9Var3.getClass();
                vt0 vt0Var2 = new vt0();
                kp0 kp0Var = lp0.i;
                lp0 lp0Var = sp0Var.b;
                kp0Var.getClass();
                kp0.c(lp0Var);
                return vt0Var2;
            case 8:
                return new fm9((nl9) nr1Var.b.get(), kr1Var.a());
            case 9:
                return new du0((sp0) kr1Var.f.get(), nr1Var.f, (rm9) kr1Var.k.get(), (jc9) kr1Var.q.get());
            case DictionaryEntry.BASE_FORM /* 10 */:
                rm9 rm9Var4 = (rm9) kr1Var.k.get();
                tp0 tp0Var = (tp0) ir1Var.a.c;
                kz7.P(tp0Var);
                lq0 lq0Var2 = (lq0) kr1Var.j.get();
                lq0Var2.getClass();
                h57 h57VarA = lq0Var2.a();
                return new qm9(rm9Var4, tp0Var, (h57VarA.a(ConfigureSurfaceToSecondarySessionFailQuirk.class) || h57VarA.a(PreviewOrientationIncorrectQuirk.class) || h57VarA.a(TextureViewIsClosedQuirk.class)) ? new yq3((byte) 26) : js5.j0, (ny7) nr1Var.i.get());
            case DictionaryEntry.READING /* 11 */:
                return nr1Var.a.c;
            default:
                throw new AssertionError((int) b);
        }
    }
}
