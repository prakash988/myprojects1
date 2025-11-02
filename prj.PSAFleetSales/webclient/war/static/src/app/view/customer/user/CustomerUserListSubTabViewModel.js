/**
 * CustomerUserListSubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 22-12-2017
 */
Ext.define('PSAFS.view.customer.user.CustomerUserListSubTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerUserListSubTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerUserBrowseViewOTOModel',
		'PSAFS.modelGen.customer.CustomerUserItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'customer/readCustomerUserBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.customer.CustomerUserItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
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

	formulas: {

		customerUserCreateBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerUserBrowseViewOTOModel.metadata.customerUserCreationPermissionLevel.name
		),

		customerUserId: {
			bind: '{selectedRecord}',
			get: function (customerUser) {
				return Ext.isObject(customerUser) ? customerUser.id : null;
			}
		}
	},

    data: {
		selectedRecord: null,
		gridConfigCode: PSAFS.EnumMetadata.grid.CustomerUserGridViewType.constants.DEFAULT.name
	}
});