.class public Lcom/ninja/engine/k$OooO0oo;
.super Lcom/ninja/engine/F;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/k;->OooOO0(Lcom/ninja/engine/oooooo0;Ljava/lang/Object;Lcom/ninja/engine/mt;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/F<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooO0Oo:Lcom/ninja/engine/mt;

.field public final synthetic OooO0o0:Lcom/ninja/engine/k;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/k;Lcom/ninja/engine/mt;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/k$OooO0oo;->OooO0o0:Lcom/ninja/engine/k;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/k$OooO0oo;->OooO0Oo:Lcom/ninja/engine/mt;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/ninja/engine/F;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/m;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/m<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k$OooO0oo;->OooO0Oo:Lcom/ninja/engine/mt;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/mt;->OooO00o(Lcom/ninja/engine/m;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
