/**
 * Bonus Payment BrowseTab ViewModel
 *
 * @author bretislav.kindl
 * @since 29.03.2022
 */
Ext.define('PSAFS.view.bonus.payment.browse.BonusPaymentBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsBonusPaymentBrowseTabViewModel',

	data: {
		customerId: null,
		protocolId: null,
		bonusId: null,
		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.BonusPaymentGridViewType.constants.DEFAULT.name
		}
	}
});