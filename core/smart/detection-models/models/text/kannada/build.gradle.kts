plugins {
    id("com.android.asset-pack")
}

assetPack {
    packName = "text_model_rec_kannada"
    dynamicDelivery {
        deliveryType = "on-demand"
    }
}
