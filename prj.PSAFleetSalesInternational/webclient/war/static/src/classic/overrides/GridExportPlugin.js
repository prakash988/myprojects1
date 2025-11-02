/**
 * GridExportPlugin override with mandantContext parameter
 *
 * @author adam.dressler
 * @since 05.02.2018
 */
Ext.define('PSAFS.overrides.GridExportPlugin', {
	override: 'BC.component.grid.plugin.GridExportPlugin',

	requires: [
		'BC.i18n'
	],

	constructor: function (plugin) {
		plugin.buttonConfig = {
			text: '',
			tooltip: BC.i18n.text.common.grid.menu.item.exportLabel.TEXT
		};

		this.callParent(arguments)
	}
});