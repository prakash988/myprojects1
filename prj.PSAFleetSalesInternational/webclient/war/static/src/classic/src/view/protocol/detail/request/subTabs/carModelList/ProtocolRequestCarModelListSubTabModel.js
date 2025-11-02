/**
 * Protocol Request Car Model List Sub Tab Model
 *
 * @author bretislav.kindl
 * @since 01.11.2022
 */
Ext.define('PSAFS.view.protocol.detail.request.subTabs.carModelList.ProtocolRequestCarModelListSubTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolRequestCarModelListSubTabModel',

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel'
	],

	stores: {
		protocolRequestGridStore: {
			type: 'bcGridStore',
			url: 'protocolRequest/readProtocolRequestCarModelBrowseView.json',
			model: 'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					protocolRequestId: '{protocolRequestId}'
				},
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			},
			listeners: {
				responsedata: 'onProtocolRequestGridStoreResponse'
			}
		}
	},
	formulas: {

		carModelCreateButtonModeBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel.metadata.carModelCreationPermissionLevel.name
		),
		carModelAssignButtonModeBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel.metadata.carModelAddingPermissionLevel.name
		),
		carModelListButtonModeBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.protocol.request.ProtocolRequestCarModelBrowseViewOTOModel.metadata.carModelListAddingPermissionLevel.name
		),
		carModelVersionCountText: {
			bind: '{carModelDefinitionType}',
			get: function (carModelDefinitionType){
				if(carModelDefinitionType === PSAFS.EnumMetadata.car.CarModelDefinitionType.constants.FCA.name){
					return PSAFS.i18n.text.protocol.detail.request.ProtocolRequestSubTab.column.label.BMVSS_VERSIONS
				}else{
					return PSAFS.i18n.text.protocol.detail.request.ProtocolRequestSubTab.column.label.LCDV_VERSIONS;
				}
			}
		}
	},

	data: {
		//dataCorrection flag set in ProtocolRequestSubTabViewModel
		gridConfig: null,
		validSinceData: null,
		carModelCreationPermissionLevel: null,
		carModelAddingPermissionLevel: null,
		carModelListAddingPermissionLevel: null,
		carModelDefinitionType: null,

		firstRefreshFlag: true
	}
});