package org.freeplane.core.ui.flatlaf;

public class FlatNordIJTheme extends CustomThemeLaf
{
	private static final long serialVersionUID = 1L;
	public static final String NAME = "Flat Nord";

	public FlatNordIJTheme() {
		super( Utils.loadTheme("Nord.theme.json") );
	}

	@Override
	public String getName() {
		return NAME;
	}
}
