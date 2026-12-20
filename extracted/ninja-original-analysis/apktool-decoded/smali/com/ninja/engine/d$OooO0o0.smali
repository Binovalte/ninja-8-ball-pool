.class public Lcom/ninja/engine/d$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/d;->OooOOoo(Ljava/lang/String;)Lcom/ninja/engine/D;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lcom/ninja/engine/C<",
        "Lcom/ninja/engine/e;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Ljava/lang/String;

.field public final synthetic OooO0O0:Lcom/ninja/engine/d;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/d;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/d$OooO0o0;->OooO0O0:Lcom/ninja/engine/d;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/d$OooO0o0;->OooO00o:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/C;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/C<",
            "Lcom/ninja/engine/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d$OooO0o0;->OooO0O0:Lcom/ninja/engine/d;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/d;->OooO0o(Lcom/ninja/engine/d;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/d$OooO0o0;->OooO0O0:Lcom/ninja/engine/d;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/ninja/engine/d$OooO0o0;->OooO00o:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/ninja/engine/g;->OooO0oO(Landroid/content/Context;Ljava/lang/String;)Lcom/ninja/engine/C;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/d$OooO0o0;->OooO0O0:Lcom/ninja/engine/d;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/ninja/engine/d$OooO0o0;->OooO00o:Ljava/lang/String;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/g;->OooO0oo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/ninja/engine/C;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    :goto_0
    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/d$OooO0o0;->OooO00o()Lcom/ninja/engine/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
