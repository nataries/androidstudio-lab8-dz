package com.zastavnaya.music_albums.data

import com.zastavnaya.music_albums.model.Album
import com.zastavnaya.music_albums.R

class Datasource {
    fun loadAlbumList(): List<Album> {
        return listOf(
            Album(titleResourceId = R.string.album1,
                descriptionResourceId = R.string.album1_description,
                imageResourceId = R.drawable.album1),
            Album(titleResourceId = R.string.album2,
                descriptionResourceId = R.string.album2_description,
                imageResourceId = R.drawable.album2),
            Album(titleResourceId = R.string.album3,
                descriptionResourceId = R.string.album3_description,
                imageResourceId = R.drawable.album3),
            Album(titleResourceId = R.string.album4,
                descriptionResourceId = R.string.album4_description,
                imageResourceId = R.drawable.album4),
            Album(titleResourceId = R.string.album5,
                descriptionResourceId = R.string.album5_description,
                imageResourceId = R.drawable.album5),
            Album(titleResourceId = R.string.album6,
                descriptionResourceId = R.string.album6_description,
                imageResourceId = R.drawable.album6),
            Album(titleResourceId = R.string.album7,
                descriptionResourceId = R.string.album7_description,
                imageResourceId = R.drawable.album7),
            Album(titleResourceId = R.string.album8,
                descriptionResourceId = R.string.album8_description,
                imageResourceId = R.drawable.album8),
            Album(titleResourceId = R.string.album9,
                descriptionResourceId = R.string.album9_description,
                imageResourceId = R.drawable.album9),
            Album(titleResourceId = R.string.album10,
                descriptionResourceId = R.string.album10_description,
                imageResourceId = R.drawable.album10)
        )
    }
}