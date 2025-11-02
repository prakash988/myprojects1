/**
 * Bonus Payment Browse SubTab
 *
 * @author bretislav.kindl
 * @since 29.03.2022
 */

Ext.define('PSAFS.view.customer.bonus.payment.BonusPaymentBrowseSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsBonusPaymentBrowseSubTab',

	requires: [
		'PSAFS.component.grid.bonus.BonusPaymentGrid',
		'PSAFS.i18n',
		'PSAFS.view.customer.bonus.payment.BonusPaymentBrowseSubTabController'
	],

	controller: 'psafsBonusPaymentBrowseSubTabController',
	viewModel: {
		data: {
			gridConfig: {
				gridConfigCode: PSAFS.EnumMetadata.grid.BonusPaymentGridViewType.constants.DEFAULT.name
			}
		}
	},

	title: PSAFS.i18n.text.view.customer.bonus.payment.BonusPaymentBrowseSubTab.TITLE,

	items: [
		{
			xtype: 'psafsBonusPaymentGrid',
			reference: 'bonusPaymentBrowseSubTabItem'
		}
	]

});