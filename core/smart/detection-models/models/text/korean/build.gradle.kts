plugins {
    id("com.android.asset-pack")
}

assetPack {
    packName = "text_model_rec_korean"
    dynamicDelivery {
        deliveryType = "on-demand"
    }
}
