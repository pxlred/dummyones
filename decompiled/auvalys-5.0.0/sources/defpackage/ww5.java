package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ww5 implements Handler.Callback, ServiceConnection {
    public final Context X;
    public final Handler Y;
    public final HashMap Z = new HashMap();
    public HashSet h0 = new HashSet();

    public ww5(Context context) {
        this.X = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.Y = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(vw5 vw5Var) {
        boolean z;
        ArrayDeque arrayDeque = vw5Var.d;
        ComponentName componentName = vw5Var.a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + arrayDeque.size() + " queued tasks");
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (vw5Var.b) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.X;
            boolean zBindService = context.bindService(component, this, 33);
            vw5Var.b = zBindService;
            if (zBindService) {
                vw5Var.e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z = vw5Var.b;
        }
        if (!z || vw5Var.c == null) {
            b(vw5Var);
            return;
        }
        while (true) {
            tw5 tw5Var = (tw5) arrayDeque.peek();
            if (tw5Var == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + tw5Var);
                }
                tw5Var.a(vw5Var.c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(vw5Var);
    }

    public final void b(vw5 vw5Var) {
        ComponentName componentName = vw5Var.a;
        ArrayDeque arrayDeque = vw5Var.d;
        Handler handler = this.Y;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = vw5Var.e;
        int i2 = i + 1;
        vw5Var.e = i2;
        if (i2 <= 6) {
            int i3 = (1 << i) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i3 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i3);
            return;
        }
        Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + vw5Var.e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i = message.what;
        xh3 xh3Var = null;
        if (i == 0) {
            tw5 tw5Var = (tw5) message.obj;
            String string = Settings.Secure.getString(this.X.getContentResolver(), "enabled_notification_listeners");
            synchronized (xw5.c) {
                if (string != null) {
                    try {
                        if (!string.equals(xw5.d)) {
                            String[] strArrSplit = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(strArrSplit.length);
                            for (String str : strArrSplit) {
                                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                if (componentNameUnflattenFromString != null) {
                                    hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                }
                            }
                            xw5.e = hashSet2;
                            xw5.d = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = xw5.e;
            }
            if (!hashSet.equals(this.h0)) {
                this.h0 = hashSet;
                List<ResolveInfo> listQueryIntentServices = this.X.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    ComponentName componentName2 = (ComponentName) it.next();
                    if (!this.Z.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.Z.put(componentName2, new vw5(componentName2));
                    }
                }
                Iterator it2 = this.Z.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        vw5 vw5Var = (vw5) entry.getValue();
                        if (vw5Var.b) {
                            this.X.unbindService(this);
                            vw5Var.b = false;
                        }
                        vw5Var.c = null;
                        it2.remove();
                    }
                }
            }
            for (vw5 vw5Var2 : this.Z.values()) {
                vw5Var2.d.add(tw5Var);
                a(vw5Var2);
            }
        } else if (i == 1) {
            uw5 uw5Var = (uw5) message.obj;
            ComponentName componentName3 = uw5Var.a;
            IBinder iBinder = uw5Var.b;
            vw5 vw5Var3 = (vw5) this.Z.get(componentName3);
            if (vw5Var3 != null) {
                int i2 = wh3.g;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(xh3.e);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof xh3)) {
                        vh3 vh3Var = new vh3();
                        vh3Var.g = iBinder;
                        xh3Var = vh3Var;
                    } else {
                        xh3Var = (xh3) iInterfaceQueryLocalInterface;
                    }
                }
                vw5Var3.c = xh3Var;
                vw5Var3.e = 0;
                a(vw5Var3);
                return true;
            }
        } else if (i == 2) {
            vw5 vw5Var4 = (vw5) this.Z.get((ComponentName) message.obj);
            if (vw5Var4 != null) {
                if (vw5Var4.b) {
                    this.X.unbindService(this);
                    vw5Var4.b = false;
                }
                vw5Var4.c = null;
                return true;
            }
        } else {
            if (i != 3) {
                return false;
            }
            vw5 vw5Var5 = (vw5) this.Z.get((ComponentName) message.obj);
            if (vw5Var5 != null) {
                a(vw5Var5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.Y.obtainMessage(1, new uw5(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.Y.obtainMessage(2, componentName).sendToTarget();
    }
}
