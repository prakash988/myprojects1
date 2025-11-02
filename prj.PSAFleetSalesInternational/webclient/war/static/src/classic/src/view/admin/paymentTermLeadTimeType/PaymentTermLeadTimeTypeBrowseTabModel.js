/**
 * Payment Term Lead Time Type Browse Tab Model
 *
 * @author bretislav.kindl
 * @since 04.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeBrowseTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsPaymentTermLeadTimeTypeBrowseTabModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeBrowseViewOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'paymentTermLeadTimeType/readPaymentTermLeadTimeTypeBrowse.json',
			model: 'PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeBrowseViewOTOModel',
			tContext: '{tContext}',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},
		availableFilterMarketListStore: {
			type: 'bcKeyValueStore',
			url: 'paymentTermLeadTimeType/readAvailableFilterMarketList.json',
			tContext: '{tContext}'
		}
	},

	formulas: {
		paymentTermLeadTimeTypeListCreationBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeBrowseViewOTOModel.metadata.paymentTermLeadTimeTypeCreationPermissionLevel.name
		)
	},

	data: {
		selectedRecord: null,
		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.PaymentTermLeadTimeTypeGridViewType.constants.DEFAULT.name
		},
	}
});