/**
 * Protocol Browse Tab
 *
 * @author Vivek.gn
 * @since 28-09-2020
 */
Ext.define('PSAFS.view.protocol.ProtocolBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsProtocolBrowseTab',

	requires: [
		'PSAFS.component.grid.protocol.ProtocolGrid',
		'PSAFS.i18n',
		'PSAFS.view.protocol.ProtocolBrowseTabViewModel'
	],

	viewModel: { type: 'psafsProtocolBrowseTabViewModel'},

	title: PSAFS.i18n.text.PROTOCOLS,

	listeners: {
		refresh: function () {
			this.down('psafsProtocolGrid').lookupController().onRefresh();
		}
	},

	items: [
		{
			xtype: 'psafsProtocolGrid',
		}
	]
});