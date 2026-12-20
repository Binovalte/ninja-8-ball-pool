.class public Lcom/ninja/engine/Ih$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Ih;->newThread(Ljava/lang/Runnable;)Ljava/lang/Thread;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Ljava/lang/Runnable;

.field public final synthetic OooOo00:Lcom/ninja/engine/Ih;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Ih;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Ih$OooO00o;->OooOo00:Lcom/ninja/engine/Ih;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/Ih$OooO00o;->OooOOoo:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Ih$OooO00o;->OooOo00:Lcom/ninja/engine/Ih;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/Ih;->OooO00o(Lcom/ninja/engine/Ih;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Landroid/os/Process;->setThreadPriority(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    :catchall_0
    iget-object v0, p0, Lcom/ninja/engine/Ih$OooO00o;->OooOOoo:Ljava/lang/Runnable;

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
