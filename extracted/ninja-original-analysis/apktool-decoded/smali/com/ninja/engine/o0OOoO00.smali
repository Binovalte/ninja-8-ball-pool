.class public final synthetic Lcom/ninja/engine/o0OOoO00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Thread$UncaughtExceptionHandler;


# instance fields
.field public final synthetic OooO00o:Lcom/app/framework/BlackBoxCore;

.field public final synthetic OooO0O0:Landroid/content/Context;

.field public final synthetic OooO0OO:Ljava/lang/Thread$UncaughtExceptionHandler;


# direct methods
.method public synthetic constructor <init>(Lcom/app/framework/BlackBoxCore;Landroid/content/Context;Ljava/lang/Thread$UncaughtExceptionHandler;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0OOoO00;->OooO00o:Lcom/app/framework/BlackBoxCore;

    iput-object p2, p0, Lcom/ninja/engine/o0OOoO00;->OooO0O0:Landroid/content/Context;

    iput-object p3, p0, Lcom/ninja/engine/o0OOoO00;->OooO0OO:Ljava/lang/Thread$UncaughtExceptionHandler;

    return-void
.end method


# virtual methods
.method public final uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOoO00;->OooO00o:Lcom/app/framework/BlackBoxCore;

    iget-object v1, p0, Lcom/ninja/engine/o0OOoO00;->OooO0O0:Landroid/content/Context;

    iget-object v2, p0, Lcom/ninja/engine/o0OOoO00;->OooO0OO:Ljava/lang/Thread$UncaughtExceptionHandler;

    invoke-static {v0, v1, v2, p1, p2}, Lcom/app/framework/BlackBoxCore;->OooO0o0(Lcom/app/framework/BlackBoxCore;Landroid/content/Context;Ljava/lang/Thread$UncaughtExceptionHandler;Ljava/lang/Thread;Ljava/lang/Throwable;)V

    return-void
.end method
