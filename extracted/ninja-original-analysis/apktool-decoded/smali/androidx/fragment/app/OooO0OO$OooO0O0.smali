.class public Landroidx/fragment/app/OooO0OO$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/OooO0OO;->OooO0o(Ljava/util/List;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Ljava/util/List;

.field public final synthetic OooOo0:Landroidx/fragment/app/OooO0OO;

.field public final synthetic OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooO0OO;Ljava/util/List;Landroidx/fragment/app/OooOO0O$OooO0o0;)V
    .locals 0

    iput-object p1, p0, Landroidx/fragment/app/OooO0OO$OooO0O0;->OooOo0:Landroidx/fragment/app/OooO0OO;

    iput-object p2, p0, Landroidx/fragment/app/OooO0OO$OooO0O0;->OooOOoo:Ljava/util/List;

    iput-object p3, p0, Landroidx/fragment/app/OooO0OO$OooO0O0;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0O0;->OooOOoo:Ljava/util/List;

    iget-object v1, p0, Landroidx/fragment/app/OooO0OO$OooO0O0;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0O0;->OooOOoo:Ljava/util/List;

    iget-object v1, p0, Landroidx/fragment/app/OooO0OO$OooO0O0;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-interface {v0, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0O0;->OooOo0:Landroidx/fragment/app/OooO0OO;

    iget-object v1, p0, Landroidx/fragment/app/OooO0OO$OooO0O0;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {v0, v1}, Landroidx/fragment/app/OooO0OO;->OooOOoo(Landroidx/fragment/app/OooOO0O$OooO0o0;)V

    :cond_0
    return-void
.end method
