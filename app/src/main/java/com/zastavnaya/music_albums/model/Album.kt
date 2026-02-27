package com.zastavnaya.music_albums.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes


data class Album (@StringRes val titleResourceId: Int,
                  @StringRes val descriptionResourceId: Int,
                  @DrawableRes val imageResourceId: Int) {
}