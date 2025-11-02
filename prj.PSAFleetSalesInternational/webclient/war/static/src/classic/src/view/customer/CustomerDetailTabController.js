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
		'BC.utils.LinkUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerDetailOTOModel',
		'PSAFS.view.customer.report.CustomerReportDialog'
	],

	uses: [
		'PSAFS.AppUtils'
	],

	onRender: function () {
		const me = this,
			vm = me.getViewModel();

		// Make sure all the required formulae are evaluated first
		vm.notify();
		me.onRefresh();
	},

	onRefresh: function () {
		const me = this,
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
						vm.set('customerNumber', data.customerCode);
						vm.set('marketId', data.marketId);
						vm.set('defaultActiveTab', vm.get('defaultActiveTabPermissionName'));

						vm.set(PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.customerDeletionPermissionLevel.name, data.customerDeletionPermissionLevel);
						vm.set(PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerReportPermissionLevel.name, data.viewCustomerReportPermissionLevel);

					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onDelete: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/** @type{PSAFS.customer.CustomerDetailOTO} */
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
						v.fireEvent('datachanged');
						v.destroy();
					}
				}).always(v.setLoading.bind(v, false))
					.done();
			}
		}, this);
	},

	keyValueRenderer: function (value) {
		return Ext.isObject(value) ? value.text : value;
	},

	/**
	 * @param {BC.KeyValueOTO} value
	 * @returns {string}
	 */
	customerRelationTypeRenderer: function (value) {
		if (Ext.isObject(value)) {
			if (value.id === PSAFS.EnumMetadata.customer.CustomerRelationType.constants.SLAVE.name) {

				/** @type {PSAFS.customer.CustomerDetailOTO} */
				const customerDetailData = this.getViewModel().get('customerDetailData');

				if (BC.utils.BehaviorUtils.isEnabled(customerDetailData.viewMasterCustomerPermissionLevel)) {
					return value.text + '  (<strong>' + BC.utils.LinkUtils.generateLink(
						customerDetailData.masterCustomer.text,
						function () {
							PSAFS.MainTabPanel.openCustomerDetailTab(customerDetailData.masterCustomer.id);
						},
						PSAFS.i18n.text.customer.detail.company.MASTER_COMPANY + ': ' + customerDetailData.masterCustomer.text
					) + '</strong>)';

				} else {
					return value.text + '  (<strong>' + customerDetailData.masterCustomer.text + '</strong>)';
				}
			} else {
				return value.text;
			}
		}
		return '';
	},

	/**
	 *
	 * @param {DataChanged} dataChangedArgs
	 */
	onSlaveTabDataChanged: function (dataChangedArgs) {
		const v = this.getView();

		if (v.hasListener('datachanged')) {
			v.fireEvent('datachanged', dataChangedArgs);
		}

		this.onRefresh(dataChangedArgs);
	},

	onGenerateReport: function () {
		let me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.add({
				xtype: 'psafsCustomerReportDialog'
			});
		dlg.getController().onLoadDialog(vm.get('customerId'), PSAFS.EnumMetadata.customer.CustomerReportType.constants.CUSTOMER.name);
	},

	onGenerateLeaserReport: function () {
		let me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.add({
				xtype: 'psafsCustomerReportDialog'
			});
		dlg.getController().onLoadDialog(vm.get('customerId'), PSAFS.EnumMetadata.customer.CustomerReportType.constants.CUSTOMER_LEASER.name);
	},

	externalSystemDataExport: function (){
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		
		v.setLoading();

		BC.utils.RequestUtils.ajax({
			url: 'customer/scheduleExternalSystemCustomerDataExport.json',
			tContext: vm.get('tContext'),
			params: {
				customerId: vm.get('customerId'),
			},
		}).then(function (result) {
			if (result.success) {
				me.onRefresh();
			}
		}).always(v.setLoading.bind(v, false))
			.done();
	}
});