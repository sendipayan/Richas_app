package com.example.data

import com.example.R
import com.example.model.CartItem
import com.example.model.NotificationItem
import com.example.model.OrderRecord
import com.example.model.Product
import com.example.model.ProductCategory
import com.example.model.ProductImage

object RichasCatalog {

    const val PROMO_BANNER_URL =
        "https://lh3.googleusercontent.com/aida/ALJJyrDAggPDC3dvgNzJP48j_ILwhoB0FUGlxr8oWc-dMbbh8LszLjrj2si7Qz_kuBXgrZiVCGZ9jdnRzlrSumZoxPbwOVbT8XurcyWBzv63Hr_kE8UUAMbvIE2XqhKb5UUMZINIwVFfIzDgnRhVvFM3Ug0nLmG4tObGRJi3urapwd5Gict_ZGcbbuyOzzNGgNjJlsw4Ie4v4HtVNgjbUvPdao_YVNac2s5JjTtE9aKVwruSHt_w3n9FYPtsK1CS"

    val products: List<Product> = listOf(
        Product(
            id = "merino_crewneck",
            name = "Merino Crewneck",
            subtitle = "Burgundy Wool",
            category = ProductCategory.KNITWEAR,
            price = 128.00,
            originalPrice = 165.00,
            rating = 4.8,
            reviewCount = 94,
            description = "Fine-gauge extrafine merino knit with clean ribbed cuffs and a relaxed shoulder drape. Designed for effortless layering from crisp mornings to candlelit dinners.",
            fabricAndCare = "100% Australian Extrafine Merino Wool · Hand wash cold, dry flat",
            sizes = listOf("XS", "S", "M", "L", "XL"),
            colorName = "Muted Burgundy",
            image = ProductImage.RemoteUrl(
                url = "https://lh3.googleusercontent.com/aida/ALJJyrBAUakcSDWmbykK3Ohz_rYdm2uE7nVUC3ZvllgBC0qeHVPBXYk62NmRDxwqdmMknKge5oJ9Q9OKrZse6aC_Lyhb3TSe2UKMlSsJpjj9rKQ1qwfyjazQ2dKhvQgooSHw14JVvSLhMVLLf680gOgfF0WmtMU4Gm6j1Wh3qOfyOvnQLW3ypAfXXVehd3u-U-AUdjApScpY-LYmdwvwmKWnaVO4dB_TOTrtLmvqg_RwcxDEd7DxI4Xux0Nl5VCw3PIWWXwS",
                fallbackRes = R.drawable.img_wool_overcoat,
            ),
            isAutumnEdit = true,
            isRecommended = true,
        ),
        Product(
            id = "linen_overshirt",
            name = "Linen Overshirt",
            subtitle = "Warm Oatmeal",
            category = ProductCategory.OUTERWEAR,
            price = 145.00,
            originalPrice = null,
            rating = 4.7,
            reviewCount = 62,
            description = "Heavyweight Belgian linen overshirt finished with horn buttons and twin chest pockets. Structured enough to wear as a transitional jacket.",
            fabricAndCare = "100% Heavyweight Belgian Linen · Gentle machine wash cold",
            sizes = listOf("XS", "S", "M", "L"),
            colorName = "Warm Oatmeal",
            image = ProductImage.RemoteUrl(
                url = "https://lh3.googleusercontent.com/aida/ALJJyrAsXZwxSpfTPbYz4Ra8vy-0sd-S1bJsooWdPdOX6EMcMrVMpjVuw5Dwip1Bjr_umCzUHJxPYeeDGkAdY2Nb4JHSwJbNdJX9985fRIscVKAsHRhRxJG2eBKPU8mLyZiahqifhBgVQa5YS3lN3c_4sIPq2FbmtkLrPJvZ_qFPy_9mAoBOo9_n4VGi-Oy5q2GyX9SufFRTJyyioQDCBiYut9r6u0XnKnBweFyEWDdzrAqp8ObAy8WQP8nGk2_DqAbCcFKy",
                fallbackRes = R.drawable.img_wool_overcoat,
            ),
            isAutumnEdit = false,
            isRecommended = true,
        ),
        Product(
            id = "oxblood_tote",
            name = "Oxblood Tote",
            subtitle = "Full-Grain Leather",
            category = ProductCategory.BAGS,
            price = 185.00,
            originalPrice = 220.00,
            rating = 4.9,
            reviewCount = 128,
            description = "Architectural everyday tote hand-stitched from vegetable-tanned Italian calfskin with brushed brass hardware and an interior suede zip pocket.",
            fabricAndCare = "100% Full-Grain Italian Leather · Condition seasonally",
            sizes = listOf("One Size"),
            colorName = "Deep Oxblood",
            image = ProductImage.RemoteUrl(
                url = "https://lh3.googleusercontent.com/aida/ALJJyrCz9dQHQTQh45AElZt61nnLEcQEo_Iv1hLOeapTvyBnxoo1cEMgxssp3cObhwVeTkvBDAbwYaQIiqPbpjC6XwdHHrGxjccxMqocadq1UEbAdfoQB3cAbCWg6FOoGqRnUEa9LPg6fpfYFQL_HzyWt6GH7SqrER7eHrhOMWwOTgjdVLbhjKbvMQvZQ4x3WHx4-jHGaRiNUaCleJDR6eEk8kjbgJLa4St_z24c7b_nhEaPOGdZHyD7UfCTb7Jck3Y4",
                fallbackRes = R.drawable.img_silk_scarf,
            ),
            isAutumnEdit = true,
            isRecommended = true,
        ),
        Product(
            id = "pleated_trousers",
            name = "Pleated Trousers",
            subtitle = "Espresso Wool",
            category = ProductCategory.KNITWEAR,
            price = 162.00,
            originalPrice = 195.00,
            rating = 4.6,
            reviewCount = 51,
            description = "High-waisted double-pleated trousers tailored in fluid Italian virgin wool flannel with a softly tapered leg and horn button closure.",
            fabricAndCare = "100% Virgin Wool Flannel · Dry clean only",
            sizes = listOf("XS", "S", "M", "L", "XL"),
            colorName = "Espresso",
            image = ProductImage.RemoteUrl(
                url = "https://lh3.googleusercontent.com/aida/ALJJyrBoCOxQibCmcjxXSfBy38TPQ-OWQ94uVPo2w416dvGn82FQwAVAmm1UfT2AQx5CC-TQupAextQTT1kopYkNLnRAEGuqNdJ5u1BMGaiuJMyB-dHHEefsdR2066fDw1pVkDNxLs70ZLQN-zrGKnReHicriid7fa2A3pp4na5bE-GGWnE8yS31N5CUYCymGK1vCYlKvKnydRvITzbeL9LG6-vmfM9_AODJKbhgoJ-6sPsCiQtsoMzAmNJRuUI",
                fallbackRes = R.drawable.img_wool_overcoat,
            ),
            isAutumnEdit = true,
            isRecommended = true,
        ),
        Product(
            id = "camel_wool_overcoat",
            name = "Tailored Overcoat",
            subtitle = "Camel Double-Faced Wool",
            category = ProductCategory.OUTERWEAR,
            price = 340.00,
            originalPrice = 420.00,
            rating = 4.9,
            reviewCount = 77,
            description = "Unlined hand-finished double-faced wool overcoat with notch lapels, welt pockets, and a timeless knee-length silhouette.",
            fabricAndCare = "90% Virgin Wool, 10% Cashmere · Specialist dry clean",
            sizes = listOf("XS", "S", "M", "L"),
            colorName = "Warm Camel",
            image = ProductImage.LocalDrawable(R.drawable.img_wool_overcoat),
            isAutumnEdit = true,
            isRecommended = false,
        ),
        Product(
            id = "mulberry_silk_scarf",
            name = "Geometric Silk Scarf",
            subtitle = "Rosewood Mulberry Silk",
            category = ProductCategory.SILK,
            price = 92.00,
            originalPrice = null,
            rating = 4.8,
            reviewCount = 43,
            description = "Square twill scarf printed in Richas' archival geometric border motif with hand-rolled edges on luminous mulberry silk.",
            fabricAndCare = "100% Grade-6A Mulberry Silk Twill · Dry clean or cool steam",
            sizes = listOf("70 × 70 cm", "90 × 90 cm"),
            colorName = "Rosewood & Ivory",
            image = ProductImage.LocalDrawable(R.drawable.img_silk_scarf),
            isAutumnEdit = true,
            isRecommended = false,
        ),
    )

    val initialFavorites: Set<String> = setOf("oxblood_tote")

    val initialCart: List<CartItem> = listOf(
        CartItem(
            product = products[0], // Merino Crewneck
            selectedSize = "M",
            quantity = 1,
        ),
        CartItem(
            product = products[2], // Oxblood Tote
            selectedSize = "One Size",
            quantity = 1,
        ),
    )

    val initialNotifications: List<NotificationItem> = listOf(
        NotificationItem(
            id = "notif_1",
            title = "Autumn Edit is Live",
            body = "Save up to 25% on tailored merino knitwear and camel outerwear with code AUTUMN25.",
            timestamp = "2h ago",
            isUnread = true,
        ),
        NotificationItem(
            id = "notif_2",
            title = "Oxblood Tote Back in Stock",
            body = "Your saved Full-Grain Leather Tote is available for complimentary express dispatch.",
            timestamp = "Yesterday",
            isUnread = true,
        ),
        NotificationItem(
            id = "notif_3",
            title = "Atelier Care Guide",
            body = "Discover how to brush, air, and store natural wool pieces between seasons.",
            timestamp = "3d ago",
            isUnread = false,
        ),
    )

    val initialOrders: List<OrderRecord> = listOf(
        OrderRecord(
            orderNumber = "RCH-4821",
            dateLabel = "Nov 18, 2026",
            itemCount = 2,
            totalAmount = 273.00,
            status = "Delivered",
        ),
    )
}
