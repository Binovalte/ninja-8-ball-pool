.class public Landroidx/appcompat/widget/OooO0o$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/appcompat/widget/OooO0O0$OooO0o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/widget/OooO0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0O0"
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/appcompat/widget/OooO0o;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/OooO0o;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    iput-object p1, p0, Landroidx/appcompat/widget/OooO0o$OooO0O0;->OooO00o:Landroidx/appcompat/widget/OooO0o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/appcompat/widget/OooO0O0;Landroid/content/Intent;)Z
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/appcompat/widget/OooO0o$OooO0O0;->OooO00o:Landroidx/appcompat/widget/OooO0o;

    iget-object v0, p1, Landroidx/appcompat/widget/OooO0o;->OooO:Landroidx/appcompat/widget/OooO0o$OooO00o;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Landroidx/appcompat/widget/OooO0o$OooO00o;->OooO00o(Landroidx/appcompat/widget/OooO0o;Landroid/content/Intent;)Z

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
