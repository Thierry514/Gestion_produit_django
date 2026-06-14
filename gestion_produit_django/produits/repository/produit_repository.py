from produits.models import Produit

class ProduitRepository:
    def find_all(self):
        return Produit.objects.all()

    def find_by_id(self, pk):
        return Produit.objects.get(pk=pk)

    def save(self, produit):
        produit.save()
        return produit

    def delete(self, pk):
        Produit.objects.filter(pk=pk).delete()

    def exists(self, pk):
        return Produit.objects.filter(pk=pk).exists()
