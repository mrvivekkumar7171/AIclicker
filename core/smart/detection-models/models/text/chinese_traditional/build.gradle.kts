plugins {
    id("com.android.asset-pack")
}

assetPack {
    packName = "text_model_rec_chinese_traditional"
    dynamicDelivery {
        deliveryType = "on-demand"
    }
}