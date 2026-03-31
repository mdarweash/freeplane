package org.freeplane.core.ui.flatlaf;

public class FlatMaterialOceanicIJTheme extends CustomThemeLaf
{
	private static final long serialVersionUID = 1L;
	public static final String NAME = "Flat Material Oceanic";

	public FlatMaterialOceanicIJTheme() {
		super( Utils.loadTheme("Material Oceanic.theme.json") );
	}

	@Override
	public String getName() {
		return NAME;
	}
}
