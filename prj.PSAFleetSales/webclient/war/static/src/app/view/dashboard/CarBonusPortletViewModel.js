/**
 *
 * @author adam.dressler
 * @since 28.03.2019
 */
Ext.define('PSAFS.view.dashboard.CarBonusPortletViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCarBonusPortletViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.car.CarBonusApplicationOverviewOTOModel'
	],

	formulas: {
		viewDealerPermissionBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.car.CarBonusApplicationOverviewOTOModel.metadata.viewDealerPermissionLevel.name
		)
	},

	stores: {
		dealerStore: {
			type: 'bcKeyValueStore',
			url: 'car/findCarBonusApplicationDealers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: BC.User.mandantContext
				}
			}
		}
	},

	data: {
		selectedDealer: null,
		carBonusPortletData: null
	}
});