/**
 * Dealer BrowseTabController
 *
 * @author Marek Svoboda
 * @since 2021-03-04
 */
Ext.define('PSAFS.view.sales.SalesAnalysisBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsSalesAnalysisBrowseTabController',

	requires: [
		'BC.i18n',
		'BC.utils.MessageUtils',
		'PSAFS.modelGen.sales.SalesAnalysisBrowseViewOTOModel',
		'PSAFS.view.sales.detail.SalesAnalysisDetailTab'
	],

	uses: [
		'BC.utils.CommonUtils',
		'BC.utils.TaskUtils',
		'BC.utils.LinkUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.sales.SalesAnalysisItemOTOModel'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {

		const vm = this.getViewModel(),
			/** @type {PSAFS.sales.SalesAnalysisBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.sales.SalesAnalysisBrowseViewOTOModel.metadata.salesAnalysisListExportPermissionLevel.name,
			d.salesAnalysisListExportPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.sales.SalesAnalysisBrowseViewOTOModel.metadata.selectedSalesDataUpdatePermissionLevel.name,
			d.selectedSalesDataUpdatePermissionLevel
		);
	},

	/**
	 *
	 * @param {String} value - dealer code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.sales.SalesAnalysisItemOTOModel} record
	 * @returns {String}
	 */
	dealerCodeLinkRenderer: function (value, metaData, record) {
		const dealerId = record.get(PSAFS.modelGen.sales.SalesAnalysisItemOTOModel.metadata.dealerId.name);
		return (dealerId)
			? BC.utils.LinkUtils.generateLink(value, function () {
				PSAFS.MainTabPanel.openDealerDetailTab(dealerId);
			})
			: value;
	},

	/**
	 *
	 * @param {String} value - protocol code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.sales.SalesAnalysisItemOTOModel} record
	 * @returns {String}
	 */
	protocolCodeLinkRenderer: function (value, metaData, record) {
		return this.getGeneratedLinkToOpenProtocol(value, record.get(PSAFS.modelGen.sales.SalesAnalysisItemOTOModel.metadata.protocolId.name))
	},

	/**
	 *
	 * @param {String} value - protocol code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.sales.SalesAnalysisItemOTOModel} record
	 * @returns {String}
	 */
	contactProtocolCodeLinkRenderer: function (value, metaData, record) {
		return this.getGeneratedLinkToOpenProtocol(value, record.get(PSAFS.modelGen.sales.SalesAnalysisItemOTOModel.metadata.contactProtocolId.name))
	},

	/**
	 *
	 * @param {String} value - protocol code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.sales.SalesAnalysisItemOTOModel} record
	 * @returns {String}
	 */
	relationContactProtocolCodeLinkRenderer: function (value, metaData, record) {
		return this.getGeneratedLinkToOpenProtocol(value, record.get(PSAFS.modelGen.sales.SalesAnalysisItemOTOModel.metadata.relationContactProtocolId.name))
	},

	/**
	 *
	 * @param {String} value - protocol code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.sales.SalesAnalysisItemOTOModel} record
	 * @returns {String}
	 */
	directProtocolCodeLinkRenderer: function (value, metaData, record) {
		return this.getGeneratedLinkToOpenProtocol(value, record.get(PSAFS.modelGen.sales.SalesAnalysisItemOTOModel.metadata.directProtocolId.name))
	},

	/**
	 *
	 * @param {String} value - protocol code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.sales.SalesAnalysisItemOTOModel} record
	 * @returns {String}
	 */
	directLeaserProtocolCodeLinkRenderer: function (value, metaData, record) {
		return this.getGeneratedLinkToOpenProtocol(value, record.get(PSAFS.modelGen.sales.SalesAnalysisItemOTOModel.metadata.directLeaserProtocolId.name))
	},

	/**
	 *
	 * @param {String} value - protocol code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.sales.SalesAnalysisItemOTOModel} record
	 * @returns {String}
	 */
	subscriberDirectProtocolCodeLinkRenderer: function (value, metaData, record) {
		return this.getGeneratedLinkToOpenProtocol(value, record.get(PSAFS.modelGen.sales.SalesAnalysisItemOTOModel.metadata.subscriberDirectProtocolId.name))
	},

	/**
	 *
	 * @param {String} value - protocol code number
	 * @param {String} protocolId - protocol Id
	 * @returns {String}
	 */
	getGeneratedLinkToOpenProtocol(value, protocolId) {
		return (protocolId)
			? BC.utils.LinkUtils.generateLink(value, function () {
				PSAFS.MainTabPanel.openProtocolDetailTab(protocolId);
			})
			: value;
	},

	/**
	 *
	 * @param {String} value - customer code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.sales.SalesAnalysisItemOTOModel} record
	 * @returns {String}
	 */
	contactCustomerCodeLinkRenderer: function (value, metaData, record) {
		return this.getGeneratedLinkToOpenClient(value, record.get(PSAFS.modelGen.sales.SalesAnalysisItemOTOModel.metadata.contactCustomerId.name))
	},

	/**
	 *
	 * @param {String} value - customer code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.sales.SalesAnalysisItemOTOModel} record
	 * @returns {String}
	 */
	relationContactCustomerCodeLinkRenderer: function (value, metaData, record) {
		return this.getGeneratedLinkToOpenClient(value, record.get(PSAFS.modelGen.sales.SalesAnalysisItemOTOModel.metadata.relationContactCustomerId.name))
	},

	/**
	 *
	 * @param {String} value - customer code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.sales.SalesAnalysisItemOTOModel} record
	 * @returns {String}
	 */
	directCustomerCodeLinkRenderer: function (value, metaData, record) {
		return this.getGeneratedLinkToOpenClient(value, record.get(PSAFS.modelGen.sales.SalesAnalysisItemOTOModel.metadata.directCustomerId.name))
	},

	/**
	 *
	 * @param {String} value - customer code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.sales.SalesAnalysisItemOTOModel} record
	 * @returns {String}
	 */
	directLeaserCustomerCodeLinkRenderer: function (value, metaData, record) {
		return this.getGeneratedLinkToOpenClient(value, record.get(PSAFS.modelGen.sales.SalesAnalysisItemOTOModel.metadata.directLeaserCustomerId.name))
	},

	/**
	 *
	 * @param {String} value - customer code number
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.sales.SalesAnalysisItemOTOModel} record
	 * @returns {String}
	 */
	subscriberDirectCustomerCodeLinkRenderer: function (value, metaData, record) {
		return this.getGeneratedLinkToOpenClient(value, record.get(PSAFS.modelGen.sales.SalesAnalysisItemOTOModel.metadata.subscriberDirectCustomerId.name))
	},

	/**
	 *
	 * @param {String} value - customer code number
	 * @param {String} customerId - customer Id
	 * @returns {String}
	 */
	getGeneratedLinkToOpenClient(value, customerId) {
		return (customerId)
			? BC.utils.LinkUtils.generateLink(value, function () {
				PSAFS.MainTabPanel.openCustomerDetailTab(customerId);
			})
			: value;
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onUpdateSelectedSales: function (component, e) {
		const me = this,
			vm = me.getViewModel(),
			params = BC.utils.CommonUtils.getRequestParams(vm.getStore('gridStore'));

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.view.sales.SalesAnalysisBrowseTabController.updateSales.MSG, function (button) {
			if (button === 'yes') {

				BC.utils.TaskUtils.runAsyncTaskProcess({
					processTitle: PSAFS.i18n.text.view.sales.SalesAnalysisBrowseTabController.updateSales.PROCESSTITLE,
					refreshType: 'wait',
					requestConfig: {
						url: 'sales/readUpdateSelectedSalesData.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						tContext: vm.get('tContext')
					},
					finishCallbackFn: function (result, success) {
						if (success) {
							me.onRefresh()
						}
					}
				});
			}
		});
	},

	onBtnDetail: function (cmp){
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let dlg = v.add({
			xtype: 'psafsSalesAnalysisDetailTab',
			viewModel: {
				data: {
					saleId: vm.get('selectedRecord.salesId')
				}
			}
		});

		dlg.show();
	}
});