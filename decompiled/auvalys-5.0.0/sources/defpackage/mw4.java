package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mw4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ AuvalysDatabase l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw4(AuvalysDatabase auvalysDatabase, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = auvalysDatabase;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        List list = (List) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((mw4) o(ek1Var, list)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                mw4 mw4Var = new mw4(this.l0, ek1Var, (byte) 0);
                mw4Var.k0 = obj;
                return mw4Var;
            default:
                mw4 mw4Var2 = new mw4(this.l0, ek1Var, (byte) 1);
                mw4Var2.k0 = obj;
                return mw4Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        AuvalysDatabase auvalysDatabase = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                List list = (List) this.k0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    vb8 vb8VarA = auvalysDatabase.A();
                    this.k0 = null;
                    this.j0 = true;
                    Object objD = vb8VarA.d(list, this);
                    if (objD == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                List list2 = (List) this.k0;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    vb8 vb8VarA2 = auvalysDatabase.A();
                    this.k0 = null;
                    this.j0 = true;
                    vb8VarA2.getClass();
                    StringBuilder sb = new StringBuilder();
                    sb.append("SELECT id FROM song WHERE id IN (");
                    String strQ = fo0.q(list2, sb, ") AND (likedAt IS NOT NULL OR totalPlayMs > 0 OR playCount > 0 OR id IN (SELECT songId FROM playlist_song) OR id IN (SELECT songId FROM play_event))");
                    Object objV = sd0.V(this, new z5(strQ, list2, (byte) 16), vb8VarA2.a, true, false);
                    if (objV == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
        }
        return jm1Var;
    }
}
