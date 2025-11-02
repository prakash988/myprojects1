/**
 * Scoring Kpi Dialog ViewModel
 *
 * @author ilja.meleskevic
 * @since 13/09/2023
 */
Ext.define('PSAFS.view.protocol.scoringKpi.dialog.ScoringKpiValueDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsScoringKpiValueDialogViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'PSAFS.i18n',
		'PSAFS.modelGen.system.UserKeyValueOTOModel'
	],

	uses: [
		'BC.utils.BehaviorUtils'
	],

	stores: {
		scoringKpiValueDialogMarketStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.system.UserKeyValueOTOModel',
			url: 'scoringKpi/readAvailableMarketList.json'
		},
	},

	formulas: {
		dialogTitle: function (get) {
			return PSAFS.i18n.text.view.protocol.scoringGroup.ScoringKpiValueDialog.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(get('dialogMode'));
		}
	},

	data: {
		dialogMode: null,
		scoringKpiValueDetail: null,
		scoringKpiValueId: null
	}
});