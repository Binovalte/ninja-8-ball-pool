.class public final Lcom/ninja/engine/oOoOOOoO$OooO00o$OooO00o;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOoOOOoO$OooO00o;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00<",
        "Lcom/ninja/engine/oO0OoO$OooO0O0;",
        "Lcom/ninja/engine/oOoOOOoO;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo00:Lcom/ninja/engine/oOoOOOoO$OooO00o$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oOoOOOoO$OooO00o$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOoOOOoO$OooO00o$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/oOoOOOoO$OooO00o$OooO00o;->OooOo00:Lcom/ninja/engine/oOoOOOoO$OooO00o$OooO00o;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final OooO0OO(Lcom/ninja/engine/oO0OoO$OooO0O0;)Lcom/ninja/engine/oOoOOOoO;
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/oOoOOOoO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/oOoOOOoO;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return-object p1
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoOOOoO$OooO00o$OooO00o;->OooO0OO(Lcom/ninja/engine/oO0OoO$OooO0O0;)Lcom/ninja/engine/oOoOOOoO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
