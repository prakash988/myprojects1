/**
 * Kam District BrowseTab ViewModel
 *
 * @author Marek Svoboda
 * @since 19-03-2021
 */
Ext.define('PSAFS.view.admin.carSegment.AdminCarSegmentBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsAdminCarSegmentBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore',
		'PSAFS.modelGen.admin.carsegment.CarSegmentConfigurationItemOTOModel',
		'PSAFS.modelGen.admin.carsegment.CarSegmentDetailOTOModel'
	],

	uses: [
		'BC.utils.BehaviorUtils'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'carSegment/readCarSegmentGridView.json',
			model: 'PSAFS.modelGen.admin.carsegment.CarSegmentConfigurationItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					year: '{selectedYear}'
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
				}
			},
			tContext: '{tContext}'
		},
		yearComboStore: {
			type: 'bcPrimitiveValueStore',
			url: 'carSegment/readAvailableCarSegmentConfigurationYearList.json'
		},
		addSegmentComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'carSegment/readAvailableCarSegmentList.json',
			proxy:{
				extraParams: {
					year: '{selectedYear}'
				},
			}
		}
	},

	formulas: {
		upButtonPermissionLevel: function (get) {
			const selection = get('selectedRecord');
			const permission = get('carSegmentConfigurationModificationPermissionLevel');

			if (permission !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				return permission;
			} else if (selection) {
				const gridStore = this.get('gridStore');
				if (gridStore.indexOf(selection) === 0) {
					return BC.EnumMetadata.permissionLevel.constants.DISABLED.name;
				} else {
					return BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
				}
			} else {
				return BC.EnumMetadata.permissionLevel.constants.DISABLED.name;
			}
		},

		downButtonPermissionLevel: function (get) {
			const selection = get('selectedRecord');
			const permission = get('carSegmentConfigurationModificationPermissionLevel');

			if (permission !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				return permission;
			} else if (selection) {
				const gridStore = this.get('gridStore');
				if (gridStore.indexOf(selection) === gridStore.totalCount - 1) {
					return BC.EnumMetadata.permissionLevel.constants.DISABLED.name;
				} else {
					return BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
				}
			} else {
				return BC.EnumMetadata.permissionLevel.constants.DISABLED.name;
			}
		},

		deleteButtonBehavior: function (get) {
			const selectedRecord = get('selectedRecord');

			return (selectedRecord && BC.utils.BehaviorUtils.isEnabled(selectedRecord.get(PSAFS.modelGen.admin.carsegment.CarSegmentConfigurationItemOTOModel.metadata.carSegmentConfigurationDeletionPermissionLevel.name)))
				? BC.utils.BehaviorUtils.behaviors.ENABLED
				: BC.utils.BehaviorUtils.behaviors.DISABLED;
		},

		carSegmentDetailDeletePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'carSegmentDetailData.' + PSAFS.modelGen.admin.carsegment.CarSegmentDetailOTOModel.metadata.carSegmentDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		carSegmentDetailModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'carSegmentDetailData.' + PSAFS.modelGen.admin.carsegment.CarSegmentDetailOTOModel.metadata.carSegmentModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		)
	},

	data: {
		selectedYear: null,
		selectedRecord: null,
		carSegmentConfigurationCopyingPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		carSegmentConfigurationCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		carSegmentConfigurationModificationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		carSegmentCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		selectedCarSegment: null,
		detailDialogMode: null,
		modeTitle: null,
		carSegmentDetailData: null,
		carSegmentId: null
	}

})