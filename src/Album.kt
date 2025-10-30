class Album(val songs: List<Song>) {
    fun findSongsByArtist(searchArtist: String) : List<Song> {
        return songs.filter { it.artist == searchArtist }
    }

}