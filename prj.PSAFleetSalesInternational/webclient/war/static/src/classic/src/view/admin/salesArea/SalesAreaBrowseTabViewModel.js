/**
 * SalesArea BrowseTab ViewModel
 *
 * @author jaroslav.rulisek
 * @since 06-08-2021
 */
Ext.define('PSAFS.view.admin.salesArea.SalesAreaBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsSalesAreaBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.model.KeyValueModel',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel',
		'PSAFS.modelGen.admin.salesarea.SalesAreaItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'salesArea/readSalesAreaBrowseView.json',
			model: 'PSAFS.modelGen.admin.salesarea.SalesAreaItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					salesAreaType: '{salesAreaType.name}'
				},
				reader: {
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name,
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name
				}
			},
			tContext: '{tContext}'
		},
		salesAreaResponsibleUserStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'salesArea/readAvailableResponsibleUserList.json',
			autoLoad: false,
			proxy: {
				extraParams: {
					marketId: '{marketId}',
					mandantId: '{mandantId}',
					salesAreaType: '{salesAreaType.name}',
					searchPattern: null
				}
			}
		},
		availableDealerSalesAreaStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'salesArea/readAvailableDealerSalesAreaList.json',
			model: 'BC.model.KeyValueModel',
			autoLoad: false,
			proxy: {
				extraParams: {
					marketId: '{marketId}',
					mandantId: '{mandantId}',
					salesAreaId: '{detailData.salesAreaId}',
					salesAreaType: '{salesAreaType.name}',

				}
			}
		},
		marketStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'salesArea/readAvailableMarketList.json'
		},
		mandantStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'salesArea/readAvailableMandantList.json',
			proxy: {
				extraParams: {
					marketId: '{marketId}'
				}
			}
		}
	},

	formulas: {
		title: {
			bind: '{salesAreaType}',
			get: function (salesAreaType) {
				if (salesAreaType && salesAreaType.text) {
					if (salesAreaType.name === PSAFS.EnumMetadata.system.SalesAreaType.constants.F2M.name) {
						return PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.title.F2M;
					} else if (salesAreaType.name === PSAFS.EnumMetadata.system.SalesAreaType.constants.ZONE_MANAGER.name) {
						return PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.title.ZONE_MANAGER;
					} else if (salesAreaType.name === PSAFS.EnumMetadata.system.SalesAreaType.constants.DEALER.name) {
						return PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.title.DEALER;
					} else {
						return salesAreaType.text;
					}
				} else {
					return '';
				}
			}
		},

		dealerSalesAreaListSelectButtonBehavior: {
			bind: {
				mode: '{salesAreaDetailDialogMode}',
				market: '{detailData.' + PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.market.name + '}',
				mandant: '{detailData.' + PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.mandant.name + '}'
			},
			get: function (param) {
				if (param.mode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (param.market && param.mandant) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},

		// marketId: function (get) {
		// 	let detailData = get('detailData');
		// 	if(!Ext.isEmpty(detailData) && detailData.hasOwnProperty('market') && !Ext.isEmpty(detailData.market)){
		// 		if(detailData.market.hasOwnProperty('id')){
		// 			return detailData.market.id;
		// 		}else{
		// 			return detailData.market;
		// 		}
		// 	}
		// },
		// mandantId: function (get) {
		// 	let detailData = get('detailData');
		// 	if(!Ext.isEmpty(detailData) && detailData.hasOwnProperty('mandant') && !Ext.isEmpty(detailData.mandant)){
		// 		if(detailData.mandant.hasOwnProperty('id')){
		// 			return detailData.mandant.id;
		// 		}else{
		// 			return detailData.mandant;
		// 		}
		// 	}
		// },
		isMarketAndMandantSet: function (get) {
			let detailData = get('detailData');
			return !Ext.isEmpty(detailData) && detailData.hasOwnProperty('market') && !Ext.isEmpty(detailData.market) && detailData.hasOwnProperty('mandant') && !Ext.isEmpty(detailData.mandant);
		},

		isViewMode: {
			bind: '{salesAreaDetailDialogMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.view
			}
		}
	},

	data: {
		/** @type{PSAFS.admin.salesarea.SalesAreaDetailOTO | null} */
		detailData: null,
		salesAreaType: null,
		selectedRecord: null,
		salesAreaDetailDialogMode: undefined,
		marketId: null,
		mandantId: null
	}
});