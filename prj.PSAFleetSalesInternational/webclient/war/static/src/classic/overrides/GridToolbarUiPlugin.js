/**
 * GridPanelUiPlugin PSAFS specific
 *
 * @author bretislav.kindl
 * @since 31.08.2020
 */
Ext.define('PSAFS.overrides.GridToolbarUiPlugin', {
	override: 'BC.component.grid.plugin.GridToolbarUiPlugin',

	config: {
		ui: 'grid-toolbar-psa',
		defaultButtonUI: 'grid-toolbar-button-with-text-psa',
		defaultButtonUIWithoutText: 'grid-toolbar-button-without-text-psa'
	}
});