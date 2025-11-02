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
		'BC.ToMetadata',
		'BC.data.GridStore',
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
				extraParams: {
					mandantContext: '{mandantContext}'

				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	},

	formulas: {
		createCarModelBtnBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.admin.CarModelBrowseViewOTOModel.metadata.carModelCreationPermissionLevel.name
		)
	},

    data: {
		selectedRecord: null,
		gridConfig: PSAFS.EnumMetadata.grid.CarModelGridViewType.constants.DEFAULT.name
	}
});