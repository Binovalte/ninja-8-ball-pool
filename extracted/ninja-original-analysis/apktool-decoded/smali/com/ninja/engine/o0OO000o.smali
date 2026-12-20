.class public abstract Lcom/ninja/engine/o0OO000o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/G6;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Model:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/G6<",
        "TModel;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/G6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/G6<",
            "Lcom/ninja/engine/oo0o0oo0;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/F6;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/F6<",
            "TModel;",
            "Lcom/ninja/engine/oo0o0oo0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/G6;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/G6<",
            "Lcom/ninja/engine/oo0o0oo0;",
            "Ljava/io/InputStream;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/o0OO000o;-><init>(Lcom/ninja/engine/G6;Lcom/ninja/engine/F6;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/G6;Lcom/ninja/engine/F6;)V
    .locals 0
    .param p2    # Lcom/ninja/engine/F6;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/G6<",
            "Lcom/ninja/engine/oo0o0oo0;",
            "Ljava/io/InputStream;",
            ">;",
            "Lcom/ninja/engine/F6<",
            "TModel;",
            "Lcom/ninja/engine/oo0o0oo0;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0OO000o;->OooO00o:Lcom/ninja/engine/G6;

    iput-object p2, p0, Lcom/ninja/engine/o0OO000o;->OooO0O0:Lcom/ninja/engine/F6;

    return-void
.end method

.method public static OooO0OO(Ljava/util/Collection;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/ninja/engine/ooooOoO;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/String;

    .line 25
    .line 26
    new-instance v2, Lcom/ninja/engine/oo0o0oo0;

    .line 27
    .line 28
    invoke-direct {v2, v1}, Lcom/ninja/engine/oo0o0oo0;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-object v0
.end method


# virtual methods
.method public OooO0O0(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/G6$OooO00o;
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModel;II",
            "Lcom/ninja/engine/Bc;",
            ")",
            "Lcom/ninja/engine/G6$OooO00o<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO000o;->OooO0O0:Lcom/ninja/engine/F6;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/F6;->OooO0O0(Ljava/lang/Object;II)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/ninja/engine/oo0o0oo0;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    if-nez v0, :cond_3

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o0OO000o;->OooO0o(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    return-object v1

    .line 27
    :cond_1
    new-instance v1, Lcom/ninja/engine/oo0o0oo0;

    .line 28
    .line 29
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o0OO000o;->OooO0o0(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/ooO0O0O;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-direct {v1, v0, v2}, Lcom/ninja/engine/oo0o0oo0;-><init>(Ljava/lang/String;Lcom/ninja/engine/ooO0O0O;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/ninja/engine/o0OO000o;->OooO0O0:Lcom/ninja/engine/F6;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0, p1, p2, p3, v1}, Lcom/ninja/engine/F6;->OooO0OO(Ljava/lang/Object;IILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    move-object v0, v1

    .line 44
    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o0OO000o;->OooO0Oo(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object v1, p0, Lcom/ninja/engine/o0OO000o;->OooO00o:Lcom/ninja/engine/G6;

    .line 49
    .line 50
    invoke-interface {v1, v0, p2, p3, p4}, Lcom/ninja/engine/G6;->OooO0O0(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/G6$OooO00o;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    if-eqz p2, :cond_5

    .line 55
    .line 56
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result p3

    .line 60
    if-eqz p3, :cond_4

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_4
    new-instance p3, Lcom/ninja/engine/G6$OooO00o;

    .line 64
    .line 65
    iget-object p4, p2, Lcom/ninja/engine/G6$OooO00o;->OooO00o:Lcom/ninja/engine/ooooOoO;

    .line 66
    .line 67
    invoke-static {p1}, Lcom/ninja/engine/o0OO000o;->OooO0OO(Ljava/util/Collection;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iget-object p2, p2, Lcom/ninja/engine/G6$OooO00o;->OooO0OO:Lcom/ninja/engine/oO0oOo0;

    .line 72
    .line 73
    invoke-direct {p3, p4, p1, p2}, Lcom/ninja/engine/G6$OooO00o;-><init>(Lcom/ninja/engine/ooooOoO;Ljava/util/List;Lcom/ninja/engine/oO0oOo0;)V

    .line 74
    .line 75
    .line 76
    return-object p3

    .line 77
    :cond_5
    :goto_1
    return-object p2
.end method

.method public OooO0Oo(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModel;II",
            "Lcom/ninja/engine/Bc;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public abstract OooO0o(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Ljava/lang/String;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModel;II",
            "Lcom/ninja/engine/Bc;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation
.end method

.method public OooO0o0(Ljava/lang/Object;IILcom/ninja/engine/Bc;)Lcom/ninja/engine/ooO0O0O;
    .locals 0
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModel;II",
            "Lcom/ninja/engine/Bc;",
            ")",
            "Lcom/ninja/engine/ooO0O0O;"
        }
    .end annotation

    .line 1
    sget-object p1, Lcom/ninja/engine/ooO0O0O;->OooO0O0:Lcom/ninja/engine/ooO0O0O;

    .line 2
    .line 3
    return-object p1
.end method
