/**
 * Bonus Browse Tab
 *
 * @author bretislav.kindl
 * @since 28.07.2021
 */
Ext.define('PSAFS.view.bonus.browse.BonusBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsBonusBrowseTab',

	requires: [
		'PSAFS.component.bonus.grid.BonusGrid',
		'PSAFS.i18n',
		'PSAFS.view.bonus.browse.BonusBrowseTabViewModel'
	],


	viewModel: {
		type: 'psafsBonusBrowseTabViewModel'
	},

	title: PSAFS.i18n.text.view.bonus.browse.BonusBrowseTab.TITLE,

	listeners: {
		refresh: function () {
			this.down('psafsBonusGrid').lookupController().onRefresh();
		}
	},

	items: [
		{
			xtype: 'psafsBonusGrid'
		}
	]
});