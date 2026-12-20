.class public Lcom/ninja/engine/oOoooo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOoooo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/ninja/engine/oOoooo$OooO0O0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oOoooo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOoooo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOoooo$OooO00o;->OooO00o:Lcom/ninja/engine/oOoooo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oOoooo$OooO0O0;Lcom/ninja/engine/oOoooo$OooO0O0;)I
    .locals 2

    .line 1
    iget p1, p1, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0o0:I

    .line 2
    .line 3
    iget p2, p2, Lcom/ninja/engine/oOoooo$OooO0O0;->OooO0o0:I

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOoooo$OooO00o;->OooO00o:Lcom/ninja/engine/oOoooo;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/oOoooo;->OooO00o(Lcom/ninja/engine/oOoooo;)Lcom/ninja/engine/Ok;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p1}, Lcom/ninja/engine/Mk;->get(I)B

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Lcom/ninja/engine/oOoooo$OooO00o;->OooO00o:Lcom/ninja/engine/oOoooo;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/ninja/engine/oOoooo;->OooO00o(Lcom/ninja/engine/oOoooo;)Lcom/ninja/engine/Ok;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1, p2}, Lcom/ninja/engine/Mk;->get(I)B

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    sub-int/2addr v0, v1

    .line 28
    return v0

    .line 29
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 30
    .line 31
    add-int/lit8 p2, p2, 0x1

    .line 32
    .line 33
    if-eq v0, v1, :cond_0

    .line 34
    .line 35
    sub-int/2addr v0, v1

    .line 36
    return v0
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oOoooo$OooO0O0;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oOoooo$OooO00o;->OooO00o(Lcom/ninja/engine/oOoooo$OooO0O0;Lcom/ninja/engine/oOoooo$OooO0O0;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
