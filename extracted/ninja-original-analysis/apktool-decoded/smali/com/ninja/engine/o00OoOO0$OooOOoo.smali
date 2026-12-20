.class public Lcom/ninja/engine/o00OoOO0$OooOOoo;
.super Lcom/ninja/engine/o00OoOO0$OooOOo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00OoOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooOOoo"
.end annotation


# instance fields
.field public final OooO0OO:Lcom/ninja/engine/OB;

.field public final synthetic OooO0Oo:Lcom/ninja/engine/o00OoOO0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00OoOO0;Lcom/ninja/engine/OB;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o00OoOO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooOOoo;->OooO0Oo:Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/ninja/engine/o00OoOO0$OooOOo;-><init>(Lcom/ninja/engine/o00OoOO0;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/o00OoOO0$OooOOoo;->OooO0OO:Lcom/ninja/engine/OB;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO0O0()Landroid/content/IntentFilter;
    .locals 2

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "android.intent.action.TIME_SET"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "android.intent.action.TIMEZONE_CHANGED"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "android.intent.action.TIME_TICK"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOOoo;->OooO0OO:Lcom/ninja/engine/OB;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/OB;->OooO0Oo()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    :goto_0
    return v0
.end method

.method public OooO0o0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooOOoo;->OooO0Oo:Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00OoOO0;->OooO0oo()Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
