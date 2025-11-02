/**
 * Mass Update BrowseTab
 *
 * @author ilja.meleskevic
 * @since 18/04/2024
 */
Ext.define('PSAFS.view.admin.massOperation.MassOperationBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsMassOperationBrowseTab',

	requires: [
		'PSAFS.component.grid.protocol.massOperation.ProtocolMassOperationGrid'
	],

	title: PSAFS.i18n.text.view.admin.massOperation.MassOperationBrowseTab.TITLE,

	listeners: {
		refresh: function () {
			this.down('psafsProtocolMassOperationGrid').lookupController().onRefresh();
		}
	},

	items: [
		{
			xtype: 'psafsProtocolMassOperationGrid',
			viewModel: {
				data: {
					gridConfig: PSAFS.EnumMetadata.grid.ProtocolMassOperationGridViewType.constants.DEFAULT.name,
					protocolBaseConditionId: null,
					protocolMassOperationContext: PSAFS.EnumMetadata.protocol.ProtocolMassOperationContext.constants.GLOBAL.name
				}
			}
		}
	]
});