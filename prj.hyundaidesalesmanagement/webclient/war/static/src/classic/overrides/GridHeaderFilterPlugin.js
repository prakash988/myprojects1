/**
 * GridHeaderFilterPlugin
 *
 * @author adam.dressler
 * @since 23.05.2018
 */
Ext.define('HDSM.overrides.GridHeaderFilterPlugin', {
	override: 'BC.component.grid.plugin.GridHeaderFilterPlugin',

	constructor: function (plugin) {
		// plugin.applyFilterButton = {
		// 	text: '',
		// 	tooltip: BC.i18n.text.common.btn.applyFilter.LABEL
		// };
		// plugin.resetFilterButton = {
		// 	text: '',
		// 	tooltip: BC.i18n.text.common.btn.resetFilter.LABEL
		// };
		this.callParent(arguments)
	},

	init: function (grid) {
		this.callParent(arguments);
		this.setUseEmptyValueFilter(true);
		const buttons = grid.getDockedItems('toolbar[dock="top"]')[0].items.items;
		const buttonUI = 'browse-grid-header-toolbar-button';
		buttons.forEach(function (item) {
			if (item.isXType('button')) {
				item.setUI(buttonUI);
				item.addCls(buttonUI);
			}
		});
	}
});