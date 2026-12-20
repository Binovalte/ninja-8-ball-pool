.class public Lcom/ninja/engine/oOoOOOO$OooO00o;
.super Lcom/ninja/engine/PB;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOoOOOO;->OooO0OO(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/PB<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/PB;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/PB<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic OooO0O0:Z

.field public final synthetic OooO0OO:Z

.field public final synthetic OooO0Oo:Lcom/ninja/engine/oo0ooo0;

.field public final synthetic OooO0o:Lcom/ninja/engine/oOoOOOO;

.field public final synthetic OooO0o0:Lcom/ninja/engine/cC;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOoOOOO;ZZLcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooO0o:Lcom/ninja/engine/oOoOOOO;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooO0O0:Z

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooO0OO:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooO0Oo:Lcom/ninja/engine/oo0ooo0;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooO0o0:Lcom/ninja/engine/cC;

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/ninja/engine/PB;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooOoOOo;",
            "TT;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooO0OO:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/oooOoOOo;->OooOoOO()Lcom/ninja/engine/oooOoOOo;

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooOO0()Lcom/ninja/engine/PB;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/PB;->OooO(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/oooOOoo;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oooOOoo;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooO0O0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOoo;->oo0o0Oo()V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooOO0()Lcom/ninja/engine/PB;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Lcom/ninja/engine/PB;->OooO0o0(Lcom/ninja/engine/oooOOoo;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final OooOO0()Lcom/ninja/engine/PB;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/PB<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooO00o:Lcom/ninja/engine/PB;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooO0Oo:Lcom/ninja/engine/oo0ooo0;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooO0o:Lcom/ninja/engine/oOoOOOO;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooO0o0:Lcom/ninja/engine/cC;

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oo0ooo0;->OooOOo(Lcom/ninja/engine/QB;Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/ninja/engine/oOoOOOO$OooO00o;->OooO00o:Lcom/ninja/engine/PB;

    .line 17
    .line 18
    :goto_0
    return-object v0
.end method
