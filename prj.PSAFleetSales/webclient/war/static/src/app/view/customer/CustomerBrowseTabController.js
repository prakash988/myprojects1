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
		'BC.utils.LinkUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerBrowseViewOTOModel'
	],

	uses: [
		'BC.utils.BehaviorUtils'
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
		vm.set(PSAFS.modelGen.customer.CustomerBrowseViewOTOModel.metadata.customerIncludingCustomerContractCreationPermissionLevel.name, d.customerIncludingCustomerContractCreationPermissionLevel);

		if (vm.get('workflowData.externalData.workflowType') === PSAFS.EnumMetadata.extsys.OpvWorkflowType.constants.UNKNOWN_OPV_CUSTOMER_IDENT.name) {
			this.onNewCustomer();
		}
	},

	onNewCustomer: function () {
		var metadata = PSAFS.modelGen.customer.CustomerBrowseViewOTOModel.metadata;
		if (this.getViewModel().get(metadata.customerIncludingCustomerContractCreationPermissionLevel.name) !== BC.utils.BehaviorUtils.behaviors.ENABLED.name
			&& this.getViewModel().get(metadata.customerCreationPermissionLevel.name) === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
			this.onNewCustomerDialogOk({ isContractCreation: false });
			return;
		}

		if (this.getViewModel().get(metadata.customerCreationPermissionLevel.name) === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
			this.getView().getNewCustomerDialog().show();
		}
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

	linkRenderer: function (value, opts, record) {
		var v = this.getView(),
			vm = this.getViewModel(),
			/**
			 * @type {PSAFS.customer.CustomerItemOTO} data
			 */
			data = record.getData(),
			customerId = Ext.isObject(data) ? data.customerId : null,
			dealerId = Ext.isObject(data) ? data.dealerId : null,
			dealerNumber = Ext.isObject(data) ? data.dealerNumber : null,
			/**
			 * @type {PSAFS.session.UserSessionInfoOTO} userInfo
			 */
			userInfo = BC.User;

		opts.tdAttr = 'data-qtip="' + Ext.String.htmlEncode(value) + '"';

		if (userInfo.isDealerUser) {
			return value;
		}
		else {
			return BC.utils.LinkUtils.generateLink(value, function () {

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
					v.getDealerDetailTabConfig())
				)
			});
		}

	},

	/**
	 * @param values
	 */
	onNewCustomerDialogOk: function (values) {
		var dialog = this.getView().add(Ext.apply({
			viewModel: {
				data: {
					isContractCreation: values.isContractCreation,
					workflowData: this.getViewModel().get('workflowData')
				}
			}
		}, this.getView().getNewCustomerWizardConfig()));

		dialog.show();

		this.getViewModel().set('workflowData', null);
	}
});