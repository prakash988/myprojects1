/**
 * Promo Code Browse Tab View Model
 *
 * @author Vivek.gn
 * @since 15-09-2020
 */
Ext.define('PSAFS.view.protocol.promoCode.PromoCodeBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsPromoCodeBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.data.Store',
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.protocol.promocode.PromoCodeBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel',
		'PSAFS.modelGen.protocol.promocode.PromoCodeHistoryItemOTOModel',
		'PSAFS.modelGen.protocol.promocode.PromoCodeItemOTOModel',
		'PSAFS.modelGen.system.UserKeyValueOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'promoCode/readPromoCodeBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.protocol.promocode.PromoCodeItemOTOModel',
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			},
			listeners: {
				responsedata: 'onGridStoreResponseData'
			}
		},

		marketStore: {
			type: 'bcStore',
			url: 'promoCode/readAvailableMarketList.json',
			model: 'PSAFS.modelGen.system.UserKeyValueOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},

		mandantStore: {
			type: 'bcStore',
			url: 'promoCode/readAvailableMandantList.json',
			model: 'PSAFS.modelGen.system.UserKeyValueOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}',
					marketId: '{promoCodeDetailData.market.id}'
				}
			}
		},

		promoCodeGroupStore: {
			type: 'bcStore',
			url: 'promoCode/readAvailablePromoCodeGroupList.json',
			model: 'PSAFS.modelGen.system.UserKeyValueOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}',
					promoCodeId: '{promoCodeDetailData.promoCodeId}',
					searchPattern: null
				}
			}
		},
		historyStore: {
			type: "bcGridStore",
			url: 'promoCode/readPromoCodeHistory.json',
			model: 'PSAFS.modelGen.protocol.promocode.PromoCodeHistoryItemOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					promoCodeId: '{promoCodeDetailData.promoCodeId}'
				}
			}
		},
		subSubChannelListStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory',
			}
		},
		availableSubSubChannelListStore: {
			type: 'bcKeyValueStore',
			url: 'promoCode/readAvailableSubSubChannelList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					marketId: '{promoCodeDetailData.market.id}',
					promoCodeId: '{promoCodeDetailData.promoCodeId}',
					validSince: '{promoCodeDetailData.validSince}',
					validUntil: '{promoCodeDetailData.validUntil}',
				}
			}
		},
	},

	formulas: {
		btnNewPromoCodeBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.protocol.promocode.PromoCodeBrowseViewOTOModel.metadata.promoCodeCreationPermissionLevel.name
		),

		promoCodeDeletePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'promoCodeDetailData.' + PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.promoCodeDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		promoCodeModificationPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'promoCodeDetailData.' + PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.promoCodeModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		marketFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'promoCodeDetailData.' + PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.marketFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		mandantFieldModeBehavior: {
			bind: {
				permission: '{promoCodeDetailData.' + PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.mandantFieldPermissionLevel.name + '}',
				market: '{promoCodeDetailData.market}'
			},
			get: function (val) {
				var permission = val.permission,
					market = val.market;

				if (permission === BC.utils.BehaviorUtils.behaviors.DISABLED.name) {
					return BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
				} else if (permission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					return BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
				} else {
					if (market == null) {
						return BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
					} else {
						return BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly;
					}

				}
			}
		},

		promoCodeFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'promoCodeDetailData.' + PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.promoCodeFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		validSinceFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'promoCodeDetailData.' + PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.validSinceFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		validUntilFieldModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'promoCodeDetailData.' + PSAFS.modelGen.protocol.promocode.PromoCodeDetailOTOModel.metadata.validUntilFieldPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

	},

	data: {
		gridConfig: PSAFS.EnumMetadata.grid.PromoCodeGridViewType.constants.DEFAULT.name,
		subSubChannelListChangeFlag: false,
		detailDialogMode: null,
		promoCodeDetailData: null,
		promoCodeId: null,
		selectedPromoCodeRecord: null,
		modeTitle: null
	}
});