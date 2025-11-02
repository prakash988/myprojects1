/**
 * CustomerSelectionBrowseTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 19-02-2018
 */
Ext.define('PSAFS.view.selection.CustomerSelectionBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerSelectionBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerSelectionItemOTOModel',
		'PSAFS.modelGen.customer.selection.CustomerSelectionBrowseViewOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'customer/readCustomerSelectionBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.customer.CustomerSelectionItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	},

	formulas: {
		createBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.selection.CustomerSelectionBrowseViewOTOModel.metadata.customerSelectionCreationPermissionLevel.name
		)
	},

	data: {
		selectedRecord: null,
		customerSelectionName: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		gridConfig: PSAFS.EnumMetadata.grid.CustomerSelectionGridViewType.constants.DEFAULT.name
	}
});