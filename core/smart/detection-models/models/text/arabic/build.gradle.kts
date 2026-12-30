plugins {
    id("com.android.asset-pack")
}

assetPack {
    packName = "text_model_rec_arabic"
    dynamicDelivery {
        deliveryType = "on-demand"
    }
}