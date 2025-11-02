/**
 * State Modification Dialog Controller
 *
 * @author ilja.meleskevic
 * @since 20/09/2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.baseData.stateDialog.ScoringGroupStateModificationDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsScoringGroupStateModificationDialogController',

	uses: [
		'BC.utils.MessageUtils'
	],

	onStateModificationDialogOk: function () {
		const me = this,
			v = me.getView();

		v.setLoading();
		me.modifyApprovalState();
	},

	modifyApprovalState: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let params = {
			scoringGroupId: vm.get('scoringGroupId'),
			scoringGroupState: vm.get('stateRecord.scoringGroupState'),
			changeTimeStamp: vm.get('scoringGroupDetailData.changeTimestamp')
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'scoringGroup/modifyScoringGroupState.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type {PSAFS.common.ModificationResultOTO} */
				const data = result.data;
				if (result.success) {
					if (data.success) {
						v.fireEvent('datachanged');
						v.destroy();
					} else {
						BC.utils.MessageUtils.showMsgBox(data.message);
					}
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	}

});