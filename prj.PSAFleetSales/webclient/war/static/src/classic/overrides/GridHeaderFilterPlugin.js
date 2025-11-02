/**
 * GridHeaderFilterPlugin PSAFS specific
 *
 * @author adam.dressler
 * @since 23.05.2018
 */
Ext.define('PSAFS.overrides.GridHeaderFilterPlugin', {
	override: 'BC.component.grid.plugin.GridHeaderFilterPlugin',

	requires: [
		'BC.i18n',
		'PSAFS.utils.MandantUtils'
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
	},

	init: function (grid) {
		this.callParent(arguments);
		var buttons = grid.getDockedItems('toolbar[dock="top"]')[0].items.items;

		buttons.forEach(function (item) {
			if (item.isXType('button')) {
				if (item.text) {
					item.setUI(item.getMandantUI());
				} else {
					item.addCls(PSAFS.utils.MandantUtils.getMandantUI('export-icon-button-', grid.lookupViewModel().get('mandantContext')));
				}
			}
		});

		this.menu.addCls(PSAFS.utils.MandantUtils.getMandantUI('browse-grid-menu-', grid.lookupViewModel().get('mandantContext')));
	}
});