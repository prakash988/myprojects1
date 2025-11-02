/**
 * State Modification Dialog View Model
 *
 * @author ilja.meleskevic
 * @since 20/09/2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.baseData.stateDialog.ScoringGroupStateModificationDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsScoringGroupStateModificationDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
	],

	stores: {
		stateStore: {
			type: 'bcKeyValueStore',
			url: 'scoringGroup/readAvailableScoringGroupStateList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					scoringGroupId: '{scoringGroupId}'
				}
			}
		}
	},
	data: {
		stateRecord: null
	}
});