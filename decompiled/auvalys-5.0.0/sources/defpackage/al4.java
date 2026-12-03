package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class al4 implements Handler.Callback {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ al4(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Exception {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                mu2 mu2Var = (mu2) obj;
                cl4 cl4Var = (cl4) mu2Var.f;
                cl4Var.getClass();
                Iterator it = ((CopyOnWriteArraySet) mu2Var.g).iterator();
                while (it.hasNext()) {
                    dl4 dl4Var = (dl4) it.next();
                    if (!dl4Var.d && dl4Var.c) {
                        wq2 wq2VarD = dl4Var.b.d();
                        dl4Var.b = new as0((byte) 2);
                        dl4Var.c = false;
                        cl4Var.g(dl4Var.a, wq2VarD);
                    }
                    dx8 dx8Var = (dx8) mu2Var.e;
                    dx8Var.getClass();
                    if (dx8Var.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 1:
                ya4 ya4Var = (ya4) obj;
                if (message.what == 1) {
                    ya4Var.I();
                }
                return true;
            case 2:
                ib5 ib5Var = (ib5) obj;
                if (message.what == 1) {
                    jb5 jb5Var = ib5Var.e;
                    jb5Var.Z0(false, jb5Var.n);
                }
                return true;
            case 3:
                go0 go0Var = (go0) obj;
                int i = message.what;
                if (i == 1) {
                    ((dq8) go0Var.h).a();
                } else if (i == 2) {
                    ((eq8) go0Var.i).a();
                } else if (i == 3) {
                    ((fq8) go0Var.j).a();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    ((gq8) go0Var.k).a();
                }
                return true;
            default:
                ce9 ce9Var = (ce9) obj;
                if (!ce9Var.D || message.what == 4) {
                    try {
                        int i2 = message.what;
                        if (i2 == 1) {
                            ArrayList arrayList = ce9Var.k;
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                ((jx7) arrayList.get(i3)).start();
                            }
                        } else if (i2 == 2) {
                            ce9Var.n.add((fn7) message.obj);
                            if (!ce9Var.x) {
                                ce9Var.j.h(3);
                                ce9Var.x = true;
                            }
                        } else if (i2 == 3) {
                            ce9Var.a();
                        } else {
                            if (i2 != 4) {
                                return false;
                            }
                            ce9Var.b(message.arg1, (gm2) message.obj);
                        }
                    } catch (gm2 e) {
                        ce9Var.b(2, e);
                    } catch (RuntimeException e2) {
                        ce9Var.b(2, gm2.d(e2));
                    }
                }
                return true;
        }
    }
}
