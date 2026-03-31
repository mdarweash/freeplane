package org.freeplane.core.ui.flatlaf;

public class FlatDraculaIJTheme extends CustomThemeLaf
{
	private static final long serialVersionUID = 1L;
	public static final String NAME = "Flat Dracula";

	public FlatDraculaIJTheme() {
		super( Utils.loadTheme("Dracula.theme.json") );
	}

	@Override
	public String getName() {
		return NAME;
	}
}
