plugins {
    id("com.android.asset-pack")
}

assetPack {
    packName = "text_model_rec_devanagari"
    dynamicDelivery {
        deliveryType = "on-demand"
    }
}
