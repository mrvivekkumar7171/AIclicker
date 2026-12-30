plugins {
    id("com.android.asset-pack")
}

assetPack {
    packName = "text_model_rec_cyrillic"
    dynamicDelivery {
        deliveryType = "on-demand"
    }
}
