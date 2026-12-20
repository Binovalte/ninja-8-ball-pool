.class public Lcom/ninja/engine/oo00o00O$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOo00oO0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00o00O;->OooO0Oo(Landroid/content/Context;Ljava/util/List;ILjava/util/concurrent/Executor;Lcom/ninja/engine/o0o000oO;)Landroid/graphics/Typeface;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oOo00oO0<",
        "Lcom/ninja/engine/oo00o00O$OooO0o0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/o0o000oO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0o000oO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00o00O$OooO0O0;->OooOOoo:Lcom/ninja/engine/o0o000oO;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oo00o00O$OooO0o0;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Lcom/ninja/engine/oo00o00O$OooO0o0;

    .line 4
    .line 5
    const/4 v0, -0x3

    .line 6
    invoke-direct {p1, v0}, Lcom/ninja/engine/oo00o00O$OooO0o0;-><init>(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oo00o00O$OooO0O0;->OooOOoo:Lcom/ninja/engine/o0o000oO;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0o000oO;->OooO0O0(Lcom/ninja/engine/oo00o00O$OooO0o0;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/ninja/engine/oo00o00O$OooO0o0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo00o00O$OooO0O0;->OooO00o(Lcom/ninja/engine/oo00o00O$OooO0o0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
