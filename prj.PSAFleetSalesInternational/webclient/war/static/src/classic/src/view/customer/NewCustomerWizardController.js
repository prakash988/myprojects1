/**
 * New Customer Wizard Controller
 *
 * @author petr.darbujan
 * @since 15.02.2018
 */
Ext.define('PSAFS.view.customer.NewCustomerWizardController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsNewCustomerWizardController',

	requires: [
		'BC.i18n',
		'BC.utils.DateUtils',
		'PSAFS.modelGen.customer.NewCustomerITOModel'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'PSAFS.modelGen.customer.NewCustomerAddressDataITOModel',
		'PSAFS.modelGen.customer.NewCustomerCareDataITOModel',
		'PSAFS.modelGen.customer.NewCustomerITOModel',
		'PSAFS.modelGen.customer.NewCustomerITOModel'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			wizardData = vm.get('wizardData');

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerForTemplate.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/** @type{PSAFS.customer.CustomerWizardOTO} data */
					const data = result.data;

					if (result.success && data) {

						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

							if (!wizardData) {
								vm.set('wizardData', data);
								vm.set('customerAddressFieldDescriptorList',data.customerAddress.fieldDescriptorList);
								vm.set('contactPersonFieldDescriptorList', data.mainCustomerPerson.fieldDescriptorList);
							}

							vm.set('wizardPermissions', {
								step1: BC.utils.BehaviorUtils.behaviors.ENABLED.name,
								step2: BC.utils.BehaviorUtils.behaviors.ENABLED.name,
								step3: BC.utils.BehaviorUtils.behaviors.ENABLED.name
							});
						});

						vm.set('newCustomerWizardMode', BC.utils.BehaviorUtils.modes.create);
						vm.notify();
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},


	onWizardCancel: function () {
		const me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.getViewModel().set('workflowData', null);
					me.getView().destroy();
				}
			}
		);
	},

	onWizardNext: function () {
		const vm = this.getViewModel(),
			slaveTabPanel = this.getView().getSlaveTabPanel();

		if (!slaveTabPanel.getActiveTab().isValid() || !(!slaveTabPanel.getActiveTab().beforeNext || slaveTabPanel.getActiveTab().beforeNext && slaveTabPanel.getActiveTab().beforeNext())) {
			return;
		}

		const activeTabIndex = vm.get('activeTabIndex');

		if (activeTabIndex < vm.get('totalSteps') || true) {
			slaveTabPanel.setActiveTab(activeTabIndex + 1);
		}
	},

	onWizardPrevious: function () {
		const vm = this.getViewModel(),
			slaveTabPanel = this.getView().getSlaveTabPanel(),
			activeTabIndex = vm.get('activeTabIndex');

		if (activeTabIndex > 0) {
			slaveTabPanel.setActiveTab(activeTabIndex - 1);
		}
	},

	/**
	 * @param {Ext.tab.Panel} tabPanel
	 * @param {Ext.Component} newTab
	 */
	onStepChange: function (tabPanel, newTab) {
		const vm = this.getViewModel(),
			activeTabIndex = tabPanel.items.indexOf(newTab);

		vm.set('activeTabIndex', activeTabIndex);
		vm.set('isActiveTabValid', tabPanel.getActiveTab().isValid());
	},

	/**
	 * @returns {PSAFS.customer.NewCustomerITO}
	 */
	createNewCustomerIto: function () {
		const vm = this.getViewModel(),
			/** @type {PSAFS.customer.NewCustomerITO} */
			newCustomerITO = BC.utils.RecordUtils.createNullTOByMetadata(PSAFS.modelGen.customer.NewCustomerITOModel.metadata),
			customerCareITO = this.getView().getSlaveTabPanel().getSlaveTab('step2').down('form').lookupController().createCustomerCareITO()

		newCustomerITO.customerAddress = BC.utils.RecordUtils.getByTOMetadata(vm.get('wizardData.customerAddress'), PSAFS.modelGen.customer.NewCustomerAddressDataITOModel.metadata);
		(Ext.isEmpty(newCustomerITO.customerAddress.email))
			? newCustomerITO.customerAddress.emailSupportType = null
			: newCustomerITO.customerAddress.noEmailReason = null;

		newCustomerITO.mainCustomerPerson = this.getView().getSlaveTabPanel().getSlaveTab('step3').down('form').lookupController().createCustomerPersonDetailITO();

		//PDA (PSAFSI-263) fix: date-field, located in an inner object of composite, has to be converted to SERVER-date-format manually
		if (Ext.isDate(newCustomerITO.mainCustomerPerson.birthday)) {
			newCustomerITO.mainCustomerPerson.birthday = BC.utils.DateUtils.formatDate(newCustomerITO.mainCustomerPerson.birthday, BC.utils.DateUtils.formats.SERVER);
		}
		newCustomerITO.customerCare = BC.utils.RecordUtils.getByTOMetadata(customerCareITO, PSAFS.modelGen.customer.NewCustomerCareDataITOModel.metadata);

		return newCustomerITO;
	},


	onWizardFinish: function () {
		const me = this,
			view = this.getView(),
			vm = this.getViewModel(),
			url = 'customer/createCustomer.json',
			activeTab = this.getView().getSlaveTabPanel().getActiveTab();


		if (!activeTab.isValid() || !(!activeTab.beforeNext || activeTab.beforeNext && activeTab.beforeNext())) {
			return;
		}

		const params = this.createNewCustomerIto()
		view.setLoading();
		BC.utils.RequestUtils
			.ajax({
				url: url,
				method: 'POST',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				var data = result.data;

				if (result.success) {
					// clear workflowData data
					vm.set('workflowData', null);
					view.fireEvent('datachanged',view);
				}
				if (data && data.customerId) {
					PSAFS.MainTabPanel.openTab({
						xtype: me.getView().getCustomerDetailTabConfig().xtype,
						viewModel: {
							data: {
								customerId: data.customerId
							}
						}
					});
					view.destroy();
				} else if (vm.get('wizardData.customerId')) {
					view.destroy();
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	activeTabValidityChanged: function (form, isValid) {
		const slaveTabPanel = this.getView().getSlaveTabPanel();
		this.getViewModel().set('isActiveTabValid', isValid && slaveTabPanel.getActiveTab().xtype === form)
	}
});
