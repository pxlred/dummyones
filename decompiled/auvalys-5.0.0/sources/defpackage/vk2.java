package defpackage;

import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vk2 implements bl4, ab5, re5, pf5, ui1 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ vk2(int i, mh6 mh6Var, mh6 mh6Var2) {
        this.X = (byte) 0;
        this.Y = i;
        this.Z = mh6Var;
        this.h0 = mh6Var2;
    }

    @Override // defpackage.re5
    public void a(md5 md5Var) throws IOException {
        se5 se5Var = (se5) this.Z;
        pb5 pb5Var = (pb5) this.h0;
        if (TextUtils.isEmpty(pb5Var.X)) {
            r55.p0("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        tk4 tk4VarN = se5Var.g.n(md5Var, fm3.n(lc4.j(pb5Var)));
        tk4VarN.a(new m23(tk4VarN, new yy2(se5Var, md5Var, this.Y), (byte) 0), z22.X);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // defpackage.ui1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void accept(Object obj) {
        uy7 uy7Var;
        tc5 tc5Var = (tc5) this.Z;
        md5 md5Var = (md5) this.h0;
        try {
            uy7Var = (uy7) ((tk4) obj).get();
            w02.F("SessionResult must not be null", uy7Var);
        } catch (InterruptedException e) {
            e = e;
            r55.q0("MediaSessionStub", "Session operation failed", e);
            uy7Var = new uy7(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            r55.q0("MediaSessionStub", "Session operation cancelled", e2);
            uy7Var = new uy7(1);
        } catch (ExecutionException e3) {
            e = e3;
            r55.q0("MediaSessionStub", "Session operation failed", e);
            uy7Var = new uy7(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        rf5.O0(tc5Var, md5Var, this.Y, uy7Var);
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        mh6 mh6Var = (mh6) this.Z;
        mh6 mh6Var2 = (mh6) this.h0;
        lh6 lh6Var = (lh6) obj;
        int i = this.Y;
        lh6Var.c(i);
        lh6Var.D(i, mh6Var, mh6Var2);
    }

    @Override // defpackage.ab5
    public void d(ph3 ph3Var, int i) {
        byte b = this.X;
        Object obj = this.h0;
        int i2 = this.Y;
        db5 db5Var = (db5) this.Z;
        switch (b) {
            case 1:
                List list = (List) obj;
                mb5 mb5Var = db5Var.c;
                cm3 cm3VarJ = fm3.j();
                for (int i3 = 0; i3 < list.size(); i3++) {
                    cm3VarJ.c(((fc5) list.get(i3)).c(db5Var.g1(), true));
                }
                ph3Var.X(mb5Var, i, i2, new tg0(cm3VarJ.f()));
                break;
            default:
                fc5 fc5Var = (fc5) obj;
                int iG1 = db5Var.g1();
                mb5 mb5Var2 = db5Var.c;
                if (iG1 >= 2) {
                    ph3Var.D0(mb5Var2, i, i2, fc5Var.c(db5Var.g1(), true));
                    break;
                } else {
                    ph3Var.D(mb5Var2, i, i2 + 1, fc5Var.c(db5Var.g1(), true));
                    ph3Var.N(mb5Var2, i, i2);
                    break;
                }
        }
    }

    @Override // defpackage.pf5
    public Object i(tc5 tc5Var, md5 md5Var, int i) {
        return tc5Var.q(md5Var, (String) this.Z, this.Y, (hc5) this.h0);
    }

    public /* synthetic */ vk2(Object obj, int i, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = i;
        this.h0 = obj2;
    }

    public /* synthetic */ vk2(Object obj, Object obj2, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = i;
    }

    public /* synthetic */ vk2(String str, int i, int i2, hc5 hc5Var) {
        this.X = (byte) 5;
        this.Z = str;
        this.Y = i2;
        this.h0 = hc5Var;
    }
}
