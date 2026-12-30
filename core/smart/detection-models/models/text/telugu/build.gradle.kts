plugins {
    id("com.android.asset-pack")
}

assetPack {
    packName = "text_model_rec_telugu"
    dynamicDelivery {
        deliveryType = "on-demand"
    }
}
