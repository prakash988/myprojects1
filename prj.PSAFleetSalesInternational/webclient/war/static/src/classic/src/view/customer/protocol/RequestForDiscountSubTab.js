/**
 * Request For Discount Sub Tab
 *
 * @author priyanka.khatawate
 * @since 13-01-2021
 */
Ext.define('PSAFS.view.customer.protocol.RequestForDiscountSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsRequestForDiscountSubTab',

	requires: [
		'PSAFS.component.grid.protocol.RequestForDiscountBrowseTab',
		'PSAFS.i18n',
		'PSAFS.view.customer.protocol.RequestForDiscountSubTabController'
	],

	controller: 'psafsRequestForDiscountSubTabController',

	title: PSAFS.i18n.text.request.browse.TAB_TILTE,

	viewModel: {
		data: {
			gridConfig: { gridConfigCode: PSAFS.EnumMetadata.grid.ProtocolGridViewType.constants.DEFAULT.name },
			responsibleUserId: null,
			protocolIdFilter: null
		}
	},

	items: [
		{
			xtype: 'psafsRequestForDiscountBrowseTab',
			reference: 'requestForDiscountBrowseTabItem'
		}
	]
});