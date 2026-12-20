.class Lcom/app/framework/fake/frameworks/VirtualServiceManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/IBinder$DeathRecipient;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getService()Landroid/os/IInterface;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/app/framework/fake/frameworks/VirtualServiceManager;

.field final synthetic val$serviceRef:Landroid/os/IInterface;


# direct methods
.method public constructor <init>(Lcom/app/framework/fake/frameworks/VirtualServiceManager;Landroid/os/IInterface;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager$1;->this$0:Lcom/app/framework/fake/frameworks/VirtualServiceManager;

    iput-object p2, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager$1;->val$serviceRef:Landroid/os/IInterface;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public binderDied()V
    .locals 2

    :try_start_0
    iget-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager$1;->val$serviceRef:Landroid/os/IInterface;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager$1;->val$serviceRef:Landroid/os/IInterface;

    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {v0, p0, v1}, Landroid/os/IBinder;->unlinkToDeath(Landroid/os/IBinder$DeathRecipient;I)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    iget-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager$1;->this$0:Lcom/app/framework/fake/frameworks/VirtualServiceManager;

    invoke-virtual {v0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/app/framework/fake/frameworks/VirtualServiceManager$1;->this$0:Lcom/app/framework/fake/frameworks/VirtualServiceManager;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->OooO00o(Lcom/app/framework/fake/frameworks/VirtualServiceManager;Landroid/os/IInterface;)V

    invoke-virtual {v0}, Lcom/app/framework/fake/frameworks/VirtualServiceManager;->getServiceName()Ljava/lang/String;

    return-void
.end method
