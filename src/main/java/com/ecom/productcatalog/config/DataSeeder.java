//package com.ecom.productcatalog.config;
//
//
//import com.ecom.productcatalog.model.Category;
//import com.ecom.productcatalog.model.Product;
//import com.ecom.productcatalog.repository.CategoryRepository;
//import com.ecom.productcatalog.repository.ProductsRepository;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.Arrays;
//
//@Component
//public class DataSeeder implements CommandLineRunner {
//
//    public DataSeeder(ProductsRepository productsRepository, CategoryRepository categoryRepository) {
//        this.productsRepository = productsRepository;
//        this.categoryRepository = categoryRepository;
//    }
//
//    private final ProductsRepository productsRepository;
//    private final CategoryRepository categoryRepository;
//
//    @Override
//    public void run(String... args) throws Exception {
//        productsRepository.deleteAll();
//        categoryRepository.deleteAll();
//
//        //create categories
//        Category electronics = new Category();
//        electronics.setName("Electronics");
//
//        Category clothing= new Category();
//        clothing.setName("clothing");
//
//        Category home= new Category();
//        home.setName("Home and Kitchen");
//
//        categoryRepository.saveAll(Arrays.asList(electronics,home,clothing));
//
//        //Create Products
//        Product phone = new Product();
//        phone.setName("smartPhone");
//        phone.setDescription("Latest model smartphone with amazing features");
//        phone.setImageUrl("https://placehold.co/600x400");
//        phone.setPrice(699.99);
//        phone.setCategory(electronics);
//
//
//        Product laptop = new Product();
//        laptop.setName("Laptop");
//        laptop.setDescription("High-performance laptop for work and play");
//        laptop.setImageUrl("https://placehold.co/600x400");
//        laptop.setPrice(999.99);
//        laptop.setCategory(electronics);
//
//
//        Product jacket = new Product();
//        jacket.setName("Winter Jacket");
//        jacket.setDescription("Warm and cozy jacket for winter.");
//        jacket.setImageUrl("https://placehold.co/600x400");
//        jacket.setPrice(129.99);
//        jacket.setCategory(clothing);
//
//        Product blender = new Product();
//       blender.setName("Blender");
//        blender.setDescription("High-speed blenders for smoothies and more.");
//        blender.setImageUrl("https://placehold.co/600x400");
//        blender.setPrice(89.99);
//        blender.setCategory(home);
//
//        productsRepository.saveAll(Arrays.asList(phone,laptop,jacket,blender));
//
//
//
//    }
//}

//gpt code
package com.ecom.productcatalog.config;

import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.repository.CategoryRepository;
import com.ecom.productcatalog.repository.ProductsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductsRepository productsRepository;
    private final CategoryRepository categoryRepository;

    public DataSeeder(ProductsRepository productsRepository, CategoryRepository categoryRepository) {
        this.productsRepository = productsRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        productsRepository.deleteAll();
        categoryRepository.deleteAll();

        // Create categories
        Category electronics = new Category();
        electronics.setName("Electronics");

        Category clothing = new Category();
        clothing.setName("Clothing");

        Category home = new Category();
        home.setName("Home and Kitchen");

        categoryRepository.saveAll(Arrays.asList(electronics, clothing, home));

        // Create products
        Product phone = new Product();
        phone.setName("Smartphone");
        phone.setDescription("Latest model smartphone with amazing features");
        phone.setImageUrl("https://placehold.co/600x400");
        phone.setPrice(699.99);
        phone.setCategory(electronics);

        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setDescription("High-performance laptop for work and play");
        laptop.setImageUrl("https://placehold.co/600x400");
        laptop.setPrice(999.99);
        laptop.setCategory(electronics);

        Product jacket = new Product();
        jacket.setName("Winter Jacket");
        jacket.setDescription("Warm and cozy jacket for winter.");
        jacket.setImageUrl("https://placehold.co/600x400");
        jacket.setPrice(129.99);
        jacket.setCategory(clothing);

        Product blender = new Product();
        blender.setName("Blender");
        blender.setDescription("High-speed blenders for smoothies and more.");
        blender.setImageUrl("https://placehold.co/600x400");
        blender.setPrice(89.99);
        blender.setCategory(home);

        productsRepository.saveAll(Arrays.asList(phone, laptop, jacket, blender));
    }
}




