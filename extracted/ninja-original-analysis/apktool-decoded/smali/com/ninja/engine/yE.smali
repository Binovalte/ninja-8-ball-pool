.class public abstract Lcom/ninja/engine/yE;
.super Landroid/app/Service;
.source "SourceFile"


# static fields
.field public static final OooOo00:Ljava/lang/String; = "android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService"
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ActionValue"
        }
    .end annotation
.end field


# instance fields
.field public OooOOoo:Lcom/ninja/engine/ooOOO$OooO0O0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/yE$OooO00o;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/ninja/engine/yE$OooO00o;-><init>(Lcom/ninja/engine/yE;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/yE;->OooOOoo:Lcom/ninja/engine/ooOOO$OooO0O0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract OooO00o(Lcom/ninja/engine/xE;)V
    .param p1    # Lcom/ninja/engine/xE;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0
    .param p1    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/yE;->OooOOoo:Lcom/ninja/engine/ooOOO$OooO0O0;

    .line 2
    .line 3
    return-object p1
.end method
