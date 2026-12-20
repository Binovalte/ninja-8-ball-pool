package com.ninja.engine;

import android.net.TrafficStats;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.net.DatagramSocket;
import java.net.Socket;
import java.net.SocketException;

/* JADX INFO: loaded from: classes.dex */
public final class BA {

    @InterfaceC1300am(24)
    public static class OooO00o {
        public static void OooO00o(DatagramSocket datagramSocket) throws SocketException {
            TrafficStats.tagDatagramSocket(datagramSocket);
        }

        public static void OooO0O0(DatagramSocket datagramSocket) throws SocketException {
            TrafficStats.untagDatagramSocket(datagramSocket);
        }
    }

    @Deprecated
    public static void OooO(Socket socket) throws SocketException {
        TrafficStats.untagSocket(socket);
    }

    @Deprecated
    public static void OooO00o() {
        TrafficStats.clearThreadStatsTag();
    }

    @Deprecated
    public static int OooO0O0() {
        return TrafficStats.getThreadStatsTag();
    }

    @Deprecated
    public static void OooO0OO(int i) {
        TrafficStats.incrementOperationCount(i);
    }

    @Deprecated
    public static void OooO0Oo(int i, int i2) {
        TrafficStats.incrementOperationCount(i, i2);
    }

    public static void OooO0o(@InterfaceC1485da DatagramSocket datagramSocket) throws SocketException {
        if (Build.VERSION.SDK_INT >= 24) {
            OooO00o.OooO00o(datagramSocket);
            return;
        }
        ParcelFileDescriptor parcelFileDescriptorFromDatagramSocket = ParcelFileDescriptor.fromDatagramSocket(datagramSocket);
        TrafficStats.tagSocket(new C3420oO0oOoOo(datagramSocket, parcelFileDescriptorFromDatagramSocket.getFileDescriptor()));
        parcelFileDescriptorFromDatagramSocket.detachFd();
    }

    @Deprecated
    public static void OooO0o0(int i) {
        TrafficStats.setThreadStatsTag(i);
    }

    @Deprecated
    public static void OooO0oO(Socket socket) throws SocketException {
        TrafficStats.tagSocket(socket);
    }

    public static void OooO0oo(@InterfaceC1485da DatagramSocket datagramSocket) throws SocketException {
        if (Build.VERSION.SDK_INT >= 24) {
            OooO00o.OooO0O0(datagramSocket);
            return;
        }
        ParcelFileDescriptor parcelFileDescriptorFromDatagramSocket = ParcelFileDescriptor.fromDatagramSocket(datagramSocket);
        TrafficStats.untagSocket(new C3420oO0oOoOo(datagramSocket, parcelFileDescriptorFromDatagramSocket.getFileDescriptor()));
        parcelFileDescriptorFromDatagramSocket.detachFd();
    }
}
