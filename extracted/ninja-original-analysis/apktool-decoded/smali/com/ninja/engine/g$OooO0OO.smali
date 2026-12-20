.class public Lcom/ninja/engine/g$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/g;->OooOo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/ninja/engine/D;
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
.field public final synthetic OooO00o:Landroid/content/Context;

.field public final synthetic OooO0O0:Ljava/lang/String;

.field public final synthetic OooO0OO:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/g$OooO0OO;->OooO00o:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/g$OooO0OO;->OooO0O0:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/g$OooO0OO;->OooO0OO:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/C;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/C<",
            "Lcom/ninja/engine/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/g$OooO0OO;->OooO00o:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/O0000O00;->OooO0Oo(Landroid/content/Context;)Lcom/ninja/engine/C9;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/g$OooO0OO;->OooO0O0:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/ninja/engine/g$OooO0OO;->OooO0OO:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/C9;->OooO0OO(Ljava/lang/String;Ljava/lang/String;)Lcom/ninja/engine/C;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/ninja/engine/g$OooO0OO;->OooO0OO:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/ninja/engine/C;->OooO0O0()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lcom/ninja/engine/f;->OooO0OO()Lcom/ninja/engine/f;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lcom/ninja/engine/g$OooO0OO;->OooO0OO:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/ninja/engine/C;->OooO0O0()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Lcom/ninja/engine/e;

    .line 36
    .line 37
    invoke-virtual {v1, v2, v3}, Lcom/ninja/engine/f;->OooO0Oo(Ljava/lang/String;Lcom/ninja/engine/e;)V

    .line 38
    .line 39
    .line 40
    :cond_0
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
    invoke-virtual {p0}, Lcom/ninja/engine/g$OooO0OO;->OooO00o()Lcom/ninja/engine/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
