/**
 * Protocol Discount Sub Tab ViewModel
 *
 * @author petr.darbujan
 * @since 26.10.2020
 */
Ext.define('PSAFS.view.protocol.detail.discount.ProtocolDiscountSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolDiscountSubTabViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.discount.ProtocolCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel',
		'PSAFS.modelGen.protocol.discount.ProtocolDiscountDataOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		protocolDiscountStore: {
			type: 'bcGridStore',
			url: 'protocolDiscount/readProtocolCarModelBrowseView.json',
			model: 'PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel',
			tContext: '{tContext}',
			listeners: {
				responsedata: 'onProtocolDiscountStoreResponseData'
			},
			proxy: {
				extraParams: {
					protocolId: '{protocolId}',
					referenceDate: '{referenceDate}',
					transactionId: '{transactionId}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},

		availableProtocolPeriodListStore: {
			type: 'bcKeyValueStore',
			model: 'PSAFS.modelGen.protocol.discount.ProtocolDiscountDataOTOModel',
			proxy: {
				type: 'memory'
			}
		},

		protocolCarModelStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'protocolDiscount/readAvailableCarModelList.json',
			proxy: {
				extraParams: '{protocolCarModelStoreParams}'
			}
		}
	},

	formulas: {
		protocolDiscountModificationPermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.protocol.discount.ProtocolDiscountDataOTOModel.metadata.protocolDiscountDataModificationPermissionLevel.name
		),
		carModelCreateButtonModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			PSAFS.modelGen.protocol.discount.ProtocolCarModelBrowseViewOTOModel.metadata.carModelCreationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		),
		carModelAssignButtonModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			PSAFS.modelGen.protocol.discount.ProtocolCarModelBrowseViewOTOModel.metadata.carModelAddingPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		),
		carModelListButtonModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			PSAFS.modelGen.protocol.discount.ProtocolCarModelBrowseViewOTOModel.metadata.carModelListAddingPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		),
		deleteButtonBehavior: {
			bind: {
				mode: '{protocolDiscountSubTabMode}',
				record: '{protocolDiscountGridSelection}'
			},
			get: function (data) {
				return {
					hidden: data.mode === BC.utils.BehaviorUtils.modes.view,
					disabled: Ext.isEmpty(data.record)
				}
			}
		},

		protocolCarModelStoreParams: {
			bind: {
				onlyOpenCarModels: '{onlyOpenCarModels}',
				onlySignificantCarModels: '{onlySignificantCarModels}',
				protocolId: '{protocolId}',
				transactionId: '{transactionId}',
				carModelSelectionType: '{carModelSelectionType}'
			},
			get: function (params) {
				if (PSAFS.EnumMetadata.protocol.discount.ProtocolCarModelSelectionType.constants.MANUAL === params.carModelSelectionType) {
					params.onlyOpenCarModels = null;
					params.onlySignificantCarModels = null;
				}

				return BC.utils.RequestUtils.encodeRequestParams(params);
			}
		},
		actionColumnHidden: {
			bind: '{protocolDiscountSubTabMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.view;
			}
		},
		protocolCarModelValidityFieldsHidden: {
			bind: {
				transactionId: '{transactionId}',
				permission: '{protocolCarModelValidityFieldPermissionLevel}'
			},
			get: function (data) {
				if (data.transactionId) {
					return true;
				}
				return BC.utils.BehaviorUtils.behaviors.HIDDEN.name === data.permission;
			}
		},

		protocolCarModelModificationInfo_validity: {
			bind: '{protocolCarModelModificationInfo}',
			/**
			 * @param {PSAFS.protocol.discount.ProtocolCarModelModificationInfoOTO}  info
			 * @returns {String}
			 */
			get: function (info) {
				return (info)
					? BC.utils.DateUtils.formatDate(info.protocolBaseConditionValidSince, BC.utils.DateUtils.formats.DATE_ONLY) + ' - ' + BC.utils.DateUtils.formatDate(info.protocolBaseConditionValidUntil, BC.utils.DateUtils.formats.DATE_ONLY)
					: '';
			}
		},
		carModelVersionCountText: {
			bind: '{carModelDefinitionType}',
			get: function (carModelDefinitionType){
				if(carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name){
					return PSAFS.i18n.text.protocol.detail.discount.ProtocolDiscountSubTab.column.label.BMVSS_VERSIONS
				}else{
					return PSAFS.i18n.text.protocol.detail.discount.ProtocolDiscountSubTab.column.label.LCDV_VERSIONS;
				}
			}
		}
	},

	data: {
		protocolDiscountSubTabRecord: null,
		protocolDiscountSubTabMode: BC.utils.BehaviorUtils.modes.view,
		protocolDiscountDataModificationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		protocolRequestCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name,
		carModelCreationPermissionLevel: null,
		carModelAddingPermissionLevel: null,
		protocolDiscountGridSelection: null,
		gridConfigCode: PSAFS.EnumMetadata.grid.ProtocolCarModelGridViewType.constants.DEFAULT.name,
		referenceDate: null,
		transactionId: null,
		onlyOpenCarModels: true,
		onlySignificantCarModels: true,
		carModelSelectionType: null,
		editing: false,
		dateFieldHidden: false,
		protocolComboHidden: true,
		protocolControllerName: 'protocolDiscount',
		profitabilityStudyData: null,
		carModelDefinitionType: null
	}
});