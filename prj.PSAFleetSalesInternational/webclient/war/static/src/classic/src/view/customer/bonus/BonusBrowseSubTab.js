/**
 * Bonus Browse Sub Tab
 *
 * @author bretislav.kindl
 * @since 29.07.2021
 */
Ext.define('PSAFS.view.customer.bonus.BonusBrowseSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsBonusBrowseSubTab',

	requires: [
		'PSAFS.component.bonus.grid.BonusGrid',
		'PSAFS.i18n',
		'PSAFS.view.customer.bonus.BonusBrowseSubTabController'
	],

	controller: 'psafsBonusBrowseSubTabController',
	viewModel: {
		data: {
			gridConfig: {
				gridConfigCode: PSAFS.EnumMetadata.grid.ProtocolGridViewType.constants.DEFAULT.name
			}
		}
	},

	title: PSAFS.i18n.text.view.customer.bonus.BonusBrowseSubTab.TITLE,

	items: [
		{
			xtype: 'psafsBonusGrid',
			reference: 'bonusBrowseSubTabItem'
		}
	]
});