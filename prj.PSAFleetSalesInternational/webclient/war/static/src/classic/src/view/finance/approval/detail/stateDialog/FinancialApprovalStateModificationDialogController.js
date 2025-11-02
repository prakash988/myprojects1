/**
 * Financial Approval State Modification Dialog Controller
 *
 * @author simon.kohout
 * @since 22.02.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.stateDialog.FinancialApprovalStateModificationDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsFinancialApprovalStateModificationDialogController',

	requires: [
		'BC.i18n'
	],

	uses: [
		'BC.utils.MessageUtils',
	],

	onStateModificationDialogOk: function () {
		const me = this,
			v = me.getView();

		v.setLoading();
		me.modifyApprovalState();
	},

	modifyApprovalState: function (aIsInternational = null) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let params = {
			financialApprovalId: vm.get('financialApprovalId'),
			financialApprovalState: vm.get('stateRecord.financialApprovalState'),
			isInternational: aIsInternational,
			changeTimeStamp: vm.get('financialApprovalRecord.changeTimestamp')
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'finance/modifyFinancialApprovalState.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				if (result.success) {
					/** @type {PSAFS.finance.approval.FinancialApprovalStateModificationResultOTO} */
					const data = result.data;
					if (data.success) {
						v.setLoading(false);
						v.fireEvent('datachanged');
						v.destroy();
					} else {
						if (data.isManualInternationalFlagNeeded) {
							Ext.Msg.show(
								{
									title: BC.i18n.text.common.dlg.confirm.TITLE,
									buttons: Ext.Msg.YESNO,
									icon: BC.Msg[data.message.messageType.id],
									message: data.message.text,
									fn: function (button) {
										if (button === 'yes') {
											me.modifyApprovalState(true);
										} else {
											me.modifyApprovalState(false);
										}
									}
								}
							);
						} else {
							v.setLoading(false);
							if (data.message) {
								BC.utils.MessageUtils.showMsgBox(
									{
										msg: data.message.text,
										type: data.message.messageType
									});
							}
						}
					}
				} else {
					v.setLoading(false);
				}
			})
			.done();
	}
});