package application;

public class GestionOptions {
    private boolean darkMode;
    private double fontSize;

	public GestionOptions() {
		this.darkMode = false;
		this.fontSize = 14;
	}

	public boolean getDarkMode() {
		return darkMode;
	}

	public double getFontSize() {
		return fontSize;
	}
	
	public void setDarkMode(boolean darkMode)
    {
    	this.darkMode = darkMode;
    }

    public void setFontSize(double fontSize)
    {
    	this.fontSize = fontSize;
    }
}
