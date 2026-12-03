package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Pair;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hv1 extends Handler {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv1(ib5 ib5Var, Looper looper) {
        super(looper);
        this.c = ib5Var;
        this.b = false;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) throws IOException, kc4 {
        Object objV;
        qu4 qu4Var;
        int iK;
        boolean zW;
        switch (this.a) {
            case 0:
                iv1 iv1Var = (iv1) message.obj;
                try {
                    int i = message.what;
                    if (i == 1) {
                        objV = ((jv1) this.c).k.v((fk2) iv1Var.c);
                    } else {
                        if (i != 2) {
                            throw new RuntimeException();
                        }
                        jv1 jv1Var = (jv1) this.c;
                        qb5 qb5VarU = jv1Var.k.u(jv1Var.l, (ek2) iv1Var.c);
                        synchronized (((jv1) this.c).o) {
                            try {
                                or1 or1Var = ((jv1) this.c).y;
                                if (or1Var != null && (qu4Var = qb5VarU.b) != null) {
                                    SystemClock.elapsedRealtime();
                                    ((cm3) or1Var.Y).c(new qu4(qu4Var.a, qu4Var.b, qu4Var.c, qu4Var.d, qu4Var.e));
                                }
                            } finally {
                            }
                        }
                        objV = qb5VarU;
                    }
                } catch (rb5 e) {
                    iv1 iv1Var2 = (iv1) message.obj;
                    objV = e;
                    if (iv1Var2.b) {
                        int i2 = iv1Var2.d + 1;
                        iv1Var2.d = i2;
                        objV = e;
                        if (i2 <= ((jv1) this.c).i.O(3)) {
                            hs1 hs1Var = e.X;
                            Uri uri = e.Y;
                            Map map = e.Z;
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            SystemClock.elapsedRealtime();
                            qu4 qu4Var2 = new qu4(hs1Var, uri, map, jElapsedRealtime, e.h0);
                            long jP = ((jv1) this.c).i.P(new yy2(qu4Var2, e.getCause() instanceof IOException ? (IOException) e.getCause() : new e71(e.getCause()), iv1Var2.d));
                            objV = e;
                            if (jP != -9223372036854775807L) {
                                synchronized (((jv1) this.c).o) {
                                    or1 or1Var2 = ((jv1) this.c).y;
                                    if (or1Var2 != null) {
                                        ((cm3) or1Var2.Y).c(qu4Var2);
                                    }
                                    synchronized (this) {
                                        try {
                                            if (!this.b) {
                                                sendMessageDelayed(Message.obtain(message), jP);
                                                return;
                                            }
                                            objV = e;
                                        } finally {
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    r55.q0("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    objV = e2;
                }
                ww1 ww1Var = ((jv1) this.c).i;
                long j = iv1Var.a;
                ww1Var.getClass();
                synchronized (this) {
                    try {
                        if (!this.b) {
                            ((jv1) this.c).n.obtainMessage(message.what, Pair.create(iv1Var.c, objV)).sendToTarget();
                        }
                    } finally {
                    }
                }
                return;
            default:
                ib5 ib5Var = (ib5) this.c;
                jb5 jb5Var = ib5Var.e;
                if (this.b) {
                    int i3 = message.what;
                    if (i3 == 2) {
                        ib5Var.b((zg6) message.obj);
                        return;
                    }
                    if (i3 == 8) {
                        jb5Var.b.V0();
                        return;
                    }
                    if (i3 == 9) {
                        int iIntValue = ((Integer) message.obj).intValue();
                        na6 na6Var = jb5Var.n;
                        jb5Var.n = new na6((l78) na6Var.c, (zg6) na6Var.d, (xc5) na6Var.e, (List) na6Var.f, (CharSequence) na6Var.g, iIntValue, na6Var.b, (Bundle) na6Var.h);
                        ib5Var.e();
                        return;
                    }
                    switch (i3) {
                        case DictionaryEntry.READING /* 11 */:
                            ib5Var.a(((Boolean) message.obj).booleanValue());
                            return;
                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                            int iIntValue2 = ((Integer) message.obj).intValue();
                            na6 na6Var2 = jb5Var.n;
                            jb5Var.n = new na6((l78) na6Var2.c, (zg6) na6Var2.d, (xc5) na6Var2.e, (List) na6Var2.f, (CharSequence) na6Var2.g, na6Var2.a, iIntValue2, (Bundle) na6Var2.h);
                            ib5Var.e();
                            return;
                        case 13:
                            if (!jb5Var.l) {
                                jb5Var.b1();
                                return;
                            }
                            na6 na6Var3 = jb5Var.n;
                            zg6 zg6VarX0 = jb5.X0(jb5Var.i.U());
                            oh3 oh3VarA = ((ca5) jb5Var.i.Y).e.a();
                            int iU = -1;
                            if (oh3VarA != null) {
                                try {
                                    iK = oh3VarA.k();
                                } catch (RemoteException | SecurityException e3) {
                                    r55.N("MediaControllerCompat", "Dead object in getRepeatMode.", e3);
                                }
                            } else {
                                iK = -1;
                            }
                            oh3 oh3VarA2 = ((ca5) jb5Var.i.Y).e.a();
                            if (oh3VarA2 != null) {
                                try {
                                    iU = oh3VarA2.U();
                                } catch (RemoteException | SecurityException e4) {
                                    r55.N("MediaControllerCompat", "Dead object in getShuffleMode.", e4);
                                }
                            }
                            jb5Var.n = new na6((l78) na6Var3.c, zg6VarX0, (xc5) na6Var3.e, (List) na6Var3.f, (CharSequence) na6Var3.g, iK, iU, (Bundle) na6Var3.h);
                            oh3 oh3VarA3 = ((ca5) jb5Var.i.Y).e.a();
                            if (oh3VarA3 != null) {
                                try {
                                    zW = oh3VarA3.W();
                                } catch (RemoteException | SecurityException e5) {
                                    r55.N("MediaControllerCompat", "Dead object in isCaptioningEnabled.", e5);
                                }
                            } else {
                                zW = false;
                            }
                            ib5Var.a(zW);
                            ib5Var.d.removeMessages(1);
                            jb5Var.Z0(false, jb5Var.n);
                            return;
                        default:
                            return;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv1(jv1 jv1Var, Looper looper) {
        super(looper);
        this.c = jv1Var;
    }
}
