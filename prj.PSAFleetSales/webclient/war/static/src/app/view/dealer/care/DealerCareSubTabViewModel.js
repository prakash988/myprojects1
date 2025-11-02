/**
 * DealerCareSubTab ViewModel
 *
 * @author Sreeraj Rajappan
 * @since 07-12-2017
 */
Ext.define('PSAFS.view.dealer.care.DealerCareSubTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsDealerCareSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.dealer.DealerCareDataOTOModel'
	],

	stores: {
		kamSalesAreaListStore: {
			type: 'bcStore',
			url: 'system/readSalesAreaList.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}',
					includeSalesAreaResponsibleKamUsers: true,
					includeSalesAreaResponsibleB2bUsers: false,
					kamSalesArea: true
				}
			}
		},
		salesAreaListStore: {
			type: 'bcStore',
			url: 'system/readSalesAreaList.json',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}',
					includeSalesAreaResponsibleKamUsers: false,
					includeSalesAreaResponsibleB2bUsers: true,
					kamSalesArea: false
				}
			}
		}
	},
	
	formulas: {
		editBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'dealerCareData.' + PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.dealerCareDataModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		)
	},

    data: {
		dealerCareData: null,
		changeTimestamp: null,
		dealerCareSlaveTabMode: BC.utils.BehaviorUtils.modes.view,
		preferredKamSalesAreaComboMB: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
		preferredSalesAreaComboMB: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll
    }
});