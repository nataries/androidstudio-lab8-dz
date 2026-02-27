package com.zastavnaya.music_albums

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.zastavnaya.music_albums.data.Datasource
import com.zastavnaya.music_albums.model.Album
import com.zastavnaya.music_albums.ui.theme.Music_AlbumsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Music_AlbumsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AlbumCatalogApp()
                }
            }
        }
    }
}

@Composable
fun AlbumCard(album: Album, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column {
            Image(
                painter = painterResource(album.imageResourceId),
                contentDescription = stringResource(album.titleResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(450.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = stringResource(album.titleResourceId),
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = stringResource(album.descriptionResourceId),
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun AlbumList(albumList: List<Album>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(albumList) { album ->
            AlbumCard(
                album = album,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun AlbumCatalogApp() {
    AlbumList(
        albumList = Datasource().loadAlbumList()
    )
}

@Preview(showBackground = true)
@Composable
private fun AlbumCardPreview() {
    Music_AlbumsTheme {
        AlbumCard(
            Album(
                R.string.album1,
                R.string.album1_description,
                R.drawable.album1
            )
        )
    }
}
