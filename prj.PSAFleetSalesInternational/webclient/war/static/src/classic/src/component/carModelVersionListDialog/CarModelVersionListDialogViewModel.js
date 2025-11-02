/**
 * Car Model Version List Dialog View Model
 *
 * @author bretislav.kindl
 * @since 21.04.2022
 */
Ext.define('PSAFS.component.carModelVersionListDialog.CarModelVersionListDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCarModelVersionListDialogViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CarModelVersionItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: '{gridStoreUrl}',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.admin.CarModelVersionItemOTOModel',
			proxy: {
				extraParams: {
					carModelId: '{carModelId}',
					transactionId: '{transactionId}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			},
			listeners: {
				responsedata: 'onGridStoreResponseData'
			}
		}
	},

	formulas: {
		gridStoreUrl: {
			bind: '{jsonControllerName}',
			get: function (jsonControllerName) {
				return jsonControllerName + '/readCarModelVersionBrowseView.json';
			}
		},

		setAsDefaultBtnBehavior: {
			bind: {
				selection: '{selection}',
				detailData: '{carModelVersionListDetailData}',
				transactionId: '{transactionId}',
				jsonControllerName: '{jsonControllerName}'
			},
			get: function (data) {
				let r = BC.utils.BehaviorUtils.behaviors.HIDDEN;
				if (data.detailData) {
					if (data.detailData.hasOwnProperty('defaultCarModelVersionModificationPermissionLevel')) {
						r = BC.utils.BehaviorUtils.behaviors[data.detailData.defaultCarModelVersionModificationPermissionLevel];

						if (BC.utils.BehaviorUtils.isEnabled(data.detailData.defaultCarModelVersionModificationPermissionLevel)) {
							r = (data.selection && !data.selection.get(PSAFS.modelGen.admin.CarModelVersionItemOTOModel.metadata.defaultVersion.name))
								? BC.utils.BehaviorUtils.behaviors.ENABLED
								: BC.utils.BehaviorUtils.behaviors.DISABLED;
						}
					}

					if (data.jsonControllerName === 'protocolBaseCondition' && !data.transactionId) {
						r = BC.utils.BehaviorUtils.behaviors.HIDDEN;
					}
				}
				return r;
			}
		},

		deselectDefaultVersionBehavior: {
			bind: {
				carModelVersionListDetailData: '{carModelVersionListDetailData}',
				defaultCarModelVersionDeselectionPermissionLevel: '{carModelVersionListDetailData.defaultCarModelVersionDeselectionPermissionLevel}',
				transactionId: '{transactionId}',
				jsonControllerName: '{jsonControllerName}',
				defaultVersionAlreadyDeselectedFlag: '{defaultVersionAlreadyDeselectedFlag}'
			},
			get: function (data) {
				let r = BC.utils.BehaviorUtils.behaviors.HIDDEN;
				if (data.carModelVersionListDetailData) {
					if (data.defaultCarModelVersionDeselectionPermissionLevel) {
						r = BC.utils.BehaviorUtils.behaviors[data.defaultCarModelVersionDeselectionPermissionLevel];
					}

					if (BC.utils.BehaviorUtils.isEnabled(data.defaultCarModelVersionDeselectionPermissionLevel) && data.defaultVersionAlreadyDeselectedFlag) {
						r = BC.utils.BehaviorUtils.behaviors.DISABLED;
					}

					if (data.jsonControllerName === 'protocolBaseCondition' && !data.transactionId) {
						r = BC.utils.BehaviorUtils.behaviors.HIDDEN;
					}
				}
				return r;
			}
		},

		titleFormula: {
			bind: '{carModelVersionListDetailData.carModelDefinitionType}',
			get: function (carModelDefinitionType) {
				if (carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name) {
					return PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.TITLEBMVSS
				} else {
					return PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.TITLE;
				}
			}
		},

		carModelNameLabel: {
			bind: '{carModelVersionListDetailData.carModelDefinitionType}',
			get: function (carModelDefinitionType) {
				if (carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name) {
					return PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.label.CARMODELNAMEBMVSS
				} else {
					return PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.label.CARMODELNAME;
				}
			}
		},

		currentDefaultCarModelVersionCodeLabel: {
			bind: '{carModelVersionListDetailData.carModelDefinitionType}',
			get: function (carModelDefinitionType) {
				if (carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name) {
					return PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.field.CURRENTDEFAULTLCDVCODEBMVSS
				} else {
					return PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.field.CURRENTDEFAULTLCDVCODE;
				}
			}
		},

		currentCarModelVersionNameLabel: {
			bind: '{carModelVersionListDetailData.carModelDefinitionType}',
			get: function (carModelDefinitionType) {
				if (carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name) {
					return PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.field.CURRENTCARMODELVERSIONNAMEBMVSS
				} else {
					return PSAFS.i18n.text.component.carModelVersionListDialog.CarModelVersionListDialog.field.CURRENTCARMODELVERSIONNAME;
				}
			}
		},

		carModelVersionCodeText: {
			bind: '{carModelVersionListDetailData.carModelDefinitionType}',
			get: function (carModelDefinitionType) {
				if (carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name) {
					return PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.BMVSSCODE
				} else {
					return PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.LCDVCODE;
				}
			}
		},
	},

	data: {
		selection: null,
		gridConfig: null,
		carModelVersionListDetailData: null,
		jsonControllerName: null,
		carModelId: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		transactionId: null,
		carModelChangedTimestamp: null,
		defaultCarModelVersionName: null,
		defaultVersionAlreadyDeselectedFlag: false
	}
});