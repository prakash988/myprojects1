/**
 * GridHeaderFilterPlugin PSAFS specific
 *
 * @author adam.dressler
 * @since 23.05.2018
 */
Ext.define('PSAFS.overrides.GridHeaderFilterPlugin', {
	override: 'BC.component.grid.plugin.GridHeaderFilterPlugin',

	requires: [
		'BC.i18n'
	],

	constructor: function (plugin) {
		plugin.applyFilterButton = {
			text: '',
			tooltip: BC.i18n.text.common.btn.applyFilter.LABEL
		};
		plugin.resetFilterButton = {
			text: '',
			tooltip: BC.i18n.text.common.btn.resetFilter.LABEL
		};

		this.callParent(arguments)
	}
});