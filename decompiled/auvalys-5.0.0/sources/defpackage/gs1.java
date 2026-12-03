package defpackage;

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gs1 {
    public Uri a;
    public long b;
    public byte c;
    public byte[] d;
    public Map e;
    public long f;
    public long g;
    public String h;
    public byte i;

    public final hs1 a() {
        w02.F("The uri must be set.", this.a);
        return new hs1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }
}
