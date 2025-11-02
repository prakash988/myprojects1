/**
 * TODO - add description
 *
 * @author User
 * @since 05-09-2019
 */
Ext.define('PSAFS.component.carModelBody.CarModelBodyViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCarModelBodyViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.i18n',
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CarModelDetailOTOModel'
	],

	stores: {
		yearComboStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableYearList.json'
		},

		marketStore: {
			type: 'bcKeyValueStore',
			url: 'admin/readAvailableMarketListForNewCarModel.json',
			tContext: '{tContext}'
		},

		mandantStore: {
			type: 'bcKeyValueStore',
			url: 'admin/readAvailableMandantListForNewCarModel.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					marketId: '{marketId}'
				}
			}
		},

		carLineStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCarModelLineList.json',
			proxy: {
				extraParams: {
					marketId: '{marketId}',
					mandantId: '{mandantId}',
					originType: '{originType}'
				}
			}
		},

		availableCarUtilizationStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCarModelAttributeValueList.json',
			proxy: {
				extraParams: {
					carModelAttributeType: '{carUtilizationAttributeType}',
					marketId: '{marketId}',
					mandantId: '{mandantId}',
					carModelId: '{carModelId}',
					originType: '{originType}',
					carLineId: '{carLineId}',
				}
			}
		},

		availableCarModelYearStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableYearList.json'
		},
		selectedCarModelYearStore: {},
	},

	formulas: {
		testModelDefinitionBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.affectedCarModelVersionCodesReportGenerationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		defaultCarModelVersionModificationBehaviour:  BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.defaultCarModelVersionModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		marketFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.marketFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.READ_ONLY
		),

		mandantFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.mandantFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.READ_ONLY
		),

		isViewMode: {
			bind: '{tabMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.view
			}
		},
		isCreateMode: {
			bind: '{tabMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.create
			}
		},
		tabTitle: {
			bind: '{tabMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.create ? PSAFS.i18n.text.admin.model.detail.title.MODEL + '-' + BC.i18n.text.common.btn.neu.LABEL :
					PSAFS.i18n.text.admin.model.detail.title.MODEL
			}
		},
		carLineId: {
			bind: '{selectedCarLine}',
			get: function (carLine) {
				return Ext.isObject(carLine) ? carLine.id : carLine;
			}
		},
		formElementsModeBehaviour: {
			bind: '{selectedCarLine}',
			get: function (selectedCarLine) {
				return Ext.isEmpty(selectedCarLine) ? BC.utils.BehaviorUtils.modeBehaviors.disabledForAll : BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			}
		},
		attributeModeBehaviour: {
			bind: '{selectedCarLine}',
			get: function (selectedCarLine) {
				return Ext.isEmpty(selectedCarLine) ? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll : BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			}
		},
		yearMultiSelectorWidth: {
			bind: '{tabMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.view ? 400 : 335;
			}
		},

		carLineFieldMB: {
			bind: {
				marketId: '{marketId}',
				mandantId: '{mandantId}',
				permission: '{carLineFieldPermissionLevel}'
			},
			get: function (data) {
				if (data.marketId === null || data.mandantId === null) {
					return BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
				} else {
					return BC.utils.BehaviorUtils.behaviors.ENABLED.name === data.permission ? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
				}
			}
		},

		carUtilizationMB: function (get) {
			var formElementsModeBehaviour = get('formElementsModeBehaviour'),
				permission = get('carUtilizationFieldPermissionLevel');

			return BC.utils.BehaviorUtils.behaviors.ENABLED.name === permission ? formElementsModeBehaviour : BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
		},
		carModelYearAttrModeBehaviour: function (get) {
			var formElementsModeBehaviour = get('formElementsModeBehaviour'),
				carModelYearDisabled = get('carModelYearDisabled');

			return carModelYearDisabled ? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll :
				formElementsModeBehaviour === BC.utils.BehaviorUtils.modeBehaviors.disabledForAll ? BC.utils.BehaviorUtils.modeBehaviors.disabledForAll :
					BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		carModelYearAttrBtnModeBehaviour: function (get) {
			var formElementsModeBehaviour = get('formElementsModeBehaviour'),
				carModelYearDisabled = get('carModelYearDisabled');

			return carModelYearDisabled ? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll :
				formElementsModeBehaviour === BC.utils.BehaviorUtils.modeBehaviors.disabledForAll ? BC.utils.BehaviorUtils.modeBehaviors.disabledForAll :
					BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		},
		separatorColor: {
			bind: '{mandantContext}',
			get: function (mC) {
				return mC === PSAFS.EnumMetadata.system.Mandant.constants.PEUGEOT.itemCode ? '#557e9c' : '#e1412d'
			}
		},
		carModelTypeText: {
			bind: '{carModelType}',
			get: function (val) {
				return Ext.isObject(val) ? val.text + ' ' + PSAFS.i18n.text.admin.model.field.label.CREATED : '';
			}
		},
		headerHeight: {
			bind: '{carModelDetailData.stateFieldViewingPermissionLevel}',
			get: function (stateFieldViewingPermissionLevel) {
				return stateFieldViewingPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name ? 160 : 140;
			}
		},
		defaultCarModelVersionCodeLabel: {
			bind: '{carModelDetail.carModelDefinitionType}',
			get: function (carModelDefinitionType){
				if(carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name){
					return PSAFS.i18n.text.component.carModelBody.CarModelBody.label.DEFAULTBMVSSCODE
				}else{
					return PSAFS.i18n.text.component.carModelBody.CarModelBody.label.DEFAULTLCDVCODE;
				}
			}
		}
	},

	data: {
		// marketId: null, in parent VM
		// mandantId: null, in parent VM
		carLineId: null,
		originType: null,
		carModelId: null,
		carModelDetailData: null,
		selectedCarLine: null,
		carUtilizationDisabled: null,
		carModelYearDisabled: null,
		carModelType: null,
		selectedCarUtilizationAttrType: null,
		selectedCarModelYearAttrType: null,
		newCarModelYear: null,
		selectedYearAttr: null,
		updateUsedCarModel: false,
		stateFieldModeBehavior: null,
		significantFieldModeBehavior: null,
		mandantSelection: null,
		carUtilizationAttributeType: PSAFS.EnumMetadata.car.CarModelAttributeType.constants.UTILIZATION.name
	}
});