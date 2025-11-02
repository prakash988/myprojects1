/**
 * Protocol Request Browse View
 *
 * @author priyanka.khatawate
 * @since 12-01-2021
 */
Ext.define('PSAFS.view.protocol.ProtocolRequestBrowseView', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsProtocolRequestBrowseView',

	requires: [
		'PSAFS.component.grid.protocol.RequestForDiscountBrowseTab',
		'PSAFS.i18n',
		'PSAFS.view.protocol.ProtocolRequestBrowseViewModel'
	],

	viewModel: { type: 'psafsProtocolRequestBrowseViewModel'},

	title: PSAFS.i18n.text.request.browse.TAB_TILTE,

	listeners: {
		refresh: function () {
			this.down('psafsRequestForDiscountBrowseTab').lookupController().onRefresh();
		}
	},

	items: [
		{
			xtype: 'psafsRequestForDiscountBrowseTab'
		}
	]
});
