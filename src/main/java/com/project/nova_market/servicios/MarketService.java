package com.project.nova_market.servicios;

import com.project.nova_market.entidades.tienda.*;
import com.project.nova_market.entidades.usuario.MarketUser;
import com.project.nova_market.repositorios.CategoryRepository;
import com.project.nova_market.repositorios.ProductRepository;
import com.project.nova_market.repositorios.PurchaseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MarketService {
    /// Repositorio
    private final ProductRepository productRepository;
    private final PurchaseRepository purchaseRepository;
    private final CategoryRepository categoryRepository;

    public MarketService(ProductRepository productRepository, PurchaseRepository purchaseRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.purchaseRepository = purchaseRepository;
        this.categoryRepository = categoryRepository;
    }

    /// Carrito de compras
    @Transactional
    public void addToKart(MarketUser user, Long idProduct) {
        MarketProduct product = productRepository.findById(idProduct).orElse(null);
        if (product == null) throw new IllegalArgumentException("El producto no existe");

        if (!product.getActive()) throw new IllegalArgumentException("El producto no está disponible");

        if (product.getStock() <= 0) throw new IllegalArgumentException("Stock agotado");

        if (product.getUser().getIdUser().equals(user.getIdUser()))
            throw new IllegalArgumentException("No puedes comprar tu propio producto");

        if (addToExisting(user,product,1,PurchaseStatus.PENDING)) return;

        MarketPDetails pDetails = new MarketPDetails();
        pDetails.initDetail(1);

        MarketPurchase purchase = new MarketPurchase();
        purchase.initPurchase(user,product,pDetails);

        purchaseRepository.save(purchase);
    }

    @Transactional
    public void setCount(MarketUser user, Long idProduct, Integer count) {
        if (count == null || count < 1) throw new IllegalArgumentException("Cantidad inválida");

        MarketProduct product = productRepository.findById(idProduct)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        MarketPurchase purchase = purchaseRepository
                .findByUserAndProductAndPDetails_Status(user, product, PurchaseStatus.PENDING)
                .orElseThrow(() -> new RuntimeException("Compra no encontrada"));

        if (!product.getActive()) throw new IllegalArgumentException("El producto no está disponible");
        if (count > product.getStock()) throw new IllegalArgumentException("Stock insuficiente");

        purchase.getpDetails().setCount(count);
    }

    @Transactional
    public void pay(MarketUser user, Long idProduct) {
        MarketProduct product = productRepository.findById(idProduct)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        MarketPurchase purchase = purchaseRepository
                .findByUserAndProductAndPDetails_Status(user,product,PurchaseStatus.PENDING)
                .orElseThrow(() -> new IllegalArgumentException("Compra no encontrada"));

        int count = purchase.getpDetails().getCount();

        if (!product.getActive()) throw new IllegalArgumentException("El producto no está disponible");
        if (count > product.getStock()) throw new IllegalArgumentException("Stock insuficiente");

        product.setStock(product.getStock() - count);
        MarketPDetails details = purchase.getpDetails();
        details.setPrice(product.getPrice());
        details.setStatus(PurchaseStatus.COMPLETED);
        details.setPurchaseDate(LocalDate.now());
    }

    public List<MarketPurchase> getKart(MarketUser user) {
        return purchaseRepository.findByUserAndPDetails_Status(user,PurchaseStatus.PENDING);
    }

    public List<MarketPurchase> getHistory(MarketUser user) {
        return purchaseRepository.findByUserAndPDetails_Status(user,PurchaseStatus.COMPLETED);
    }

    public BigDecimal totalFrom(List<MarketPurchase> purchases) {
        BigDecimal total = BigDecimal.valueOf(0);
        for (MarketPurchase p: purchases) total = total.add(p.getSubtotal());
        return total;
    }

    /// Productos
    public long countProducts() {
        return productRepository.count();
    }

    public long countActiveProducts() {
        return productRepository.countByActiveTrue();
    }

    public long countInactiveProducts() {
        return productRepository.countByActiveFalse();
    }

    @Transactional
    public MarketProduct registerProduct(MarketProduct product) {
        return productRepository.save(product);
    }

    @Transactional
    public void deleteProduct(Long idProduct, MarketUser user) {
        MarketProduct product = productRepository.findById(idProduct)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado."));
        if (!product.getUser().getIdUser().equals(user.getIdUser()))
            throw new IllegalArgumentException("No puedes eliminar este producto.");
        product.setActive(false);
    }

    @Transactional
    public void toggleProduct(Long idProduct) {
        MarketProduct product = productRepository.findById(idProduct)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
        product.setActive(!product.getActive());
    }

    @Transactional
    public void toggleOutstanding(Long idProduct) {
        MarketProduct product = productRepository.findById(idProduct)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
        product.setOutstanding(!product.getOutstanding());
    }

    public MarketProduct getProduct(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public List<MarketProduct> getSells(MarketUser user) {
        return productRepository.findByUserAndActiveTrue(user);
    }

    public List<MarketProduct> listProducts() {
        return productRepository.findByActiveTrue();
    }

    public List<MarketProduct> listInactiveProducts() {
        return productRepository.findByActiveFalse();
    }

    public List<MarketProduct> listAllProducts() {
        return productRepository.findAll();
    }

    public List<MarketProduct> listProductsByCategory(Integer idCategory) {
        return productRepository.findByCategory_IdCategoryAndActiveTrue(idCategory);
    }

    public List<MarketProduct> listOutstandingProducts() {
        return productRepository.findByOutstandingTrueAndActiveTrue();
    }

    /// Búsqueda
    public List<MarketProduct> listProductsByString(String string) {
        return listProductsByString(string,listProducts());
    }

    public List<MarketProduct> listProductsByString(String string, List<MarketProduct> products) {

        String query = string.trim().toLowerCase();

        List<MarketProduct> byName = new ArrayList<>();
        List<MarketProduct> byDescription = new ArrayList<>();

        for (MarketProduct product : products) {
            if (product.getName().toLowerCase().contains(query))
                byName.add(product);
            else if (product.getDescription() != null &&
                    product.getDescription().toLowerCase().contains(query)) {
                byDescription.add(product);
            }
        }

        byName.addAll(byDescription);
        return byName;
    }

    /// Categorías
    public MarketCategory getCategory(Integer id) {
        return categoryRepository.findById(id).orElse(null);
    }

    public void createCategory(String name) {
        categoryRepository.save(new MarketCategory(name));
    }

    public List<MarketCategory> listCategories() {
        return categoryRepository.findAll();
    }

    public boolean categoryExistsByName(String name) {
        return categoryRepository.existsByName(name);
    }

    /// Auxiliar
    private boolean addToExisting(MarketUser user, MarketProduct product, Integer count, PurchaseStatus status) {
        Optional<MarketPurchase> existing = purchaseRepository
                .findByUserAndProductAndPDetails_Status(user,product,status);

        if (existing.isPresent()) {
            MarketPDetails details = existing.get().getpDetails();
            details.setCount(details.getCount() + count);
            details.setPurchaseDate(LocalDate.now());
            return true;
        }

        return false;
    }
}
