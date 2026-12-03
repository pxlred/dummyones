package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.os.Build;
import java.util.LinkedHashSet;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yy extends AudioDeviceCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yy(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ao) obj).n();
                break;
            default:
                audioDeviceInfoArr.getClass();
                x36 x36Var = (x36) obj;
                x36Var.b();
                if (x36Var.a) {
                    x36Var.a = false;
                    break;
                } else if (((Boolean) ((aj0) x36Var.b).T0(dg6.D)).booleanValue()) {
                    for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                        if (audioDeviceInfo.isSink()) {
                            Integer[] numArr = {8, 7};
                            LinkedHashSet linkedHashSet = new LinkedHashSet(r65.g0(2));
                            for (int i = 0; i < 2; i++) {
                                linkedHashSet.add(numArr[i]);
                            }
                            int i2 = Build.VERSION.SDK_INT;
                            if (i2 >= 31) {
                                linkedHashSet.add(26);
                                linkedHashSet.add(27);
                            }
                            if (i2 >= 33) {
                                linkedHashSet.add(30);
                            }
                            if (linkedHashSet.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                                el2 el2Var = (el2) ((eg6) x36Var.c).a();
                                if (el2Var.i() == 3 && !el2Var.s() && el2Var.O0() > 0) {
                                    el2Var.V(true);
                                    break;
                                }
                            }
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ao aoVar = (ao) obj;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) aoVar.j;
                String str = ao9.a;
                int length = audioDeviceInfoArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (Objects.equals(audioDeviceInfoArr[i], audioDeviceInfo)) {
                            aoVar.j = null;
                        } else {
                            i++;
                        }
                    }
                }
                aoVar.n();
                break;
            default:
                audioDeviceInfoArr.getClass();
                ((x36) obj).b();
                break;
        }
    }
}
