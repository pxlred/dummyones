package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ys implements xs, at {
    public final float X;
    public final boolean Y;
    public final zs Z;
    public final float h0;

    public ys(float f, boolean z, zs zsVar) {
        this.X = f;
        this.Y = z;
        this.Z = zsVar;
        this.h0 = f;
    }

    @Override // defpackage.xs, defpackage.at
    public final float a() {
        return this.h0;
    }

    @Override // defpackage.xs
    public final void d(r02 r02Var, int i, int[] iArr, y64 y64Var, int[] iArr2) {
        int i2;
        if (iArr.length == 0) {
            return;
        }
        int iM0 = r02Var.M0(this.X);
        boolean z = this.Y && y64Var == y64.Y;
        if (z) {
            int length = iArr.length;
            int i3 = 0;
            int iMin = 0;
            int i4 = 0;
            while (i3 < length) {
                int iMax = Math.max(0, i - iArr[i3]);
                iArr2[i4] = iMax;
                iMin = Math.min(iM0, iMax);
                i = iArr2[i4] - iMin;
                i3++;
                i4++;
            }
            i2 = i + iMin;
        } else {
            int length2 = iArr.length;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (i5 < length2) {
                int i9 = iArr[i5];
                int iMin2 = Math.min(i6, i - i9);
                iArr2[i8] = iMin2;
                int iMin3 = Math.min(iM0, (i - iMin2) - i9);
                int i10 = iArr2[i8] + i9 + iMin3;
                i5++;
                i7 = iMin3;
                i6 = i10;
                i8++;
            }
            i2 = i - (i6 - i7);
        }
        zs zsVar = this.Z;
        if (zsVar == null || i2 <= 0) {
            return;
        }
        int iD = zsVar.d(i2, y64Var);
        if (z) {
            iD -= i2;
        }
        if (iD != 0) {
            int length3 = iArr2.length;
            for (int i11 = 0; i11 < length3; i11++) {
                iArr2[i11] = iArr2[i11] + iD;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ys)) {
            return false;
        }
        ys ysVar = (ys) obj;
        return d72.b(this.X, ysVar.X) && this.Y == ysVar.Y && tt3.o0(this.Z, ysVar.Z);
    }

    public final int hashCode() {
        int iD = u06.d(Float.hashCode(this.X) * 31, 31, this.Y);
        zs zsVar = this.Z;
        return iD + (zsVar == null ? 0 : zsVar.hashCode());
    }

    @Override // defpackage.at
    public final void i(r02 r02Var, int i, int[] iArr, int[] iArr2) {
        d(r02Var, i, iArr, y64.X, iArr2);
    }

    public final String toString() {
        return (this.Y ? "" : "Absolute") + "Arrangement#spacedAligned(" + d72.c(this.X) + ", " + this.Z + ")";
    }
}
