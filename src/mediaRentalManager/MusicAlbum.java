package mediaRentalManager;

public class MusicAlbum extends Media {
	private String artist;
	private String songList;
	
	public MusicAlbum (String title, int numCopies, String artist, String songList) {
		super(title, numCopies);
		this.artist = artist;
		this.songList = songList;
	}
	
	public void addSong(String song) {
		songList += ", " + song;
	}
	
	public String getArtist() {
		return artist;
	}
	
	public String getSongList() {
		return songList;
	}
	
	public String toString() {
		return super.toString() + ", Artist: " + artist + ", Songs: " + songList;
	}
}
