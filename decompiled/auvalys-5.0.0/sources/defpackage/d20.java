package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d20 extends sg7 implements v13 {
    public ArrayList Z;
    public boolean h0;
    public /* synthetic */ Object i0;
    public final /* synthetic */ String j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ short m0;
    public final /* synthetic */ xd5 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d20(String str, String str2, String str3, int i, xd5 xd5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = str;
        this.k0 = str2;
        this.l0 = str3;
        this.m0 = i;
        this.n0 = xd5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((d20) o((ek1) obj2, (kx7) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        d20 d20Var = new d20(this.j0, this.k0, this.l0, this.m0, this.n0, ek1Var);
        d20Var.i0 = obj;
        return d20Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws IOException {
        Long lY;
        kx7 kx7Var = (kx7) this.i0;
        boolean z = this.h0;
        short s = this.m0;
        if (z) {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ArrayList arrayList = this.Z;
            x32.R(obj);
            if (arrayList.size() >= s && (lY = st3.y("_rid", (Map) i81.R0(arrayList))) != null) {
            }
            return dj9.a;
        }
        x32.R(obj);
        lY = null;
        String strI = lY != null ? um2.i("rowid > ", lY.longValue()) : null;
        String str = this.j0;
        String strQ0 = i81.Q0(rt.J0(new String[]{strI, str != null ? u06.n("(", str, ")") : null}), " AND ", null, null, null, 62);
        String strConcat = strQ0.length() == 0 ? "" : " WHERE ".concat(strQ0);
        StringBuilder sbO = um2.o("SELECT rowid AS \"_rid\", ", this.k0, " FROM \"", this.l0, "\"");
        sbO.append(strConcat);
        sbO.append(" ORDER BY rowid LIMIT ");
        sbO.append((int) s);
        ArrayList arrayListA = ((ij) this.n0.Y).a(sbO.toString(), ge2.X);
        if (!arrayListA.isEmpty()) {
            this.i0 = kx7Var;
            this.Z = arrayListA;
            this.h0 = true;
            kx7Var.b(this, arrayListA);
            return jm1.X;
        }
        return dj9.a;
    }
}
