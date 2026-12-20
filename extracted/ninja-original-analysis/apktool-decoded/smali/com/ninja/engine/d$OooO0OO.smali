.class public Lcom/ninja/engine/d$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/t<",
        "Ljava/lang/Throwable;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/d;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/d$OooO0OO;->OooO00o:Lcom/ninja/engine/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/d$OooO0OO;->OooO00o:Lcom/ninja/engine/d;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/d;->OooO0O0(Lcom/ninja/engine/d;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/d$OooO0OO;->OooO00o:Lcom/ninja/engine/d;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/ninja/engine/d;->OooO0O0(Lcom/ninja/engine/d;)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {v0, v1}, Lcom/ninja/engine/d;->setImageResource(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/d$OooO0OO;->OooO00o:Lcom/ninja/engine/d;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/ninja/engine/d;->OooO0Oo(Lcom/ninja/engine/d;)Lcom/ninja/engine/t;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lcom/ninja/engine/d;->OooO0o0()Lcom/ninja/engine/t;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/d$OooO0OO;->OooO00o:Lcom/ninja/engine/d;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/ninja/engine/d;->OooO0Oo(Lcom/ninja/engine/d;)Lcom/ninja/engine/t;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :goto_0
    invoke-interface {v0, p1}, Lcom/ninja/engine/t;->onResult(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public bridge synthetic onResult(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/d$OooO0OO;->OooO00o(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
