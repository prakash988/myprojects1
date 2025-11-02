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
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.ChangedCustomerAddressDataITOModel',
		'PSAFS.modelGen.customer.ChangedCustomerCareDataITOModel',
		'PSAFS.modelGen.customer.ChangedCustomerITOModel',
		'PSAFS.modelGen.customer.ChangedCustomerProfileDataITOModel',
		'PSAFS.modelGen.customer.NewCustomerITOModel',
		'PSAFS.utils.mandant.MandantLinkUtils'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.customer.NewCustomerAddressDataITOModel',
		'PSAFS.modelGen.customer.NewCustomerCareDataITOModel',
		'PSAFS.modelGen.customer.NewCustomerITOModel',
		'PSAFS.modelGen.customer.NewCustomerITOModel',
		'PSAFS.modelGen.customer.NewCustomerProfileDataITOModel',
		'PSAFS.modelGen.customer.NewCustomerWizardDataITOModel'
	],

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/** @type {PSAFS.customer.NewCustomerWizardDataITO} */
			params = this.createNewCustomerWizardDataITO(),
			wizardData = vm.get('wizardData');

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerForTemplate.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					/**
					 * @type{PSAFS.customer.CustomerWizardOTO} data
					 */
					var data = result.data;

					if (result.success && data) {

						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

							// setting of default values if they are missing - they are required for the validation process
							if (vm.get('isContractCreation') && data.customerContract.advertisingSubsidy === false) {
								if (data.customerContract.advertisingSubsidyAssignmentType === null) {
									data.customerContract.advertisingSubsidyAssignmentType = PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.SINGLE_CAR_MODEL.name;
								}
								if (data.customerContract.advertisingSubsidyType === null) {
									data.customerContract.advertisingSubsidyType = PSAFS.EnumMetadata.customer.CustomerContractAdvertisingSubsidyType.constants.PERCENTAGE.name;
								}
							}

							if (!wizardData) {
								vm.set('wizardData', data);
							}

							//if user defined the contract and returns to the "care" step and changed the dealer then this change has influence on the contract data
							vm.set('wizardSelectedDealerId', data.customerCare.dealer ? data.customerCare.dealer.id : null);

							vm.set('wizardPermissions', {
								step1: BC.utils.BehaviorUtils.behaviors.ENABLED.name,
								step2: BC.utils.BehaviorUtils.behaviors.ENABLED.name,
								step3: BC.utils.BehaviorUtils.behaviors.ENABLED.name,
								step4: BC.utils.BehaviorUtils.behaviors.ENABLED.name,
								step5: vm.get('isContractCreation')
									? BC.utils.BehaviorUtils.behaviors.ENABLED.name
									: BC.utils.BehaviorUtils.behaviors.HIDDEN.name
							});
						});

						vm.set('newCustomerWizardMode', BC.utils.BehaviorUtils.modes.create);
						vm.notify();
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @returns {PSAFS.customer.NewCustomerWizardDataITO}
	 */
	createNewCustomerWizardDataITO: function () {
		var vm = this.getViewModel(),
			/** @type {PSAFS.extsys.OpvWorkflowDataOTO} */
			opvData = vm.get('workflowData.externalData'),
			/** @type {PSAFS.customer.NewCustomerWizardDataITO} */
			r;

		r = BC.utils.RecordUtils.createNullTOByMetadata(PSAFS.modelGen.customer.NewCustomerWizardDataITOModel.metadata);
		r.customerContractIncluded = vm.get('isContractCreation');

		if (vm.get('workflowData.externalData.workflowType') === PSAFS.EnumMetadata.extsys.OpvWorkflowType.constants.UNKNOWN_OPV_CUSTOMER_IDENT.name) {
			r.city = opvData.opvCity;
			r.customerName = opvData.opvCustomerName;
			r.externalCustomerIdent = opvData.opvExternalSystemId;
			r.street = opvData.opvStreet;
			r.streetNumber = opvData.opvStreetNumber;
			r.zip = opvData.opvZip;
		}

		r['mandantContext'] = vm.get('mandantContext');

		return r;
	},

	onWizardCancel: function () {
		var me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.getViewModel().set('workflowData', null);
					me.getView().destroy();
				}
			}, {
				mandantContext: me.getViewModel().get('mandantContext')
			}
		);
	},

	onWizardNext: function () {
		var vm = this.getViewModel(),
			slaveTabPanel = this.getView().getSlaveTabPanel();

		if (!slaveTabPanel.getActiveTab().isValid() || !(!slaveTabPanel.getActiveTab().beforeNext || slaveTabPanel.getActiveTab().beforeNext && slaveTabPanel.getActiveTab().beforeNext())) {
			return;
		}

		var activeTabIndex = vm.get('activeTabIndex');

		if (activeTabIndex < vm.get('totalSteps') || true) {
			slaveTabPanel.setActiveTab(activeTabIndex + 1);
		}
	},

	onWizardPrevious: function () {
		var vm = this.getViewModel(),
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
		var vm = this.getViewModel(),
			activeTabIndex = tabPanel.items.indexOf(newTab);

		vm.set('activeTabIndex', activeTabIndex);
		vm.set('isActiveTabValid', tabPanel.getActiveTab().isValid());
	},

	/**
	 * @returns {PSAFS.customer.NewCustomerITO}
	 */
	createNewCustomerIto: function () {
		var vm = this.getViewModel(),
			/** @type {PSAFS.customer.NewCustomerITO} */
			newCustomerITO = BC.utils.RecordUtils.createNullTOByMetadata(PSAFS.modelGen.customer.NewCustomerITOModel.metadata);

		newCustomerITO.customerAddress = BC.utils.RecordUtils.getByTOMetadata(vm.get('wizardData.customerAddress'), PSAFS.modelGen.customer.NewCustomerAddressDataITOModel.metadata);
		(Ext.isEmpty(newCustomerITO.customerAddress.email))
			? newCustomerITO.customerAddress.emailSupportType = null
			: newCustomerITO.customerAddress.noEmailReason = null;

		newCustomerITO.mainCustomerPerson = this.getView().getSlaveTabPanel().getSlaveTab('step3').down('form').lookupController().createCustomerPersonDetailITO();

		newCustomerITO.customerCare = BC.utils.RecordUtils.getByTOMetadata(vm.get('wizardData.customerCare'), PSAFS.modelGen.customer.NewCustomerCareDataITOModel.metadata);

		newCustomerITO.customerProfile = BC.utils.RecordUtils.getByTOMetadata(vm.get('wizardData.customerProfile'), PSAFS.modelGen.customer.NewCustomerProfileDataITOModel.metadata);

		newCustomerITO.externalCustomerInfo = vm.get('wizardData.externalCustomerInfo');

		if (vm.get('wizardData.customerContract')) {
			newCustomerITO.customerContract = this.getView().getSlaveTabPanel().getActiveTab().createITO();
		}

		newCustomerITO['mandantContext'] = vm.get('mandantContext');

		return newCustomerITO;
	},

	/**
	 * @returns {PSAFS.customer.ChangedCustomerITO}
	 */
	createChangedCustomerIto: function () {
		var vm = this.getViewModel(),
			cp,
			/** @type {PSAFS.customer.CustomerWizardOTO} wizardData */
			wizardData = vm.get('wizardData'),
			/** @type {PSAFS.customer.ChangedCustomerITO} */
			changedCustomerITO = BC.utils.RecordUtils.createNullTOByMetadata(PSAFS.modelGen.customer.ChangedCustomerITOModel.metadata);

		//Address
		changedCustomerITO.customerAddress = BC.utils.RecordUtils.getByTOMetadata(wizardData.customerAddress, PSAFS.modelGen.customer.ChangedCustomerAddressDataITOModel.metadata);

		(Ext.isEmpty(changedCustomerITO.customerAddress.email))
			? changedCustomerITO.customerAddress.emailSupportType = null
			: changedCustomerITO.customerAddress.noEmailReason = null;

		//CustomerPerson
		cp = this.getView().getSlaveTabPanel().getSlaveTab('step3').down('form').lookupController().createCustomerPersonDetailITO();
		(cp.customerPersonId)
			? changedCustomerITO.changedMainCustomerPerson = cp
			: changedCustomerITO.newMainCustomerPerson = cp;


		//care
		changedCustomerITO.customerCare = BC.utils.RecordUtils.getByTOMetadata(wizardData.customerCare, PSAFS.modelGen.customer.ChangedCustomerCareDataITOModel.metadata);

		//profile
		changedCustomerITO.customerProfile = BC.utils.RecordUtils.getByTOMetadata(wizardData.customerProfile, PSAFS.modelGen.customer.ChangedCustomerProfileDataITOModel.metadata);
		changedCustomerITO.customerProfile.vehicleSegmentList.forEach(function (vehicle) {
			delete vehicle.id
		});

		if (vm.get('wizardData.customerContract') && vm.get('isContractCreation')) {
			changedCustomerITO.customerContract = this.getView().getSlaveTabPanel().getActiveTab().createITO();
		}
		changedCustomerITO['mandantContext'] = vm.get('mandantContext');

		return changedCustomerITO
	},

	copyAndLinkCustomer: function (customerId, mandantContext) {
		var me = this,
			view = this.getView();

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/copyAndLinkCustomer.json',
				params: {
					customerId: customerId,
					mandantContext: mandantContext
				},
				context: {
					mandantContext: mandantContext
				}
			})
			.then(function (result) {
				var data = result.data;

				if (result.success && data) {

					var otherMandantCustomerLinks = data.otherMandantCustomerLinks,
						otherMandantDataLinkList = otherMandantCustomerLinks.otherMandantDataLinkList;

					otherMandantDataLinkList.forEach(function (link) {
						link.dontSetActive = true
					});

					otherMandantDataLinkList.unshift({
						linkedDataId: customerId,
						userContextCode: mandantContext,
						userLogged: true,
						dontSetActive: false
					});

					if (otherMandantCustomerLinks && otherMandantCustomerLinks.otherMandantDataLinkList) {
						PSAFS.utils.mandant.MandantLinkUtils.resolveMandantDataLinks(otherMandantDataLinkList, 'CUSTOMER', view);
					}
					me.getView().destroy()
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	onWizardFinish: function () {
		if (!this.getView().getSlaveTabPanel().getActiveTab().isValid()) {
			return;
		}

		var me = this,
			view = this.getView(),
			vm = this.getViewModel(),
			url = vm.get('wizardData.customerId') ? 'customer/modifyCustomer.json' : 'customer/createCustomer.json',
			params = vm.get('wizardData.customerId') ? this.createChangedCustomerIto() : this.createNewCustomerIto();

		view.setLoading();
		BC.utils.RequestUtils
			.ajax({
				url: url,
				method: 'POST',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				var data = result.data;

				if (result.success) {
					// clear workflowData data
					vm.set('workflowData', null);
				}

				if (result.success && data
					&& data.copyAndLinkCustomerWithOtherMandantPermissionLevel !== BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {

					BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE,
						PSAFS.i18n.text.customer.text.COPYCUSTOMER1,
						// Ext.String.format(PSAFS.i18n.text.customer.text.COPYCUSTOMER, otherMandant.toUpperCase(), result.data.otherMandantDealerNameAndNumber),
						function (choice) {
							if (choice === 'yes') {
								me.copyAndLinkCustomer(data.customerId, result.mandantContext)
							} else {
								PSAFS.MainTabPanel.openTab({
									xtype: me.getView().getCustomerDetailTabConfig().xtype,
									viewModel: {
										data: {
											customerId: data.customerId,
											mandantContext: result.mandantContext
										}
									}
								});
								view.destroy();
							}
						});
				} else if (data && data.customerId) {
					PSAFS.MainTabPanel.openTab({
						xtype: me.getView().getCustomerDetailTabConfig().xtype,
						viewModel: {
							data: {
								customerId: data.customerId,
								mandantContext: result.mandantContext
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
		var slaveTabPanel = this.getView().getSlaveTabPanel();
		this.getViewModel().set('isActiveTabValid', isValid && slaveTabPanel.getActiveTab().xtype === form)
	}
});
