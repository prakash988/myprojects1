/**
 * ProtocolType Dialog ViewModel
 *
 * @author ilja.meleskevic
 * @since 28/08/2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.baseData.protocolTypeDialog.ProtocolTypeDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsProtocolTypeDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupProtocolTypeItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			model: 'PSAFS.modelGen.protocol.scoring.ScoringGroupProtocolTypeItemOTOModel',
			proxy: {
				type: 'memory'
			}
		},
	},
	formulas: {
		buttonNextBehavior: {
			bind: {
				selectedProtocolCollection: '{selectedProtocolCollection}',
			},

			get: function (data) {
				let buttonNextBehavior;
				if (Ext.isEmpty(data.selectedProtocolCollection)) {

					buttonNextBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
				} else {
					buttonNextBehavior = BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return buttonNextBehavior;
			},
		}
	},


	data: {
		selectedRecord: null,
		selectedProtocolCollection: []
	}
});