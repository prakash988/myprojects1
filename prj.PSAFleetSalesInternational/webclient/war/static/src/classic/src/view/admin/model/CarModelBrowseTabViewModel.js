/**
 * CarModelBrowseTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 28-06-2018
 */
Ext.define('PSAFS.view.admin.model.CarModelBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCarModelBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.admin.CarModelBrowseViewOTOModel',
		'PSAFS.modelGen.admin.CarModelItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'admin/readCarModelBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.admin.CarModelItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: '{gridStoreStoreParams}',
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},

		marketNameStore: {
			type: 'bcKeyValueStore',
			url: 'admin/readAvailableFilterMarketNameListForCarModel.json',
			tContext: '{tContext}',
			addEmptyValue: true
		},
	},

	formulas: {
		createCarModelBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelBrowseViewOTOModel.metadata.carModelCreationPermissionLevel.name
		),
		gridStoreStoreParams: function (get) {
			const mandantContext = get('mandantContext');
			const carModelDefinitionType = get('carModelDefinitionType');

			const params = {
				mandantContext: mandantContext,
				carModelDefinitionType: carModelDefinitionType
			}

			return BC.utils.RequestUtils.encodeRequestParams(params);
		}
	},

	data: {
		selectedRecord: null,
		gridConfig: PSAFS.EnumMetadata.grid.CarModelGridViewType.constants.DEFAULT.name,
		carModelDefinitionType: null  //must be null -> available carModelDefinitionTypes/default carModelDefinitionType depend on user's context - market
	}
});