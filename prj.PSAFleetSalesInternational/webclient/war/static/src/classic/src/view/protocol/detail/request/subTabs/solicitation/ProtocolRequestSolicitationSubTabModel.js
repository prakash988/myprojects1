/**
 * Protocol Request Solicitation Sub Tab Model
 *
 * @author bretislav.kindl
 * @since 01.11.2022
 */
Ext.define('PSAFS.view.protocol.detail.request.subTabs.solicitation.ProtocolRequestSolicitationSubTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolRequestSolicitationSubTabModel',

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.KeyValueOTOModel',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.protocol.request.ProtocolRequestContactPersonItemOTOModel',
	],

	stores: {
		requestContactPersonGridStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.protocol.request.ProtocolRequestContactPersonItemOTOModel',
			proxy: {
				type: 'memory'
			}
		},

		documentListStore: {
			type: 'bcGridStore',
			model: 'BC.modelGen.KeyValueOTOModel',
			proxy: {
				type: 'memory'
			}
		},
	},

	data: {
		solicitationData: null,
		carPoolGridHtml: null,
		externalCarPoolGridHtml: null
	}
});
