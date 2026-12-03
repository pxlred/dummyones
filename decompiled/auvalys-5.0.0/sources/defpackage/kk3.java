package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kk3 implements mk3 {
    public final /* synthetic */ byte X = 0;
    public final ByteBuffer Y;
    public final int Z;

    public kk3(int i, ByteBuffer byteBuffer) {
        this.Z = i;
        this.Y = byteBuffer;
    }

    @Override // defpackage.ik3
    public final int b0() {
        switch (this.X) {
            case 0:
                return 1;
            default:
                return 2;
        }
    }

    @Override // defpackage.ik3
    public final ByteBuffer c() {
        switch (this.X) {
        }
        return this.Y;
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        switch (this.X) {
        }
        return null;
    }

    @Override // defpackage.ik3
    public final int l() {
        switch (this.X) {
        }
        return this.Z;
    }

    public kk3(ByteBuffer byteBuffer, int i) {
        this.Y = byteBuffer;
        this.Z = i;
    }
}
