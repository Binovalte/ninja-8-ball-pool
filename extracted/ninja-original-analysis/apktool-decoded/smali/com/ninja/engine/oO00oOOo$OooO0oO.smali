.class public Lcom/ninja/engine/oO00oOOo$OooO0oO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/jb;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oO00oOOo;->OooO00o(Lcom/ninja/engine/cC;)Lcom/ninja/engine/jb;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/jb<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/ooOoOOOo;

.field public final synthetic OooO0O0:Ljava/lang/reflect/Type;

.field public final synthetic OooO0OO:Lcom/ninja/engine/oO00oOOo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00oOOo;Lcom/ninja/engine/ooOoOOOo;Ljava/lang/reflect/Type;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO00oOOo$OooO0oO;->OooO0OO:Lcom/ninja/engine/oO00oOOo;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oO00oOOo$OooO0oO;->OooO00o:Lcom/ninja/engine/ooOoOOOo;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/oO00oOOo$OooO0oO;->OooO0O0:Ljava/lang/reflect/Type;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00oOOo$OooO0oO;->OooO00o:Lcom/ninja/engine/ooOoOOOo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oO00oOOo$OooO0oO;->OooO0O0:Ljava/lang/reflect/Type;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/ninja/engine/ooOoOOOo;->OooO00o(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
