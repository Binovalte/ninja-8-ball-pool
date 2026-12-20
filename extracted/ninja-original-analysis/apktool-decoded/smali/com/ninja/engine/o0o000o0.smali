.class public final Lcom/ninja/engine/o0o000o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0o000o0$OooO0O0;,
        Lcom/ninja/engine/o0o000o0$OooO00o;,
        Lcom/ninja/engine/o0o000o0$OooO0Oo;,
        Lcom/ninja/engine/o0o000o0$OooO0OO;
    }
.end annotation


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

.method public static OooO00o(Lcom/ninja/engine/o0o000o0$OooO0OO;)Lcom/ninja/engine/o0OOO000;
    .locals 3
    .param p0    # Lcom/ninja/engine/o0o000o0$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/o0o000o0$OooO0OO<",
            "TT;>;)",
            "Lcom/ninja/engine/o0OOO000<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0o000o0$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/o0o000o0$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/ninja/engine/o0o000o0$OooO0Oo;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Lcom/ninja/engine/o0o000o0$OooO0Oo;-><init>(Lcom/ninja/engine/o0o000o0$OooO00o;)V

    .line 9
    .line 10
    .line 11
    iput-object v1, v0, Lcom/ninja/engine/o0o000o0$OooO00o;->OooO0O0:Lcom/ninja/engine/o0o000o0$OooO0Oo;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iput-object v2, v0, Lcom/ninja/engine/o0o000o0$OooO00o;->OooO00o:Ljava/lang/Object;

    .line 18
    .line 19
    :try_start_0
    invoke-interface {p0, v0}, Lcom/ninja/engine/o0o000o0$OooO0OO;->OooO00o(Lcom/ninja/engine/o0o000o0$OooO00o;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    iput-object p0, v0, Lcom/ninja/engine/o0o000o0$OooO00o;->OooO00o:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catch_0
    move-exception p0

    .line 29
    invoke-virtual {v1, p0}, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooO0Oo(Ljava/lang/Throwable;)Z

    .line 30
    .line 31
    .line 32
    :cond_0
    :goto_0
    return-object v1
.end method
