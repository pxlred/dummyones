package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.HashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fn8 extends fk1 {
    public AuvalysDatabase h0;
    public LocalDate i0;
    public ZoneId j0;
    public HashSet k0;
    public ad7 l0;
    public ad7 m0;
    public LocalDate n0;
    public boolean o0;
    public int p0;
    public /* synthetic */ Object q0;
    public final /* synthetic */ s57 r0;
    public int s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn8(s57 s57Var, fk1 fk1Var) {
        super(fk1Var);
        this.r0 = s57Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        this.q0 = obj;
        this.s0 |= Integer.MIN_VALUE;
        return this.r0.t(null, null, this);
    }
}
