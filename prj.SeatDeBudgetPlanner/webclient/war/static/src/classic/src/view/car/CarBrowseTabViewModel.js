/**
 * Car Browse Tab ViewModel
 *
 * @author marek.svoboda
 * @since 20.09.2021
 */
Ext.define('SDBP.view.car.CarBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpCarBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'SDBP.i18n',
		'SDBP.modelGen.car.CarItemOTOModel'
	],

	uses: [
		'BC.utils.RequestUtils',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.car.BulkModifyCarDataOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'car/readCarBrowse.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.car.CarItemOTOModel',
			listeners: {
				beforeload: 'onBeforeLoadGrid',
				responsedata: 'onResponseData',
			},
			autoLoad: false,
			proxy: {
				extraParams: '{extraParams}',
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},
		transshipPointNameStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			url: 'car/getAvailableFilterTransshipPointNameList.json',
			addEmptyValue: true
		},
		getAvailableFilterCarModelCodeListStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			addEmptyValue: true,
			url: 'car/getAvailableFilterCarModelCodeList.json'
		},

		getAvailableFilterCustomerCategoryCodeListStore: {
			type: 'bcPrimitiveValueStore',
			tContext: '{tContext}',
			addEmptyValue: true,
			url: 'car/getAvailableFilterCustomerCategoryCodeList.json'
		}
	},

	formulas: {
		carDataBulkModificationEnabled: {
			bind: '{carDataBulkModificationPermissionLevel}',
			get: function (value) {
				return value === BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
			}
		},

		bulkModificationEnabled: {
			bind: '{transactionId}',
			get: function (transactionId) {
				return !Ext.isEmpty(transactionId);
			}
		},

		extraParams: {
			bind: {
				carFilter: '{carFilter}',
				transactionId: '{transactionId}',
			},
			get: function (data) {
				const extraParam = {
					transactionId: data.transactionId,
					carFilter: data.carFilter
				};
				return BC.utils.RequestUtils.encodeRequestParams(extraParam)

			}
		},
		transactionSelectionExtraParams: {
			bind: '{carFilter}',
			get: function (carFilter) {
				return {
					carFilter: carFilter
				}
			}
		},

		bulkModifyDialogTitle: {
			bind: '{selectedCount}',
			get: function (selectedCount) {
				return Ext.String.format(
					'{0} ({1} {2})',
					SDBP.i18n.text.view.car.CarBrowseTab.button.BULK_MODIFY1,
					selectedCount,
					SDBP.i18n.text.view.car.CarBrowseTab.ENTRIES);
			}
		},

		carSelectionDialogTitle: {
			bind: '{carSelectionDocumentType}',
			get: function (carSelectionDocumentType) {
				if (carSelectionDocumentType === SDBP.EnumMetadata.car.CarSelectionDocumentType.constants.COMMISSION_NUMBER_AND_YEAR.name) {
					return SDBP.i18n.text.text.view.car.CarSelectionDialog.COMMISSION_YEAR_AND_NUMBER_SELECTION_TITLE;
				}
				else {
					return SDBP.i18n.text.view.car.VinUploadDialog.VIN_UPLOAD_SELECTION_TITLE;
				}
			}
		},

		plannedStockArrivalDateModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.car.BulkModifyCarDataOTOModel.metadata.plannedStockArrivalDateModificationPermissionLevel.name),

		plannedCustomerDeliveryDateModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.car.BulkModifyCarDataOTOModel.metadata.plannedCustomerDeliveryDateModificationPermissionLevel.name),

		correctedActualTransshipPointArrivalDateModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.car.BulkModifyCarDataOTOModel.metadata.correctedActualTransshipPointArrivalDateModificationPermissionLevel.name),

		correctedActualStockArrivalDateModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.car.BulkModifyCarDataOTOModel.metadata.correctedActualStockArrivalDateModificationPermissionLevel.name),

		plannedTransshipPointArrivalDateModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.car.BulkModifyCarDataOTOModel.metadata.plannedTransshipPointArrivalDateModificationPermissionLevel.name),

		plannedTransshipPointDepartureDateModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.car.BulkModifyCarDataOTOModel.metadata.plannedTransshipPointDepartureDateModificationPermissionLevel.name),

		correctedActualTransshipPointDepartureDateModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDBP.modelGen.car.BulkModifyCarDataOTOModel.metadata.correctedActualTransshipPointDepartureDateModificationPermissionLevel.name)
	},

	data: {
		/** @type{SDBP.car.CarItemOTO | null} */
		selectedRecord: null,
		/** @type{SDBP.car.CarFilterITO | null} */
		carFilter: null,
		transactionId: null,
		carDataBulkModificationPermissionLevel: null,
		markedCarsText: null,
		notFoundCarText: null,
		uploadedDocument: null,
		carSelectionDocumentType: null,
		gridConfigCode: SDBP.EnumMetadata.grid.BudgetAnalysisGridViewType.constants.DEFAULT.name,

		/** @type {SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType} */
		planningParameterDefinitionType: undefined,
		planningParameterId: undefined,
		gridLoaded: false
	}
});