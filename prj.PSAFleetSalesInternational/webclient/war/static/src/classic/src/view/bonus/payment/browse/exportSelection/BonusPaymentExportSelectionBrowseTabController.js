/**
 * Bonus Payment Export Selection Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 05.04.2022
 */
Ext.define('PSAFS.view.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsBonusPaymentExportSelectionBrowseTabController',

	requires: [
		'BC.utils.CommonUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.modelGen.bonus.payment.BonusPaymentExportSelectionBrowseViewOTOModel'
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
			/** @type {PSAFS.bonus.payment.BonusPaymentExportSelectionBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.bonus.payment.BonusPaymentExportSelectionBrowseViewOTOModel.metadata.bonusPaymentExportGenerationPermissionLevel.name, d.bonusPaymentExportGenerationPermissionLevel);
		vm.set(PSAFS.modelGen.bonus.payment.BonusPaymentExportSelectionBrowseViewOTOModel.metadata.bonusPaymentExportSelectionExportListPermissionLevel.name, d.bonusPaymentExportSelectionExportListPermissionLevel);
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

	onCreateEssorFile: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = BC.utils.CommonUtils.getRequestParams(vm.getStore('gridStore'));

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.bonus.payment.browse.exportSelection.BonusPaymentExportSelectionBrowseTabController.generateessorfile.MSG, function (button) {
			if (button === 'yes') {
				BC.utils.ResourceUtils.generateAndDownloadFile({
					tContext: vm.get('tContext'),
					requestConfig: {
						url: 'bonus/getBonusPaymentExportAsyncProcess.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
					},
					finishCallbackFn: function (data, success) {
						if (success) {
							v.fireEvent('datachanged');
							v.destroy();
						}
					}
				}, true);
			}
		});


	}
});