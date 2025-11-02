/**
 * CustomerUserBrowseTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 20-12-2017
 */
Ext.define('PSAFS.view.customer.user.CustomerUserBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerUserBrowseTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerUserBrowseViewOTOModel',
		'PSAFS.modelGen.customer.CustomerUserItemOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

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
		},

		salutationListStore: {
			type: 'bcKeyValueStore',
			url: 'system/readSalutationList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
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
		customerId: null,
		selectedRecord: null,
		gridConfigCode: PSAFS.EnumMetadata.grid.CustomerUserGridViewType.constants.DEFAULT.name
	}
});