package com.indivaragroup;

import com.indivaragroup.lambda.exam.interfacing.ExampleInterface;
import com.indivaragroup.lambda.exam.interfacing.ExampleParameterInterface;
import com.indivaragroup.lambda.exam.dto.ProductDto;

import java.util.ArrayList;
import java.util.List;
import java.util.function.*;

import static com.indivaragroup.lambda.exam.method.lazy.LazyExample.getLazyMethod;
import static com.indivaragroup.lambda.exam.method.lazy.NotLazyExample.getNormalNotLazyMethod;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main<T> {
    public static void main(String[] args) {
        ExampleInterface exampleInterface = new ExampleInterface() {
            @Override
            public void run() {
                System.out.println("hello ini dari anonymous class");
            }
        };

        ExampleInterface exampleInterface1 = () -> System.out.println("hallo ini dari lambda");

        exampleInterface.run();
        exampleInterface1.run();


        ExampleParameterInterface exampleParameterInterfaceUpperCase = (String exampleValue) -> exampleValue.toUpperCase();

        ExampleParameterInterface exampleParameterInterfaceLowerCase = (String exampleValue) -> exampleValue.toLowerCase();

        System.out.println(exampleParameterInterfaceUpperCase.runTransform("hello"));
        System.out.println(exampleParameterInterfaceLowerCase.runTransform("hello"));

        // Consumer
        Consumer<String> printer = (String name) -> System.out.println("halo " + name);
        printer.accept("budi");
        printer.accept("siti");

        // BiConsumer
        BiConsumer<String, Integer> info = (String name, Integer age) ->
                System.out.println(name + " berumur " + age + " tahun");

        info.accept("budi", 25);


        // Function
        Function<String, Integer> getLength = (String text) -> {
            return text.length();
        };
        System.out.println(getLength.apply("hello"));
        System.out.println(getLength.apply("edi"));
        Function<String, String> toUpper = name -> name.toUpperCase();
        System.out.println(toUpper.apply("budi"));
        Function<String, String> addGreeting = name -> "Halo, " + name + "!";
        Function<String, String> greetUpper = toUpper.andThen(addGreeting);
        System.out.println(greetUpper.apply("budi"));

        // Predicate
        Predicate<Integer> isEven = (num) -> num % 2 == 0;
        System.out.println(isEven.test(4));
        System.out.println(isEven.test(5));

        // Supplier
        Supplier<Integer> randomNum = () -> (int) (Math.random() * 100);
        System.out.println(randomNum.get());
        System.out.println(randomNum.get());


        // Lazy Method
        getNormalNotLazyMethod(args);
        getLazyMethod(args);
        System.out.println();



        // CHALLANGE 1

        // -- SKENARIO 1 BAGUS --
        List<ProductDto> etalase = new ArrayList<>();
        etalase.add(new ProductDto("Sempak Firaun", "Segitiga", "L", 30000, true));
        etalase.add(new ProductDto("Sempak boxer", "Belalai", "M", 45000, false));
        etalase.add(new ProductDto("Sempak lain", "biasa", "L", 15000, false));
        etalase.add(new ProductDto("Sempak crocodile", "Segitiga", "XL", 50000,true));
        etalase.add(new ProductDto("Bikini Polkadot", "Tipis", "M", 150000, true));
        etalase.add(new ProductDto("Bikini kotak kotak", "Tebal", "L", 200000, false));
        etalase.add(new ProductDto("Baju Renang Muslimah", "Tebal", "XL", 250000, true));


        // STEP 1 - Consumer
        System.out.println("step 1 skenario 1");
        Consumer<List<ProductDto>> displayCatalog = produkList -> {
            System.out.println("LIST PRODUK");
            for (ProductDto product : produkList) {
                System.out.println(product);
            }
        };
        displayCatalog.accept(etalase);
        System.out.println();

        // STEP 2 - Predicate
        System.out.println("step 2 skenario 1");
        Predicate<ProductDto> modelSegitiga = product -> product.getCategory().equalsIgnoreCase("Segitiga");
        Predicate<ProductDto> modelBelalai = product -> product.getCategory().equalsIgnoreCase("Belalai");
        System.out.println("MODEL SEMPAK PILIHAN BAGUS");
        for (ProductDto product : etalase) {
            if (modelSegitiga.test(product)) {
                System.out.println("model segitiga: " + product);
            } else if (modelBelalai.test(product)) {
                System.out.println("model belalai: " + product);
            }
        }
        System.out.println();

        // STEP 3 - BiPredicate
        System.out.println("step 3 skenario 1");
        ProductDto bagusSelectedUnderwear = null;

        BiPredicate<ProductDto, String> validateProduk = (product, size) -> product.getCategory().equalsIgnoreCase("segitiga") && product.getSize().equalsIgnoreCase(size);
        for (ProductDto product : etalase) {
            if (validateProduk.test(product, "L")) {
                System.out.println("INI SEMPAK KESUKAAN BAGUS: " + product);
                bagusSelectedUnderwear = product;
            }
        }
        System.out.println();

        // STEP 4 - Function
        System.out.println("step 4 skenario 1");
        Function<ProductDto, String> sempakPrice = product -> product.getName() + "-" + product.getPrice();
        for (ProductDto product : etalase) {
            if (validateProduk.test(product, "L")) {
                System.out.println("HARGA SEMPAK PILIHAN BAGUS " + sempakPrice.apply(product));
            }
        }

        // STEP 5 - BiFunction
        System.out.println("step 5 skenario 1");
        BiFunction<ProductDto, ProductDto, String> comparePrices = (p1, p2) -> {
            double difference = p2.getPrice() - p1.getPrice();
            return "selisih harga " + p1.getName() + " dan " + p2.getName() + " adalah: " + difference;
        };
        ProductDto sempakBelalai = etalase.get(1);
        System.out.println(comparePrices.apply(bagusSelectedUnderwear,sempakBelalai));
        System.out.println();

        // STEP 6 - Predicate
        System.out.println("step 6 - skenario 1");
        Predicate<ProductDto> isTrending = product -> product.isTrending();
        System.out.println("apakah harga sempak segitiga bakal naik? " + isTrending.test(bagusSelectedUnderwear));
        System.out.println();


        // STEP 7 - Supplier
        System.out.println("step 7 skenario 1");
        Supplier<ProductDto> bagusDecision = () -> etalase.get(1);
        Consumer<ProductDto> printReceipt = (product) -> {
            System.out.println("STRUK PEMBELIAN");
            System.out.println("nama: " + product.getName());
            System.out.println("kategori: " + product.getCategory());
            System.out.println("size: " + product.getSize());
            System.out.println("harga: Rp" + product.getPrice());

        };

        ProductDto finalProduct = bagusDecision.get();
        printReceipt.accept(finalProduct);
        System.out.println();


        // SKENARIO 2
        // STEP 1 - Predicate,Function
        System.out.println("step 1 skenario 2");
        Predicate<ProductDto> isThinMaterial = product -> product.getCategory().equalsIgnoreCase("Tipis");
        Function<List<ProductDto>, List<ProductDto>> filterThinProducts = allProducts -> {
            List<ProductDto> filteredList = new ArrayList<>();
            for (ProductDto product : allProducts) {
                if (isThinMaterial.test(product)) {
                    filteredList.add(product);
                }
            }
            return filteredList;
        };

        List<ProductDto> renaFilteredProducts = filterThinProducts.apply(etalase);
        System.out.println("produk tipis dan bahan ringan:");
        for (ProductDto product : renaFilteredProducts) {
            System.out.println(product.getName());
        }
        System.out.println();

        // STEP 2 - BiConsumer
        System.out.println("step 2 skenario 1");
        BiConsumer<ProductDto, String> storeSuggestion = (product, reason) -> {
            System.out.println("ini saran saya mbak rena: " + product.getName());
            System.out.println("alasannya: " + reason);
        };
        ProductDto suggestedProduct = renaFilteredProducts.get(0);
        storeSuggestion.accept(suggestedProduct, "bahannya ringan cocok buat yang sexy kaya rena ");
        System.out.println();


        // STEP 3 - Supplier, Consumer
        System.out.println("step 3 skenario 2");
        Supplier<ProductDto> finalRecommendation = () -> suggestedProduct;
        Consumer<ProductDto> renaTakesProduct = product -> {
            System.out.println("rena setuju dan mengambil barang: " + product.getName());
        };

        ProductDto renaFinalChoice = finalRecommendation.get();
        renaTakesProduct.accept(renaFinalChoice);
        System.out.println();


        // STEP 4 - Function,Consumer
        System.out.println("step 4 skenario 2");
        Function<ProductDto, Double> checkPrice = product -> product.getPrice();
        Consumer<String> displayDialog = text -> System.out.println(text);
        Double finalPrice = checkPrice.apply(renaFinalChoice);
        displayDialog.accept("rena bertanya: harganya berapa, pak?");
        displayDialog.accept("pemilik Toko: harganya Rp" + finalPrice + " mbak.");
        System.out.println();

    }

}