.class public final Lcom/ninja/engine/Xy$OooO0O0;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Xy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Lcom/ninja/engine/Vy<",
        "*>;",
        "Lcom/ninja/engine/oO0OoO$OooO0O0;",
        "Lcom/ninja/engine/Vy<",
        "*>;>;"
    }
.end annotation


# static fields
.field public static final OooOo00:Lcom/ninja/engine/Xy$OooO0O0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/Xy$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Xy$OooO0O0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/Xy$OooO0O0;->OooOo00:Lcom/ninja/engine/Xy$OooO0O0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final OooO0OO(Lcom/ninja/engine/Vy;Lcom/ninja/engine/oO0OoO$OooO0O0;)Lcom/ninja/engine/Vy;
    .locals 0
    .param p1    # Lcom/ninja/engine/Vy;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0OoO$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Vy<",
            "*>;",
            "Lcom/ninja/engine/oO0OoO$OooO0O0;",
            ")",
            "Lcom/ninja/engine/Vy<",
            "*>;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    return-object p1

    .line 4
    :cond_0
    instance-of p1, p2, Lcom/ninja/engine/Vy;

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    check-cast p2, Lcom/ninja/engine/Vy;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    const/4 p2, 0x0

    .line 12
    :goto_0
    return-object p2
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/Vy;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Xy$OooO0O0;->OooO0OO(Lcom/ninja/engine/Vy;Lcom/ninja/engine/oO0OoO$OooO0O0;)Lcom/ninja/engine/Vy;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
