/**
 * Bonus Payment Browse Tab
 *
 * @author bretislav.kindl
 * @since 29.03.2022
 */
Ext.define('PSAFS.view.bonus.payment.browse.BonusPaymentBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsBonusPaymentBrowseTab',

	requires: [
		'PSAFS.component.grid.bonus.BonusPaymentGrid',
		'PSAFS.i18n',
		'PSAFS.view.protocol.ProtocolBrowseTabViewModel'
	],

	viewModel: { type: 'psafsProtocolBrowseTabViewModel'},

	title: PSAFS.i18n.text.view.bonus.payment.browse.BonusPaymentBrowseTab.TITLE,

	listeners: {
		refresh: function () {
			this.down('psafsBonusPaymentGrid').lookupController().onRefresh();
		}
	},

	items: [
		{
			xtype: 'psafsBonusPaymentGrid',
		}
	]
});