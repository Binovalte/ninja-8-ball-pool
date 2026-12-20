.class public Lcom/ninja/engine/Vg$OooO0OO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Vg$OooO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lcom/ninja/engine/Vg;",
        ">;"
    }
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/Vg$OooO0O0;

.field public OooO0O0:Ljava/lang/CharSequence;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Vg$OooO0O0;Ljava/lang/CharSequence;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Vg$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Vg$OooO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/Vg$OooO0O0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Vg$OooO0OO$OooO00o;->OooO0O0:Ljava/lang/CharSequence;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/Vg;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Vg$OooO0OO$OooO00o;->OooO0O0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Vg$OooO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/Vg$OooO0O0;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/Vg;->OooO00o(Ljava/lang/CharSequence;Lcom/ninja/engine/Vg$OooO0O0;)Lcom/ninja/engine/Vg;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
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
    invoke-virtual {p0}, Lcom/ninja/engine/Vg$OooO0OO$OooO00o;->OooO00o()Lcom/ninja/engine/Vg;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
