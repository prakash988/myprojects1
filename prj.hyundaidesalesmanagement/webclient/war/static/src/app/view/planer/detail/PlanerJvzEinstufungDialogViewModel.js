/**
 * planer einstufung dialog controller
 *
 * @author Ladislav Solana
 * @since 14-Feb-19
 */
Ext.define('HDSM.view.planer.detail.PlanerJvzEinstufungDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmPlanerJvzEinstufungDialogViewModel',

	requires: [
		'BC.utils.BehaviorUtils',
		'HDSM.modelGen.planer.detail.PlanerModifyJvzITOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {},

	formulas: {
		behaviorSaveFormula: {
			bind: {
				begruendung: '{headerDataForEinstufung.' + HDSM.modelGen.planer.detail.PlanerModifyJvzITOModel.metadata.begruendung.name + '}'
			},
			get: (data) => {
				let behavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
				if (data.begruendung) {
					behavior = BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return behavior;
			}
		}
	},

	data: {
		jvz: undefined,
		behaviorSave: BC.utils.BehaviorUtils.behaviors.DISABLED,
	}
});