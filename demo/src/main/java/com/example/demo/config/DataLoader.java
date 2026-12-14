package com.example.demo.config;

import com.example.demo.DemoApplication;
import java.beans.BeanProperty;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
// import org.springframework.stereotype.Component;

import com.example.demo.model.Categories;
import com.example.demo.model.ProductImgs;
import com.example.demo.model.ProductVariants;
import com.example.demo.model.Products;
import com.example.demo.repo.CategoriesRepository;
import com.example.demo.repo.ProductRepository;
// import com.example.demo.repo;
import com.example.demo.repo.ProductVariantsRepo;

import tools.jackson.databind.ObjectMapper;

import org.springframework.context.annotation.Bean;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//Access the core of Springboot to send a Bean object and method to Inversion Control
@Configuration 
public class DataLoader {
 private static final Logger logger = LoggerFactory.getLogger(DataLoader.class);
// private final CommandLineRunner initProductCat;
// private final DemoApplication demoApplication;
// private final CategoriesRepository categoriesRepository;

//     DataLoader(CategoriesRepository categoriesRepository, DemoApplication demoApplication, CommandLineRunner initProductCat) {
//         this.categoriesRepository = categoriesRepository;
//         this.demoApplication = demoApplication;
//         this.initProductCat = initProductCat;
//     }

//Spring Inversion Control runs every bean function at startup
//passing in a Repository class for Product
@Bean
CommandLineRunner initProductCat(ProductRepository productRepo, CategoriesRepository categoryRepo, ProductVariantsRepo variantsRepo ) {
  
    //return a callback function
    return args -> {
        //check if table that the repository use is empty to prevent duplicate rows on restart
        if(productRepo.count() == 0){

            // *********Create The Products*********
            //create a new Product with the Products entity class
            //*****Women Products ****/
            Products womenCropTop = new Products("Dreamerz Long Sleeve Crop Top", "pairs full-length sleeves with a shortened hem that typically ends above the waist or near the midriff. This design balances arm coverage with a cropped silhouette, making it easy to style for casual outings, layering, or evenings out.",
                                 30.00, "DayDreamerz", "womens-tops");
            
             Products womenGarden = new Products("Dreamerz Garden Shirt", "Dig into your next planting project in comfort and style. Crafted from ultra-soft, breathable cotton, this Garden Shirt is built to keep you cool while you weed, water, and tend to your backyard oasis. Whether you’re pruning perennials or heading to the local farmers' market, its relaxed fit and nature-inspired design make it an effortless everyday favorite for any plant lover.", 
                40.00, "DayDreamerz", "womens-tops");   

             Products womenArtTee = new Products("Dreamerz Modern Art Tee", "a graphic t-shirt featuring contemporary, abstract, geometric, or sketchbook-inspired artwork that blends gallery aesthetics with everyday casual wear. Depending on the specific release, designs range from bold scribbles and retro color palettes to surrealist or minimalist prints on soft cotton fabrics", 
                35.00, "DayDreamerz", "womens-graphic");  

             Products womenPeaceTee = new Products("Skeleton Peace Tee", "a graphic t-shirt pairing skeleton imagery—often a skeleton hand flashing a peace sign or a full skeleton—with a relaxed, laid-back, or edgy aesthetic. Depending on the brand, styles range from minimalist black or ivory tees to garment-dyed vintage looks, western-inspired prints, or coastal/Halloween graphics.", 
                30.00, "DayDreamerz", "womens-graphic");   

             Products womenBeachShorts = new Products("Dreamerz Beach Shorts", "lightweight, quick-drying casual shorts designed for transitioning effortlessly between swimming, lounging on the sand, and everyday warm-weather activities. Unlike traditional athletic swimwear, they combine water-friendly performance fabrics with the relaxed look and pockets of standard casual shorts.", 
                25.00, "DayDreamerz", "womens-bottoms");   

             Products womenSkinny = new Products("Stretch Skinny Jeans", "close-fitting denim pants blended with elastic fibers—such as spandex, elastane, or Lycra—to add flexibility and ease of movement. They taper snugly from the hip and thigh down to a narrow ankle opening, offering a sleek silhouette with more give than traditional rigid denim", 
                30.00, "DayDreamerz", "womens-bottoms");   

             Products womenLeather = new Products("Dreamerz Leather Jacket", "a waist-length outer garment made from tanned animal hide—or synthetic alternatives—prized for its durability, wind resistance, and timeless style. Originally built as protective gear for early aviators and motorcyclists, it has evolved into a versatile wardrobe staple that molds to the wearer's body and develops a unique patina over time.", 
                50.00, "DayDreamerz", "womens-jackets");   

             Products womenBomber = new Products("Dreamerz Bomber Jacket", "Elevate your everyday layering with this classic bomber jacket. Cut in a relaxed, waist-length silhouette, it features a smooth front zip closure, durable ribbed-knit trims at the collar, cuffs, and hem to seal out the chill, and spacious side pockets. Effortlessly versatile, it pairs just as easily over a basic tee and denim as it does layered over a hoodie.", 
                50.00, "DayDreamerz", "womens-jackets");  

             Products womenHeels = new Products("Classic Pump Heels", "classic, slip-on women’s dress shoes characterized by a closed toe, a closed back, and a low-cut front (vamp) that exposes the top of the foot. Unlike sandals or Mary Janes, traditional pumps have no straps, laces, or buckles.", 
                60.00, "DayDreamerz", "womens-accessories-shoes");  

             Products womenGlasses = new Products("Light Glasses", "classic, slip-on women’s dress shoes characterized by a closed toe, a closed back, and a low-cut front (vamp) that exposes the top of the foot. Unlike sandals or Mary Janes, traditional pumps have no straps, laces, or buckles.", 
                60.00, "DayDreamerz", "womens-accessories-shoes");   

           
            //*****Men Products ******/
 Products menShortButton = new Products("Short Sleeve Button Up Shirt", "Stay cool and sharp in this short-sleeve button-up shirt. Featuring a crisp open collar, a full button-front closure, and a relaxed, straight hem, it pairs effortlessly with chinos or shorts for warm-weather outings.",
                                 40.00, "DayDreamerz", "mens-tops");

 Products menLongButton = new Products("Long Sleeve Button Up Shirt", "Crafted from breathable, lightweight cotton, this long-sleeve button-up shirt offers a timeless, polished silhouette. Designed with a structured collar, a full front button placket, buttoned barrel cuffs with sleeve plackets, and a gently curved hem for easy styling.",
                                 40.00, "DayDreamerz", "mens-tops");

 Products menGreatnessTee = new Products("Greatness Short Sleeve Tee", "Wear the mindset. The Greatness Short Sleeve Tee combines everyday comfort with a bold, ambitious edge. Crafted from ultra-soft, breathable cotton with a relaxed unisex fit, this tee is built to keep you comfortable whether you’re chasing goals, hitting the streets, or keeping it casual.",
                                 30.00, "DayDreamerz", "mens-graphics");

 Products menFlawlessTee = new Products("Flawless Short Sleeve Tee", "typically refers to a soft, everyday short-sleeve shirt designed for a clean fit and versatile wear, though exact cuts, fabrics, and graphics vary by brand.Often made from 100% combed/ring-spun cotton, cotton-polyester blends, cotton-modal, or lightweight moisture-wicking polyester depending on the maker.",
                                 30.00, "DayDreamerz", "mens-graphics");

 Products menShorts = new Products("Dreamerz Cargo Shorts", "knee-length, casual shorts distinguished by large, expandable patch pockets stitched onto the outer sides of the thighs. Originally adapted from 1940s military uniforms, they are designed for durability, ease of movement, and hands-free storage.",
                                 25.00, "DayDreamerz", "mens-bottoms");

 Products menJeans = new Products("Cool Slim Jeans", "Engineered for effortless movement and breathability, these jeans feature innovative cooling, moisture-wicking fabric that keeps you comfortable from morning commutes to late nights out. Cut with a modern, streamlined fit that sits comfortably below the waist and tapers gently from thigh to ankle, they give you a sharp, tailored look without feeling tight or restrictive. Woven with just the right amount of stretch, they move with you while holding their classic denim structure.",
                                 30.00, "DayDreamerz", "mens-bottoms");

 Products menJacket = new Products("Dreamerz Denim Jean Jacket", "a casual, waist- or hip-length coat made from durable cotton twill denim. Originating as rugged workwear in the late 19th to early 20th century, it has become a staple of everyday and western fashion.",
                                 50.00, "DayDreamerz", "mens-jackets");

 Products menHoodie = new Products("Dreamerz Misfits Hoodie", "a sweatshirt featuring graphics inspired by the iconic band, most often showcasing the classic Fiend Skull or band logo. Most styles come in black pullover or zip-up designs made from cotton or cotton-polyester blends with a hood and front pockets.",
                                 50.00, "DayDreamerz", "mens-jackets");

 Products menShoes = new Products("Dreamerz Leather Dress Shoes", "structured, formal, or smart-casual footwear crafted primarily from leather for professional settings, ceremonies, and tailored outfits. They balance a refined silhouette with durability and typically come in classic shades such as black, brown, burgundy, and tan",
                                 80.00, "DayDreamerz", "mens-accessories-shoes");

 Products menGlasses = new Products("Clean Clear Sunglasses", "Elevate your everyday look with these sleek, crystal-clear sunglasses. Designed with a minimalist transparent frame and smudge-free, high-definition lenses, this pair offers a fresh, modern aesthetic that complements any outfit without overwhelming your features.",
                                 15.00, "DayDreamerz", "mens-accessories-shoes");
 
  //*****Kids Products ******/
 Products kidsScooby = new Products("Cool Scooby-Doo Top", "Bring some retro cartoon nostalgia to your everyday wardrobe with this cool Scooby-Doo top! Featuring vibrant, eye-catching artwork of everyone’s favorite mystery-solving Great Dane, this piece is the ultimate throwback for fans of the classic Hanna-Barbera series.",
                                 20.00, "DayDreamerz", "kids-tops");

 Products kidsHearts = new Products("Full Of Hearts Top", "Bring a little extra love to their everyday wardrobe with the Full Of Hearts Top! Crafted from ultra-soft, breathable fabric, this playful shirt keeps kids comfortable through school days, playground adventures, and weekend outings. Featuring a charming all-over heart print and an easy, relaxed fit, it pairs effortlessly with jeans, leggings, or skirts for a sweet and cheerful look any day of the year.",
                                 20.00, "DayDreamerz", "kids-tops");

 Products kidsAvatar = new Products("Minecraft Avatar Tee", "Let your young builder show off their love for the Overworld with this fun, comfortable Minecraft Avatar T-shirt. Featuring vibrant, pixelated graphics inspired by classic in-game characters, this tee is ready for school days, gaming sessions, and weekend adventures alike.",
                                 15.00, "DayDreamerz", "kids-graphics");

 Products kidsLieTee= new Products("Boys Don’t Lie Tee", "A Boys Don't Lie kids tee typically pairs a playful or cheeky slogan with an everyday, kid-friendly cotton t-shirt cut for casual wear. Because Boys Don't Lie shirts vary widely by seller, design, and intended audience",
                                 15.00, "DayDreamerz", "kids-graphics");

 Products kidsSweats = new Products("Zoe Dreamerz Sweatpants", "Keep your little trendsetter cozy and stylish with these ultra-soft Flowers by Zoe sweatpants. Designed for all-day play, lounging, or casual outings, these joggers combine everyday comfort with the brand's signature playful aesthetic.",
                                 20.00, "DayDreamerz", "kids-bottoms");

 Products kidsShorts = new Products("UpUp DownDown Shorts", "Level up their everyday comfort with these official UpUpDownDown kids' shorts! Crafted from soft, breathable fabric with a flexible elastic waistband, these shorts are built for all-day play—whether they're grinding through their favorite video games or running around outside. Featuring bold, retro-inspired gaming graphics, they are an easy win for any young fan",
                                 15.00, "DayDreamerz", "kids-bottoms");

 Products kidsHoodie = new Products("Nice Wool Hoodie", "Cozy, Breathable, and Built for All-Day PlayKeep your little explorer comfortable in every season with our ultra-soft kids' wool hoodie. Crafted from fine, itch-free wool, this everyday essential naturally regulates body temperature—keeping them warm on chilly mornings and cool when active play heats up.",
                                 20.00, "DayDreamerz", "kids-jackets");

 Products kidsPuffer = new Products("Campus Puffer Jacket", "Keep them warm from the morning bell to afternoon recess with the Kids' Campus Puffer Jacket. Built for everyday school runs and weekend adventures, this lightweight coat delivers cozy, bulk-free insulation that lets kids run, climb, and play without feeling weighed down. A durable, water-resistant outer shell helps block brisk winds and light rain, while elasticated cuffs and a snug hood lock in body heat. Finished with easy-zip front closure and secure pockets for chilly hands or small treasures, it is the ultimate grab-and-go layer for crisp autumn mornings and cold winter days.",
                                 20.00, "DayDreamerz", "kids-jackets");

 Products kidsGlasses = new Products("Cool School Glasses", "Designed to keep up with active kids, these lightweight, flexible frames combine playground-tough durability with a look they actually be excited to put on every morning. Featuring a comfortable, stay-put fit that won't slip during gym class and impact-resistant lenses ready for classroom screens and outdoor adventures, these glasses turn everyday vision correction into their favorite new accessory",
                                 10.00, "DayDreamerz", "kids-accessories-shoes");

 Products kidsShoes = new Products("Free Hugs Vans Shoes", "Spread good vibes with every step in these playful Vans Kids sneakers featuring a fun Free Hugs design. Built with Vans' signature durable canvas/suede uppers, supportive padded collars, and classic rubber waffle outsoles, these shoes are made to keep up with all-day play. Easy to slip on and off, they add a cheerful, standout touch to any casual outfit.",
                                 30.00, "DayDreamerz", "kids-accessories-shoes");

 Products kidsHat = new Products("Racers Hat", "a motorsport-inspired cap—typically a baseball cap, snapback, or mesh-backed trucker hat—designed with bold racing graphics like checkered flags, stripes, flames, or team logos for everyday wear and race-day events",
                                 15.00, "DayDreamerz", "kids-accessories-shoes");



        
           // *********Create The Product Variants*********
           //each variant will take a Product object and insert the product's id into the product_id column
           ProductVariants womenCropTopVariant = new ProductVariants( womenCropTop, "black", "small", "", 5 );
           ProductVariants womenGardenVariant = new ProductVariants(womenGarden, "blue", "small", "", 5 );
           ProductVariants womenArtTeeVariant = new ProductVariants( womenArtTee , "black", "small", "", 5);
           ProductVariants womenPeaceVariant = new ProductVariants( womenPeaceTee , "black", "small", "", 5);
           ProductVariants womenBeachVariant = new ProductVariants( womenBeachShorts, "blue", "small", "", 5);
           ProductVariants womenSkinnyVariant = new ProductVariants( womenSkinny, "blue", "small", "", 5);
           ProductVariants womenLeatherVariant = new ProductVariants( womenLeather, "black", "small", "", 5);
           ProductVariants womenBomberVariant = new ProductVariants( womenBomber, "brown", "small", "", 5);
           ProductVariants womenHeelsVariant = new ProductVariants( womenHeels, "black", "small", "", 5);
           ProductVariants womenGlassesVariant = new ProductVariants( womenGlasses, "black", "small", "", 5);

           //Men Variants
        ProductVariants menShortBtnVariant = new ProductVariants( menShortButton, "yellow", "small", "", 5 );
        ProductVariants menLongBtnVariant = new ProductVariants( menLongButton, "navy", "small", "", 5 );
        ProductVariants menGreatnessVariant = new ProductVariants( menGreatnessTee, "black", "small", "", 5 );
        ProductVariants menFlawlessVariant = new ProductVariants( menFlawlessTee, "black", "small", "", 5 );
        ProductVariants menShortsVariant = new ProductVariants( menShorts, "grey", "small", "", 5 );
        ProductVariants menJeansVariant = new ProductVariants( menJeans, "blue", "small", "", 5 );
        ProductVariants menJackVariant = new ProductVariants( menJacket, "blue", "small", "", 5 );
        ProductVariants menHoodieVariant = new ProductVariants( menHoodie, "black", "small", "", 5 );
        ProductVariants menShoesVariant = new ProductVariants( menShoes, "brown", "small", "", 5 );
        ProductVariants menGlassesVariant = new ProductVariants( menGlasses, "black", "small", "", 5 );
          
        //Kids Variants
         ProductVariants kidsScoobyVariant = new ProductVariants(kidsScooby, "brown", "small", "", 5 );
         ProductVariants kidsHeartsVariant = new ProductVariants(kidsHearts, "red", "small", "", 5 );
         ProductVariants kidsAvatarVariant = new ProductVariants(kidsAvatar, "grey", "small", "", 5 );
         ProductVariants kidsLieVariant = new ProductVariants(kidsLieTee, "black", "small", "", 5 );
         ProductVariants kidsSweatsVariant = new ProductVariants(kidsSweats, "brown", "small", "", 5 );
         ProductVariants kidsShortsVariant = new ProductVariants(kidsShorts, "black", "small", "", 5 );
         ProductVariants kidsHoodieVariant = new ProductVariants(kidsHoodie, "brown", "small", "", 5 );
         ProductVariants kidsPufferVariant = new ProductVariants(kidsPuffer, "green", "small", "", 5 );
         ProductVariants kidsGlassesVariant = new ProductVariants(kidsGlasses, "green", "small", "", 5 );
         ProductVariants kidsShoesVariant = new ProductVariants(kidsShoes, "black", "small", "", 5 );
         ProductVariants kidsHatVariant = new ProductVariants(kidsHat, "black", "small", "", 5 );

        



            // *********Create Categories*********
            //Create a new Category with the Categories entity class
            //since we are using Long for our type of data for ids, we need to add L at the end of number
            //just a hint for the Java complier to treat it as a Long. ex 1L
            //use null for our main Categories parent_id
            Categories womenCat = new Categories(null, "women", "womens");
            Categories menCat = new Categories(null, "men", "men");
            Categories kidCat = new Categories(null, "kids", "kids");

            //Sub categories
            //Women Sub Cat.
            Categories womenTopCat = new Categories(1L, "Women's Tops", "womens-tops");
            Categories womenGraphicCat = new Categories(1L, "Women's Graphics", "womens-graphics");
            Categories womenBottomCat = new Categories(1L, "Women's Bottoms", "womens-bottoms");
            Categories womenJackCat = new Categories(1L, "Women's Jackets", "womens-jackets");
            Categories womenAccCat = new Categories(1L, "Women's Accessories", "womens-accessories-shoes");

            //Men Sub Cat.
            Categories menTopCat = new Categories(2L, "Men's Tops", "mens-tops");
            Categories menGraphicCat = new Categories(2L, "Men's Graphics", "mens-graphics");
            Categories menBottomCat = new Categories(2L, "Men's Bottoms", "mens-bottoms");
            Categories menJackCat = new Categories(2L, "Men's Jackets", "mens-jackets");
            Categories menAccCat = new Categories(2L, "Men's Accessories", "mens-accessories-shoes");

            //Kids Sub Cat.
            Categories kidsTopCat = new Categories(3L, "Kids Tops", "kids-tops");
            Categories kidsGraphicCat = new Categories(3L, "Kids Graphics", "kids-graphics");
            Categories kidsBottomCat = new Categories(3L, "Kids Bottoms", "kids-bottoms");
            Categories kidsJackCat = new Categories(3L, "Kids Jackets", "kids-jackets");
            Categories kidsAccCat = new Categories(3L, "Kids Accessories", "kids-accessories-shoes");

 
     // *********Create The Images*********
     ProductImgs womenCropTopImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795108957/photo-1530981785497-a62037228fe9_gsgs8w.avifull", 0);
     ProductImgs womenGardenImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795108998/photo-1767687717825-5e15c8626c87_p5ectw.avif", 0);
     ProductImgs  womenArtTeeImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795144266/photo-1738636591539-18fe0e351c0d_uiam5o.avif", 0);
     ProductImgs  womenPeaceTeeImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795109075/photo-1503342217505-b0a15ec3261c_ai1bc7.avif", 0);
     ProductImgs  womenBeachShortsImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795109114/photo-1691315909393-c5c91e22760f_zs2isq.avif", 0);
     ProductImgs  womenSkinnyImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795109136/photo-1475178626620-a4d074967452_jerfad.avif", 0);
     ProductImgs womenLeatherImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795109166/photo-1615397815341-bb06f6d55c94_luhpij.avif", 0);
     ProductImgs womenBomberImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795109365/photo-1615233500570-c5d7576b4262_hbgj0e.avif", 0);
     ProductImgs womenHeelsImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795109386/photo-1775202192060-b16d3fe9d260_ghlsnd.avif", 0);
     ProductImgs womenGlassesImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795109413/photo-1524255684952-d7185b509571_eroecg.avif", 0);

     ProductImgs menShortButtonImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795112138/premium_photo-1683140431958-31505d0fd1ff_ul1xtl.avif", 0);
     ProductImgs menLongButtonImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795112244/photo-1740711152088-88a009e877bb_fiqtap.avif", 0);
     ProductImgs menGreatnessTeeImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795112308/photo-1790522509525-b9cd764aedc9_uq1zgj.avif", 0);
     ProductImgs menFlawlessTeeImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795112347/photo-1775817104298-522393e1d72b_vcdzfo.avif", 0);
     ProductImgs menShortsImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795112404/photo-1740512922260-543b1b83c986_lsc30s.avif", 0);
     ProductImgs menJeansImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795112418/photo-1511196044526-5cb3bcb7071b_rkbzld.avif", 0);
     ProductImgs menJacketImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795112486/photo-1555583743-991174c11425_jgkgwo.avif", 0);
     ProductImgs menHoodieImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1796141033/IMG_1688_emxcqj.jpg", 0);
     ProductImgs menShoesImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795112583/photo-1632477575277-ade91dd5d8d5_syx0cq.avif", 0);
     ProductImgs menGlassesImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795112596/premium_photo-1672239496290-5061cfee7ebb_ctjgus.avif", 0);
     
     ProductImgs kidsScoobyImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795118471/photo-1758782213532-bbb5fd89885e_krmofg.avif", 0);
     ProductImgs kidsHeartsImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795118490/photo-1655555087157-17bf84d99dc6_mhn7iw.avif", 0);
     ProductImgs kidsAvatarImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795118509/photo-1698326014519-43829cc642ae_ylpsj6.avif", 0);
     ProductImgs kidsLieTeeImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795118535/photo-1668717423044-41767bb7efad_l0h9bl.avif", 0);
     ProductImgs kidsSweatsImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795118582/photo-1607454317233-28962e07083a_bv5qig.avif", 0);
     ProductImgs kidsShortsImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795118637/photo-1604482858862-1db908a653e4_crlnds.avif", 0);
     ProductImgs kidsHoodieImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795118679/premium_photo-1675183713626-81e6de4552e1_o8girg.avif", 0);
     ProductImgs kidsPufferImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795118819/photo-1591851395349-6d8c2fe76e24_zwqhdd.avif", 0);
     ProductImgs kidsGlassesImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795118844/photo-1594918794521-a0c01cdff8c0_sa5amt.avif", 0);
     ProductImgs kidsShoesImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795118861/photo-1636130748629-655be0c60041_uyzxr5.avif", 0);
     ProductImgs kidsHatImg = new ProductImgs("https://res.cloudinary.com/dvautsiyv/image/upload/v1795118883/photo-1787889816909-1514d9fb5fd7_z8vx0g.avif", 0);

  




//Link Images to the Product
//**Women ** */
womenCropTop.addImages(womenCropTopImg);

womenGarden.addImages(womenGardenImg);
 womenArtTee.addImages(womenArtTeeImg);
womenPeaceTee.addImages(womenPeaceTeeImg);
womenBeachShorts.addImages(womenBeachShortsImg);
womenSkinny.addImages(womenSkinnyImg);
womenLeather.addImages(womenLeatherImg );
womenBomber.addImages(womenBomberImg);
womenHeels.addImages(womenHeelsImg);
womenGlasses.addImages(womenGlassesImg);
//**Men ** */
menShortButton.addImages(menShortButtonImg);
menLongButton.addImages(menLongButtonImg);
menGreatnessTee.addImages(menGreatnessTeeImg);
menFlawlessTee.addImages(menFlawlessTeeImg);
menShorts.addImages(menShortsImg);
menJeans.addImages(menJeansImg);
menJacket.addImages(menJacketImg);
menHoodie.addImages(menHoodieImg);
menShoes.addImages(menShoesImg);
menGlasses.addImages(menGlassesImg);
//**Kids ** */
kidsScooby.addImages(kidsScoobyImg);
kidsHearts.addImages(kidsHeartsImg);
kidsAvatar.addImages(kidsAvatarImg);
kidsLieTee.addImages(kidsLieTeeImg);
kidsSweats.addImages(kidsSweatsImg);
kidsShorts.addImages(kidsShortsImg);
kidsHoodie.addImages(kidsHoodieImg);
kidsPuffer.addImages(kidsPufferImg);
kidsGlasses.addImages(kidsGlassesImg);
kidsShoes.addImages(kidsShoesImg);
kidsHat.addImages(kidsHatImg);

            //*****Add and link the Product Variants to the Products******

              //add the varaiant to the product
            // womenCropTop.addVariant(womenCropTopVariant);
            // womenGarden.addVariant(womenGardenVariant);

            //*****Add and link the Product to the Category******
           //We need to add our Products to the product_categories list for each category created.
           //this link the product to the category's collection
            womenTopCat.addAllProducts(womenCropTop, womenGarden);
            womenGraphicCat.addAllProducts(womenArtTee, womenPeaceTee);
            womenBottomCat.addAllProducts(womenBeachShorts, womenSkinny);
            womenJackCat.addAllProducts(womenLeather, womenBomber);
            womenAccCat.addAllProducts(womenHeels, womenGlasses);

            //Men Products linked to men sub categories
            menTopCat.addAllProducts(menShortButton, menLongButton);
            menGraphicCat.addAllProducts(menGreatnessTee, menFlawlessTee);
            menBottomCat.addAllProducts(menShorts, menJeans);
           menJackCat.addAllProducts( menJacket, menHoodie);
           menAccCat.addAllProducts(menShoes, menGlasses);

            //Kids Products linked to kids sub categories
            kidsTopCat.addAllProducts(kidsScooby, kidsHearts);
            kidsGraphicCat.addAllProducts(kidsAvatar, kidsLieTee);
            kidsBottomCat.addAllProducts(kidsSweats, kidsShorts);
            kidsJackCat.addAllProducts(kidsHoodie, kidsPuffer);
            kidsAccCat.addAllProducts(kidsGlasses, kidsShoes, kidsHat);
            

//            ObjectMapper mapper = new ObjectMapper();
// logger.info("Testing {}", mapper.writeValueAsString(womenTopCat));

           
            //We need to save/add each new category object to the database.
            //Instead of using save() and saving an object one by one.
            //place all objects/entity inside an collection using  List.of()
            //use saveAll repository method that will iterate over and save each object.
            List<Categories> newCategories = List.of(womenCat, menCat, kidCat);
            categoryRepo.saveAll(newCategories);

            //Make the collection for all sub categories
             List<Categories> newSubCategories = List.of(womenTopCat, womenGraphicCat, womenBottomCat, womenJackCat, womenAccCat,
                menTopCat, menGraphicCat, menBottomCat, menJackCat, menAccCat, kidsTopCat, kidsGraphicCat,
                kidsBottomCat, kidsJackCat, kidsAccCat);
             //Save all sub categories to the database.
            categoryRepo.saveAll(newSubCategories);

           
    //We need to save/add the Varaints object to the database  
    List<ProductVariants> womenProductVar = List.of(womenCropTopVariant, womenGardenVariant, womenArtTeeVariant, womenPeaceVariant, womenBeachVariant, womenSkinnyVariant,
        womenLeatherVariant, womenBomberVariant, womenHeelsVariant, womenGlassesVariant);

    List<ProductVariants> menProductVar = List.of(menShortBtnVariant,menLongBtnVariant, menGreatnessVariant , menFlawlessVariant, menShortsVariant, menJeansVariant,
        menJackVariant, menHoodieVariant, menShoesVariant, menGlassesVariant);

    List<ProductVariants> kidsProductVar = List.of(kidsScoobyVariant, kidsHeartsVariant ,  kidsAvatarVariant , kidsLieVariant, kidsSweatsVariant,
        kidsShortsVariant, kidsHoodieVariant,  kidsPufferVariant, kidsGlassesVariant, kidsShoesVariant, kidsHatVariant);
       
    variantsRepo.saveAll(womenProductVar);            
    variantsRepo.saveAll(menProductVar);            
    variantsRepo.saveAll(kidsProductVar);  
   


//   variantsRepo.save(womenCropTopVariant);
//  variantsRepo.save(womenGardenVariant);


        //since we added the product to the category, the product will be saved automatically under the category object
        //takes a single entity object (not null) and returns the saved, managed instance of that object.
  // categoryRepo.save(womenCat);
            // categoryRepo.save(menCat);
            // categoryRepo.save(kidCat);

              // categoryRepo.save(womenTopCat);
            // categoryRepo.save(womenTopCat);
            // categoryRepo.save(womenTopCat);
        }
    };
}


// @Bean
// CommandLineRunner initImages(ProductRepository repository) {
//     //return a callback function
//     return args -> {
//         //check if table that the repository use is empty to prevent duplicate rows on restart
//         if(repository.count() == 0){
//             // takes a single entity object (not null) and returns the saved, managed instance of that object.
//             repository.save(new Products("Black T-Shirt Day Dreamer", "Stay comfortable and stylish with these", 49, "DayDreamerz", "mens-tops"));
//         }
//     };
// }



}
