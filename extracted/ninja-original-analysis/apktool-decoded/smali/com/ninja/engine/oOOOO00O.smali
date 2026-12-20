.class public Lcom/ninja/engine/oOOOO00O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Nl;


# instance fields
.field public OooO:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public OooO00o:Ljava/lang/String;

.field public OooO0O0:Ljava/lang/String;

.field public OooO0OO:Ljava/lang/String;

.field public OooO0Oo:Lcom/ninja/engine/Fh;

.field public OooO0o:I

.field public OooO0o0:Ljava/lang/Object;

.field public OooO0oO:I

.field public OooO0oo:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/ninja/engine/Fh;->OooOo00:Lcom/ninja/engine/Fh;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/ninja/engine/oOOOO00O;->OooO0Oo:Lcom/ninja/engine/Fh;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/ninja/engine/oOOOO00O;->OooO00o:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p2, p0, Lcom/ninja/engine/oOOOO00O;->OooO0O0:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p3, p0, Lcom/ninja/engine/oOOOO00O;->OooO0OO:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/Fh;)Lcom/ninja/engine/oOOOO00O;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOOO00O;->OooO0Oo:Lcom/ninja/engine/Fh;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic OooO00o(I)Lcom/ninja/engine/Nl;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOO00O;->OooO0oO(I)Lcom/ninja/engine/oOOOO00O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0O0(Ljava/lang/String;)Lcom/ninja/engine/Nl;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOO00O;->OooOO0o(Ljava/lang/String;)Lcom/ninja/engine/oOOOO00O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0OO(Ljava/lang/Object;)Lcom/ninja/engine/Nl;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOO00O;->OooOO0O(Ljava/lang/Object;)Lcom/ninja/engine/oOOOO00O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0Oo(I)Lcom/ninja/engine/Nl;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOO00O;->OooOO0(I)Lcom/ninja/engine/oOOOO00O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooO0o()Lcom/ninja/engine/oOOOoo00;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oOOOoo00;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOOOoo00;-><init>(Lcom/ninja/engine/oOOOO00O;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic OooO0o0(Lcom/ninja/engine/Fh;)Lcom/ninja/engine/Nl;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOOO00O;->OooO(Lcom/ninja/engine/Fh;)Lcom/ninja/engine/oOOOO00O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooO0oO(I)Lcom/ninja/engine/oOOOO00O;
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oOOOO00O;->OooO0oO:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0oo(Ljava/lang/String;Ljava/lang/String;)Lcom/ninja/engine/oOOOO00O;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOO00O;->OooO:Ljava/util/HashMap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/oOOOO00O;->OooO:Ljava/util/HashMap;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOOOO00O;->OooO:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/util/List;

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    new-instance v0, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/ninja/engine/oOOOO00O;->OooO:Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-interface {v0, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    :cond_2
    return-object p0
.end method

.method public OooOO0(I)Lcom/ninja/engine/oOOOO00O;
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oOOOO00O;->OooO0o:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOO0O(Ljava/lang/Object;)Lcom/ninja/engine/oOOOO00O;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOOO00O;->OooO0o0:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOO0o(Ljava/lang/String;)Lcom/ninja/engine/oOOOO00O;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOOO00O;->OooO0oo:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic setHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/ninja/engine/Nl;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOOOO00O;->OooO0oo(Ljava/lang/String;Ljava/lang/String;)Lcom/ninja/engine/oOOOO00O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
