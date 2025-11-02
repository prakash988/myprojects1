/**
 * Car Model Version Dialog View Model
 *
 * @author bretislav.kindl
 * @since 14.12.2021
 */
Ext.define('PSAFS.view.protocol.detail.discount.dialog.CarModelVersionDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCarModelVersionDialogViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: '{gridStoreUrl}',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: '{dialogStoreContext}',
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name,
					summaryRootProperty: 'data.' + PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentBrowseViewOTOModel.metadata.summaryItem.name //+ '.' + PSAFS.modelGen.protocol.carmodel.CarModelVersionAssignmentItemOTOModel.metadata.carCount.name + '.' + PSAFS.modelGen.common.IntegerCellValueOTOModel.metadata.value.name
				}
			}
		},
	},

	formulas: {
		gridStoreUrl: {
			bind: '{jsonControllerName}',
			get: function (jsonControllerName) {
				return jsonControllerName + '/readProtocolCarModelVersionBrowseView.json';
			}
		},
		dialogTitle: {
			bind: {
				dialogMode: '{dialogMode}',
				carModelDefinitionType: '{carModelVersionDetailData.carModelDefinitionType}'
			},
			get: function (data) {
				let title = PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelVersionDialog.TITLE;
				if(data.carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name){
					title = PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelVersionDialog.TITLEBMVSS;
				}
				if (data.dialogMode) {
					title += ' - ' + BC.utils.BehaviorUtils.getModeLabel(data.dialogMode);
				}
				return title;
			}
		},
		carModelCodeLabel: {
			bind: '{carModelVersionDetailData.carModelDefinitionType}',
			get: function (carModelDefinitionType) {
				if(carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name){
					return PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelVersionDialog.header.CARMODELCODEBMVSS;
				}else{
					return PSAFS.i18n.text.protocol.detail.discount.dialog.CarModelVersionDialog.header.CARMODELCODE;
				}
			}
		},
		carModelVersionCodeText: {
			bind: '{carModelVersionDetailData.carModelDefinitionType}',
			get: function (carModelDefinitionType) {
				if(carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name){
					return PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.BMVSSCODE;
				}else{
					return PSAFS.i18n.text.protocol.Detail.discount.dialog.CarModelOptionAssignmentDialog.column.LCDVCODE;
				}
			}
		}
	},

	data: {
		carModelVersionDetailData: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		gridConfig: null,
		selectedRecord: null,
		dialogContext: null,
		editingFlag: false,
		jsonControllerName: null
	}
});