.class public Lcom/ninja/engine/o0OO0000$OooO00o$OooO00o;
.super Lcom/ninja/engine/o0OO0000$OooO0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0OO0000$OooO00o;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/o0OO0000<",
        "TK;TV;>.OooO0o<",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0o:Lcom/ninja/engine/o0OO0000$OooO00o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0OO0000$OooO00o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0OO0000$OooO00o$OooO00o;->OooOo0o:Lcom/ninja/engine/o0OO0000$OooO00o;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/ninja/engine/o0OO0000$OooO00o;->OooOOoo:Lcom/ninja/engine/o0OO0000;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/ninja/engine/o0OO0000$OooO0o;-><init>(Lcom/ninja/engine/o0OO0000;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO0O0()Ljava/util/Map$Entry;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO0000$OooO0o;->OooO00o()Lcom/ninja/engine/o0OO0000$OooO0oO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OO0000$OooO00o$OooO00o;->OooO0O0()Ljava/util/Map$Entry;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
