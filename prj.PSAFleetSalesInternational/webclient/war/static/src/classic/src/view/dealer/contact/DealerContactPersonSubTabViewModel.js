/**
 * DealerContactPersonSubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 12-12-2017
 */
Ext.define('PSAFS.view.dealer.contact.DealerContactPersonSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsDealerContactPersonSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.dealer.DealerPersonBrowseViewOTOModel',
		'PSAFS.modelGen.dealer.DealerPersonItemOTOModel'
	],

	stores: {
		dealerContactPersonBrowseStore: {
			type: 'bcGridStore',
			url: 'dealer/readDealerPersonBrowse.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.dealer.DealerPersonItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					dealerId: '{dealerId}',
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
		editBtnBehavior: {
			bind: {
				dealerPersonsModificationPermissionLevel: '{dealerPersonsModificationPermissionLevel}',
				selectedRecord: '{selectedRecord}'
			},
			get: function (data) {
				if (data.dealerPersonsModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name){
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}

				if (data.dealerPersonsModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.DISABLED.name || !data.selectedRecord){
					return BC.utils.BehaviorUtils.behaviors.DISABLED
				}

				if (data.dealerPersonsModificationPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name && data.selectedRecord){
					return BC.utils.BehaviorUtils.behaviors.ENABLED
				}
			}
		}
	},

	data: {
		selectedRecord: null,
		gridConfig: PSAFS.EnumMetadata.grid.DealerPersonGridViewType.constants.DEFAULT.name
	}
});