.class public Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/recyclerview/widget/OooO$OooO0o0;

.field public final synthetic OooOo00:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooO0Oo$OooO00o;Landroidx/recyclerview/widget/OooO$OooO0o0;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO0O0;->OooOo00:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    iput-object p2, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO0O0;->OooOOoo:Landroidx/recyclerview/widget/OooO$OooO0o0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO0O0;->OooOo00:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    iget-object v1, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo0o:Landroidx/recyclerview/widget/OooO0Oo;

    iget v2, v1, Landroidx/recyclerview/widget/OooO0Oo;->OooO0oO:I

    iget v3, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo0:I

    if-ne v2, v3, :cond_0

    iget-object v2, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo00:Ljava/util/List;

    iget-object v3, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO0O0;->OooOOoo:Landroidx/recyclerview/widget/OooO$OooO0o0;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo0O:Ljava/lang/Runnable;

    invoke-virtual {v1, v2, v3, v0}, Landroidx/recyclerview/widget/OooO0Oo;->OooO0OO(Ljava/util/List;Landroidx/recyclerview/widget/OooO$OooO0o0;Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method
