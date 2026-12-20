.class Lcom/app/framework/app/BActivityThread$4;
.super Landroid/app/Application;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/app/BActivityThread;->createApplicationWithFallback(Landroid/content/pm/ApplicationInfo;)Landroid/app/Application;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/app/framework/app/BActivityThread;


# direct methods
.method public constructor <init>(Lcom/app/framework/app/BActivityThread;)V
    .locals 0

    iput-object p1, p0, Lcom/app/framework/app/BActivityThread$4;->this$0:Lcom/app/framework/app/BActivityThread;

    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    return-void
.end method


# virtual methods
.method public onCreate()V
    .locals 0

    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    return-void
.end method
