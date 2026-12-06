package AnimeSeries;

public class AnimeSeries {
	
	private String animeName;
	private int animeId;
	private String animeWriter;
	private String animeCharacters;
	private int animeDuration;
	
	// same - name, id, writer, character // diff - duration
	
	public String getAnimeName() {
		return animeName;
	}
	public void setAnimeName(String animeName) {
		this.animeName = animeName;
	}
	public int getAnimeId() {
		return animeId;
	}
	public void setAnimeId(int animeId) {
		this.animeId = animeId;
	}
	public String getAnimeWriter() {
		return animeWriter;
	}
	public void setAnimeWriter(String animeWriter) {
		this.animeWriter = animeWriter;
	}
	public String getAnimeCharacters() {
		return animeCharacters;
	}
	public void setAnimeCharacters(String animeCharacters) {
		this.animeCharacters = animeCharacters;
	}

	public int getAnimeDuration() {
		return animeDuration;
	}
	public void setAnimeDuration(int animeDuration) {
		this.animeDuration = animeDuration;
	}
	
	// default constructor for setters
	public AnimeSeries() {
		super();
	}
	
	public AnimeSeries(String animeName, int animeId, String animeWriter, String animeCharacters,
			int animeDuration) {
		super();
		this.animeName = animeName;
		this.animeId = animeId;
		this.animeWriter = animeWriter;
		this.animeCharacters = animeCharacters;
		this.animeDuration = animeDuration;
	}
	
	@Override
	public String toString() {
		return "AnimeSeries [animeName=" + animeName + ", animeId=" + animeId + ", animeWriter=" + animeWriter
				+ ", animeCharacters=" + animeCharacters + ", animeDuration=" + animeDuration + "]";
	}
	

}
