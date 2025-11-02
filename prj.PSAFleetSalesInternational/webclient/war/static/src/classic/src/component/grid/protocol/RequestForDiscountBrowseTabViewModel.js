/**
 * Request For Discount Browse Tab ViewModel
 *
 * @author priyanka.khatawate
 * @since 12-01-2021
 */
Ext.define('PSAFS.component.grid.protocol.RequestForDiscountBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsRequestForDiscountBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'protocolRequest/readProtocolRequestBrowseView.json',
			model: 'PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					protocolId: '{protocolId}',
					responsibleUserId: '{responsibleUserId}',
					protocolIdFilter: '{protocolIdFilter}'
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
				}
			},
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			tContext: '{tContext}'
		},

		protocolTypeNamesStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'protocol/readAvailableFilterProtocolTypeNameList.json'
		},

		responsibleUserStore: {
			type: 'bcKeyValueStore',
			url: 'protocolRequest/findResponsibleUsers.json',
			tContext: '{tContext}',
			addEmptyValue: true
		},

		paymentTermLeadTimeTypeNameStore: {
			type: 'bcKeyValueStore',
			url: 'protocolRequest/readAvailableFilterPaymentTermLeadTimeTypeNameList.json',
			tContext: '{tContext}',
			addEmptyValue: true
		}
	},

	data: {
		protocolId: null,
		selectedRecord: null,
		selectedResponsibleUser: null,
		firstLoadFlag: true

		//responsibleUserId: null, //required, taken from its parent vm
		//gridConfig: takes the data for gridConfig from its parent
		// protocolIdFilter: takes the data for gridConfig from its parent
	}
});