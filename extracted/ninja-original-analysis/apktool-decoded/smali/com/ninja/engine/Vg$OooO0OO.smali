.class public Lcom/ninja/engine/Vg$OooO0OO;
.super Ljava/util/concurrent/FutureTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Vg;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Vg$OooO0OO$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/FutureTask<",
        "Lcom/ninja/engine/Vg;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Vg$OooO0O0;Ljava/lang/CharSequence;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Vg$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/Vg$OooO0OO$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/Vg$OooO0OO$OooO00o;-><init>(Lcom/ninja/engine/Vg$OooO0O0;Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
