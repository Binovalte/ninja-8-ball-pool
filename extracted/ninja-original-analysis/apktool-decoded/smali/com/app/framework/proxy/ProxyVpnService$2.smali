.class Lcom/app/framework/proxy/ProxyVpnService$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/proxy/ProxyVpnService;->startNetworkHandling()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/app/framework/proxy/ProxyVpnService;


# direct methods
.method public constructor <init>(Lcom/app/framework/proxy/ProxyVpnService;)V
    .locals 0

    iput-object p1, p0, Lcom/app/framework/proxy/ProxyVpnService$2;->this$0:Lcom/app/framework/proxy/ProxyVpnService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    :cond_0
    :goto_0
    :try_start_0
    iget-object v0, p0, Lcom/app/framework/proxy/ProxyVpnService$2;->this$0:Lcom/app/framework/proxy/ProxyVpnService;

    invoke-static {v0}, Lcom/app/framework/proxy/ProxyVpnService;->OooO00o(Lcom/app/framework/proxy/ProxyVpnService;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {v0}, Lcom/app/framework/proxy/ProxyVpnService;->OooO0O0(Lcom/app/framework/proxy/ProxyVpnService;)Landroid/os/ParcelFileDescriptor;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v0

    if-nez v0, :cond_1

    const-wide/16 v0, 0x2710

    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    iget-object v0, p0, Lcom/app/framework/proxy/ProxyVpnService$2;->this$0:Lcom/app/framework/proxy/ProxyVpnService;

    invoke-static {v0}, Lcom/app/framework/proxy/ProxyVpnService;->OooO0O0(Lcom/app/framework/proxy/ProxyVpnService;)Landroid/os/ParcelFileDescriptor;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    if-eqz v0, :cond_0

    :try_start_1
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->getFd()I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    :try_start_2
    iget-object v0, p0, Lcom/app/framework/proxy/ProxyVpnService$2;->this$0:Lcom/app/framework/proxy/ProxyVpnService;

    invoke-static {v0}, Lcom/app/framework/proxy/ProxyVpnService;->OooO0OO(Lcom/app/framework/proxy/ProxyVpnService;)V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_2

    :catch_1
    move-exception v0

    goto :goto_1

    :catch_2
    move-exception v0

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_1
    :goto_2
    return-void
.end method
