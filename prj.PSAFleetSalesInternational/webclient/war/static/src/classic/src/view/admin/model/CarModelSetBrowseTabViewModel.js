/**
 * CarModelSetBrowseTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 14-06-2018
 */
Ext.define('PSAFS.view.admin.model.CarModelSetBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCarModelSetBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.admin.CarModelSetBrowseViewOTOModel',
		'PSAFS.modelGen.admin.CarModelSetItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'admin/readCarModelSetBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.admin.CarModelSetItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'

				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},

		marketNameStore: {
			type: 'bcKeyValueStore',
			url: 'admin/readAvailableFilterMarketNameListForCarModelSet.json',
			tContext: '{tContext}',
			addEmptyValue: true
		},
	},

	formulas: {
		createModelSetBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelSetBrowseViewOTOModel.metadata.carModelSetCreationPermissionLevel.name
		)
	},

    data: {
		selectedRecord: null,
		gridConfig: PSAFS.EnumMetadata.grid.CarModelSetGridViewType.constants.DEFAULT.name
	}
});