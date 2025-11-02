/**
 * Customer Care Form Controller
 *
 * @author adam.dressler
 * @since 24.01.2018
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerCareFormController', {
	extend: 'BC.view.panel.TabController',

	alias: 'controller.psafsCustomerCareFormController',

	requires: [
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.ChangedCustomerCareDataITOModel',
		'PSAFS.modelGen.customer.CustomerCareDataOTOModel'
	],

	createCustomerCareITO: function () {
		var formData = this.getViewModel().get('customerCareData'),
			/** @type PSAFS.customer.ChangedCustomerCareDataITO */
			ito;

		formData = formData || {};

		if (!this.getView().getForm().isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid({ mandantContext: this.getViewModel().get('mandantContext') });
			PSAFS.MainTabPanel.getActiveTab().setLoading(false);
			return;
		}

		ito = BC.utils.RecordUtils.getByTOMetadata(formData, PSAFS.modelGen.customer.ChangedCustomerCareDataITOModel.metadata);

		ito.dealerId = formData.dealer.id;
		ito.customerCareType = Ext.isObject(formData.customerCareType) ? formData.customerCareType.id : formData.customerCareType;
		ito.customerClassificationId = Ext.isObject(formData.customerClassification) ? formData.customerClassification.id : formData.customerClassification;
		ito.customerId = formData.customerId;
		ito.dealerId = Ext.isObject(formData.dealer) ? formData.dealer.id : formData.dealer;
		ito.preferredKamSalesAreaId = Ext.isObject(formData.preferredKamSalesArea) ? formData.preferredKamSalesArea.id : formData.preferredKamSalesArea;
		ito.responsibleDealerPersonId = Ext.isObject(formData.responsibleDealerPerson) ? formData.responsibleDealerPerson.id : formData.responsibleDealerPerson;
		ito['mandantContext'] = this.getViewModel().get('mandantContext');

		if (this.getViewModel().get('mandantDealer')) {
			ito.responsibleDealerPersonId = null;
		}

		return ito;
	},

	readAvailableCustomerCareTypeList: function (dealerId, isMandantDealer) {
		var view = this.getView(),
			boundRecord = this.getView().bindToRecord,
			vm = this.getViewModel(), customerCareType;

		view.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readAvailableCustomerCareTypeList.json',
				params: {
					dealerId: dealerId,
					mandantContext: vm.get('mandantContext')
				},
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					var data = result.data;
					if (result.success && data) {

						vm.getStore('customerCareTypeStore').setData(data);

						customerCareType = isMandantDealer
							? PSAFS.EnumMetadata.system.UserRole.constants.KEY_ACCOUNT_MANAGER.name
							: PSAFS.EnumMetadata.system.UserRole.constants.DEALER.name;

						vm.set(boundRecord + '.customerCareType', customerCareType)
					}
				}
			).always(view.setLoading.bind(view, false))
			.done();
	},

	onMainDealerComboSelection: function (combo, selection) {
		if (!combo.hasFocus) {
			return
		}

		var me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			boundRecord = this.getView().bindToRecord;

		view.setLoading(true);
		vm.set('mainDealerId', selection.get('id'));

		BC.utils.RequestUtils
			.ajax({
				url: 'dealer/readDealerInfo.json',
				params: {
					dealerId: selection.get('id'),
					mandantContext: vm.get('mandantContext')
				},
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					/** @type PSAFS.dealer.DealerInfoOTO */
					var data = result.data;
					if (result.success && data) {

						vm.set(boundRecord + '.dealer', data.dealer);
						vm.set(boundRecord + '.dealerStreetAndNumber', data.streetAndNumber);
						vm.set(boundRecord + '.dealerZipAndCity', data.zipAndCity);
						vm.set(boundRecord + '.dealerActive', data.active);
						vm.set(boundRecord + '.dealerSalesArea', data.salesArea);

						// vm.set(boundRecord + '.responsibleSalesAreaKamUserName', data.responsibleSalesAreaKamUserName);
						// vm.set(boundRecord + '.kamSalesArea', data.kamSalesArea);

						vm.set(boundRecord + '.responsibleSalesAreaB2bUserName', data.responsibleSalesAreaB2bUserName);
						vm.set(boundRecord + '.usedCarDealerTypeName', data.usedCarDealerTypeName);
						vm.set(boundRecord + '.kamSalesAreaType', { id: PSAFS.EnumMetadata.system.SalesAreaType.constants.DEFAULT.name });
						vm.set(boundRecord + '.responsibleDealerPerson', null);

						vm.set('dealerId', Ext.isObject(data.dealer) ? data.dealer.id : data.dealer);
						vm.set('mandantDealer', data.mandantDealer);

						vm.notify();

						vm.getStore('dealerStore').load({
							params: {
								includeMainDealer: true,
								onlyMainDealer: false,
								mainDealerId: selection.get('id'),
								query: null
							}
						});
						me.readAvailableCustomerCareTypeList(selection.get('id'), data.mandantDealer)
					}
				}
			).always(view.setLoading.bind(view, false))
			.done();
	},

	readResponsibleUsersForSalesArea: function (salesArea, callBack) {
		var view = this.getView(),
			vm = this.getViewModel(),
			params = {},
			salesAreaId = Ext.isObject(salesArea) ? salesArea.id : salesArea,
			url = 'system/readResponsibleUsersForSalesArea.json';

		if (salesAreaId) {
			params.salesAreaId = salesAreaId;
		} else {
			params.kamSalesArea = true;
			url = 'system/readSalesAreaList.json'
		}

		params.includeSalesAreaResponsibleKamUsers = true;
		params.includeSalesAreaResponsibleB2bUsers = false;
		params.mandantContext = this.getViewModel().get('mandantContext');

		view.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				callBack(result)
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	onPreferredKamSalesAreaSelect: function (combo, record) {
		var me = this,
			vm = me.getViewModel(),
			boundRecord = this.getView().bindToRecord;

		var responsibleDealerPerson = {
			id: null,
			text: record.data.responsibleKamUserName
		};

		this.setResponsiblePerson(responsibleDealerPerson);

		var callBack = function (result) {
			/** @type{PSAFS.system.SalesAreaOTO} data */
			var data = result.data;

			if (result.success) {
				vm.set(boundRecord + '.' + PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.preferredKamSalesArea.name, data);
				vm.set(boundRecord + '.' + PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.responsibleSalesAreaKamUserName.name, data.responsibleKamUserName);
			}
		};

		this.readResponsibleUsersForSalesArea(record, callBack)
	},

	setResponsiblePerson: function (responsibleDealerPerson) {
		var vm = this.getViewModel();

		if (vm.get('mandantDealer')) {
			vm.set(this.getView().bindToRecord + '.responsibleDealerPerson', responsibleDealerPerson);
		}
	},

	onKamSalesAreaTypeChange: function (component, record) {
		var me = this,
			vm = this.getViewModel(),
			boundRecord = this.getView().bindToRecord,
			salesArea = this.getViewModel().get('preferredKamSalesArea');

		if (!salesArea) {
			return;
		}

		var callBack = function (result) {
			/** @type{PSAFS.system.SalesAreaOTO} data */
			var data = result.data;

			if (result.success) {

				if (record && record.id === PSAFS.EnumMetadata.system.SalesAreaType.constants.MANUALLY.name) {
					vm.set(boundRecord + '.' + PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.responsibleSalesAreaKamUserName.name, null);
					me.setResponsiblePerson(null);
				} else {
					vm.set(boundRecord + '.' + PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.responsibleSalesAreaKamUserName.name, data.responsibleKamUserName);

					var responsibleDealerPerson = {
						id: null,
						text: data.responsibleKamUserName
					};

					me.setResponsiblePerson(responsibleDealerPerson);
				}
			}
		};

		this.readResponsibleUsersForSalesArea(salesArea, callBack)
	},

	onGenerateKAMSalesReport: function () {
		var vm = this.getViewModel();

		BC.utils.ResourceUtils.generateAndDownloadDocument({
			tContext: vm.get('tContext'),
			context: { mandantContext: vm.get('mandantContext') },
			requestConfig: {
				url: 'system/generateKamSalesAreaReport.json'
			}
		}, true);
	},

	onDealerSelection: function (combo, record) {
		var boundRecord = this.getView().bindToRecord,
			vm = this.getViewModel();

		vm.set(boundRecord + '.responsibleDealerPerson', null);
		vm.set('dealerId', record.get('id'));
		vm.set(boundRecord + '.kamSalesAreaType', { id: PSAFS.EnumMetadata.system.SalesAreaType.constants.DEFAULT.name });
		vm.set(boundRecord + '.responsibleSalesAreaKamUserName', null);

	},

	keyValueRenderer: function (val) {
		var text = Ext.isObject(val) ? val.text : val;

		text = text || '';

		return text;
	}
});