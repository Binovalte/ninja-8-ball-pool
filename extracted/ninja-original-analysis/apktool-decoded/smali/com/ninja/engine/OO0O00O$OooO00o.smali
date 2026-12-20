.class public Lcom/ninja/engine/OO0O00O$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OO0O00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# static fields
.field public static OooO00o:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static OooO0O0:Ljava/lang/reflect/Method;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(Landroid/location/LocationManager;Ljava/lang/String;Lcom/ninja/engine/Oo0OoOO;Lcom/ninja/engine/OO0O;Landroid/os/Looper;)Z
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BanUncheckedReflection"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    :try_start_0
    sget-object v4, Lcom/ninja/engine/OO0O00O$OooO00o;->OooO00o:Ljava/lang/Class;

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    const-string v4, "android.location.LocationRequest"

    .line 10
    .line 11
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    sput-object v4, Lcom/ninja/engine/OO0O00O$OooO00o;->OooO00o:Ljava/lang/Class;

    .line 16
    .line 17
    :cond_0
    sget-object v4, Lcom/ninja/engine/OO0O00O$OooO00o;->OooO0O0:Ljava/lang/reflect/Method;

    .line 18
    .line 19
    if-nez v4, :cond_1

    .line 20
    .line 21
    const-class v4, Landroid/location/LocationManager;

    .line 22
    .line 23
    const-string v5, "requestLocationUpdates"

    .line 24
    .line 25
    new-array v6, v1, [Ljava/lang/Class;

    .line 26
    .line 27
    sget-object v7, Lcom/ninja/engine/OO0O00O$OooO00o;->OooO00o:Ljava/lang/Class;

    .line 28
    .line 29
    aput-object v7, v6, v2

    .line 30
    .line 31
    const-class v7, Landroid/location/LocationListener;

    .line 32
    .line 33
    aput-object v7, v6, v3

    .line 34
    .line 35
    const-class v7, Landroid/os/Looper;

    .line 36
    .line 37
    aput-object v7, v6, v0

    .line 38
    .line 39
    invoke-virtual {v4, v5, v6}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    sput-object v4, Lcom/ninja/engine/OO0O00O$OooO00o;->OooO0O0:Ljava/lang/reflect/Method;

    .line 44
    .line 45
    invoke-virtual {v4, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 46
    .line 47
    .line 48
    :cond_1
    invoke-virtual {p2, p1}, Lcom/ninja/engine/Oo0OoOO;->OooO(Ljava/lang/String;)Landroid/location/LocationRequest;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    sget-object p2, Lcom/ninja/engine/OO0O00O$OooO00o;->OooO0O0:Ljava/lang/reflect/Method;

    .line 55
    .line 56
    new-array v1, v1, [Ljava/lang/Object;

    .line 57
    .line 58
    aput-object p1, v1, v2

    .line 59
    .line 60
    aput-object p3, v1, v3

    .line 61
    .line 62
    aput-object p4, v1, v0

    .line 63
    .line 64
    invoke-virtual {p2, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    .line 66
    .line 67
    return v3

    .line 68
    :catch_0
    :cond_2
    return v2
.end method

.method public static OooO0O0(Landroid/location/LocationManager;Ljava/lang/String;Lcom/ninja/engine/Oo0OoOO;Lcom/ninja/engine/OO0O00O$OooOOO0;)Z
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BanUncheckedReflection"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/fm;
        anyOf = {
            "android.permission.ACCESS_COARSE_LOCATION",
            "android.permission.ACCESS_FINE_LOCATION"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    :try_start_0
    sget-object v4, Lcom/ninja/engine/OO0O00O$OooO00o;->OooO00o:Ljava/lang/Class;

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    const-string v4, "android.location.LocationRequest"

    .line 10
    .line 11
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    sput-object v4, Lcom/ninja/engine/OO0O00O$OooO00o;->OooO00o:Ljava/lang/Class;

    .line 16
    .line 17
    :cond_0
    sget-object v4, Lcom/ninja/engine/OO0O00O$OooO00o;->OooO0O0:Ljava/lang/reflect/Method;

    .line 18
    .line 19
    if-nez v4, :cond_1

    .line 20
    .line 21
    const-class v4, Landroid/location/LocationManager;

    .line 22
    .line 23
    const-string v5, "requestLocationUpdates"

    .line 24
    .line 25
    new-array v6, v1, [Ljava/lang/Class;

    .line 26
    .line 27
    sget-object v7, Lcom/ninja/engine/OO0O00O$OooO00o;->OooO00o:Ljava/lang/Class;

    .line 28
    .line 29
    aput-object v7, v6, v2

    .line 30
    .line 31
    const-class v7, Landroid/location/LocationListener;

    .line 32
    .line 33
    aput-object v7, v6, v3

    .line 34
    .line 35
    const-class v7, Landroid/os/Looper;

    .line 36
    .line 37
    aput-object v7, v6, v0

    .line 38
    .line 39
    invoke-virtual {v4, v5, v6}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    sput-object v4, Lcom/ninja/engine/OO0O00O$OooO00o;->OooO0O0:Ljava/lang/reflect/Method;

    .line 44
    .line 45
    invoke-virtual {v4, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 46
    .line 47
    .line 48
    :cond_1
    invoke-virtual {p2, p1}, Lcom/ninja/engine/Oo0OoOO;->OooO(Ljava/lang/String;)Landroid/location/LocationRequest;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    sget-object p2, Lcom/ninja/engine/OO0O00O;->OooO0oo:Ljava/util/WeakHashMap;

    .line 55
    .line 56
    monitor-enter p2
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    :try_start_1
    sget-object v4, Lcom/ninja/engine/OO0O00O$OooO00o;->OooO0O0:Ljava/lang/reflect/Method;

    .line 58
    .line 59
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    new-array v1, v1, [Ljava/lang/Object;

    .line 64
    .line 65
    aput-object p1, v1, v2

    .line 66
    .line 67
    aput-object p3, v1, v3

    .line 68
    .line 69
    aput-object v5, v1, v0

    .line 70
    .line 71
    invoke-virtual {v4, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    invoke-static {p0, p3}, Lcom/ninja/engine/OO0O00O;->OooOOo0(Landroid/location/LocationManager;Lcom/ninja/engine/OO0O00O$OooOOO0;)V

    .line 75
    .line 76
    .line 77
    monitor-exit p2

    .line 78
    return v3

    .line 79
    :catchall_0
    move-exception p0

    .line 80
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    :try_start_2
    throw p0
    :try_end_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 82
    :catch_0
    :cond_2
    return v2
.end method
