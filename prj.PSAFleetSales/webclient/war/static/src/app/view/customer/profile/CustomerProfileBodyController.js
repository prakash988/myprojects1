/**
 * Customer Profile Body Controller
 *
 * @author petr.darbujan
 * @since 05.03.2018
 */
Ext.define('PSAFS.view.customer.profile.CustomerProfileBodyController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerProfileBodyController',

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.fleet.VehicleSegmentItemOTOModel'
	],

	/** @param {PSAFS.customer.CustomerProfileDataOTO} data     */
	setCustomerProfileData: function (data) {
		var vm = this.getViewModel();

		if (data) {
			this.lookupReference('totalEstimatedVehicleCount').allowBlank = !data.vehicleSegmentMandatory || data.detailedVehicleSegmentMandatory;
		}

		vm.set('customerProfileData', data);
		vm.set('fieldDescriptorList', data.fieldDescriptorList);

		if (vm.getStore('vehicleSegmentStore')) {
			vm.getStore('vehicleSegmentStore').loadRawData(data.vehicleSegmentList);
		}

		if (vm.getStore('vehicleSegmentStore')) {

			var totalVehicleCount = vm.getStore('vehicleSegmentStore').sum(PSAFS.modelGen.customer.fleet.VehicleSegmentItemOTOModel.metadata.totalVehicleCount.name),
				mandantVehicleCount = vm.getStore('vehicleSegmentStore').sum(PSAFS.modelGen.customer.fleet.VehicleSegmentItemOTOModel.metadata.mandantVehicleCount.name);

			if (totalVehicleCount) {
				vm.set('customerProfileData.totalVehicleCount.totalVehicleCount', totalVehicleCount);
				vm.set('estimatedTotalCountModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			} else {
				vm.set('customerProfileData.totalVehicleCount.totalVehicleCount', null);
				vm.set('estimatedTotalCountModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			}

			if (mandantVehicleCount) {
				vm.set('customerProfileData.totalVehicleCount.mandantVehicleCount', mandantVehicleCount);
				vm.set('estimatedMandantCountModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			} else {
				vm.set('customerProfileData.totalVehicleCount.mandantVehicleCount', null);
				vm.set('estimatedMandantCountModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			}
		}
		vm.notify();
		vm.getView().isValid();
	},

	onBeforeCellEdit: function () {
		if (this.getViewModel().get('profileSlaveTabMode') === BC.utils.BehaviorUtils.modes.view) {
			return false;
		}
	},

	onCellEdit: function (editor) {
		var vm = this.getViewModel();

		if (editor.activeColumn.dataIndex === "totalVehicleCount") {

			var totalVehicleCount = vm.getStore('vehicleSegmentStore').sum(PSAFS.modelGen.customer.fleet.VehicleSegmentItemOTOModel.metadata.totalVehicleCount.name);

			if (totalVehicleCount) {
				vm.set('estimatedTotalCountModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
				vm.set('customerProfileData.estimatedVehicleCount.totalVehicleCount', null);
				vm.set('customerProfileData.totalVehicleCount.totalVehicleCount', totalVehicleCount);
			} else {
				vm.set('estimatedTotalCountModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
				vm.set('customerProfileData.totalVehicleCount.totalVehicleCount', null);
			}
		} else {
			var mandantVehicleCount = vm.getStore('vehicleSegmentStore').sum(PSAFS.modelGen.customer.fleet.VehicleSegmentItemOTOModel.metadata.mandantVehicleCount.name);

			if (mandantVehicleCount) {
				vm.set('estimatedMandantCountModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
				vm.set('customerProfileData.estimatedVehicleCount.mandantVehicleCount', null);
				vm.set('customerProfileData.totalVehicleCount.mandantVehicleCount', mandantVehicleCount);
			} else {
				vm.set('estimatedMandantCountModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
				vm.set('customerProfileData.totalVehicleCount.mandantVehicleCount', null);
			}
		}

	},

	/**
	 * @returns {PSAFS.customer.ChangedCustomerProfileDataITO}
	 */
	createChangedCustomerProfileDataITO: function () {
		var me = this,
			vm = me.getViewModel(),
			vehicleSegmentStoreData = vm.getStore('vehicleSegmentStore').getRange(),
			vehicleSegmentRawData = [],
			/**
			 * @type{PSAFS.customer.CustomerProfileDataOTO} customerProfileData
			 */
			customerProfileData = vm.get('customerProfileData'),
			/**
			 *
			 * @type {PSAFS.customer.ChangedCustomerProfileDataITO} params
			 */
			params = {};

		for (var key in vehicleSegmentStoreData) {
			vehicleSegmentRawData.push(vehicleSegmentStoreData[key].getData());
		}

		params.vehicleSegmentList = vehicleSegmentRawData;
		params.vehicleAnnualDemandForMandant = customerProfileData.vehicleAnnualDemandForMandant;
		params.vehicleAnnualDemand = customerProfileData.vehicleAnnualDemand;
		params.annualCommercialVehicleMileage = customerProfileData.annualCommercialVehicleMileage;
		params.commercialVehicleLifetime = customerProfileData.commercialVehicleLifetime;
		params.annualPrivateVehicleMileage = customerProfileData.annualPrivateVehicleMileage;
		params.privateVehicleLifetime = customerProfileData.privateVehicleLifetime;
		params.customerId = customerProfileData.customerId;
		params.changeTimestamp = customerProfileData.changeTimestamp;
		params.customerBranchId = Ext.isObject(customerProfileData.customerBranch) ? customerProfileData.customerBranch.id : customerProfileData.customerBranch;
		params.employeeCount = customerProfileData.employeeCount;
		params.estimatedVehicleCount = customerProfileData.estimatedVehicleCount;
		params.financingProviderId = Ext.isObject(customerProfileData.financingProvider) ? customerProfileData.financingProvider.id : customerProfileData.financingProvider;
		params.financingTypeId = vm.get('financingTypeId');

		params['mandantContext'] = vm.get('mandantContext');

		return params;
	},

	onFinancingTypeSelect: function (combo, record) {
		var me = this,
			vm = me.getViewModel(),
			selectedData = Ext.isObject(vm.get('selectedFinancingType')) ? vm.get('selectedFinancingType').getData() : null,
			financingProviderStore = vm.getStore('customerFinancingProviderStore');

		if (financingProviderStore) {
			financingProviderStore.reload({
				params: {
					financingTypeId: record.get('id')
				}
			})
		}

		if (selectedData) {
			if (selectedData.cash) {
				vm.set('selectedFinancingProvider', null);
			}
		}
	},

	onBranchStoreLoad: function (store) {
		if (Ext.isObject(store.lastOptions.params)) {
			store.filter('text', store.lastOptions.params.likeString);
		}
	},

	isDetailedVehicleSegmentValid: function (totalVehicleCount) {
		var vm = this.getViewModel();
		/** @type{PSAFS.customer.CustomerProfileDataOTO} customerProfileData */
		var customerProfileData = vm.get('customerProfileData');

		if (customerProfileData && customerProfileData.detailedVehicleSegmentMandatory) {
			if (totalVehicleCount || customerProfileData.totalVehicleCount.totalVehicleCount) {
				return true;
			} else {
				return false;
			}
		}
		return true;
	},

	isVehicleSegmentValid: function (totalEstimatedVehicleCount) {
		var vm = this.getViewModel();
		/** @type{PSAFS.customer.CustomerProfileDataOTO} customerProfileData */
		var customerProfileData = vm.get('customerProfileData');

		if (customerProfileData && customerProfileData.vehicleSegmentMandatory && !customerProfileData.detailedVehicleSegmentMandatory) {
			if (totalEstimatedVehicleCount || customerProfileData.totalVehicleCount.totalVehicleCount || customerProfileData.estimatedVehicleCount.totalVehicleCount) {
				return true;
			} else {
				return false;
			}
		}
		return true;
	}

});