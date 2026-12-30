plugins {
    id("com.android.asset-pack")
}

assetPack {
    packName = "text_model_rec_tamil"
    dynamicDelivery {
        deliveryType = "on-demand"
    }
}
