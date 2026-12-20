.class public final Lcom/ninja/engine/OooOooo$OooO0Oo;
.super Lcom/ninja/engine/OooOo0O;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/OooOooo;->OooO0oo()Ljava/util/Collection;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/OooOo0O<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/OooOooo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/OooOooo<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OooOooo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/OooOooo<",
            "TK;+TV;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/OooOooo$OooO0Oo;->OooOOoo:Lcom/ninja/engine/OooOooo;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/OooOo0O;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOooo$OooO0Oo;->OooOOoo:Lcom/ninja/engine/OooOooo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/OooOooo;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOooo$OooO0Oo;->OooOOoo:Lcom/ninja/engine/OooOooo;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/OooOooo;->containsValue(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TV;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOooo$OooO0Oo;->OooOOoo:Lcom/ninja/engine/OooOooo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/OooOooo;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/ninja/engine/OooOooo$OooO0Oo$OooO00o;

    .line 12
    .line 13
    invoke-direct {v1, v0}, Lcom/ninja/engine/OooOooo$OooO0Oo$OooO00o;-><init>(Ljava/util/Iterator;)V

    .line 14
    .line 15
    .line 16
    return-object v1
.end method
