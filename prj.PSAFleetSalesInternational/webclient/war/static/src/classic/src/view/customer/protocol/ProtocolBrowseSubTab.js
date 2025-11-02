/**
 * Protocol Browse SubTab
 *
 * @author Vivek.gn
 * @since 06-10-2020
 */

Ext.define('PSAFS.view.customer.protocol.ProtocolBrowseSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsProtocolBrowseSubTab',

	requires: [
		'PSAFS.component.grid.protocol.ProtocolGrid',
		'PSAFS.i18n',
		'PSAFS.view.customer.protocol.ProtocolBrowseSubTabController'
	],

	controller: 'psafsProtocolBrowseSubTabController',
	viewModel: {
		data: {
			gridConfig: {
				gridConfigCode: PSAFS.EnumMetadata.grid.ProtocolGridViewType.constants.DEFAULT.name
			}
		}
	},

	title: PSAFS.i18n.text.PROTOCOLS,

	items: [
		{
			xtype: 'psafsProtocolGrid',
			reference: 'protocolBrowseSubTabItem'
		}
	]

});