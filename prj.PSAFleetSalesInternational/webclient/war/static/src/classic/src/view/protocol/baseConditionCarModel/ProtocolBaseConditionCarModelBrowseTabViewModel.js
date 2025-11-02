/**
 * Protocol Base Condition Car Model Browse Tab View Model
 *
 * @author bretislav.kindl
 * @since 14.04.2022
 */
Ext.define('PSAFS.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolBaseConditionCarModelBrowseTabViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'protocolBaseCondition/readProtocolBaseConditionCarModelBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel',
			proxy: {
				extraParams: {
					protocolBaseConditionId: '{protocolBaseConditionId}',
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
		defaultCarModelVersionCodeText: {
			bind: '{carModelDefinitionType}',
			get: function (carModelDefinitionType) {
				if (carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name) {
					return PSAFS.i18n.text.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.label.DEFAULTBMVSSCODE
				} else {
					return PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.label.DEFAULTLCDVCODE;
				}
			}
		},
		lcdvVersionsButtonText: {
			bind: '{carModelDefinitionType}',
			get: function (carModelDefinitionType) {
				if (carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name) {
					return PSAFS.i18n.text.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.button.text.BMVSSVERSIONS
				} else {
					return PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.button.text.LCDVVERSIONS;
				}
			}
		}
	},

	data: {
		gridConfig: PSAFS.EnumMetadata.grid.ProtocolBaseConditionCarModelGridViewType.constants.DEFAULT.name,
		selectedRecord: null,
		transactionId: null,
		subTabMode: BC.utils.BehaviorUtils.modes.view,
		carModelDefinitionType: null,
		protocolBaseConditionCarModelDataModificationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN.name
	}
});