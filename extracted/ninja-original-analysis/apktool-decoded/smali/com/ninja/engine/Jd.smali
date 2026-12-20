.class public Lcom/ninja/engine/Jd;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;)Lcom/ninja/engine/Hd;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOoo0;->OooOoOO()Lcom/ninja/engine/oooOOoo0$OooO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/ninja/engine/oooOOoo0$OooO0O0;->OooOo0:Lcom/ninja/engine/oooOOoo0$OooO0O0;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const/4 v5, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    :goto_0
    invoke-static {}, Lcom/ninja/engine/jF;->OooO0o0()F

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    sget-object v4, Lcom/ninja/engine/Od;->OooO00o:Lcom/ninja/engine/Od;

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    move-object v1, p0

    .line 22
    move-object v2, p1

    .line 23
    invoke-static/range {v1 .. v6}, Lcom/ninja/engine/O000;->OooO0OO(Lcom/ninja/engine/oooOOoo0;Lcom/ninja/engine/e;FLcom/ninja/engine/AF;ZZ)Lcom/ninja/engine/O0;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    new-instance v0, Lcom/ninja/engine/Hd;

    .line 28
    .line 29
    invoke-direct {v0, p1, p0}, Lcom/ninja/engine/Hd;-><init>(Lcom/ninja/engine/e;Lcom/ninja/engine/O0;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method
