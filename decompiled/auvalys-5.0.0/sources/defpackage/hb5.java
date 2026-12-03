package defpackage;

import android.graphics.Bitmap;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hb5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ hb5(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.j0 = obj4;
        this.Y = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        byte b = this.X;
        Object obj = this.j0;
        Object obj2 = this.i0;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                jb5 jb5Var = (jb5) obj4;
                List list = (List) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (((AtomicInteger) obj3).incrementAndGet() == list.size() && !jb5Var.k && (((ca5) jb5Var.i.Y).a.getFlags() & 4) != 0) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        tk4 tk4Var = (tk4) arrayList.get(i);
                        if (tk4Var != null) {
                            try {
                                bitmap = (Bitmap) w22.u(tk4Var);
                            } catch (CancellationException | ExecutionException e) {
                                r55.K("MCImplLegacy", "Failed to get bitmap", e);
                            }
                        } else {
                            bitmap = null;
                        }
                        jb5Var.i.Q(lc4.i((fc5) list.get(i), bitmap), this.Y + i);
                    }
                    break;
                }
                break;
            default:
                Pair pair = (Pair) obj3;
                ((eg5) obj4).Y.h.T(((Integer) pair.first).intValue(), (tf5) pair.second, (qu4) obj2, (uc5) obj, this.Y);
                break;
        }
    }
}
