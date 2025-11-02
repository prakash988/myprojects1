/**
 * Customer document browse subtab viewModel
 *
 * @author adam.dressler
 * @since 05.02.2018
 */
Ext.define('PSAFS.view.customer.document.CustomerDocumentBrowseSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerDocumentBrowseSubTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerDocumentBrowseViewOTOModel',
		'PSAFS.modelGen.customer.CustomerDocumentItemOTOModel',
		'PSAFS.modelGen.resource.DataDocumentDetailOTOModel'
	],

	stores: {
		customerDocumentBrowseStore: {
			type: 'bcGridStore',
			url: 'customer/readCustomerDocumentBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.customer.CustomerDocumentItemOTOModel',
			listeners: {
				responsedata: 'onCustomerDocumentBrowseStoreLoad'
			},
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					mandantContext: '{mandantContext}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	},

	data: {
		dialogMode: null,
		gridConfig: PSAFS.EnumMetadata.grid.DealerDocumentGridViewType.constants.DEFAULT.name,
		customerDocumentData: null,
		selectedRecord: null
	},

	formulas: {
		documentCreationBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerDocumentBrowseViewOTOModel.metadata.dataDocumentCreationPermissionLevel.name
		),

		documentDeletePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.dataDocumentModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		documentModificationPermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.dataDocumentModificationPermissionLevel.name
		)
	}
});