/**
 * Customer Branch List Browse Tab View Model
 *
 * @author bretislav.kindl
 * @since 06.05.2021
 */
Ext.define('PSAFS.view.admin.customerBranch.CustomerBranchListBrowseTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerBranchListBrowseTabModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.customerbranch.CustomerBranchBrowseViewOTOModel',
		'PSAFS.modelGen.admin.customerbranch.CustomerBranchDetailOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'customerBranch/readCustomerBranchBrowse.json',
			model: 'PSAFS.modelGen.admin.customerbranch.CustomerBranchBrowseViewOTOModel',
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
		marketNameStore: {
			type: 'bcKeyValueStore',
			url: 'customerBranch/readAvailableMarketList.json',
			tContext: '{tContext}'
		}
	},

	formulas: {
		branchCreationBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.admin.customerbranch.CustomerBranchBrowseViewOTOModel.metadata.customerBranchCreationPermissionLevel.name
		),
		customerBranchDeletionBehaviour: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.customerbranch.CustomerBranchDetailOTOModel.metadata.customerBranchDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		branchModificationPermission: {
			bind: {
				mode: '{dialogMode}',
				dialogData: '{dialogData}'
			},
			get: function (data) {
				if (data.dialogData === null || !data.dialogData.hasOwnProperty('customerBranchModificationPermissionLevel')) {
					return BC.utils.BehaviorUtils.behaviors.READ_ONLY;
				}
				return (BC.utils.BehaviorUtils.isEnabled(data.dialogData.customerBranchModificationPermissionLevel))
					? (data.mode === BC.utils.BehaviorUtils.modes.view)
						? BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.HIDDEN
					: BC.utils.BehaviorUtils.behaviors[data.dialogData.customerBranchModificationPermissionLevel];
			}
		},
		activeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.customerbranch.CustomerBranchDetailOTOModel.metadata.activeFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.READ_ONLY
		)
	},

	data: {
		selectedRecord: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		branchTitleName: PSAFS.i18n.text.admin.CustomerBranch.dialog.TITLE,

		customerBranchId: null,
		dialogData: null,

		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.CustomerBranchGridViewType.constants.DEFAULT.name
		},
	}
});