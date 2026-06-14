from django.urls import path
from produits import views

urlpatterns = [
    path('', views.liste_produits, name='liste_produits'),
    path('produit/<int:pk>/', views.detail_produit, name='detail_produit'),
    path('produit/ajouter/', views.ajouter_produit, name='ajouter_produit'),
    path('produit/<int:pk>/modifier/', views.modifier_produit, name='modifier_produit'),
    path('produit/<int:pk>/supprimer/', views.supprimer_produit, name='supprimer_produit'),
]
