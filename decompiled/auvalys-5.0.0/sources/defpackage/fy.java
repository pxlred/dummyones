package defpackage;

import android.media.MediaCodec;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fy extends Handler {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy(Looper looper, aj0 aj0Var) {
        super(looper);
        this.a = (byte) 5;
        this.b = aj0Var;
    }

    private final void a(Message message) {
        sd5 sd5Var;
        qd5 qd5Var;
        fy fyVar;
        qd5 qd5Var2;
        if (message.what == 1) {
            synchronized (((qd5) this.b).b) {
                sd5Var = (sd5) ((WeakReference) ((qd5) this.b).d).get();
                qd5Var = (qd5) this.b;
                fyVar = (fy) qd5Var.e;
            }
            if (sd5Var != null) {
                synchronized (sd5Var.d) {
                    qd5Var2 = sd5Var.l;
                }
                if (qd5Var != qd5Var2 || fyVar == null) {
                    return;
                }
                sd5Var.c((te5) message.obj);
                ((qd5) this.b).a(sd5Var, fyVar);
                sd5Var.c(null);
            }
        }
    }

    public void b(Runnable runnable) {
        if (Thread.currentThread() == getLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) throws MediaCodec.CryptoException {
        r24 r24Var;
        Set set;
        byte b = 3;
        gy gyVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                hy hyVar = (hy) this.b;
                int i = message.what;
                if (i == 1) {
                    gy gyVar2 = (gy) message.obj;
                    try {
                        hyVar.X.queueInputBuffer(gyVar2.a, 0, gyVar2.b, gyVar2.d, gyVar2.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = hyVar.h0;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                    gyVar = gyVar2;
                } else if (i == 2) {
                    gy gyVar3 = (gy) message.obj;
                    int i2 = gyVar3.a;
                    MediaCodec.CryptoInfo cryptoInfo = gyVar3.c;
                    long j = gyVar3.d;
                    int i3 = gyVar3.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            hyVar.X.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (hy.l0) {
                                hyVar.X.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e2) {
                        AtomicReference atomicReference2 = hyVar.h0;
                        while (!atomicReference2.compareAndSet(null, e2) && atomicReference2.get() == null) {
                        }
                    }
                    gyVar = gyVar3;
                } else if (i == 3) {
                    hyVar.i0.e();
                } else if (i != 4) {
                    AtomicReference atomicReference3 = hyVar.h0;
                    IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                    while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
                    }
                } else {
                    try {
                        hyVar.X.setParameters((Bundle) message.obj);
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = hyVar.h0;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                if (gyVar != null) {
                    ArrayDeque arrayDeque = hy.k0;
                    synchronized (arrayDeque) {
                        arrayDeque.add(gyVar);
                    }
                    return;
                }
                return;
            case 1:
                Pair pair = (Pair) message.obj;
                Object obj = pair.first;
                Object obj2 = pair.second;
                int i4 = message.what;
                if (i4 == 1) {
                    jv1 jv1Var = (jv1) this.b;
                    xd5 xd5Var = jv1Var.c;
                    if (obj == jv1Var.z) {
                        if (jv1Var.p == 2 || jv1Var.j()) {
                            jv1Var.z = null;
                            if (obj2 instanceof Exception) {
                                xd5Var.z((Exception) obj2, false);
                                return;
                            }
                            try {
                                jv1Var.b.A(((qb5) obj2).a);
                                xd5Var.Z = null;
                                HashSet hashSet = (HashSet) xd5Var.Y;
                                fm3 fm3VarK = fm3.k(hashSet);
                                hashSet.clear();
                                xt2 xt2VarListIterator = fm3VarK.listIterator(0);
                                while (xt2VarListIterator.hasNext()) {
                                    jv1 jv1Var2 = (jv1) xt2VarListIterator.next();
                                    if (jv1Var2.m()) {
                                        jv1Var2.i(true);
                                    }
                                }
                                return;
                            } catch (Exception e4) {
                                xd5Var.z(e4, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                if (i4 != 2) {
                    return;
                }
                jv1 jv1Var3 = (jv1) this.b;
                if (obj == jv1Var3.x && jv1Var3.j()) {
                    jv1Var3.x = null;
                    synchronized (jv1Var3.o) {
                        or1 or1Var = jv1Var3.y;
                        or1Var.getClass();
                        r24Var = new r24(b);
                        ((cm3) or1Var.Y).f();
                        jv1Var3.y = null;
                    }
                    if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                        jv1Var3.l((Throwable) obj2, false);
                        return;
                    }
                    try {
                        byte[] bArrZ = jv1Var3.b.z(jv1Var3.v, ((qb5) obj2).a);
                        if (jv1Var3.w != null && bArrZ != null && bArrZ.length != 0) {
                            jv1Var3.w = bArrZ;
                        }
                        jv1Var3.p = (byte) 4;
                        zk1 zk1Var = jv1Var3.h;
                        synchronized (zk1Var.X) {
                            set = zk1Var.Z;
                        }
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((ea2) it.next()).a(r24Var);
                        }
                        return;
                    } catch (Exception e5) {
                        e = e5;
                        jv1Var3.l(e, true);
                        return;
                    } catch (NoSuchMethodError e6) {
                        e = e6;
                        jv1Var3.l(e, true);
                        return;
                    }
                }
                return;
            case 2:
                byte[] bArr = (byte[]) message.obj;
                if (bArr == null) {
                    return;
                }
                ArrayList arrayList = ((nv1) this.b).m;
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj3 = arrayList.get(i5);
                    i5++;
                    jv1 jv1Var4 = (jv1) obj3;
                    jv1Var4.o();
                    if (Arrays.equals(jv1Var4.v, bArr)) {
                        if (message.what == 2 && jv1Var4.p == 4) {
                            String str = ao9.a;
                            jv1Var4.i(false);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 3:
                oc5 oc5Var = (oc5) this.b;
                if (oc5Var == null) {
                    removeCallbacksAndMessages(null);
                    return;
                }
                cj4 cj4Var = oc5Var.Y;
                Bundle data = message.getData();
                switch (message.what) {
                    case 3:
                        Bundle bundleK = ao9.k(data.getBundle("data_options"));
                        ((oc5) cj4Var.X).k0.b(new x85(cj4Var, new cj4(message.replyTo), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), bundleK));
                        return;
                    case 4:
                        ((oc5) cj4Var.X).k0.b(new s85(cj4Var, new cj4(message.replyTo), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), (byte) 1));
                        return;
                    case 5:
                        String string = data.getString("data_media_item_id");
                        ch7 ch7Var = (ch7) data.getParcelable("data_result_receiver");
                        cj4 cj4Var2 = new cj4(message.replyTo);
                        cj4Var.getClass();
                        if (TextUtils.isEmpty(string) || ch7Var == null) {
                            return;
                        }
                        ((oc5) cj4Var.X).k0.b(new s85(cj4Var, cj4Var2, string, ch7Var, (byte) 2));
                        return;
                    case 6:
                        Bundle bundleK2 = ao9.k(data.getBundle("data_root_hints"));
                        ((oc5) cj4Var.X).k0.b(new w85(cj4Var, new cj4(message.replyTo), data.getInt("data_calling_uid"), data.getString("data_package_name"), data.getInt("data_calling_pid"), bundleK2));
                        return;
                    case 7:
                        ((oc5) cj4Var.X).k0.b(new m23(cj4Var, new cj4(message.replyTo), z, (byte) 5));
                        return;
                    case 8:
                        Bundle bundleK3 = ao9.k(data.getBundle("data_search_extras"));
                        String string2 = data.getString("data_search_query");
                        ch7 ch7Var2 = (ch7) data.getParcelable("data_result_receiver");
                        cj4 cj4Var3 = new cj4(message.replyTo);
                        cj4Var.getClass();
                        if (TextUtils.isEmpty(string2) || ch7Var2 == null) {
                            return;
                        }
                        ((oc5) cj4Var.X).k0.b(new x85(cj4Var, cj4Var3, string2, bundleK3, ch7Var2, (byte) 0));
                        return;
                    case 9:
                        Bundle bundleK4 = ao9.k(data.getBundle("data_custom_action_extras"));
                        String string3 = data.getString("data_custom_action");
                        ch7 ch7Var3 = (ch7) data.getParcelable("data_result_receiver");
                        cj4 cj4Var4 = new cj4(message.replyTo);
                        cj4Var.getClass();
                        if (TextUtils.isEmpty(string3) || ch7Var3 == null) {
                            return;
                        }
                        ((oc5) cj4Var.X).k0.b(new x85(cj4Var, cj4Var4, string3, bundleK4, ch7Var3, (byte) 1));
                        return;
                    default:
                        r55.p0("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                        return;
                }
            case 4:
                a(message);
                return;
            default:
                md5 md5Var = (md5) message.obj;
                aj0 aj0Var = (aj0) this.b;
                if (aj0Var.I0(md5Var)) {
                    ld5 ld5Var = md5Var.d;
                    ld5Var.getClass();
                    ld5Var.b();
                    aj0Var.k1(md5Var);
                    return;
                }
                return;
        }
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message message, long j) {
        switch (this.a) {
            case 3:
                Bundle data = message.getData();
                ClassLoader classLoader = n85.class.getClassLoader();
                classLoader.getClass();
                data.setClassLoader(classLoader);
                data.putInt("data_calling_uid", Binder.getCallingUid());
                int callingPid = Binder.getCallingPid();
                if (callingPid > 0) {
                    data.putInt("data_calling_pid", callingPid);
                } else if (!data.containsKey("data_calling_pid")) {
                    data.putInt("data_calling_pid", -1);
                }
                break;
        }
        return super.sendMessageAtTime(message, j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fy(Object obj, Looper looper, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fy(Looper looper) {
        super(looper);
        this.a = (byte) 3;
    }
}
