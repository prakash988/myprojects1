/**
 * Financial Approval State Modification Dialog Controller
 *
 * @author simon.kohout
 * @since 22.02.2022
 */
Ext.define('PSAFS.view.protocol.condition.detail.dialog.stateDialog.BaseConditionStateModificationDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsBaseConditionStateModificationDialogController',

	requires: [
		'BC.utils.MessageUtils',
		'PSAFS.utils.SkippableMessageListUtils'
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
			protocolBaseConditionId: vm.get('protocolBaseConditionId'),
			protocolBaseConditionState: vm.get('stateRecord.protocolBaseConditionState'),
			changeTimeStamp: vm.get('protocolBaseConditionDetailData.changeTimestamp')
		};

		/**
		 *
		 * @param {BC.LocalizedEnumOTO[]|String[]} confirmedMessageCodeList
		 */
		const saveFn = function (confirmedMessageCodeList = null) {
			params['confirmedMessageCodeList'] = confirmedMessageCodeList;
			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'protocolBaseCondition/modifyProtocolBaseConditionState.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext'),
				})
				.then(function (result) {
					if (result.success) {
						/** @type {PSAFS.common.ProcessAwareModificationResultOTO} */
						const data = result.data;
						if (data.success) {
							const successCallback = () => {
								const refreshCallback = () => {
									v.fireEvent('datachanged');
									v.destroy();
								};

								if (data.processId) {
									PSAFS.utils.SkippableMessageListUtils.processModificationResult(data, vm.get('tContext'), refreshCallback);
								} else {
									refreshCallback();
								}
							}

							if (data.message) {
								BC.utils.MessageUtils.showMsgBox(data.message, successCallback);
							} else {
								successCallback();
							}


						} else {
							if (Ext.isEmpty(data.skippableMessageList) || !Ext.isEmpty(data.message)) {
								BC.utils.MessageUtils.showMsgBox({
									msg: data.message.text,
									type: data.message.messageType
								});
							}
							PSAFS.utils.SkippableMessageListUtils.processModificationResult(data, vm.get('tContext'), saveFn);
						}
					}
				})
				.always(v.setLoading.bind(v, false))
				.done();
		};

		saveFn();
	}
});