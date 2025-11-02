/**
 * Bonus Detail Tab View Model
 *
 * @author bretislav.kindl
 * @since 30.07.2021
 */
Ext.define('PSAFS.view.bonus.detail.BonusDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsBonusDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.BonusDetailOTOModel'
	],

	formulas: {
		tabTitle: {
			bind: '{bonusRecord.' + PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.bonusCode.name + '}',
			get: function (value) {
				return (value)
					? value
					: PSAFS.i18n.text.view.bonus.detail.BonusDetailTabViewModel.title.NEW_BONUS;
			}
		}
	},

	data: {
		bonusId: null,
		customerId: null,   //required for "create" mode
		tabMode: BC.utils.BehaviorUtils.modes.view,
		//------------------------------------------------------------------------------
		bonusRecord: null,
		createNewSteps: [],
		//for Bonus Payment Browse Sub tab---------------
		protocolId: null
	}
});