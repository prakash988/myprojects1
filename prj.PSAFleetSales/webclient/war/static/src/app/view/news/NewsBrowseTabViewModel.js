/**
 * News browse tab ViewModel
 *
 * @author Adam Dressler
 * @since 05-12-2017
 */
Ext.define('PSAFS.view.news.NewsBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsNewsBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.LocalizedEnumStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.news.NewsBrowseViewOTOModel',
		'PSAFS.modelGen.news.NewsDetailOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'news/readNewsBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.news.NewsBrowseViewOTOModel',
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

		contractTypeNameStore: {
			type: 'bcLocalizedEnumStore',
			tContext: '{tContext}',
			url: 'customer/readAvailableCustomerContractTypeListForFilter.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},

		statusStore: {
			type: 'bcLocalizedEnumStore',
			tContext: '{tContext}',
			url: 'customer/readAvailableCustomerContractStateListForFilter.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		}
	},

	formulas: {
		newsDetailBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.news.NewsBrowseViewOTOModel.metadata.newsViewingPermissionLevel.name
		),

		detailBtnBehavior: function (get) {
			var modeBehavior = get('newsDetailBehavior'),
				selectedRecord = get('selectedNewsRecord');

			if (modeBehavior.name === BC.utils.BehaviorUtils.behaviors.HIDDEN.name){
				return BC.utils.BehaviorUtils.behaviors.HIDDEN
			}

			return Ext.isEmpty(selectedRecord) ? BC.utils.BehaviorUtils.behaviors.DISABLED : modeBehavior;
		},

		createNewsBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.news.NewsBrowseViewOTOModel.metadata.newsCreationPermissionLevel.name
		),

		deleteBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			PSAFS.modelGen.news.NewsDetailOTOModel.metadata.newsDeletionPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		),

		editBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			PSAFS.modelGen.news.NewsDetailOTOModel.metadata.newsModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		)
	},

	data: {
		newsDialogMode: null,
		salesAreaResponsibleUserName: null,
		customerClassificationName: null,
		onlyDirectCustomerCare: null,
		selectedNewsRecord: null,
		gridConfigCode: PSAFS.EnumMetadata.grid.NewsGridViewType.constants.DEFAULT.name
	}
});