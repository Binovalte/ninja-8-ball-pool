.class public final synthetic Lcom/ninja/engine/ol$OooO0Oo;
.super Lcom/ninja/engine/oo0OOooo;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/ol;->OooO0o0(Ljava/lang/CharSequence;I)Lcom/ninja/engine/bq;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/oo0OOooo;",
        "Lcom/ninja/engine/oo0OO00<",
        "Lcom/ninja/engine/h1;",
        "Lcom/ninja/engine/h1;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOoo0:Lcom/ninja/engine/ol$OooO0Oo;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/ol$OooO0Oo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/ol$OooO0Oo;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/ol$OooO0Oo;->OooOoo0:Lcom/ninja/engine/ol$OooO0Oo;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    const-string v4, "next()Lkotlin/text/MatchResult;"

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    const-class v2, Lcom/ninja/engine/h1;

    .line 6
    .line 7
    const-string v3, "next"

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/oo0OOooo;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/h1;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ol$OooO0Oo;->o000OOo(Lcom/ninja/engine/h1;)Lcom/ninja/engine/h1;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final o000OOo(Lcom/ninja/engine/h1;)Lcom/ninja/engine/h1;
    .locals 1
    .param p1    # Lcom/ninja/engine/h1;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    const-string v0, "p0"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/ninja/engine/h1;->next()Lcom/ninja/engine/h1;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method
