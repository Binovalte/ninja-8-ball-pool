.class public Lcom/google/android/material/datepicker/OooO0o$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/OooO0o;->o00O0Ooo(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:I

.field public final synthetic OooOo00:Lcom/google/android/material/datepicker/OooO0o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/OooO0o;I)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0O0;->OooOo00:Lcom/google/android/material/datepicker/OooO0o;

    iput p2, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0O0;->OooOOoo:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0O0;->OooOo00:Lcom/google/android/material/datepicker/OooO0o;

    invoke-static {v0}, Lcom/google/android/material/datepicker/OooO0o;->o00O00o(Lcom/google/android/material/datepicker/OooO0o;)Landroidx/recyclerview/widget/RecyclerView;

    move-result-object v0

    iget v1, p0, Lcom/google/android/material/datepicker/OooO0o$OooO0O0;->OooOOoo:I

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->oooo00o(I)V

    return-void
.end method
