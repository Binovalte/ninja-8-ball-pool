.class public final Lcom/ninja/engine/oooOO00O$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oooOO00O$OooO0o0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oooOO00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO0Oo"
.end annotation


# instance fields
.field public final OooO00o:Landroid/content/Intent;

.field public final OooO0O0:I

.field public final synthetic OooO0OO:Lcom/ninja/engine/oooOO00O;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oooOO00O;Landroid/content/Intent;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oooOO00O$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oooOO00O;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/oooOO00O$OooO0Oo;->OooO00o:Landroid/content/Intent;

    .line 7
    .line 8
    iput p3, p0, Lcom/ninja/engine/oooOO00O$OooO0Oo;->OooO0O0:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooOO0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOO00O$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oooOO00O;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/oooOO00O$OooO0Oo;->OooO0O0:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/app/Service;->stopSelf(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getIntent()Landroid/content/Intent;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oooOO00O$OooO0Oo;->OooO00o:Landroid/content/Intent;

    .line 2
    .line 3
    return-object v0
.end method
