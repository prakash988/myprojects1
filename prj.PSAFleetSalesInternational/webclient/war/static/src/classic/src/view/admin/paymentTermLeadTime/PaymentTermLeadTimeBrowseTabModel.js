/**
 * Payment Term Lead Time Browse Tab Model
 *
 * @author bretislav.kindl
 * @since 14.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsPaymentTermLeadTimeBrowseTabModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeBrowseViewOTOModel',
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'paymentTermLeadTime/readPaymentTermLeadTimeBrowse.json',
			model: 'PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeBrowseViewOTOModel',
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
			url: 'paymentTermLeadTime/readAvailableFilterMarketList.json',
			tContext: '{tContext}'
		}
	},

	formulas: {
		paymentTermLeadTimeListCreationBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeBrowseViewOTOModel.metadata.paymentTermLeadTimeCreationPermissionLevel.name
		)
	},

	data: {
		selectedRecord: null,
		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.PaymentTermLeadTimeGridViewType.constants.DEFAULT.name
		},
	}
});