/**
 * Utility for processing skippable message list
 *
 * @author ilja.meleskevic
 * @since 02/02/2024
 */
Ext.define('PSAFS.utils.SkippableMessageListUtils', {
	requires: [
		'BC.utils.MessageUtils',
		'BC.utils.TaskUtils'
	],

	singleton: true,

	/**
	 * @param {PSAFS.common.SkippableMessageOTO[]} skippableMessageList
	 * @param {Function} [callback] - A callback function to execute after all messages have been confirmed by user.
	 * @param {BC.LocalizedEnumOTO[]|String[]} [callback.confirmedMessageCodeList=[]] - The list of confirmed message codes.
	 */
	processSkippableMessageList: function (skippableMessageList, callback) {

		/**
		 * @param {PSAFS.common.SkippableMessageOTO[]} skippableMessageList
		 * @param {number} skippableMessageListPosition
		 * @param {BC.LocalizedEnumOTO[]|String[]} confirmedMessageCodeList
		 */
		function showSkippableMessageList(skippableMessageList, skippableMessageListPosition, confirmedMessageCodeList) {

			if (skippableMessageList.length > skippableMessageListPosition) {
				let msg = skippableMessageList[skippableMessageListPosition];
				if (msg.skippable) {
					Ext.Msg.show({
						title: msg.messageType.text,
						message: msg.text,
						buttons: Ext.Msg.YESNO,
						icon: BC.Msg[msg.messageType.id],
						fn: function (btn) {
							if (btn === 'yes') {
								confirmedMessageCodeList.push(msg.messageCode);
								showSkippableMessageList(skippableMessageList, skippableMessageListPosition + 1, confirmedMessageCodeList);
							}
						}
					});
				} else {
					BC.utils.MessageUtils.showMsgBox(
						{
							msg: msg.text,
							type: msg.messageType.id
						}, function () {
							showSkippableMessageList(skippableMessageList, skippableMessageListPosition + 1, confirmedMessageCodeList);
						});
				}
			} else if (skippableMessageListPosition > 0 && confirmedMessageCodeList.length === skippableMessageList.length) {

				/**
				 * @param {BC.LocalizedEnumOTO[]|String[]} confirmedMessageCodeList
				 */
				callback(confirmedMessageCodeList);
			}

		}

		showSkippableMessageList(skippableMessageList, 0, []);
	},

	/**
	 * @param {PSAFS.common.ProcessAwareModificationResultOTO || PSAFS.common.SkippableMessageOTO || PSAFS.finance.approval.FinancialApprovalCreationResultOTO} data
	 * @param {String} tContext
	 * @param {Function} [finishCallback] callback function
	 */
	processModificationResult: function (data, tContext, finishCallback) {
		const me = this;

		if (data.postProcess) {
			finishCallback();
		}

		if (!Ext.isEmpty(data.processId)) {

			BC.utils.TaskUtils.runAsyncTaskProcess({
				processTitle: data.processName,
				refreshType: 'wait',
				requestConfig: {
					params: {
						processId: data.processId,
						tContext: tContext
					}
				}
			});
		} else {
			me.processSkippableMessageList(data.skippableMessageList, finishCallback);
		}
	}
});