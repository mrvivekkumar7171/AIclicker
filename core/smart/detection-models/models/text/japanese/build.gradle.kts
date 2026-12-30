plugins {
    id("com.android.asset-pack")
}

assetPack {
    packName = "text_model_rec_japanese"
    dynamicDelivery {
        deliveryType = "on-demand"
    }
}
