/**
 * CustomerBrowseTab Controller
 *
 * @author Sreeraj Rajappan
 * @since 27-11-2017
 */
Ext.define('PSAFS.view.customer.CustomerBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerBrowseTabController',

	requires: [
		'PSAFS.i18n'
	],


	uses: [
		'PSAFS.modelGen.customer.CustomerBrowseViewOTOModel',
		'PSAFS.modelGen.customer.CustomerItemOTOModel',
		'BC.utils.LinkUtils'
	],


	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {

		var vm = this.getViewModel(),
			/** @type {PSAFS.customer.CustomerBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.customer.CustomerBrowseViewOTOModel.metadata.customerCreationPermissionLevel.name, d.customerCreationPermissionLevel);
	},

	parentCustomerRenderer: function (value, metadata, record) {
		const m = PSAFS.modelGen.customer.CustomerItemOTOModel.metadata;
		return BC.utils.LinkUtils.generateLink(value, function () {
			PSAFS.MainTabPanel.openCustomerDetailTab(record.get(m.masterCustomerId.name));
		}, value);
	},

	onNewCustomer: function () {
		this.onNewCustomerDialogOk();
	},

	onBtnDetail: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			/**
			 * @type {PSAFS.customer.CustomerItemOTO} data
			 */
			data = Ext.isObject(vm.get('selectedRecord')) ? vm.get('selectedRecord').getData() : null,
			customerId = Ext.isObject(data) ? data.customerId : null,
			dealerId = Ext.isObject(data) ? data.dealerId : null,
			dealerNumber = Ext.isObject(data) ? data.dealerNumber : null;

		PSAFS.MainTabPanel.openTab(Ext.apply({
					viewModel: {
						data: {
							dealerId: dealerId,
							customerId: customerId,
							mandantContext: vm.get('mandantContext'),
							dealerNumber: dealerNumber
						}
					}
				},
				v.getCustomerDetailTabConfig())
		)
	},

	onNewCustomerDialogOk: function () {
		const dialog = this.getView().add(PSAFS.MainTabPanel.getNewCustomerWizard());
		dialog.show();
	},
	onLeadTimeInDaysRenderer: function (value, metaData, record) {
		if (!Ext.isEmpty(value)) {
			return value + ' ' + PSAFS.i18n.text.view.customer.CustomerBrowseTab.column.paymentTermLeadTimeInDays.renderer.DAYS
		}
		return ''
	}
});