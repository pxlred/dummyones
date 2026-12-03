package defpackage;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t12 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Object f;
    public Object g;
    public Serializable h;

    public t12(AssetManager assetManager, Executor executor, xw6 xw6Var, String str, File file) {
        byte[] bArr;
        this.a = false;
        this.b = executor;
        this.c = xw6Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            switch (i) {
                case 26:
                    bArr = yd5.A;
                    break;
                case 27:
                    bArr = yd5.z;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = yd5.y;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = yd5.x;
        }
        this.d = bArr;
    }

    public void a(y64 y64Var) {
        r81 r81Var = (r81) this.g;
        if (r81Var == null || y64Var != ((y64) this.h) || r81Var.a()) {
            this.h = y64Var;
            r81Var = new r81((cp) this.b, (r02) this.d, (zv2) this.e, ut8.p((b89) this.c, y64Var), (List) this.f, this.a);
        }
        this.g = r81Var;
    }

    public FileInputStream b(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((xw6) this.c).h();
            return null;
        }
    }

    public void c(int i, Serializable serializable) {
        ((Executor) this.b).execute(new s12(this, i, serializable));
    }

    public t12(cp cpVar, r02 r02Var, zv2 zv2Var, b89 b89Var, List list, boolean z) {
        this.b = cpVar;
        this.c = b89Var;
        this.a = z;
        this.d = r02Var;
        this.e = zv2Var;
        this.f = list;
    }
}
