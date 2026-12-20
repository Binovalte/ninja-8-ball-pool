.class public Landroidx/profileinstaller/ProfileInstallReceiver$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/profileinstaller/OooO0OO$OooO0Oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/profileinstaller/ProfileInstallReceiver;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO00o"
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/profileinstaller/ProfileInstallReceiver;


# direct methods
.method public constructor <init>(Landroidx/profileinstaller/ProfileInstallReceiver;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/profileinstaller/ProfileInstallReceiver$OooO00o;->OooO00o:Landroidx/profileinstaller/ProfileInstallReceiver;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(ILjava/lang/Object;)V
    .locals 1
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    sget-object v0, Landroidx/profileinstaller/OooO0OO;->OooO0oo:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    invoke-interface {v0, p1, p2}, Landroidx/profileinstaller/OooO0OO$OooO0Oo;->OooO00o(ILjava/lang/Object;)V

    return-void
.end method

.method public OooO0O0(ILjava/lang/Object;)V
    .locals 1
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    sget-object v0, Landroidx/profileinstaller/OooO0OO;->OooO0oo:Landroidx/profileinstaller/OooO0OO$OooO0Oo;

    invoke-interface {v0, p1, p2}, Landroidx/profileinstaller/OooO0OO$OooO0Oo;->OooO0O0(ILjava/lang/Object;)V

    iget-object p2, p0, Landroidx/profileinstaller/ProfileInstallReceiver$OooO00o;->OooO00o:Landroidx/profileinstaller/ProfileInstallReceiver;

    invoke-virtual {p2, p1}, Landroid/content/BroadcastReceiver;->setResultCode(I)V

    return-void
.end method
