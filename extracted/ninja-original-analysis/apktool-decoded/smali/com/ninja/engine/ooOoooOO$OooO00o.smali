.class public final Lcom/ninja/engine/ooOoooOO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ooOoooOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ooOoooOO$OooO00o$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO00o:Landroid/content/IntentSender;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooO0O0:Landroid/content/Intent;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooO0OO:I

.field public OooO0Oo:I


# direct methods
.method public constructor <init>(Landroid/app/PendingIntent;)V
    .locals 1
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "pendingIntent"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/app/PendingIntent;->getIntentSender()Landroid/content/IntentSender;

    move-result-object p1

    const-string v0, "pendingIntent.intentSender"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/ninja/engine/ooOoooOO$OooO00o;-><init>(Landroid/content/IntentSender;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/IntentSender;)V
    .locals 1
    .param p1    # Landroid/content/IntentSender;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 2
    const-string v0, "intentSender"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/ooOoooOO$OooO00o;->OooO00o:Landroid/content/IntentSender;

    return-void
.end method


# virtual methods
.method public final OooO00o()Lcom/ninja/engine/ooOoooOO;
    .locals 5
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooOoooOO;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/ooOoooOO$OooO00o;->OooO00o:Landroid/content/IntentSender;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/ooOoooOO$OooO00o;->OooO0O0:Landroid/content/Intent;

    .line 6
    .line 7
    iget v3, p0, Lcom/ninja/engine/ooOoooOO$OooO00o;->OooO0OO:I

    .line 8
    .line 9
    iget v4, p0, Lcom/ninja/engine/ooOoooOO$OooO00o;->OooO0Oo:I

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/ninja/engine/ooOoooOO;-><init>(Landroid/content/IntentSender;Landroid/content/Intent;II)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final OooO0O0(Landroid/content/Intent;)Lcom/ninja/engine/ooOoooOO$OooO00o;
    .locals 0
    .param p1    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ooOoooOO$OooO00o;->OooO0O0:Landroid/content/Intent;

    .line 2
    .line 3
    return-object p0
.end method

.method public final OooO0OO(II)Lcom/ninja/engine/ooOoooOO$OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ooOoooOO$OooO00o;->OooO0Oo:I

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/ooOoooOO$OooO00o;->OooO0OO:I

    .line 4
    .line 5
    return-object p0
.end method
