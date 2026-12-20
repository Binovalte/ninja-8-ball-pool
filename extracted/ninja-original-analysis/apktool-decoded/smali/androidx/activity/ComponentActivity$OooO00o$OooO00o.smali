.class public Landroidx/activity/ComponentActivity$OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/activity/ComponentActivity$OooO00o;->OooO0o(ILcom/ninja/engine/o000OooO;Ljava/lang/Object;Lcom/ninja/engine/o000Oo0o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:I

.field public final synthetic OooOo0:Landroidx/activity/ComponentActivity$OooO00o;

.field public final synthetic OooOo00:Lcom/ninja/engine/o000OooO$OooO00o;


# direct methods
.method public constructor <init>(Landroidx/activity/ComponentActivity$OooO00o;ILcom/ninja/engine/o000OooO$OooO00o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/activity/ComponentActivity$OooO00o$OooO00o;->OooOo0:Landroidx/activity/ComponentActivity$OooO00o;

    .line 2
    .line 3
    iput p2, p0, Landroidx/activity/ComponentActivity$OooO00o$OooO00o;->OooOOoo:I

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/activity/ComponentActivity$OooO00o$OooO00o;->OooOo00:Lcom/ninja/engine/o000OooO$OooO00o;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Landroidx/activity/ComponentActivity$OooO00o$OooO00o;->OooOo0:Landroidx/activity/ComponentActivity$OooO00o;

    iget v1, p0, Landroidx/activity/ComponentActivity$OooO00o$OooO00o;->OooOOoo:I

    iget-object v2, p0, Landroidx/activity/ComponentActivity$OooO00o$OooO00o;->OooOo00:Lcom/ninja/engine/o000OooO$OooO00o;

    invoke-virtual {v2}, Lcom/ninja/engine/o000OooO$OooO00o;->OooO00o()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroidx/activity/result/ActivityResultRegistry;->OooO0OO(ILjava/lang/Object;)Z

    return-void
.end method
