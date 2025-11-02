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

		carLineStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCarModelLineList.json'
		},

		availableCarUtilizationStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCarModelAttributeValueList.json',
			proxy: {
				extraParams: {
					carModelAttributeType: '{carUtilizationAttributeType}',
					carLineId: '{carLineId}',
					mandantContext: '{mandantContext}'
				}
			}
		},

		availableCarBodiesStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCarModelAttributeValueList.json'
		},
		selectedCarBodiesStore: {},

		availableCarDesignsStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCarModelAttributeValueList.json'
		},
		selectedCarDesignsStore: {},

		availableCarEngineStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCarModelAttributeValueList.json'
		},
		selectedCarEngineStore: {},

		availableCarGearBoxStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCarModelAttributeValueList.json'
		},
		selectedCarGearBoxStore: {},

		availableCarCountryStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCarModelAttributeValueList.json'
		},
		selectedCarCountryStore: {},

		availableCarCustomerSegmentStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCarModelAttributeValueList.json'
		},
		selectedCarCustomerSegmentStore: {},

		availableCarModelYearStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableYearList.json'
		},
		selectedCarModelYearStore: {},

		availableCarFuelStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'admin/readAvailableCarModelAttributeValueList.json'
		},
		selectedCarFuelStore: {}
	},

	formulas: {
		testModelDefinitionBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.affectedLcdvCodesReportGenerationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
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
		yearMultiSelectorWidth: {
			bind: '{tabMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.view ? 400 : 320;
			}
		},
		carUtilizationMB: function (get) {
			var isViewMode = get('isViewMode'),
				formElementsModeBehaviour = get('formElementsModeBehaviour');

			return isViewMode ? BC.utils.BehaviorUtils.modeBehaviors.disabledForAll :
				formElementsModeBehaviour
		},
		carBodyAttrModeBehaviour: function (get) {
			var formElementsModeBehaviour = get('formElementsModeBehaviour'),
				carBodyDisabled = get('carBodyDisabled');

			return carBodyDisabled ? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll :
				formElementsModeBehaviour === BC.utils.BehaviorUtils.modeBehaviors.disabledForAll
					? BC.utils.BehaviorUtils.modeBehaviors.disabledForAll
					: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		carDesignAttrModeBehaviour: function (get) {
			var formElementsModeBehaviour = get('formElementsModeBehaviour'),
				carDesignDisabled = get('carDesignDisabled');

			return carDesignDisabled ? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll :
				formElementsModeBehaviour === BC.utils.BehaviorUtils.modeBehaviors.disabledForAll ? BC.utils.BehaviorUtils.modeBehaviors.disabledForAll :
					BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		carEngineAttrModeBehaviour: function (get) {
			var formElementsModeBehaviour = get('formElementsModeBehaviour'),
				carEngineDisabled = get('carEngineDisabled');

			return carEngineDisabled ? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll :
				formElementsModeBehaviour === BC.utils.BehaviorUtils.modeBehaviors.disabledForAll ? BC.utils.BehaviorUtils.modeBehaviors.disabledForAll :
					BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		carGearBoxAttrModeBehaviour: function (get) {
			var formElementsModeBehaviour = get('formElementsModeBehaviour'),
				carGearBoxDisabled = get('carGearBoxDisabled');

			return carGearBoxDisabled ? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll :
				formElementsModeBehaviour === BC.utils.BehaviorUtils.modeBehaviors.disabledForAll ? BC.utils.BehaviorUtils.modeBehaviors.disabledForAll :
					BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		carCountryAttrModeBehaviour: function (get) {
			var formElementsModeBehaviour = get('formElementsModeBehaviour'),
				carCountryDisabled = get('carCountryDisabled');

			return carCountryDisabled ? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll :
				formElementsModeBehaviour === BC.utils.BehaviorUtils.modeBehaviors.disabledForAll ? BC.utils.BehaviorUtils.modeBehaviors.disabledForAll :
					BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		carCustomerSegmentAttrModeBehaviour: function (get) {
			var formElementsModeBehaviour = get('formElementsModeBehaviour'),
				carCustomerSegmentDisabled = get('carCustomerSegmentDisabled');

			return carCustomerSegmentDisabled ? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll :
				formElementsModeBehaviour === BC.utils.BehaviorUtils.modeBehaviors.disabledForAll ? BC.utils.BehaviorUtils.modeBehaviors.disabledForAll :
					BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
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
		carFuelAttrModeBehaviour: function (get) {
			var formElementsModeBehaviour = get('formElementsModeBehaviour'),
				carFuelDisabled = get('carFuelDisabled');

			return carFuelDisabled ? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll :
				formElementsModeBehaviour === BC.utils.BehaviorUtils.modeBehaviors.disabledForAll ? BC.utils.BehaviorUtils.modeBehaviors.disabledForAll :
					BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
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
		}
	},

	data: {
		// carModelId: null,
		carLineId: null,
		carModelDetailData: null,
		selectedCarLine: null,
		carUtilizationDisabled: null,
		carBodyDisabled: null,
		carDesignDisabled: null,
		carEngineDisabled: null,
		carGearBoxDisabled: null,
		carCountryDisabled: null,
		carCustomerSegmentDisabled: null,
		carModelYearDisabled: null,
		carFuelDisabled: null,
		carModelType: null,
		selectedCarUtilizationAttrType: null,
		selectedCarBodyAttrType: null,
		selectedCarDesignAttrType: null,
		selectedCarEngineAttrType: null,
		selectedCarGearBoxAttrType: null,
		selectedCarCountryAttrType: null,
		selectedCarCustomerSegmentAttrType: null,
		selectedCarModelYearAttrType: null,
		selectedCarFuelAttrType: null,
		newCarModelYear: null,
		selectedYearAttr: null,
		updateUsedCarModel: false,
		stateFieldModeBehavior: null,
		significantFieldModeBehavior: null,
		carUtilizationAttributeType: PSAFS.EnumMetadata.car.CarModelAttributeType.constants.UTILIZATION.name
	}
});