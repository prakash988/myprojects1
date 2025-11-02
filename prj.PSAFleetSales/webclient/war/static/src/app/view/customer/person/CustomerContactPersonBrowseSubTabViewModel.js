/**
 * CustomerContactPersonBrowseSubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 09-01-2018
 */
Ext.define('PSAFS.view.customer.person.CustomerContactPersonBrowseSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerContactPersonBrowseSubTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerPersonBrowseViewOTOModel',
		'PSAFS.modelGen.customer.CustomerPersonItemOTOModel'
	],

	stores: {
		contactPartnerListGridStore: {
			type: 'bcGridStore',
			url: 'customer/readCustomerPersonBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.customer.CustomerPersonItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}',
					customerId: '{customerId}'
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
			PSAFS.modelGen.customer.CustomerPersonBrowseViewOTOModel.metadata.customerPersonCreationPermissionLevel.name
		),

		editBtnBehavior: function (get) {
			var selectedRecord = get('selectedRecord'),
				modificationPermission = get('customerPersonsModificationPermissionLevel');

			return (Ext.isEmpty(modificationPermission) || modificationPermission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name)
				? BC.utils.BehaviorUtils.behaviors.HIDDEN
				: (selectedRecord && modificationPermission === BC.utils.BehaviorUtils.behaviors.ENABLED.name)
					? BC.utils.BehaviorUtils.behaviors.ENABLED
					: BC.utils.BehaviorUtils.behaviors.DISABLED;
		}
	},

	data: {
		dialogData: null,
		selectedRecord: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		gridConfigCode: PSAFS.EnumMetadata.grid.CustomerPersonGridViewType.constants.DEFAULT.name,

		customerPersonsModificationPermissionLevel: 'DISABLED'
	}
});