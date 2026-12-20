.class public Lcom/app/framework/proxy/ProxyContentProvider;
.super Landroid/content/ContentProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/proxy/ProxyContentProvider$P49;,
        Lcom/app/framework/proxy/ProxyContentProvider$P48;,
        Lcom/app/framework/proxy/ProxyContentProvider$P47;,
        Lcom/app/framework/proxy/ProxyContentProvider$P46;,
        Lcom/app/framework/proxy/ProxyContentProvider$P45;,
        Lcom/app/framework/proxy/ProxyContentProvider$P44;,
        Lcom/app/framework/proxy/ProxyContentProvider$P43;,
        Lcom/app/framework/proxy/ProxyContentProvider$P42;,
        Lcom/app/framework/proxy/ProxyContentProvider$P41;,
        Lcom/app/framework/proxy/ProxyContentProvider$P40;,
        Lcom/app/framework/proxy/ProxyContentProvider$P39;,
        Lcom/app/framework/proxy/ProxyContentProvider$P38;,
        Lcom/app/framework/proxy/ProxyContentProvider$P37;,
        Lcom/app/framework/proxy/ProxyContentProvider$P36;,
        Lcom/app/framework/proxy/ProxyContentProvider$P35;,
        Lcom/app/framework/proxy/ProxyContentProvider$P34;,
        Lcom/app/framework/proxy/ProxyContentProvider$P33;,
        Lcom/app/framework/proxy/ProxyContentProvider$P32;,
        Lcom/app/framework/proxy/ProxyContentProvider$P31;,
        Lcom/app/framework/proxy/ProxyContentProvider$P30;,
        Lcom/app/framework/proxy/ProxyContentProvider$P29;,
        Lcom/app/framework/proxy/ProxyContentProvider$P28;,
        Lcom/app/framework/proxy/ProxyContentProvider$P27;,
        Lcom/app/framework/proxy/ProxyContentProvider$P26;,
        Lcom/app/framework/proxy/ProxyContentProvider$P25;,
        Lcom/app/framework/proxy/ProxyContentProvider$P24;,
        Lcom/app/framework/proxy/ProxyContentProvider$P23;,
        Lcom/app/framework/proxy/ProxyContentProvider$P22;,
        Lcom/app/framework/proxy/ProxyContentProvider$P21;,
        Lcom/app/framework/proxy/ProxyContentProvider$P20;,
        Lcom/app/framework/proxy/ProxyContentProvider$P19;,
        Lcom/app/framework/proxy/ProxyContentProvider$P18;,
        Lcom/app/framework/proxy/ProxyContentProvider$P17;,
        Lcom/app/framework/proxy/ProxyContentProvider$P16;,
        Lcom/app/framework/proxy/ProxyContentProvider$P15;,
        Lcom/app/framework/proxy/ProxyContentProvider$P14;,
        Lcom/app/framework/proxy/ProxyContentProvider$P13;,
        Lcom/app/framework/proxy/ProxyContentProvider$P12;,
        Lcom/app/framework/proxy/ProxyContentProvider$P11;,
        Lcom/app/framework/proxy/ProxyContentProvider$P10;,
        Lcom/app/framework/proxy/ProxyContentProvider$P9;,
        Lcom/app/framework/proxy/ProxyContentProvider$P8;,
        Lcom/app/framework/proxy/ProxyContentProvider$P7;,
        Lcom/app/framework/proxy/ProxyContentProvider$P6;,
        Lcom/app/framework/proxy/ProxyContentProvider$P5;,
        Lcom/app/framework/proxy/ProxyContentProvider$P4;,
        Lcom/app/framework/proxy/ProxyContentProvider$P3;,
        Lcom/app/framework/proxy/ProxyContentProvider$P2;,
        Lcom/app/framework/proxy/ProxyContentProvider$P1;,
        Lcom/app/framework/proxy/ProxyContentProvider$P0;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/content/ContentProvider;-><init>()V

    return-void
.end method


# virtual methods
.method public call(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    const-string v0, "_Black_|_init_process_"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-class p1, Lcom/app/framework/entity/AppConfig;

    invoke-virtual {p1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object p1

    invoke-virtual {p3, p1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    const-string p1, "BlackBox_client_config"

    invoke-virtual {p3, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/app/framework/entity/AppConfig;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/app/framework/app/BActivityThread;->initProcess(Lcom/app/framework/entity/AppConfig;)V

    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->currentActivityThread()Lcom/app/framework/app/BActivityThread;

    move-result-object p2

    const-string p3, "_Black_|_client_"

    invoke-static {p1, p3, p2}, Lcom/app/framework/utils/compat/BundleCompat;->putBinder(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/IBinder;)V

    return-object p1

    :cond_0
    invoke-super {p0, p1, p2, p3}, Landroid/content/ContentProvider;->call(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object p1

    return-object p1
.end method

.method public delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # [Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    const/4 p1, 0x0

    return p1
.end method

.method public getType(Landroid/net/Uri;)Ljava/lang/String;
    .locals 0
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;
    .locals 0
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/content/ContentValues;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onCreate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
    .locals 0
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # [Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/content/ContentValues;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # [Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    const/4 p1, 0x0

    return p1
.end method
