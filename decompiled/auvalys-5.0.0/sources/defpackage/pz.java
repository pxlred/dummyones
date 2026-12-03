package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pz {
    public boolean a;
    public boolean b;
    public boolean c;

    public qz a() {
        if (this.a || !(this.b || this.c)) {
            return new qz(this);
        }
        qi0.p("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }
}
