/**
 * PromoCodeGroupBrowseTab ViewModel
 *
 * @author priyanka.khatawate
 * @since 31-08-2020
 */
Ext.define('PSAFS.view.protocol.promoCode.PromoCodeGroupBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsPromoCodeGroupBrowseTabViewModel',

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.protocol.promocode.PromoCodeGroupBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.promocode.PromoCodeGroupDetailOTOModel',
		'PSAFS.modelGen.protocol.promocode.PromoCodeGroupItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'promoCode/readPromoCodeGroupBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.promocode.PromoCodeGroupItemOTOModel',
			proxy: {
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
		promoCodeGroupCreationBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.protocol.promocode.PromoCodeGroupBrowseViewOTOModel.metadata.promoCodeGroupCreationPermissionLevel.name
		),

		promoCodeGroupDeletePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'dialogData.' + PSAFS.modelGen.protocol.promocode.PromoCodeGroupDetailOTOModel.metadata.promoCodeGroupDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		promoCodeGroupModificationPermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'dialogData.' + PSAFS.modelGen.protocol.promocode.PromoCodeGroupDetailOTOModel.metadata.promoCodeGroupModificationPermissionLevel.name
		),

	},

	data: {
		gridConfig: PSAFS.EnumMetadata.grid.PromoCodeGroupGridViewType.constants.DEFAULT.name,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		promoCodeGroupListExportPermissionLevel: null,
		selectedRecord: null,
		dialogData: null
	}
});