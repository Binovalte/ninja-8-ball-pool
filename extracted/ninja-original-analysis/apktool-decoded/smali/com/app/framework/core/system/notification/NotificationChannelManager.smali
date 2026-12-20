.class public Lcom/app/framework/core/system/notification/NotificationChannelManager;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static APP_CHANNEL:Landroid/app/NotificationChannel;

.field private static final sManager:Lcom/app/framework/core/system/notification/NotificationChannelManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/app/framework/core/system/notification/NotificationChannelManager;

    invoke-direct {v0}, Lcom/app/framework/core/system/notification/NotificationChannelManager;-><init>()V

    sput-object v0, Lcom/app/framework/core/system/notification/NotificationChannelManager;->sManager:Lcom/app/framework/core/system/notification/NotificationChannelManager;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    invoke-direct {p0}, Lcom/app/framework/core/system/notification/NotificationChannelManager;->registerAppChannel()V

    :cond_0
    return-void
.end method

.method public static get()Lcom/app/framework/core/system/notification/NotificationChannelManager;
    .locals 1

    sget-object v0, Lcom/app/framework/core/system/notification/NotificationChannelManager;->sManager:Lcom/app/framework/core/system/notification/NotificationChannelManager;

    return-object v0
.end method

.method private registerAppChannel()V
    .locals 4
    .annotation build Lcom/ninja/engine/am;
        api = 0x1a
    .end annotation

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "notification"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "black-box-app"

    const/4 v3, 0x4

    invoke-static {v1, v2, v3}, Lcom/ninja/engine/o0OOo000;->OooO00o(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/app/NotificationChannel;

    move-result-object v1

    sput-object v1, Lcom/app/framework/core/system/notification/NotificationChannelManager;->APP_CHANNEL:Landroid/app/NotificationChannel;

    const/4 v2, 0x1

    invoke-static {v1, v2}, Lcom/ninja/engine/o0OOo0O0;->OooO00o(Landroid/app/NotificationChannel;Z)V

    sget-object v1, Lcom/app/framework/core/system/notification/NotificationChannelManager;->APP_CHANNEL:Landroid/app/NotificationChannel;

    const/high16 v3, -0x10000

    invoke-static {v1, v3}, Lcom/ninja/engine/o0OooOo;->OooO00o(Landroid/app/NotificationChannel;I)V

    sget-object v1, Lcom/app/framework/core/system/notification/NotificationChannelManager;->APP_CHANNEL:Landroid/app/NotificationChannel;

    invoke-static {v1, v2}, Lcom/ninja/engine/o0OOo0O;->OooO00o(Landroid/app/NotificationChannel;Z)V

    sget-object v1, Lcom/app/framework/core/system/notification/NotificationChannelManager;->APP_CHANNEL:Landroid/app/NotificationChannel;

    invoke-static {v1, v2}, Lcom/ninja/engine/o0OOo0OO;->OooO00o(Landroid/app/NotificationChannel;I)V

    sget-object v1, Lcom/app/framework/core/system/notification/NotificationChannelManager;->APP_CHANNEL:Landroid/app/NotificationChannel;

    invoke-static {v0, v1}, Lcom/ninja/engine/o0OOo0Oo;->OooO00o(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    return-void
.end method
