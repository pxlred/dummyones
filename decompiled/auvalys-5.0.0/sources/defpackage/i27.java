package defpackage;

import ai.onnxruntime.R;
import com.auvalys.music.playback.PlaybackService;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i27 extends vt8 implements v13 {
    public boolean i0;
    public final /* synthetic */ j27 j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ int l0;
    public final /* synthetic */ z17 m0;
    public final /* synthetic */ boolean n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i27(j27 j27Var, String str, int i, z17 z17Var, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = j27Var;
        this.k0 = str;
        this.l0 = i;
        this.m0 = z17Var;
        this.n0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((i27) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new i27(this.j0, this.k0, this.l0, this.m0, this.n0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object obj2;
        wc5 wc5Var;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        boolean z = this.i0;
        if (!z) {
            x32.R(obj);
            j27 j27Var = this.j0;
            String str = this.k0;
            this.i0 = true;
            obj = j27Var.n(str, this);
            if (obj == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        b27 b27Var = (b27) obj;
        int i = this.l0;
        j27 j27Var2 = this.j0;
        if (i == j27Var2.i) {
            int i2 = 0;
            this.m0.c = false;
            el2 el2Var = (el2) j27Var2.d.a();
            if (b27Var == null) {
                if (this.n0) {
                    sj8 sj8Var = yf6.a;
                    String string = this.j0.a.getString(R.string.playback_msg_radio_failed);
                    string.getClass();
                    yf6.e.i(string);
                }
                this.j0.h = null;
                return dj9Var;
            }
            fc5 fc5VarA = el2Var.a();
            if (tt3.o0(fc5VarA != null ? fc5VarA.a : null, this.k0)) {
                z17 z17Var = this.m0;
                z17Var.e = b27Var.b;
                z17Var.f = b27Var.c;
                j27 j27Var3 = this.j0;
                ArrayList arrayList = b27Var.a;
                String str2 = this.k0;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    if (!tt3.o0(((oc9) obj3).a, str2)) {
                        arrayList2.add(obj3);
                    }
                }
                ArrayList arrayListV = j27Var3.v(arrayList2, this.n0);
                int iM0 = el2Var.m0();
                int i4 = iM0 + 1;
                if (el2Var.O0() > i4) {
                    el2Var.Q(i4, el2Var.O0());
                }
                ArrayList arrayList3 = new ArrayList(j81.r0(arrayListV, 10));
                int size2 = arrayListV.size();
                while (i2 < size2) {
                    Object obj4 = arrayListV.get(i2);
                    i2++;
                    arrayList3.add(n72.f0(n72.b0((oc9) obj4), "queue_origin", "added"));
                }
                u02.s0 = new gr3(iM0);
                try {
                    el2Var.u0(arrayList3);
                    u02.s0 = null;
                    if (this.n0 || this.j0.k == null) {
                        j27 j27Var4 = this.j0;
                        PlaybackService playbackService = j27Var4.a;
                        fc5 fc5VarA2 = el2Var.a();
                        if (fc5VarA2 == null || (wc5Var = fc5VarA2.d) == null || (obj2 = wc5Var.a) == null) {
                            obj2 = "";
                        }
                        j27Var4.k = playbackService.getString(R.string.playback_radio_title, obj2);
                        vc5 vc5Var = new vc5();
                        vc5Var.a = this.j0.k;
                        el2Var.k0(new wc5(vc5Var));
                    }
                    this.j0.r();
                    return dj9Var;
                } catch (Throwable th) {
                    u02.s0 = null;
                    throw th;
                }
            }
        }
        return dj9Var;
    }
}
