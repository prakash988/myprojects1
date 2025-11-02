/**
 * Customer Details Tab Controller
 *
 *
 * @author Sreeraj Rajappan
 * @since 11-07-2017
 */
Ext.define('PSAFS.view.customer.CustomerDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerDetailTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.RequestUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerDetailOTOModel'
	],

	uses: [
		'PSAFS.AppUtils'
	],

	onRender: function () {
		var me = this,
			vm = me.getViewModel();

		// Make sure all the required formulae are evaluated first
		vm.notify();
		me.onRefresh();
	},

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dataId = vm.get('customerId'),
			mandantContext = vm.get('mandantContext');

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerDetail.json',
				params: {
					dataId: dataId,
					mandantContext: mandantContext
				},
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.customer.CustomerDetailOTO} data
				 */
				var data = result.data;

				if (result.success && data) {

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('customerDetailData', data);
						vm.set('customerNumber', data.businessCustomerNumber);
						vm.set('mandantContext', result.userContext);

						vm.set(PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerDeletionPermissionLevel.name, data.customerDeletionPermissionLevel);
						vm.set(PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerOtherMandantLinkingPermissionLevel.name, data.customerOtherMandantLinkingPermissionLevel);
						vm.set(PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerOtherMandantUnlinkingPermissionLevel.name, data.customerOtherMandantUnlinkingPermissionLevel);
						vm.set(PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.carBonusApplicationCreationPermissionLevel.name, data.carBonusApplicationCreationPermissionLevel);

						var cls = result.userContext === 'C' ? 'blueBg' : 'redBg';

						vm.set('biMarkeCls', cls);
						vm.set('otherMandantCustomerLinks', data.otherMandantCustomerLinks);
						vm.set('linkedMandantCustomer0', (data.otherMandantCustomerLinks && data.otherMandantCustomerLinks.otherMandantDataLinkList[0])
							? data.otherMandantCustomerLinks.otherMandantDataLinkList[0]
							: null);
						vm.set('linkedMandantCustomer1', (data.otherMandantCustomerLinks && data.otherMandantCustomerLinks.otherMandantDataLinkList[1])
							? data.otherMandantCustomerLinks.otherMandantDataLinkList[1]
							: null);
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onDelete: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type{PSAFS.customer.CustomerDetailOTO}
			 */
			customerDetailData = vm.get('customerDetailData'),
			customerId = customerDetailData.customerId;

		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.customer.confirm.msg.DELETECUSTOMER, function (button) {
			if (button === 'yes') {

				v.setLoading();

				BC.utils.RequestUtils.ajax({
					url: 'customer/deleteCustomer.json',
					tContext: vm.get('tContext'),
					params: {
						customerId: customerId,
						mandantContext: vm.get('mandantContext')
					},
					context: {
						mandantContext: vm.get('mandantContext')
					}
				}).then(function (result) {
					if (result.success) {
						v.destroy();
					}
				}).always(v.setLoading.bind(v, false))
					.done();
			}
		}, this);
	},

	onClickBtnLinkOtherCustomer: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCustomerFindingDialog(),
			customerId = vm.get('customerId'),
			mandantContext = vm.get('mandantContext');

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/getAvailableOtherMandantList.json',
				params: {
					customerId: customerId,
					mandantContext: mandantContext
				},
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.customer.CustomerDetailOTO} data
				 */
				var data = result.data;
				var getEmptyText = function (mandantCode) {
					return (mandantCode === 'PEUGEOT')
						? PSAFS.i18n.keys.customer.finding.text.EMPTYTEXT.de_DE_P
						: (mandantCode === 'CITROEN')
							? PSAFS.i18n.keys.customer.finding.text.EMPTYTEXT.de_DE_C
							: PSAFS.i18n.keys.customer.finding.text.EMPTYTEXT.de_DE_D;

				};

				if (result.success && data) {
					dlg.down('form').reset();
					if (data[0]) {
						vm.set('mandant', data[0].id);
						vm.set('mandant1Label', data[0].text);
						vm.set('mandant1EmptyText', getEmptyText(data[0].id));
					}

					if (data[1]) {
						vm.set('mandant2', data[1].id);
						vm.set('mandant2Label', data[1].text);
						vm.set('mandant2EmptyText', getEmptyText(data[1].id));
					}

					vm.notify();
					dlg.show();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onClickBtnUnlinkOtherCustomer: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type{PSAFS.customer.CustomerDetailOTO}
			 */
			customerDetailData = vm.get('customerDetailData'),
			dlg = v.getCustomerFindingDialog(),
			customerId = customerDetailData.customerId;

		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.customer.msg.UNLINKOTHERCUSTOMER, function (button) {
			if (button === 'yes') {

				dlg.setLoading();

				BC.utils.RequestUtils.ajax({
					url: 'customer/unlinkCustomerWithOtherMandant.json',
					tContext: vm.get('tContext'),
					params: {
						customerId: customerId,
						mandantContext: vm.get('mandantContext')
					},
					context: {
						mandantContext: vm.get('mandantContext')
					}
				}).then(function (result) {
					if (result.success) {
						me.onRefresh();
					}
				}).always(dlg.setLoading.bind(dlg, false))
					.done();
			}
		}, this);
	},

	onCustomerFindingDialogSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.customer.CustomerDetailOTO}
			 */
			customerDetailData = vm.get('customerDetailData'),
			selectedCustomer = vm.get('selectedCustomerByMandant'),
			selectedCustomer2 = vm.get('selectedCustomerByMandant2'),
			dlg = v.getCustomerFindingDialog(),
			linkedCustomerId = Ext.isObject(selectedCustomer) ? selectedCustomer.id : null,
			linkedCustomerId2 = Ext.isObject(selectedCustomer2) ? selectedCustomer2.id : null,

			customerId = customerDetailData.customerId;

		dlg.setLoading(true);

		BC.utils.RequestUtils.ajax({
			url: 'customer/linkCustomerWithOtherMandant.json',
			tContext: vm.get('tContext'),
			params: {
				customerId: customerId,
				linkedCustomerIds: [linkedCustomerId, linkedCustomerId2],
				mandantContext: vm.get('mandantContext')
			},
			context: {
				mandantContext: vm.get('mandantContext')
			}
		}).then(function (result) {
			if (result.success) {
				me.onRefresh();
			}
		}).always(dlg.setLoading.bind(dlg, false))
			.done();

		dlg.hide();
	},

	onCustomerFindingDialogClose: function () {
		var me = this,
			v = me.getView(),
			dlg = v.getCustomerFindingDialog();

		dlg.hide();
		this.getViewModel().set('selectedCustomerByMandant', null);
	},

	onDlgRender: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getCustomerFindingDialog();

		dlg.setTitle(PSAFS.i18n.keys.customer.dialog.title.FINDCUSTOMER.getText(PSAFS.AppUtils.mandantLocale(vm.get('mandantContext'))));
	},

	keyValueRenderer: function (value) {
		return Ext.isObject(value) ? value.text : value;
	},

	/**
	 *
	 * @param {DataChanged} dataChangedArgs
	 */
	onSlaveTabDataChanged: function (dataChangedArgs) {

		var v = this.getView();

		if (v.hasListener('datachanged')) {
			v.fireEvent('datachanged', dataChangedArgs);
		}

		this.onRefresh(dataChangedArgs);
	},

	onNewCarBonus: function (opvConfig) {
		var dlg = this.getView().getCarBonusDialog(),
			vm = dlg.getViewModel();

		if (opvConfig && opvConfig.carBonusRecord && opvConfig.carBonusRecord.customerWorkflowCode === PSAFS.EnumMetadata.customer.CustomerWorkflowCode.constants.CUSTOMER_CAR_BONUS_APPLICATION_CREATION.name) {
			vm.set('carBonusRecord', opvConfig.carBonusRecord);
		}

		vm.set('carBonusDlgMode', BC.utils.BehaviorUtils.modes.create);
		// vm.set('dealerId', this.getViewModel().get('dealerId'));
		vm.set('workflowData', this.getViewModel().get('workflowData'));

		dlg.show();
	},

	/**
	 * Activates the CarBonusApplication subTab with predefined filter
	 * @param {Date} validSince
	 * @param {Date} validUntil
	 */
	onCarBonusList: function (validSince, validUntil) {
		var slaveTabPanel = this.lookupReference('slaveTabPanel'),
			tab = slaveTabPanel.getSlaveTab(PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCarBonusApplicationListPermissionLevel.name),
			tvm = tab.getViewModel();

		tvm.set('gridConfig', { gridConfigCode: PSAFS.EnumMetadata.grid.CarBonusApplicationGridViewType.constants.PAID.name });
		tvm.set('salesContractDateFrom', validSince);
		tvm.set('salesContractDateTo', validUntil);
		slaveTabPanel.setActiveTab(tab);
	},

	/**
	 * @param {PSAFS.view.customer.carbonus.CustomerCarBonusSubTab} component
	 */
	onCustomerCarBonusSubTabBeforeRender: function (component) {
		var carBonusApplicationId = this.getViewModel().get('carBonusApplicationId');
		if (carBonusApplicationId) {
			component.getViewModel().set('carBonusApplicationId', carBonusApplicationId);
			this.getViewModel().set('carBonusApplicationId', null);
		}
	}

});