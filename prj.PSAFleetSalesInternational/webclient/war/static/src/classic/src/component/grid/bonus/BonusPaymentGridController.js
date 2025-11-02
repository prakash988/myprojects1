/**
 * Bonus Payment Grid Controller
 *
 * @author bretislav.kindl
 * @since 23.03.2022
 */
Ext.define('PSAFS.component.grid.bonus.BonusPaymentGridController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsBonusPaymentGridController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.LinkUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.BonusPaymentItemOTOModel',
		'PSAFS.modelGen.bonus.payment.BonusPaymentBrowseViewOTOModel'
	],

	uses: [
		'BC.utils.TaskUtils'
	],

	onRefresh: function () {
		const store = this.getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.bonus.payment.BonusPaymentBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.bonus.payment.BonusPaymentBrowseViewOTOModel.metadata.bonusPaymentExportListPermissionLevel.name, d.bonusPaymentExportListPermissionLevel);
		vm.set(PSAFS.modelGen.bonus.payment.BonusPaymentBrowseViewOTOModel.metadata.bonusPaymentMarkingAsPaidPermissionLevel.name, d.bonusPaymentMarkingAsPaidPermissionLevel);
		vm.set(PSAFS.modelGen.bonus.payment.BonusPaymentBrowseViewOTOModel.metadata.bonusPaymentMarkingAsUnpaidPermissionLevel.name, d.bonusPaymentMarkingAsUnpaidPermissionLevel);

	},

	recipientIdRenderer: function (value, metaData, record) {
		if (Ext.isEmpty(value)) {
			return '';
		}
		return BC.utils.LinkUtils.generateLink(value, function () {
			PSAFS.MainTabPanel.openCustomerDetailTab(record.get(PSAFS.modelGen.bonus.BonusPaymentItemOTOModel.metadata.customerId.name));
		});
	},

	protocolIdRenderer: function (value, metaData, record) {
		if (Ext.isEmpty(value)) {
			return '';
		}
		return BC.utils.LinkUtils.generateLink(value, function () {
			PSAFS.MainTabPanel.openProtocolDetailTab(record.get(PSAFS.modelGen.bonus.BonusPaymentItemOTOModel.metadata.protocolId.name));
		});
	},

	bonusIdRenderer: function (value, metaData, record) {
		if (Ext.isEmpty(value)) {
			return '';
		}
		return BC.utils.LinkUtils.generateLink(value, function () {
			PSAFS.MainTabPanel.openBonusDetailTab(record.get(PSAFS.modelGen.bonus.BonusPaymentItemOTOModel.metadata.bonusId.name));
		});
	},

	onEssorExport: function (cmp) {
		const me = this,
			vm = me.getViewModel(),
			customerId = vm.get('customerId'),
			protocolId = vm.get('protocolId'),
			bonusId = vm.get('bonusId'),
			params = BC.utils.CommonUtils.getRequestParams(vm.getStore('gridStore'));

		BC.utils.TaskUtils.runAsyncTaskProcess({
			processTitle: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGridController.essorexport.PROCESSTITLE,
			refreshType: 'wait',
			requestConfig: {
				url: 'bonus/prepareBonusPaymentExportSelectionAsyncProcess.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			},
			finishCallbackFn: function (result, success) {
				if (success) {
					const transactionId = result.data;
					PSAFS.MainTabPanel.openBonusPaymentExportSelectionBrowseTab(customerId, protocolId, bonusId, transactionId);
				}
			}
		});

	},

	onMarkAsPaid: function (cmp) {
		const me = this,
			vm = me.getViewModel(),
			params = BC.utils.CommonUtils.getRequestParams(vm.getStore('gridStore'));
		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.component.grid.bonus.BonusPaymentGridController.markAsPaidConfirmation.MSG1, function (button) {
			if (button === 'yes') {

				BC.utils.TaskUtils.runAsyncTaskProcess({
					processTitle: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGridController.markAsPaid.PROCESSTITLE,
					refreshType: 'wait',
					requestConfig: {
						url: 'bonus/getMarkBonusPaymentAsPaid.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						tContext: vm.get('tContext')
					},
					finishCallbackFn: function (result, success) {
						if (success) {
							me.onRefresh();
						}
					}
				});
			}
		});
	},

	onMarkAsUnpaid: function (cmp) {
		const me = this,
			vm = me.getViewModel(),
			params = BC.utils.CommonUtils.getRequestParams(vm.getStore('gridStore'));
		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.component.grid.bonus.BonusPaymentGridController.markAsUnpaidConfirmation.MSG1, function (button) {
			if (button === 'yes') {

				BC.utils.TaskUtils.runAsyncTaskProcess({
					processTitle: PSAFS.i18n.text.component.grid.bonus.BonusPaymentGridController.markAsPaid.PROCESSTITLE,
					refreshType: 'wait',
					requestConfig: {
						url: 'bonus/getMarkBonusPaymentAsUnpaid.json',
						params: params,
						tContext: vm.get('tContext')
					},
					finishCallbackFn: function (result, success) {
						if (success) {
							me.onRefresh();
						}
					}
				});

			}
		});
	}
});