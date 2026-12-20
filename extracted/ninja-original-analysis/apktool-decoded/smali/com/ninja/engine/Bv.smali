.class public Lcom/ninja/engine/Bv;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Bm;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Bv$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Bm<",
        "Ljava/io/InputStream;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oOOOO;

.field public final OooO0O0:Lcom/ninja/engine/o00oooOO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOOO;Lcom/ninja/engine/o00oooOO;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Bv;->OooO00o:Lcom/ninja/engine/oOOOO;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Bv;->OooO0O0:Lcom/ninja/engine/o00oooOO;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/Bv;->OooO0OO(Ljava/io/InputStream;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic OooO0O0(Ljava/lang/Object;Lcom/ninja/engine/Bc;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Bv;->OooO0Oo(Ljava/io/InputStream;Lcom/ninja/engine/Bc;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0OO(Ljava/io/InputStream;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;
    .locals 8
    .param p1    # Ljava/io/InputStream;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/InputStream;",
            "II",
            "Lcom/ninja/engine/Bc;",
            ")",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/fl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/fl;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance v0, Lcom/ninja/engine/fl;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/Bv;->OooO0O0:Lcom/ninja/engine/o00oooOO;

    .line 12
    .line 13
    invoke-direct {v0, p1, v1}, Lcom/ninja/engine/fl;-><init>(Ljava/io/InputStream;Lcom/ninja/engine/o00oooOO;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    move-object p1, v0

    .line 18
    const/4 v0, 0x1

    .line 19
    :goto_0
    invoke-static {p1}, Lcom/ninja/engine/oOoOOo0O;->OooO0OO(Ljava/io/InputStream;)Lcom/ninja/engine/oOoOOo0O;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v3, Lcom/ninja/engine/R0;

    .line 24
    .line 25
    invoke-direct {v3, v1}, Lcom/ninja/engine/R0;-><init>(Ljava/io/InputStream;)V

    .line 26
    .line 27
    .line 28
    new-instance v7, Lcom/ninja/engine/Bv$OooO00o;

    .line 29
    .line 30
    invoke-direct {v7, p1, v1}, Lcom/ninja/engine/Bv$OooO00o;-><init>(Lcom/ninja/engine/fl;Lcom/ninja/engine/oOoOOo0O;)V

    .line 31
    .line 32
    .line 33
    :try_start_0
    iget-object v2, p0, Lcom/ninja/engine/Bv;->OooO00o:Lcom/ninja/engine/oOOOO;

    .line 34
    .line 35
    move v4, p2

    .line 36
    move v5, p3

    .line 37
    move-object v6, p4

    .line 38
    invoke-virtual/range {v2 .. v7}, Lcom/ninja/engine/oOOOO;->OooO0oO(Ljava/io/InputStream;IILcom/ninja/engine/Bc;Lcom/ninja/engine/oOOOO$OooO0O0;)Lcom/ninja/engine/vm;

    .line 39
    .line 40
    .line 41
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    invoke-virtual {v1}, Lcom/ninja/engine/oOoOOo0O;->OooO0Oo()V

    .line 43
    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/ninja/engine/fl;->OooO0OO()V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-object p2

    .line 51
    :catchall_0
    move-exception p2

    .line 52
    invoke-virtual {v1}, Lcom/ninja/engine/oOoOOo0O;->OooO0Oo()V

    .line 53
    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/ninja/engine/fl;->OooO0OO()V

    .line 58
    .line 59
    .line 60
    :cond_2
    throw p2
.end method

.method public OooO0Oo(Ljava/io/InputStream;Lcom/ninja/engine/Bc;)Z
    .locals 0
    .param p1    # Ljava/io/InputStream;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/Bv;->OooO00o:Lcom/ninja/engine/oOOOO;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oOOOO;->OooOOoo(Ljava/io/InputStream;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
