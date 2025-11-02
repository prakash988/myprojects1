/**
 * Authorization Inconsistency Browse Tab View Model
 *
 * @author bretislav.kindl
 * @since 04.11.2021
 */
Ext.define('PSAFS.view.protocol.authorization.AuthorizationInconsistencyBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsAuthorizationInconsistencyBrowseTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationInconsistencyItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'authorization/readProtocolAuthorizationInconsistencyBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationInconsistencyItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					protocolAuthorizationId: '{protocolAuthorizationId}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},
	},

	data: {
		protocolAuthorizationId: null
	}
});