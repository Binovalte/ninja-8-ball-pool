.class public final Lcom/ninja/engine/Zu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/sr;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/fv;)Lcom/ninja/engine/oo000oO;
    .locals 2
    .param p1    # Lcom/ninja/engine/fv;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/fv<",
            "Ljava/lang/Integer;",
            ">;)",
            "Lcom/ninja/engine/oo000oO<",
            "Lcom/ninja/engine/qr;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Zu$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, Lcom/ninja/engine/Zu$OooO00o;-><init>(Lcom/ninja/engine/fv;Lcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/oo00O00o;->o00000O(Lcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "SharingStarted.Lazily"

    .line 2
    .line 3
    return-object v0
.end method
