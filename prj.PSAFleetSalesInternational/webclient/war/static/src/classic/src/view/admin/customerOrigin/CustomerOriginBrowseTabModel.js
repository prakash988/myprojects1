/**
 * Customer Origin Browse Tab Model
 *
 * @author bretislav.kindl
 * @since 21.06.2021
 */
Ext.define('PSAFS.view.admin.customerOrigin.CustomerOriginBrowseTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerOriginModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.customerorigin.CustomerOriginBrowseViewOTOModel',
		'PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'customerOrigin/readCustomerOriginBrowse.json',
			model: 'PSAFS.modelGen.admin.customerorigin.CustomerOriginBrowseViewOTOModel',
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
			url: 'customerOrigin/readAvailableMarketList.json',
			tContext: '{tContext}'
		}
	},

	formulas: {
		creationBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.admin.customerorigin.CustomerOriginBrowseViewOTOModel.metadata.customerOriginCreationPermissionLevel.name
		),
		deletionBehaviour: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel.metadata.customerOriginDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		modificationPermission: {
			bind: {
				mode: '{dialogMode}',
				dialogData: '{dialogData}'
			},
			get: function (data) {
				if (data.dialogData === null || !data.dialogData.hasOwnProperty(PSAFS.modelGen.admin.customerorigin.CustomerOriginDetailOTOModel.metadata.customerOriginModificationPermissionLevel.name)) {
					return BC.utils.BehaviorUtils.behaviors.READ_ONLY;
				}
				return (BC.utils.BehaviorUtils.isEnabled(data.dialogData.customerOriginModificationPermissionLevel))
					? (data.mode === BC.utils.BehaviorUtils.modes.view)
						? BC.utils.BehaviorUtils.behaviors.ENABLED
						: BC.utils.BehaviorUtils.behaviors.HIDDEN
					: BC.utils.BehaviorUtils.behaviors[data.dialogData.customerOriginModificationPermissionLevel];
			}
		},
	},

	data: {
		selectedRecord: null,
		customerOriginId: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		dialogData: null,
		titleName: PSAFS.i18n.text.admin.customerOrigin.dialog.TITLE,
		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.CustomerOriginGridViewType.constants.DEFAULT.name
		},
	}
});