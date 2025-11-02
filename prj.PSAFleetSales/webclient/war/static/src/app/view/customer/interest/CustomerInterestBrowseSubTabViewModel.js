/**
 * CustomerInterestBrowseSubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 18-12-2017
 */
Ext.define('PSAFS.view.customer.interest.CustomerInterestBrowseSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerInterestBrowseSubTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.admin.CustomerInterestBrowseViewOTOModel',
		'PSAFS.modelGen.admin.CustomerInterestDetailOTOModel',
		'PSAFS.modelGen.admin.CustomerInterestItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'admin/readCustomerInterestBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.admin.CustomerInterestItemOTOModel',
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
		},

		customerInterestGroupStore: {
			type: 'bcKeyValueStore',
			url: 'admin/readCustomerInterestGroups.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerInterestType: '{customerInterestType}',
					mandantContext: '{mandantContext}'
				}
			}
		}
	},

	formulas: {
		createBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CustomerInterestBrowseViewOTOModel.metadata.customerInterestCreationPermissionLevel.name
		),

		interestDeletePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CustomerInterestDetailOTOModel.metadata.customerInterestDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		interestModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CustomerInterestDetailOTOModel.metadata.customerInterestModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		customerInterestTypeComboPermission: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'dialogData.' + PSAFS.modelGen.admin.CustomerInterestDetailOTOModel.metadata.customerInterestTypeModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		)
	},

	data: {
		dialogData: null,
		selectedRecord: null,
		customerInterestId: null,
		customerInterestType: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		gridConfigCode: PSAFS.EnumMetadata.grid.CustomerInterestGridViewType.constants.DEFAULT.name
	}
});