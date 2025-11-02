/**
 * CustomerContract SubTab Controller
 *
 * @author petr.darbujan
 * @since 20.03.2018
 */
Ext.define('PSAFS.view.customer.contract.CustomerContractSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.psafsCustomerContractSubTabController',

	requires: [
		'BC.utils.MessageUtils'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'PSAFS.AppUtils',
		'PSAFS.i18n'
	],

	/**
	 * @private
	 */
	isRefreshPending: false,

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {
				customerId: vm.get('customerId'),
				customerContractId: vm.get('customerContractId'),
				mandantContext: vm.get('mandantContext')
			};
		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerContractData.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					/** @type{PSAFS.customer.CustomerContractDataOTO} data */
					var data = result.data,
						opvConfig = {};

					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							me.isRefreshPending = true;
							vm.set('contractData', data);

							if (data.customerContractDetail.contractState) {
								data.customerContractDetail.contractState.highlighted = data.customerContractDetail.customerContractState.highlighted;
								data.customerContractDetail.contractState.availableResponsibleUserRoleList = data.customerContractDetail.customerContractState.availableResponsibleUserRoleList;
								data.customerContractDetail.contractState.defaultResponsibleUserRole = data.customerContractDetail.customerContractState.defaultResponsibleUserRole;
							}

							vm.set('customerContractDetail', data.customerContractDetail);

							vm.getStore('contractListStore').loadRawData(data.availableCustomerContractList, false);
							vm.set('selectedContract', data.customerContract);
							if (Ext.isObject(data.customerContract)) {
								vm.set('customerContractId', data.customerContract.id);
							}

							me.lookupReference('customerContractBody').fireEvent('refresh');

							if (vm.get('customerWorkflowCode') === PSAFS.EnumMetadata.customer.CustomerWorkflowCode.constants.CUSTOMER_CAR_BONUS_APPLICATION_CREATION.name) {
								opvConfig = vm.get('workflowData.externalData');

								opvConfig.carBonusRecord = {
									customerWorkflowCode: vm.get('customerWorkflowCode'),
									orderNumber: opvConfig.opvCarOrderNumber,
									salesContractDate: opvConfig.opvSalesContractDate,
									customerContractUsageType: opvConfig.opvCustomerContractUsageType,
									lcdvCode: opvConfig.opvLcdvCode
								};

								if (vm.get('openCarBonusApplicationDlg')) {
									me.getView().up('psafsCustomerDetailTab').lookupController().onNewCarBonus(opvConfig);
								}

								// clear OPV data after creation of carBonus 
								vm.set('workflowData', null);
								vm.set('customerWorkflowCode', null);
							}

							if (data.message) { // message can appear if subTab was activated through OPV workflow
								BC.utils.MessageUtils.showMsgBox({
									title: data.message.title,
									msg: data.message.text,
									type: data.message.messageType.id
								}, Ext.emptyFn)
							}
							me.isRefreshPending = false;
						});
					}
				}
			)
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onContractEdit: function () {
		this.getViewModel().set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onContractCancel: function () {
		var me = this;
		BC.MessageBox.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (choice) {
			if (choice === 'yes') {
				me.getViewModel().set('subTabMode', BC.utils.BehaviorUtils.modes.view);
				me.onRefresh();
			}
		});
	},

	onNewContract: function () {
		var me = this,
			v = this.getView(),
			vm = this.getViewModel(),
			mandantContext = vm.get('mandantContext'),
			params = {
				customerId: vm.get('customerId'),
				mandantContext: mandantContext
			};

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerContractForTemplate.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: mandantContext
				}
			})
			.then(function (result) {
					/** @type {PSAFS.customer.contract.CustomerContractDetailOTO} */
					var ccd = result.data;
					if (result.success && ccd) {
						// if (Ext.isEmpty(cd.contractBonus.contractPeriod)) {
						// 	cd.contractBonus.contractPeriod = me.createContractPeriodForNewContract();
						// }

						// setting of default values if they are missing - they are required for the validation process
						if (ccd.advertisingSubsidy === false) {
							if (ccd.advertisingSubsidyAssignmentType === null) {
								ccd.advertisingSubsidyAssignmentType = PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.SINGLE_CAR_MODEL.name;
							}
							if (ccd.advertisingSubsidyType === null) {
								ccd.advertisingSubsidyType = PSAFS.EnumMetadata.customer.CustomerContractAdvertisingSubsidyType.constants.PERCENTAGE.name;
							}
						}

						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.set('customerContractDetail', ccd);
							vm.set('subTabMode', BC.utils.BehaviorUtils.modes.create);
							me.lookupReference('customerContractBody').fireEvent('refresh');
						});
					}
				}
			)
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onNewContractWizard: function () {
		var me = this,
			view = this.getView(),
			vm = this.getViewModel(),
			mandantContext = vm.get('mandantContext'),
			dlg = this.getView().add(this.getView().up('psafsCustomerDetailTab').getNewCustomerWizardConfig()),
			params = {
				customerContractIncluded: true,
				contractExist: false,
				customerId: vm.get('customerId'),
				mandantContext: mandantContext
			};

		dlg.on('destroy', function () {
			me.getView().up('psafsCustomerDetailTab').getController().onRefresh();
		});

		view.setLoading();
		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerWizard.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: mandantContext
				}
			})
			.then(function (result) {
				/** @type {PSAFS.customer.CustomerWizardOTO} */
				var wizardData = result.data;
				if (result.success && wizardData) {
					wizardData.availableEmailSupportTypeList = wizardData.customerAddress.availableEmailSupportTypeList;
					wizardData.customerId = vm.get('customerId');
					wizardData.responsibleDealerPerson = vm.get('customerDetailData.responsibleDealerPerson');

					dlg.getViewModel().set('wizardData', wizardData);
					dlg.show();

					BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.customer.contract.msg.MISSING_REQUIRED_CUSTOMER_DATA, vm.get('mandantContext'));
				}
			})
			.always(view.setLoading.bind(view, false))
			.done();
	},

	/**
	 * We need to create this object for customer without any contract
	 * @return {PSAFS.customer.contract.CustomerContractPeriodOTO}
	 * @private
	 */
	createContractPeriodForNewContract: function () {
		/** @type {PSAFS.customer.contract.CustomerContractPeriodOTO} */
		var r = {};
		r.id = null;
		r.text = '';
		r.carModelRemovalPermissionLevel= BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
		r.carModelAddingPermissionLevel = BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
		r.carModelAssigningPermissionLevel = BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
		r.customerContractPeriodSplittingPermissionLevel = BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
		r.customerContractPeriodModificationPermissionLevel = BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
		return r;
	},

	onDeleteContract: function () {
		var me = this,
			vm = this.getViewModel(),
			mandantContext = vm.get('mandantContext');

		BC.MessageBox.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.keys.customer.contract.confirm.msg.DELETECUSTOMERCONTRACT.getText(PSAFS.AppUtils.mandantLocale(mandantContext)), function (choice) {
			if (choice === 'yes') {
				v.setLoading(true);
				BC.utils.RequestUtils
					.ajax({
						url: 'customer/deleteCustomerContract.json',
						params: { customerContractId: vm.get('customerContractId'), mandantContext: mandantContext },
						tContext: vm.get('tContext'),
						context: {
							mandantContext: mandantContext
						}
					})
					.then(function (result) {
							if (result.success) {
								me.onRefresh();
							}
						}
					)
					.always(v.setLoading.bind(v, false))
					.done();
				me.onRefresh();
			}
		});
	},

	onContractSave: function () {
		var me = this,
			vm = this.getViewModel(),
			v = this.getView(),
			mandantContext = vm.get('mandantContext'),
			subTabMode = vm.get('subTabMode'),
			customerContractBody = this.lookupReference('customerContractBody'),
			isCreate = (subTabMode === BC.utils.BehaviorUtils.modes.create),
			url, params;

		v.setLoading(true);
		if (!customerContractBody.isValid()) {
			v.setLoading(false);
			return;
		}

		url = (isCreate) ? 'customer/createCustomerContract.json' : 'customer/updateCustomerContract.json';
		params = (isCreate)
			? this.lookupReference('customerContractBody').getNewCustomerContractITO()
			: this.lookupReference('customerContractBody').createChangedCustomerContractITO();


		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				method: 'POST',
				context: {
					mandantContext: mandantContext
				}
			})
			.then(function (result) {
					if (result.success) {
						if (isCreate && result.data.id) {
							vm.set('customerContractId', result.data.id);
						}
						vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
						me.onRefresh();
						v.fireEvent('dataChanged');
					}
				}
			)
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model/Ext.data.Model[]} record
	 */
	onContractSelect: function (combo, record) {
		if (!this.isRefreshPending) {
			this.onRefresh();
		}
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onContractChange: function (component, newValue, oldValue) {
		var vm = this.getViewModel();
		if (newValue !== vm.get('customerContractId')) {
			this.getViewModel().set('customerContractId', newValue);
			this.onRefresh();
		}
	},

	/**
	 * Fires the carbonuslist event to request an opening of the CarBonusApplication subTab with predefined filter
	 * @param {Date} validSince
	 * @param {Date} validUntil
	 */
	onCarBonusList: function (validSince, validUntil) {
		var v = this.getView();

		if (v.hasListener('carbonuslist')) {
			(this.getViewModel().get('subTabMode') === BC.utils.BehaviorUtils.modes.view)
				? v.fireEvent('carbonuslist', validSince, validUntil)
				: BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.common.tab.INACCESSIBLE_TAB_IN_EDIT_MODE);
		}
	}

	//CustomerContractDetailOTO
});