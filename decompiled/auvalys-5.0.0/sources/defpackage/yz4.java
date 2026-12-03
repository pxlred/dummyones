package defpackage;

import android.content.Context;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yz4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public yz4(Context context, Looper looper, zw8 zw8Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.d = new ya4(context.getApplicationContext());
                this.e = zw8Var.a(looper, null);
                this.f = zw8Var.a(Looper.getMainLooper(), null);
                break;
            default:
                this.d = new ka4((Object) context.getApplicationContext(), (byte) 26);
                this.e = zw8Var.a(looper, null);
                this.f = zw8Var.a(Looper.getMainLooper(), null);
                break;
        }
    }

    public void a(boolean z, boolean z2) {
        dx8 dx8Var = (dx8) this.e;
        if (z && z2) {
            dx8Var.f(new mw9((byte) 0, this, z, z2));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        dx8 dx8Var2 = (dx8) this.f;
        dx8Var2.a.postDelayed(new vl5((Object) this, (Object) atomicBoolean, (byte) 27), 1000L);
        dx8Var.f(new nw9(this, atomicBoolean, z, z2, (byte) 0));
    }

    public void b(boolean z, boolean z2) {
        dx8 dx8Var = (dx8) this.e;
        byte b = 1;
        if (z && z2) {
            dx8Var.f(new mw9(b, this, z, z2));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        dx8 dx8Var2 = (dx8) this.f;
        dx8Var2.a.postDelayed(new vl5((Object) this, (Object) atomicBoolean, (byte) 29), 1000L);
        dx8Var.f(new nw9(this, atomicBoolean, z, z2, (byte) 1));
    }

    public void c(boolean z) {
        switch (this.a) {
            case 1:
                if (this.c != z) {
                    this.c = z;
                    if (this.b) {
                        a(true, z);
                        break;
                    }
                }
                break;
            default:
                if (this.c != z) {
                    this.c = z;
                    if (this.b) {
                        b(true, z);
                        break;
                    }
                }
                break;
        }
    }

    public yz4(ArrayList arrayList, ya yaVar, boolean z, ArrayList arrayList2, boolean z2) {
        this.a = (byte) 0;
        this.d = arrayList;
        this.f = yaVar;
        this.b = z;
        this.e = arrayList2;
        this.c = z2;
    }
}
