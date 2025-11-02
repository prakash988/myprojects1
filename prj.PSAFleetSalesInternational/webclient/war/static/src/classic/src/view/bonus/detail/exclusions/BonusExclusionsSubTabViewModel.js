/**
 * Bonus Detail Exclusions Sub Tab ViewModel
 *
 * @author jakub.moravec
 * @since 10-08-2021
 */
Ext.define('PSAFS.view.bonus.detail.exclusions.BonusExclusionsSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsBonusExclusionsSubTabViewModel',

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils'
	],

	stores: {
		dialogComboStore: {
			type: 'bcStore',
			url: 'bonus/readCustomerSubsidiaries.json',
			proxy: {
				extraParams: {
					bonusId: '{bonusId}',
					excludedIdList: '{excludedIdList}'
				}
			}
		}
	},

	formulas: {
		bonusExclusionConditionItemHide: {
			bind: '{subTabMode}',
			get: function (mode) {
				return mode === BC.utils.BehaviorUtils.modes.view;
			}
		}
	},

	data: {
		subTabMode: BC.utils.BehaviorUtils.modes.view,
		/* bonusId: is located in parent VM - BonusDetailViewModel */

		//---------------------------------------------------------------------------


		/** @type{PSAFS.bonus.exclusions.BonusExclusionsDataOTO | null} */
		bonusExclusionsData: null,
		excludedIdList: null,
		selectedExclusion: null
	}
});