/**
 * Protocol BrowseTab ViewModel
 *
 * @author petr.darbujan
 * @since 08.03.2021
 */
Ext.define('PSAFS.view.protocol.ProtocolBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolBrowseTabViewModel',

	data: {
		customerId: null,
		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.ProtocolGridViewType.constants.DEFAULT.name
		}
	}
});